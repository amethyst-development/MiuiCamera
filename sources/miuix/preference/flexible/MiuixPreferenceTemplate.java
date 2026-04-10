package miuix.preference.flexible;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes6.dex */
public class MiuixPreferenceTemplate extends AbstractBaseTemplate {
    @Override // miuix.preference.flexible.AbstractBaseTemplate
    public void checkView(ViewGroup viewGroup) {
    }

    @Override // miuix.preference.flexible.AbstractBaseTemplate
    public int onLargeLayoutSelected() {
        boolean z4 = this.mHasTitle;
        if (z4 && this.mHasSummary) {
            return PreferenceMarkLevel.LEVEL_LARGE_FULL_TITLE_MULTI;
        }
        if (z4 && !this.mHasSummary) {
            return 20001;
        }
        if (z4 || !this.mHasSummary) {
            return PreferenceMarkLevel.LEVEL_LARGE_FULL_TITLE_MULTI;
        }
        return 20002;
    }
}
