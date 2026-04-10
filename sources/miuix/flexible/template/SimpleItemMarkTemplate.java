package miuix.flexible.template;

import A.C0644w3;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import miuix.flexible.view.HyperCellLayout;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleItemMarkTemplate extends AbstractMarkTemplate {
    private static final SparseArray<HyperCellLayout.a> LARGE_PARAMS;
    private static final SparseArray<HyperCellLayout.a> NORMAL_PARAMS;

    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f25660a;

        public a(View view) {
            this.f25660a = view;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View view2 = this.f25660a;
            if (view2 != null) {
                view2.performClick();
            }
        }
    }

    static {
        SparseArray<HyperCellLayout.a> sparseArray = new SparseArray<>();
        NORMAL_PARAMS = sparseArray;
        int i10 = Mh.a.area_head;
        sparseArray.put(i10, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 0, 0, 0, 10, 0));
        int i11 = Mh.a.area_content;
        SparseArray<HyperCellLayout.a> sparseArrayG = C0644w3.g(sparseArray, i11, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 0, 1));
        LARGE_PARAMS = sparseArrayG;
        sparseArrayG.put(i10, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 17, 0, 0, 0, 10, 0));
        sparseArrayG.put(i11, AbstractMarkTemplate.generateLayoutParams(1, 0.0f, 0.0f, 0, 1));
    }

    @Override // miuix.flexible.template.AbstractMarkTemplate
    public HyperCellLayout.a getLayoutParams(View view) {
        HyperCellLayout.a childViewLayoutParamsSafe = getChildViewLayoutParamsSafe(view);
        int i10 = childViewLayoutParamsSafe.f25669h;
        HyperCellLayout.a aVar = getLevel() == 1 ? NORMAL_PARAMS.get(i10) : LARGE_PARAMS.get(i10);
        return aVar == null ? childViewLayoutParamsSafe : aVar;
    }

    @Override // miuix.flexible.template.AbstractMarkTemplate, miuix.flexible.template.b
    public void onFinishInflate(ViewGroup viewGroup) {
        super.onFinishInflate(viewGroup);
        View viewFindViewByAreaId = findViewByAreaId(viewGroup, Mh.a.area_head);
        View viewFindViewByAreaId2 = findViewByAreaId(viewGroup, Mh.a.area_content);
        if (viewFindViewByAreaId2 == null || viewFindViewByAreaId2.hasOnClickListeners()) {
            return;
        }
        viewFindViewByAreaId2.setOnClickListener(new a(viewFindViewByAreaId));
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
