package com.android.camera.features.mode.pro.rec;

import A.B2;
import A.C0534a2;
import A.C0598n1;
import A.C0644w3;
import A.O;
import A.RunnableC0640w;
import A.W;
import A.W2;
import A.X3;
import A3.C0707m;
import A3.F;
import A3.H;
import Bg.l;
import Eg.V;
import Ge.a;
import H0.e;
import P5.AbstractC0984a;
import S3.g;
import V1.p;
import V3.B;
import V3.InterfaceC1070g;
import V3.InterfaceC1087o0;
import V3.InterfaceC1097u;
import V3.InterfaceC1103x;
import V3.j1;
import Y1.d;
import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.media.AudioSystem;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import b0.A0;
import b0.E0;
import b0.U;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.VideoBase;
import com.android.camera.module.video.D;
import com.android.camera.module.video.ProVideoModule;
import com.android.camera.module.video.j;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import d3.i;
import e0.q;
import f0.s0;
import io.reactivex.schedulers.Schedulers;
import j3.C2791b;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import nb.h;
import s3.C3305a;
import w7.C3594c;
import y9.g;

/* JADX INFO: loaded from: classes2.dex */
public class ProRecModule extends ProVideoModule implements InterfaceC1103x {
    public static final int HANDLE_CAST_MSG_TIMEOUT = 1000;
    private static final int STATE_DELAY_TIME = 200;
    private static final String TAG = "ProRecModule";
    private static final int WIFI_DISCONNECT_TIMEOUT = 3000;
    String mAlgoStatus;
    private ConnectivityManager mConnectivityManager;
    String mFocusType;
    private g mStreamMetadata;
    private ConnectivityManager.NetworkCallback mWiFiStateCallback;
    private final Object mStreamMetadataLock = new Object();
    private boolean isWifiLostWhenRecording = false;
    private int mNextRecordUpdateTime = 40;
    private boolean mNeedCinematicLockTip = true;
    private boolean mNeedCinematicUnlockTip = true;
    private boolean mHasDoubleTaped = false;
    private final Runnable mStopTask = new a(this);
    private final Runnable mSendStreamMetadataTask = new W2(this, 12);

    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<ProRecModule> f13206a;

        public a(ProRecModule proRecModule) {
            this.f13206a = new WeakReference<>(proRecModule);
        }

