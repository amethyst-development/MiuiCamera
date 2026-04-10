package com.xiaomi.camera.mivi;

import A.C0589l2;
import A.D1;
import A.RunnableC0648x2;
import A.W2;
import A.X3;
import Bg.l;
import F3.f;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Process;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.Trace;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.xiaomi.camera.imagecodec.impl.VirtualCameraReprocessor;
import com.xiaomi.camera.mivi.qcom.ImageReceiverExecutor;
import com.xiaomi.camera.mivi.qcom.bean.CallbackDataMetadataKey;
import com.xiaomi.camera.mivi.qcom.bean.RequestData;
import com.xiaomi.camera.mivi.util.LogPrefixUtil;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import l0.C2862b;
import l4.C;
import l4.D;
import m0.C2940b;
import org.json.JSONObject;
import q0.C3170a;
import vendor.xiaomi.hardware.aidlbgservice.CallbackData;
import vendor.xiaomi.hardware.aidlbgservice.CallbackInfo;
import vendor.xiaomi.hardware.aidlbgservice.Image;
import vendor.xiaomi.hardware.aidlbgservice.a;
import vendor.xiaomi.hardware.aidlbgservice.b;

/* JADX INFO: loaded from: classes5.dex */
public class AidlBGServiceClient {
    private static final String AIDL_BG_SERVICE = "vendor.xiaomi.hardware.aidlbgservice.IBGService/default";
    private static final int BACKGROUND_START_DELAY_TIME_MS = 1000;
    private static final String KEY_TIMESTAMP = "forceDeleteTimeStamp";
    private static final int MAX_RETRY_COUNT = 15;
    private static final int RECLAIM_MEMORY = 0;
    private static final String TAG = "BGServiceClient";
    private volatile vendor.xiaomi.hardware.aidlbgservice.a mBGService;
    private String mCapabilities;
    private volatile boolean mConnected;
    private final Handler mHandler;
    private ImageReceiverExecutor mImageReceiverExecutor;
    private boolean mIsInitCamera;
    private boolean mIsInitMIVI;
    private int mMiviBgServiceId;
    private final AtomicInteger mRetryCount;
    private final Runnable mServiceBindTask;

    public static final class Holder {
        public static final AidlBGServiceClient INSTANCE = new AidlBGServiceClient(0);

        private Holder() {
        }
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.xiaomi.camera.mivi.AidlBGServiceClient.<init>():void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ AidlBGServiceClient(int i10) {
        this();
    }

