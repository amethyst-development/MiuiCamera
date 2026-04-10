package miuix.preference.flexible;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import vi.w;

/* JADX INFO: loaded from: classes6.dex */
public class DropdownPreferenceTemplate extends AbstractBaseTemplate {
    @Override // miuix.preference.flexible.AbstractBaseTemplate
    public void checkView(ViewGroup viewGroup) {
        View viewFindViewByAreaId = findViewByAreaId(viewGroup, w.area_end2);
        if (viewFindViewByAreaId instanceof LinearLayout) {
            boolean z4 = false;
            View childAt = ((LinearLayout) viewFindViewByAreaId).getChildAt(0);
            if (childAt != null && childAt.getVisibility() == 0) {
                z4 = true;
            }
            this.mHasWidget = z4;
        }
    }

    @Override // miuix.preference.flexible.AbstractBaseTemplate
    public int onLargeLayoutSelected() {
        boolean z4 = this.mHasTitle;
        return (z4 && this.mHasSummary) ? PreferenceMarkLevel.LEVEL_LARGE_FULL_TITLE_MULTI_TEXT : ((!z4 || this.mHasSummary) && !z4 && this.mHasSummary) ? PreferenceMarkLevel.LEVEL_LARGE_SUMMARY_WIDGET_TEXT : PreferenceMarkLevel.LEVEL_LARGE_TITLE_MULTI_WIDGET_TEXT;
    }
}
