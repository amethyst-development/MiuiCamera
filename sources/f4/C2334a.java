package f4;

import A.B2;
import A.C;
import A.C0591m;
import A.K;
import A.M2;
import A.S3;
import A.W3;
import Ge.k;
import L3.l;
import N9.f;
import V0.c;
import V0.h;
import V3.InterfaceC1064d;
import V3.InterfaceC1069f0;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import com.android.camera.ActivityBase;
import com.android.camera.b;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.idm.api.c;
import com.xiaomi.renderengine.log.LogRE;
import e0.q;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Consumer;
import l4.j;
import rc.RunnableC3235a;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: renamed from: f4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2334a implements j.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ActivityBase f21991a;
    public final ActivityBase.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public W3 f21992c;
    public final Object d = new Object();
    public final b e = new b();

    /* JADX INFO: renamed from: f4.a$a, reason: collision with other inner class name */
    public class RunnableC0299a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            InterfaceC1064d interfaceC1064dA = InterfaceC1064d.a();
            if (interfaceC1064dA != null) {
                interfaceC1064dA.dc(true);
            }
        }
    }

    /* JADX INFO: renamed from: f4.a$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f21993a = true;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            W3 w32;
            C2334a.this.f21991a.U7();
            boolean z4 = this.f21993a;
            Locale locale = Locale.ENGLISH;
            M2.g("ImageSaver", "updateThumbnail needAnimation:" + z4);
            l.g().p(L3.a.f4678g0);
            q qVarF = Z.a.f();
            f.i(15, Integer.valueOf(qVarF.B(qVarF.f21573r)), Integer.valueOf(F3.f.T().f2680a.f2662a), Long.valueOf(System.currentTimeMillis()));
            synchronized (C2334a.this.d) {
                C2334a c2334a = C2334a.this;
                c2334a.b.removeCallbacks(c2334a.e);
                C2334a c2334a2 = C2334a.this;
                w32 = c2334a2.f21992c;
                c2334a2.f21992c = null;
            }
            if (w32 != null) {
                Log.d("ImageSaverCallbackImpl", "updateThumbnail: " + w32, new Object[0]);
                C2334a.this.f21991a.Vi().g(w32, true, z4, true);
                if (C2334a.this.f21991a.f11991m) {
                    C2334a.this.f21991a.Vi().f();
                }
            }
        }
    }

    public C2334a(ActivityBase activityBase, ActivityBase.c cVar) {
        this.f21991a = activityBase;
        this.b = cVar;
    }

    @Override // l4.j.a
    public final void A(String str) {
        Optional<InterfaceC1069f0> optionalImpl = InterfaceC1069f0.impl();
        if (str == null || !optionalImpl.isPresent()) {
            return;
        }
        optionalImpl.get().A(str);
    }

    @Override // l4.j.a
    public final void a() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.t0();
        c3593b.e.getClass();
    }

    @Override // l4.j.a
    public final void b(boolean z4) {
        ActivityBase activityBase = this.f21991a;
        activityBase.Ti().ifPresent(new K(activityBase, z4, 0));
    }

    @Override // l4.j.a
    public final void c(W3 w32, boolean z4) {
        synchronized (this.d) {
            LogK.v("ImageSaverCallbackImpl", "postUpdateThumbnail " + z4);
            this.f21992c = w32;
            b bVar = this.e;
            bVar.f21993a = z4;
            this.b.post(bVar);
            b(this.f21992c.f199p);
        }
    }

    @Override // l4.j.a
    public final void d(Uri uri) {
        ActivityBase activityBase = this.f21991a;
        if (activityBase.Vi().f224a == null || activityBase.Vi().f224a.f187a != null) {
            return;
        }
        activityBase.Vi().f224a.q(uri);
    }

    @Override // l4.j.a
    public final void e(Consumer<W3> consumer) {
        synchronized (this.d) {
            consumer.accept(this.f21991a.Vi().f224a);
        }
    }

    @Override // l4.j.a
    public final void f() {
        synchronized (this.d) {
            this.b.post(new RunnableC0299a());
        }
    }

    @Override // l4.j.a
    public final void g(byte[] bArr) {
        this.f21991a.Ti().ifPresent(new C0591m(bArr, 0));
    }

    @Override // l4.j.a
    public final int getDisplayRotation() {
        ActivityBase activityBase = this.f21991a;
        activityBase.getClass();
        return C3294f.f(activityBase);
    }

    @Override // l4.j.a
    public final void h(int i10, String str) {
        Bg.l.u(CameraSchedulers.sMainThreadScheduler, new c(this, str, i10, 1));
    }

    @Override // l4.j.a
    public final void i(int i10, Uri uri, String str, boolean z4, boolean z7) {
        this.f21991a.Aa(uri, z4, str, z7);
    }

    @Override // l4.j.a
    public final void i0(Bitmap bitmap) {
        Optional<InterfaceC1069f0> optionalImpl = InterfaceC1069f0.impl();
        if (optionalImpl.isPresent()) {
            optionalImpl.get().i0(bitmap);
        }
    }

    @Override // l4.j.a
    public final void j() {
        ActivityBase activityBase = this.f21991a;
        if (!activityBase.f11991m || activityBase.h8() || activityBase.E6() || activityBase.aj()) {
            return;
        }
        b.C0201b c0201bA = b.c.f12763a.a();
        int listenerMapSize = MIVICaptureManager.getListenerMapSize();
        int jpegListenerMapSize = MIVICaptureManager.getJpegListenerMapSize();
        Log.d("ActivityBase", B2.e(listenerMapSize, jpegListenerMapSize, "releaseSnapshotRender: mListenerMapSize =", " mJpegListenerMapSize ="), new Object[0]);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!(c3593b.y0() && listenerMapSize == 0) && ((c3593b.y0() || c0201bA == null || !c0201bA.i()) && !(c3593b.e.J3() && jpegListenerMapSize == 0))) {
            return;
        }
        synchronized (c.a.f8872a.f8871a) {
            try {
                if (V0.c.b != null) {
                    Log.d("SnapRenderManager", "releaseSnapshotRender: " + DumpTrace.getCallers(3), new Object[0]);
                    h hVar = V0.c.b;
                    hVar.getClass();
                    RunnableC3235a runnableC3235a = new RunnableC3235a(new S3(hVar, 14));
                    k kVar = hVar.a().b;
                    if (kVar == null) {
                        LogRE.w("PictureRenderEngine", "postToGL: GL thread is null");
                    } else {
                        Handler handler = kVar.b;
                        if (handler != null) {
                            runnableC3235a.a(handler, 0L);
                        }
                    }
                    V0.c.b = null;
                } else {
                    Log.d("SnapRenderManager", "releaseSnapshotRender: render is null", new Object[0]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        f.a(800, 0);
    }

    @Override // l4.j.a
    public final void onProcessorJpegFinish() {
        this.f21991a.Ti().ifPresent(new C(0));
    }

    @Override // l4.j.a
    public final void onRelease() {
        synchronized (this.d) {
            this.b.removeCallbacksAndMessages(null);
            this.f21992c = null;
        }
    }
}
