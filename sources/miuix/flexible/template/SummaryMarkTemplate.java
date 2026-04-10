package miuix.flexible.template;

import A.C0644w3;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import miuix.flexible.view.HyperCellLayout;

/* JADX INFO: loaded from: classes6.dex */
public class SummaryMarkTemplate extends AbstractMarkTemplate {
    private static final SparseArray<HyperCellLayout.a> LARGE_PARAMS;
    private static final SparseArray<HyperCellLayout.a> NORMAL_PARAMS;

    static {
        SparseArray<HyperCellLayout.a> sparseArray = new SparseArray<>();
        NORMAL_PARAMS = sparseArray;
        int i10 = Mh.a.area_title;
        sparseArray.put(i10, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 1.0f, 16, 0));
        int i11 = Mh.a.area_content;
        sparseArray.put(i11, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 1, 0, 10, 0, 0));
        int i12 = Mh.a.view_auxiliary;
        sparseArray.put(i12, AbstractMarkTemplate.generateLayoutParams(3, 0.0f, 0.0f, 0, 2));
        int i13 = Mh.a.area_comment;
        sparseArray.put(i13, AbstractMarkTemplate.generateLayoutParams(3, 0.0f, 1.0f, 17, 3, 0, 10, 0, 0));
        int i14 = Mh.a.area_status;
        sparseArray.put(i14, AbstractMarkTemplate.generateLayoutParams(3, 0.0f, 0.0f, 16, 4, 10, 10, 0, 0));
        int i15 = Mh.a.area_end;
        SparseArray<HyperCellLayout.a> sparseArrayG = C0644w3.g(sparseArray, i15, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 5, 10, 0, 0, 0));
        LARGE_PARAMS = sparseArrayG;
        sparseArrayG.put(i10, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 1.0f, 16, 0));
        sparseArrayG.put(i11, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 1, 0, 10, 0, 0));
        sparseArrayG.put(i12, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 2));
        sparseArrayG.put(i13, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 3, 0, 10, 0, 0));
        sparseArrayG.put(i14, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 4, 0, 10, 0, 0));
        sparseArrayG.put(i15, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 5, 10, 0, 0, 0));
    }

    @Override // miuix.flexible.template.AbstractMarkTemplate
    public HyperCellLayout.a getLayoutParams(View view) {
        HyperCellLayout.a childViewLayoutParamsSafe = getChildViewLayoutParamsSafe(view);
        int i10 = childViewLayoutParamsSafe.f25669h;
        HyperCellLayout.a aVar = getLevel() == 1 ? NORMAL_PARAMS.get(i10) : LARGE_PARAMS.get(i10);
        return aVar == null ? childViewLayoutParamsSafe : aVar;
    }

    @Override // miuix.flexible.template.AbstractMarkTemplate
    public void onAddAuxiliaryViews(ViewGroup viewGroup) {
        super.onAddAuxiliaryViews(viewGroup);
        AbstractMarkTemplate.addAuxiliaryView(viewGroup, this.mContext, Mh.a.view_auxiliary);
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
            setPriority(childViewLayoutParamsSafe, layoutParams);
        }
    }
}
