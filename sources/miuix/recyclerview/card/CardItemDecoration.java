package miuix.recyclerview.card;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import miuix.recyclerview.card.base.BaseDecoration;

/* JADX INFO: loaded from: classes6.dex */
public class CardItemDecoration extends BaseDecoration {
    public static boolean b(RecyclerView.LayoutManager layoutManager) {
        return layoutManager instanceof GridLayoutManager ? ((GridLayoutManager) layoutManager).getSpanCount() == 1 : layoutManager instanceof StaggeredGridLayoutManager ? ((StaggeredGridLayoutManager) layoutManager).getSpanCount() == 1 : layoutManager instanceof LinearLayoutManager;
    }

    public static Rect c(CardGroupAdapter cardGroupAdapter, int i10) {
        Rect rect = new Rect();
        if (i10 >= 0) {
            int i11 = cardGroupAdapter.f26403a.get(i10);
            if (i11 == 2) {
                rect.top = 0;
            } else if (i11 == 4) {
                rect.bottom = 0;
            } else if (i11 == 1 || i11 == 0) {
                rect.top = 0;
                rect.bottom = 0;
            }
        }
        return rect;
    }

    @Override // miuix.recyclerview.card.base.BaseDecoration
    public final void a(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, RecyclerView.Adapter adapter) {
        if (adapter instanceof CardGroupAdapter) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        if (b(recyclerView.getLayoutManager())) {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter instanceof CardGroupAdapter) {
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                Rect rectC = c((CardGroupAdapter) adapter, childAdapterPosition);
                if (childAdapterPosition == 0) {
                    rectC.top = 0;
                    rectC.bottom = 0;
                }
                if (ViewCompat.getLayoutDirection(recyclerView) == 1) {
                    rect.left = this.d;
                    rect.right = this.e;
                } else {
                    rect.right = this.d;
                    rect.left = this.e;
                }
                rect.top = rectC.top;
                rect.bottom = rectC.bottom;
            }
        }
    }
}
