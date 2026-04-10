package com.android.camera.fragment;

import A.C0535a3;
import A.E2;
import A.J2;
import A.RunnableC0571i;
import A3.C0680f;
import A3.C0718p1;
import V3.L0;
import V3.O0;
import V3.Y;
import V3.a1;
import V3.b1;
import V3.x1;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.module.BaseModule;
import com.android.camera.ui.StrokeAdaptiveTextView;
import com.android.camera2.compat.theme.MiThemeCompat;
import f0.u0;
import g6.C2634a;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentTimerCapture extends BaseFragment implements b1, Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public StrokeAdaptiveTextView f13441a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f13442c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Rect f13443f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f13444g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public J2 f13445h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RectF f13446i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ObjectAnimator f13447j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13448k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f13449l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f13450m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Handler f13452o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AnimatorSet f13453p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Rect f13454q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f13455r;
    public final Matrix d = new Matrix();
    public final Matrix e = new Matrix();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f13451n = true;

    public static boolean Ac() {
        int iB = ((u0) Z.a.i().v(u0.class)).b();
        return !C3290b.U() ? iB == 3 : C3294f.f28108n ? iB == 0 || iB == 4 || iB == 3 : iB == 1 || iB == 3 || iB == 5;
    }

    @Override // V3.b1
    public final void A3(boolean z4, boolean z7, boolean z10) {
        boolean zS = getBaseModule().isPresent() ? s4.i.s(getBaseModule().get().getModuleIndex()) : false;
        if (!z10 || zS || Z3.a.h()) {
            getBaseModule().ifPresent(new Uc.b(11));
        } else {
            getBaseModule().ifPresent(new Y1.d(8));
        }
        this.f13452o.removeCallbacksAndMessages(null);
        if (z4 && z7) {
            getBaseModule().ifPresent(new com.android.camera.features.mode.capture.j(1));
        }
        Zc(200L, false, z4);
    }

    public final void Gd(int i10, boolean z4) {
        this.f13451n = z4;
        if (!z4) {
            this.f13442c.setBackgroundColor(0);
            return;
        }
        this.f13442c.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.f13447j.setDuration(((long) i10) * 1000);
        this.f13447j.start();
    }

    @Override // V3.b1
    public final void R(int i10) {
        if (getContext() == null || i10 == -1) {
            return;
        }
        Rect rectH = C3294f.h(i10);
        if (rectH.equals(this.f13454q)) {
            return;
        }
        this.f13454q = rectH;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = (C3290b.Y() ? C3290b.p(1) : this.f13454q).width();
        layoutParams.height = this.f13454q.height();
        layoutParams.topMargin = this.f13454q.top;
        layoutParams.setMarginStart((C3290b.Y() ? C3290b.p(1) : this.f13454q).left);
        this.b.setLayoutParams(layoutParams);
        int iHeight = C3294f.f28108n ? this.f13454q.height() : this.f13454q.width();
        float dimensionPixelSize = !C3290b.Y() ? iHeight * 0.4f : getResources().getDimensionPixelSize(R.dimen.dem);
        if (!C3290b.Z()) {
            dimensionPixelSize = iHeight * 0.5555556f;
        }
        this.f13449l = dimensionPixelSize;
        this.f13450m = iHeight * 0.18181819f;
        this.f13441a.setTextSize(0, dimensionPixelSize);
        Td();
    }

    public final void Td() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13441a.getLayoutParams();
        layoutParams.gravity = 17;
        this.f13441a.setLayoutParams(layoutParams);
        if (this.f13451n || this.mCurrentMode == 226) {
            this.f13441a.setTranslationX(0.0f);
            this.f13441a.setTranslationY(0.0f);
            this.f13441a.setScaleX(1.0f);
            this.f13441a.setScaleY(1.0f);
            return;
        }
        int iF = Ac() ? Ih.k.f(getContext()) : 0;
        float fWidth = (this.f13454q.width() / 2.0f) - (this.f13450m / 1.7f);
        float f10 = this.f13450m;
        float fHeight = ((this.f13454q.height() / 2.0f) - (f10 / 1.7f)) - iF;
        float f11 = f10 / this.f13449l;
        this.f13441a.setTranslationX(fWidth);
        this.f13441a.setTranslationY(fHeight);
        this.f13441a.setScaleX(f11);
        this.f13441a.setScaleY(f11);
    }

    @Override // V3.b1
    public final void W4(final int i10) {
        getBaseModule().ifPresent(new Consumer() { // from class: com.android.camera.fragment.I
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                BaseModule baseModule = (BaseModule) obj;
                FragmentTimerCapture fragmentTimerCapture = this.f13485a;
                fragmentTimerCapture.getClass();
                baseModule.lockScreenOrientation(true);
                Optional<O0> optionalImpl = O0.impl();
                int i11 = i10;
                optionalImpl.ifPresent(new J(fragmentTimerCapture, i11, baseModule));
                if (fragmentTimerCapture.mCurrentMode == 191) {
                    fragmentTimerCapture.Gd(i11, true);
                }
            }
        });
    }

    public final void Zc(long j10, boolean z4, boolean z7) {
        if (Z.a.i().f21957x) {
            this.f13455r = true;
            if (z4) {
                ViewCompat.animate(this.f13441a).setDuration(j10).alpha(0.0f).setInterpolator(new Ui.g()).setListener(new K(this, z7)).start();
                ViewCompat.animate(this.f13442c).setDuration(j10).alpha(0.0f).setInterpolator(new Ui.g()).start();
                return;
            }
            this.f13441a.setText("");
            this.b.setVisibility(8);
            this.f13442c.setBackgroundColor(0);
            if (z7) {
                O0.impl().ifPresent(new C0680f(27));
                a4.d.impl().ifPresent(new A.G(27));
                x1.impl().ifPresent(new A.r(22));
            }
            Z.a.i().f21957x = false;
            this.f13455r = false;
        }
    }

    @Override // V3.b1
    public final void f6(int i10) {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.f4()) {
            L0.impl().ifPresent(new C0718p1(i10, 2));
        }
        if (this.mCurrentMode == 226) {
            Td();
        }
        this.f13441a.setText(String.valueOf(i10));
        if (i10 == 1) {
            this.f13452o.postDelayed(new E2(this, 12), 500L);
        } else if (i10 == 3) {
            this.f13452o.postDelayed(new RunnableC0571i(this, 11), 500L);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 268435449;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.edk;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentTimerCapture";
    }

    @Override // V3.b1
    public final void i6(P5.J[] jArr, Rect rect, Rect rect2) {
        Rect rect3;
        Matrix matrix;
        if (Z.a.i().f21957x && (rect3 = this.f13454q) != null) {
            this.f13443f = rect;
            this.f13444g = Xb.H.e(rect, rect2);
            View view = this.b;
            Matrix matrix2 = this.e;
            matrix2.reset();
            Matrix matrix3 = this.d;
            matrix3.reset();
            Xb.H.c(matrix2, this.f13443f, this.f13444g);
            int iS = Ag.c.s(C3294f.f(getActivity()), Z.a.f().z());
            if (this.f13445h != null) {
                boolean zK = Z.a.f().K();
                J2 j22 = this.f13445h;
                matrix = matrix3;
                C0535a3.z(matrix3, zK, iS, j22.f77s, j22.f78t, view.getWidth() / 2, view.getHeight() / 2, this.f13443f.width(), this.f13443f.height());
            } else {
                matrix = matrix3;
            }
            int iF = Ac() ? Ih.k.f(getContext()) : 0;
            float fWidth = (rect3.width() / 2.0f) - (this.f13450m / 1.7f);
            float f10 = this.f13450m;
            float fHeight = ((rect3.height() / 2.0f) - (f10 / 1.7f)) - iF;
            float f11 = f10 / this.f13449l;
            if (jArr == null || jArr.length == 0) {
                if (TextUtils.isEmpty(this.f13441a.getText())) {
                    Gd(this.f13448k, true);
                    Td();
                    this.f13441a.setText(String.valueOf(this.f13448k));
                    return;
                } else {
                    if (this.f13451n || wc()) {
                        return;
                    }
                    ud(fWidth, fHeight, f11);
                    return;
                }
            }
            P5.J j10 = jArr[0];
            int i10 = 1;
            while (i10 < jArr.length) {
                Rect rect4 = rect3;
                if (((double) (jArr[i10].f6777a.height() * jArr[i10].f6777a.width())) - ((((double) j10.f6777a.width()) * 1.1d) * ((double) j10.f6777a.height())) > 0.0d && jArr[i10].f6777a.width() - j10.f6777a.width() > 30) {
                    j10 = jArr[i10];
                }
                i10++;
                rect3 = rect4;
            }
            Rect rect5 = rect3;
            this.f13446i.set(j10.f6777a);
            matrix2.mapRect(this.f13446i);
            matrix.mapRect(this.f13446i);
            float fHeight2 = this.f13446i.height() * this.f13446i.width();
            float fWidth2 = rect5.width() * rect5.height();
            boolean z4 = C3290b.Z() || fHeight2 < 0.051282052f * fWidth2;
            boolean z7 = !C3290b.Z() && fHeight2 > fWidth2 * 0.05263158f;
            if (TextUtils.isEmpty(this.f13441a.getText())) {
                Gd(this.f13448k, z4);
                Td();
                this.f13441a.setText(String.valueOf(this.f13448k));
                return;
            }
            if (z4 && !this.f13451n && !wc()) {
                ud(fWidth, fHeight, f11);
            }
            if (z7 && this.f13451n && !wc()) {
                this.f13447j.cancel();
                this.f13442c.setBackgroundColor(0);
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this.f13441a, "scaleX", 1.0f, f11));
                arrayList.add(ObjectAnimator.ofFloat(this.f13441a, "scaleY", 1.0f, f11));
                arrayList.add(ObjectAnimator.ofFloat(this.f13441a, "translationX", 0.0f, fWidth));
                arrayList.add(ObjectAnimator.ofFloat(this.f13441a, "translationY", 0.0f, fHeight));
                AnimatorSet animatorSet = new AnimatorSet();
                this.f13453p = animatorSet;
                animatorSet.playTogether(arrayList);
                this.f13453p.setDuration(300L);
                this.f13453p.start();
                this.f13451n = false;
            }
        }
    }

    public final void ie() {
        if (this.f13441a != null) {
            boolean zH = Y.a.f10219f.h();
            this.f13441a.setEnableStroke(!zH);
            this.f13441a.setTextColor(Y.d.f10231c.a(R.color.top_config_color_mm, zH));
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f13441a = (StrokeAdaptiveTextView) view.findViewById(R.id.timer_count_number);
        this.b = view.findViewById(R.id.timer_preview_layout);
        this.f13442c = view.findViewById(R.id.timer_mask_view);
        this.f13445h = ((ActivityBase) requireContext()).B();
        this.f13446i = new RectF();
        this.f13447j = ObjectAnimator.ofFloat(this.f13442c, "alpha", 0.0f, 0.7f);
        this.f13452o = new Handler();
        C2634a.f(this.f13441a, MiThemeCompat.getImpl().getOperationCommon().getCustomFont(), 400);
        this.f13441a.setRotation(getDegree());
        this.f13442c.setBackgroundColor(0);
        ie();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        R(((u0) Z.a.i().v(u0.class)).b());
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void notifyThemeChanged(int i10, int i11) {
        super.notifyThemeChanged(i10, i11);
        ie();
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        if (i10 == 3 || i10 == 8 || !Z.a.i().f21957x) {
            return false;
        }
        a1.impl().ifPresent(new a2.e(5));
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f13452o.removeCallbacksAndMessages(null);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        Zc(0L, false, false);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        StrokeAdaptiveTextView strokeAdaptiveTextView = this.f13441a;
        if (strokeAdaptiveTextView != null) {
            list.add(strokeAdaptiveTextView);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        registerBackStack(this);
        ((S3.g) fVar).a(b1.class, this);
    }

    public final void ud(float f10, float f11, float f12) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.f13441a, "scaleX", f12, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f13441a, "scaleY", f12, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f13441a, "translationX", f10, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f13441a, "translationY", f11, 0.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        this.f13453p = animatorSet;
        animatorSet.playTogether(arrayList);
        this.f13453p.setDuration(300L);
        this.f13453p.start();
        CharSequence text = this.f13441a.getText();
        Gd(TextUtils.isEmpty(text) ? this.f13448k : Integer.parseInt((String) text), true);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(b1.class, this);
        unRegisterBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        if (wc()) {
            this.f13453p.cancel();
        }
        R(((u0) Z.a.i().v(u0.class)).b());
    }

    public final boolean wc() {
        AnimatorSet animatorSet = this.f13453p;
        return animatorSet != null && animatorSet.isRunning();
    }

    @Override // V3.b1
    public final boolean x7() {
        return this.f13455r;
    }
}
