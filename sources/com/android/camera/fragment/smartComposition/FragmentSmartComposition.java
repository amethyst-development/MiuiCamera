package com.android.camera.fragment.smartComposition;

import C3.r;
import Fc.k;
import G4.a;
import S3.g;
import V3.B;
import V3.Y;
import Wb.f;
import X3.e;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.smartComposition.SmartCompositionPipView;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.C1615j;
import com.android.camera2.compat.theme.custom.mm.top.P0;
import com.android.camera2.compat.theme.custom.mm.top.g1;
import com.xiaomi.microfilm.dualcam.mode.m;
import f0.C2299a;
import f0.u0;
import io.reactivex.Completable;
import java.util.List;
import s0.C3290b;
import y2.g;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentSmartComposition extends BaseFragment implements Y, SmartCompositionPipView.b, g {
    public TextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f14610c;
    public SmartCompositionPipView d;
    public View e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f14609a = f.c("debug_composition_enable", false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f14611f = new Handler();

    public final void Ac() {
        Log.d(this.TAG, "onClickClose", new Object[0]);
        y2.f.impl().ifPresent(new g1(this, 8));
        e.impl().ifPresent(new C1615j(18));
        a.e("composition_close", null, "click", "icon");
    }

    public final void Zc() {
        Log.d(this.TAG, "onClickRefresh", new Object[0]);
        y2.f.impl().ifPresent(new m(9));
        C2299a c2299a = (C2299a) Z.a.i().v(C2299a.class);
        y2.f.impl().ifPresent(new P0(this, 11));
        B.impl().ifPresent(new d3.e(c2299a, 4));
        a.e("composition_refresh", null, "click", "icon");
    }

    @Override // y2.g
    public final void gc(String str) {
        Handler handler;
        if (!this.f14609a || this.f14610c == null || (handler = this.f14611f) == null) {
            return;
        }
        handler.post(new r(10, this, str));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 3813;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ed9;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentSmartComposition";
    }

    @Override // y2.g
    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final void mo27if() {
        ud();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(View view) {
        super.initView(view);
        Log.d(this.TAG, "initView", new Object[0]);
        this.e = view;
        SmartCompositionPipView smartCompositionPipView = (SmartCompositionPipView) view.findViewById(R.id.pip_view);
        this.d = smartCompositionPipView;
        smartCompositionPipView.setPIPSmartCompositionClickListener(this);
        if (this.f14609a) {
            TextView textView = (TextView) view.findViewById(R.id.debug_asdDetectResultTextView);
            this.b = textView;
            textView.setVisibility(0);
            this.b.setTextColor(SupportMenu.CATEGORY_MASK);
            TextView textView2 = (TextView) view.findViewById(R.id.debug_currentUseCompositionListTextView);
            this.f14610c = textView2;
            textView2.setVisibility(0);
            this.f14610c.setTextColor(SupportMenu.CATEGORY_MASK);
        }
        provideAnimateElement(this.mCurrentMode, null, 2);
    }

    @Override // y2.g
    public final boolean jh() {
        if (!isAdded()) {
            return false;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dim);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.dil);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.dip);
        C2299a c2299a = (C2299a) Z.a.i().v(C2299a.class);
        String strH = c2299a.h(this.mCurrentMode);
        if (!TextUtils.isEmpty(strH)) {
            strH.getClass();
            if (strH.equals("16x9")) {
                dimensionPixelSize = dimensionPixelSize2;
            }
        }
        SmartCompositionPipView smartCompositionPipView = this.d;
        if (smartCompositionPipView != null) {
            smartCompositionPipView.f14620g = dimensionPixelSize;
            smartCompositionPipView.f14621h = dimensionPixelSize3;
            Path path = smartCompositionPipView.f14622i;
            path.reset();
            float f10 = smartCompositionPipView.f14620g;
            float f11 = smartCompositionPipView.f14621h;
            float f12 = smartCompositionPipView.f14623j;
            path.addRoundRect(0.0f, 0.0f, f10, f11, f12, f12, Path.Direction.CCW);
            path.close();
            smartCompositionPipView.requestLayout();
        }
        Bitmap bitmapG = c2299a.g(this.mCurrentMode);
        SmartCompositionPipView smartCompositionPipView2 = this.d;
        if (smartCompositionPipView2 != null) {
            smartCompositionPipView2.setImageBitmap(bitmapG);
        }
        if (bitmapG == null || bitmapG.isRecycled()) {
            return false;
        }
        this.d.setContentDescription(c2299a.i(this.mCurrentMode));
        return true;
    }

    @Override // y2.g
    public final void ji(String str) {
        Handler handler;
        if (!this.f14609a || this.b == null || (handler = this.f14611f) == null) {
            return;
        }
        handler.post(new k(13, this, str));
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        return false;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, @Nullable List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        ud();
        updateView(this.e, null);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        SmartCompositionPipView smartCompositionPipView = this.d;
        if (smartCompositionPipView != null) {
            list.add(smartCompositionPipView.f14617a);
            list.add(smartCompositionPipView.b);
            smartCompositionPipView.f14625l = i10;
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        registerBackStack(this);
        g.a.f8386a.a(y2.g.class, this);
    }

    public final void ud() {
        if (!v.X(this.mCurrentMode, F3.f.T().P())) {
            View view = this.e;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        if (!v.M(this.mCurrentMode)) {
            View view2 = this.e;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        if (this.e != null) {
            if (jh() && this.e.getVisibility() != 0) {
                this.e.setVisibility(0);
            }
            C2299a c2299a = (C2299a) Z.a.i().v(C2299a.class);
            SmartCompositionPipView smartCompositionPipView = this.d;
            if (smartCompositionPipView != null) {
                smartCompositionPipView.setDegree(getDegree());
            }
            if ("ai".equals(c2299a.getComponentValue(this.mCurrentMode))) {
                this.d.setRefreshViewVisibility(0);
            } else {
                this.d.setRefreshViewVisibility(8);
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        unRegisterBackStack(this);
        g.a.f8386a.b(y2.g.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        Rect rectP = C3290b.p(((u0) Z.a.i().v(u0.class)).b());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.leftMargin = rectP.left;
        layoutParams.topMargin = rectP.top;
        layoutParams.width = rectP.width();
        layoutParams.height = rectP.height();
        view.setLayoutParams(layoutParams);
    }

    @Override // y2.g
    public final void wg() {
        View view = this.e;
        if (view != null) {
            view.setVisibility(8);
        }
    }
}
