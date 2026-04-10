package com.xiaomi.camera.mivi.mtk;

import A.M;
import A.S;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraOfflineSession;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.mivi.mtk.OfflineSessionManager;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.functions.Consumer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public class OfflineSessionManager {
    private static final int MAX_WAITING_ONREADY_TIME_MS = 4500;
    private static final int MSG_CHECK_READY_TIMEOUT_TASK = 1;
    private static final String TAG = "OfflineSessionManager";
    private static volatile OfflineSessionManager sInstance;
    private Handler mHandler;
    private OfflineStateListener mOfflineStateListener;
    private HandlerThread mWorkThread;
    private final ConcurrentHashMap<CameraOfflineSession, SessionEntry> mSessionMaps = new ConcurrentHashMap<>();
    private volatile boolean mIsSwitchToOffline = false;
    private volatile boolean mIsExitCamera = false;

    /* JADX INFO: renamed from: com.xiaomi.camera.mivi.mtk.OfflineSessionManager$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$xiaomi$camera$mivi$mtk$OfflineSessionManager$OfflineSessionState;

        static {
            int[] iArr = new int[OfflineSessionState.values().length];
            $SwitchMap$com$xiaomi$camera$mivi$mtk$OfflineSessionManager$OfflineSessionState = iArr;
            try {
                iArr[OfflineSessionState.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$xiaomi$camera$mivi$mtk$OfflineSessionManager$OfflineSessionState[OfflineSessionState.IDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$xiaomi$camera$mivi$mtk$OfflineSessionManager$OfflineSessionState[OfflineSessionState.CLOSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$xiaomi$camera$mivi$mtk$OfflineSessionManager$OfflineSessionState[OfflineSessionState.SWITCH_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$xiaomi$camera$mivi$mtk$OfflineSessionManager$OfflineSessionState[OfflineSessionState.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static class OfflineSessionEvent {
        private final int mErrorStatus;
        private final CameraOfflineSession mSession;
        private final OfflineSessionState mState;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public OfflineSessionEvent(CameraOfflineSession cameraOfflineSession, OfflineSessionState offlineSessionState) {
            this(cameraOfflineSession, offlineSessionState, -1);
        }

        /* JADX DEBUG: Marked for inline */
        /* JADX DEBUG: Method not inlined, still used in: [com.xiaomi.camera.mivi.mtk.OfflineSessionManager.c(com.xiaomi.camera.mivi.mtk.OfflineSessionManager$OfflineSessionEvent):com.xiaomi.camera.mivi.mtk.OfflineSessionManager$OfflineSessionState] */
        public static /* bridge */ /* synthetic */ OfflineSessionState c(OfflineSessionEvent offlineSessionEvent) {
            return offlineSessionEvent.mState;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public OfflineSessionEvent(CameraOfflineSession cameraOfflineSession, OfflineSessionState offlineSessionState, int i10) {
            this.mSession = cameraOfflineSession;
            this.mState = offlineSessionState;
            this.mErrorStatus = i10;
        }
    }

    public enum OfflineSessionState {
        READY,
        SWITCH_FAILED,
        IDLE,
        ERROR,
        CLOSED
    }

    public interface OfflineStateListener {
        void onOfflineChanged(boolean z4);
    }

    public static class SessionEntry {
        private boolean mDelayCloseSession;
        private boolean mIsReady;
        private final long mSessionFlag;

        public SessionEntry(long j10, boolean z4, boolean z7) {
            this.mSessionFlag = j10;
            this.mIsReady = z4;
            this.mDelayCloseSession = z7;
        }

        public long getSessionFlag() {
            return this.mSessionFlag;
        }

        public boolean isDelayCloseSession() {
            return this.mDelayCloseSession;
        }

        public boolean isReady() {
            return this.mIsReady;
        }

        public void setDelayCloseSession() {
            this.mDelayCloseSession = true;
        }

        public void setReady() {
            this.mIsReady = true;
        }
    }

    private OfflineSessionManager() {
        HandlerThread handlerThread = new HandlerThread("OfflineSessionManagerThread");
        this.mWorkThread = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(this.mWorkThread.getLooper()) { // from class: com.xiaomi.camera.mivi.mtk.OfflineSessionManager.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 1) {
                    Log.d(OfflineSessionManager.TAG, "unexpected msg: " + message.what, new Object[0]);
                } else {
                    Object obj = message.obj;
                    if (obj != null) {
                        OfflineSessionManager.this.checkTimeoutTask((CameraOfflineSession) obj);
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkTimeoutTask(CameraOfflineSession cameraOfflineSession) {
        SessionEntry sessionEntry;
        if (!this.mWorkThread.isAlive() || this.mHandler == null || (sessionEntry = this.mSessionMaps.get(cameraOfflineSession)) == null || sessionEntry.isReady()) {
            return;
        }
        Log.e(TAG, "checkTimeoutTask:onReady Timeout!", new Object[0]);
        sessionEntry.setReady();
        try {
            cameraOfflineSession.close();
        } catch (Exception e) {
            Log.e(TAG, S.h(e, new StringBuilder("checkTimeoutTask:failed to close offlineSession ")), new Object[0]);
        }
        setSwitchToOffline(!isSessionOffline());
    }

    public static OfflineSessionManager getInstance() {
        if (sInstance == null) {
            synchronized (OfflineSessionManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new OfflineSessionManager();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private boolean isNeedDelayCloseSession(CameraOfflineSession cameraOfflineSession) {
        for (Map.Entry<CameraOfflineSession, SessionEntry> entry : this.mSessionMaps.entrySet()) {
            if (entry.getKey() == cameraOfflineSession && entry.getValue().isDelayCloseSession()) {
                return true;
            }
        }
        return false;
    }

    private boolean isSessionReady() {
        Iterator<Map.Entry<CameraOfflineSession, SessionEntry>> it = this.mSessionMaps.entrySet().iterator();
        while (it.hasNext()) {
            if (!it.next().getValue().isReady()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$switchToOffline$0(CameraCaptureSession cameraCaptureSession, List list, Executor executor, long j10, final FlowableEmitter flowableEmitter) throws Exception {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        CameraOfflineSession cameraOfflineSessionSwitchToOffline = cameraCaptureSession.switchToOffline(list, executor, new CameraOfflineSession.CameraOfflineSessionCallback() { // from class: com.xiaomi.camera.mivi.mtk.OfflineSessionManager.2
            @Override // android.hardware.camera2.CameraOfflineSession.CameraOfflineSessionCallback
            public void onClosed(@NonNull CameraOfflineSession cameraOfflineSession) {
                flowableEmitter.onNext(new OfflineSessionEvent(cameraOfflineSession, OfflineSessionState.CLOSED));
                flowableEmitter.onComplete();
            }

            @Override // android.hardware.camera2.CameraOfflineSession.CameraOfflineSessionCallback
            public void onError(@NonNull CameraOfflineSession cameraOfflineSession, int i10) {
                flowableEmitter.onNext(new OfflineSessionEvent(cameraOfflineSession, OfflineSessionState.ERROR, i10));
                flowableEmitter.onComplete();
            }

            @Override // android.hardware.camera2.CameraOfflineSession.CameraOfflineSessionCallback
            public void onIdle(@NonNull CameraOfflineSession cameraOfflineSession) {
                flowableEmitter.onNext(new OfflineSessionEvent(cameraOfflineSession, OfflineSessionState.IDLE));
            }

            @Override // android.hardware.camera2.CameraOfflineSession.CameraOfflineSessionCallback
            public void onReady(@NonNull CameraOfflineSession cameraOfflineSession) {
                Log.d(OfflineSessionManager.TAG, M.e(System.currentTimeMillis() - jCurrentTimeMillis, " ms", new StringBuilder("READY cost ")), new Object[0]);
                flowableEmitter.onNext(new OfflineSessionEvent(cameraOfflineSession, OfflineSessionState.READY));
            }

            @Override // android.hardware.camera2.CameraOfflineSession.CameraOfflineSessionCallback
            public void onSwitchFailed(@NonNull CameraOfflineSession cameraOfflineSession) {
                flowableEmitter.onNext(new OfflineSessionEvent(cameraOfflineSession, OfflineSessionState.SWITCH_FAILED));
                flowableEmitter.onComplete();
            }
        });
        LogK.d(TAG, "switchToOffline: session = " + cameraOfflineSessionSwitchToOffline + ", timeStamp = " + j10 + " switchToOffline cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        if (cameraOfflineSessionSwitchToOffline == null) {
            flowableEmitter.onError(new IllegalStateException("switchToOffline return null"));
        } else {
            this.mSessionMaps.put(cameraOfflineSessionSwitchToOffline, new SessionEntry(j10, false, false));
            sendCheckTimeout(cameraOfflineSessionSwitchToOffline);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void preProcessOfflineEvent(OfflineSessionEvent offlineSessionEvent) {
        CameraOfflineSession cameraOfflineSession = offlineSessionEvent.mSession;
        int i10 = AnonymousClass3.$SwitchMap$com$xiaomi$camera$mivi$mtk$OfflineSessionManager$OfflineSessionState[offlineSessionEvent.mState.ordinal()];
        if (i10 == 1) {
            LogK.d(TAG, "preProcessOfflineEvent: READY " + cameraOfflineSession);
            removeCheckTimeoutTaskMessage(cameraOfflineSession);
            updateOfflineSession(cameraOfflineSession);
            if (isNeedDelayCloseSession(cameraOfflineSession)) {
                Log.d(TAG, "preProcessOfflineEvent: close offlineSession, because all pictures come back", new Object[0]);
                cameraOfflineSession.close();
                return;
            }
            return;
        }
        if (i10 == 2) {
            LogK.d(TAG, "preProcessOfflineEvent: IDLE " + cameraOfflineSession);
            return;
        }
        if (i10 == 3) {
            LogK.d(TAG, "preProcessOfflineEvent: CLOSED " + cameraOfflineSession);
            this.mSessionMaps.remove(offlineSessionEvent.mSession);
            setSwitchToOffline(isSessionOffline() ^ true);
            return;
        }
        if (i10 == 4) {
            LogK.d(TAG, "preProcessOfflineEvent: SWITCH FAILED " + cameraOfflineSession);
            this.mSessionMaps.remove(offlineSessionEvent.mSession);
            setSwitchToOffline(isSessionOffline() ^ true);
            return;
        }
        if (i10 != 5) {
            return;
        }
        LogK.d(TAG, "preProcessOfflineEvent: ERROR, status=" + offlineSessionEvent.mErrorStatus + "session = " + cameraOfflineSession);
        if (isSessionReady()) {
            Log.d(TAG, "preProcessOfflineEvent: close offlineSession", new Object[0]);
            cameraOfflineSession.close();
        } else {
            Log.d(TAG, "preProcessOfflineEvent: session not ready, ignore session close", new Object[0]);
            this.mSessionMaps.remove(offlineSessionEvent.mSession);
        }
        setSwitchToOffline(!isSessionOffline());
    }

    private void removeCheckTimeoutTaskMessage(CameraOfflineSession cameraOfflineSession) {
        Handler handler;
        if (!this.mWorkThread.isAlive() || (handler = this.mHandler) == null) {
            return;
        }
        handler.removeMessages(1, cameraOfflineSession);
    }

    private void sendCheckTimeout(CameraOfflineSession cameraOfflineSession) {
        Handler handler;
        if (!this.mWorkThread.isAlive() || (handler = this.mHandler) == null) {
            return;
        }
        this.mHandler.sendMessageDelayed(handler.obtainMessage(1, cameraOfflineSession), 4500L);
    }

    private void updateOfflineSession(CameraOfflineSession cameraOfflineSession) {
        for (Map.Entry<CameraOfflineSession, SessionEntry> entry : this.mSessionMaps.entrySet()) {
            if (entry.getKey() == cameraOfflineSession) {
                Log.d(TAG, "updateOfflineSession: changed to ready, timeStamp=" + entry.getValue().getSessionFlag(), new Object[0]);
                entry.getValue().setReady();
            }
        }
    }

    public boolean isExitCamera() {
        return this.mIsExitCamera;
    }

    public boolean isOfflineSessionAllClosed() {
        return this.mSessionMaps.size() == 0;
    }

    public boolean isSessionOffline() {
        return this.mSessionMaps.size() == 0 || isSessionReady();
    }

    public synchronized boolean isSwitchToOffline() {
        return this.mIsSwitchToOffline;
    }

    public void setExitCamera(boolean z4) {
        this.mIsExitCamera = z4;
    }

    public void setOfflineStateListener(OfflineStateListener offlineStateListener) {
        this.mOfflineStateListener = offlineStateListener;
    }

    public synchronized void setSwitchToOffline(boolean z4) {
        OfflineStateListener offlineStateListener;
        try {
            if (this.mIsSwitchToOffline != z4 && (offlineStateListener = this.mOfflineStateListener) != null) {
                offlineStateListener.onOfflineChanged(z4);
            }
            this.mIsSwitchToOffline = z4;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public Flowable<OfflineSessionState> switchToOffline(final CameraCaptureSession cameraCaptureSession, final List<Surface> list, final Executor executor, final long j10) {
        return Flowable.create(new FlowableOnSubscribe() { // from class: com.xiaomi.camera.mivi.mtk.c
            @Override // io.reactivex.FlowableOnSubscribe
            public final void subscribe(FlowableEmitter flowableEmitter) throws Exception {
                this.f18480a.lambda$switchToOffline$0(cameraCaptureSession, list, executor, j10, flowableEmitter);
            }
        }, BackpressureStrategy.BUFFER).doOnNext(new Consumer() { // from class: com.xiaomi.camera.mivi.mtk.d
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                this.f18482a.preProcessOfflineEvent((OfflineSessionManager.OfflineSessionEvent) obj);
            }
        }).map(new e());
    }

    public void tryCloseOfflineSession(long j10) {
        for (Map.Entry<CameraOfflineSession, SessionEntry> entry : this.mSessionMaps.entrySet()) {
            if (entry.getValue().getSessionFlag() == j10) {
                if (entry.getValue().isReady()) {
                    LogK.d(TAG, "tryCloseOfflineSession: timeStamp=" + j10);
                    try {
                        entry.getKey().close();
                    } catch (Exception e) {
                        Log.e(TAG, S.h(e, new StringBuilder("tryCloseOfflineSession: ")), new Object[0]);
                    }
                } else {
                    Log.d(TAG, "tryCloseOfflineSession: session not ready, need delay close in onReady", new Object[0]);
                    entry.getValue().setDelayCloseSession();
                }
            }
        }
    }
}
