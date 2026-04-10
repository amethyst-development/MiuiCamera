package micamx.compat.ui.widget.recyclerview.divider;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import dh.EnumC2248a;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lmicamx/compat/ui/widget/recyclerview/divider/DefaultDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "uicompat_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DefaultDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EnumC2248a f24242a;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int childAdapterPosition;
        EnumC2248a enumC2248a;
        int iCeil;
        l.f(outRect, "outRect");
        l.f(view, "view");
        l.f(parent, "parent");
        l.f(state, "state");
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        if (layoutManager == null || (childAdapterPosition = parent.getChildAdapterPosition(view)) == -1) {
            return;
        }
        boolean z4 = layoutManager instanceof LinearLayoutManager;
        boolean reverseLayout = z4 ? ((LinearLayoutManager) layoutManager).getReverseLayout() : layoutManager instanceof StaggeredGridLayoutManager ? ((StaggeredGridLayoutManager) layoutManager).getReverseLayout() : false;
        int i10 = childAdapterPosition + 1;
        int itemCount = layoutManager.getItemCount();
        boolean z7 = layoutManager instanceof StaggeredGridLayoutManager;
        if (z7) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            staggeredGridLayoutManager.getSpanCount();
            View viewFindViewByPosition = layoutManager.findViewByPosition(childAdapterPosition);
            if (viewFindViewByPosition != null) {
                ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
                l.d(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
                ((StaggeredGridLayoutManager.LayoutParams) layoutParams).getSpanIndex();
                staggeredGridLayoutManager.getOrientation();
            }
        } else if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
            int spanCount = gridLayoutManager.getSpanCount();
            spanSizeLookup.getSpanGroupIndex(childAdapterPosition, spanCount);
            spanSizeLookup.getSpanGroupIndex(itemCount - 1, spanCount);
            spanSizeLookup.getSpanIndex(childAdapterPosition, spanCount);
            spanSizeLookup.getSpanSize(childAdapterPosition);
            if (gridLayoutManager.getOrientation() == 1) {
                if (!reverseLayout && i10 <= spanCount) {
                    spanSizeLookup.getSpanGroupIndex(childAdapterPosition - 1, spanCount);
                }
                if (reverseLayout && i10 <= spanCount) {
                    spanSizeLookup.getSpanGroupIndex(childAdapterPosition - 1, spanCount);
                }
            }
        } else if (z4) {
            ((LinearLayoutManager) layoutManager).getOrientation();
        }
        boolean z10 = layoutManager instanceof GridLayoutManager;
        EnumC2248a enumC2248a2 = EnumC2248a.f21544c;
        EnumC2248a enumC2248a3 = EnumC2248a.f21543a;
        EnumC2248a enumC2248a4 = EnumC2248a.b;
        if (!z10 && z4) {
            this.f24242a = ((LinearLayoutManager) layoutManager).getOrientation() == 1 ? enumC2248a4 : enumC2248a3;
        } else if (z7) {
            this.f24242a = enumC2248a2;
        }
        if (this.f24242a != enumC2248a2 && ((!z10 || ((GridLayoutManager) layoutManager).getOrientation() != 0 || this.f24242a != enumC2248a4) && (!z10 || ((GridLayoutManager) layoutManager).getOrientation() != 1 || this.f24242a != enumC2248a3))) {
            EnumC2248a enumC2248a5 = this.f24242a;
            if (enumC2248a5 == enumC2248a4) {
                outRect.set(0, 0, 0, 0);
                return;
            } else {
                if (enumC2248a5 == enumC2248a3) {
                    outRect.set(0, 0, 0, 0);
                    return;
                }
                return;
            }
        }
        int orientation = z10 ? ((GridLayoutManager) layoutManager).getOrientation() : z7 ? ((StaggeredGridLayoutManager) layoutManager).getOrientation() : 1;
        int spanCount2 = z10 ? ((GridLayoutManager) layoutManager).getSpanCount() : z7 ? ((StaggeredGridLayoutManager) layoutManager).getSpanCount() : 1;
        if (z10) {
            iCeil = ((GridLayoutManager) layoutManager).getSpanSizeLookup().getSpanGroupIndex(state.getItemCount() - 1, spanCount2) + 1;
            enumC2248a = enumC2248a3;
        } else if (z7) {
            enumC2248a = enumC2248a3;
            iCeil = (int) Math.ceil(state.getItemCount() / spanCount2);
        } else {
            enumC2248a = enumC2248a3;
            iCeil = 1;
        }
        if (z10) {
            ((GridLayoutManager) layoutManager).getSpanSizeLookup().getSpanIndex(childAdapterPosition, spanCount2);
        } else if (z7) {
            View viewFindViewByPosition2 = layoutManager.findViewByPosition(childAdapterPosition);
            if (viewFindViewByPosition2 == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = viewFindViewByPosition2.getLayoutParams();
            l.d(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams2).getSpanIndex();
        }
        if (z10) {
            ((GridLayoutManager) layoutManager).getSpanSizeLookup().getSpanGroupIndex(childAdapterPosition, spanCount2);
        } else if (z7) {
            Math.ceil(i10 / spanCount2);
        }
        if (z10) {
            ((GridLayoutManager) layoutManager).getSpanSizeLookup().getSpanSize(childAdapterPosition);
        }
        int i11 = 0 / spanCount2;
        int i12 = 0 - i11;
        int i13 = z7 ? 0 : reverseLayout ? 0 - (0 / iCeil) : 0 / iCeil;
        int i14 = z7 ? 0 : reverseLayout ? 0 / iCeil : 0 - (0 / iCeil);
        EnumC2248a enumC2248a6 = this.f24242a;
        if (enumC2248a6 == enumC2248a) {
            outRect.set(i11, 0, i12, 0);
            return;
        }
        if (enumC2248a6 == enumC2248a4) {
            outRect.set(0, i11, 0, i12);
        } else if (orientation == 1) {
            outRect.set(i11, i13, i12, i14);
        } else if (orientation == 0) {
            outRect.set(i13, i11, i14, i12);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas canvas, RecyclerView parent, RecyclerView.State state) {
        l.f(canvas, "canvas");
        l.f(parent, "parent");
        l.f(state, "state");
        parent.getLayoutManager();
    }
}
