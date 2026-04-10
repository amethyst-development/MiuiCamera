package com.android.camera.guide;

import A.B2;
import A.C0594m2;
import N2.a;
import V1.p;
import V3.InterfaceC1065d0;
import V3.e1;
import Xb.I;
import a2.e;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.viewpager2.widget.ViewPager2;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.guide.Banner;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.C1638v;
import d3.c;
import d3.d;
import d3.k;
import d3.l;
import java.util.ArrayList;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentNewBieGuideFull extends FragmentNewBieGuide {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Button f15426l;

    @Override // com.android.camera.guide.FragmentNewBieGuide
    @SuppressLint({"NotifyDataSetChanged"})
    public final void Eg() {
        Banner banner = this.b;
        if (banner == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) banner.getLayoutParams();
        marginLayoutParams.height = -1;
        this.b.setLayoutParams(marginLayoutParams);
        if (this.b.getAdapter() != null) {
            this.b.getAdapter().notifyDataSetChanged();
        }
    }

    @Override // com.android.camera.guide.FragmentNewBieGuide
    public final void Yf() {
        if (isAdded()) {
            if (this.b == null) {
                ud();
            }
            changeCaptureViewViewAccessibility(false);
            this.f15416a.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            this.b.e();
            ke();
        }
    }

    @Override // com.android.camera.guide.FragmentNewBieGuide, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentNewBieGuideFull";
    }

    @Override // com.android.camera.guide.FragmentNewBieGuide
    public final void ke() {
        InterfaceC1065d0.impl().ifPresent(new C1638v(3));
    }

    @Override // com.android.camera.guide.FragmentNewBieGuide
    public final void mf() {
        super.mf();
        changeCaptureViewViewAccessibility(true);
        InterfaceC1065d0.impl().ifPresent(new e(29));
        Camera.d dVar = this.f15423k;
        if (dVar != null) {
            dVar.a();
        }
        e1.impl().ifPresent(new p(28));
    }

    @Override // com.android.camera.guide.FragmentNewBieGuide
    public final void ud() {
        this.b = (Banner) this.f15416a.findViewById(R.id.banner);
        Eg();
        ArrayList arrayListA = k.a();
        Log.d(this.TAG, C0594m2.i(arrayListA, new StringBuilder("initBanner: count = ")), new Object[0]);
        if (arrayListA.size() > 1) {
            CircleIndicatorFull circleIndicatorFull = new CircleIndicatorFull(getContext());
            circleIndicatorFull.f15408c = new ArgbEvaluator();
            ValueAnimator valueAnimator = new ValueAnimator();
            circleIndicatorFull.d = valueAnimator;
            valueAnimator.setDuration(600L);
            circleIndicatorFull.d.setInterpolator(new d(circleIndicatorFull));
            circleIndicatorFull.d.addUpdateListener(new c(circleIndicatorFull, 0));
            this.f15422j = circleIndicatorFull;
            circleIndicatorFull.f15406a.f20659f = getResources().getColor(R.color.white_alpha_20, null);
            circleIndicatorFull.f15406a.f20660g = getResources().getColor(R.color.guide_indicator_selected_white, null);
            circleIndicatorFull.f15406a.f20658c = arrayListA.size();
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bzl);
            getResources().getDimensionPixelSize(R.dimen.bzl);
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.bzh);
            int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.bzj);
            l lVar = circleIndicatorFull.f15406a;
            lVar.f20657a = dimensionPixelSize;
            lVar.b = dimensionPixelSize2;
            lVar.e = dimensionPixelSize3;
            circleIndicatorFull.f15406a.f20662i.bottomMargin = getResources().getDimensionPixelSize(R.dimen.bzg) + C3294f.i();
        }
        final Banner banner = this.b;
        banner.c(new BannerAdapterFull(arrayListA));
        banner.d(this.f15422j);
        banner.f15394a.f20645a = true;
        banner.b.setPageTransformer(new ViewPager2.PageTransformer() { // from class: d3.a
            @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
            public final void transformPage(View view, float f10) {
                int i10 = Banner.f15393l;
                Banner banner2 = banner;
                banner2.getClass();
                int iIntValue = ((Integer) view.getTag()).intValue();
                int currentItem = banner2.b.getCurrentItem();
                Log.d("Banner", B2.e(iIntValue, currentItem, "transformPage: pagePos = ", ", current = "), new Object[0]);
                float width = view.getWidth() * f10;
                if (iIntValue == currentItem) {
                    if (!I.b(view.getContext())) {
                        width = -width;
                    }
                    view.setTranslationX(width);
                    view.setTranslationZ(0.0f);
                    return;
                }
                if (iIntValue == currentItem + 1 || iIntValue == currentItem - 1) {
                    view.setTranslationZ(-1.0f);
                    if (I.b(view.getContext())) {
                        width = -width;
                    }
                    view.setTranslationX(width);
                }
            }
        });
        this.b.getViewPager2().setCurrentItem(0, true);
        this.b.getBannerConfig().b = false;
        this.b.setVisibility(4);
        this.f15426l = new Button(this.f15416a.getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388661;
        int dimension = (int) getResources().getDimension(R.dimen.bzm);
        layoutParams.topMargin = dimension;
        layoutParams.setMarginEnd(dimension);
        this.f15426l.setLayoutParams(layoutParams);
        this.f15426l.setBackgroundColor(0);
        this.f15426l.setId(R.id.guide_btn_next);
        this.f15426l.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.byy));
        this.f15426l.setTextColor(getResources().getColor(R.color.white_alpha_60, null));
        this.b.addView(this.f15426l);
        Banner banner2 = this.b;
        if (banner2.f15395c == null) {
            Button button = (Button) banner2.findViewById(R.id.guide_btn_next);
            banner2.f15395c = button;
            button.setOnClickListener(new a(banner2, 5));
        }
        banner2.h();
    }
}
