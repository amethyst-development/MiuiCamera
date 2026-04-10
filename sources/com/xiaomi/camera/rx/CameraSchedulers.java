package com.xiaomi.camera.rx;

import A.Q;
import A.RunnableC0553e1;
import A.RunnableC0556f;
import Ab.e;
import Bg.l;
import android.annotation.SuppressLint;
import android.os.Process;
import com.android.camera.CameraWorkExecutor;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ThreadUsage"})
public class CameraSchedulers {
    public static final String CAMERA_SETUP = "CameraSetup";
    public static int CAMERA_SETUP_TID;
    public static final Scheduler sASDScheduler;
    public static final Scheduler sCameraSetupScheduler;
    public static final Scheduler sCameraWorkScheduler;
    public static final Scheduler sImageProcessScheduler;
    public static final Scheduler sSDKScheduler;
    public static final Scheduler sMainThreadScheduler = AndroidSchedulers.mainThread();
    private static final ThreadLocal<Boolean> sIsCameraSetupThread = new a();

    public class a extends ThreadLocal<Boolean> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final /* bridge */ /* synthetic */ Boolean initialValue() {
            return Boolean.FALSE;
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f18566a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public b(Runnable runnable) {
            this.f18566a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            CameraSchedulers.sIsCameraSetupThread.set(Boolean.TRUE);
            Process.setThreadPriority(-19);
            this.f18566a.run();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f18567a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public c(Runnable runnable) {
            this.f18567a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Process.setThreadPriority(0);
            this.f18567a.run();
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f18568a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public d(Runnable runnable) {
            this.f18568a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Process.setThreadPriority(-8);
            this.f18568a.run();
        }
    }

    static {
        Scheduler schedulerCreateSingleScheduler = RxJavaPlugins.createSingleScheduler(new Ab.b());
        sCameraSetupScheduler = schedulerCreateSingleScheduler;
        l.u(schedulerCreateSingleScheduler, new RunnableC0553e1(1));
        sASDScheduler = RxJavaPlugins.createSingleScheduler(new Ab.c());
        sImageProcessScheduler = RxJavaPlugins.createSingleScheduler(new Ab.d());
        sCameraWorkScheduler = Schedulers.from(CameraWorkExecutor.NORMAL_WORK_EXECUTOR);
        sSDKScheduler = RxJavaPlugins.createSingleScheduler(new e());
    }

    public static void assertCameraSetupThread() {
        if (isOnCameraSetupThread()) {
            return;
        }
        Locale locale = Locale.ENGLISH;
        throw new IllegalStateException(Q.e("Expected to be called in the CameraSetup thread but was ", Thread.currentThread().getName(), " thread"));
    }

    public static boolean isOnCameraSetupThread() {
        return Boolean.TRUE.equals(sIsCameraSetupThread.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$static$0(Runnable runnable) {
        return new Thread(new b(runnable), CAMERA_SETUP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$1() {
        CAMERA_SETUP_TID = Process.myTid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$static$2(Runnable runnable) {
        return new Thread(new c(runnable), "ASDScheduler");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$static$3(Runnable runnable) {
        return new Thread(new d(runnable), "EarlyPicture");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$4(Runnable runnable) {
        Process.setThreadPriority(0);
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$static$5(Runnable runnable) {
        return new Thread(new RunnableC0556f(runnable, 3), "SDKScheduler");
    }
}
