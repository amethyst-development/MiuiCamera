package com.xiaomi.camera.mivi;

import A.RunnableC0650y;
import A.W;
import Fj.a;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.Trace;
import android.util.Size;
import android.view.Surface;
import com.android.camera.log.Log;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import java.util.concurrent.atomic.AtomicInteger;
import vendor.xiaomi.hardware.postprocservice.SurfaceInfo;

/* JADX INFO: loaded from: classes5.dex */
public class PostProcServiceClient {
    private static final String AIDL_POSTPROC_SERVICE = "vendor.xiaomi.hardware.postprocservice.IPostProcService/default";
    private static final int MAX_RETRY_COUNT = 15;
    private static final int MIN_DELAY_TIMES = 50;
    private static final String TAG = "PostProcServiceClient";
    private boolean isNeedConfigSurface;
    private boolean mConnected;
    private final Handler mHandler;
    private volatile Fj.a mPostProcService;
    private AtomicInteger mRetryCount;
    private Runnable mServiceBindTask;
    private Surface mSurface;
    private SurfaceInfo mSurfaceInfo;

    public static class Holder {
        public static PostProcServiceClient instance = new PostProcServiceClient(0);

        private Holder() {
        }
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.xiaomi.camera.mivi.PostProcServiceClient.<init>():void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ PostProcServiceClient(int i10) {
        this();
    }

    private void bindServiceLocked() {
        Fj.a aVar;
        IBinder service = ServiceManager.getService(AIDL_POSTPROC_SERVICE);
        if (service == null) {
            Log.e(TAG, "initService: vendor.xiaomi.hardware.postprocservice.IPostProcService/default service daemon binder failed!", new Object[0]);
            reBindService();
            return;
        }
        Log.d(TAG, "initServiceLocked: binder: " + service, new Object[0]);
        int i10 = a.AbstractBinderC0038a.f2971a;
        IInterface iInterfaceQueryLocalInterface = service.queryLocalInterface("vendor.xiaomi.hardware.postprocservice.IPostProcService");
        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof Fj.a)) {
            a.AbstractBinderC0038a.C0039a c0039a = new a.AbstractBinderC0038a.C0039a();
            c0039a.f2972a = service;
            aVar = c0039a;
        } else {
            aVar = (Fj.a) iInterfaceQueryLocalInterface;
        }
        this.mPostProcService = aVar;
        if (this.mPostProcService == null) {
            Log.e(TAG, "initService: IPostProcService AIDL daemon interface failed!", new Object[0]);
            reBindService();
            return;
        }
        registerServiceDiedListener();
        this.mConnected = true;
        if (this.isNeedConfigSurface) {
            configSurface(this.mSurfaceInfo, this.mSurface);
        }
        Log.d(TAG, "initService: IPostProcService AIDL daemon interface is bind success!", new Object[0]);
    }

    private void clear() {
        this.mSurfaceInfo = null;
        this.mSurface = null;
    }

    public static PostProcServiceClient getInstance() {
        return Holder.instance;
    }

    private boolean isConnected() {
        return this.mConnected;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        if (isConnected()) {
            Log.d(TAG, "startBindBGService: already start!", new Object[0]);
            return;
        }
        Trace.beginSection("startBindPostProcService");
        bindServiceLocked();
        Trace.endSection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerServiceDiedListener$1() {
        Log.e(TAG, "binderDied: camera provider progress died", new Object[0]);
        this.mConnected = false;
        this.mRetryCount.set(0);
        clear();
        reBindService();
    }

    private void reBindService() {
        if (this.mRetryCount.getAndIncrement() < 15) {
            Log.d(TAG, "reBindService: retry times > " + this.mRetryCount, new Object[0]);
            this.mHandler.postDelayed(this.mServiceBindTask, (long) ((this.mRetryCount.get() + 1) * 50));
        }
    }

    private void registerServiceDiedListener() {
        try {
            this.mPostProcService.asBinder().linkToDeath(new IBinder.DeathRecipient() { // from class: com.xiaomi.camera.mivi.c
                @Override // android.os.IBinder.DeathRecipient
                public final void binderDied() {
                    this.f18475a.lambda$registerServiceDiedListener$1();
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

    public void close() {
        if (isConnected()) {
            try {
                if (this.mSurface == null || this.mSurfaceInfo == null) {
                    return;
                }
                int iClose = this.mPostProcService.close();
                clear();
                Log.d(TAG, "close: result > " + iClose, new Object[0]);
            } catch (RemoteException e) {
                Log.w(TAG, "close:fail " + e, new Object[0]);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int configSurface(Size size, int i10, Surface surface) {
        SurfaceInfo surfaceInfo = new SurfaceInfo();
        surfaceInfo.b = size.getWidth();
        surfaceInfo.f29447c = size.getHeight();
        surfaceInfo.f29446a = i10;
        Log.d(TAG, "configSurface:" + surfaceInfo.b + CloudFilterItem.FILTER_TYPE_ALL + surfaceInfo.f29447c, new Object[0]);
        return configSurface(surfaceInfo, surface);
    }

    public void startServiceIfNeed() {
        Log.d(TAG, "startServiceIfNeed: 1", new Object[0]);
        if (isConnected()) {
            Log.d(TAG, "startServiceIfNeed: already start!", new Object[0]);
        } else {
            startServiceInner();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private PostProcServiceClient() {
        this.mRetryCount = new AtomicInteger(0);
        this.mServiceBindTask = new RunnableC0650y(this, 26);
        HandlerThread handlerThread = new HandlerThread("PostProcServiceClientThread");
        handlerThread.start();
        this.mHandler = new Handler(handlerThread.getLooper());
        this.mConnected = false;
        this.isNeedConfigSurface = false;
    }

    private int configSurface(SurfaceInfo surfaceInfo, Surface surface) {
        if (this.mSurfaceInfo != null) {
            Log.d(TAG, "configSurface:has config", new Object[0]);
            return 0;
        }
        Log.d(TAG, "configSurface: start", new Object[0]);
        this.mSurfaceInfo = surfaceInfo;
        this.mSurface = surface;
        if (isConnected()) {
            try {
                Log.d(TAG, "configSurface: result > " + this.mPostProcService.l0(surfaceInfo, surface), new Object[0]);
            } catch (Exception e) {
                Log.w(TAG, W.d(e, "configSurface:fail "), new Object[0]);
            }
        } else {
            this.isNeedConfigSurface = true;
        }
        return 0;
    }
}
