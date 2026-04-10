package com.android.camera.features.mode.street.ui;

import A.C0587l0;
import A.C0594m2;
import A.C0598n1;
import A.C0644w3;
import A.G0;
import A.H;
import A.r;
import A3.C0708m0;
import A3.C0724s;
import O1.C;
import O1.w;
import O1.x;
import S3.f;
import S3.g;
import V3.B;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1098u0;
import V3.W0;
import V3.Y;
import V3.c1;
import V3.j1;
import V3.x1;
import Xb.I;
import Y.d;
import android.content.res.Resources;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Range;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b0.C1289b0;
import b0.E0;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.data.data.j;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.DepthFieldView;
import com.android.camera.ui.TopAlertSlideSwitchButton;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import f0.C2308j;
import f0.C2311m;
import io.reactivex.Completable;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentStreet extends BaseFragment implements Y, W0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TopAlertSlideSwitchButton f13246a;
    public DepthFieldView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayout f13247c;
    public LinearLayout d;
    public String e = String.valueOf(1000);

    public final void Gd() {
        Resources resources;
        int i10;
        Resources resources2;
        int i11;
        this.f13247c.setRotation(getDegree());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13247c.getLayoutParams();
        int degree = getDegree();
        if (degree == 0) {
            layoutParams.topMargin = ((C3290b.p(0).height() / 3) + C3290b.p(0).top) - getResources().getDimensionPixelSize(R.dimen.bln);
            layoutParams.setMarginStart(getResources().getDimensionPixelSize(R.dimen.blh));
        } else if (degree == 90) {
            layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.blq);
            if (I.b(getContext())) {
                resources = getResources();
                i10 = R.dimen.blm;
            } else {
                resources = getResources();
                i10 = R.dimen.blk;
            }
            layoutParams.setMarginStart(resources.getDimensionPixelSize(i10));
        } else if (degree == 180) {
            layoutParams.topMargin = (C3290b.p(0).height() / 2) - getResources().getDimensionPixelSize(R.dimen.blo);
            layoutParams.setMarginStart(C3290b.p(0).width() - getResources().getDimensionPixelSize(R.dimen.bli));
        } else if (degree == 270) {
            layoutParams.topMargin = ((C3290b.p(1).height() / 3) * 2) - getResources().getDimensionPixelSize(R.dimen.blp);
            if (I.b(getContext())) {
                resources2 = getResources();
                i11 = R.dimen.bll;
            } else {
                resources2 = getResources();
                i11 = R.dimen.blj;
            }
            layoutParams.setMarginStart(resources2.getDimensionPixelSize(i11));
        }
        this.f13247c.setLayoutParams(layoutParams);
    }

    @Override // V3.W0
    @JacocoForceIgnore
    public final void Jf(String str, boolean z4) {
        E0 e02;
        Optional<c1> optionalImpl = c1.impl();
        if (optionalImpl.isPresent()) {
            e02 = (E0) Z.a.a().v(E0.class);
            str.getClass();
            switch (str) {
                case "0":
                    e02.setComponentValue(this.mCurrentMode, String.valueOf(1000));
                    this.f13247c.setVisibility(4);
                    optionalImpl.get().clearTopAlertView();
                    optionalImpl.get().alertTopBarOperationTip("street", 8, R.string.go5);
                    break;
                case "1":
                case "2":
                case "3":
                case "5":
                case "0.6":
                    e02.setComponentValue(this.mCurrentMode, String.valueOf(10));
                    this.f13247c.setVisibility(z4 && !((C2311m) Z.a.i().v(C2311m.class)).isSwitchOn(this.mCurrentMode) ? 0 : 4);
                    optionalImpl.get().clearTopAlertView();
                    Range<Float> rangeG = C1289b0.g(Float.valueOf(str).floatValue());
                    if (((Float) rangeG.getUpper()).floatValue() != 3500.0f) {
                        optionalImpl.get().alertTopBarOperationTip("street", 0, getResources().getString(R.string.go6, String.valueOf(rangeG.getLower()), String.valueOf(rangeG.getUpper())));
                        break;
                    } else {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getResources().getString(R.string.go7, String.valueOf(rangeG.getLower()), "∞"));
                        C c6 = new C();
                        c6.f5932a = 50.0f;
                        spannableStringBuilder.setSpan(c6, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 34);
                        optionalImpl.get().alertTopBarOperationTip("street", 0, spannableStringBuilder);
                        break;
                    }
                    break;
            }
            B.impl().ifPresent(new C0587l0(24));
        }
    }

    @Override // V3.W0
    public final void Ng(boolean z4) {
        if (this.mCurrentMode != 225) {
            return;
        }
        boolean z7 = !((C2311m) Z.a.i().v(C2311m.class)).isSwitchOn(this.mCurrentMode) && z4;
        this.d.setVisibility(z7 ? 0 : 4);
        this.f13247c.setVisibility(z7 && !((C1289b0) Z.a.a().v(C1289b0.class)).getComponentValue(this.mCurrentMode).equals(SessionDescription.SUPPORTED_SDP_VERSION) && this.d.getVisibility() == 0 ? 0 : 4);
    }

    public final void Td() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        int degree = getDegree();
        if (degree != 0) {
            if (degree == 90) {
                this.d.setRotation(I.b(getContext()) ? 0.0f : 180.0f);
                layoutParams.bottomMargin = I.b(getContext()) ? 0 : getResources().getDimensionPixelSize(R.dimen.dhm);
                layoutParams.topMargin = I.b(getContext()) ? getResources().getDimensionPixelSize(R.dimen.dho) : 0;
                layoutParams.setMarginEnd(0);
                layoutParams.setMarginStart(0);
            } else if (degree == 180) {
                this.d.setRotation(I.b(getContext()) ? 90.0f : -90.0f);
                layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.dhk);
                layoutParams.topMargin = 0;
                layoutParams.setMarginEnd(0);
                layoutParams.setMarginStart(getResources().getDimensionPixelSize(R.dimen.blh));
            } else if (degree == 270) {
                this.d.setRotation(I.b(getContext()) ? 180.0f : 0.0f);
                layoutParams.bottomMargin = I.b(getContext()) ? (C3290b.p(1).height() / 3) * 2 : getResources().getDimensionPixelSize(R.dimen.dhl);
                layoutParams.topMargin = 0;
                layoutParams.setMarginEnd(0);
                layoutParams.setMarginStart(0);
            }
        } else {
            this.d.setRotation(I.b(getContext()) ? -90.0f : 90.0f);
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.dhk);
            layoutParams.topMargin = 0;
            layoutParams.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.blh));
            layoutParams.setMarginStart(0);
        }
        this.d.setLayoutParams(layoutParams);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 197;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.edd;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentStreet";
    }

    public final void ie(String str, boolean z4) {
        StringBuilder sb2;
        float f10;
        int i10 = 2;
        Jf(str, z4);
        Optional<InterfaceC1098u0> optionalImpl = InterfaceC1098u0.impl();
        if (optionalImpl.isPresent()) {
            E0 e02 = (E0) Z.a.a().v(E0.class);
            optionalImpl.get().K2(e02, this.e, e02.getComponentValue(this.mCurrentMode));
            this.e = e02.getComponentValue(this.mCurrentMode);
        }
        this.b.invalidate();
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.A() == 1) {
            C2308j c2308j = (C2308j) Z.a.i().v(C2308j.class);
            if (TextUtils.equals(str, SessionDescription.SUPPORTED_SDP_VERSION)) {
                sb2 = new StringBuilder();
                f10 = c2308j.f21869k;
            } else {
                sb2 = new StringBuilder();
                f10 = c2308j.f21867j;
            }
            W3.a.impl().ifPresent(new C0708m0(C0594m2.g(sb2, "", f10), i10));
        }
        B.impl().ifPresent(new H(22));
        InterfaceC1087o0.impl().ifPresent(new C0724s(str, i10));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f13246a = (TopAlertSlideSwitchButton) view.findViewById(R.id.street_slide_switch_button);
        this.d = (LinearLayout) view.findViewById(R.id.slide_main_layout);
        this.b = (DepthFieldView) view.findViewById(R.id.depth_field_view);
        this.f13247c = (LinearLayout) view.findViewById(R.id.depth_main_layout);
        provideAnimateElement(this.mCurrentMode, null, 2);
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoForceIgnore
    public final void notifyThemeChanged(int i10, int i11) {
        this.f13246a.setIndicatorColor(d.f10231c.a(R.color.vector_picker_cv, true));
        this.f13246a.setBackgroundColor(j.T() ? d.f10231c.a(R.color.beauty_mode_bg_color_square, true) : d.f10231c.a(R.color.vector_picker_cv, true));
        this.f13246a.getBackgroundPaint().setAlpha(51);
    }

    @Override // V3.W0
    public final void og() {
        if (this.f13247c.getVisibility() == 0) {
            this.f13247c.setVisibility(4);
        }
        this.f13246a.l(this.f13246a.getIndicatorCount() - 1, true);
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        if (i10 != 1 && i10 != 2) {
            return false;
        }
        InterfaceC1065d0.impl().ifPresent(new G0(19));
        return false;
    }

    @Override // V3.InterfaceC1061b0
    public final void onContainerVisibilityChange(int i10, int i11, boolean z4) {
    }

    @Override // V3.W0
    public final void onCustomWheelScroll(c cVar, boolean z4) {
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        Log.d(this.TAG, "provideAnimateElement", new Object[0]);
        onBackEvent(2);
        if (!((Boolean) j1.impl().map(new C0598n1(0)).orElse(Boolean.FALSE)).booleanValue()) {
            Ng(true);
            x1.impl().ifPresent(new r(22));
        }
        if (getActivity().getIntent().hasExtra("android.intent.extra.CAMERA_MODE")) {
            getActivity().getIntent().removeExtra("android.intent.extra.CAMERA_MODE");
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        Log.d(this.TAG, C0644w3.i("provideRotateItem", i10), new Object[0]);
        Gd();
        Td();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        ((g) fVar).a(W0.class, this);
    }

    @Override // V3.W0
    public final void th() {
        ((C1289b0) Z.a.a().v(C1289b0.class)).reset(this.mCurrentMode);
        this.f13246a.l(this.f13246a.getIndicatorCount() - 1, true);
    }

    @Override // V3.W0
    public final void u4(String str) {
        this.f13246a.o(str);
        ie(str, false);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(W0.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        int i10 = 0;
        super.updateView(view, bundle);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.W();
        c cVar = (c) Z.a.a().v(C1289b0.class);
        this.f13246a.setOnClickListener(new w(i10));
        this.f13246a.setType(230);
        this.f13246a.k(cVar, 230, false);
        this.f13246a.setIndicatorColor(d.f10231c.a(R.color.vector_picker_cv, true));
        this.f13246a.setBackgroundColor(j.T() ? d.f10231c.a(R.color.beauty_mode_bg_color_square, true) : d.f10231c.a(R.color.vector_picker_cv, true));
        this.f13246a.setSelectColor(d.f10231c.a(R.color.top_alert_slide_switch_select_color, true));
        this.f13246a.getBackgroundPaint().setAlpha(51);
        Paint backgroundPaint = this.f13246a.getBackgroundPaint();
        backgroundPaint.setStyle(Paint.Style.STROKE);
        backgroundPaint.setStrokeWidth(5.0f);
        this.f13246a.setNormalColor(d.f10231c.a(R.color.top_alert_slide_switch_normal_color, true));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        int i11 = C3294f.f28101g;
        layoutParams.height = i11;
        layoutParams.width = i11;
        this.d.setLayoutParams(layoutParams);
        this.d.setGravity(49);
        Td();
        Iterator<ImageView> it = this.f13246a.getImageList().iterator();
        while (it.hasNext()) {
            it.next().setRotation(I.b(getContext()) ? 90.0f : -90.0f);
        }
        this.f13246a.setSlideSwitchListener(new x(this, cVar));
        Gd();
        this.f13247c.setVisibility(!((c) Z.a.a().v(C1289b0.class)).getComponentValue(this.mCurrentMode).equals(SessionDescription.SUPPORTED_SDP_VERSION) ? 0 : 4);
        if (((Boolean) j1.impl().map(new C0598n1(i10)).orElse(Boolean.FALSE)).booleanValue()) {
            return;
        }
        Ng(true);
    }
}
