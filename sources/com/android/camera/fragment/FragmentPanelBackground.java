package com.android.camera.fragment;

import A.C0576j;
import V3.G0;
import V3.Y;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.ui.SlideMaskView;
import com.android.camera2.compat.theme.custom.mm.zoom.ScaleZoomMaskCoverView;
import f0.u0;
import io.reactivex.Completable;
import java.util.List;
import java.util.function.IntSupplier;
import miuix.animation.Folme;
import miuix.animation.IVisibleStyle;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentPanelBackground extends BaseFragment implements G0, Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f13404a;
    public SlideMaskView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13405c;
    public boolean d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public IntSupplier f13406f;

    @Override // V3.G0
    @SuppressLint({"RtlHardcoded"})
    public final void bb(boolean z4, IntSupplier... intSupplierArr) {
        if (isAdded()) {
            if (!z4 || intSupplierArr.length <= 0) {
                this.f13406f = null;
                this.b.setVisibility(4);
                return;
            }
            IntSupplier intSupplier = intSupplierArr[0];
            this.f13406f = intSupplier;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
            if (C3290b.U()) {
                layoutParams.height = -1;
                layoutParams.gravity = 3;
                layoutParams.width = intSupplier.getAsInt();
                this.b.setLayoutParams(layoutParams);
                this.b.a(intSupplier.getAsInt(), true);
            } else {
                layoutParams.width = -1;
                layoutParams.gravity = 80;
                layoutParams.height = intSupplier.getAsInt();
                this.b.setLayoutParams(layoutParams);
                this.b.a(intSupplier.getAsInt(), false);
            }
            this.b.setVisibility(0);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final int getFragmentId() {
        return 4092;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eco;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentPanelBackground";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f13404a = view.findViewById(R.id.mask_cover_layout);
        this.b = (SlideMaskView) view.findViewById(R.id.bg_slide_view);
        boolean z4 = this.mCurrentMode == 164;
        if (z4) {
            ((ScaleZoomMaskCoverView) this.f13404a).isLandScape(isLandScape());
        }
        ((ScaleZoomMaskCoverView) this.f13404a).isSupportedCineMaster(z4);
    }

    @Override // V3.G0
    public final boolean j8(boolean z4) {
        View view = this.f13404a;
        if (view == null || ((z4 && view.getVisibility() == 0) || !(z4 || this.f13404a.getVisibility() == 0))) {
            return false;
        }
        this.f13404a.setVisibility(z4 ? 0 : 8);
        return true;
    }

    @Override // V3.G0
    public final void nd(int i10, boolean z4) {
        View view;
        if (isAdded() && (view = this.f13404a) != null) {
            if (!z4) {
                if (!this.d || this.e) {
                    Folme.useAt(view).visible().hide(new AnimConfig[0]);
                    return;
                }
                view.setPivotX(this.f13405c ? 0.0f : view.getWidth() / 2);
                this.f13404a.setPivotY(this.f13405c ? r1.getHeight() / 2 : r1.getHeight());
                AnimState animState = new AnimState("fromscale");
                ViewProperty viewProperty = ViewProperty.SCALE_X;
                AnimState animStateAdd = animState.add(viewProperty, 1.0d);
                ViewProperty viewProperty2 = ViewProperty.SCALE_Y;
                AnimState animStateAdd2 = animStateAdd.add(viewProperty2, 1.0d);
                AnimState animStateAdd3 = K2.j.k("toscale", viewProperty, 0.949999988079071d).add(viewProperty2, 0.949999988079071d);
                AnimState animState2 = new AnimState("fromAlpha");
                ViewProperty viewProperty3 = ViewProperty.ALPHA;
                AnimState animStateAdd4 = animState2.add(viewProperty3, 1.0d);
                AnimState animStateK = K2.j.k("toAlpha", viewProperty3, 0.0d);
                Folme.get(this.f13404a).state();
                Folme.useAt(this.f13404a).state().fromTo(animStateAdd4, animStateK, new AnimConfig().setEase(6, 150.0f)).fromTo(animStateAdd2, animStateAdd3, new AnimConfig().setEase(-2, 0.9f, 0.3f).addListeners(new F(this)));
                return;
            }
            if (C3290b.P() || C3290b.Q()) {
                return;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13404a.getLayoutParams();
            if (this.f13405c) {
                layoutParams.width = i10;
            } else {
                layoutParams.height = i10;
                if (C3290b.M() && ((u0) Z.a.i().v(u0.class)).b() == 4) {
                    layoutParams.height = (layoutParams.width / 4) * 3;
                }
            }
            if (this.mCurrentMode == 164 && isLandScape()) {
                layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.bg8);
            } else {
                layoutParams.bottomMargin = 0;
            }
            this.f13404a.setLayoutParams(layoutParams);
            ((ScaleZoomMaskCoverView) this.f13404a).isSupportedZoomScaleView(this.d);
            ((ScaleZoomMaskCoverView) this.f13404a).isSupportedEqualRaito(((Boolean) a4.b.impl().map(new C0576j(10)).orElse(Boolean.FALSE)).booleanValue());
            Folme.clean(this.f13404a);
            this.f13404a.setVisibility(0);
            this.f13404a.setAlpha(1.0f);
            if (!this.d) {
                Folme.clean(this.f13404a);
                AnimState animState3 = new AnimState(IVisibleStyle.VisibleType.HIDE);
                ViewProperty viewProperty4 = ViewProperty.TRANSLATION_Y;
                AnimState animStateAdd5 = animState3.add(viewProperty4, 100.0d);
                ViewProperty viewProperty5 = ViewProperty.AUTO_ALPHA;
                AnimState animStateAdd6 = animStateAdd5.add(viewProperty5, 0.0d);
                AnimState animStateAdd7 = new AnimState(IVisibleStyle.VisibleType.SHOW).add(viewProperty4, 0.0d).add(viewProperty5, 1.0d);
                this.f13404a.setAlpha(0.0f);
                Folme.useAt(this.f13404a).state().fromTo(animStateAdd6, animStateAdd7, new AnimConfig().setEase(6, 200.0f));
                return;
            }
            this.f13404a.setPivotX(this.f13405c ? 0.0f : r1.getWidth() / 2);
            this.f13404a.setPivotY(this.f13405c ? r1.getHeight() / 2 : r1.getHeight());
            AnimState animState4 = new AnimState("fromscale");
            ViewProperty viewProperty6 = ViewProperty.SCALE_X;
            AnimState animStateAdd8 = animState4.add(viewProperty6, 0.949999988079071d);
            ViewProperty viewProperty7 = ViewProperty.SCALE_Y;
            AnimState animStateAdd9 = animStateAdd8.add(viewProperty7, 0.949999988079071d);
            AnimState animStateAdd10 = K2.j.k("toscale", viewProperty6, 1.0d).add(viewProperty7, 1.0d);
            AnimState animState5 = new AnimState("fromAlpha");
            ViewProperty viewProperty8 = ViewProperty.ALPHA;
            Folme.useAt(this.f13404a).state().fromTo(animState5.add(viewProperty8, 0.0d), K2.j.k("toAlpha", viewProperty8, 1.0d), new AnimConfig().setEase(7, 200.0f)).fromTo(animStateAdd9, animStateAdd10, new AnimConfig().setEase(-2, 0.9f, 0.3f));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        if (i10 == 4 && Y.a.f10219f.b && this.f13406f != null && this.b.getVisibility() == 0) {
            this.b.a(this.f13406f.getAsInt(), this.f13405c);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void notifyThemeChanged(int i10, int i11) {
        super.notifyThemeChanged(i10, i11);
        if (this.f13406f == null || this.b.getVisibility() != 0) {
            return;
        }
        this.b.a(this.f13406f.getAsInt(), this.f13405c);
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        if (i10 == 8) {
            j8(false);
        }
        return false;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        boolean z4 = this.mCurrentMode == 164;
        if (z4) {
            ((ScaleZoomMaskCoverView) this.f13404a).isLandScape(isLandScape());
        }
        ((ScaleZoomMaskCoverView) this.f13404a).isSupportedCineMaster(z4);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        if (this.mCurrentMode == 164) {
            ((ScaleZoomMaskCoverView) this.f13404a).isLandScape(isLandScape());
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(G0.class, this);
        registerBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(G0.class, this);
        unRegisterBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @SuppressLint({"RtlHardcoded"})
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        this.f13405c = C3290b.U();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13404a.getLayoutParams();
        if (this.f13405c) {
            layoutParams.gravity = 16;
            layoutParams.height = -1;
            layoutParams.leftMargin = 0;
        } else {
            layoutParams.gravity = 80;
            Rect rectG = C3290b.g(4);
            layoutParams.leftMargin = rectG.left;
            layoutParams.width = rectG.width();
            if (C3290b.M() && ((u0) Z.a.i().v(u0.class)).b() == 4) {
                layoutParams.height = (layoutParams.width / 4) * 3;
            }
        }
        ((ScaleZoomMaskCoverView) this.f13404a).setVertical(this.f13405c);
        this.f13404a.setLayoutParams(layoutParams);
        if (this.f13406f == null || this.b.getVisibility() != 0) {
            return;
        }
        bb(true, this.f13406f);
    }

    @Override // V3.G0
    public final void yf(boolean z4) {
        this.d = z4;
    }
}
