package com.android.camera.features.mode.street.ui;

import O1.z;
import P5.C0998h;
import S3.g;
import V3.n1;
import Wb.f;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.data.data.j;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import com.google.mlkit.common.MlKitException;
import f0.u0;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentViewfinder extends BaseFragment implements n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f13253a;
    public Rect b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ViewfinderView f13254c;
    public ArrayList<RectF> d;
    public final z e;

    /* JADX WARN: Type inference failed for: r0v3, types: [O1.z] */
    public FragmentViewfinder() {
        f.d("debug.viewfinder.block.padding", -1.0f);
        new PointF(50.0f, 120.0f);
        this.f13253a = -1.0f;
        new RectF();
        this.e = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: O1.z
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f5965a.Ac();
            }
        };
    }

    public final void Ac() {
        if (L.m(this.mCurrentMode)) {
            throw null;
        }
    }

    @Override // V3.n1
    @JacocoForceIgnore
    public final void T8(int i10) {
        if (this.f13254c == null || this.b == null) {
            return;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.b();
    }

    @Override // V3.n1
    @JacocoIgnore(ignore = false, key = "isSupportSuperViewfinderForStreet", type = 2)
    public final void a4(boolean z4, boolean z7) {
        if (C0998h.Q2() && Z.a.f().O()) {
            int i10 = this.mCurrentMode;
            if (i10 == 225 || i10 == 229) {
                C3593b.C0436b.f29857a.b();
                j.j(this.mCurrentMode);
            }
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.edh;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentViewfinder";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f13254c = (ViewfinderView) view.findViewById(R.id.viewfinder);
        new ArrayList(Arrays.asList(Integer.valueOf(R.id.v9_camera_picker), Integer.valueOf(R.id.thumbnail_container), Integer.valueOf(R.id.bottom_external_mode_capsule_layout), Integer.valueOf(R.id.depth_main_layout), Integer.valueOf(R.id.street_slide_switch_button), Integer.valueOf(R.id.reset_manually_parameter_tip), Integer.valueOf(R.id.manually_parameter_description_tip), Integer.valueOf(R.id.menu_indicator), Integer.valueOf(R.id.beauty_operate_menu)));
        new ArrayList(Arrays.asList(Integer.valueOf(R.id.popup_right_tip_image), Integer.valueOf(R.id.tip_base_layout), Integer.valueOf(R.id.zoom_ring_view), Integer.valueOf(R.id.shutter_button)));
    }

    @Override // V3.InterfaceC1061b0
    public final void onContainerVisibilityChange(int i10, int i11, boolean z4) {
        if (z4) {
            return;
        }
        Ac();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.f13254c.getViewTreeObserver().removeOnGlobalLayoutListener(this.e);
        Log.d(this.TAG, "removeBlockUpdateListener", new Object[0]);
    }

    @Override // androidx.fragment.app.Fragment
    @JacocoForceIgnore
    public final void onStop() {
        super.onStop();
        t0(false);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        this.f13254c.setVisibility(4);
        wc();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((g) fVar).a(n1.class, this);
    }

    @Override // V3.n1
    public final void t0(boolean z4) {
        this.f13254c.setVisibility(z4 ? 0 : 4);
    }

    @Override // V3.n1
    public final void uh() {
        boolean z4 = C3593b.f29847h;
        T8(C3593b.C0436b.f29857a.i());
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(n1.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        wc();
    }

    public final void wc() {
        if (L.m(this.mCurrentMode)) {
            this.b = C3290b.p(((u0) Z.a.i().v(u0.class)).b());
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13254c.getLayoutParams();
            Rect rect = this.b;
            layoutParams.topMargin = rect.top;
            layoutParams.leftMargin = rect.left;
            layoutParams.width = -1;
            layoutParams.height = rect.height();
            T8(j.j(this.mCurrentMode));
        }
    }
}
