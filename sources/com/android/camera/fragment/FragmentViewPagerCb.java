package com.android.camera.fragment;

import A.C0644w3;
import androidx.view.result.ActivityResultCaller;
import androidx.viewpager2.widget.ViewPager2;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public class FragmentViewPagerCb extends ViewPager2.OnPageChangeCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FragmentViewPagerContainer f13456a;

    public interface a {
        boolean isLayoutChanged();

        void notifyLayoutChange();

        void setLayoutChanged(boolean z4);
    }

    public FragmentViewPagerCb(FragmentViewPagerContainer fragmentViewPagerContainer) {
        this.f13456a = fragmentViewPagerContainer;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i10) {
        this.f13456a.onPageScrollStateChanged(i10);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i10, float f10, int i11) {
        this.f13456a.onPageScrolled(i10, f10, i11);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i10) {
        Log.d("FragmentViewPagerCb", C0644w3.i("onPageSelected, position : ", i10), new Object[0]);
        FragmentViewPagerContainer fragmentViewPagerContainer = this.f13456a;
        ActivityResultCaller activityResultCallerCreateFragment = fragmentViewPagerContainer.getPagerAdapter().createFragment(i10);
        if (activityResultCallerCreateFragment instanceof a) {
            a aVar = (a) activityResultCallerCreateFragment;
            if (aVar.isLayoutChanged()) {
                aVar.setLayoutChanged(false);
            }
        }
        fragmentViewPagerContainer.onPageSelected(i10);
    }
}
