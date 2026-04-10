package com.android.camera.features.mode.cinematic;

import A3.C0737w0;
import V3.InterfaceC1099v;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.DollyProcessView;
import com.android.camera.ui.zoom.ZoomTextImageView;
import f0.C2314p;
import f0.C2315q;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentCinematicDollyProcess extends BaseFragment implements InterfaceC1099v, DollyProcessView.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DollyProcessView f13095a;
    public View b;

    @Override // V3.InterfaceC1099v
    @JacocoForceIgnore
    public final void bg() {
        this.f13095a.c();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 213;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.e_l;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentCinematicDollyProcess";
    }

    @Override // V3.InterfaceC1099v
    public final void h1() {
        this.f13095a.c();
        float[] zoomRange = this.f13095a.getZoomRange();
        int i10 = 0;
        float fFloatValue = ((Float) a4.c.impl().map(new C0737w0(17)).orElse(Float.valueOf(zoomRange[0]))).floatValue();
        if (fFloatValue != zoomRange[0]) {
            i10 = 1;
            if (fFloatValue != zoomRange[1]) {
                i10 = -1;
            }
        }
        this.f13095a.setToggle(i10);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.b = view;
        DollyProcessView dollyProcessView = (DollyProcessView) view.findViewById(R.id.cinematic_dolly_process_view);
        this.f13095a = dollyProcessView;
        dollyProcessView.setIndexClickListener(this);
        String[] strArrSplit = ((C2314p) Z.a.i().v(C2314p.class)).getComponentValue(this.mCurrentMode).split(":");
        String componentValue = ((C2315q) Z.a.i().v(C2315q.class)).getComponentValue(this.mCurrentMode);
        DollyProcessView dollyProcessView2 = this.f13095a;
        float fFloatValue = Float.valueOf(strArrSplit[0]).floatValue();
        float fFloatValue2 = Float.valueOf(strArrSplit[1]).floatValue();
        dollyProcessView2.f16055l = fFloatValue;
        dollyProcessView2.f16056m = fFloatValue2;
        int i10 = 0;
        while (i10 < 2) {
            ((ZoomTextImageView) dollyProcessView2.getChildAt(i10)).d(i10 == 0 ? fFloatValue : fFloatValue2, false);
            i10++;
        }
        this.f13095a.setZoomSpeed(Float.valueOf(componentValue).floatValue());
        this.f13095a.b();
        this.f13095a.setRotation(getDegree());
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        DollyProcessView dollyProcessView = this.f13095a;
        if (dollyProcessView == null || dollyProcessView.getVisibility() != 0) {
            return;
        }
        list.add(this.f13095a);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(InterfaceC1099v.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(InterfaceC1099v.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4GalleryMode(view, bundle);
        ((FrameLayout.LayoutParams) this.b.getLayoutParams()).topMargin = 0;
        this.f13095a.a();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4LaptopMode(view, bundle);
        ((FrameLayout.LayoutParams) this.b.getLayoutParams()).bottomMargin = (C3290b.w() * 2) + C3290b.h();
        this.f13095a.a();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.topMargin = C3290b.s();
        layoutParams.bottomMargin = (C3290b.i() - getResources().getDimensionPixelSize(R.dimen.bhb)) - getResources().getDimensionPixelSize(R.dimen.bbw);
        layoutParams.gravity = 80;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        super.updateView4Pad(view, bundle);
        ((FrameLayout.LayoutParams) this.b.getLayoutParams()).bottomMargin = C3290b.h();
        this.f13095a.a();
    }

    @JacocoForceIgnore
    public final boolean wc() {
        if (!isEnableClick()) {
            Log.d(this.TAG, "onClick: disabled", new Object[0]);
            return false;
        }
        if (this.f13095a == null) {
            Log.d(this.TAG, "onClick: mDollyProcessView is null", new Object[0]);
            return false;
        }
        if (!((ActivityBase) getContext()).Si().f18266i.getUserEventMgr().isIgnoreTouchEvent()) {
            return true;
        }
        Log.w(this.TAG, "onClick: ignore click event, because module isn't ready", new Object[0]);
        return false;
    }
}
