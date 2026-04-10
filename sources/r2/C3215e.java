package r2;

import A.C0644w3;
import A.P;
import A.S;
import A.T1;
import A.W;
import A.X;
import X1.k;
import androidx.annotation.NonNull;
import b0.U;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.ui.ViewOnClickListenerC1579j;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import f0.C2291D;
import f0.C2308j;
import f0.l0;
import java.util.ArrayList;
import r2.g;
import w7.C3593b;

/* JADX INFO: renamed from: r2.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3215e {
    public static g.a a() {
        C2308j c2308j = (C2308j) Z.a.i().v(C2308j.class);
        g.a aVar = new g.a();
        aVar.f27831h = false;
        aVar.f27827a = 3392;
        aVar.d = new W1.f(c2308j);
        aVar.e = new X1.f(c2308j, 4);
        return aVar;
    }

    public static g.a b() {
        U u10 = (U) Z.a.a().v(U.class);
        g.a aVar = new g.a();
        aVar.f27827a = 210;
        aVar.f27831h = false;
        aVar.d = new androidx.constraintlayout.core.state.a(u10);
        aVar.e = new ViewOnClickListenerC1579j(u10, 2);
        return aVar;
    }

    public static g.a c() {
        g.a aVar = new g.a();
        aVar.f27827a = 224;
        aVar.d = new P(15);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportSpeechShutter", type = 0)
    public static g.a d() {
        g.a aVar = new g.a();
        aVar.f27827a = ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R5G5B5;
        aVar.d = new S(18);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperEISOnly", type = 0)
    public static g.a e() {
        g.a aVar = new g.a();
        aVar.f27827a = 218;
        aVar.d = new X(18);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperEISPro", type = 0)
    public static g.a f() {
        C2291D c2291d = (C2291D) Z.a.i().v(C2291D.class);
        g.a aVar = new g.a();
        aVar.f27831h = false;
        aVar.f27827a = 165;
        aVar.d = new T1(c2291d);
        aVar.e = new k(c2291d, 3);
        return aVar;
    }

    @NonNull
    public static ArrayList g() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.N0() && !c3593b.e.C3()) {
            return h();
        }
        ArrayList arrayList = new ArrayList();
        g.a aVar = new g.a();
        aVar.f27827a = 225;
        aVar.d = new androidx.concurrent.futures.a(14);
        androidx.constraintlayout.core.a.h(aVar, arrayList);
        return arrayList;
    }

    public static ArrayList h() {
        ArrayList arrayList = new ArrayList();
        g.a aVar = new g.a();
        aVar.f27827a = 200;
        aVar.d = new W(21);
        androidx.constraintlayout.core.a.h(aVar, arrayList);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.N0()) {
            androidx.constraintlayout.core.a.h(d(), arrayList);
        }
        if (c3593b.e.C3()) {
            g.a aVar2 = new g.a();
            aVar2.f27827a = 252;
            aVar2.d = new C0644w3(16);
            androidx.constraintlayout.core.a.h(aVar2, arrayList);
        }
        return arrayList;
    }

    public static g.a i() {
        l0 l0Var = (l0) Z.a.i().v(l0.class);
        g.a aVar = new g.a();
        aVar.f27827a = 226;
        aVar.d = new H1.d(l0Var, 17);
        aVar.e = new H1.f(l0Var, 6);
        return aVar;
    }
}