        @Override // java.lang.Runnable
        public final void run() {
            WeakReference<ProRecModule> weakReference = this.f13206a;
            if (weakReference.get() == null) {
                Log.w(ProRecModule.TAG, "module is null, returning.", new Object[0]);
                return;
            }
            FragmentActivity activity = weakReference.get().getActivity();
            if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            j1.impl().ifPresent(new d(6));
            InterfaceC1097u.impl().ifPresent(new i(1));
        }
    }

    public static final class b extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<ProRecModule> f13207a;

        public b(ProRecModule proRecModule) {
            this.f13207a = new WeakReference<>(proRecModule);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(@NonNull Network network) {
            ProRecModule proRecModule = this.f13207a.get();
            if (proRecModule == null) {
                Log.w(ProRecModule.TAG, "onAvailable: module is null, returning.", new Object[0]);
                return;
            }
            Log.d(ProRecModule.TAG, "WiFi connection onAvailable: ", new Object[0]);
            if (((BaseModule) proRecModule).mHandler.hasCallbacks(proRecModule.mStopTask)) {
                ((BaseModule) proRecModule).mHandler.removeCallbacks(proRecModule.mStopTask);
            }
            proRecModule.isWifiLostWhenRecording = false;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(@NonNull Network network) {
            ProRecModule proRecModule = this.f13207a.get();
            if (proRecModule == null) {
                Log.w(ProRecModule.TAG, "onLost: module is null, returning.", new Object[0]);
                return;
            }
            Log.d(ProRecModule.TAG, "WiFi connection lost: " + network, new Object[0]);
            ((BaseModule) proRecModule).mHandler.postDelayed(proRecModule.mStopTask, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            s0.f21930K = true;
            if (proRecModule.isRecording() || proRecModule.isRecordingPaused()) {
                proRecModule.isWifiLostWhenRecording = true;
            }
        }
    }

    private VideoBase.e getTagsListener(VideoBase.e eVar) {
        return new e(this, eVar);
    }

    private void initStreamMetadata() {
        int i10 = this.mUserRecordSetting.b;
        int i11 = D.i(getActualCameraId());
        Log.d(TAG, B2.e(i10, i11, "CamcorderProfile: quality = ", ", fps = "), new Object[0]);
        synchronized (this.mStreamMetadataLock) {
            g gVar = new g();
            this.mStreamMetadata = gVar;
            gVar.b(i10, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getTagsListener$9(VideoBase.e eVar, List list) {
        if (eVar != null) {
            list.add(new C2791b.a("com.xiaomi.pro_video", null, C2791b.b(this.mUserRecordSetting.f15722z)));
            list.add(new C2791b.a("com.xiaomi.cinemaster", null, C2791b.b(this.mUserRecordSetting.f15722z)));
            v.z(this.mModuleIndex);
            eVar.a(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$new$0() {
        boolean zIsRecording = isRecording();
        Log.d(TAG, O.b("sendStreamMetadata: recording ", zIsRecording), new Object[0]);
        synchronized (this.mStreamMetadataLock) {
            try {
                g gVar = this.mStreamMetadata;
                if (gVar != null) {
                    gVar.d = zIsRecording;
                    sendStreamMetadata(gVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$onBackPressed$10(InterfaceC1097u interfaceC1097u) {
        if (interfaceC1097u.handleExitRequest(false)) {
            return Boolean.TRUE;
        }
        if (!interfaceC1097u.isBottomShow()) {
            return Boolean.valueOf(interfaceC1097u.hideGuide());
        }
        interfaceC1097u.hidePopupBottom();
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCineMonitorStateChanged$7(Bundle bundle) {
        int i10 = 0;
        String str = h.f26751a;
        int i11 = bundle.getInt("com.xiaomi.camera.rcs.sessionState", -1);
        String string = bundle.getString("session_client_url");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        InterfaceC1097u.impl().ifPresent(new com.android.camera.features.mode.pro.rec.b(string, i11 == 2 ? 1 : 0, i10));
        updateAutoHibernationState();
    }

    private /* synthetic */ void lambda$onDoubleTap$12(Rect rect, AbstractC0984a abstractC0984a) {
        abstractC0984a.V0(rect, this.mModuleIndex, (byte) 2);
    }

    private /* synthetic */ void lambda$onSingleTapUp$11(Rect rect, boolean z4, AbstractC0984a abstractC0984a) {
        abstractC0984a.V0(rect, this.mModuleIndex, (byte) (z4 ? 3 : 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setOrientationParameter$13() {
        this.mCameraManager.N().y(((C3305a) this.mAppStateMgr).f28147c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setOrientationParameter$14() {
        AudioSystem.setParameters("video_rotation=" + ((C3305a) this.mAppStateMgr).f28147c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$setVideoCastStateImpl$8(InterfaceC1097u interfaceC1097u) {
        int monitorCount = interfaceC1097u.getMonitorCount();
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_multi_link_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Nb.b(0, monitorCount));
        iVar.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String lambda$updateExposureTime$3(A0 a02) {
        q qVarF = Z.a.f();
        return a02.getComponentValue(qVarF.B(qVarF.f21573r));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$updateExposureTime$4(String str, AbstractC0984a abstractC0984a) {
        abstractC0984a.L0(Z.a.i().f21954u);
        abstractC0984a.B0(Long.parseLong(str));
    }

    private void registerWifiState() {
        this.mConnectivityManager = (ConnectivityManager) Global.getContext().getSystemService(ConnectivityManager.class);
        if (this.mWiFiStateCallback == null) {
            this.mWiFiStateCallback = new b(this);
        }
        ConnectivityManager connectivityManager = this.mConnectivityManager;
        if (connectivityManager != null) {
            try {
                connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), this.mWiFiStateCallback);
            } catch (Exception e) {
                Log.d(TAG, W.d(e, "registerWifiState: "), new Object[0]);
            }
        }
    }

    private void sendStreamMetadata(g gVar) {
        if (this.mCallback == null || gVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putByteArray("video_stream_header_ext", gVar.a());
        this.mCallback.K9(bundle);
    }

    /* JADX DEBUG: Method merged with bridge method: lambda$onVideoCastStateChanged$5(Landroid/os/Bundle;)V */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setVideoCastStateImpl, reason: merged with bridge method [inline-methods] */
    public void lambda$onVideoCastStateChanged$5(Bundle bundle) {
        if (this.mHandler.hasMessages(76)) {
            Log.d(TAG, "setVideoCastStateImpl: discard control state msg", new Object[0]);
            return;
        }
        this.mHandler.sendEmptyMessageDelayed(76, 1000L);
        String str = h.f26751a;
        int i10 = bundle.getInt("com.xiaomi.camera.rcs.recordingState", 0);
        Log.d(TAG, C0644w3.i("setVideoCastStateImpl: ", i10), new Object[0]);
        if (i10 != 1) {
            if (i10 == 4) {
                stopVideoRecording(false);
            }
        } else {
            if (isRecording()) {
                return;
            }
            startVideoRecording();
            InterfaceC1097u.impl().ifPresent(new P.a(11));
        }
    }

    private void unRegisterWifiState() {
        ConnectivityManager connectivityManager = this.mConnectivityManager;
        if (connectivityManager != null) {
            try {
                connectivityManager.unregisterNetworkCallback(this.mWiFiStateCallback);
            } catch (Exception e) {
                Log.d(TAG, W.d(e, "unRegisterWifiState: "), new Object[0]);
            }
        }
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void appendModuleExternalASD(B3.b bVar) {
        super.appendModuleExternalASD(bVar);
        v.z(this.mModuleIndex);
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public void applyTags(@NonNull VideoBase.e eVar) {
        super.applyTags(getTagsListener(eVar));
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canDragOutSuspendButton() {
        return false;
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkDragBurstEnable(float f10, float f11, boolean z4) {
        return false;
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkSnapClickValid() {
        return true;
    }

    @Override // V3.InterfaceC1103x
    public void enableResetTouchAf(boolean z4) {
        if (!z4 || this.mOnlyAfLocked) {
            return;
        }
        this.mCameraManager.I0().v0(z4);
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.BaseModule
    public void enterAutoHibernation() {
        super.enterAutoHibernation();
        this.mNextRecordUpdateTime = 1000;
        String str = j.f15768h;
        j.b.f15774a.b();
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.BaseModule, com.android.camera.module.J
    public void exitAutoHibernation() {
        if (((C3305a) this.mAppStateMgr).f28148f) {
            this.mNextRecordUpdateTime = 40;
            String str = j.f15768h;
            j.b.f15774a.c();
            this.mHandler.removeMessages(42);
            this.mHandler.sendEmptyMessageDelayed(42, this.mNextRecordUpdateTime);
        }
        super.exitAutoHibernation();
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getCaptureStartTime() {
        return -1L;
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.BaseModule
    @NonNull
    public a.j getColorSpaceDescriptionInner() {
        return getVideoModuleColorSpace();
    }

    @Override // com.android.camera.module.VideoModule
    public long getNextUpdateDelay(String str) {
        long j10 = this.mNextRecordUpdateTime;
        if (this.mUserRecordSetting.j()) {
            return j10;
        }
        if (!"fast".equals(this.mUserRecordSetting.e) && !VideoBase.VIDEO_MODE_FILM_EXPOSUREDELAY.equals(this.mUserRecordSetting.e)) {
            return j10;
        }
        str.equals(this.mRecordRuntimeInfo.d);
        return j;
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean isCineNeedStartStream() {
        return true;
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isDownCapturing() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean isInTapableRect(int i10, int i11) {
        Rect rectS = this.mModuleStateMgr.s();
        if (rectS != null) {
            return V.f(rectS, judgeTapableRectByUiStyle()).contains(i10, i11);
        }
        return false;
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean isReceiveDoubleTap() {
        return v.A();
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, V3.R0, com.android.camera.module.J, fb.InterfaceC2586a
    public boolean isRecording() {
        Optional<InterfaceC1097u> optionalImpl = InterfaceC1097u.impl();
        return (optionalImpl.isPresent() && optionalImpl.get().isClientVisible()) ? optionalImpl.get().isRemoteRecoding() : super.isRecording();
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase
    public void lockAEAF() {
        v.z(this.mModuleIndex);
        super.lockAEAF();
    }

    @Override // com.android.camera.module.BaseModule
    public boolean needFaceDetection() {
        if (!super.needFaceDetection()) {
            return false;
        }
        v.z(this.mModuleIndex);
        return true;
    }

    @Override // V3.InterfaceC1103x
    public boolean needLockTip() {
        return this.mNeedCinematicLockTip;
    }

    @Override // V3.InterfaceC1103x
    public boolean needUnlockTip() {
        return this.mNeedCinematicUnlockTip && this.mHasDoubleTaped;
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        v.z(this.mModuleIndex);
        if (v.w()) {
            registerWifiState();
        }
        this.mNeedCinematicLockTip = true;
        this.mNeedCinematicUnlockTip = true;
        this.mHasDoubleTaped = false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onBackPressed() {
        Log.d(TAG, "onBackPressed", new Object[0]);
        return this.mRecordRuntimeInfo.f15799f ? super.onBackPressed() : ((Boolean) InterfaceC1097u.impl().map(new C0598n1(13)).orElse(Boolean.FALSE)).booleanValue() || super.onBackPressed();
    }

    public void onCineMonitorHandleCameraParamRequest() {
        synchronized (this.mStreamMetadataLock) {
            try {
                g gVar = this.mStreamMetadata;
                if (gVar != null) {
                    sendStreamMetadata(gVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void onCineMonitorHandleRecordingStateRequest() {
        Log.d(TAG, "onCineMonitorHandleRecordingStateRequest: ", new Object[0]);
        this.mHandler.removeCallbacks(this.mSendStreamMetadataTask);
        this.mHandler.postDelayed(this.mSendStreamMetadataTask, 200L);
    }

    public void onCineMonitorStateChanged(Bundle bundle) {
        this.mHandler.post(new Be.d(5, this, bundle));
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z4 = false;
        if ((!isReceiveDoubleTap() && !this.mModuleStateMgr.K()) || !((E0) Z.a.a().v(E0.class)).a()) {
            return false;
        }
        if (!this.mModuleStateMgr.isPaused() && isSessionReady() && !hasCameraException() && !this.mRecordRuntimeInfo.f15800g && isInTapableRect((int) motionEvent.getX(), (int) motionEvent.getY())) {
            if (o.P(this.mModuleIndex, isRecording())) {
                return false;
            }
            z4 = true;
            if (!this.mHasDoubleTaped) {
                this.mHasDoubleTaped = true;
            }
            v.z(this.mModuleIndex);
            onDoubleTapStartTrackFocus(motionEvent);
        }
        return z4;
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ void onFocusSnapCanceled() {
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void onInactive() {
        com.android.camera.module.video.h hVar = this.mComputeRenderController;
        if (hVar != null) {
            hVar.f15764c = 0;
        }
        unRegisterWifiState();
        super.onInactive();
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, P5.AbstractC0984a.d
    public void onPreviewSessionSuccess(CameraCaptureSession cameraCaptureSession) {
        super.onPreviewSessionSuccess(cameraCaptureSession);
        if (v.w()) {
            synchronized (this.mStreamMetadataLock) {
                initStreamMetadata();
                sendStreamMetadata(this.mStreamMetadata);
            }
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onRemoteControlRequest(String str, Bundle bundle) {
        str.getClass();
        switch (str) {
            case "com.xiaomi.camera.rcs.onRequestRemoteCameraParam":
                onCineMonitorHandleCameraParamRequest();
                break;
            case "com.xiaomi.camera.rcs.onRequestRemoteState":
                onCineMonitorHandleRecordingStateRequest();
                break;
            case "com.xiaomi.camera.rcs.onVideoCastStateChanged":
                onVideoCastStateChanged(bundle);
                break;
            case "com.xiaomi.camera.rcs.onSessionStateChanged":
                onCineMonitorStateChanged(bundle);
                break;
        }
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonFocus(boolean z4, int i10) {
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onShutterDragging() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onSingleTapUp(int i10, int i11, boolean z4) {
        super.onSingleTapUp(i10, i11, z4);
        if (handleBackStackFromTapDown(i10, i11)) {
            return;
        }
        v.z(this.mModuleIndex);
    }

    @Override // com.android.camera.module.VideoModule
    @JacocoForceIgnore
    public void onStartRecorderFail() {
        super.onStartRecorderFail();
        synchronized (this.mStreamMetadataLock) {
            try {
                if (this.mStreamMetadata != null) {
                    Log.d(TAG, "onStartRecorderFail", new Object[0]);
                    g gVar = this.mStreamMetadata;
                    gVar.d = false;
                    sendStreamMetadata(gVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.android.camera.module.VideoModule
    public void onStartRecorderSucceed() {
        super.onStartRecorderSucceed();
        synchronized (this.mStreamMetadataLock) {
            try {
                if (this.mStreamMetadata != null) {
                    Log.d(TAG, "onStartRecorderSucceed", new Object[0]);
                    g gVar = this.mStreamMetadata;
                    gVar.d = true;
                    sendStreamMetadata(gVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    public void onVideoCastStateChanged(Bundle bundle) {
        this.mHandler.removeCallbacks(this.mSendStreamMetadataTask);
        this.mHandler.post(new RunnableC0640w(3, this, bundle));
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public /* bridge */ /* synthetic */ void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, S3.a
    public void registerProtocol() {
        super.registerProtocol();
        g.a.f8386a.a(InterfaceC1103x.class, this);
    }

    public void releaseCinemaster() {
        synchronized (this.mStreamMetadataLock) {
            try {
                y9.g gVar = this.mStreamMetadata;
                if (gVar != null) {
                    gVar.d = false;
                    this.mStreamMetadata = null;
                }
                this.mStreamMetadataLock.notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.mHandler.removeCallbacks(this.mSendStreamMetadataTask);
        unRegisterWifiState();
    }

    @Override // V3.InterfaceC1103x
    public void setAlgoStatus(String str) {
        this.mAlgoStatus = str;
    }

    @Override // V3.InterfaceC1103x
    public void setFocusType(String str) {
        this.mFocusType = str;
    }

    @Override // V3.InterfaceC1103x
    public void setNeedLockTip(boolean z4) {
        this.mNeedCinematicLockTip = z4;
    }

    @Override // V3.InterfaceC1103x
    public void setNeedUnlockTip(boolean z4) {
        this.mNeedCinematicUnlockTip = z4;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public void setOrientationParameter() {
        if (isDeparted()) {
            return;
        }
        if (this.mCameraManager.r() != null && ((C3305a) this.mAppStateMgr).f28147c != -1) {
            if (this.mPreviewing) {
                updatePreferenceInWorkThread(35);
            } else {
                l.u(CameraSchedulers.sCameraSetupScheduler, new F(this, 15));
            }
            l.u(Schedulers.io(), new X3(this, 13));
        }
        this.mAiAudio.f15741l = ((C3305a) this.mAppStateMgr).f28147c;
    }

    public void startCinemaster() {
        registerWifiState();
        synchronized (this.mStreamMetadataLock) {
            initStreamMetadata();
            sendStreamMetadata(this.mStreamMetadata);
        }
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public boolean stopVideoRecording(boolean z4) {
        if (!super.stopVideoRecording(z4)) {
            return false;
        }
        this.mNeedCinematicLockTip = true;
        this.mNeedCinematicUnlockTip = true;
        this.mHasDoubleTaped = false;
        InterfaceC1087o0.impl().ifPresent(new Uc.b(9));
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "M_movie_";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new X4.a(this.mFocusType, this.mAlgoStatus, this.mModuleIndex));
        iVar.d();
        Z.a.i().m("pref_cinematic_intell_dolly_is_double_click", false);
        if (this.isWifiLostWhenRecording) {
            if (v.w()) {
                Z.a.i().m("pref_cinemaster_online_state", false);
            } else {
                B.impl().ifPresent(new p(5));
            }
        }
        return true;
    }

    @Override // com.android.camera.module.video.ProVideoModule
    public boolean supportRealCinematicRatio() {
        return ((U) Z.a.a().v(U.class)).getComponentValue(this.mModuleIndex).equals("2.39x1_new");
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, S3.a
    public void unRegisterProtocol() {
        super.unRegisterProtocol();
        g.a.f8386a.b(InterfaceC1103x.class, this);
    }

    @Override // com.android.camera.module.VideoBase
    public void unlockAEAF() {
        super.unlockAEAF();
        if (this.mCameraManager.I0() != null) {
            this.mCameraManager.I0().h0(false);
        }
        this.mOnlyAfLocked = false;
    }

    public void updateAutoHibernationState() {
        Optional<InterfaceC1097u> optionalImpl = InterfaceC1097u.impl();
        boolean z4 = optionalImpl.isPresent() && optionalImpl.get().getMonitorCount() > 0;
        Z.a.i().m("pref_cinemaster_connect_state", z4);
        updateAutoHibernation();
        if (isRecording()) {
            if (z4) {
                keepAutoHibernation();
            } else {
                InterfaceC1070g.impl().ifPresent(new C0534a2(0));
                exitAutoHibernation();
            }
        }
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule
    public void updateExposureTime() {
        super.updateExposureTime();
        boolean zBooleanValue = D.l().booleanValue();
        String str = SessionDescription.SUPPORTED_SDP_VERSION;
        if (zBooleanValue) {
            str = (String) Z.a.a().t(A0.class).map(new H(10)).orElse(SessionDescription.SUPPORTED_SDP_VERSION);
        }
        this.mCameraManager.L0().ifPresent(new C0707m(str, 6));
        if (C3594c.f29863i) {
            updateFpsRange();
        }
    }

    @Override // com.android.camera.module.VideoModule
    public void updateRecordStateWhenStopRecording() {
        super.updateRecordStateWhenStopRecording();
        synchronized (this.mStreamMetadataLock) {
            try {
                if (this.mStreamMetadata != null) {
                    Log.d(TAG, "updateRecordStateWhenStopRecording", new Object[0]);
                    y9.g gVar = this.mStreamMetadata;
                    gVar.d = false;
                    sendStreamMetadata(gVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.android.camera.module.video.ProVideoModule, com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }
}
