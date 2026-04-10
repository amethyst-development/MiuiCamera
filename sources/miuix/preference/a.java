package miuix.preference;

import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import ei.f;
import miuix.preference.GalleryPreference;
import miuix.viewpager2.widget.ViewPager2;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends AccessibilityDelegateCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GalleryPreference.e f26382a;

    public a(GalleryPreference.e eVar) {
        this.f26382a = eVar;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        GalleryPreference.e eVar = this.f26382a;
        f fVar = GalleryPreference.this.f26267r;
        if (fVar != null && fVar.getVisibility() == 0) {
            accessibilityNodeInfoCompat.setClassName(SeekBar.class.getName());
            accessibilityNodeInfoCompat.setRoleDescription("\u200b");
        }
        accessibilityNodeInfoCompat.setContentDescription(GalleryPreference.this.f26270u);
        accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(4096, null));
        accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(8192, null));
        accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SET_PROGRESS);
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final boolean performAccessibilityAction(@NonNull View view, int i10, Bundle bundle) {
        int itemCount;
        if (super.performAccessibilityAction(view, i10, bundle)) {
            return true;
        }
        GalleryPreference.e eVar = this.f26382a;
        if (i10 == 4096) {
            ViewPager2 viewPager2 = GalleryPreference.this.f26266q;
            if (viewPager2 != null && viewPager2.getCurrentItem() > 0) {
                ViewPager2 viewPager22 = GalleryPreference.this.f26266q;
                viewPager22.setCurrentItem(viewPager22.getCurrentItem() - 1, true);
            }
            return true;
        }
        if (i10 != 8192) {
            return false;
        }
        ViewPager2 viewPager23 = GalleryPreference.this.f26266q;
        if (viewPager23 != null && viewPager23.getAdapter() != null && (itemCount = GalleryPreference.this.f26266q.getAdapter().getItemCount()) > 0 && GalleryPreference.this.f26266q.getCurrentItem() < itemCount - 1) {
            ViewPager2 viewPager24 = GalleryPreference.this.f26266q;
            viewPager24.setCurrentItem(viewPager24.getCurrentItem() + 1, true);
        }
        return true;
    }
}
