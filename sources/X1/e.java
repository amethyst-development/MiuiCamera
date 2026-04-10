package X1;

import androidx.viewpager.widget.ViewPager;
import com.android.camera.fragment.dialog.CinematicNewbieDialogFragment;
import com.android.camera.ui.MultiDotView;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements ViewPager.OnPageChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CinematicNewbieDialogFragment f10020a;

    public e(CinematicNewbieDialogFragment cinematicNewbieDialogFragment) {
        this.f10020a = cinematicNewbieDialogFragment;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i10) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i10, float f10, int i11) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i10) {
        MultiDotView multiDotView = this.f10020a.b;
        multiDotView.f16469c = i10;
        multiDotView.invalidate();
    }
}
