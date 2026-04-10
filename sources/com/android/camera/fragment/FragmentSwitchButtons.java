package com.android.camera.fragment;

import A.C0607p0;
import A.C0635v;
import A.RunnableC0648x2;
import V3.InterfaceC1065d0;
import V3.Y0;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.TopAlertSlideSwitchButton;
import io.reactivex.Completable;
import java.util.List;
import q2.C3173a;
import q2.C3175c;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
@JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
public class FragmentSwitchButtons extends BaseFragment implements Y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TopAlertSlideSwitchButton f13440a;
    public C3175c b;

    public final void Ac() {
        C3175c c3175c = this.b;
        if (c3175c != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13440a.getLayoutParams();
            int iOrdinal = c3175c.f27595c.ordinal();
            if (iOrdinal == 0) {
                layoutParams.gravity = 49;
                layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.dsy) + C3290b.H() + C3290b.E();
                layoutParams.bottomMargin = 0;
                return;
            }
            if (iOrdinal != 1) {
                return;
            }
            layoutParams.gravity = 81;
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = ((getResources().getDimensionPixelSize(R.dimen.bc0) - getResources().getDimensionPixelSize(R.dimen.dku)) / 2) + C3290b.i();
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 249;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.edi;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentSwitchButtons";
    }

    @Override // V3.Y0
    public final void hide() {
        TopAlertSlideSwitchButton topAlertSlideSwitchButton = this.f13440a;
        if (topAlertSlideSwitchButton != null) {
            topAlertSlideSwitchButton.setVisibility(4);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f13440a = (TopAlertSlideSwitchButton) view.findViewById(R.id.switch_button);
        wc();
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void notifyThemeChanged(int i10, int i11) {
        super.notifyThemeChanged(i10, i11);
        wc();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        show();
        Ac();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(Y0.class, this);
    }

    @Override // V3.Y0
    public final void show() {
        if (this.f13440a == null || !C3290b.P()) {
            return;
        }
        this.f13440a.setVisibility(0);
        this.f13440a.post(new RunnableC0648x2(this, 14));
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(Y0.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        Log.d(this.TAG, "updateView", new Object[0]);
        boolean zBooleanValue = ((Boolean) InterfaceC1065d0.impl().map(new C0607p0(20)).orElse(Boolean.FALSE)).booleanValue();
        if (!C3290b.P() || zBooleanValue) {
            hide();
        } else {
            show();
        }
        Ac();
    }

    public final void wc() {
        Log.d(this.TAG, "applyData", new Object[0]);
        C3175c c3175c = (C3175c) getCameraMainViewModel().b().map(new C0635v(14)).orElse(null);
        if (c3175c == null) {
            return;
        }
        com.android.camera.data.data.c cVar = c3175c.f27594a;
        C3173a c3173a = c3175c.b;
        boolean z4 = c3175c.d;
        int i10 = c3175c.e;
        C3175c c3175c2 = this.b;
        if (c3175c2 == null || c3175c2.e != i10) {
            this.b = c3175c;
            this.f13440a.setType(i10);
            this.f13440a.setSlideSwitchListener(c3173a);
        }
        this.f13440a.k(cVar, i10, z4);
        this.f13440a.setIndicatorColor(Y.d.f10231c.a(R.color.vector_picker_cv, true));
        this.f13440a.setSelectColor(Y.d.f10231c.a(R.color.top_alert_slide_switch_select_color, true));
        this.f13440a.setBackgroundColor(com.android.camera.data.data.j.T() ? Y.d.f10231c.a(R.color.beauty_mode_bg_color_square, true) : Y.d.f10231c.a(R.color.vector_picker_cv, true));
        this.f13440a.getBackgroundPaint().setAlpha(51);
        this.f13440a.getBackgroundPaint().setStyle(Paint.Style.STROKE);
        this.f13440a.getBackgroundPaint().setStrokeWidth(5.0f);
        if (z4) {
            this.f13440a.setNormalColor(Y.d.f10231c.a(R.color.top_alert_slide_switch_normal_color, true));
        }
        this.f13440a.f();
    }
}
