package miuix.androidbasewidget.widget;

import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.OriginalViewPager2;

/* JADX INFO: loaded from: classes6.dex */
public final class MarginPageTransformer implements OriginalViewPager2.PageTransformer {
    @Override // androidx.viewpager2.widget.OriginalViewPager2.PageTransformer
    public final void transformPage(@NonNull View view, float f10) {
        ViewParent parent = view.getParent();
        ViewParent parent2 = parent.getParent();
        if (!(parent instanceof RecyclerView) || !(parent2 instanceof OriginalViewPager2)) {
            throw new IllegalStateException("Expected the page view to be managed by a ViewPager2 instance.");
        }
        OriginalViewPager2 originalViewPager2 = (OriginalViewPager2) parent2;
        float f11 = 0 * f10;
        if (originalViewPager2.getOrientation() != 0) {
            view.setTranslationY(f11);
            return;
        }
        if (originalViewPager2.isRtl()) {
            f11 = -f11;
        }
        view.setTranslationX(f11);
    }
}
