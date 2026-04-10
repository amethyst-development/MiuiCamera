package miuix.flexible.template;

import A.C0644w3;
import A3.m2;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import miuix.flexible.view.HyperCellLayout;

/* JADX INFO: loaded from: classes6.dex */
public class TernaryLayoutTemplate extends AbstractMarkTemplate {
    public static final int LEVEL_NARROW = 1;
    public static final int LEVEL_REGULAR = 2;
    public static final int LEVEL_WIDE = 3;
    private static final SparseArray<HyperCellLayout.a> NARROW_PARAMS;
    private static final SparseArray<HyperCellLayout.a> REGULAR_PARAMS;
    public static final int UNDEFINED = -1;
    private static final SparseArray<HyperCellLayout.a> WIDE_PARAMS;
    private ViewGroup mContainer;
    private ViewTreeObserver.OnPreDrawListener mOnPreDrawListener;
    private int regularWidthThreshold = -1;
    private int wideWidthThreshold = -1;
    private int mCurrentLevel = -1;

    static {
        SparseArray<HyperCellLayout.a> sparseArray = new SparseArray<>();
        NARROW_PARAMS = sparseArray;
        int i10 = Mh.a.area_item1;
        sparseArray.put(i10, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 0));
        int i11 = Mh.a.area_item2;
        sparseArray.put(i11, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 1));
        int i12 = Mh.a.area_item3;
        SparseArray<HyperCellLayout.a> sparseArrayG = C0644w3.g(sparseArray, i12, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 2));
        REGULAR_PARAMS = sparseArrayG;
        sparseArrayG.put(i10, AbstractMarkTemplate.generateLayoutParams(1, 1.0f, 0.0f, 0, 0));
        sparseArrayG.put(i11, AbstractMarkTemplate.generateLayoutParams(2, 1.0f, 1.0f, 0, 1));
        SparseArray<HyperCellLayout.a> sparseArrayG2 = C0644w3.g(sparseArrayG, i12, AbstractMarkTemplate.generateLayoutParams(2, 1.0f, 0.0f, 0, 2));
        WIDE_PARAMS = sparseArrayG2;
        sparseArrayG2.put(i10, AbstractMarkTemplate.generateLayoutParams(1, 1.0f, 0.0f, 0, 0));
        sparseArrayG2.put(i11, AbstractMarkTemplate.generateLayoutParams(1, 1.0f, 0.0f, 0, 1));
        sparseArrayG2.put(i12, AbstractMarkTemplate.generateLayoutParams(1, 1.0f, 0.0f, 0, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$createLevelSupplier$1() {
        ViewGroup viewGroup = this.mContainer;
        int measuredWidth = viewGroup != null ? viewGroup.getMeasuredWidth() : 0;
        if (measuredWidth >= this.wideWidthThreshold) {
            return 3;
        }
        return measuredWidth >= this.regularWidthThreshold ? 2 : 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onAttachedToWindow$0(ViewGroup viewGroup) {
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

    @Override // miuix.flexible.template.AbstractMarkTemplate
    public Oh.a createLevelSupplier() {
        return new m2(this);
    }

    @Override // miuix.flexible.template.AbstractMarkTemplate
    public HyperCellLayout.a getLayoutParams(View view) {
        HyperCellLayout.a childViewLayoutParamsSafe = getChildViewLayoutParamsSafe(view);
        int i10 = childViewLayoutParamsSafe.f25669h;
        int level = getLevel();
        return level != 1 ? level != 2 ? level != 3 ? childViewLayoutParamsSafe : WIDE_PARAMS.get(i10) : REGULAR_PARAMS.get(i10) : NARROW_PARAMS.get(i10);
    }

    @Override // miuix.flexible.template.AbstractMarkTemplate, miuix.flexible.template.b
    public void onAttachedToWindow(final ViewGroup viewGroup) {
        super.onAttachedToWindow(viewGroup);
        this.mOnPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: miuix.flexible.template.d
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return this.f25663a.lambda$onAttachedToWindow$0(viewGroup);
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

    @Override // miuix.flexible.template.AbstractMarkTemplate, miuix.flexible.template.b
    public void onFinishInflate(ViewGroup viewGroup) {
        this.mContainer = viewGroup;
        super.onFinishInflate(viewGroup);
        if (this.regularWidthThreshold == -1) {
            this.regularWidthThreshold = dp2px(640.0f);
        }
        if (this.wideWidthThreshold == -1) {
            this.wideWidthThreshold = dp2px(960.0f);
        }
    }

    public void setThreshold(int i10, int i11) {
        this.regularWidthThreshold = i10;
        this.wideWidthThreshold = i11;
        ViewGroup viewGroup = this.mContainer;
        if (viewGroup != null) {
            viewGroup.requestLayout();
        }
    }
}
