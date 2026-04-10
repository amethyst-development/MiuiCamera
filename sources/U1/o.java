package U1;

import A.X;
import android.annotation.SuppressLint;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p2.C3132a;
import r5.C3226a;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"RtlHardcoded"})
public class o implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FrameLayout f8763a;
    public FrameLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f8764c;
    public View d;
    public View e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f8765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f8766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f8767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f8768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public FrameLayout f8769j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f8770k = new ArrayList();

    public int a(SparseArray sparseArray) {
        C3132a c3132a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int dimensionPixelSize = this.f8763a.getResources().getDimensionPixelSize(R.dimen.d8e);
        linkedHashMap.put(1, null);
        linkedHashMap.put(0, null);
        linkedHashMap.put(3, null);
        linkedHashMap.put(2, null);
        linkedHashMap.put(6, null);
        linkedHashMap.put(4, null);
        linkedHashMap.put(7, null);
        linkedHashMap.put(8, null);
        linkedHashMap.put(5, null);
        ArrayList<View> arrayList = this.f8770k;
        if (arrayList.size() > 0) {
            for (View view : arrayList) {
                if (view.getTag() != null && (view.getTag() instanceof C3132a) && (c3132a = (C3132a) view.getTag()) != null) {
                    linkedHashMap.put(Integer.valueOf(c3132a.a()), view);
                }
            }
        }
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            View view2 = (View) sparseArray.valueAt(i10);
            C3132a c3132a2 = (C3132a) view2.getTag();
            if (c3132a2 != null) {
                linkedHashMap.put(Integer.valueOf(c3132a2.a()), view2);
            }
        }
        int i11 = 0;
        for (View view3 : linkedHashMap.values()) {
            if (view3 != null && view3.getVisibility() == 0) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.gravity = 83;
                layoutParams.bottomMargin = dimensionPixelSize * i11;
                layoutParams.leftMargin = 0;
                view3.setLayoutParams(layoutParams);
                i11++;
            }
        }
        return i11;
    }

    @Override // U1.g
    public final void initView(View view) {
        this.f8768i = view;
        this.f8769j = (FrameLayout) view.findViewById(R.id.panel_entrance_root);
        this.f8763a = (FrameLayout) view.findViewById(R.id.custom_panel_entrance_root);
        this.b = (FrameLayout) view.findViewById(R.id.dynamic_panel_entrance_root);
        View viewFindViewById = view.findViewById(R.id.popup_left_tip_image);
        this.f8764c = viewFindViewById;
        ArrayList arrayList = this.f8770k;
        arrayList.add(viewFindViewById);
        View viewFindViewById2 = view.findViewById(R.id.popup_left_tip_extra_image);
        this.d = viewFindViewById2;
        arrayList.add(viewFindViewById2);
        View viewFindViewById3 = view.findViewById(R.id.popup_center_tip_image);
        this.f8767h = viewFindViewById3;
        arrayList.add(viewFindViewById3);
        View viewFindViewById4 = view.findViewById(R.id.popup_right_tip_high_image);
        this.e = viewFindViewById4;
        arrayList.add(viewFindViewById4);
        View viewFindViewById5 = view.findViewById(R.id.popup_right_tip_image);
        this.f8765f = viewFindViewById5;
        arrayList.add(viewFindViewById5);
        View viewFindViewById6 = view.findViewById(R.id.popup_right_tip_extra_image);
        this.f8766g = viewFindViewById6;
        arrayList.add(viewFindViewById6);
    }

    @Override // U1.g
    public void updateLayout() {
        p2.c cVar;
        int i10;
        Log.d("PadModeBottomTipsLayout", "PadModeBottomTipsLayout update layout", new Object[0]);
        View view = this.f8768i;
        if (view == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (C3290b.e()) {
            if (C3294f.f28108n) {
                layoutParams.height = C3290b.p(1).height();
                C3290b.p(1).height();
                C3290b.p(5).height();
            } else {
                layoutParams.height = C3290b.p(1).width();
                C3290b.p(1).width();
                C3290b.p(5).width();
            }
            Context context = this.f8768i.getContext();
            kotlin.jvm.internal.l.f(context, "context");
            layoutParams.leftMargin = C3226a.e(context, R.dimen.bov);
            Context context2 = this.f8768i.getContext();
            kotlin.jvm.internal.l.f(context2, "context");
            layoutParams.bottomMargin = C3226a.c(context2, R.dimen.bou);
        } else if (C3290b.d()) {
            if (C3294f.f28108n) {
                layoutParams.height = C3290b.p(1).height();
                C3290b.p(0).height();
                C3290b.p(1).height();
            } else {
                layoutParams.height = C3290b.p(1).width();
                C3290b.p(0).width();
                C3290b.p(1).width();
            }
            layoutParams.leftMargin = C3290b.p(0).left;
        } else {
            if (C3294f.f28108n) {
                layoutParams.leftMargin = C3290b.p(4).left;
                layoutParams.bottomMargin = androidx.constraintlayout.core.a.d(0, C3294f.f28100f, 2);
            } else {
                layoutParams.leftMargin = C3290b.p(0).left;
                layoutParams.bottomMargin = this.f8768i.getResources().getDimensionPixelSize(R.dimen.bej) + androidx.constraintlayout.core.a.d(4, C3294f.f28100f, 2);
            }
            this.f8768i.getContext().getResources().getDimensionPixelSize(R.dimen.cco);
            layoutParams.leftMargin += C3294f.f28108n ? X.f(R.dimen.bp6) : (K2.j.b(1, C3290b.p(0).width(), 2) - Global.getApplication().getResources().getDimensionPixelSize(R.dimen.e16)) / 2;
        }
        int i11 = layoutParams.leftMargin;
        layoutParams.rightMargin = i11;
        layoutParams.gravity = 83;
        layoutParams.width = C3290b.p(3).width() - (i11 * 2);
        ((FrameLayout.LayoutParams) this.f8769j.getLayoutParams()).width = -1;
        this.f8769j.setPadding(0, 0, 0, 0);
        this.f8768i.setMinimumHeight(this.f8768i.getResources().getDimensionPixelSize(R.dimen.cd1) * 2);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f8763a.getLayoutParams();
        layoutParams2.gravity = 8388691;
        this.f8763a.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams3.gravity = 8388691;
        this.b.setLayoutParams(layoutParams3);
        SparseArray sparseArray = new SparseArray();
        SparseArray sparseArray2 = new SparseArray();
        for (int i12 = 0; i12 < this.f8763a.getChildCount(); i12++) {
            View childAt = this.f8763a.getChildAt(i12);
            if (childAt.getTag() != null && (i10 = (cVar = (p2.c) childAt.getTag()).e) != 2 && i10 != 6 && (childAt.getTag() instanceof p2.f)) {
                sparseArray.put(cVar.e, childAt);
            }
        }
        for (int i13 = 0; i13 < this.b.getChildCount(); i13++) {
            View childAt2 = this.b.getChildAt(i13);
            if (childAt2.getTag() != null) {
                C3132a c3132a = (C3132a) childAt2.getTag();
                if (childAt2.getTag() instanceof C3132a) {
                    sparseArray2.put(c3132a.e, childAt2);
                }
            }
        }
        int iA = a(sparseArray);
        ArrayList<View> arrayList = new ArrayList();
        int dimensionPixelSize = this.f8763a.getResources().getDimensionPixelSize(R.dimen.d8e);
        for (int i14 = 0; i14 < sparseArray2.size(); i14++) {
            View view2 = (View) sparseArray2.get(sparseArray2.keyAt(i14));
            if (view2 != null) {
                arrayList.add(view2);
            }
        }
        int i15 = iA - 1;
        for (View view3 : arrayList) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.gravity = 83;
            layoutParams4.leftMargin = 0;
            if (view3.getVisibility() != 0) {
                view3.setLayoutParams(layoutParams4);
            } else {
                i15++;
                layoutParams4.bottomMargin = dimensionPixelSize * i15;
                view3.setLayoutParams(layoutParams4);
            }
        }
    }
}
