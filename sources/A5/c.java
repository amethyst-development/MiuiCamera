package A5;

import C5.c;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ti.b f853c;
    public final ArrayList d;
    public c.a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B5.b f854f;

    public c(Ti.b bVar, ArrayList arrayList) {
        super(0);
        this.e = c.a.f1663a;
        this.f854f = new B5.b();
        this.f853c = bVar;
        this.d = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    @Override // A5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(C5.a aVar) {
        View view;
        View childAt;
        B5.b bVar = this.f854f;
        Integer num = bVar.f1076a;
        if (num == null || (view = bVar.b) == null) {
            Log.w("c", "onStateTouchScroll ignore, currentItem not available");
            return;
        }
        ArrayList arrayList = this.d;
        int iE = (num == null || view == null) ? 0 : ((B5.a) arrayList.get(num.intValue())).e(bVar.b);
        int iOrdinal = this.e.ordinal();
        Integer numValueOf = null;
        if (iOrdinal == 0) {
            Integer num2 = bVar.f1076a;
            int iIntValue = (num2 != null ? num2.intValue() : 0) - 1;
            if (iIntValue >= 0) {
                C5.b bVar2 = (C5.b) aVar;
                int iIndexOfChild = ((RecyclerView) bVar2.b).indexOfChild(bVar.b);
                if (iIndexOfChild > 0) {
                    View childAt2 = ((LinearLayoutManager) bVar2.f1660a).getChildAt(iIndexOfChild - 1);
                    ((B5.a) arrayList.get(iIntValue)).e(childAt2);
                    numValueOf = Integer.valueOf(iIntValue);
                    childAt = childAt2;
                }
            }
        } else if (iOrdinal == 1) {
            Integer num3 = bVar.f1076a;
            int iIntValue2 = (num3 != null ? num3.intValue() : 0) + 1;
            if (iIntValue2 < arrayList.size()) {
                C5.b bVar3 = (C5.b) aVar;
                int iIndexOfChild2 = ((RecyclerView) bVar3.b).indexOfChild(bVar.b);
                if (iIndexOfChild2 >= 0) {
                    childAt = ((LinearLayoutManager) bVar3.f1660a).getChildAt(iIndexOfChild2 + 1);
                    if (childAt != null) {
                        ((B5.a) arrayList.get(iIntValue2)).e(childAt);
                        numValueOf = Integer.valueOf(iIntValue2);
                    } else {
                        childAt = null;
                    }
                }
            }
        }
        if (iE > 70 || numValueOf == null || childAt == null) {
            return;
        }
        int iIntValue3 = numValueOf.intValue();
        bVar.a(iIntValue3, childAt);
        B5.a aVar2 = (B5.a) arrayList.get(iIntValue3);
        this.f853c.getClass();
        aVar2.c(iIntValue3, childAt);
    }

    public final void g(C5.a aVar, int i10, int i11) {
        B5.b bVar;
        int iOrdinal = this.e.ordinal();
        if (iOrdinal == 0) {
            if (i11 >= 0) {
                i10 = i11;
            }
            bVar = new B5.b();
            C5.b bVar2 = (C5.b) aVar;
            bVar.a(i10, ((LinearLayoutManager) bVar2.f1660a).getChildAt(((RecyclerView) bVar2.b).getChildCount() - 1));
        } else {
            if (iOrdinal != 1) {
                throw new RuntimeException("not handled mScrollDirection " + this.e);
            }
            bVar = new B5.b();
            bVar.a(i10, ((LinearLayoutManager) ((C5.b) aVar).f1660a).getChildAt(0));
        }
        ArrayList arrayList = this.d;
        Integer num = bVar.f1076a;
        int iE = (num == null || bVar.b == null) ? 0 : ((B5.a) arrayList.get(num.intValue())).e(bVar.b);
        int iOrdinal2 = this.e.ordinal();
        B5.b bVar3 = this.f854f;
        if (iOrdinal2 == 0) {
            C5.b bVar4 = (C5.b) aVar;
            int iFindLastVisibleItemPosition = ((LinearLayoutManager) bVar4.f1660a).findLastVisibleItemPosition();
            for (int iIndexOfChild = ((RecyclerView) bVar4.b).indexOfChild(bVar.b); iIndexOfChild >= 0; iIndexOfChild--) {
                B5.a aVar2 = (B5.a) arrayList.get(iFindLastVisibleItemPosition);
                View childAt = ((LinearLayoutManager) bVar4.f1660a).getChildAt(iIndexOfChild);
                int iE2 = aVar2.e(childAt);
                if (iE2 > iE) {
                    bVar.a(iFindLastVisibleItemPosition, childAt);
                    iE = iE2;
                }
                bVar.f1077c = bVar3.b != bVar.b;
                iFindLastVisibleItemPosition--;
            }
        } else {
            if (iOrdinal2 != 1) {
                throw new RuntimeException("not handled mScrollDirection " + this.e);
            }
            C5.b bVar5 = (C5.b) aVar;
            int iFindFirstVisibleItemPosition = ((LinearLayoutManager) bVar5.f1660a).findFirstVisibleItemPosition();
            View view = bVar.b;
            RecyclerView recyclerView = (RecyclerView) bVar5.b;
            for (int iIndexOfChild2 = recyclerView.indexOfChild(view); iIndexOfChild2 < recyclerView.getChildCount(); iIndexOfChild2++) {
                B5.a aVar3 = (B5.a) arrayList.get(iFindFirstVisibleItemPosition);
                View childAt2 = ((LinearLayoutManager) bVar5.f1660a).getChildAt(iIndexOfChild2);
                int iE3 = aVar3.e(childAt2);
                if (iE3 > iE) {
                    bVar.a(iFindFirstVisibleItemPosition, childAt2);
                    iE = iE3;
                }
                iFindFirstVisibleItemPosition++;
            }
            bVar.f1077c = bVar3.b != bVar.b;
        }
        if (bVar.f1077c) {
            Integer num2 = bVar.f1076a;
            int iIntValue = num2 != null ? num2.intValue() : 0;
            View view2 = bVar.b;
            bVar3.a(iIntValue, view2);
            B5.a aVar4 = (B5.a) arrayList.get(iIntValue);
            this.f853c.getClass();
            aVar4.c(iIntValue, view2);
        }
    }
}
