package micamx.compat.ui.widget.guide;

import ah.AbstractC1202a;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lmicamx/compat/ui/widget/guide/GuideStage;", "Lmicamx/compat/ui/widget/guide/BaseGuideStage;", "uicompat_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class GuideStage extends BaseGuideStage {
    @Override // micamx.compat.ui.widget.guide.BaseGuideStage
    public final void b() {
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this);
        constraintSet.connect(getViewPager2().getId(), 3, 0, 3);
        ImageView exitButton = getExitButton();
        if (exitButton != null) {
            constraintSet.connect(exitButton.getId(), 3, 0, 3);
            constraintSet.connect(exitButton.getId(), 7, 0, 7);
        }
        AbstractC1202a pageIndicator = getPageIndicator();
        if (pageIndicator != null) {
            constraintSet.connect(pageIndicator.getId(), 4, 0, 4, getIndicatorMarginBottom());
            constraintSet.connect(pageIndicator.getId(), 6, 0, 6);
            constraintSet.connect(pageIndicator.getId(), 7, 0, 7);
        }
        constraintSet.applyTo(this);
    }
}
