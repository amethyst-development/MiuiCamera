package Dh;

import Dh.e;
import java.util.Collection;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.smooth.SmoothFrameLayout2;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e.f f2042a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2043c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2044f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f2045g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f2046h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2047i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2048j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2049k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f2050l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f2051m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2052n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2053o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f2054p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f2055q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f2056r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f2057s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f2058t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f2059u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ SmoothFrameLayout2 f2060v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ e f2061w;

    public f(e eVar, e.f fVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, int i29, SmoothFrameLayout2 smoothFrameLayout2) {
        this.f2061w = eVar;
        this.f2042a = fVar;
        this.b = i10;
        this.f2043c = i11;
        this.d = i12;
        this.e = i13;
        this.f2044f = i14;
        this.f2045g = i15;
        this.f2046h = i16;
        this.f2047i = i17;
        this.f2048j = i18;
        this.f2049k = i19;
        this.f2050l = i20;
        this.f2051m = i21;
        this.f2052n = i22;
        this.f2053o = i23;
        this.f2054p = i24;
        this.f2055q = i25;
        this.f2056r = i26;
        this.f2057s = i27;
        this.f2058t = i28;
        this.f2059u = i29;
        this.f2060v = smoothFrameLayout2;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onCancel(Object obj) {
        super.onCancel(obj);
        e eVar = this.f2061w;
        eVar.f2004m0.removeView(this.f2060v);
        eVar.f2004m0.removeView(eVar.f2006o0);
        eVar.f2004m0.removeView(eVar.f2005n0);
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onComplete(Object obj) {
        super.onComplete(obj);
        e eVar = this.f2061w;
        eVar.f2004m0.removeView(this.f2060v);
        eVar.f2004m0.removeView(eVar.f2006o0);
        eVar.f2004m0.removeView(eVar.f2005n0);
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
        super.onUpdate(obj, collection);
        UpdateInfo updateInfoFindByName = UpdateInfo.findByName(collection, "fraction");
        if (updateInfoFindByName != null) {
            float floatValue = updateInfoFindByName.getFloatValue();
            if (floatValue >= 1.0f) {
                this.f2042a.f2041f.end();
            }
            float f10 = 0;
            int i10 = (int) (((this.e - r1) * floatValue) + this.d);
            int i11 = (int) (((this.f2045g - r2) * floatValue) + this.f2044f);
            e eVar = this.f2061w;
            eVar.f2005n0.b((int) ((this.b * floatValue) + f10), (int) ((this.f2043c * floatValue) + f10), i10, i11);
            eVar.f2005n0.a();
            int i12 = (int) (((this.f2047i - r13) * floatValue) + this.f2046h);
            int i13 = (int) (((this.f2049k - r13) * floatValue) + this.f2048j);
            int i14 = (int) (((this.f2051m - r13) * floatValue) + this.f2050l);
            eVar.f2006o0.b(i12, i13, i14, (int) (((this.f2053o - r13) * floatValue) + this.f2052n));
            eVar.f2006o0.a();
            this.f2042a.a(i12, i13, i14, (int) (((this.f2059u - r13) * floatValue) + this.f2058t), (int) (((this.f2055q - r13) * floatValue) + this.f2054p), (int) (((this.f2057s - r13) * floatValue) + this.f2056r));
        }
    }
}
