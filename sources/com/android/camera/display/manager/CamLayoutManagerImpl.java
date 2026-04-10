package com.android.camera.display.manager;

import A.B2;
import A.C0542c0;
import A.C0576j;
import Eg.E0;
import F0.c;
import Q1.d;
import Q1.e;
import V3.D0;
import V3.InterfaceC1059a0;
import Wb.f;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import c5.C1427b;
import com.android.camera.ActivityBase;
import com.android.camera.SensorStateManager;
import com.android.camera.data.data.s;
import com.android.camera.data.data.v;
import com.android.camera.display.manager.b;
import com.android.camera.log.Log;
import com.android.camera.ui.C1576g;
import f0.u0;
import k3.g;
import k3.h;
import k3.i;
import k3.k;
import k3.l;
import k3.o;
import l3.C2872i;
import s0.AbstractC3289a;
import s0.C3290b;
import s0.C3294f;
import s0.C3295g;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public class CamLayoutManagerImpl extends ExtraModuleManagerImpl implements CamLayoutManager, SensorStateManager.m {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final boolean f12895m = f.c("camera.test.folddevicestate", false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static long f12896n = -1;
    public final String d;
    public i e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k3.a f12897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ActivityBase f12898g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f12899h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12900i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Boolean f12901j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final InterfaceC1059a0 f12902k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ActivityBase f12903l;

    public CamLayoutManagerImpl(@NonNull ActivityBase activityBase, int i10, @NonNull InterfaceC1059a0 interfaceC1059a0, @NonNull ActivityBase activityBase2, @NonNull ActivityBase activityBase3, @NonNull ActivityBase activityBase4) {
        super(activityBase);
        this.f12900i = -1;
        String str = "CamLayoutManagerImpl@" + activityBase.hashCode();
        this.d = str;
        this.f12903l = activityBase2;
        this.f12898g = activityBase4;
        this.f12902k = interfaceC1059a0;
        this.f12899h = new b(activityBase3);
        i iVarF = E0.f(this.f12904a, activityBase2.Si().f18265h, i10, interfaceC1059a0, this.f12900i);
        this.e = iVarF;
        k3.a aVarD = E0.d(iVarF);
        this.f12897f = aVarD;
        C3290b.J(this.f12904a, aVarD);
        Log.d(str, "init " + this.f12897f + ", debug " + f12895m, new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    @Override // com.android.camera.SensorStateManager.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(int i10) {
        if (f12895m) {
            return;
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        int i11 = 3;
        int i12 = -1;
        if (!C3594c.d()) {
            c3593b.getClass();
            if (C3594c.c()) {
                int i13 = this.f12900i;
                if (i10 < (i13 == 1 ? 120 : 70)) {
                    i11 = 1;
                } else if (i10 < 150.0f) {
                    i11 = 2;
                } else if (i10 > 180) {
                    i11 = -1;
                }
                if (i11 != 1 || i13 == 1) {
                    if (i13 == 1 && i11 == 2 && !this.f12901j.booleanValue()) {
                        s.f(false);
                    }
                } else if (Z.a.g().f20613p) {
                    this.f12901j = Boolean.TRUE;
                } else {
                    this.f12901j = Boolean.FALSE;
                    s.f(true);
                }
            }
            if (this.f12900i == i12) {
                StringBuilder sbG = Mf.f.g(i10, "angle change: ", ", fold: ");
                sbG.append(d.b(this.f12900i));
                sbG.append("->");
                sbG.append(d.b(i12));
                Log.d(this.d, sbG.toString(), new Object[0]);
                this.f12900i = i12;
                g(l.f23216c);
                return;
            }
            return;
        }
        if (i10 < 160.0f) {
            i11 = 2;
        } else if (i10 > 180) {
            i11 = -1;
        }
        i12 = i11;
        if (this.f12900i == i12) {
        }
    }

    @Override // com.android.camera.SensorStateManager.m
    public final void b(int i10) {
        int i11 = this.e.d;
        int iG = C3294f.g(i10);
        Log.d(this.d, B2.e(i11, iG, "onDeviceOrientationChange  ", "->"), new Object[0]);
        if (Math.abs(i11 - iG) == 180) {
            this.e.d = iG;
            this.f12897f.f23167h = iG;
        }
    }

    @Override // com.android.camera.display.manager.ExtraModuleManagerImpl
    public final boolean d(@NonNull Configuration configuration) {
        Log.d(this.d, "onOrientationChange : " + configuration.orientation, new Object[0]);
        return g(l.e);
    }

    public final boolean e() {
        return this.f12899h.f12910c != F0.i.f2534a;
    }

    public final void f(final g gVar) {
        ActivityBase activityBase;
        Q3.a aVar;
        ActivityBase activityBase2 = this.f12904a;
        k3.a aVar2 = (k3.a) gVar;
        aVar2.n(activityBase2, aVar2.f23164c, v.f());
        aVar2.n(activityBase2, aVar2.d, aVar2.f());
        aVar2.m(activityBase2);
        aVar2.l(activityBase2);
        final b bVar = this.f12899h;
        if (bVar != null) {
            final ActivityBase activityBase3 = this.f12904a;
            final k3.a aVar3 = this.f12897f;
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.o0() && (activityBase = bVar.d) != null) {
                int i10 = aVar3.f23167h;
                int i11 = aVar2.f23167h;
                C3295g c3295gA = C3294f.a(activityBase3, C3294f.f28101g, C3294f.f28100f, gVar);
                AbstractC3289a abstractC3289aA = aVar2.f23170k.a(c3295gA);
                abstractC3289aA.K(c3295gA);
                Log.d("DisplayAdapter", "create DisplayAdapter, param " + c3295gA, new Object[0]);
                int iB = ((u0) Z.a.i().v(u0.class)).b();
                g gVar2 = c3295gA.f28115h;
                Rect rectI = abstractC3289aA.i(iB);
                if (gVar2 != null && (aVar = ((k3.a) gVar2).f23171l) != null) {
                    rectI = aVar.overlayRect(iB, rectI);
                }
                Rect rect = rectI;
                Rect rectUi = activityBase.Ui(i10, i11);
                final b.a aVar4 = new b.a();
                aVar4.f12911a = activityBase3;
                aVar4.b = aVar3;
                aVar4.f12912c = gVar;
                Log.d("CamLayoutAnimationMgr", "startPreviewAnimation :" + rectUi + " -> " + rect, new Object[0]);
                C2872i c2872i = bVar.f12909a;
                if (c2872i != null && c2872i.isStarted()) {
                    bVar.f12909a.cancel();
                    Log.d("CamLayoutAnimationMgr", "startPreviewAnimation, cancel animation", new Object[0]);
                }
                if (rectUi.equals(rect)) {
                    Log.d("CamLayoutAnimationMgr", "startPreviewAnimation skip s1 caz src == dst.", new Object[0]);
                    activityBase.vj(rect);
                    int iMin = Math.min(rect.width(), rect.height());
                    int iMax = Math.max(rect.width(), rect.height());
                    C1576g c1576g = activityBase.f11982f0;
                    if (c1576g != null) {
                        c1576g.getHolder().setFixedSize(iMin, iMax);
                    }
                    aVar4.onAnimationEnd(null);
                } else if (rectUi.isEmpty()) {
                    Log.d("CamLayoutAnimationMgr", "startPreviewAnimation skip caz src is empty.", new Object[0]);
                    activityBase.vj(rect);
                    int iMin2 = Math.min(rect.width(), rect.height());
                    int iMax2 = Math.max(rect.width(), rect.height());
                    C1576g c1576g2 = activityBase.f11982f0;
                    if (c1576g2 != null) {
                        c1576g2.getHolder().setFixedSize(iMin2, iMax2);
                    }
                    aVar4.onAnimationEnd(null);
                } else {
                    F0.i iVar = aVar3.s() == gVar.s() ? F0.i.b : F0.i.f2535c;
                    Log.d("LayoutChangeType", "getLayoutChangeType " + iVar, new Object[0]);
                    bVar.f12910c = iVar;
                    C2872i c2872i2 = new C2872i();
                    c2872i2.f23429a = rectUi;
                    c2872i2.b = rect;
                    c2872i2.setObjectValues(rectUi, rect);
                    c2872i2.setEvaluator(new RectEvaluator());
                    c2872i2.setInterpolator(new Ui.g());
                    c2872i2.setDuration(b.f12908f);
                    c2872i2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: F0.a
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            com.android.camera.display.manager.b bVar2 = bVar;
                            bVar2.getClass();
                            Rect rect2 = (Rect) valueAnimator.getAnimatedValue();
                            ActivityBase activityBase4 = bVar2.d;
                            activityBase4.vj(rect2);
                            float animatedFraction = valueAnimator.getAnimatedFraction();
                            o oVar = o.b;
                            if (activityBase4 != null) {
                                activityBase4.vb(aVar3, rect2, animatedFraction, oVar);
                            }
                            b.a aVar5 = aVar4;
                            k3.g gVar3 = aVar5.b;
                            k3.g gVar4 = aVar5.f12912c;
                            if (com.android.camera.display.manager.b.a(gVar3, gVar4)) {
                                ((k3.a) gVar4).k(aVar5.f12911a, k3.h.b, valueAnimator.getAnimatedFraction(), gVar3);
                            }
                        }
                    });
                    c2872i2.addListener(new a(bVar, aVar3, rectUi, aVar4, rect));
                    Log.d("CamLayoutAnimationMgr", "start animator.", new Object[0]);
                    bVar.f12909a = c2872i2;
                    c2872i2.start();
                }
            }
            if (b.a(aVar3, gVar)) {
                ValueAnimator valueAnimator = bVar.b;
                if (valueAnimator != null && valueAnimator.isStarted()) {
                    bVar.b.cancel();
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                bVar.b = valueAnimatorOfFloat;
                C0542c0.p(valueAnimatorOfFloat);
                bVar.b.setDuration(b.e);
                bVar.b.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: F0.b
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        k3.g gVar3 = aVar3;
                        k3.g gVar4 = gVar;
                        if (com.android.camera.display.manager.b.a(gVar3, gVar4)) {
                            float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ((k3.a) gVar4).k(activityBase3, k3.h.f23194a, fFloatValue, gVar3);
                        }
                    }
                });
                bVar.b.addListener(new c(activityBase3, gVar, aVar3));
                bVar.b.start();
            }
        }
        ActivityBase activityBase4 = this.f12898g;
        if (activityBase4 != null) {
            activityBase4.onLayoutChange(this.f12897f, gVar);
        }
    }

    public final boolean g(l lVar) {
        String str;
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.o0()) {
            return false;
        }
        if (this.f12898g != null && C3594c.c() && C3290b.S() && ((Boolean) D0.impl().map(new C0576j(i)).orElse(Boolean.FALSE)).booleanValue()) {
            return false;
        }
        ActivityBase activityBase = this.f12903l;
        i iVarF = E0.f(this.f12904a, activityBase.Si().f18265h, activityBase.Zh(), this.f12902k, this.f12900i);
        boolean zEquals = iVarF.equals(this.e);
        StringBuilder sb2 = new StringBuilder("updateLayout ");
        sb2.append(!zEquals);
        sb2.append(", type ");
        sb2.append(lVar);
        sb2.append(", s.1 ");
        sb2.append(this.e);
        sb2.append(" -> ");
        sb2.append(iVarF);
        String str2 = this.d;
        Log.d(str2, sb2.toString(), new Object[0]);
        if (zEquals && lVar != l.b && lVar != l.f23218g) {
            return false;
        }
        k3.a aVarD = E0.d(iVarF);
        i iVar = this.e;
        boolean z7 = iVar.f23199g != iVarF.f23199g;
        int i10 = iVar.d;
        int i11 = iVarF.d;
        boolean z10 = (i10 == i11 || Math.abs(i10 - i11) == 180) ? false : true;
        if (z7 && z10) {
            Log.d(str2, "updateLayout s.2 ", new Object[0]);
            ActivityBase activityBase2 = this.f12904a;
            k3.a aVar = this.f12897f;
            ActivityBase activityBase3 = this.f12899h.d;
            if (activityBase3 != null) {
                Rect rectUi = activityBase3.Ui(aVar.f23167h, aVarD.f23167h);
                activityBase3.vj(rectUi);
                int iMin = Math.min(rectUi.width(), rectUi.height());
                int iMax = Math.max(rectUi.width(), rectUi.height());
                C1576g c1576g = activityBase3.f11982f0;
                if (c1576g != null) {
                    c1576g.getHolder().setFixedSize(iMin, iMax);
                }
            }
            if (b.a(aVar, aVarD)) {
                aVarD.k(activityBase2, h.f23194a, 0.0f, aVar);
            }
            this.e.d = iVarF.d;
            this.f12897f.f23167h = iVarF.d;
            return true;
        }
        k3.a aVarD2 = E0.d(iVarF);
        boolean zE = this.f12897f.e(aVarD2);
        boolean z11 = !zE;
        StringBuilder sb3 = new StringBuilder("updateLayout s.3 layout ");
        sb3.append(aVarD2);
        sb3.append(", needReset2TargetMode ");
        sb3.append(z11);
        sb3.append(", gallery opened ");
        sb3.append(Z.a.g().f20610m);
        sb3.append(", laptop switch ");
        sb3.append(Z.a.g().f20611n);
        if (C3294f.t()) {
            str = ", reverse simple " + Z.a.g().f20614q;
        } else {
            str = "";
        }
        sb3.append(str);
        Log.d(str2, sb3.toString(), new Object[0]);
        C3290b.J(this.f12904a, aVarD2);
        if (activityBase.Zh() != 160 && !zE) {
            activityBase.m9(5);
        }
        f(aVarD2);
        if (!zE && iVarF.f23199g == this.e.f23199g) {
            k kVarS = this.f12897f.s();
            k kVarS2 = aVarD2.s();
            k kVar = k.d;
            k kVar2 = k.f23209j;
            k kVar3 = k.f23208i;
            k kVar4 = k.e;
            int i12 = (kVarS == kVar || kVarS == kVar4 || kVarS == kVar3 || kVarS == kVar2) ? 1 : 0;
            String str3 = i12 != ((kVarS2 == kVar || kVarS2 == kVar4 || kVarS2 == kVar3 || kVarS2 == kVar2) ? 1 : 0) ? "flip" : i12 != 0 ? C3594c.c() ? "fold" : "rotation" : "click";
            G4.a.e("watch_shoot", C1427b.a(aVarD2.s()), str3, "none");
            if (lVar != l.f23222k && (aVarD2.s() == kVar3 || aVarD2.s() == kVar2)) {
                G4.a.e(TextUtils.equals(str3, "flip") ? "split_screen" : "split_screen_exchange", C3290b.V() ? "down" : com.xiaomi.onetrack.h.d.a.f20301j, str3, "none");
            }
        }
        this.e = iVarF;
        this.f12897f = aVarD2;
        return z11;
    }

    @Override // com.android.camera.display.manager.ExtraModuleManagerImpl
    public final void onCreate() {
        super.onCreate();
        Log.d(this.d, "onCreate", new Object[0]);
        this.b = new Configuration(this.f12904a.getResources().getConfiguration());
        f12896n = System.currentTimeMillis();
        f(this.f12897f);
    }

    @Override // com.android.camera.display.manager.ExtraModuleManagerImpl
    public final void onDestroy() {
        Log.d(this.d, "onDestroy", new Object[0]);
        C3290b.J(this.f12904a, null);
        this.f12898g = null;
        this.f12904a = null;
        this.e = null;
        this.b = null;
        this.f12901j = Boolean.FALSE;
        super.onDestroy();
    }

    @Override // Q1.d.InterfaceC0089d
    public final void onFoldStateChange(int i10, int i11, boolean z4) {
        if (f12895m) {
            Log.d(this.d, "state change " + d.b(i10) + ", base state change " + z4, new Object[0]);
            g(l.d);
        }
    }

    @Override // com.android.camera.display.manager.ExtraModuleManagerImpl
    public final void onResume() {
        super.onResume();
        Log.d(this.d, "onResume", new Object[0]);
    }

    @Override // com.android.camera.display.manager.ExtraModuleManagerImpl
    public final void onStart() {
        super.onStart();
        Log.d(this.d, "onStart " + System.currentTimeMillis() + ", sTimeOutLastTime " + f12896n, new Object[0]);
        e.c().f7980a.c(this);
        if (System.currentTimeMillis() - f12896n >= 30000) {
            Z.a.g().f20610m = false;
            Z.a.g().f20611n = false;
            f12896n = System.currentTimeMillis();
        }
        g(l.b);
    }

    @Override // com.android.camera.display.manager.ExtraModuleManagerImpl
    public final void onStop() {
        super.onStop();
        Log.d(this.d, "onStop", new Object[0]);
        e.c().f7980a.d(this);
        f12896n = System.currentTimeMillis();
        Boolean bool = this.f12901j;
        if (bool != null && !bool.booleanValue() && Z.a.g().f20613p) {
            s.f(false);
        }
        this.f12900i = -1;
    }
}
