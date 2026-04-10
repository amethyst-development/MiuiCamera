package miuix.preference.flexible;

import Ih.k;
import android.R;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import miuix.flexible.template.AbstractMarkTemplate;
import miuix.flexible.template.level.FontLevelSupplier;
import miuix.flexible.view.HyperCellLayout;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractBaseTemplate extends AbstractMarkTemplate {
    public static final int BIG_ICON_WIDTH_THRESHOLD_DP = 45;
    private int mSummaryPreVisibility;
    private int mTitlePreVisibility;
    public int mCurrentLevel = -1;
    public boolean mHasTitle = false;
    public boolean mHasSummary = false;
    public boolean mHasWidget = false;
    public boolean mIsBigIcon = false;

    private void checkAndReLayout(ViewGroup viewGroup) {
        int level = getLevel();
        if (this.mCurrentLevel != level) {
            this.mCurrentLevel = level;
            onPreBuildViewTree(viewGroup);
            buildViewTree(viewGroup);
            viewGroup.requestLayout();
            applyLevel();
        }
    }

    private void checkMainViewVisibility(ViewGroup viewGroup) {
        View viewFindViewByAreaId = findViewByAreaId(viewGroup, Mh.a.area_head);
        View viewFindViewByAreaId2 = findViewByAreaId(viewGroup, Mh.a.area_title);
        View viewFindViewByAreaId3 = findViewByAreaId(viewGroup, Mh.a.area_content);
        View viewFindViewByAreaId4 = findViewByAreaId(viewGroup, Mh.a.area_end);
        if (viewFindViewByAreaId != null && viewFindViewByAreaId.getVisibility() == 0 && (viewFindViewByAreaId instanceof ImageView)) {
            this.mIsBigIcon = k.q(this.mContext, (float) viewFindViewByAreaId.getWidth()) > 45;
        }
        if (viewFindViewByAreaId2 != null) {
            this.mHasTitle = viewFindViewByAreaId2.getVisibility() == 0;
        }
        if (viewFindViewByAreaId3 != null) {
            this.mHasSummary = viewFindViewByAreaId3.getVisibility() == 0;
        }
        if (viewFindViewByAreaId4 != null) {
            this.mHasWidget = viewFindViewByAreaId4.getVisibility() == 0;
        }
    }

    public abstract void checkView(ViewGroup viewGroup);

    @Override // miuix.flexible.template.AbstractMarkTemplate
    public Oh.a createLevelSupplier() {
        return new FontLevelSupplier(this.mContext) { // from class: miuix.preference.flexible.AbstractBaseTemplate.1
            @Override // miuix.flexible.template.level.FontLevelSupplier, Oh.a
            public int getLevel() {
                return super.getLevel() == 1 ? AbstractBaseTemplate.this.onNormalLayoutSelected() : AbstractBaseTemplate.this.onLargeLayoutSelected();
            }
        };
    }

    @Override // miuix.flexible.template.AbstractMarkTemplate
    public HyperCellLayout.a getLayoutParams(View view) {
        HyperCellLayout.a childViewLayoutParamsSafe = getChildViewLayoutParamsSafe(view);
        int i10 = childViewLayoutParamsSafe.f25669h;
        SparseArray<HyperCellLayout.a> levelParams = PreferenceMarkLevel.getLevelParams(getLevel());
        HyperCellLayout.a aVar = levelParams != null ? levelParams.get(i10) : null;
        return aVar == null ? childViewLayoutParamsSafe : aVar;
    }

    @Override // miuix.flexible.template.AbstractMarkTemplate
    public void onAddAuxiliaryViews(ViewGroup viewGroup) {
        super.onAddAuxiliaryViews(viewGroup);
        View view = new View(this.mContext);
        view.setWillNotDraw(true);
        viewGroup.addView(view, AbstractMarkTemplate.generateAuxiliaryLayoutParams(Mh.a.view_auxiliary));
    }

    @Override // miuix.flexible.template.AbstractMarkTemplate, miuix.flexible.template.b
    public void onAttachedToWindow(ViewGroup viewGroup) {
        super.onAttachedToWindow(viewGroup);
        refreshLayout(viewGroup);
    }

    @Override // miuix.flexible.template.AbstractMarkTemplate, miuix.flexible.template.b
    public void onDetachedFromWindow(ViewGroup viewGroup) {
        super.onDetachedFromWindow(viewGroup);
    }

    public abstract int onLargeLayoutSelected();

    public int onNormalLayoutSelected() {
        boolean z4 = this.mHasTitle;
        if (!z4 || this.mHasSummary) {
            return (z4 || !this.mHasSummary) ? 10000 : 10002;
        }
        return 10001;
    }

    @Override // miuix.flexible.template.AbstractMarkTemplate
    public void onPreBuildViewTree(ViewGroup viewGroup) {
        super.onPreBuildViewTree(viewGroup);
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            HyperCellLayout.a childViewLayoutParamsSafe = getChildViewLayoutParamsSafe(childAt);
            HyperCellLayout.a layoutParams = getLayoutParams(childAt);
            setGravity(childViewLayoutParamsSafe, layoutParams);
            setMargin(childViewLayoutParamsSafe, layoutParams);
        }
    }

    public void refreshLayout(ViewGroup viewGroup) {
        checkMainViewVisibility(viewGroup);
        checkView(viewGroup);
        checkAndReLayout(viewGroup);
    }

    public void refreshLayoutIfVisibleChanged(PreferenceViewHolder preferenceViewHolder) {
        TextView textView = (TextView) preferenceViewHolder.findViewById(R.id.title);
        int visibility = textView != null ? textView.getVisibility() : 8;
        TextView textView2 = (TextView) preferenceViewHolder.findViewById(R.id.summary);
        int visibility2 = textView2 != null ? textView2.getVisibility() : 8;
        if (this.mTitlePreVisibility == visibility && this.mSummaryPreVisibility == visibility2) {
            return;
        }
        refreshLayout((ViewGroup) preferenceViewHolder.itemView);
    }

    public void storeVisibilityBeforeUpdate(PreferenceViewHolder preferenceViewHolder) {
        TextView textView = (TextView) preferenceViewHolder.findViewById(R.id.title);
        this.mTitlePreVisibility = textView != null ? textView.getVisibility() : 8;
        TextView textView2 = (TextView) preferenceViewHolder.findViewById(R.id.summary);
        this.mSummaryPreVisibility = textView2 != null ? textView2.getVisibility() : 8;
    }
}
