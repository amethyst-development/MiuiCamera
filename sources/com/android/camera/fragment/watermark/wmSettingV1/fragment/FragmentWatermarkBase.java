package com.android.camera.fragment.watermark.wmSettingV1.fragment;

import A.C0628t2;
import A.P0;
import H.m;
import J.e;
import S3.f;
import S3.g;
import Ti.b;
import V3.InterfaceC1058a;
import V3.InterfaceC1065d0;
import X.h;
import Xb.I;
import Z.a;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.data.data.v;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.watermark.wmSettingV1.fragment.FragmentWatermarkBase;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import f0.C2300b;
import f0.u0;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import s0.AbstractC3289a;
import s0.C3290b;
import s0.C3294f;
import s0.C3295g;
import s0.C3296h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentWatermarkBase extends BaseFragment implements InterfaceC1058a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FrameLayout f15080a;
    public e[] b;
    public String d;
    public Rect e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f15082f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15084h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObjectAnimator f15085i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f15086j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15081c = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f15083g = new Handler(Looper.getMainLooper());

    public static Rect wc() {
        Rect rectG = C3290b.g(5);
        Rect rectF = v.f();
        rectF.offset(-rectG.left, -rectG.top);
        return rectF;
    }

    public abstract e Ac(int i10, String str);

    public abstract void Gd(View view);

    public void Td(C2300b c2300b, m mVar) {
        if (mVar == null) {
            c2300b.f21781f = null;
            c2300b.f21782g = null;
        } else {
            if (c2300b.f21783h != 188) {
                c2300b.f21781f = mVar;
                return;
            }
            int i10 = mVar.b;
            if (i10 == 11) {
                c2300b.f21781f = mVar;
            } else if (i10 == 12) {
                c2300b.f21782g = mVar;
            }
        }
    }

    public void We() {
        int i10;
        C2300b c2300b = (C2300b) a.i().v(C2300b.class);
        m mVarJ = c2300b == null ? null : c2300b.j();
        if (mVarJ == null) {
            return;
        }
        if (Objects.equals(mVarJ.f3225a, "punch_in_location") && (this.mCurrentMode != 163 || !b.o() || !a.f().O())) {
            X0();
        } else if (Objects.equals(mVarJ.f3225a, "punch_in_location") || (i10 = this.mCurrentMode) == 205 || i10 == 188) {
            ke(wc(), c2300b, mVarJ, "major_level");
        }
    }

    @Override // V3.InterfaceC1058a
    public final void Xc(m mVar) {
        Td((C2300b) a.i().v(C2300b.class), mVar);
        if (mVar == null) {
            return;
        }
        mVar.f3235n.clear();
        mVar.f3236o.clear();
        if (this.f15080a != null) {
            We();
        }
    }

    public abstract void Zc(m mVar, e eVar, FrameLayout.LayoutParams layoutParams);

    @Override // V3.InterfaceC1058a
    public final int ei() {
        return this.f15084h;
    }

    public abstract void ie(int[] iArr, Rect rect, C2300b c2300b, m mVar);

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        this.f15080a = (FrameLayout) view;
    }

    @Override // V3.InterfaceC1058a
    public final void k6(int i10) {
        ud(i10, this.f15080a);
    }

    public final void ke(final Rect rect, final C2300b c2300b, final m mVar, String str) {
        Log.d(this.TAG, "updateWatermarkItemRotation E", new Object[0]);
        mVar.f3233l = false;
        final e eVarAc = Ac(mVar.b, mVar.f3225a);
        Log.d(this.TAG, "getSelectedLayout: " + eVarAc.getClass(), new Object[0]);
        eVarAc.a(mVar);
        Zc(mVar, eVarAc, eVarAc.b(this.f15082f, getDegree(), mVar, this.e));
        eVarAc.f(mVar);
        this.f15086j = str;
        Handler handler = this.f15083g;
        handler.removeCallbacksAndMessages(str);
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        handler.postDelayed(new Runnable() { // from class: G2.a
            @Override // java.lang.Runnable
            public final void run() {
                FragmentWatermarkBase fragmentWatermarkBase = this.f2990a;
                fragmentWatermarkBase.f15084h = C3294f.f(fragmentWatermarkBase.getActivity()) + fragmentWatermarkBase.getDegree();
                Rect rect2 = fragmentWatermarkBase.e;
                int degree = fragmentWatermarkBase.getDegree();
                float scaleX = fragmentWatermarkBase.f15080a.getScaleX();
                e eVar = eVarAc;
                m mVar2 = mVar;
                eVar.c(scaleX, degree, mVar2, rect2);
                fragmentWatermarkBase.ie(eVar.h(fragmentWatermarkBase.f15080a.getScaleX()), rect, c2300b, mVar2);
                boolean zI = eVar.i();
                if (zI) {
                    fragmentWatermarkBase.ud(0, eVar.getLayout());
                    fragmentWatermarkBase.Gd(eVar.g());
                } else {
                    fragmentWatermarkBase.ud(4, eVar.getLayout());
                }
                atomicBoolean.set(zI);
            }
        }, str, 0L);
        handler.postDelayed(new G2.b(0, this, eVarAc, mVar, atomicBoolean), str, 200L);
        final View layout = eVarAc.getLayout();
        if (C0628t2.f402f.d) {
            layout.setOnClickListener(new View.OnClickListener() { // from class: G2.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FragmentWatermarkBase fragmentWatermarkBase = this.f2995a;
                    fragmentWatermarkBase.getClass();
                    InterfaceC1065d0.impl().ifPresent(new P0(19));
                    View view2 = layout;
                    view2.postDelayed(new d(0, fragmentWatermarkBase, view2), 100L);
                }
            });
        }
        Log.d(this.TAG, "updateWatermarkItemRotation: X", new Object[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.f15083g.removeCallbacksAndMessages(null);
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void onShot(h hVar) {
        super.onShot(hVar);
        if (a.i().f21958y || a.i().f21957x) {
            int iOrdinal = hVar.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                k6(4);
                return;
            }
            if (iOrdinal == 4 || iOrdinal == 7) {
                k6(0);
                C2300b c2300b = (C2300b) a.i().v(C2300b.class);
                m mVarJ = c2300b == null ? null : c2300b.j();
                if (mVarJ == null) {
                    return;
                }
                this.f15083g.postDelayed(new G2.b(0, this, Ac(mVarJ.b, mVarJ.f3225a), mVarJ, new AtomicBoolean(true)), this.f15086j, 200L);
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        ((g) fVar).a(InterfaceC1058a.class, this);
    }

    public void ud(int i10, View view) {
        if (view == null || view.getVisibility() == i10) {
            return;
        }
        if (i10 != 0) {
            if (view.getVisibility() == 0) {
                view.setVisibility(i10);
                return;
            }
            return;
        }
        if (this.f15085i == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
            this.f15085i = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(200L);
            this.f15085i.setInterpolator(new Ui.g());
        }
        if (this.f15085i.isRunning()) {
            this.f15085i.cancel();
        }
        view.setVisibility(0);
        this.f15085i.start();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(InterfaceC1058a.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        Q3.a aVar;
        super.updateView(view, bundle);
        Rect rectWc = wc();
        C3295g c3295gA = C3294f.a(getContext(), C3294f.f28101g, C3294f.f28100f, null);
        int iB = com.android.camera.data.data.h.U0() ? ((u0) a.i().v(u0.class)).b() : 0;
        HashMap map = C3296h.f28117a;
        AbstractC3289a abstractC3289aA = C3296h.a.f28118a.a(c3295gA);
        abstractC3289aA.K(c3295gA);
        Log.d("DisplayAdapter", "create DisplayAdapter, param " + c3295gA, new Object[0]);
        k3.g gVar = c3295gA.f28115h;
        Rect rectI = abstractC3289aA.i(iB);
        if (gVar != null && (aVar = ((k3.a) gVar).f23171l) != null) {
            rectI = aVar.overlayRect(iB, rectI);
        }
        this.e = rectI;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f15080a.getLayoutParams();
        layoutParams.setMarginStart(rectWc.left);
        if (C3290b.P() || C3290b.M() || C3290b.L()) {
            layoutParams.topMargin = 0;
        } else {
            layoutParams.topMargin = this.e.top;
        }
        layoutParams.width = this.e.width();
        layoutParams.height = this.e.height();
        this.f15080a.setLayoutParams(layoutParams);
        float fWidth = (rectWc.width() / 1.0f) / layoutParams.width;
        if (fWidth < 1.0f) {
            this.f15080a.setPivotX(I.b(getContext()) ? this.e.width() : 0.0f);
            this.f15080a.setPivotY(rectWc.top / (1.0f - fWidth));
        }
        this.f15080a.setScaleX(fWidth);
        this.f15080a.setScaleY(fWidth);
        this.f15082f = (Math.min(this.e.width(), this.e.height()) * 1.05397f) / 1080.0f;
        LogK.i(this.TAG, "getAIWatermarkScaleSize = " + this.f15082f);
        We();
    }
}
