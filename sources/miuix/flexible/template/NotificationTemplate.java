package miuix.flexible.template;

import A.C0644w3;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import miuix.flexible.view.HyperCellLayout;

/* JADX INFO: loaded from: classes6.dex */
public class NotificationTemplate extends AbstractMarkTemplate {
    private static final SparseArray<HyperCellLayout.a> LARGE_PARAMS;
    private static final SparseArray<HyperCellLayout.a> NORMAL_PARAMS;

    static {
        SparseArray<HyperCellLayout.a> sparseArray = new SparseArray<>();
        NORMAL_PARAMS = sparseArray;
        int i10 = Mh.a.area_head;
        HyperCellLayout.a aVarGenerateLayoutParams = AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 48, 0);
        aVarGenerateLayoutParams.a(0, 0, 16);
        sparseArray.put(i10, aVarGenerateLayoutParams);
        int i11 = Mh.a.view_auxiliary;
        sparseArray.put(i11, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 1.0f, 0, 1));
        int i12 = Mh.a.area_title;
        HyperCellLayout.a aVarGenerateLayoutParams2 = AbstractMarkTemplate.generateLayoutParams(3, 0.0f, 0.0f, 16, 2);
        aVarGenerateLayoutParams2.a(0, 0, 0);
        sparseArray.put(i12, aVarGenerateLayoutParams2);
        int i13 = Mh.a.area_title_comment;
        HyperCellLayout.a aVarGenerateLayoutParams3 = AbstractMarkTemplate.generateLayoutParams(3, 0.0f, 0.0f, 16, 3);
        aVarGenerateLayoutParams3.a(8, 0, 0);
        aVarGenerateLayoutParams3.f25667f = 1;
        sparseArray.put(i13, aVarGenerateLayoutParams3);
        int i14 = Mh.a.view_auxiliary2;
        sparseArray.put(i14, AbstractMarkTemplate.generateLayoutParams(3, 1.0f, 0.0f, 0, 4));
        int i15 = Mh.a.area_comment;
        HyperCellLayout.a aVarGenerateLayoutParams4 = AbstractMarkTemplate.generateLayoutParams(3, 0.0f, 0.0f, 16, 5);
        aVarGenerateLayoutParams4.a(8, 0, 0);
        aVarGenerateLayoutParams4.f25667f = 1;
        sparseArray.put(i15, aVarGenerateLayoutParams4);
        int i16 = Mh.a.area_content;
        HyperCellLayout.a aVarGenerateLayoutParams5 = AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 6);
        aVarGenerateLayoutParams5.a(0, 10, 0);
        sparseArray.put(i16, aVarGenerateLayoutParams5);
        int i17 = Mh.a.area_end;
        HyperCellLayout.a aVarGenerateLayoutParams6 = AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 7);
        aVarGenerateLayoutParams6.a(10, 0, 0);
        SparseArray<HyperCellLayout.a> sparseArrayG = C0644w3.g(sparseArray, i17, aVarGenerateLayoutParams6);
        LARGE_PARAMS = sparseArrayG;
        sparseArrayG.put(i11, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 1.0f, 0, 0));
        HyperCellLayout.a aVarGenerateLayoutParams7 = AbstractMarkTemplate.generateLayoutParams(3, 0.0f, 0.0f, 16, 1);
        aVarGenerateLayoutParams7.a(0, 0, 16);
        sparseArrayG.put(i10, aVarGenerateLayoutParams7);
        HyperCellLayout.a aVarGenerateLayoutParams8 = AbstractMarkTemplate.generateLayoutParams(3, 0.0f, 0.0f, 16, 2);
        aVarGenerateLayoutParams8.a(0, 0, 0);
        sparseArrayG.put(i12, aVarGenerateLayoutParams8);
        HyperCellLayout.a aVarGenerateLayoutParams9 = AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 16, 3);
        aVarGenerateLayoutParams9.a(0, 4, 0);
        aVarGenerateLayoutParams9.f25667f = 1;
        sparseArrayG.put(i13, aVarGenerateLayoutParams9);
        sparseArrayG.put(i14, AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 4));
        HyperCellLayout.a aVarGenerateLayoutParams10 = AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 5);
        aVarGenerateLayoutParams10.a(0, 10, 0);
        sparseArrayG.put(i16, aVarGenerateLayoutParams10);
        HyperCellLayout.a aVarGenerateLayoutParams11 = AbstractMarkTemplate.generateLayoutParams(2, 0.0f, 0.0f, 0, 6);
        aVarGenerateLayoutParams11.a(0, 4, 0);
        aVarGenerateLayoutParams11.f25667f = 1;
        sparseArrayG.put(i15, aVarGenerateLayoutParams11);
        HyperCellLayout.a aVarGenerateLayoutParams12 = AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 7);
        aVarGenerateLayoutParams12.a(10, 0, 0);
        sparseArrayG.put(i17, aVarGenerateLayoutParams12);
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
        AbstractMarkTemplate.addAuxiliaryView(viewGroup, this.mContext, Mh.a.view_auxiliary, -1, 0);
        AbstractMarkTemplate.addAuxiliaryView(viewGroup, this.mContext, Mh.a.view_auxiliary2, -1, 0);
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
