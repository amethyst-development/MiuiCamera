package v3;

import A.C0550d3;
import A.C0644w3;
import A.N2;
import A.R2;
import A3.C0680f;
import A3.C0719q;
import A3.C0721q1;
import P5.AbstractC0984a;
import P5.C0998h;
import P5.N;
import S3.g;
import V3.L0;
import V3.O0;
import V3.T0;
import Xb.I;
import android.hardware.camera2.CaptureResult;
import android.location.Location;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemProperties;
import android.util.Size;
import androidx.annotation.NonNull;
import b3.C1345e;
import cc.C1439d;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.K;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import defpackage.C0491;
import f8.C2346a;
import f8.C2347b;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import j6.C2796a;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import l4.C2877d;
import l4.h;
import n9.C3012E;
import s0.C3294f;
import s3.C3305a;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: v3.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3477u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f29056m = SystemProperties.getInt("camera.debug.burstNum", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29058c;
    public Boolean e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f29061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableEmitter<Integer> f29062i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final WeakReference<Camera2Module> f29063j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f29064k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Disposable f29065l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29057a = 1;
    public int b = 0;
    public boolean d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f29059f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f29060g = true;

    /* JADX INFO: renamed from: v3.u$a */
    @JacocoIgnore(ignore = false, key = "!supportAlgoUp", type = 0)
    public final class a implements AbstractC0984a.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Location f29066a;
        public boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f29067c;
        public int d;

        public a(Location location) {
            this.f29066a = location;
        }

        public final String a() {
            this.f29067c = C3477u.a(C3477u.this, this.f29067c);
            return this.f29067c + "_BURST" + this.d;
        }

        @Override // P5.AbstractC0984a.i
        public final void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
            int height;
            int width;
            C3477u c3477u = C3477u.this;
            Camera2Module camera2Module = c3477u.f29063j.get();
            if (camera2Module.getModuleState().isPaused() || bArr == null || c3477u.b >= c3477u.f29057a || !c3477u.d) {
                return;
            }
            if (this.d == 1 && !c3477u.f29059f) {
                h.a aVar = new h.a();
                aVar.f23488r = a();
                camera2Module.getModuleCallback().L2().c(new l4.h(aVar));
            }
            if (l4.C.q()) {
                if (c3477u.d) {
                    c3477u.e();
                }
                Log.d("MultiCaptureManager", "onPictureTaken: stop multiple shot due to low storage", new Object[0]);
                return;
            }
            c3477u.b++;
            if (camera2Module.getModuleCallback().L2().l()) {
                Log.e("MultiCaptureManager", "CaptureBurst queue full and drop " + c3477u.b, new Object[0]);
                this.b = true;
                if (c3477u.b >= c3477u.f29057a) {
                    camera2Module.getModuleCallback().hb();
                }
            } else {
                this.d++;
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.m0() <= 0) {
                    camera2Module.playCameraSound(4);
                    C1439d.f().m();
                }
                c3477u.f29062i.onNext(Integer.valueOf(this.d));
                C2347b c2347bC = C2346a.c(bArr);
                Long l8 = C2877d.b;
                int iR = c2347bC.r();
                Size sizeO0 = camera2Module.getCameraManager().o0();
                if ((camera2Module.getCameraManager().m0() + iR) % 180 == 0) {
                    height = sizeO0.getWidth();
                    width = sizeO0.getHeight();
                } else {
                    height = sizeO0.getHeight();
                    width = sizeO0.getWidth();
                }
                String strA = a();
                int i10 = c3477u.b;
                boolean z7 = (i10 != 1 || c3477u.f29059f) && (i10 == c3477u.f29057a || c3477u.f29059f || this.b);
                h.a aVar2 = new h.a();
                aVar2.f23510c = bArr;
                aVar2.d = z7;
                aVar2.f23488r = strA;
                aVar2.f23519n = System.currentTimeMillis();
                aVar2.f23517l = this.f29066a;
                aVar2.f23512g = height;
                aVar2.f23513h = width;
                aVar2.f23514i = iR;
                aVar2.f23489s = true;
                aVar2.f23518m = camera2Module.getPictureInfo(false);
                aVar2.f23490t = -1;
                camera2Module.getModuleCallback().L2().c(new l4.h(aVar2));
                this.b = false;
            }
            if (c3477u.b >= c3477u.f29057a || c3477u.f29059f || this.b) {
                c3477u.e();
            }
        }

        @Override // P5.AbstractC0984a.i
        public final void onPictureTakenFinished(boolean z4, long j10, int i10) {
            C3477u.this.e();
        }
    }

    /* JADX INFO: renamed from: v3.u$b */
    @JacocoIgnore(ignore = false, key = "supportAlgoUp", type = 0)
    public final class b implements AbstractC0984a.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f29068a;
        public String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public P9.p f29069c = null;
        public final WeakReference<Camera2Module> d;

        public b(Camera2Module camera2Module) {
            this.d = new WeakReference<>(camera2Module);
        }

        public final String a() {
            String str = this.b;
            C3477u c3477u = C3477u.this;
            this.b = C3477u.a(c3477u, str);
            return this.b + "_BURST" + c3477u.b;
        }

        /* JADX WARN: Removed duplicated region for block: B:108:0x03a0  */
        @Override // P5.AbstractC0984a.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final P9.o onCaptureStart(P9.o oVar, N n5) {
            int i10;
            C3470n c3470n;
            String str;
            int i11;
            Size size;
            boolean z4;
            P9.o oVar2 = oVar;
            Camera2Module camera2Module = this.d.get();
            boolean z7 = camera2Module.mParalManager.e;
            C3477u c3477u = C3477u.this;
            if ((!z7 && !C3593b.P()) || camera2Module.getModuleState().isPaused() || (i10 = c3477u.b) >= c3477u.f29057a || !c3477u.d) {
                Log.d("MultiCaptureManager", "onCaptureStart: revNum = " + c3477u.b + " paused = " + camera2Module.getModuleState().isPaused() + " status = " + c3477u.d, new Object[0]);
                boolean z10 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.B1()) {
                    z4 = true;
                    oVar2.f7741J = true;
                } else {
                    z4 = true;
                }
                oVar2.f7738G = z4;
                return oVar2;
            }
            if (i10 == 1 && !c3477u.f29059f) {
                h.a aVar = new h.a();
                aVar.f23488r = a();
                camera2Module.getModuleCallback().L2().c(new l4.h(aVar));
            }
            if (l4.C.q()) {
                if (c3477u.d) {
                    c3477u.e();
                }
                oVar2.f7738G = true;
                Log.d("MultiCaptureManager", "onCaptureStart: need stop multi capture, return", new Object[0]);
                return oVar2;
            }
            C3470n c3470n2 = camera2Module.mLoadStreamSizeBase;
            if (1212500294 == c3470n2.f28981D) {
                boolean z11 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.b()) {
                    Log.d("MultiCaptureManager", "onCaptureStart: HEIC to JPEG", new Object[0]);
                    c3470n2.f28981D = 256;
                }
            }
            Size size2 = n5.b;
            if (this.f29069c == null) {
                Log.d("MultiCaptureManager", C0644w3.j("onCaptureStart: inputSize = ", size2), new Object[0]);
                boolean z12 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                c3593b.e.getClass();
                if ((camera2Module.isIn3OrMoreSatMode() || camera2Module.getCameraManager().s()) && ((!size2.equals(camera2Module.getCameraManager().o0()) || C3594c.f29863i) && ((size = c3470n2.f28978A) == null || !size.equals(size2)))) {
                    camera2Module.getCameraManager().Y(size2);
                    c3470n2.n(size2, n5.f6806c, camera2Module.getCameraManager(), camera2Module.getModuleIndex());
                }
                Size size3 = c3470n2.f28979B;
                if (size3 != null) {
                    size2 = size3;
                }
                LogK.i("MultiCaptureManager", "onCaptureStart: outputSize = " + size2);
                boolean zC = C2796a.c(c3470n2.f28981D);
                int photoQuality = camera2Module.getPhotoQuality(zC);
                Log.d("MultiCaptureManager", "onCaptureStart: isHeic = " + zC + ", quality = " + photoQuality, new Object[0]);
                C0491 c0491 = c3593b.e;
                if (zC && !c0491.b() && C0998h.n3(camera2Module.getCameraManager().getCapabilities()) && (camera2Module.getCameraManager().m0() == 90 || camera2Module.getCameraManager().m0() == 270)) {
                    Size size4 = new Size(size2.getHeight(), size2.getWidth());
                    Log.d("MultiCaptureManager", C0644w3.j("onCaptureStart: switched outputSize: ", size4), new Object[0]);
                    size2 = size4;
                }
                G3.f fVar = camera2Module.mParalManager;
                Camera2Module camera2Module2 = fVar.f3013a.get();
                Size sizeL = camera2Module2.getCameraManager().L();
                int i12 = camera2Module2.mLoadStreamSizeBase.f28981D;
                P9.p pVar = new P9.p();
                c3470n = c3470n2;
                pVar.f7806C = "";
                R2 r22 = R2.NORMAL;
                str = "MultiCaptureManager";
                pVar.f7819Q = 87;
                pVar.f7828Z = false;
                pVar.f7830a0 = (byte) 0;
                pVar.f7831b0 = false;
                pVar.f7842i = sizeL;
                pVar.f7844j = n5.b;
                pVar.f7812I = size2;
                pVar.f7813J = i12;
                pVar.f7804A = C0998h.n3(camera2Module2.getCameraManager().getCapabilities());
                pVar.f7828Z = C0998h.Z1(camera2Module2.getCameraManager().getCapabilities());
                String strB = C1345e.b(Global.getApplication(), ((C3305a) camera2Module2.getAppStateMgr()).f28160r);
                boolean zE = C1345e.e(Global.getApplication());
                pVar.f7832c = false;
                pVar.e = false;
                pVar.f7838g = camera2Module2.isFrontMirror();
                pVar.f7840h = C3294f.z();
                pVar.f7852n = P0.d.f6481y;
                pVar.f7848l = P0.d.f6479w;
                pVar.f7854o = P0.d.f6464V;
                pVar.f7855p = P0.d.f6465W;
                pVar.f7856q = P0.d.f6466Y;
                pVar.f7857r = 0;
                pVar.f7858s = 0;
                pVar.f7859t = 0;
                pVar.f7861v = -1 == ((C3305a) camera2Module2.getAppStateMgr()).f28147c ? 0 : ((C3305a) camera2Module2.getAppStateMgr()).f28147c;
                pVar.f7862w = camera2Module2.getCameraManager().m0();
                pVar.f7863x = !I.b(Global.getContext());
                float f10 = ((C3305a) camera2Module2.getAppStateMgr()).f28158p;
                pVar.f7865z = ((C3305a) camera2Module2.getAppStateMgr()).f28159q;
                C3012E c3012e = C3012E.f26691a;
                pVar.f7806C = C3012E.d();
                pVar.f7805B = ((C3305a) camera2Module2.getAppStateMgr()).f28160r;
                pVar.f7807D = strB;
                pVar.f7808E = zE;
                pVar.f7810G = camera2Module2.getCameraManager().x0();
                pVar.f7814K = camera2Module2.getImageCameraMgr().e1();
                pVar.L = camera2Module2.mAlgorithmName;
                pVar.f7815M = camera2Module2.getPictureInfo(false);
                pVar.f7816N = "";
                pVar.f7818P = fVar.c();
                pVar.f7819Q = photoQuality;
                pVar.f7821S = camera2Module2.getCameraManager().b() && c0491.y1();
                pVar.f7853n0 = r9.d.b();
                this.f29069c = pVar;
            } else {
                c3470n = c3470n2;
                str = "MultiCaptureManager";
            }
            oVar2.f7788r = this.f29069c;
            boolean z13 = C3593b.f29847h;
            C3593b c3593b2 = C3593b.C0436b.f29857a;
            if (c3593b2.B1()) {
                i11 = 1;
                oVar2.f7741J = true;
            } else {
                i11 = 1;
            }
            if (!camera2Module.getModuleCallback().L2().l()) {
                c3477u.b += i11;
                C0491 c04912 = c3593b2.e;
                if (c04912.m0() <= 0) {
                    camera2Module.playCameraSound(4);
                    C1439d.f().m();
                } else if (c3477u.b == i11) {
                    c3477u.f29065l = CameraSchedulers.sCameraSetupScheduler.schedulePeriodicallyDirect(new s4.d(camera2Module, 4), 0L, c04912.m0(), TimeUnit.MILLISECONDS);
                }
                String str2 = str;
                Log.d(str2, "onCaptureStart: revNum = " + c3477u.b, new Object[0]);
                c3477u.f29062i.onNext(Integer.valueOf(c3477u.b));
                if (c3477u.b <= c3477u.f29057a) {
                    String strE = l4.C.e(a(), C2796a.c(c3470n.f28981D));
                    Log.d(str2, N2.g("onCaptureStart: savePath = ", strE), new Object[0]);
                    oVar2.f7786q = strE;
                    oVar2.f7734C = c3477u.b == c3477u.f29057a || c3477u.f29059f || this.f29068a;
                    camera2Module.mParalManager.a(oVar2);
                    this.f29068a = false;
                }
                if (c3477u.b < c3477u.f29057a || c3477u.f29059f || this.f29068a) {
                    c3477u.e();
                }
                return oVar2;
            }
            Log.e(str, "onCaptureStart: queue full and drop " + c3477u.b, new Object[0]);
            this.f29068a = true;
            if (c3477u.b >= c3477u.f29057a) {
                camera2Module.getModuleCallback().hb();
            }
            oVar2 = null;
            if (c3477u.b < c3477u.f29057a) {
                c3477u.e();
            }
            return oVar2;
        }

        @Override // P5.AbstractC0984a.i
        public final void onPictureTakenFinished(boolean z4, long j10, int i10) throws Throwable {
            Camera2Module camera2Module = this.d.get();
            if (camera2Module == null) {
                Log.e("MultiCaptureManager", "callback onShotFinished null", new Object[0]);
                return;
            }
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.b()) {
                boolean zIsHeicPreferred = camera2Module.isHeicPreferred();
                camera2Module.mLoadStreamSizeBase.f28981D = zIsHeicPreferred ? 1212500294 : 256;
            }
            K moduleCallback = camera2Module.getModuleCallback();
            if (moduleCallback != null) {
                moduleCallback.Eg(false);
            }
            camera2Module.onBurstPictureTakenFinished(z4, j10);
        }
    }

    /* JADX INFO: renamed from: v3.u$c */
    public class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            int i10 = message.what;
            C3477u c3477u = C3477u.this;
            switch (i10) {
                case 47:
                    Log.v("MultiCaptureManager", "resetAllReceived allReceived: " + c3477u.f29060g + ", needWait: " + c3477u.f29061h);
                    c3477u.f29060g = true;
                    c3477u.f29061h = false;
                    break;
                case 48:
                    c3477u.f29063j.get().getCameraManager().j(1);
                    break;
                case 49:
                    if (c3477u.f29063j.get().getModuleState().w()) {
                        c3477u.e();
                    }
                    break;
            }
        }
    }

    public C3477u(Camera2Module camera2Module) {
        this.f29063j = new WeakReference<>(camera2Module);
    }

    public static String a(C3477u c3477u, String str) {
        c3477u.getClass();
        if (str == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (C0550d3.f281a) {
                C0550d3.a aVar = C0550d3.f281a;
                aVar.getClass();
                str = aVar.b.format(new Date(jCurrentTimeMillis));
            }
        }
        return str;
    }

    public static void f(int i10) {
        g.a.f8386a.d(T0.class).ifPresent(new C0719q(i10, 4));
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.f4()) {
            L0.impl().ifPresent(new C0721q1(i10, 2));
        }
    }

    public final c b() {
        if (this.f29064k == null) {
            this.f29064k = new c(Looper.getMainLooper());
        }
        return this.f29064k;
    }

    public final void c() {
        if (this.f29058c) {
            this.f29058c = false;
            d();
        }
        if (this.d) {
            b().sendEmptyMessageDelayed(49, 2000L);
        }
        Boolean bool = this.e;
        if (bool != null && !bool.booleanValue()) {
            d();
        }
        this.e = null;
        this.f29059f = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        Camera2Module camera2Module = this.f29063j.get();
        if (camera2Module.getCameraManager().x0()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.z3()) {
                camera2Module.getZoomManager().x2(false);
            }
        }
        O0.impl().ifPresent(new C0680f(27));
    }

    public final void e() {
        Log.d("MultiCaptureManager", "stopMultiSnap: start", new Object[0]);
        Camera2Module camera2Module = this.f29063j.get();
        b().removeMessages(49);
        if (com.android.camera.data.data.o.m0(camera2Module.getModuleIndex())) {
            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC3475s(0));
        }
        ObservableEmitter<Integer> observableEmitter = this.f29062i;
        if (observableEmitter != null) {
            observableEmitter.onComplete();
        }
        Disposable disposable = this.f29065l;
        if (disposable != null && !disposable.isDisposed()) {
            this.f29065l.dispose();
            this.f29065l = null;
        }
        if (this.d) {
            camera2Module.mLastCaptureTime = System.currentTimeMillis();
            if (camera2Module.getCameraManager().r() != null && this.d) {
                camera2Module.getCameraManager().r().q0();
                this.d = false;
            }
            this.e = null;
            camera2Module.setDisEnableAsdChain(false);
            camera2Module.trackMultiCapture();
            camera2Module.animateCapture();
            b().sendEmptyMessageDelayed(48, 800L);
        }
    }
}
