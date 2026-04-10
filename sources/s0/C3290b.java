package s0;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.android.camera.ActivityBase;
import com.android.camera.CameraAppImpl;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: renamed from: s0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3290b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static C3291c f28092a;
    public static C3291c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static CameraAppImpl f28093c;
    public static boolean d;
    public static C3296h e;

    public static int A() {
        return n().b.p();
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public static int B() {
        return C3294f.f28108n ? e() ? K2.j.b(0, C3294f.f28101g, 4) : K2.j.b(4, C3294f.f28101g, 2) : e() ? K2.j.b(1, C3294f.f28101g, 2) : K2.j.b(0, C3294f.f28101g, 2);
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public static int C() {
        return C3294f.f28108n ? e() ? K2.j.b(4, p(0).width(), 2) : androidx.constraintlayout.core.a.d(1, p(0).height(), 2) : e() ? K2.j.b(5, p(1).width(), 2) : K2.j.b(1, p(0).width(), 2);
    }

    public static int D(Context context) {
        return n().b.H(context);
    }

    public static int E() {
        return n().b.I();
    }

    public static int F(Context context) {
        return n().b.j(context);
    }

    public static int G() {
        return n().b.I() + n().b.e();
    }

    public static int H() {
        return n().b.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0056 A[Catch: all -> 0x000a, TRY_LEAVE, TryCatch #0 {all -> 0x000a, blocks: (B:5:0x0007, B:8:0x000d, B:10:0x0015, B:13:0x0039, B:15:0x004b, B:16:0x0056), top: B:21:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void I(Context context) {
        if (context == null) {
            try {
                context = f28093c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C3294f.p(context);
        if (f28092a != null) {
            int i10 = C3294f.f28101g;
            int i11 = C3294f.f28100f;
            boolean zEquals = Objects.equals(String.valueOf(context.hashCode()), n().f28095c);
            if (n().b.r(i10, i11) && zEquals) {
                Log.i("Display", "initialize skip. caz check screen size.", new Object[0]);
                C3291c c3291c = f28092a;
                c3291c.getClass();
                if (context instanceof Activity) {
                    c3291c.f28095c = String.valueOf(context.hashCode());
                }
            } else {
                f28092a = a(context, C3294f.f28101g, C3294f.f28100f, null);
                Locale locale = Locale.ENGLISH;
                Log.i("Display", "appBoundSize=" + C3294f.f28101g + "x" + C3294f.f28100f + " cp=" + f28092a, new Object[0]);
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public static void J(ActivityBase activityBase, @Nullable k3.g gVar) {
        if (gVar == null) {
            C3291c c3291c = b;
            if (c3291c == null) {
                return;
            }
            String strValueOf = c3291c.f28095c;
            if (activityBase != null) {
                strValueOf = String.valueOf(activityBase.hashCode());
            }
            if (TextUtils.equals(b.f28095c, strValueOf)) {
                b = null;
                synchronized (e) {
                    C3296h.f28117a.clear();
                }
            }
        } else {
            C3295g c3295g = f28092a.f28094a;
            b = a(activityBase, c3295g.f28111a, c3295g.b, gVar);
        }
        Log.d("Display", "initExtra " + b, new Object[0]);
    }

    public static boolean K() {
        return o() == k3.k.d;
    }

    public static boolean L() {
        return Q() || V();
    }

    public static boolean M() {
        return o() == k3.k.f23207h;
    }

    public static boolean N() {
        return O() || M() || K();
    }

    public static boolean O() {
        return o() == k3.k.f23206g;
    }

    public static boolean P() {
        return o() == k3.k.e || o() == k3.k.f23205f;
    }

    public static boolean Q() {
        return o() == k3.k.f23208i;
    }

    public static boolean R() {
        return o() == k3.k.e;
    }

    public static boolean S() {
        return o() == k3.k.b || b0();
    }

    public static boolean T() {
        return o() == k3.k.f23210k;
    }

    public static boolean U() {
        return o() == k3.k.f23204c;
    }

    public static boolean V() {
        return o() == k3.k.f23209j;
    }

    public static boolean W() {
        return o() == k3.k.f23205f;
    }

    public static boolean X() {
        return o() == k3.k.f23211l;
    }

    public static boolean Y() {
        return o() == k3.k.f23213n;
    }

    public static boolean Z() {
        return T() || X() || Y();
    }

    public static C3291c a(Context context, int i10, int i11, k3.g gVar) {
        InterfaceC3298j interfaceC3298jA;
        C3295g c3295gA = C3294f.a(context, i10, i11, gVar);
        C3296h c3296h = e;
        synchronized (c3296h) {
            k3.k kVar = c3295gA.f28114g;
            HashMap map = C3296h.f28117a;
            interfaceC3298jA = (InterfaceC3298j) map.get(kVar);
            if (interfaceC3298jA == null) {
                interfaceC3298jA = c3296h.a(c3295gA);
                map.put(kVar, interfaceC3298jA);
            }
        }
        C3291c c3291c = new C3291c(c3295gA, interfaceC3298jA);
        if (context != null && (context instanceof Activity)) {
            c3291c.f28095c = String.valueOf(context.hashCode());
        }
        return c3291c;
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public static boolean a0(float f10, int i10, int i11, boolean z4) {
        return z4 ? (((float) (i11 * 2)) / 1.0f) / ((float) Math.abs(p(3).height() - p(i10).height())) >= f10 : (((float) (i11 * 2)) / 1.0f) / ((float) Math.abs(p(3).width() - p(i10).width())) >= f10;
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public static boolean b() {
        return e() || c() || d() || EnumC3297i.d.equals(r());
    }

    public static boolean b0() {
        return o() == k3.k.f23212m;
    }

    public static boolean c() {
        return EnumC3297i.f28120c.equals(r());
    }

    public static boolean c0(float f10) {
        return Y() ? ((double) Math.abs((((float) C3294f.f28103i) / ((float) C3294f.f28102h)) - f10)) < 0.02d : ((double) Math.abs((((float) C3294f.f28102h) / ((float) C3294f.f28103i)) - f10)) < 0.02d;
    }

    @Deprecated
    public static boolean d() {
        return EnumC3297i.f28122g.equals(r());
    }

    @JacocoIgnore(ignore = false, key = "isPad", type = 0)
    public static boolean e() {
        return EnumC3297i.b.equals(r());
    }

    @JacocoIgnore(ignore = false, key = "isSupportDisplayThin", type = 0)
    @Deprecated
    public static boolean f() {
        return EnumC3297i.f28121f.equals(r());
    }

    public static Rect g(int i10) {
        return n().b.C(i10);
    }

    public static int h() {
        return n().b.s();
    }

    public static int i() {
        return n().b.q();
    }

    public static int j() {
        return n().b.m();
    }

    public static int k() {
        return n().b.l();
    }

    public static int l() {
        return n().b.x();
    }

    public static int m(boolean z4) {
        float f10;
        float f11;
        int iWidth = p(1).width();
        int iHeight = p(1).height();
        if (z4) {
            f10 = iHeight;
            f11 = iWidth;
        } else {
            f10 = iWidth;
            f11 = iHeight;
        }
        return (int) ((f10 - (f11 / 2.39f)) / 2.0f);
    }

    @JacocoForceIgnore
    public static C3291c n() {
        C3291c c3291c;
        C3291c c3291c2 = b;
        if (c3291c2 != null && (c3291c = f28092a) != null && !TextUtils.equals(c3291c2.f28095c, c3291c.f28095c)) {
            return f28092a;
        }
        C3291c c3291c3 = b;
        if (c3291c3 != null && (d || c3291c3.K() != k3.k.f23204c)) {
            return b;
        }
        if (f28092a == null) {
            I(f28093c);
        }
        return f28092a;
    }

    public static k3.k o() {
        return n().K();
    }

    public static Rect p(int i10) {
        return n().L(i10, true);
    }

    public static Rect q(int i10, boolean z4) {
        return n().L(i10, z4);
    }

    public static EnumC3297i r() {
        return n().b.o();
    }

    public static int s() {
        return n().b.t();
    }

    public static Rect t(int i10) {
        Rect rectG = g(5);
        Rect rectP = p(i10);
        rectP.offset(-rectG.left, -rectG.top);
        return rectP;
    }

    public static int u() {
        return n().b.g();
    }

    public static int v() {
        return n().b.y();
    }

    public static int w() {
        return n().b.w();
    }

    public static Rect x() {
        return n().b.u();
    }

    public static Rect y() {
        return n().b.d();
    }

    public static int z() {
        return n().b.c();
    }
}
