package Zc;

import A.N0;
import A.O;
import A.ThreadFactoryC0575i3;
import A3.B2;
import A3.C0745z;
import P5.AbstractC0984a;
import S3.g;
import Tc.v;
import V3.B;
import V3.InterfaceC1086o;
import V3.X;
import V3.c1;
import V3.e1;
import ae.C1182b;
import android.graphics.Rect;
import android.media.Image;
import android.util.Size;
import androidx.annotation.NonNull;
import com.android.camera.ActivityBase;
import com.android.camera.log.Log;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import com.xiaomi.mimoji.common.module.MimojiModule;
import ed.C2268b;
import fd.C2589a;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import o5.C3090f;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements Yc.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f10565a;
    public final n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f10566c;
    public final ExecutorService d;
    public final e e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f10567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C3090f f10568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public v f10569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f10570i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10571j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Size f10572k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final WeakReference<ActivityBase> f10573l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f10574m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10575n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f10576o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C1182b f10577p;

    public h(ActivityBase activityBase) {
        this.f10573l = new WeakReference<>(activityBase);
        j jVar = new j(this);
        this.f10565a = jVar;
        this.b = new n(this);
        this.f10566c = new d(this);
        this.e = new e(this);
        this.f10567f = new f(this);
        this.d = Executors.newSingleThreadExecutor(new ThreadFactoryC0575i3("mimojiStateExecutor", 5));
        this.f10569h = (v) Z.a.d().a(v.class);
        this.f10568g = activityBase.f11988k0;
        if (this.f10570i == null) {
            this.f10570i = jVar;
        }
    }

    @Override // Yc.f
    public final void Bb(int i10) {
        this.f10569h.h(i10);
    }

    @Override // Yc.f
    public final void J(int i10) {
        this.f10570i.J(i10);
    }

    @Override // Yc.f
    public final Size L() {
        return this.f10572k;
    }

    @Override // Yc.f
    public final void P() {
        this.f10570i.P();
    }

    @Override // Yc.f
    public final void X6(boolean z4, Size size) {
        this.f10571j = z4;
        this.f10572k = size;
        if (this.f10569h == null) {
            this.f10569h = (v) Z.a.d().a(v.class);
        }
        Rect rectH = com.android.camera.data.data.v.h();
        new Size(rectH.right, rectH.bottom - rectH.top);
        v vVar = this.f10569h;
        if (vVar.f8609j) {
            vVar.f8609j = false;
        }
        this.f10570i.b();
    }

    @Override // Yc.f
    public final void Y0(int i10) {
        if (this.f10575n != i10) {
            Log.d("MIMOJI_MiStateChangeImpl", O.c(new StringBuilder("setModeState: "), this.f10575n, i10, " ---> "), new Object[0]);
            if (i10 == 1 || i10 == 2) {
                this.f10570i = this.b;
            } else if (i10 == 3) {
                this.f10570i = this.f10566c;
            } else if (i10 == 4) {
                this.f10570i = this.e;
            } else if (i10 != 5) {
                this.f10570i = this.f10565a;
            } else {
                this.f10570i = this.f10567f;
            }
            this.f10575n = i10;
            this.f10569h.j(i10);
            this.f10570i.b();
            this.f10569h.h(0);
        }
    }

    @Override // Yc.f
    public final void e() {
        this.f10570i.e();
    }

    @Override // Yc.f
    public final void g0(int i10) {
        this.f10570i.g0(i10);
    }

    @Override // A.S2
    public final boolean isGamutMappingSupported(@NonNull Ge.a aVar, @NonNull Ge.a aVar2) {
        v vVar = this.f10569h;
        return (vVar == null || vVar.g()) ? false : true;
    }

    @Override // A.S2
    public final boolean isNeedCopyPreviewFromExternal() {
        return true;
    }

    @Override // A.S2
    public final boolean isProcessorReady() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        return !C3593b.f29849j;
    }

    public final void m() {
        AvatarItem avatarItem = (AvatarItem) this.f10569h.a(1);
        Yc.b bVarA = Yc.b.a();
        if (bVarA != null) {
            bVarA.h4(avatarItem);
        }
        InterfaceC1086o interfaceC1086oA = InterfaceC1086o.a();
        if (interfaceC1086oA != null) {
            interfaceC1086oA.W5();
        }
        c1.impl().ifPresent(new N0(avatarItem, 14));
        e1.impl().ifPresent(new C0745z(this, 9));
        B.a();
        int i10 = this.f10569h.f8605f;
        if (interfaceC1086oA != null) {
            interfaceC1086oA.Bc();
        }
        ActivityBase activityBase = this.f10573l.get();
        if (activityBase != null && activityBase.Zh() == 184) {
            ((MimojiModule) activityBase.Si().f18266i).setDisableSingleTapUp(false);
        }
        X xA = X.a();
        if (xA != null) {
            xA.l4();
        }
    }

    @Override // Yc.f
    public final void m6() {
        ActivityBase activityBase = this.f10573l.get();
        this.f10576o = (activityBase == null || activityBase.Si().f18266i == null) ? false : activityBase.Si().f18266i.getCameraManager().i0();
    }

    public final C1182b n() {
        if (this.f10577p == null) {
            C1182b c1182b = new C1182b();
            c1182b.f10845c = new int[4];
            c1182b.d = new int[1];
            c1182b.e = new C2589a(null);
            c1182b.f10851k = 1;
            this.f10577p = c1182b;
        }
        return this.f10577p;
    }

    @Override // A.S2
    public final boolean onDrawFrame(Rect rect, int i10, int i11, boolean z4) {
        C2268b c2268bC = C2268b.c();
        c2268bC.getClass();
        if (C2268b.f21681h) {
            c2268bC.d = System.nanoTime();
            Log.d("MimojiDumpUtil", " fps : " + (1.0E9f / (r3 - c2268bC.d)) + "  ", new Object[0]);
        }
        return rect != null && this.f10570i.a(rect, i10, i11, z4, this.f10576o);
    }

    @Override // P5.AbstractC0984a.j
    public final boolean onPreviewFrame(Image image, AbstractC0984a abstractC0984a, int i10) {
        this.f10570i.O(image);
        return true;
    }

    @Override // A.S2
    public final void onSurfaceViewPause() {
        Yc.b bVarA = Yc.b.a();
        if (bVarA != null) {
            bVarA.qf();
        }
        this.f10568g.t(new B2(this, 9));
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(Yc.f.class, this);
    }

    @Override // A.S2
    public final void releaseRender() {
        Yc.b bVarA = Yc.b.a();
        if (bVarA != null) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.E0()) {
                return;
            }
            bVarA.releaseRender();
        }
    }

    @Override // Yc.c
    public final void sa(boolean z4) {
        this.f10574m = z4;
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(Yc.f.class, this);
        this.f10568g.t(new B2(this, 9));
    }
}
