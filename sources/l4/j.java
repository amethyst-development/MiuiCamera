package l4;

import A.C0597n0;
import A.N;
import A.O;
import A.P;
import A.S;
import A.ThreadFactoryC0575i3;
import A.W;
import A.W3;
import P5.L;
import V0.c;
import android.app.Application;
import android.content.ContentValues;
import android.content.Intent;
import android.graphics.Bitmap;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import com.iqiyi.android.qigsaw.core.splitreport.SplitInstallError;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import d6.C2205C;
import d6.I;
import d6.K;
import f8.C2347b;
import j6.C2797b;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import l4.h;
import l4.n;
import l4.r;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements P9.m, u {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final LinkedBlockingQueue f23560p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final LinkedBlockingQueue f23561q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final ThreadPoolExecutor f23562r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final ThreadPoolExecutor f23563s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final ExecutorService f23564t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static volatile j f23565u;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f23567c;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f23568f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicInteger f23570h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f23571i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public P9.o f23573k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HandlerThread f23575m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Handler f23576n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public IntFunction f23577o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<a> f23566a = new WeakReference<>(null);
    public final g d = new g();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f23569g = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f23572j = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedList f23574l = new LinkedList();

    public interface a {
        void A(String str);

        void a();

        void b(boolean z4);

        void c(W3 w32, boolean z4);

        void d(Uri uri);

        void e(Consumer<W3> consumer);

        void f();

        void g(byte[] bArr);

        int getDisplayRotation();

        void h(int i10, String str);

        void i(int i10, Uri uri, String str, boolean z4, boolean z7);

        void i0(Bitmap bitmap);

        void j();

        void onProcessorJpegFinish();

        void onRelease();
    }

    static {
        ThreadFactoryC0575i3 threadFactoryC0575i3 = new ThreadFactoryC0575i3("Saver", 10);
        ThreadFactoryC0575i3 threadFactoryC0575i32 = new ThreadFactoryC0575i3("PreviewSaver", 10);
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(128);
        f23560p = linkedBlockingQueue;
        LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue(128);
        f23561q = linkedBlockingQueue2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4, 4, 10L, timeUnit, linkedBlockingQueue, threadFactoryC0575i3);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f23562r = threadPoolExecutor;
        f23564t = Executors.newSingleThreadExecutor(threadFactoryC0575i3);
        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 10L, timeUnit, linkedBlockingQueue2, threadFactoryC0575i32);
        threadPoolExecutor2.allowCoreThreadTimeOut(true);
        f23563s = threadPoolExecutor2;
    }

    public j() {
        m mVar = new m();
        this.f23567c = mVar;
        mVar.a();
        this.f23570h = new AtomicInteger(0);
    }

    public static Bb.c a(P9.o oVar) {
        return (Bb.c) Optional.ofNullable(oVar.f7795u0).filter(new M0.c(3)).map(new C0597n0(26)).orElseGet(new C2205C(9));
    }

    public static void h(P9.o oVar, CaptureResult captureResult) {
        Integer num;
        if (captureResult == null) {
            return;
        }
        P9.p pVar = oVar.f7788r;
        v9.f fVar = pVar.f7815M;
        StringBuilder sb2 = new StringBuilder(256);
        sb2.append(" sceneDetectedAFResult:" + e6.k.a((byte[]) K.j(captureResult, I.f20862y0, 57005)));
        sb2.append(" sceneDetectedAEResult:" + e6.k.a((byte[]) K.j(captureResult, I.f20866z0, 57005)));
        Integer num2 = 2;
        boolean z4 = C2876c.f23523a;
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.e.C2() || (num = (Integer) K.j(captureResult, I.f20702C0, 57005)) == null) {
            num = (Integer) K.j(captureResult, I.f20698B0, 57005);
            if (num != null && z4) {
                Log.d("CaptureResultUtil", W.e("getSatMasterCameraId: ", num), new Object[0]);
            }
        } else {
            int iQ = F3.f.T().Q(num.intValue());
            if (z4) {
                Locale locale = Locale.US;
                Log.d("CaptureResultUtil", "getSatMasterPhysicalCameraId: " + num + " -> role(" + iQ + ")", new Object[0]);
            }
            if (iQ == 21) {
                num = 1;
            } else if (iQ == 0) {
                num = num2;
            } else if (iQ == 20) {
                num = 3;
            } else if (iQ == 23) {
                num = 4;
            }
        }
        if (num != null) {
            num2 = num;
        } else if (z4) {
            Log.w("CaptureResultUtil", "getSatMasterCameraId: not found, default to WIDE", new Object[0]);
        }
        sb2.append(" 180cameraID:" + num2.intValue());
        Boolean bool = (Boolean) K.j(captureResult, I.f20820n, 57005);
        Boolean bool2 = (Boolean) K.i(captureResult.getRequest(), d6.s.f21315X2, 57005);
        boolean z10 = bool2 != null && bool2.booleanValue();
        Integer num3 = (Integer) K.j(captureResult, I.f20772Z0, 47806);
        boolean z11 = (bool != null && bool.booleanValue()) || z10 || (num3 != null && num3.intValue() != 10 && num3.intValue() != 0);
        sb2.append(" superNight:" + z11);
        if (L.a(captureResult) != 0 && !z11) {
            StringBuilder sbJ = N.j("ImageSaver", "nightDisableReason = " + fVar.f29226w, new Object[0], " nightDisableReason:");
            sbJ.append(fVar.f29226w);
            sb2.append(sbJ.toString());
        }
        sb2.append(" app_fwkframe:" + fVar.f29227x);
        sb2.append(" frontPortraitBokeh:" + ((Boolean) K.j(captureResult, I.f20847u, 57005)));
        if (fVar.f29202I == 36864) {
            sb2.append(" bokehEnable:true");
        } else {
            sb2.append(" bokehEnable:" + ((Boolean) K.j(captureResult, I.f20693A, 57005)));
        }
        sb2.append(" beauty:{level:" + ((String) K.j(captureResult, I.b, 57005)));
        sb2.append(" skinColor:" + ((Integer) K.j(captureResult, I.f20781c, 57005)));
        sb2.append(" slimFace:" + ((Integer) K.j(captureResult, I.d, 57005)));
        sb2.append(" slimSmooth:" + ((Integer) K.j(captureResult, I.e, 57005)));
        sb2.append(" enlargeEye:" + ((Integer) K.j(captureResult, I.f20790f, 57005)));
        sb2.append(" nose:" + ((Integer) K.j(captureResult, I.f20794g, 57005)));
        sb2.append(" risorius:" + ((Integer) K.j(captureResult, I.f20797h, 57005)));
        sb2.append(" lips:" + ((Integer) K.j(captureResult, I.f20801i, 57005)));
        sb2.append(" chin:" + ((Integer) K.j(captureResult, I.f20805j, 57005)));
        sb2.append(" smile:" + ((Integer) K.j(captureResult, I.f20809k, 57005)));
        sb2.append(" slimNose:" + ((Integer) K.j(captureResult, I.f20813l, 57005)));
        sb2.append(" hairLine:" + ((Integer) K.j(captureResult, I.f20816m, 57005)));
        sb2.append(" headSlim:" + ((Integer) K.j(captureResult, I.f20824o, 57005)));
        sb2.append(" bodySlim:" + ((Integer) K.j(captureResult, I.f20828p, 57005)));
        sb2.append(" shoulderSlim:" + ((Integer) K.j(captureResult, I.f20832q, 57005)));
        sb2.append(" legSlim:" + ((Integer) K.j(captureResult, I.f20836r, 57005)));
        sb2.append(" wholeBodySlim:" + ((Integer) K.j(captureResult, I.f20840s, 57005)));
        sb2.append(" buttSlim:" + ((Integer) K.j(captureResult, I.f20844t, 57005)) + "}");
        StringBuilder sb3 = new StringBuilder(" cameraPreferredMode:");
        sb3.append(pVar.f7825W);
        sb2.append(sb3.toString());
        if (!c3593b.y0()) {
            sb2.append(" superResolution:" + ((Boolean) K.j(captureResult, I.f20817m0, 57005)));
            sb2.append(" hdrSrEnable:" + ((Boolean) K.j(captureResult, I.f20837r0, 57005)));
            sb2.append(" mfnrEnable:" + ((Boolean) K.j(captureResult, I.f20697B, 57005)));
            sb2.append(" swMfnrEnable:" + ((Boolean) K.j(captureResult, I.f20701C, 57005)));
            if (C3594c.f29863i) {
                sb2.append(" remosaic:" + ((Boolean) K.j(captureResult, I.f20851v, 57005)));
                sb2.append(" specshot:" + ((Integer) K.j(captureResult, I.f20858x, 57005)));
            } else {
                sb2.append(" remosaic:" + ((Boolean) K.j(captureResult, I.f20841s0, 57005)));
            }
            Byte b = (Byte) K.j(captureResult, I.f20865z, 57005);
            if (b == null || b.byteValue() != 1) {
                sb2.append(" Depurple:false ");
            } else {
                sb2.append(" Depurple:true ");
            }
            Byte b4 = (Byte) K.j(captureResult, I.f20861y, 57005);
            if (b4 == null || b4.byteValue() != 1) {
                sb2.append(" uwldc:false ");
            } else {
                sb2.append(" uwldc:true ");
            }
        }
        String string = sb2.toString();
        byte[] bArr = (byte[]) K.j(captureResult, I.f20802i0, 57005);
        if (bArr == null) {
            bArr = (byte[]) K.j(captureResult, I.f20798h0, 57005);
        }
        if (bArr != null && bArr.length > 0) {
            fVar.f29224u = new String(bArr);
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        fVar.f29225v = string;
    }

    public static j j() {
        if (f23565u == null) {
            synchronized (j.class) {
                try {
                    if (f23565u == null) {
                        f23565u = new j();
                    }
                } finally {
                }
            }
        }
        return f23565u;
    }

    public final void b(C2878e c2878e, String str) {
        synchronized (this) {
            try {
                if (2 == this.e) {
                    Log.v("ImageSaver", "addVideo: host is being destroyed.");
                }
                String strG = Xb.t.g(new File(str));
                long jCurrentTimeMillis = System.currentTimeMillis() - 1;
                ContentValues contentValues = new ContentValues();
                contentValues.put("width", (Integer) 300);
                contentValues.put("height", (Integer) 300);
                contentValues.put("title", strG);
                contentValues.put("_data", str);
                contentValues.put("orientation", (Integer) 90);
                contentValues.put("datetaken", Long.valueOf(jCurrentTimeMillis));
                d(c2878e, false);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(AbstractC2874a abstractC2874a) {
        Log.d("ImageSaver", "addImage =" + abstractC2874a, new Object[0]);
        d(abstractC2874a, false);
    }

    public final void d(AbstractC2875b abstractC2875b, boolean z4) {
        Log.i("ImageSaver", O.b("addSaveRequest, isPreview ", z4), new Object[0]);
        synchronized (this) {
            try {
                if (2 == this.e) {
                    Log.v("ImageSaver", "addSaveRequest: host is being destroyed.");
                }
                if (l()) {
                    this.f23568f = true;
                }
                int iIncrementAndGet = this.f23570h.incrementAndGet();
                this.f23567c.d.addAndGet(abstractC2875b.getSize());
                abstractC2875b.f23492a = Global.getApplication();
                abstractC2875b.b = this;
                try {
                    if (z4) {
                        StringBuilder sb2 = new StringBuilder("addSaveRequest preview pool: ");
                        ThreadPoolExecutor threadPoolExecutor = f23563s;
                        sb2.append(threadPoolExecutor);
                        sb2.append(", queueSize: ");
                        sb2.append(iIncrementAndGet);
                        Log.d("ImageSaver", sb2.toString(), new Object[0]);
                        threadPoolExecutor.execute(abstractC2875b);
                    } else if (abstractC2875b.f23508t) {
                        StringBuilder sb3 = new StringBuilder("addSaveRequest saver serial pool: ");
                        ExecutorService executorService = f23564t;
                        sb3.append(executorService);
                        sb3.append(", queueSize: ");
                        sb3.append(iIncrementAndGet);
                        Log.d("ImageSaver", sb3.toString(), new Object[0]);
                        executorService.execute(abstractC2875b);
                    } else {
                        StringBuilder sb4 = new StringBuilder("addSaveRequest saver pool: ");
                        ThreadPoolExecutor threadPoolExecutor2 = f23562r;
                        sb4.append(threadPoolExecutor2);
                        sb4.append(", queueSize: ");
                        sb4.append(iIncrementAndGet);
                        Log.d("ImageSaver", sb4.toString(), new Object[0]);
                        threadPoolExecutor2.execute(abstractC2875b);
                    }
                } catch (RejectedExecutionException unused) {
                    this.f23568f = true;
                    Log.w("ImageSaver", "stop snapshot due to thread pool is full", new Object[0]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @JacocoForceIgnore
    public final Uri e(E e, boolean z4) {
        synchronized (this) {
            try {
                if (2 == this.e) {
                    Log.v("ImageSaver", "addVideo: host is being destroyed.");
                }
                if (!z4) {
                    d(e, false);
                    return null;
                }
                e.f23492a = Global.getApplication();
                e.b = this;
                e.d();
                return e.f23493c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @JacocoForceIgnore
    public final void f(E e) {
        synchronized (this) {
            try {
                if (2 == this.e) {
                    Log.v("ImageSaver", "addVideo: host is being destroyed.");
                }
                d(e, false);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isMTKPlatform", type = 1)
    public final void finalize() throws Throwable {
        super.finalize();
        HandlerThread handlerThread = this.f23575m;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.f23575m = null;
            this.f23576n = null;
        }
    }

    @JacocoForceIgnore
    public final Uri g(E e) {
        Uri uri;
        synchronized (this) {
            try {
                if (2 == this.e) {
                    Log.v("ImageSaver", "addVideo: host is being destroyed.");
                }
                e.f23492a = Global.getApplication();
                e.b = this;
                e.d();
                uri = e.f23493c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return uri;
    }

    public final void i() {
        synchronized (this) {
            try {
                int i10 = this.f23570h.get();
                Log.d("ImageSaver", "decreaseSaveTask count:" + i10, new Object[0]);
                if (i10 > 0) {
                    this.f23570h.decrementAndGet();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(P9.o oVar, @Nullable CaptureResult captureResult, @Nullable CameraCharacteristics cameraCharacteristics, @Nullable String str, Bb.c cVar) {
        IntFunction intFunction;
        if (oVar.f7735D && (intFunction = this.f23577o) != null) {
            intFunction.apply(0);
            this.f23577o = null;
        }
        this.d.getClass();
        StringBuilder sb2 = new StringBuilder("insertParallelTaskData type ");
        sb2.append(oVar.f7760c);
        sb2.append(", path ");
        sb2.append(oVar.f7786q);
        sb2.append(", name ");
        Log.d("ImageSaver", P.f(sb2, oVar.f7753W, " forceSaveFMT ", str), new Object[0]);
        int i10 = oVar.f7760c;
        switch (i10) {
            case SplitInstallError.APK_FILE_ILLEGAL /* -11 */:
            case -10:
            case SplitInstallErrorCode.SERVICE_DIED /* -9 */:
                break;
            default:
                switch (i10) {
                    case -7:
                    case -6:
                    case -5:
                        break;
                    case -4:
                        g.a(this, oVar);
                        return;
                    case -3:
                    case -2:
                        h.a aVar = new h.a();
                        aVar.b = oVar;
                        aVar.f23511f = AbstractC2875b.a(oVar);
                        aVar.f23515j = AbstractC2875b.c(oVar);
                        h hVar = new h(aVar);
                        hVar.b = this;
                        hVar.i();
                        y(oVar, hVar.f23497i, hVar.f23499k);
                        return;
                    case -1:
                        r.a aVar2 = new r.a();
                        aVar2.b = oVar;
                        aVar2.f23515j = AbstractC2875b.c(oVar);
                        r rVar = new r(aVar2);
                        rVar.f23584a0 = new Size(4096, 2730);
                        rVar.f23583Z = aVar2.b.f7743M;
                        d(rVar, true);
                        return;
                    case 0:
                    case 2:
                        Log.d("ImageSaver", "normal shot shot2gallery: " + oVar.f7757a, new Object[0]);
                        if (oVar.f7757a) {
                            g.a(this, oVar);
                            return;
                        } else {
                            g.b(this, oVar, cVar);
                            return;
                        }
                    case 1:
                        g.c(this, oVar, captureResult, cameraCharacteristics);
                        Log.d("ImageSaver", "normal shot shot2gallery: " + oVar.f7757a, new Object[0]);
                        if (oVar.f7757a) {
                        }
                        break;
                    default:
                        switch (i10) {
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                                g.b(this, oVar, cVar);
                                return;
                            case 9:
                                break;
                            default:
                                switch (i10) {
                                    case 11:
                                    case 13:
                                    case 15:
                                    case 16:
                                    case 18:
                                    case 19:
                                    case 21:
                                        break;
                                    case 12:
                                    case 17:
                                        break;
                                    case 14:
                                    case 20:
                                        if ("JPEG".equals(str)) {
                                            g.b(this, oVar, cVar);
                                            return;
                                        } else {
                                            g.c(this, oVar, captureResult, cameraCharacteristics);
                                            return;
                                        }
                                    default:
                                        switch (i10) {
                                            case 101:
                                                if ("RAW".equals(str)) {
                                                    g.c(this, oVar, captureResult, cameraCharacteristics);
                                                    return;
                                                } else {
                                                    g.b(this, oVar, cVar);
                                                    return;
                                                }
                                            case 102:
                                                break;
                                            case 103:
                                                break;
                                            default:
                                                throw new RuntimeException("Unknown shot type: " + oVar.f7760c);
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
        n.a aVar3 = new n.a();
        aVar3.b = oVar;
        aVar3.f23511f = AbstractC2875b.a(oVar);
        aVar3.f23515j = AbstractC2875b.c(oVar);
        n nVar = new n(aVar3);
        nVar.b = this;
        D5.c.c(oVar);
        nVar.g(c.a.f8872a.a());
        y(oVar, nVar.f23497i, nVar.f23499k);
    }

    public final boolean l() {
        m mVar = this.f23567c;
        AtomicInteger atomicInteger = mVar.d;
        boolean z4 = atomicInteger.get() >= mVar.b;
        if (z4 && C2797b.b) {
            Log.v("MemoryManager", "SaveQueueIsFull, usedMemory=" + atomicInteger + ", limit = " + mVar.b);
        }
        return z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(boolean z4) {
        boolean z7;
        synchronized (this) {
            if (z4) {
                try {
                    z7 = !this.b;
                } finally {
                }
            }
        }
        return z7;
    }

    public final void n(n4.d dVar) {
        a aVar = this.f23566a.get();
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0042 A[Catch: all -> 0x0057, TryCatch #0 {, blocks: (B:23:0x0055, B:17:0x002e, B:19:0x0039, B:20:0x0042, B:22:0x004d), top: B:28:0x0026 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(int i10, Uri uri, String str, boolean z4, boolean z7) {
        if (this.b) {
            return;
        }
        Application application = Global.getApplication();
        if (i10 == 1) {
            application.sendBroadcast(new Intent("android.hardware.action.NEW_VIDEO", uri));
        } else if (i10 == 2) {
            application.sendBroadcast(new Intent("android.hardware.action.NEW_PICTURE", uri));
        }
        synchronized (this) {
            if (i10 == 1) {
                a aVar = this.f23566a.get();
                if (aVar != null) {
                    aVar.i(i10, uri, str, z4, z7);
                }
            } else if (i10 == 2) {
                a aVar2 = this.f23566a.get();
                if (aVar2 != null) {
                    aVar2.i(i10, uri, str, z4, z7);
                }
            } else if (i10 == 3) {
            }
        }
    }

    public final void p(P9.o oVar, @Nullable CaptureResult captureResult, @Nullable CameraCharacteristics cameraCharacteristics, String str, IntFunction intFunction) {
        LogK.i("ImageSaver", "onParallelProcessFinish: path: " + oVar.f7786q + " live: " + oVar.f7735D);
        this.f23577o = intFunction;
        Bb.c cVarA = a(oVar);
        if (!oVar.f7735D) {
            Log.i("ImageSaver", "onParallelProcessFinish: insert: " + oVar.hashCode(), new Object[0]);
            h(oVar, captureResult);
            k(oVar, captureResult, cameraCharacteristics, str, cVarA);
            if (oVar.f7792t != 228 || oVar.f7760c == -1) {
                return;
            }
            byte[] bArr = oVar.f7772j;
            a aVar = this.f23566a.get();
            if (aVar != null) {
                aVar.g(bArr);
                return;
            }
            return;
        }
        if (captureResult != null) {
            v9.f fVar = oVar.f7788r.f7815M;
            byte[] bArr2 = (byte[]) K.j(captureResult, I.f20802i0, 57005);
            if (bArr2 == null) {
                bArr2 = (byte[]) K.j(captureResult, I.f20798h0, 57005);
            }
            if (bArr2 != null && bArr2.length > 0) {
                fVar.f29224u = new String(bArr2);
            }
            h(oVar, captureResult);
        }
        synchronized (this) {
            try {
                byte[] bArr3 = oVar.f7772j;
                int length = bArr3 == null ? 0 : bArr3.length;
                String strE = oVar.e();
                if (oVar.f7787q0) {
                    String str2 = Global.getApplication().getCacheDir().getAbsolutePath() + "/microvideo_" + oVar.f7753W.replace(FUMediaConstants.IMAGE_FORMAT_JPG, FUMediaConstants.VIDEO_FORMAT_MP4);
                    if (Xb.t.i(str2)) {
                        Log.i("ImageSaver", "onParallelProcessFinish: videoPathReal = " + str2 + ",FileExist true ", new Object[0]);
                        if (oVar.h()) {
                            oVar.b(oVar.f7764f, str2);
                        }
                        Log.i("ImageSaver", "onParallelProcessFinish: insert videoPathReal: " + oVar.hashCode(), new Object[0]);
                        k(oVar, null, null, null, cVarA);
                        this.f23574l.remove(oVar);
                    } else {
                        this.f23574l.remove(oVar);
                        Log.w("ImageSaver", "onParallelProcessFinish: insert not livephoto: " + oVar.hashCode(), new Object[0]);
                        k(oVar, null, null, null, cVarA);
                    }
                } else if (strE == null) {
                    Log.i("ImageSaver", "onParallelProcessFinish: enqueue: " + oVar.hashCode(), new Object[0]);
                    this.f23574l.offer(oVar);
                    this.f23567c.d.addAndGet(length);
                    Log.d("ImageSaver", "onParallelProcessFinish: memory[+]: " + length + ", task: " + oVar.hashCode(), new Object[0]);
                } else if (bArr3 == null) {
                    this.f23574l.remove(oVar);
                    Log.e("ImageSaver", "onParallelProcessFinish: error: jpeg data is null", new Object[0]);
                } else if (this.f23574l.remove(oVar)) {
                    Log.i("ImageSaver", "onParallelProcessFinish: insert: " + oVar.hashCode(), new Object[0]);
                    k(oVar, null, null, null, cVarA);
                } else {
                    Log.i("ImageSaver", "nParallelProcessFinish: mutex enqueue: " + oVar.hashCode(), new Object[0]);
                    this.f23574l.offer(oVar);
                    this.f23567c.d.addAndGet(length);
                    Log.d("ImageSaver", "onParallelProcessFinish: memory[+]: " + length + ", task: " + oVar.hashCode(), new Object[0]);
                }
                Log.i("ImageSaver", "onParallelProcessFinish: pending: " + this.f23574l.size(), new Object[0]);
            } finally {
            }
        }
    }

    public final void q(int i10) {
        synchronized (this) {
            try {
                this.f23567c.d.addAndGet(-i10);
                Log.d("ImageSaver", "onSaveFinish queueSize: " + this.f23570h.decrementAndGet(), new Object[0]);
                a aVar = this.f23566a.get();
                if (this.f23570h.get() == 0 && aVar != null) {
                    aVar.j();
                }
                if (!l() && f23560p.size() < 40 && f23561q.size() < 40) {
                    this.f23568f = false;
                }
                w();
                if (C3593b.C0436b.f29857a.y0() && !MIVICaptureManager.hasParallelTaskData() && r9.d.d() && N9.f.e()) {
                    try {
                        if (N9.f.f5721r == null) {
                            N9.f.f5721r = N9.f.f5710g.getMethod("deInitFileLock", null);
                        }
                        if (N9.f.f5726w.compareAndSet(true, false)) {
                            N9.f.f5721r.invoke(null, null);
                            Log.d("CameraOptManager", "deInitFileLock", new Object[0]);
                        }
                    } catch (Exception e) {
                        Log.w("CameraOptManager", "deInitFileLock", e);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void r(@Nullable P9.o oVar, String str, long j10) {
        boolean z4;
        if (oVar == null) {
            Log.d("ImageSaver", "onVideoClipSavingCompleted: Oops, corresponding task is not found", new Object[0]);
            return;
        }
        synchronized (this) {
            try {
                Log.i("ImageSaver", "onVideoClipSavingCompleted: timestamp = " + j10, new Object[0]);
                oVar.b(j10, str);
                if (!oVar.f()) {
                    synchronized (oVar) {
                        z4 = oVar.f7736E;
                    }
                    if (z4) {
                        s(oVar);
                    } else {
                        Log.i("ImageSaver", "onVideoClipSavingCompleted: enqueue: " + oVar.hashCode(), new Object[0]);
                        this.f23574l.offer(oVar);
                    }
                } else if (this.f23574l.remove(oVar)) {
                    int length = oVar.f7772j.length;
                    this.f23567c.d.addAndGet(-length);
                    Log.i("ImageSaver", "onVideoClipSavingCompleted: memory[-]: " + length + ", task: " + oVar.hashCode(), new Object[0]);
                    StringBuilder sb2 = new StringBuilder("onVideoClipSavingCompleted: insert: ");
                    sb2.append(oVar.hashCode());
                    Log.i("ImageSaver", sb2.toString(), new Object[0]);
                    k(oVar, null, null, null, a(oVar));
                } else {
                    Log.i("ImageSaver", "onVideoClipSavingCompleted: mutex enqueue: " + oVar.hashCode(), new Object[0]);
                    this.f23574l.offer(oVar);
                }
                Log.i("ImageSaver", "onVideoClipSavingCompleted: pending: " + this.f23574l.size(), new Object[0]);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @JacocoForceIgnore
    public final void s(P9.o oVar) {
        Log.e("ImageSaver", "onVideoClipSavingPictureFilled: error: jpeg data is null", new Object[0]);
        if (this.f23574l.remove(oVar)) {
            int length = oVar.f7772j.length;
            this.f23567c.d.addAndGet(-length);
            Log.i("ImageSaver", "onVideoClipSavingPictureFilled: memory[-]: " + length + ", task: " + oVar.hashCode(), new Object[0]);
        }
        if (oVar.f()) {
            Log.i("ImageSaver", "onVideoClipSavingPictureFilled: insert: " + oVar.hashCode(), new Object[0]);
            k(oVar, null, null, null, a(oVar));
        }
    }

    public final void t() {
        a aVar = this.f23566a.get();
        if (aVar != null) {
            aVar.f();
        }
    }

    public final void u(W3 w32, boolean z4) {
        a aVar = this.f23566a.get();
        if (aVar != null) {
            aVar.c(w32, z4);
        }
    }

    public final void v(@NonNull V0.d dVar, @NonNull C2347b c2347b, V0.h hVar) {
        Log.d("ImageSaver", S.g(1, new StringBuilder("processorJpegSync:  ==>")), new Object[0]);
        synchronized (this.f23569g) {
            Hg.g.D(dVar, c2347b, hVar);
        }
    }

    public final void w() {
        int size;
        if (C3593b.P() && MIVICaptureManager.getListenerMapSize() == 0 && this.f23570h.get() == 0) {
            MIVICaptureManager.clearPendingEarlyImage();
        }
        if (this.e != 2 || f23560p.size() > 0 || f23561q.size() > 0) {
            return;
        }
        synchronized (this) {
            size = this.f23574l.size();
        }
        if (size > 0) {
            return;
        }
        this.f23573k = null;
    }

    public final void x(boolean z4) {
        synchronized (this.f23572j) {
            this.f23571i = z4;
            Log.d("ImageSaver", "setDropBitmapTexture " + z4, new Object[0]);
        }
    }

    public final void y(P9.o oVar, int i10, int i11) {
        synchronized (this.f23572j) {
            try {
                int displayRotation = 0;
                if (this.f23571i) {
                    Log.d("ImageSaver", "showCaptureResultOnCover drop it", new Object[0]);
                    this.f23571i = false;
                    return;
                }
                P9.p pVar = oVar.f7788r;
                this.f23573k = oVar;
                int iHighestOneBit = Integer.highestOneBit((int) Math.ceil(((double) i10) / ((double) pVar.f7842i.getWidth())));
                int i12 = 360 - pVar.f7865z;
                a aVar = this.f23566a.get();
                if (aVar != null) {
                    displayRotation = (360 - aVar.getDisplayRotation()) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
                }
                Bitmap bitmapA = W3.a(i11 + i12 + displayRotation, iHighestOneBit, oVar.f7772j);
                if (bitmapA != null && aVar != null) {
                    aVar.i0(bitmapA);
                    if (oVar.f7735D) {
                        aVar.A(oVar.e());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void z(Consumer<W3> consumer) {
        a aVar = this.f23566a.get();
        if (aVar != null) {
            aVar.e(consumer);
        }
    }
}
