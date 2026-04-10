package com.android.camera.fragment;

import A.C0591m;
import A3.C0696j;
import S3.g;
import V3.InterfaceC1074i;
import V3.Y0;
import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.fragment.app.Fragment;
import androidx.view.result.ActivityResultCaller;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.android.camera.R;
import com.android.camera.fragment.FragmentViewPagerCb;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public abstract class FragmentViewPagerContainer extends BasePanelFragment {
    private FragmentViewPagerCb mOnPageChangeCallback;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onExclusionCallback$2(boolean z4, Y0 y02) {
        if (z4) {
            y02.hide();
        } else {
            y02.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setPagerFragmentContainer$0(Fragment fragment) {
        if (fragment instanceof BaseFragmentV2) {
            ((BaseFragmentV2) fragment).setContainerType(getContainerType());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAlphaAnimationProcessing(ValueAnimator valueAnimator) {
        if (!isAdded() || isDetached()) {
            return;
        }
        getViewPager2().setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX DEBUG: Method merged with bridge method: lambda$switchType$1(IILandroid/animation/ValueAnimator;)V */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onHeightAnimationProcessing, reason: merged with bridge method [inline-methods] */
    public void lambda$switchType$1(ValueAnimator valueAnimator, int i10, int i11) {
        if (!isAdded() || isDetached()) {
            return;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ViewPager2 viewPager2 = getViewPager2();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewPager2.getLayoutParams();
        if (C3290b.U()) {
            layoutParams.height = i11;
        } else if (i10 <= i11) {
            layoutParams.height = i11;
            layoutParams.bottomMargin = (int) ((1.0f - fFloatValue) * (-getResources().getDimensionPixelSize(R.dimen.ddv)));
        } else if (C3290b.P()) {
            layoutParams.height = i10;
        } else {
            layoutParams.height = (int) ((fFloatValue * (i11 - i10)) + i10);
        }
        viewPager2.setLayoutParams(layoutParams);
    }

    public ViewPager2.OnPageChangeCallback getOnPageChangeCb2() {
        if (this.mOnPageChangeCallback == null) {
            this.mOnPageChangeCallback = new FragmentViewPagerCb(this);
        }
        return this.mOnPageChangeCallback;
    }

    public abstract FragmentStateAdapter getPagerAdapter();

    public abstract ViewPager2 getViewPager2();

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    @CallSuper
    public void notifyLayoutChange() {
        super.notifyLayoutChange();
        FragmentViewPagerCb fragmentViewPagerCb = this.mOnPageChangeCallback;
        if (fragmentViewPagerCb != null) {
            FragmentViewPagerContainer fragmentViewPagerContainer = fragmentViewPagerCb.f13456a;
            if (fragmentViewPagerContainer.getPagerAdapter() == null) {
                Log.d("FragmentViewPagerCb", "mBeautyPagerAdapter is null", new Object[0]);
                return;
            }
            for (int i10 = 0; i10 < fragmentViewPagerContainer.getPagerAdapter().getItemCount(); i10++) {
                ActivityResultCaller activityResultCallerCreateFragment = fragmentViewPagerContainer.getPagerAdapter().createFragment(i10);
                if (activityResultCallerCreateFragment instanceof FragmentViewPagerCb.a) {
                    FragmentViewPagerCb.a aVar = (FragmentViewPagerCb.a) activityResultCallerCreateFragment;
                    if (i10 == fragmentViewPagerContainer.getViewPager2().getCurrentItem()) {
                        aVar.notifyLayoutChange();
                    } else {
                        aVar.setLayoutChanged(true);
                    }
                }
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment
    /* JADX INFO: renamed from: onExclusionCallback */
    public void lambda$exclusiveRequest$1(boolean z4) {
        super.lambda$exclusiveRequest$1(z4);
        g.a.f8386a.d(Y0.class).ifPresent(new C0696j(z4, 3));
    }

    public void onPageScrollStateChanged(int i10) {
    }

    public void onPageScrolled(int i10, float f10, int i11) {
    }

    public void onPageSelected(int i10) {
    }

    public void setPagerFragmentContainer(List<Fragment> list) {
        list.forEach(new C0591m(this, 14));
    }

    public void switchType(int i10, int i11) {
        if (getPagerAdapter() != null) {
            Fragment fragmentCreateFragment = getPagerAdapter().createFragment(getViewPager2().getCurrentItem());
            final int height = ((InterfaceC1074i) getPagerAdapter().createFragment(i10)).getHeight();
            final int height2 = ((InterfaceC1074i) getPagerAdapter().createFragment(i11)).getHeight();
            if (!C3290b.Y() && !C3290b.U() && height != height2 && getViewPager2() != null) {
                BaseViewPagerFragment baseViewPagerFragment = (BaseViewPagerFragment) fragmentCreateFragment;
                baseViewPagerFragment.changePanelHeightAnim(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.camera.fragment.L
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        this.f13489a.lambda$switchType$1(height, height2, valueAnimator);
                    }
                });
                baseViewPagerFragment.changePanelAlphaAnim(new M(this, 0));
            } else if (fragmentCreateFragment instanceof BaseViewPagerFragment) {
                if (C3290b.U() || C3290b.Y()) {
                    ((BaseViewPagerFragment) fragmentCreateFragment).toBottomOrTopSlideView(i11 < i10);
                } else {
                    ((BaseViewPagerFragment) fragmentCreateFragment).toRightOrLeftSlideView(i11 < i10);
                }
            }
        }
    }
}