    private void bindServiceLocked() {
        vendor.xiaomi.hardware.aidlbgservice.a aVar;
        IBinder service = ServiceManager.getService(AIDL_BG_SERVICE);
        if (service == null) {
            Log.e(TAG, "initService: vendor.xiaomi.hardware.aidlbgservice.IBGService/default service daemon binder failed!", new Object[0]);
            reBindService();
            return;
        }
        Log.d(TAG, "initServiceLocked: binder: " + service, new Object[0]);
        int i10 = a.AbstractBinderC0420a.f29439a;
        IInterface iInterfaceQueryLocalInterface = service.queryLocalInterface(vendor.xiaomi.hardware.aidlbgservice.a.f29438O);
        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof vendor.xiaomi.hardware.aidlbgservice.a)) {
            a.AbstractBinderC0420a.C0421a c0421a = new a.AbstractBinderC0420a.C0421a();
            c0421a.f29440a = service;
            aVar = c0421a;
        } else {
            aVar = (vendor.xiaomi.hardware.aidlbgservice.a) iInterfaceQueryLocalInterface;
        }
        this.mBGService = aVar;
        if (this.mBGService == null) {
            Log.e(TAG, "initService: IBGService AIDL daemon interface failed!", new Object[0]);
            reBindService();
        } else {
            registerServiceDiedListener();
            this.mConnected = true;
            MIVICaptureManager.setMIVIBinderDied(false);
            Log.d(TAG, "initService: IBGService AIDL daemon interface is bind success!", new Object[0]);
        }
    }

    @NonNull
    public static AidlBGServiceClient getInstance() {
        return Holder.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleFailedCase(String str) {
        l.u(Schedulers.io(), new W2(str, 20));
    }

    private void initAfterConnected() {
        if (this.mCapabilities != null) {
            Log.w(TAG, "initAfterConnected: setCapabilities: ", new Object[0]);
            setCapabilities(this.mCapabilities);
            this.mCapabilities = null;
        }
        if (this.mIsInitMIVI) {
            Log.w(TAG, "initAfterConnected: has already init MIVI", new Object[0]);
        } else if (!MIVISDKConfig.getInstance().isMainProcess()) {
            Log.w(TAG, "initAfterConnected: not in main process", new Object[0]);
        } else {
            this.mIsInitMIVI = true;
            this.mHandler.post(new RunnableC0648x2(this, 21));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$handleFailedCase$3(String str) {
        try {
            long j10 = new JSONObject(str).getLong(KEY_TIMESTAMP);
            Log.d(TAG, "handleFailedCase：timestamp: " + j10, new Object[0]);
            for (C2940b c2940b : C2862b.b().r()) {
                if (c2940b.f24013r == j10) {
                    Log.i(TAG, "handleFailedCase: " + c2940b.d, new Object[0]);
                    C.C(new File(c2940b.f24005j), MIVICaptureManager.SMALL_REASON_TIMEOUT);
                    C3170a.c(MIVISDKConfig.getInstance().getContext(), c2940b);
                    return;
                }
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initAfterConnected$2() {
        Log.i(TAG, "initAfterConnected: ", new Object[0]);
        if (MIVISDKConfig.getInstance().isSupportMIVI2()) {
            ImageReceiverExecutor imageReceiverExecutor = new ImageReceiverExecutor(MIVISDKConfig.getInstance().getContext());
            this.mImageReceiverExecutor = imageReceiverExecutor;
            this.mIsInitCamera = imageReceiverExecutor.init();
            if (!MIVISDKConfig.getInstance().isSupportMIVI3OutputJpeg()) {
                VirtualCameraReprocessor.sInstance.get().init(MIVISDKConfig.getInstance().getContext());
            }
            Log.i(TAG, "initAfterConnected: mCameraInited = " + this.mIsInitCamera, new Object[0]);
            this.mImageReceiverExecutor.start();
        }
        registerCallback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1() {
        if (isConnected()) {
            Log.d(TAG, "startBindBGService: already start!", new Object[0]);
            return;
        }
        Trace.beginSection("startBindBGService");
        bindServiceLocked();
        Trace.endSection();
        if (isConnected()) {
            initAfterConnected();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$registerServiceDiedListener$0() {
        Log.e(TAG, "binderDied: camera provider progress died", new Object[0]);
        this.mConnected = false;
        this.mIsInitMIVI = false;
        this.mIsInitCamera = false;
        this.mRetryCount.set(0);
        MIVICaptureManager.setSnapshotAvailability(1);
        MIVICaptureManager.setMIVIBinderDied(true);
        reBindService();
        if (!MIVISDKConfig.getInstance().isEnableUfsform()) {
            MIVICaptureManager.clearAllParallelTaskDataAndSaveTaskByProviderDied();
        }
        D dB = D.b();
        dB.b = 0;
        Log.d("ThumbnailClearExecutor", "setMiviBgServiceId: " + dB.b, new Object[0]);
    }

    private void reBindService() {
        if (this.mRetryCount.getAndIncrement() < 15) {
            Log.d(TAG, "reBindService: retry times > " + this.mRetryCount, new Object[0]);
            this.mHandler.postDelayed(this.mServiceBindTask, ((long) (this.mRetryCount.get() + 1)) * 50);
        }
    }

    private void registerCallback() {
        Log.d(TAG, "setEventCallback: E", new Object[0]);
        try {
            final int iMyPid = Process.myPid();
            this.mMiviBgServiceId = this.mBGService.j0(iMyPid, new b.a() { // from class: com.xiaomi.camera.mivi.AidlBGServiceClient.1
                private void reclaimMemoryForCamera(int i10) {
                    int i11 = L.f15593a;
                    int i12 = f.T().f2680a.f2662a;
                    long j10 = i11;
                    Method method = N9.f.f5713j;
                    if (method != null) {
                        try {
                            method.invoke(null, Long.valueOf(j10), Integer.valueOf(i12), Integer.valueOf(i10));
                            return;
                        } catch (ClassCastException | IllegalAccessException | IllegalArgumentException | NullPointerException | InvocationTargetException e) {
                            Log.e("CameraOptManager", "reclaimMemoryForCamera3 invoke error:", e);
                            return;
                        }
                    }
                    Class<?> cls = N9.f.f5710g;
                    if (cls != null) {
                        try {
                            Class cls2 = Long.TYPE;
                            Class cls3 = Integer.TYPE;
                            Method declaredMethod = cls.getDeclaredMethod("reclaimMemoryForCamera", cls2, cls3, cls3);
                            N9.f.f5713j = declaredMethod;
                            declaredMethod.invoke(null, Long.valueOf(j10), Integer.valueOf(i12), Integer.valueOf(i10));
                        } catch (ClassCastException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | NullPointerException | SecurityException | InvocationTargetException e2) {
                            Log.e("CameraOptManager", "Failed to reclaimMemoryForCamera3 ", e2);
                        }
                    }
                }

                @Override // vendor.xiaomi.hardware.aidlbgservice.b
                public String getInterfaceHash() {
                    return "";
                }

                @Override // vendor.xiaomi.hardware.aidlbgservice.b
                public int getInterfaceVersion() {
                    return 0;
                }

                @Override // vendor.xiaomi.hardware.aidlbgservice.b
                public String notifyCallback(CallbackData callbackData) {
                    AidlBGServiceClient.this.initMockCamera();
                    RequestData requestDataOpt = RequestData.opt(callbackData);
                    String metadataValueOf = requestDataOpt.getMetadataValueOf(CallbackDataMetadataKey.JPEG_NAME);
                    String prefix = LogPrefixUtil.getPrefix(metadataValueOf);
                    for (Image image : callbackData.f29431g) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(LogPrefixUtil.getPrefix("CAPTURE", 9, metadataValueOf));
                        Locale locale = Locale.ENGLISH;
                        int i10 = image.f29436a;
                        int i11 = image.b;
                        int i12 = image.f29437c;
                        int i13 = callbackData.f29429c;
                        StringBuilder sbB = C0589l2.b(i10, i11, "notifyCallback:imageData: imageFormat: ", ", width: ", ", height: ");
                        sbB.append(i12);
                        sbB.append(", frameNumber: ");
                        sbB.append(i13);
                        sb2.append(sbB.toString());
                        Log.i(AidlBGServiceClient.TAG, sb2.toString(), new Object[0]);
                    }
                    if (AidlBGServiceClient.this.mImageReceiverExecutor != null) {
                        AidlBGServiceClient.this.mImageReceiverExecutor.submitToList(requestDataOpt, prefix);
                    }
                    return String.valueOf(iMyPid);
                }

                @Override // vendor.xiaomi.hardware.aidlbgservice.b
                public String notifyCallbackInfo(CallbackInfo callbackInfo) {
                    if (callbackInfo == null) {
                        return "Warning: The instance of CallbackInfo is null";
                    }
                    if (!MIVISDKConfig.getInstance().isMiuiCamera()) {
                        return "Warning: Current App not MiuiCamera";
                    }
                    if (!MIVISDKConfig.getInstance().isSupportMIVI3OutputJpeg()) {
                        reclaimMemoryForCamera(callbackInfo.f29434a);
                        return "Succeed";
                    }
                    if (callbackInfo.d != 0) {
                        return "Succeed";
                    }
                    reclaimMemoryForCamera(callbackInfo.f29434a);
                    return "Succeed";
                }

                @Override // vendor.xiaomi.hardware.aidlbgservice.b
                public String notifySnapshotAvailability(int i10) {
                    MIVICaptureManager.setSnapshotAvailability(i10);
                    Log.d(AidlBGServiceClient.TAG, "notifySnapshotAvailability " + i10, new Object[0]);
                    return String.valueOf(iMyPid);
                }

                @Override // vendor.xiaomi.hardware.aidlbgservice.b
                public String onCaptureCompleted(String str, int i10, String str2) {
                    Log.i(AidlBGServiceClient.TAG, LogPrefixUtil.getPrefix("CAPTURE", 5, str) + "onCaptureCompleted: frameNumber: " + i10, new Object[0]);
                    MIVICaptureManager.notifyCaptureCompleted(str, (long) i10);
                    return String.valueOf(iMyPid);
                }

                @Override // vendor.xiaomi.hardware.aidlbgservice.b
                public String onCaptureFailed(String str, int i10, String str2) {
                    Log.e(AidlBGServiceClient.TAG, LogPrefixUtil.getPrefix(str) + "onCaptureFailed:frameNumber: " + i10, new Object[0]);
                    if (TextUtils.isEmpty(str2) || !str2.contains(AidlBGServiceClient.KEY_TIMESTAMP)) {
                        long j10 = i10;
                        if (TextUtils.isEmpty(str2)) {
                            str2 = MIVICaptureManager.SMALL_REASON_CAPTURE_FAILED;
                        }
                        MIVICaptureManager.notifyCaptureFailed(str, j10, str2);
                    } else {
                        AidlBGServiceClient.handleFailedCase(str2);
                    }
                    return String.valueOf(iMyPid);
                }
            });
            Log.i(TAG, "setEventCallback: mivi bg service id > " + this.mMiviBgServiceId, new Object[0]);
            D dB = D.b();
            dB.b = this.mMiviBgServiceId;
            Log.d("ThumbnailClearExecutor", "setMiviBgServiceId: " + dB.b, new Object[0]);
            Log.d(TAG, "setEventCallback: X", new Object[0]);
        } catch (RemoteException e) {
            this.mIsInitMIVI = false;
            Log.e(TAG, "setEventCallback: ", e);
        }
    }

    private void registerServiceDiedListener() {
        try {
            this.mBGService.asBinder().linkToDeath(new IBinder.DeathRecipient() { // from class: com.xiaomi.camera.mivi.a
                @Override // android.os.IBinder.DeathRecipient
                public final void binderDied() {
                    this.f18473a.lambda$registerServiceDiedListener$0();
                }
            }, 0);
        } catch (RemoteException e) {
            Log.w(TAG, "registerServiceDiedListener: ", e);
        }
    }

    private void startServiceInner() {
        if (this.mHandler.hasCallbacks(this.mServiceBindTask)) {
            Log.d(TAG, "startServiceIfNeed: remove pending task", new Object[0]);
            this.mHandler.removeCallbacks(this.mServiceBindTask);
        }
        this.mServiceBindTask.run();
    }

    public int getMiviBgServiceId() {
        return this.mMiviBgServiceId;
    }

    public void initMockCamera() {
        ImageReceiverExecutor imageReceiverExecutor;
        f.T();
        if (this.mIsInitCamera || this.mHandler == null || (imageReceiverExecutor = this.mImageReceiverExecutor) == null) {
            return;
        }
        this.mIsInitCamera = imageReceiverExecutor.init();
        Log.i(TAG, "initMockCamera: mCameraInited = " + this.mIsInitCamera, new Object[0]);
    }

    public boolean isConnected() {
        return this.mConnected;
    }

    public void notifyCameraInitialized() {
        if (MIVISDKConfig.getInstance().isSupportInfinityQuickSnapshot()) {
            Log.d(TAG, "initAfterConnected: clear recognizable departed save task and send timeout task.", new Object[0]);
            D dB = D.b();
            dB.getClass();
            l.u(Schedulers.io(), new X3(dB, 24));
            MIVICaptureManager.sendCheckTimeout(true, D.b().f23467a ? 0L : SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US);
            MIVICaptureManager.handleDSACTimeoutRecords();
        }
    }

    public void setCapabilities(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Log.d(TAG, "setCapabilities: strLen=" + str.length(), new Object[0]);
        if (!isConnected()) {
            this.mCapabilities = str;
            Log.d(TAG, "setCapabilities: post delay start service task", new Object[0]);
            this.mHandler.postDelayed(this.mServiceBindTask, 1000L);
            return;
        }
        try {
            Log.i(TAG, "setCapabilities", new Object[0]);
            this.mBGService.e(str);
        } catch (RemoteException e) {
            Log.e(TAG, "setCapabilities: " + e.getMessage(), e);
        }
    }

    public void setCurrentPhotoTimestamp(long j10) {
        boolean zIsConnected = isConnected();
        Log.d(TAG, "setCurrentPhotoTimestamp: timestamp: " + j10 + ", isConnected: " + zIsConnected, new Object[0]);
        if (zIsConnected) {
            try {
                this.mBGService.q(Process.myPid(), j10);
            } catch (RemoteException e) {
                Log.e(TAG, "setCurrentPhotoTimestamp: ", e);
            }
        }
    }

    public void setPhotoSaveCompleted(long j10) {
        boolean zIsConnected = isConnected();
        Log.d(TAG, "setPhotoSaveCompleted: timestamp: " + j10 + ", isConnected: " + zIsConnected, new Object[0]);
        if (zIsConnected) {
            try {
                this.mBGService.c(j10);
            } catch (RemoteException e) {
                Log.e(TAG, "setPhotoSaveCompleted: ", e);
            }
        }
    }

    public void startServiceIfNeed() {
        Log.d(TAG, "startServiceIfNeed: 1", new Object[0]);
        if (!isConnected()) {
            startServiceInner();
        } else {
            Log.d(TAG, "startServiceIfNeed: already start!", new Object[0]);
            initAfterConnected();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private AidlBGServiceClient() {
        this.mRetryCount = new AtomicInteger(0);
        this.mServiceBindTask = new D1(this, 27);
        HandlerThread handlerThread = new HandlerThread("BGServiceClientThread");
        handlerThread.start();
        this.mHandler = new Handler(handlerThread.getLooper());
    }
}
