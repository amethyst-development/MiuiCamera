package F3;

import P5.C0996g;
import android.annotation.SuppressLint;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"MissingPermission"})
public final class f implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f2679c = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f2680a;
    public boolean b;

    public f() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.W2()) {
            this.f2680a = new e();
            return;
        }
        c cVar = new c();
        cVar.f2666h = null;
        cVar.f2667i = -1;
        cVar.f2668j = -1;
        cVar.f2669k = -1;
        cVar.f2670l = -1;
        cVar.f2671m = -1;
        cVar.f2672n = -1;
        this.f2680a = cVar;
    }

    public static f T() {
        f fVar = f2679c;
        synchronized (fVar) {
            if (!fVar.f2680a.isInitialized()) {
                fVar.v(false);
            }
        }
        return fVar;
    }

    public static final boolean Z(int i10) {
        return i10 == T().j();
    }

    public static boolean c0(int i10) {
        return i10 == T().x();
    }

    public static boolean d0(int i10) {
        return i10 == T().h() && C3593b.C0436b.f29857a.e.R6();
    }

    public static final boolean e0(int i10) {
        return i10 == T().s();
    }

    public static boolean f0(int i10) {
        return i10 == T().A();
    }

    @Override // F3.a
    public final synchronized int A() {
        return this.f2680a.A();
    }

    @Override // F3.a
    public final boolean B() {
        return this.f2680a.B();
    }

    @Override // F3.a
    public final int C(int i10) {
        throw null;
    }

    @Override // F3.a
    public final synchronized int D() {
        return this.f2680a.D();
    }

    @Override // F3.a
    public final synchronized int F() {
        return this.f2680a.F();
    }

    @Override // F3.a
    public final boolean G() {
        throw null;
    }

    @Override // F3.a
    public final synchronized boolean H() {
        return this.f2680a.H();
    }

    @Override // F3.a
    public final boolean I() {
        throw null;
    }

    @Override // F3.a
    public final synchronized int J() {
        return this.f2680a.J();
    }

    @Override // F3.a
    public final boolean K() {
        throw null;
    }

    @Override // F3.a
    public final int[] L() {
        throw null;
    }

    @Override // F3.a
    public final synchronized boolean M() {
        return this.f2680a.M();
    }

    @Override // F3.a
    public final int N() {
        throw null;
    }

    public final synchronized C0996g O(int i10) {
        return this.f2680a.P(i10);
    }

    @Deprecated
    public final synchronized C0996g P() {
        return this.f2680a.R();
    }

    public final synchronized int Q(int i10) {
        return this.f2680a.E(i10);
    }

    public final synchronized C0996g R() {
        return O(p());
    }

    public final synchronized C0996g S() {
        return O(m());
    }

    public final synchronized C0996g U() {
        return O(F());
    }

    public final synchronized C0996g V() {
        return O(j());
    }

    public final synchronized C0996g W() {
        return O(A());
    }

    public final synchronized C0996g X() {
        return O(s());
    }

    public final synchronized C0996g Y() {
        return O(x());
    }

    @Override // F3.a
    public final boolean a() {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean a0() {
        boolean z4;
        C0996g c0996gP = P();
        if (c0996gP != null) {
            z4 = c0996gP.w() == 0;
        }
        return z4;
    }

    @Override // F3.a
    public final boolean b() {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean b0(int i10) {
        boolean z4;
        C0996g c0996gO = O(i10);
        if (c0996gO != null) {
            z4 = c0996gO.w() == 0;
        }
        return z4;
    }

    @Override // F3.a
    public final int c() {
        throw null;
    }

    @Override // F3.a
    public final synchronized int d() {
        return this.f2680a.d();
    }

    @Override // F3.a
    public final boolean e() {
        throw null;
    }

    @Override // F3.a
    public final synchronized int f() {
        return this.f2680a.f();
    }

    @Override // F3.a
    public final synchronized int g() {
        return this.f2680a.g();
    }

    public final synchronized void g0(int i10) {
        b bVar = this.f2680a;
        synchronized (bVar) {
            bVar.f2662a = i10;
        }
    }

    @Override // F3.a
    public final synchronized int h() {
        return this.f2680a.h();
    }

    @Override // F3.a
    public final synchronized int i() {
        return this.f2680a.i();
    }

    @Override // F3.a
    public final boolean isInitialized() {
        return this.f2680a.isInitialized();
    }

    @Override // F3.a
    public final synchronized int j() {
        return this.f2680a.j();
    }

    @Override // F3.a
    public final int k() {
        throw null;
    }

    @Override // F3.a
    public final synchronized int l() {
        return this.f2680a.l();
    }

    @Override // F3.a
    public final synchronized int m() {
        return this.f2680a.m();
    }

    @Override // F3.a
    public final boolean n(int i10) {
        throw null;
    }

    @Override // F3.a
    public final synchronized int o() {
        return this.f2680a.o();
    }

    @Override // F3.a
    public final synchronized int p() {
        return this.f2680a.p();
    }

    @Override // F3.a
    public final synchronized boolean q() {
        return this.f2680a.q();
    }

    @Override // F3.a
    public final synchronized List<Integer> r(int i10) {
        return this.f2680a.r(i10);
    }

    @Override // F3.a
    public final synchronized void reset() {
        this.f2680a.reset();
    }

    @Override // F3.a
    public final synchronized int s() {
        return this.f2680a.s();
    }

    @Override // F3.a
    public final synchronized int t() {
        return this.f2680a.t();
    }

    @Override // F3.a
    public final int u() {
        throw null;
    }

    @Override // F3.a
    public final void v(boolean z4) {
        if (!N3.d.f(N3.d.f5600a).isEmpty()) {
            this.b = true;
        } else {
            this.f2680a.v(this.b);
            this.b = false;
        }
    }

    @Override // F3.a
    public final synchronized int w() {
        return this.f2680a.w();
    }

    @Override // F3.a
    public final synchronized int x() {
        return this.f2680a.x();
    }

    @Override // F3.a
    public final boolean y() {
        throw null;
    }

    @Override // F3.a
    public final boolean z() {
        return this.f2680a.z();
    }
}
