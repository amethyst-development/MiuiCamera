package s3;

import A.N2;
import A.O;
import A.X;
import android.graphics.Rect;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import s0.C3290b;

/* JADX INFO: renamed from: s3.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3309e implements InterfaceC3310f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f28200c;
    public String d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f28201f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f28202g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f28205j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f28206k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Rect f28207l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Rect f28208m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f28209n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f28210o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile boolean f28211p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f28212q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f28214s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C1497p f28215t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f28216u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f28217v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f28218w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f28219x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f28199a = new AtomicBoolean(false);
    public final AtomicBoolean b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f28203h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f28204i = 10;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f28213r = false;

    @Override // s3.InterfaceC3310f
    public final boolean A() {
        return this.f28213r;
    }

    @Override // s3.InterfaceC3310f
    public final int B() {
        return this.f28214s;
    }

    @Override // s3.InterfaceC3310f
    public final void C(boolean z4) {
        this.f28211p = z4;
    }

    @Override // s3.InterfaceC3310f
    public final boolean D() {
        return this.f28210o;
    }

    @Override // s3.InterfaceC3310f
    public final void E(boolean z4) {
        this.f28199a.set(z4);
    }

    @Override // s3.InterfaceC3310f
    @JacocoIgnore(ignore = false, key = "isSupportGradienter", type = 0)
    public final void F(boolean z4) {
        this.e = z4;
    }

    @Override // s3.InterfaceC3310f
    public final C1497p G() {
        return this.f28215t;
    }

    @Override // s3.InterfaceC3310f
    public final void H(boolean z4) {
        this.f28209n = z4;
    }

    @Override // s3.InterfaceC3310f
    public final void I(boolean z4) {
        this.f28210o = z4;
    }

    @Override // s3.InterfaceC3310f
    public final boolean J() {
        return this.f28216u;
    }

    @Override // s3.InterfaceC3310f
    @JacocoIgnore(ignore = false, key = "isSupportTrackFocus", type = 2)
    public final boolean K() {
        return this.f28201f;
    }

    @Override // s3.InterfaceC3310f
    public final void L(Rect rect) {
        if (C3290b.U() && rect.top < C3290b.G()) {
            rect.top = C3290b.G();
        }
        this.f28207l = rect;
    }

    @Override // s3.InterfaceC3310f
    public final boolean M() {
        return this.f28205j;
    }

    @Override // s3.InterfaceC3310f
    public final void N(String str) {
        Log.d("BaseModuleStateManager", N2.g("setVolumeKeyFunction: ", str), new Object[0]);
        this.f28203h = str;
    }

    @Override // s3.InterfaceC3310f
    public final void O(boolean z4) {
        this.f28216u = z4;
    }

    @Override // s3.InterfaceC3310f
    @JacocoIgnore(ignore = false, key = "isCloseFocusSupport", type = 2)
    public final boolean P() {
        return this.f28202g;
    }

    @Override // s3.InterfaceC3310f
    public final void Q(int i10) {
        this.f28219x = (i10 & 4) > 0;
    }

    @Override // s3.InterfaceC3310f
    public final void a(Rect rect) {
        this.f28206k = rect;
    }

    @Override // s3.InterfaceC3310f
    public final void b(Rect rect) {
        if (!C3290b.U() && !C3290b.L() && !C3290b.P() && rect.height() <= rect.width()) {
            rect = C3290b.p(0);
        }
        this.f28208m = rect;
    }

    @Override // s3.InterfaceC3310f
    public final Rect c() {
        return this.f28208m;
    }

    @Override // s3.InterfaceC3310f
    @JacocoForceIgnore
    public final void d(boolean z4) {
        this.f28205j = z4;
    }

    @Override // s3.InterfaceC3310f
    public final void e(boolean z4) {
        this.f28200c = z4;
    }

    @Override // s3.InterfaceC3310f
    public final void f(boolean z4) {
        this.f28217v = z4;
    }

    @Override // s3.InterfaceC3310f
    @JacocoIgnore(ignore = false, key = "isSupportGradienter", type = 0)
    public final boolean g() {
        return this.e;
    }

    @Override // s3.InterfaceC3310f
    public final Rect h() {
        return this.f28206k;
    }

    @Override // s3.InterfaceC3310f
    public final long h0() {
        return this.f28212q;
    }

    @Override // s3.InterfaceC3310f
    public final boolean i() {
        return this.f28219x;
    }

    @Override // s3.InterfaceC3310f
    public final boolean isCreated() {
        return this.f28199a.get();
    }

    @Override // s3.InterfaceC3310f
    public final boolean isDeparted() {
        return this.b.get();
    }

    @Override // s3.InterfaceC3310f
    public final boolean isIgnoreTouchEvent() {
        return this.f28211p;
    }

    @Override // s3.InterfaceC3310f
    public final boolean isPaused() {
        return this.f28200c;
    }

    @Override // s3.InterfaceC3310f
    public final void j(boolean z4) {
        this.f28213r = z4;
    }

    @Override // s3.InterfaceC3310f
    public final String k() {
        return this.d;
    }

    @Override // s3.InterfaceC3310f
    public final void k0(boolean z4) {
        Log.d("BaseModuleStateManager", O.b("setKeyFocusPressed: ", z4), new Object[0]);
        this.f28218w = z4;
    }

    @Override // s3.InterfaceC3310f
    public final boolean l() {
        return this.f28217v;
    }

    @Override // s3.InterfaceC3310f
    @JacocoIgnore(ignore = false, key = "isSupportTrackFocus", type = 2)
    public final void m(boolean z4) {
        this.f28201f = z4;
    }

    @Override // s3.InterfaceC3310f
    public final void n(long j10) {
        this.f28212q = j10;
    }

    @Override // s3.InterfaceC3310f
    public final String o() {
        return this.f28203h;
    }

    @Override // s3.InterfaceC3310f
    public final void p(C1497p c1497p) {
        this.f28215t = c1497p;
    }

    @Override // s3.InterfaceC3310f
    public final void q(int i10) {
        X.k(i10, "setTriggerMode ", "BaseModuleStateManager");
        this.f28204i = i10;
    }

    @Override // s3.InterfaceC3310f
    public final boolean r() {
        return this.f28209n;
    }

    @Override // s3.InterfaceC3310f
    public final Rect s() {
        return this.f28207l;
    }

    @Override // s3.InterfaceC3310f
    public final int t() {
        return this.f28204i;
    }

    @Override // s3.InterfaceC3310f
    @JacocoIgnore(ignore = false, key = "isCloseFocusSupport", type = 2)
    public final void u(boolean z4) {
        this.f28202g = z4;
    }

    @Override // s3.InterfaceC3310f
    public final void v(String str) {
        this.d = str;
    }

    @Override // s3.InterfaceC3310f
    public final boolean w() {
        return this.f28199a.get() && !this.b.get();
    }

    @Override // s3.InterfaceC3310f
    public final void x(int i10) {
        this.f28214s = i10;
    }

    @Override // s3.InterfaceC3310f
    public final void y(boolean z4) {
        this.b.set(z4);
    }

    @Override // s3.InterfaceC3310f
    public final boolean z() {
        return this.f28218w;
    }
}
