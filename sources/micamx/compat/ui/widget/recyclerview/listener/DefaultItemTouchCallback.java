package micamx.compat.ui.widget.recyclerview.listener;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import eh.InterfaceC2279c;
import eh.InterfaceC2283g;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.l;
import micamx.compat.ui.widget.recyclerview.CamXAdapter;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lmicamx/compat/ui/widget/recyclerview/listener/DefaultItemTouchCallback;", "Landroidx/recyclerview/widget/ItemTouchHelper$Callback;", "<init>", "()V", "uicompat_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class DefaultItemTouchCallback extends ItemTouchHelper.Callback {
    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        l.f(recyclerView, "recyclerView");
        l.f(viewHolder, "viewHolder");
        super.clearView(recyclerView, viewHolder);
        View viewFindViewWithTag = viewHolder.itemView.findViewWithTag("swipe");
        if (viewFindViewWithTag != null) {
            viewFindViewWithTag.setTranslationX(0.0f);
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        int iA;
        l.f(recyclerView, "recyclerView");
        l.f(viewHolder, "viewHolder");
        if (viewHolder instanceof CamXAdapter.BaseViewHolder) {
            Object obj = ((CamXAdapter.BaseViewHolder) viewHolder).f24238a;
            if (obj == null) {
                l.n("_data");
                throw null;
            }
            int iA2 = obj instanceof InterfaceC2279c ? ((InterfaceC2279c) obj).a() : 0;
            iA = obj instanceof InterfaceC2283g ? ((InterfaceC2283g) obj).a() : 0;
            i = iA2;
        } else {
            iA = 0;
        }
        return ItemTouchHelper.Callback.makeMovementFlags(i, iA);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final float getSwipeThreshold(RecyclerView.ViewHolder viewHolder) {
        l.f(viewHolder, "viewHolder");
        return 1.0f;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onChildDraw(Canvas c6, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f10, float f11, int i10, boolean z4) {
        l.f(c6, "c");
        l.f(recyclerView, "recyclerView");
        l.f(viewHolder, "viewHolder");
        if (i10 != 1) {
            super.onChildDraw(c6, recyclerView, viewHolder, f10, f11, i10, z4);
            return;
        }
        View viewFindViewWithTag = viewHolder.itemView.findViewWithTag("swipe");
        if (viewFindViewWithTag != null) {
            viewFindViewWithTag.setTranslationX(f10);
        } else {
            super.onChildDraw(c6, recyclerView, viewHolder, f10, f11, i10, z4);
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder source, RecyclerView.ViewHolder target) {
        l.f(recyclerView, "recyclerView");
        l.f(source, "source");
        l.f(target, "target");
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if ((adapter instanceof CamXAdapter ? (CamXAdapter) adapter : null) == null) {
            throw new NullPointerException("RecyclerView without BindingAdapter");
        }
        recyclerView.getChildLayoutPosition(source.itemView);
        recyclerView.getChildLayoutPosition(target.itemView);
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i10) {
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i10) {
        int layoutPosition;
        l.f(viewHolder, "viewHolder");
        RecyclerView.Adapter<? extends RecyclerView.ViewHolder> bindingAdapter = viewHolder.getBindingAdapter();
        CamXAdapter camXAdapter = bindingAdapter instanceof CamXAdapter ? (CamXAdapter) bindingAdapter : null;
        if (camXAdapter != null && (layoutPosition = viewHolder.getLayoutPosition()) < camXAdapter.f24234j.size()) {
            Integer numValueOf = Integer.valueOf(layoutPosition);
            if (camXAdapter.f24234j.size() != 0) {
                ArrayList arrayList = camXAdapter.f24234j;
                if (arrayList.contains(numValueOf)) {
                    int iIndexOf = arrayList.indexOf(numValueOf);
                    l.d(arrayList, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any?>");
                    H.a(arrayList).remove(numValueOf);
                    camXAdapter.notifyItemRemoved(iIndexOf);
                }
            }
        }
    }
}
