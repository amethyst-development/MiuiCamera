package com.android.camera2.compat.theme.custom.mm.manually;

import V1.C1056g;
import V3.B;
import Xb.I;
import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.view.LifecycleRegistry;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.android.camera.R;
import com.android.camera.features.mode.street.ui.FragmentStreetWorkspace;
import com.android.camera.fragment.BaseFragmentPagerAdapter2;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.fragment.FragmentViewPagerContainer;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.cv.FragmentManualPictureStyleLegacy;
import com.xiaomi.camera.basic.Global;
import f0.p0;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import r5.C3226a;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentWorkapsceBottomList extends FragmentViewPagerContainer implements X3.d, X3.h {
    public static final int FRAGMENT_INFO = 202;
    private p0 mComponentRunningWorkSpace;
    private boolean mIsRtl;
    private BaseFragmentPagerAdapter2 mPagerAdapter;
    protected View mRootView;
    public ViewPager2 mViewPager;
    protected int mCurrentState = -1;
    private final LifecycleRegistry mLifecycleRegistry = new LifecycleRegistry(this);

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$initViewPager$1(View view, MotionEvent motionEvent) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$reCheckManualParameterReset$0(B b) {
        b.a6();
        if (C3290b.U()) {
            return;
        }
        b.Ah(true);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public boolean autoSwitchLayoutParams() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        return !C3594c.c();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public int getFragmentId() {
        return 202;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public int getLayoutResourceId() {
        return R.layout.ecx;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public String getLogTag() {
        return "FragmentWorkapsceBottomList";
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public int getPADLayoutResourceId() {
        return R.layout.ecy;
    }

    @Override // com.android.camera.fragment.FragmentViewPagerContainer
    public FragmentStateAdapter getPagerAdapter() {
        return this.mPagerAdapter;
    }

    @Override // com.android.camera.fragment.FragmentViewPagerContainer
    public ViewPager2 getViewPager2() {
        return this.mViewPager;
    }

    public void importFileContent(Uri uri) {
        ArrayList arrayList;
        BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2 = this.mPagerAdapter;
        if (baseFragmentPagerAdapter2 == null || this.mViewPager == null || (arrayList = baseFragmentPagerAdapter2.f13273a) == null || arrayList.size() < this.mViewPager.getCurrentItem()) {
            return;
        }
        Fragment fragment = (Fragment) arrayList.get(this.mViewPager.getCurrentItem());
        if (fragment instanceof BaseWorkspaceFragment) {
            ((BaseWorkspaceFragment) fragment).importFileContent(uri);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        this.mCurrentState = 1;
        this.mRootView = view;
        this.mComponentRunningWorkSpace = (p0) Z.a.i().v(p0.class);
        ViewPager2 viewPager2 = (ViewPager2) view.findViewById(R.id.style_viewPager);
        this.mViewPager = viewPager2;
        viewPager2.setUserInputEnabled(false);
        this.mViewPager.registerOnPageChangeCallback(getOnPageChangeCb2());
        initViewPager();
        reCheckManualParameterReset();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void initViewPager() {
        ArrayList arrayList = new ArrayList();
        List<com.android.camera.data.data.d> listG = this.mComponentRunningWorkSpace.g();
        if (listG == null) {
            return;
        }
        Iterator<com.android.camera.data.data.d> it = listG.iterator();
        while (it.hasNext()) {
            int iIntValue = Integer.valueOf(it.next().f12804p).intValue();
            BaseViewPagerFragment fragmentStreetWorkspace = iIntValue != 2 ? iIntValue != 4 ? iIntValue != 8 ? iIntValue != 16 ? iIntValue != 32 ? null : new FragmentStreetWorkspace() : new FragmentManualWorkspace() : new FragmentPictureStyleWorkspace() : new FragmentManualPictureStyleLegacy() : MiThemeCompat.getImpl().getOperationManual().getPictureStyleFragment();
            if (fragmentStreetWorkspace != null) {
                arrayList.add(fragmentStreetWorkspace);
            }
        }
        this.mViewPager.registerOnPageChangeCallback(getOnPageChangeCb2());
        setPagerFragmentContainer(arrayList);
        BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2 = new BaseFragmentPagerAdapter2(getChildFragmentManager(), arrayList, this.mLifecycleRegistry);
        this.mPagerAdapter = baseFragmentPagerAdapter2;
        this.mViewPager.setAdapter(baseFragmentPagerAdapter2);
        this.mViewPager.setFocusable(false);
        this.mViewPager.setOnTouchListener(new t());
        if (TextUtils.isEmpty(Z.a.i().f21942i)) {
            return;
        }
        p0 p0Var = this.mComponentRunningWorkSpace;
        String.valueOf(8);
        p0Var.getClass();
        this.mViewPager.setCurrentItem(1, false);
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    @Override // X3.d
    public void onCustomWheelScroll(int i10, boolean z4) {
        ViewPager2 viewPager2;
        BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2 = this.mPagerAdapter;
        if (baseFragmentPagerAdapter2 == null || (viewPager2 = this.mViewPager) == null) {
            return;
        }
        Fragment fragmentCreateFragment = baseFragmentPagerAdapter2.createFragment(viewPager2.getCurrentItem());
        if (fragmentCreateFragment instanceof FragmentManualPictureStyleNewCustom) {
            ((FragmentManualPictureStyleNewCustom) fragmentCreateFragment).onCustomWheelScroll(i10, z4);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (this.mCurrentState == -1 || (i11 & 256) == 256) {
            return;
        }
        onBackEvent(4);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideRotateItem(List<View> list, int i10) {
        ArrayList arrayList;
        super.provideRotateItem(list, i10);
        BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2 = this.mPagerAdapter;
        if (baseFragmentPagerAdapter2 == null || (arrayList = baseFragmentPagerAdapter2.f13273a) == null) {
            return;
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            Fragment fragment = (Fragment) arrayList.get(i11);
            if (fragment instanceof BaseViewPagerFragment) {
                ((BaseViewPagerFragment) fragment).provideRotateItem(list, i10);
            }
        }
    }

    public void reCheckManualParameterReset() {
        if (this.mCurrentMode != 167) {
            return;
        }
        B.impl().ifPresent(new com.android.camera.features.mode.capture.f(14));
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public void register(S3.f fVar) {
        super.register(fVar);
        S3.g gVar = (S3.g) fVar;
        gVar.a(X3.d.class, this);
        gVar.a(X3.h.class, this);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        S3.g gVar = (S3.g) fVar;
        gVar.b(X3.d.class, this);
        gVar.b(X3.h.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        updateView4Normal(view, bundle);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mRootView.getLayoutParams();
        layoutParams.width = C3290b.l();
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = C3290b.i();
        this.mRootView.setLayoutParams(layoutParams);
        this.mViewPager.setOrientation(0);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.mViewPager.getLayoutParams();
        layoutParams2.height = -2;
        layoutParams2.gravity = 80;
        FrameLayout.LayoutParams layoutParamsA = C1056g.a(getContext(), 8, C3294f.f28108n);
        layoutParams2.bottomMargin = (getResources().getDimensionPixelSize(R.dimen.c1t) + (layoutParamsA.bottomMargin + layoutParamsA.height)) - layoutParams.bottomMargin;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateView4Normal(View view, @Nullable Bundle bundle) {
        r5.c.b(this.mRootView);
        ((ViewGroup.MarginLayoutParams) this.mViewPager.getLayoutParams()).height = -2;
        this.mViewPager.setOrientation(0);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateView4Pad(View view, @Nullable Bundle bundle) {
        this.mIsRtl = I.b(getContext());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mRootView.getLayoutParams();
        layoutParams.leftMargin = Global.getApplication().getResources().getDimensionPixelSize(R.dimen.bch) + C3290b.z();
        layoutParams.gravity = 8388691;
        int iD = androidx.constraintlayout.core.a.d(4, C3294f.f28100f, 2);
        layoutParams.height = ((C3290b.k() - C3290b.G()) - Global.getApplication().getResources().getDimensionPixelSize(R.dimen.bcg)) - iD;
        layoutParams.bottomMargin = Global.getApplication().getResources().getDimensionPixelSize(R.dimen.bcg) + iD;
        int iA = C3226a.a(view.getContext());
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.mViewPager.getLayoutParams();
        layoutParams2.gravity = 80;
        layoutParams2.height = iA;
        if (C3290b.e()) {
            if (C3294f.f28108n) {
                layoutParams.height = -1;
                layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.d3z);
                layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.d3x) + C3290b.p(1).top;
                layoutParams2.width = -2;
                layoutParams2.leftMargin = 0;
            } else {
                layoutParams.height = C3290b.p(1).width();
                layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.d40) + C3290b.p(1).left;
                layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.d3y) + C3290b.p(0).top;
                layoutParams2.width = -2;
                layoutParams2.leftMargin = 0;
            }
            layoutParams2.bottomMargin = 0;
        } else if (C3290b.d()) {
            if (C3294f.f28108n) {
                layoutParams.height = C3290b.p(1).height();
            } else {
                layoutParams.height = C3290b.p(1).width();
            }
            layoutParams.leftMargin = C3290b.p(0).left;
        } else if (C3294f.f28108n) {
            layoutParams.leftMargin = C3290b.p(4).left;
            layoutParams.bottomMargin = androidx.constraintlayout.core.a.d(0, C3294f.f28100f, 2);
            layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.d44);
        } else {
            layoutParams.leftMargin = C3290b.p(0).left;
            layoutParams.bottomMargin = androidx.constraintlayout.core.a.d(4, C3294f.f28100f, 2);
            layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.d43);
        }
        layoutParams.rightMargin = layoutParams.leftMargin;
        this.mViewPager.setLayoutParams(layoutParams2);
        this.mRootView.setLayoutParams(layoutParams);
        this.mViewPager.setOrientation(1);
    }
}
