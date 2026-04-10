package miuix.preference.flexible;

import A.C0644w3;
import Ih.k;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;
import miuix.flexible.template.AbstractMarkTemplate;
import miuix.flexible.template.level.FontLevelSupplier;
import miuix.flexible.view.HyperCellLayout;

/* JADX INFO: loaded from: classes6.dex */
public class PreferenceTemplate extends AbstractMarkTemplate {
    private static final int BIG_ICON_WIDTH_THRESHOLD_DP = 45;
    private static final int LEVEL_LARGE_ALL = 20000;
    private static final int LEVEL_LARGE_ALL_TITLE_MULTI = 21002;
    private static final int LEVEL_LARGE_ALL_TITLE_SINGLE = 21001;
    private static final int LEVEL_LARGE_ALL_WIDGET = 21000;
    private static final int LEVEL_LARGE_ALL_WIDGET_TEXT_MULTI = 21004;
    private static final int LEVEL_LARGE_ALL_WIDGET_TEXT_SINGLE = 21003;
    private static final int LEVEL_LARGE_MULTI_TITLE_WIDGET_TEXT = 22002;
    private static final int LEVEL_LARGE_ONLY_ONE_TEXT = 22000;
    private static final int LEVEL_LARGE_RADIO_SINGLE_TITLE = 23000;
    private static final int LEVEL_LARGE_SINGLE_TITLE_WIDGET_TEXT = 22001;
    private static final int LEVEL_NORMAL_ALL = 10000;
    private static final int LEVEL_NORMAL_CONTENT = 10002;
    private static final int LEVEL_NORMAL_TITLE = 10001;
    private static final SparseArray<HyperCellLayout.a> NORMAL_ALL_PARAMS;
    private static final SparseArray<HyperCellLayout.a> NORMAL_CONTENT_PARAMS;
    private static final SparseArray<HyperCellLayout.a> NORMAL_TITLE_PARAMS;
    private static final SparseArray<HyperCellLayout.a> PARAMS_LARGE_ALL_TITLE_MULTI;
    private static final SparseArray<HyperCellLayout.a> PARAMS_LARGE_ALL_TITLE_SINGLE;
    private static final SparseArray<HyperCellLayout.a> PARAMS_LARGE_ALL_WIDGET_TEXT_MULTI;
    private static final SparseArray<HyperCellLayout.a> PARAMS_LARGE_ALL_WIDGET_TEXT_SINGLE;
    private static final SparseArray<HyperCellLayout.a> PARAMS_LARGE_MULTI_TITLE_WIDGET_TEXT;
    private static final SparseArray<HyperCellLayout.a> PARAMS_LARGE_ONLY_ONE_TEXT_PARAMS;
    private static final SparseArray<HyperCellLayout.a> PARAMS_LARGE_RADIO_SINGLE_TITLE;
    private static final SparseArray<HyperCellLayout.a> PARAMS_LARGE_SINGLE_TITLE_WIDGET_TEXT;
    private ViewTreeObserver.OnPreDrawListener mOnPreDrawListener;
    private boolean mBigIcon = false;
    private boolean mHasTitle = false;
    private boolean mHasContent = false;
    private boolean mHasWidget = false;
    private boolean mHead2Radio = false;
    private boolean mWidgetIsText = false;
    private boolean mHasSpinner = false;
    private int mCurrentLevel = -1;
    private int mTitleLineCount = 0;

