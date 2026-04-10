package com.xiaomi.camera.mivi;

import A.RunnableC0621s0;
import A.S;
import Bg.l;
import Dj.c;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.IHwBinder;
import android.os.Process;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.imagecodec.impl.VirtualCameraReprocessor;
import com.xiaomi.camera.mivi.mtk.OfflineImageDataZipper;
import com.xiaomi.camera.mivi.qcom.ImageReceiverExecutor;
import com.xiaomi.camera.mivi.qcom.bean.RequestData;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class MIVIParallelService extends Service {
    private static final int MAX_RETRY_COUNT = 10;
    private static final String TAG = "MIVIParallelService";
    private ImageReceiverExecutor mImageReceiverExecutor;
    private final AtomicInteger mRetryCount = new AtomicInteger(0);
    private Dj.b mService;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0() {
        Log.d(TAG, "onCreate: init", new Object[0]);
        registerCallback();
        if (MIVISDKConfig.getInstance().isSupportMIVI2()) {
            ImageReceiverExecutor imageReceiverExecutor = new ImageReceiverExecutor(getApplicationContext());
            this.mImageReceiverExecutor = imageReceiverExecutor;
            imageReceiverExecutor.init();
            VirtualCameraReprocessor.sInstance.get().init(getApplicationContext());
            this.mImageReceiverExecutor.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerCallback$1(long j10) {
        LogK.d(TAG, "serviceDied: cookie >" + j10);
        MIVICaptureManager.setSnapshotAvailability(1);
        retryRegister();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: Dj.b */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.xiaomi.camera.mivi.b] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @WorkerThread
    private void registerCallback() {
        try {
            Log.i(TAG, "registerCallback: E", new Object[0]);
            Dj.b bVarD = Dj.b.d();
            this.mService = bVarD;
            if (bVarD == null) {
                Log.w(TAG, "registerCallback: get IBGService failed", new Object[0]);
                retryRegister();
                return;
            }
            this.mRetryCount.set(0);
            Log.d(TAG, "registerCallback: setEventCallback E", new Object[0]);
            LogK.d(TAG, "registerCallback: result > " + this.mService.g(Process.myPid(), new c.a() { // from class: com.xiaomi.camera.mivi.MIVIParallelService.1
                @Override // Dj.c
                public boolean notifyCallback(Dj.a aVar) {
                    LogK.d(MIVIParallelService.TAG, "notifyCallback: " + aVar);
                    MIVIParallelService.this.mImageReceiverExecutor.submitToList(RequestData.opt(aVar), "");
                    return true;
                }

                @Override // Dj.c
                public boolean notifySnapshotAvailability(int i10) {
                    MIVICaptureManager.setSnapshotAvailability(i10);
                    LogK.d(MIVIParallelService.TAG, "notifySnapshotAvailability " + i10);
                    return i10 > 0;
                }

                @Override // Dj.c
                public boolean onCaptureCompleted(String str, int i10) {
                    LogK.d(MIVIParallelService.TAG, "onCaptureCompleted:frameNumber = " + i10 + ";pictureName = " + str);
                    MIVICaptureManager.notifyCaptureCompleted(str, (long) i10);
                    if (!MIVISDKConfig.getInstance().isSupportMIVI2InMTK()) {
                        return true;
                    }
                    OfflineImageDataZipper.getInstance().sendCheckTimeoutTaskMessage();
                    return true;
                }

                @Override // Dj.c
                public boolean onCaptureFailed(String str, int i10) {
                    MIVICaptureManager.notifyCaptureFailed(str, i10, MIVICaptureManager.SMALL_REASON_CAPTURE_FAILED);
                    return true;
                }
            }));
            this.mService.f(new IHwBinder.DeathRecipient() { // from class: com.xiaomi.camera.mivi.b
                public final void serviceDied(long j10) {
                    this.f18474a.lambda$registerCallback$1(j10);
                }
            });
            Log.i(TAG, "registerCallback: X", new Object[0]);
        } catch (RemoteException | NoSuchElementException e) {
            Log.e(TAG, S.h(e, new StringBuilder("registerCallback: ")), new Object[0]);
        }
    }

    @WorkerThread
    private void retryRegister() {
        try {
            Thread.sleep(((long) (this.mRetryCount.get() + 1)) * 50);
        } catch (InterruptedException e) {
            Log.w(TAG, "retryRegister: " + e.getMessage(), new Object[0]);
        }
        if (this.mRetryCount.getAndIncrement() < 10) {
            LogK.d(TAG, "registerCallback: retry register , retry times > " + this.mRetryCount);
            registerCallback();
        }
    }

    public static void setCapabilities(@NonNull String str) {
        try {
            Dj.b bVarD = Dj.b.d();
            if (bVarD != null) {
                bVarD.e(str);
            }
        } catch (RemoteException | NoSuchElementException e) {
            Log.w(TAG, e);
        }
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        Log.d(TAG, "onBind: ", new Object[0]);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.d(TAG, "onCreate: ", new Object[0]);
        l.u(MIVISDKConfig.getInstance().getCameraWorkScheduler(), new RunnableC0621s0(this, 25));
    }

    @Override // android.app.Service
    @JacocoForceIgnore
    public void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy: ", new Object[0]);
        Dj.b bVar = this.mService;
        if (bVar != null) {
            try {
                bVar.g(Process.myPid(), null);
            } catch (RemoteException e) {
                Log.e(TAG, "onDestroy: " + e.getMessage(), new Object[0]);
            }
        }
        if (this.mImageReceiverExecutor != null) {
            VirtualCameraReprocessor.sInstance.get().deInit();
            this.mImageReceiverExecutor.release();
        }
    }
}
