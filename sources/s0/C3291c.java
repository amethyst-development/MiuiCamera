package s0;

import android.content.Context;
import android.graphics.Rect;
import com.android.camera.log.Log;

/* JADX INFO: renamed from: s0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3291c implements InterfaceC3298j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3295g f28094a;
    public final InterfaceC3298j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f28095c;

    public C3291c(C3295g c3295g, InterfaceC3298j interfaceC3298j) {
        this.f28094a = c3295g;
        this.b = interfaceC3298j;
        if (interfaceC3298j instanceof AbstractC3289a) {
            ((AbstractC3289a) interfaceC3298j).K(c3295g);
        }
        Log.d("DisplayAdapter", "create DisplayAdapter, param " + c3295g, new Object[0]);
    }

    @Override // s0.InterfaceC3298j
    public final int A() {
        return this.b.A();
    }

    @Override // s0.InterfaceC3298j
    public final int B() {
        return this.b.B();
    }

    @Override // s0.InterfaceC3298j
    public final Rect C(int i10) {
        return this.b.C(i10);
    }

    @Override // s0.InterfaceC3298j
    public final int D() {
        return this.b.D();
    }

    @Override // s0.InterfaceC3298j
    public final Rect E() {
        return this.b.E();
    }

    @Override // s0.InterfaceC3298j
    public final int F() {
        return this.b.F();
    }

    @Override // s0.InterfaceC3298j
    public final int G(Context context) {
        return this.b.G(context);
    }

    @Override // s0.InterfaceC3298j
    public final int H(Context context) {
        return this.b.H(context);
    }

    @Override // s0.InterfaceC3298j
    public final int I() {
        return this.b.I();
    }

    @Override // s0.InterfaceC3298j
    public final int J() {
        return this.b.J();
    }

    public final k3.k K() {
        C3295g c3295g = this.f28094a;
        if (c3295g != null) {
            return c3295g.f28114g;
        }
        Log.e("DisplayAdapter", "DisplayParameter is null, fallback to default mode", new Object[0]);
        return k3.k.f23203a;
    }

    public final synchronized Rect L(int i10, boolean z4) {
        Rect rectI;
        Q3.a aVar;
        k3.g gVar = this.f28094a.f28115h;
        rectI = this.b.i(i10);
        if (gVar != null && z4 && (aVar = ((k3.a) gVar).f23171l) != null) {
            rectI = aVar.overlayRect(i10, rectI);
        }
        return rectI;
    }

    @Override // s0.InterfaceC3298j
    public final boolean a() {
        return this.b.a();
    }

    @Override // s0.InterfaceC3298j
    public final int[] b(boolean z4) {
        return this.b.b(z4);
    }

    @Override // s0.InterfaceC3298j
    public final int c() {
        return this.b.c();
    }

    @Override // s0.InterfaceC3298j
    public final Rect d() {
        return this.b.d();
    }

    @Override // s0.InterfaceC3298j
    public final int e() {
        return this.b.e();
    }

    @Override // s0.InterfaceC3298j
    public final int f() {
        return this.b.f();
    }

    @Override // s0.InterfaceC3298j
    public final int g() {
        return this.b.g();
    }

    @Override // s0.InterfaceC3298j
    public final int h(Context context) {
        return this.b.h(context);
    }

    @Override // s0.InterfaceC3298j
    public final Rect i(int i10) {
        return L(i10, true);
    }

    @Override // s0.InterfaceC3298j
    public final int j(Context context) {
        return this.b.j(context);
    }

    @Override // s0.InterfaceC3298j
    public final int k() {
        return this.b.k();
    }

    @Override // s0.InterfaceC3298j
    public final int l() {
        return this.b.l();
    }

    @Override // s0.InterfaceC3298j
    public final int m() {
        return this.b.m();
    }

    @Override // s0.InterfaceC3298j
    public final int n(int i10) {
        return this.b.n(i10);
    }

    @Override // s0.InterfaceC3298j
    public final EnumC3297i o() {
        return this.b.o();
    }

    @Override // s0.InterfaceC3298j
    public final int p() {
        return this.b.p();
    }

    @Override // s0.InterfaceC3298j
    public final int q() {
        return this.b.q();
    }

    @Override // s0.InterfaceC3298j
    public final boolean r(int i10, int i11) {
        return this.b.r(i10, i11);
    }

    @Override // s0.InterfaceC3298j
    public final int s() {
        return this.b.s();
    }

    @Override // s0.InterfaceC3298j
    public final int t() {
        return this.b.t();
    }

    public final String toString() {
        return "DisplayAdapter{mKey='" + this.f28095c + ",DisplayMode='" + K() + "'}";
    }

    @Override // s0.InterfaceC3298j
    public final Rect u() {
        return this.b.u();
    }

    @Override // s0.InterfaceC3298j
    public final float[] v(Context context, int i10) {
        return this.b.v(context, i10);
    }

    @Override // s0.InterfaceC3298j
    public final int w() {
        return this.b.w();
    }

    @Override // s0.InterfaceC3298j
    public final int x() {
        return this.b.x();
    }

    @Override // s0.InterfaceC3298j
    public final int y() {
        return this.b.y();
    }

    @Override // s0.InterfaceC3298j
    public final int z() {
        return this.b.z();
    }
}
