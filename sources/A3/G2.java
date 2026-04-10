package A3;

import A.C0644w3;
import A.N2;
import A.RunnableC0556f;
import A.RunnableC0616r0;
import A3.I2.a;
import P5.AbstractC0984a;
import S3.g;
import V3.InterfaceC1077j0;
import V3.InterfaceC1079k0;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.Image;
import android.os.Handler;
import com.android.camera.ActivityBase;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.C1540c;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.google.android.play.core.splitinstall.SplitInstallHelper;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess;
import com.xiaomi.microfilm.vlogpro.vp.VPItem;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTextureView;
import com.xiaomi.milab.videosdk.XmsTimeline;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import o5.C3090f;
import p4.C3134a;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class G2 implements V3.p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ActivityBase f473a;
    public Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f474c;
    public K2 d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public I2 f475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public VPItem f476g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.xiaomi.microfilm.vlogpro.vp.a f477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.android.camera.data.observeable.e f478i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f479j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public V3.s1 f480k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f481l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f482m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f483n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Disposable f484o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f485p;

    public class a implements Observer<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f486a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(long j10) {
            this.f486a = j10;
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            Log.d("VlogProConfigChangeImpl", "onFinish", new Object[0]);
        }

        @Override // io.reactivex.Observer
        @JacocoForceIgnore
        public final void onError(Throwable th2) {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // io.reactivex.Observer
        public final void onNext(Long l8) {
            long jLongValue = this.f486a - (l8.longValue() * 100);
            G2 g2 = G2.this;
            g2.f485p = jLongValue;
            g2.f480k.updateRecordingTime(String.format(Locale.ENGLISH, "%.1fs", Float.valueOf(Math.abs(jLongValue / 1000.0f))));
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            G2.this.f484o = disposable;
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportFeatureVlogProMode", type = 0)
    public static void F1(String str, String str2, String str3) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_vlog2_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Ob.a(str, str2, str3, null, null, null));
        iVar.d();
    }

    @Override // V3.InterfaceC1077j0
    @JacocoForceIgnore
    public final void A0(String str) {
    }

    @Override // V3.q1
    @JacocoForceIgnore
    public final void B() {
        this.f473a.f11988k0.t(new B2(this, 0));
    }

    @Override // Y3.c
    public final void B8(int i10, int i11, int i12) {
        if (this.d == null) {
            K2 k22 = new K2(new WeakReference(this.f473a));
            this.d = k22;
            k22.f518Y = this;
        }
        K2 k23 = this.d;
        VPItem vPItem = this.f476g;
        ReentrantLock reentrantLock = k23.f521a0;
        try {
            reentrantLock.lock();
            Log.d("VlogProRecorder", "initPreview size " + i10 + "x" + i11, new Object[0]);
            int i13 = k23.f523c;
            if (i13 != -1 && i13 != i12) {
                k23.f525g = true;
                k23.f516V = null;
                k23.g(0);
            }
            k23.f523c = i12;
            k23.b = false;
            k23.f532n = i10;
            k23.f533o = i11;
            ActivityBase activityBase = k23.f520a.get();
            k23.f536r = (!C3290b.U() || activityBase == null) ? 0 : activityBase.f11995o;
            if (C3290b.U() && C3294f.f28108n) {
                k23.f534p = i10;
                k23.f535q = i11;
            } else {
                k23.f534p = i11;
                k23.f535q = i10;
            }
            k23.f530l = vPItem;
            SurfaceTexture surfaceTexture = k23.e;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                k23.f525g = true;
                k23.f516V = null;
            }
            t2 t2Var = k23.f524f;
            if (t2Var != null) {
                if (t2Var.d != null) {
                    Log.d("OESRenderer", "unRegisterSurfaceTexture", new Object[0]);
                    t2Var.d.release();
                    t2Var.d = null;
                }
                t2 t2Var2 = k23.f524f;
                if (t2Var2.d == null) {
                    t2Var2.d = new SurfaceTexture(t2Var2.f816a[0]);
                }
                k23.e = t2Var2.d;
            } else {
                k23.e = new SurfaceTexture(false);
            }
            k23.e.setDefaultBufferSize(k23.f532n, k23.f533o);
            k23.e.setOnFrameAvailableListener(k23);
            C3090f c3090f = k23.d;
            if (c3090f != null) {
                c3090f.D(k23);
            }
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // V3.q1
    public final void G(XmsTextureView xmsTextureView, FragmentVlogProProcess fragmentVlogProProcess) {
        if (this.f475f == null) {
            I2 i22 = new I2();
            i22.e = false;
            i22.f497f = new ArrayList<>();
            i22.f500i = 0;
            i22.f502k = i22.new a();
            this.f475f = i22;
            i22.f499h = this;
        }
        this.f473a.f11988k0.t(new A2(0, this, xmsTextureView, fragmentVlogProProcess));
    }

    @Override // V3.q1
    public final boolean S() {
        return this.f475f != null;
    }

    @Override // V3.t1
    public final boolean T() {
        if (!this.f483n) {
            S3.g gVar = g.a.f8386a;
            if (!gVar.d(V3.r1.class).isPresent() || ((V3.r1) gVar.d(V3.r1.class).get()).x4()) {
                return false;
            }
        }
        return true;
    }

    @Override // Y3.b
    public final void W() {
        Log.d("VlogProConfigChangeImpl", "prepare E", new Object[0]);
        Context context = this.b;
        SplitInstallHelper.loadLibrary(context.getApplicationContext(), "miffmpeg");
        SplitInstallHelper.loadLibrary(context.getApplicationContext(), "MiVideoSDK");
        Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0556f(this, 2));
        VPItem vPItem = (VPItem) Z.a.g().v(VPItem.class);
        if (vPItem == null) {
            return;
        }
        this.f476g = vPItem;
        if (this.f478i == null) {
            this.f478i = (com.android.camera.data.observeable.e) Z.a.d().a(com.android.camera.data.observeable.e.class);
        }
        if (this.f480k == null) {
            this.f480k = V3.s1.a();
        }
        this.f477h = this.f478i.a(X.g.d, this.f476g.f15870id);
        Log.d("VlogProConfigChangeImpl", "prepare X", new Object[0]);
    }

    @Override // V3.t1
    public final void Z(int i10) {
        Log.d("VlogProConfigChangeImpl", "prepareRecord", new Object[0]);
        I2 i22 = this.f475f;
        if (i22 != null) {
            i22.e();
        }
        K2 k22 = this.d;
        if (k22 == null || k22.f526h == null) {
            return;
        }
        if (i10 == k22.f531m && k22.f540w) {
            return;
        }
        k22.f531m = i10;
        k22.f(1);
    }

    @Override // V3.t1
    public final void a1() {
        K2 k22 = this.d;
        if (k22 != null) {
            k22.i();
        }
    }

    @Override // V3.t1
    public final void d1(int i10) {
        K2 k22 = this.d;
        if (k22 != null) {
            if (C3294f.f28108n) {
                i10 = (i10 + 180) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
            }
            k22.d(i10);
        }
    }

    @Override // V3.t1
    public final void e() {
        Log.d("VlogProConfigChangeImpl", "startRecording", new Object[0]);
        C1540c.c();
        if (this.f480k == null) {
            this.f480k = V3.s1.a();
        }
        int iE = this.f477h.e();
        String str = this.f477h.f19177c;
        if (iE == 0) {
            Xb.t.j(str);
        }
        int i10 = this.d.f531m;
        if (i10 == 0) {
            this.f482m = this.f481l;
            Log.d("VlogProConfigChangeImpl", "startRecording videoOrientation: " + this.f482m, new Object[0]);
        }
        K2 k22 = this.d;
        k22.f541x = str;
        k22.f542y = k22.f541x + File.separator + k22.f531m + "_video_" + System.currentTimeMillis() + FUMediaConstants.VIDEO_FORMAT_MP4;
        k22.f(2);
        K2 k23 = this.d;
        this.e = k23.f542y;
        this.f485p = 0L;
        i1(k23.f537s);
        if (this.f477h.e() >= this.f476g.f19139j.size()) {
            F1("remake_reverse_segment", this.f476g.f19133a, null);
        } else {
            F1("start_segment", this.f476g.f19133a, String.valueOf(i10 + 1));
        }
    }

    @Override // Y3.c
    public final SurfaceTexture e3() {
        return this.d.e;
    }

    @Override // V3.t1
    public final void h0() {
        Log.d("VlogProConfigChangeImpl", "cancelRecording", new Object[0]);
        K2 k22 = this.d;
        k22.getClass();
        Log.d("VlogProRecorder", "cancelRecording", new Object[0]);
        k22.f(6);
        this.f478i.updateState(2);
    }

    public final void i1(long j10) {
        long j11 = j10 / 100;
        Log.d("VlogProConfigChangeImpl", V1.A.c(j10, "startCountDown: "), new Object[0]);
        Observable.intervalRange(0L, j11, 0L, 100L, TimeUnit.MILLISECONDS).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new a((j11 * 100) - 100));
    }

    @Override // V3.t1
    public final void j() {
        Log.d("VlogProConfigChangeImpl", "pauseRecording", new Object[0]);
        Disposable disposable = this.f484o;
        if (disposable != null && !disposable.isDisposed()) {
            Log.d("VlogProConfigChangeImpl", "stopCountDown", new Object[0]);
            this.f484o.dispose();
        }
        K2 k22 = this.d;
        k22.getClass();
        Log.d("VlogProRecorder", "pausedRecording", new Object[0]);
        k22.f(3);
        int i10 = this.d.f531m;
        if (this.f477h.e() >= this.f476g.f19139j.size()) {
            F1("remake_reverse_segment", this.f476g.f19133a, null);
        } else {
            F1("pause_segment", this.f476g.f19133a, String.valueOf(i10 + 1));
        }
    }

    @Override // V3.q1
    public final void k() {
        XmsTimeline xmsTimeline;
        I2 i22 = this.f475f;
        if (i22 == null || (xmsTimeline = i22.f495a) == null || xmsTimeline.getStatus() == 2) {
            return;
        }
        XmsContext.getInstance().pause(i22.f495a);
    }

    @Override // V3.t1
    public final void m() {
        Log.d("VlogProConfigChangeImpl", "stopRecording", new Object[0]);
        Disposable disposable = this.f484o;
        if (disposable != null && !disposable.isDisposed()) {
            Log.d("VlogProConfigChangeImpl", "stopCountDown", new Object[0]);
            this.f484o.dispose();
        }
        K2 k22 = this.d;
        k22.getClass();
        Log.d("VlogProRecorder", "stopRecording", new Object[0]);
        k22.f(5);
        com.xiaomi.microfilm.vlogpro.vp.a aVar = this.f477h;
        if (aVar != null) {
            int iE = aVar.e();
            ArrayList arrayList = this.f476g.f19139j;
            if (iE == (arrayList != null ? arrayList.size() : 0)) {
                this.f473a.f11988k0.t(new RunnableC0616r0(this, 2));
            }
        }
    }

    @Override // V3.t1
    public final void n() {
        Log.d("VlogProConfigChangeImpl", "resumeRecording", new Object[0]);
        K2 k22 = this.d;
        k22.getClass();
        Log.d("VlogProRecorder", "resumeRecording", new Object[0]);
        k22.f(4);
        i1(this.f485p);
        F1("resume_segment", this.f476g.f19133a, String.valueOf(this.d.f531m + 1));
    }

    @Override // Y3.b
    public final void onOrientationChanged(int i10, int i11, int i12) {
        int i13 = this.f481l;
        int i14 = (360 - i11) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        if (i13 == i14 || i13 == i11 || s() == 2 || s() == 4) {
            return;
        }
        this.f481l = i14;
        if (this.d == null || !C3290b.U() || s() == 2 || s() == 4 || this.f477h.e() != 0) {
            return;
        }
        this.d.d(this.f473a.f11995o);
    }

    @Override // P5.AbstractC0984a.j
    @JacocoForceIgnore
    public final boolean onPreviewFrame(Image image, AbstractC0984a abstractC0984a, int i10) {
        return true;
    }

    @Override // V3.q1
    public final void q() {
        XmsTimeline xmsTimeline;
        I2 i22 = this.f475f;
        if (i22 == null || (xmsTimeline = i22.f495a) == null) {
            return;
        }
        if (xmsTimeline.getStatus() == 0) {
            XmsContext.getInstance().playTimeline(i22.f495a);
        } else {
            XmsContext.getInstance().resume(i22.f495a);
        }
    }

    @Override // Y3.b
    public final void q7() {
        Log.d("VlogProConfigChangeImpl", "initResource", new Object[0]);
        Xb.t.j(X.g.b, X.g.f9970f, X.g.d);
    }

    @Override // V3.q1
    @JacocoForceIgnore
    public final void r(String str) {
        I2 i22 = this.f475f;
        if (i22 != null) {
            Log.d("VlogProPlayer", N2.g("startCompose path: ", str), new Object[0]);
            if (i22.e) {
                i22.e = false;
                i22.f495a.resetInAndOut();
            }
            XmsContext.getInstance().setExportCallback(i22.f502k);
            XmsContext.getInstance().exportTimeline(i22.f495a, str, 1080, 1920, 30, 384610000, 1, 44100, 2, 96000);
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        Log.d("VlogProConfigChangeImpl", "registerProtocol", new Object[0]);
        S3.g gVar = g.a.f8386a;
        gVar.a(V3.p1.class, this);
        gVar.a(InterfaceC1079k0.class, this);
        gVar.a(InterfaceC1077j0.class, this);
    }

    @Override // V3.t1
    public final int s() {
        int i10 = this.f479j;
        int i11 = 2;
        if (i10 == 2) {
            return 1;
        }
        if (i10 != 3) {
            i11 = 4;
            if (i10 != 4) {
                return i10 != 5 ? 0 : 3;
            }
        }
        return i11;
    }

    @Override // V3.q1
    public final void t() {
        I2 i22 = this.f475f;
        if (i22 != null) {
            i22.e();
        }
    }

    @Override // V3.q1
    public final void u(C3134a c3134a) {
        int i10;
        int i11;
        I2 i22 = this.f475f;
        if (i22 != null) {
            int i12 = this.f482m;
            Log.d("VlogProPlayer", "startCompose videoFile: " + c3134a, new Object[0]);
            i22.f501j = c3134a.e();
            Log.d("VlogProPlayer", "startCompose E ", new Object[0]);
            if (i22.f501j != null) {
                if (i22.e) {
                    i22.e = false;
                    i22.f495a.resetInAndOut();
                }
                int fd2 = i22.f501j.getFd();
                Log.d("VlogProPlayer", C0644w3.i("ParcelFileDescriptor fd = ", fd2), new Object[0]);
                XmsContext.getInstance().setExportCallback(i22.f502k);
                if (C3290b.U() && C3294f.f28108n) {
                    i11 = 1920;
                    i10 = 1080;
                } else {
                    i10 = 1920;
                    i11 = 1080;
                }
                XmsContext.getInstance().exportTimeline(i22.f495a, fd2, i11, i10, 30, 384610000, 1, 44100, 2, 96000, i12);
            }
            Log.d("VlogProPlayer", "startCompose X", new Object[0]);
        }
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        Log.d("VlogProConfigChangeImpl", "unRegisterProtocol", new Object[0]);
        S3.g gVar = g.a.f8386a;
        gVar.b(InterfaceC1077j0.class, this);
        gVar.b(InterfaceC1079k0.class, this);
        gVar.b(V3.p1.class, this);
        Log.d("VlogProConfigChangeImpl", "release", new Object[0]);
        Z.a.g().getClass();
        this.f473a.f11988k0.t(new A.E2(this, 2));
        Handler handler = this.f474c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // V3.t1
    public final boolean v() {
        if (this.d != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            K2 k22 = this.d;
            if (jCurrentTimeMillis - k22.f539u > 300 && k22.f538t < 100) {
                return true;
            }
        }
        return false;
    }

    @Override // V3.q1
    public final void x0(int i10, boolean z4, boolean z7) {
        long startPos;
        long jLongValue;
        I2 i22 = this.f475f;
        if (i22.f496c == null) {
            Log.d("VlogProPlayer", "prepare VideoTrack", new Object[0]);
            return;
        }
        Log.d("VlogProPlayer", "startPlayer index: " + i10 + ", playAll: " + z4, new Object[0]);
        i22.e();
        if (i22.e) {
            i22.e = false;
            i22.f495a.resetInAndOut();
        }
        if (!z4 || z7) {
            i22.f496c.removeAllVideoTransition();
            if (z4) {
                jLongValue = i22.f496c.getDuration();
                startPos = 0;
            } else {
                startPos = i22.f496c.getVideoClip(i10).getStartPos();
                jLongValue = (((Long) i22.f498g.f19139j.get(i10)).longValue() + startPos) - 1;
            }
            i22.e = true;
            i22.f495a.setInAndOut(startPos + 1, jLongValue, z7);
            XmsContext.getInstance().seekTimeline(i22.f495a, 0L, 0);
        } else {
            i22.c();
            XmsContext.getInstance().seekTimeline(i22.f495a, i22.f496c.getVideoClip(i10).getStartPos() + 1, 0);
        }
        Log.d("VlogProPlayer", "reconnectTimeline", new Object[0]);
        i22.f495a.reconnect();
        XmsTimeline xmsTimeline = i22.f495a;
        if (xmsTimeline == null) {
            return;
        }
        if (xmsTimeline.getStatus() == 0) {
            XmsContext.getInstance().playTimeline(i22.f495a);
        } else {
            XmsContext.getInstance().resume(i22.f495a);
        }
    }

    @Override // V3.InterfaceC1077j0
    @JacocoForceIgnore
    public final void zf() {
    }
}
