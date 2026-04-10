package c2;

import androidx.viewpager.widget.ViewPager;
import com.android.camera.fragment.film.FragmentFilmGallery;
import com.android.camera.fragment.film.FragmentFilmPreview;
import com.android.camera.jacoco.JacocoForceIgnore;
import o5.C3085a;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements ViewPager.OnPageChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentFilmPreview f11640a;

    public g(FragmentFilmPreview fragmentFilmPreview) {
        this.f11640a = fragmentFilmPreview;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    @JacocoForceIgnore
    public final void onPageScrollStateChanged(int i10) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i10, float f10, int i11) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i10) {
        FragmentFilmPreview fragmentFilmPreview = this.f11640a;
        C3085a c3085a = fragmentFilmPreview.f14226f;
        if (c3085a != null) {
            ((FragmentFilmGallery) c3085a.f27113a).f14223m = fragmentFilmPreview.e.b(i10);
        }
    }
}
