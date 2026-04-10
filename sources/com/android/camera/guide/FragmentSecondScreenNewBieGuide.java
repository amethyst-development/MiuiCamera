package com.android.camera.guide;

import A.C0644w3;
import O1.f;
import Qc.j;
import S3.g;
import V3.InterfaceC1065d0;
import V3.Y;
import Z.a;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.log.Log;
import d3.n;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bH\u0015J\u001c\u0010\u000f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0019H\u0014J\u0010\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0019H\u0014J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0016H\u0014J\b\u0010!\u001a\u00020\rH\u0016J\b\u0010\"\u001a\u00020\u0013H\u0002J\b\u0010#\u001a\u00020\rH\u0002J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002J\u0016\u0010'\u001a\u00020\r2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020&0)H\u0002J\b\u0010*\u001a\u00020\rH\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006+"}, d2 = {"Lcom/android/camera/guide/FragmentSecondScreenNewBieGuide;", "Lcom/android/camera/fragment/BaseFragment;", "Lcom/android/camera/guide/SecondScreenNewBieGuideProtocol;", "Lcom/android/camera/protocol/protocols/HandleBackTrace;", "<init>", "()V", "mBanner", "Lcom/android/camera/guide/Banner;", "mCircleIndicator", "Lcom/android/camera/guide/CircleIndicator;", "mRoot", "Landroid/view/View;", "initView", "", "v", "updateView4SecondScreen", "savedInstanceState", "Landroid/os/Bundle;", "canProvide", "", "onBackEvent", "callingFrom", "", "register", "modeCoordinator", "Lcom/android/camera/protocol/ModeCoordinator;", "unRegister", "getLogTag", "", "getLayoutResourceId", "fragmentId", "getFragmentId", "()I", "onStop", "isBannerShown", "startBanner", "getGuideItems", "", "Lcom/android/camera/guide/GuideItem;", "handGestureGuide", "guideItems", "", "initBanner", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FragmentSecondScreenNewBieGuide extends BaseFragment implements n, Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Banner f15427a;
    public CircleIndicator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f15428c;

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, androidx.fragment.app.Fragment, V3.Y
    public final boolean canProvide() {
        return isAdded();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 181;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ed6;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final String getLogTag() {
        return "FragmentSecondScreenNewBieGuide";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    @SuppressLint({"ClickableViewAccessibility"})
    public final void initView(View v2) {
        l.f(v2, "v");
        super.initView(v2);
        this.f15428c = v2.findViewById(R.id.second_screen_parent_layout);
        this.f15427a = (Banner) v2.findViewById(R.id.second_screen_guide_banner);
        wc();
        if (isAdded()) {
            if (this.f15427a == null) {
                wc();
            }
            Banner banner = this.f15427a;
            l.c(banner);
            banner.e();
        }
        View view = this.f15428c;
        if (view != null) {
            view.setOnTouchListener(new j(this, 1));
        }
    }

    @Override // d3.n, V3.Y
    public final boolean onBackEvent(int callingFrom) {
        Banner banner = this.f15427a;
        if (banner != null && banner.getVisibility() == 0) {
            Banner banner2 = this.f15427a;
            if (banner2 != null) {
                banner2.b();
            }
            DualScreenManager.e.a();
            a.f().m("pref_second_screen_guide_shown_key", true);
        }
        InterfaceC1065d0.impl().ifPresent(new com.xiaomi.microfilm.vlog.mode.a(new f(3), 4));
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        Banner banner = this.f15427a;
        if (banner == null || banner.getVisibility() != 0) {
            return;
        }
        Banner banner2 = this.f15427a;
        l.c(banner2);
        banner2.f();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f modeCoordinator) {
        l.f(modeCoordinator, "modeCoordinator");
        super.register(modeCoordinator);
        ((g) modeCoordinator).a(n.class, this);
        registerBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f modeCoordinator) {
        l.f(modeCoordinator, "modeCoordinator");
        super.unRegister(modeCoordinator);
        ((g) modeCoordinator).b(n.class, this);
        unRegisterBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4SecondScreen(View v2, Bundle savedInstanceState) {
        super.updateView4SecondScreen(v2, savedInstanceState);
        Banner banner = this.f15427a;
        ViewGroup.LayoutParams layoutParams = banner != null ? banner.getLayoutParams() : null;
        l.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Rect rectY = C3290b.y();
        if (rectY == null) {
            marginLayoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.dfb);
        } else {
            marginLayoutParams.leftMargin = rectY.right;
        }
        marginLayoutParams.width = C3294f.f28101g - marginLayoutParams.leftMargin;
    }

    public final void wc() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new d3.j(R.drawable.guide_second_screen_hand_gesture_image, 0, R.string.glf));
        Log.d(this.TAG, C0644w3.i("initBanner: count = ", arrayList.size()), new Object[0]);
        if (arrayList.size() > 1) {
            CircleIndicator circleIndicator = new CircleIndicator(getContext());
            this.b = circleIndicator;
            int color = getResources().getColor(R.color.white_alpha_40, null);
            d3.l lVar = circleIndicator.f15406a;
            lVar.f20659f = color;
            lVar.f20660g = -1;
            circleIndicator.f15406a.f20658c = arrayList.size();
        }
        Banner banner = this.f15427a;
        l.c(banner);
        banner.c(new BannerAdapter(arrayList));
        banner.d(this.b);
        Banner banner2 = this.f15427a;
        l.c(banner2);
        banner2.setVisibility(4);
    }
}