    static {
        SparseArray<HyperCellLayout.a> sparseArray = new SparseArray<>();
        NORMAL_ALL_PARAMS = sparseArray;
        int i10 = Mh.a.view_auxiliary;
        sparseArray.put(i10, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 0, 0));
        int i11 = Mh.a.area_head2;
        sparseArray.put(i11, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 1, 0, 0, 8, 0));
        int i12 = Mh.a.area_head;
        sparseArray.put(i12, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 2, 0, 0, 16, 0));
        int i13 = Mh.a.area_title;
        sparseArray.put(i13, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 1.0f, 16, 3, 0, 14, 0, 0));
        int i14 = Mh.a.area_content;
        sparseArray.put(i14, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 4, 0, 0, 0, 14));
        int i15 = Mh.a.area_end;
        sparseArray.put(i15, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 5, 8, 0, 0, 0));
        int i16 = Mh.a.area_end2;
        SparseArray<HyperCellLayout.a> sparseArrayG = C0644w3.g(sparseArray, i16, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 6, 8, 0, 0, 0));
        NORMAL_TITLE_PARAMS = sparseArrayG;
        sparseArrayG.put(i10, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 0, 0));
        sparseArrayG.put(i11, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 1, 0, 0, 8, 0));
        sparseArrayG.put(i12, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 2, 0, 0, 16, 0));
        sparseArrayG.put(i13, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 1.0f, 16, 3, 0, 14, 0, 14));
        sparseArrayG.put(i14, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 4, 0, 0, 0, 0));
        sparseArrayG.put(i15, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 5, 8, 0, 0, 0));
        SparseArray<HyperCellLayout.a> sparseArrayG2 = C0644w3.g(sparseArrayG, i16, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 6, 8, 0, 0, 0));
        NORMAL_CONTENT_PARAMS = sparseArrayG2;
        sparseArrayG2.put(i10, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 0, 0));
        sparseArrayG2.put(i11, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 1, 0, 0, 8, 0));
        sparseArrayG2.put(i12, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 2, 0, 0, 16, 0));
        sparseArrayG2.put(i13, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 1.0f, 16, 3, 0, 0, 0, 0));
        sparseArrayG2.put(i14, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 4, 0, 14, 0, 14));
        sparseArrayG2.put(i15, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 5, 8, 0, 0, 0));
        SparseArray<HyperCellLayout.a> sparseArrayG3 = C0644w3.g(sparseArrayG2, i16, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 6, 8, 0, 0, 0));
        PARAMS_LARGE_ALL_TITLE_SINGLE = sparseArrayG3;
        sparseArrayG3.put(i10, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 1.0f, 0, 0));
        sparseArrayG3.put(i11, AbstractMarkTemplate.generateLayoutParams(3, 0.0f, 0.0f, 16, 1, 0, 0, 8, 0));
        sparseArrayG3.put(i12, AbstractMarkTemplate.generateLayoutParams(3, 0.0f, 0.0f, 16, 2, 0, 0, 16, 0));
        sparseArrayG3.put(i13, AbstractMarkTemplate.generateLayoutParams(3, 0.0f, 0.0f, 16, 3, 0, 14, 0, 10));
        sparseArrayG3.put(i14, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 4, 0, 0, 0, 14));
        sparseArrayG3.put(i15, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 16, 5, 10, 0, 0, 0));
        SparseArray<HyperCellLayout.a> sparseArrayG4 = C0644w3.g(sparseArrayG3, i16, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 6, 8, 0, 0, 0));
        PARAMS_LARGE_ALL_TITLE_MULTI = sparseArrayG4;
        sparseArrayG4.put(i10, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 1.0f, 0, 0));
        sparseArrayG4.put(i11, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 16, 1, 0, 0, 8, 0));
        sparseArrayG4.put(i12, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 16, 2, 0, 0, 16, 0));
        sparseArrayG4.put(i13, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 1.0f, 16, 3, 0, 14, 0, 10));
        sparseArrayG4.put(i14, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 4, 0, 0, 0, 14));
        sparseArrayG4.put(i15, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 16, 5, 10, 0, 0, 0));
        SparseArray<HyperCellLayout.a> sparseArrayG5 = C0644w3.g(sparseArrayG4, i16, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 16, 6, 8, 0, 0, 0));
        PARAMS_LARGE_ALL_WIDGET_TEXT_SINGLE = sparseArrayG5;
        sparseArrayG5.put(i10, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 1.0f, 0, 0));
        sparseArrayG5.put(i11, AbstractMarkTemplate.generateLayoutParams(3, 0.0f, 0.0f, 16, 1, 0, 0, 8, 0));
        sparseArrayG5.put(i12, AbstractMarkTemplate.generateLayoutParams(3, 0.0f, 0.0f, 16, 2, 0, 0, 16, 0));
        sparseArrayG5.put(i13, AbstractMarkTemplate.generateLayoutParams(3, 0.0f, 0.0f, 16, 3, 0, 14, 0, 4));
        sparseArrayG5.put(i15, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 1.0f, 0, 4, 0, 0, 0, 0));
        sparseArrayG5.put(i14, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 5, 0, 4, 0, 14));
        SparseArray<HyperCellLayout.a> sparseArrayG6 = C0644w3.g(sparseArrayG5, i16, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 6, 10, 0, 0, 0));
        PARAMS_LARGE_ALL_WIDGET_TEXT_MULTI = sparseArrayG6;
        sparseArrayG6.put(i10, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 1.0f, 0, 0));
        sparseArrayG6.put(i11, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 16, 1, 0, 0, 8, 0));
        sparseArrayG6.put(i12, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 16, 2, 0, 0, 16, 0));
        sparseArrayG6.put(i13, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 1.0f, 16, 3, 0, 14, 0, 4));
        sparseArrayG6.put(i15, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 4, 0, 0, 0, 0));
        sparseArrayG6.put(i14, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 5, 0, 4, 0, 14));
        SparseArray<HyperCellLayout.a> sparseArrayG7 = C0644w3.g(sparseArrayG6, i16, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 6, 10, 0, 0, 0));
        PARAMS_LARGE_ONLY_ONE_TEXT_PARAMS = sparseArrayG7;
        sparseArrayG7.put(i10, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 1.0f, 0, 0));
        sparseArrayG7.put(i11, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 16, 1, 0, 0, 8, 0));
        sparseArrayG7.put(i12, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 16, 2, 0, 0, 16, 0));
        sparseArrayG7.put(i13, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 1.0f, 16, 3, 0, 14, 0, 14));
        sparseArrayG7.put(i14, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 4, 0, 14, 0, 14));
        sparseArrayG7.put(i15, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 16, 5, 10, 0, 0, 0));
        SparseArray<HyperCellLayout.a> sparseArrayG8 = C0644w3.g(sparseArrayG7, i16, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 6, 8, 0, 0, 0));
        PARAMS_LARGE_SINGLE_TITLE_WIDGET_TEXT = sparseArrayG8;
        sparseArrayG8.put(i10, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 1.0f, 0, 0));
        sparseArrayG8.put(i11, AbstractMarkTemplate.generateLayoutParams(3, 0.0f, 0.0f, 16, 1, 0, 0, 8, 0));
        sparseArrayG8.put(i12, AbstractMarkTemplate.generateLayoutParams(3, 0.0f, 0.0f, 16, 2, 0, 0, 16, 0));
        sparseArrayG8.put(i13, AbstractMarkTemplate.generateLayoutParams(3, 0.0f, 0.0f, 16, 3, 0, 14, 0, 4));
        sparseArrayG8.put(i15, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 4, 0, 0, 0, 14));
        sparseArrayG8.put(i14, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 5, 0, 4, 0, 14));
        SparseArray<HyperCellLayout.a> sparseArrayG9 = C0644w3.g(sparseArrayG8, i16, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 6, 8, 0, 0, 0));
        PARAMS_LARGE_MULTI_TITLE_WIDGET_TEXT = sparseArrayG9;
        sparseArrayG9.put(i10, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 1.0f, 0, 0));
        sparseArrayG9.put(i11, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 16, 1, 0, 0, 8, 0));
        sparseArrayG9.put(i12, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 16, 2, 0, 0, 16, 0));
        sparseArrayG9.put(i13, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 1.0f, 16, 3, 0, 14, 0, 4));
        sparseArrayG9.put(i15, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 4, 0, 0, 0, 14));
        sparseArrayG9.put(i14, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 5, 0, 4, 0, 14));
        SparseArray<HyperCellLayout.a> sparseArrayG10 = C0644w3.g(sparseArrayG9, i16, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 6, 8, 0, 0, 0));
        PARAMS_LARGE_RADIO_SINGLE_TITLE = sparseArrayG10;
        sparseArrayG10.put(i11, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 16, 0, 0, 0, 8, 0));
        sparseArrayG10.put(i10, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 1.0f, 0, 1));
        sparseArrayG10.put(i12, AbstractMarkTemplate.generateLayoutParams(3, 0.0f, 0.0f, 16, 2, 0, 0, 16, 0));
        sparseArrayG10.put(i13, AbstractMarkTemplate.generateLayoutParams(3, 0.0f, 1.0f, 16, 3, 0, 14, 0, 0));
        sparseArrayG10.put(i14, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 1.0f, 0, 4, 0, 10, 0, 14));
        sparseArrayG10.put(i15, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 16, 5, 10, 0, 0, 0));
        sparseArrayG10.put(i16, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 6, 8, 0, 0, 0));
    }

    private boolean changeLayout(ViewGroup viewGroup) {
        int level = getLevel();
        if (this.mCurrentLevel == level) {
            return true;
        }
        this.mCurrentLevel = level;
        onPreBuildViewTree(viewGroup);
        buildViewTree(viewGroup);
        viewGroup.requestLayout();
        applyLevel();
        return false;
    }

    private void detectView(View view, View view2, View view3, View view4, View view5, View view6) {
        boolean z4 = view != null && view.getVisibility() == 0;
        boolean z7 = view5 != null && view5.getVisibility() == 0;
        boolean z10 = view6 != null && view6.getVisibility() == 0;
        if (view2 != null) {
            this.mHasTitle = view2.getVisibility() == 0;
        }
        if (view3 != null) {
            this.mHasContent = view3.getVisibility() == 0;
        }
        if (view4 != null) {
            this.mHasWidget = view4.getVisibility() == 0;
        }
        if (z4 && (view instanceof ImageView)) {
            this.mBigIcon = k.q(this.mContext, (float) view.getWidth()) > 45;
        }
        if (this.mHasTitle && (view2 instanceof TextView)) {
            this.mTitleLineCount = ((TextView) view2).getLineCount();
        }
        if (z7) {
            this.mHead2Radio = view5 instanceof RadioButton;
        }
        if (this.mHasWidget && (view4 instanceof LinearLayout)) {
            View childAt = ((LinearLayout) view4).getChildAt(0);
            this.mWidgetIsText = childAt != null && childAt.getClass() == TextView.class;
        }
        if (z10 && (view6 instanceof LinearLayout)) {
            this.mHasSpinner = ((LinearLayout) view6).getChildAt(0) instanceof Spinner;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onAttachedToWindow$0(View view, View view2, View view3, View view4, View view5, View view6, ViewGroup viewGroup) {
        detectView(view, view2, view3, view4, view5, view6);
        return changeLayout(viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int selectLargeLayoutLevel() {
        boolean z4 = this.mHasTitle;
        boolean z7 = false;
        boolean z10 = z4 && this.mHasContent;
        boolean z11 = this.mWidgetIsText;
        boolean z12 = z11 && this.mTitleLineCount <= 1;
        boolean z13 = z11 && this.mTitleLineCount > 1;
        boolean z14 = this.mHasSpinner;
        boolean z15 = z14 && this.mTitleLineCount <= 1;
        if (z14 && this.mTitleLineCount > 1) {
            z7 = true;
        }
        if (!z10) {
            if (z4 && z12) {
                return 22001;
            }
            if (z4 && z13) {
                return 22002;
            }
            if (z15) {
                return 22001;
            }
            if (z7) {
                return 22002;
            }
            return LEVEL_LARGE_ONLY_ONE_TEXT;
        }
        boolean z16 = this.mHasWidget;
        if (z16 && z12) {
            return 21003;
        }
        if (z16 && z13) {
            return 21004;
        }
        if (this.mHead2Radio && this.mTitleLineCount <= 1) {
            return LEVEL_LARGE_RADIO_SINGLE_TITLE;
        }
        int i10 = this.mTitleLineCount;
        if (i10 <= 1 && this.mBigIcon) {
            return 21002;
        }
        if (z15) {
            return 21003;
        }
        if (z7) {
            return 21004;
        }
        return i10 <= 1 ? 21001 : 21002;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int selectNormalLayoutLevel() {
        boolean z4 = this.mHasTitle;
        if (!z4 || this.mHasContent) {
            return (z4 || !this.mHasContent) ? 10000 : 10002;
        }
        return 10001;
    }

    @Override // miuix.flexible.template.AbstractMarkTemplate
    public Oh.a createLevelSupplier() {
        return new FontLevelSupplier(this.mContext) { // from class: miuix.preference.flexible.PreferenceTemplate.1
            @Override // miuix.flexible.template.level.FontLevelSupplier, Oh.a
            public int getLevel() {
                return super.getLevel() == 1 ? PreferenceTemplate.this.selectNormalLayoutLevel() : PreferenceTemplate.this.selectLargeLayoutLevel();
            }
        };
    }

    @Override // miuix.flexible.template.AbstractMarkTemplate
    public HyperCellLayout.a getLayoutParams(View view) {
        HyperCellLayout.a childViewLayoutParamsSafe = getChildViewLayoutParamsSafe(view);
        int i10 = childViewLayoutParamsSafe.f25669h;
        int level = getLevel();
        HyperCellLayout.a aVar = level == 10001 ? NORMAL_TITLE_PARAMS.get(i10) : level == 10002 ? NORMAL_CONTENT_PARAMS.get(i10) : level == 10000 ? NORMAL_ALL_PARAMS.get(i10) : level == 22001 ? PARAMS_LARGE_SINGLE_TITLE_WIDGET_TEXT.get(i10) : level == 22002 ? PARAMS_LARGE_MULTI_TITLE_WIDGET_TEXT.get(i10) : level == LEVEL_LARGE_ONLY_ONE_TEXT ? PARAMS_LARGE_ONLY_ONE_TEXT_PARAMS.get(i10) : level == 21003 ? PARAMS_LARGE_ALL_WIDGET_TEXT_SINGLE.get(i10) : level == 21004 ? PARAMS_LARGE_ALL_WIDGET_TEXT_MULTI.get(i10) : level == 21001 ? PARAMS_LARGE_ALL_TITLE_SINGLE.get(i10) : level == 21002 ? PARAMS_LARGE_ALL_TITLE_MULTI.get(i10) : level == LEVEL_LARGE_RADIO_SINGLE_TITLE ? PARAMS_LARGE_RADIO_SINGLE_TITLE.get(i10) : null;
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
    public void onAttachedToWindow(final ViewGroup viewGroup) {
        super.onAttachedToWindow(viewGroup);
        final View viewFindViewByAreaId = findViewByAreaId(viewGroup, Mh.a.area_head);
        final View viewFindViewByAreaId2 = findViewByAreaId(viewGroup, Mh.a.area_title);
        final View viewFindViewByAreaId3 = findViewByAreaId(viewGroup, Mh.a.area_content);
        final View viewFindViewByAreaId4 = findViewByAreaId(viewGroup, Mh.a.area_end);
        final View viewFindViewByAreaId5 = findViewByAreaId(viewGroup, Mh.a.area_head2);
        final View viewFindViewByAreaId6 = findViewByAreaId(viewGroup, Mh.a.area_end2);
        this.mOnPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: miuix.preference.flexible.a
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return this.f26383a.lambda$onAttachedToWindow$0(viewFindViewByAreaId, viewFindViewByAreaId2, viewFindViewByAreaId3, viewFindViewByAreaId4, viewFindViewByAreaId5, viewFindViewByAreaId6, viewGroup);
            }
        };
        viewGroup.getViewTreeObserver().addOnPreDrawListener(this.mOnPreDrawListener);
    }

    @Override // miuix.flexible.template.AbstractMarkTemplate, miuix.flexible.template.b
    public void onDetachedFromWindow(ViewGroup viewGroup) {
        if (this.mOnPreDrawListener != null) {
            viewGroup.getViewTreeObserver().removeOnPreDrawListener(this.mOnPreDrawListener);
            this.mOnPreDrawListener = null;
        }
        super.onDetachedFromWindow(viewGroup);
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
}
