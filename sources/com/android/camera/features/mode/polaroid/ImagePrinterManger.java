package com.android.camera.features.mode.polaroid;

import A.B2;
import A.H1;
import A.N2;
import A3.G0;
import Ag.c;
import Eg.C0833f;
import Eg.D0;
import Eg.E0;
import Eg.F;
import Eg.X;
import F1.A;
import F1.C0867f;
import F1.C0868g;
import F1.C0869h;
import F1.G;
import F1.j;
import F1.m;
import Jg.C0896c;
import Ng.d;
import Ng.e;
import We.l;
import We.n;
import We.s;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.os.Handler;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.LifecycleOwner;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview;
import com.android.camera.log.Log;
import com.xiaomi.camera.image_printer.hannto.bean.JobInfoBean;
import com.xiaomi.camera.image_printer.hannto.bean.StatusBean;
import com.xiaomi.idm.api.IDMServer;
import com.xiaomi.onetrack.api.al;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import kotlin.Metadata;
import lf.p;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-J\u0010\u0010.\u001a\u00020+2\u0006\u0010/\u001a\u000200H\u0016J\u0010\u00101\u001a\u00020+2\u0006\u0010/\u001a\u000200H\u0016J\u0010\u00102\u001a\u00020+2\u0006\u00103\u001a\u00020\u0018H\u0002J\u0010\u00104\u001a\u00020+2\b\u00105\u001a\u0004\u0018\u00010 J\u0006\u00106\u001a\u00020+J\u0006\u00107\u001a\u00020+J\u000e\u00108\u001a\u00020+2\u0006\u00109\u001a\u00020:J\u0006\u0010;\u001a\u00020\tJ\u001a\u0010<\u001a\u00020+2\b\u0010=\u001a\u0004\u0018\u00010\u000b2\u0006\u0010>\u001a\u00020?H\u0002J\b\u0010@\u001a\u00020\tH\u0002J\b\u0010A\u001a\u00020+H\u0002J\b\u0010B\u001a\u00020+H\u0002J\u0010\u0010E\u001a\u00020\t2\u0006\u0010>\u001a\u00020?H\u0002J\u0016\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020\u00072\u0006\u0010K\u001a\u00020:J\u0012\u0010L\u001a\u00020+2\b\b\u0002\u0010M\u001a\u00020\u0007H\u0002J\u0010\u0010N\u001a\u00020+2\u0006\u0010O\u001a\u00020\"H\u0002J\u0010\u0010P\u001a\u00020\t2\u0006\u0010Q\u001a\u00020RH\u0002J\u0018\u0010S\u001a\u00020\t2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020\tH\u0002J\b\u0010W\u001a\u00020+H\u0002J\u0006\u0010X\u001a\u00020+J\u0010\u0010Y\u001a\u00020+2\u0006\u0010O\u001a\u00020\"H\u0016J\u001a\u0010Z\u001a\u00020+2\u0006\u0010[\u001a\u00020\"2\b\u0010M\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\\\u001a\u00020+H\u0016J\u0010\u0010]\u001a\u00020+2\u0006\u0010^\u001a\u00020\u0007H\u0016J\u0010\u0010_\u001a\u00020+2\u0006\u0010`\u001a\u00020\"H\u0016J\b\u0010a\u001a\u00020+H\u0016J\u0010\u0010b\u001a\u00020+2\u0006\u0010c\u001a\u00020\u0007H\u0016J\u001a\u0010d\u001a\u00020+2\u0006\u0010[\u001a\u00020\"2\b\u0010M\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010k\u001a\u00020+2\u0006\u0010l\u001a\u00020mH\u0016J\u0010\u0010n\u001a\u00020+2\u0006\u0010o\u001a\u00020pH\u0002J\u0018\u0010q\u001a\u00020+2\u0006\u0010l\u001a\u00020m2\u0006\u0010o\u001a\u00020pH\u0002J\u000e\u0010r\u001a\u00020+2\u0006\u0010l\u001a\u00020mJ\u0016\u0010s\u001a\u00020+2\u0006\u0010t\u001a\u00020u2\u0006\u0010v\u001a\u00020wJ\u0006\u0010x\u001a\u00020+J\u0018\u0010y\u001a\u00020+2\u0006\u0010z\u001a\u00020{2\u0006\u0010|\u001a\u00020\tH\u0007J\u000e\u0010}\u001a\u00020+2\u0006\u0010~\u001a\u00020\"J\u0006\u0010\u007f\u001a\u00020+J\u0010\u0010\u0080\u0001\u001a\u00020+2\u0007\u0010\u0081\u0001\u001a\u00020\tJ\u0010\u0010\u0082\u0001\u001a\u00020+2\u0007\u0010\u0083\u0001\u001a\u00020\tJ\u0012\u0010\u0084\u0001\u001a\u00020+2\u0007\u0010\u0085\u0001\u001a\u00020-H\u0007R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u000e\u0010)\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020GX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010e\u001a\u0004\u0018\u00010fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010g\u001a\u0004\u0018\u00010hX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010i\u001a\u0004\u0018\u00010jX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0086\u0001"}, d2 = {"Lcom/android/camera/features/mode/polaroid/ImagePrinterManger;", "Lcom/xiaomi/camera/image_printer/PrinterListener;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/android/camera/features/mode/polaroid/UriChangeListener;", "<init>", "()V", "TAG", "", "mIsLoopingStatus", "", "mUsbManager", "Landroid/hardware/usb/UsbManager;", "mPermissionIntent", "Landroid/app/PendingIntent;", "mPrinterController", "Lcom/xiaomi/camera/image_printer/IPrinter;", "mPendingRelease", "hasInitiated", "mReceiverRegistered", "mainScope", "Lkotlinx/coroutines/CoroutineScope;", "ioDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "mAppContext", "Landroid/content/Context;", "mProcessManager", "Lcom/android/camera/features/mode/polaroid/PrintProcessManager;", "getMProcessManager", "()Lcom/android/camera/features/mode/polaroid/PrintProcessManager;", "mProcessManager$delegate", "Lkotlin/Lazy;", "mPrintInfoListener", "Lcom/android/camera/features/mode/polaroid/PrintInfoListener;", "hingeAngle", "", "dynamicModuleListener", "Lcom/android/camera/features/mode/polaroid/DynamicModuleListener;", "getDynamicModuleListener", "()Lcom/android/camera/features/mode/polaroid/DynamicModuleListener;", "setDynamicModuleListener", "(Lcom/android/camera/features/mode/polaroid/DynamicModuleListener;)V", "supportPolaroidProductId", "initLifecycleObserver", "", "componentActivity", "Landroidx/activity/ComponentActivity;", "onResume", "owner", "Landroidx/lifecycle/LifecycleOwner;", "onPause", "init", "context", "setPrintInfoListener", "printInfoListener", "onModuleReady", "release", "launchPrintTask", "printRunnable", "Ljava/lang/Runnable;", "checkConnect", "grantUsbPermission", "usbManager", "usbDevice", "Landroid/hardware/usb/UsbDevice;", "checkDevicePermission", "addUsbBroadCastReceiver", "removeReceiver", "mUsbDeviceReceiver", "Landroid/content/BroadcastReceiver;", "isPolaroid", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "printImage", "Lkotlinx/coroutines/Job;", "filePath", "printCallback", "handlePrintError", "errorMsg", "startLoopStatus", "jobId", "checkPrinterStatusWhenLooping", al.f19774N, "Lcom/xiaomi/camera/image_printer/hannto/bean/StatusBean$Result;", "checkJobStatusWhenLooping", "jobStatus", "Lcom/xiaomi/camera/image_printer/hannto/bean/JobInfoBean;", "printerStatusOk", "handleAfterErrorFixed", "stopLoopStatus", "onCreatePrintJob", "onCreatePrintJobFailed", com.xiaomi.onetrack.g.a.d, "onPrintJobCreated", "onPrintInfoUpdate", "json", "onPrintProgressChanged", "progress", "onPrintJobFinished", "onPrinterStatusResponse", al.f19772K, "onPrintError", "mHandlerThread", "Landroid/os/HandlerThread;", "mHandler", "Landroid/os/Handler;", "mFinalImageContentObserver", "Lcom/android/camera/features/mode/polaroid/FinalImageContentObserver;", "onUriChange", "uri", "Landroid/net/Uri;", "unregisterFinalImageObserver", "observer", "Landroid/database/ContentObserver;", "registerFinalImageObserver", "onNewUriArrived", "onOriginJpegReceived", "originData", "", "previewSize", "Landroid/util/Size;", "onPrintPageExit", "onBitmapArrived", "bitmap", "Landroid/graphics/Bitmap;", "isFromPreview", "onHingeAngleChange", "angle", "notifyConfigurationChange", "notifyPictureEditChanged", "reset", "setNeedContinue", "value", "createDebugButton", IDMServer.PERSIST_TYPE_ACTIVITY, "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ImagePrinterManger implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ImagePrinterManger f13154a = new ImagePrinterManger();
    public static volatile boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static UsbManager f13155c;
    public static Ia.b d;
    public static boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f13156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0896c f13157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lg.b f13158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Context f13159i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final n f13160j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static FragmentPolaroidReview f13161k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static c f13162l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f13163m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f13164n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final d f13165o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static Handler f13166p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static C0869h f13167q;

    @InterfaceC1448e(c = "com.android.camera.features.mode.polaroid.ImagePrinterManger$handlePrintError$1", f = "ImagePrinterManger.kt", l = {}, m = "invokeSuspend")
    public static final class a extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f13168a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, InterfaceC1188e<? super a> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.f13168a = str;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return new a(this.f13168a, interfaceC1188e);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
            return ((a) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            l.b(obj);
            Log.e("ImagePrinterManger", "handlePrintError: " + this.f13168a, new Object[0]);
            FragmentPolaroidReview fragmentPolaroidReview = ImagePrinterManger.f13161k;
            if (fragmentPolaroidReview != null) {
                fragmentPolaroidReview.f13190h.e.e = false;
                fragmentPolaroidReview.Zc(false);
            }
            return s.f9920a;
        }
    }

    public static final class b extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            kotlin.jvm.internal.l.f(context, "context");
            kotlin.jvm.internal.l.f(intent, "intent");
            UsbDevice usbDevice = (UsbDevice) intent.getParcelableExtra("device");
            if (usbDevice != null) {
                ImagePrinterManger.f13154a.getClass();
                if (ImagePrinterManger.g(usbDevice)) {
                    Log.d("ImagePrinterManger", N2.g("onReceive: ", intent.getAction()), new Object[0]);
                    if (kotlin.jvm.internal.l.a(intent.getAction(), "android.hardware.usb.action.USB_DEVICE_ATTACHED")) {
                        if (ImagePrinterManger.f13162l != null) {
                            c.j(true);
                        }
                    } else if (kotlin.jvm.internal.l.a(intent.getAction(), "android.hardware.usb.action.USB_DEVICE_DETACHED")) {
                        FragmentPolaroidReview fragmentPolaroidReview = ImagePrinterManger.f13161k;
                        if (fragmentPolaroidReview != null) {
                            fragmentPolaroidReview.hide();
                        }
                        if (ImagePrinterManger.f13162l != null) {
                            c.z();
                        }
                        Scheduler schedulerIo = Schedulers.io();
                        kotlin.jvm.internal.l.e(schedulerIo, "io(...)");
                        Bg.l.u(schedulerIo, new G0(2));
                    }
                }
            }
        }
    }

    static {
        D0 d0A = E0.a();
        Lg.c cVar = X.f2441a;
        f13157g = new C0896c(InterfaceC1191h.a.C0167a.d(d0A, Jg.p.f4119a));
        f13158h = Lg.b.f5006a;
        f13160j = Ag.a.w(new Cd.d(1));
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        f13163m = -1;
        f13164n = new b();
        f13165o = e.a();
    }

    private ImagePrinterManger() {
    }

    public static final boolean a(ImagePrinterManger imagePrinterManger, JobInfoBean jobInfoBean, boolean z4) {
        String jobState;
        imagePrinterManger.getClass();
        Log.d("ImagePrinterManger", "handleJobStatus: " + jobInfoBean, new Object[0]);
        List<JobInfoBean.Result> result = jobInfoBean.getResult();
        kotlin.jvm.internal.l.e(result, "getResult(...)");
        if (result.isEmpty() || (jobState = jobInfoBean.getResult().get(0).getJobState()) == null) {
            return false;
        }
        int iHashCode = jobState.hashCode();
        if (iHashCode != -1194777649) {
            C0896c c0896c = f13157g;
            if (iHashCode == -1166325227) {
                if (!jobState.equals("printing")) {
                    return false;
                }
                Lg.c cVar = X.f2441a;
                C0833f.b(c0896c, Jg.p.f4119a, new m(2, null), 2);
                return false;
            }
            if (iHashCode != -673660814 || !jobState.equals("finished")) {
                return false;
            }
            e().e();
            Lg.c cVar2 = X.f2441a;
            C0833f.b(c0896c, Jg.p.f4119a, new F1.l(2, null), 2);
        } else {
            if (!jobState.equals("aborted")) {
                return false;
            }
            e().d.f2644h = 0;
            A aE = e();
            aE.h(256, !z4);
            aE.e();
            f("job aborted, " + jobInfoBean.getResult());
        }
        return true;
    }

    public static final boolean b(ImagePrinterManger imagePrinterManger, StatusBean.Result result) {
        imagePrinterManger.getClass();
        A aE = e();
        int iC = aE.c();
        G gB = A.b(aE, result, false, null, 14);
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = gB.f2598a;
        boolean zA = kotlin.jvm.internal.l.a(bool2, bool);
        ImagePrinterManger imagePrinterManger2 = f13154a;
        if (zA) {
            imagePrinterManger2.getClass();
            f("");
        }
        if (kotlin.jvm.internal.l.a(bool2, Boolean.TRUE)) {
            if (A.d(iC)) {
                Log.d("ImagePrinterManger", A.X.g(iC, aE.c(), "onLoopStateSuccess: ", ", ", "}"), new Object[0]);
            }
            if (!A.d(aE.c()) && A.a(iC) && A.d(iC)) {
                Log.d("ImagePrinterManger", A.X.g(iC, aE.c(), "handleAfterErrorFixed: ", ", ", "}"), new Object[0]);
                aE.f(2);
                imagePrinterManger2.getClass();
                C0833f.b(f13157g, null, new F1.n(2, null), 3);
            }
        }
        return !A.d(aE.c());
    }

    public static boolean c() {
        if (e0.p.f21552j) {
            return true;
        }
        UsbManager usbManager = f13155c;
        if (usbManager != null) {
            Collection<UsbDevice> collectionValues = usbManager.getDeviceList().values();
            kotlin.jvm.internal.l.e(collectionValues, "<get-values>(...)");
            for (UsbDevice usbDevice : collectionValues) {
                Log.d("ImagePrinterManger", B2.e(usbDevice.getVendorId(), usbDevice.getProductId(), "device vid ", ", pid "), new Object[0]);
                f13154a.getClass();
                if (g(usbDevice)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean d() {
        UsbManager usbManager = f13155c;
        if (usbManager != null) {
            Collection<UsbDevice> collectionValues = usbManager.getDeviceList().values();
            kotlin.jvm.internal.l.e(collectionValues, "<get-values>(...)");
            for (UsbDevice usbDevice : collectionValues) {
                kotlin.jvm.internal.l.c(usbDevice);
                f13154a.getClass();
                if (g(usbDevice)) {
                    try {
                        Method declaredMethod = usbManager.getClass().getDeclaredMethod("grantPermission", UsbDevice.class);
                        kotlin.jvm.internal.l.e(declaredMethod, "getDeclaredMethod(...)");
                        declaredMethod.setAccessible(true);
                        declaredMethod.invoke(usbManager, usbDevice);
                    } catch (Exception unused) {
                        Log.w("ImagePrinterManger", "get usb permission: error", new Object[0]);
                        s sVar = s.f9920a;
                    }
                    if (usbManager.hasPermission(usbDevice)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static A e() {
        return (A) f13160j.getValue();
    }

    public static void f(String str) {
        C0833f.b(f13157g, null, new a(str, null), 3);
    }

    public static boolean g(UsbDevice usbDevice) {
        return usbDevice.getVendorId() == 12332 && usbDevice.getProductId() == f13163m;
    }

    public static void h() {
        FragmentPolaroidReview fragmentPolaroidReview = f13161k;
        if (fragmentPolaroidReview != null) {
            C0868g c0868g = fragmentPolaroidReview.f13198p;
            c0868g.getClass();
            CompletableFuture<Bitmap> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C0867f(c0868g));
            fragmentPolaroidReview.f13197o = completableFutureSupplyAsync;
            completableFutureSupplyAsync.thenAccept((Consumer<? super Bitmap>) new E3.b(fragmentPolaroidReview, 1));
        }
    }

    public final void i(String json) {
        kotlin.jvm.internal.l.f(json, "json");
        Log.d("ImagePrinterManger", "onPrintInfoUpdate: ".concat(json), new Object[0]);
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner owner) {
        kotlin.jvm.internal.l.f(owner, "owner");
        Scheduler schedulerSingle = Schedulers.single();
        kotlin.jvm.internal.l.e(schedulerSingle, "single(...)");
        Bg.l.u(schedulerSingle, new H1(this, 4));
        f13162l = null;
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        kotlin.jvm.internal.l.f(owner, "owner");
        Scheduler schedulerSingle = Schedulers.single();
        kotlin.jvm.internal.l.e(schedulerSingle, "single(...)");
        Bg.l.u(schedulerSingle, new j(0));
    }
}
