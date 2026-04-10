package miuix.recyclerview.card;

import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.miui.support.drawable.CardStateDrawable;
import yi.g;
import yi.i;
import zi.C3800b;
import zi.RunnableC3799a;

/* JADX INFO: loaded from: classes6.dex */
public abstract class CardGroupAdapter<VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {
    public RecyclerView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f26404c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f26405f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseIntArray f26403a = new SparseIntArray(64);
    public final boolean d = true;
    public final int e = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f26406g = new a();

    public class a extends RecyclerView.AdapterDataObserver {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onChanged() {
            super.onChanged();
            CardGroupAdapter.this.h();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i10, int i11) {
            super.onItemRangeChanged(i10, i11);
            CardGroupAdapter.this.h();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i10, int i11) {
            super.onItemRangeInserted(i10, i11);
            CardGroupAdapter cardGroupAdapter = CardGroupAdapter.this;
            cardGroupAdapter.h();
            int i12 = i10 > 0 ? i10 - 1 : 0;
            cardGroupAdapter.notifyItemRangeChanged(i12, ((i10 + i11) - i12) + 1);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i10, int i11, int i12) {
            super.onItemRangeMoved(i10, i11, i12);
            CardGroupAdapter.this.h();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i10, int i11) {
            super.onItemRangeRemoved(i10, i11);
            CardGroupAdapter cardGroupAdapter = CardGroupAdapter.this;
            cardGroupAdapter.h();
            int i12 = i10 > 0 ? i10 - 1 : 0;
            cardGroupAdapter.notifyItemRangeChanged(i12, ((i10 + i11) - i12) + 1);
        }
    }

    public CardGroupAdapter() {
        g();
    }

    public abstract int e();

    public final boolean f() {
        if (this.b.getItemDecorationCount() > 0) {
            RecyclerView.ItemDecoration itemDecorationAt = this.b.getItemDecorationAt(0);
            if (itemDecorationAt instanceof CardItemDecoration) {
                RecyclerView.LayoutManager layoutManager = this.b.getLayoutManager();
                ((CardItemDecoration) itemDecorationAt).getClass();
                return CardItemDecoration.b(layoutManager);
            }
        }
        return false;
    }

    public abstract void g();

    public final void h() {
        SparseIntArray sparseIntArray;
        int itemCount = getItemCount();
        int i10 = Integer.MIN_VALUE;
        int i11 = 0;
        while (true) {
            sparseIntArray = this.f26403a;
            if (i11 >= itemCount) {
                break;
            }
            int iE = e();
            if (iE != i10) {
                sparseIntArray.put(i11, 2);
                int i12 = i11 - 1;
                if (i12 >= 0) {
                    int i13 = sparseIntArray.get(i12);
                    if (i13 == 2) {
                        sparseIntArray.put(i12, 1);
                    } else if (i13 == 3) {
                        sparseIntArray.put(i12, 4);
                    }
                }
            } else {
                sparseIntArray.put(i11, 3);
            }
            if (iE == Integer.MIN_VALUE) {
                sparseIntArray.put(i11, 0);
            }
            i11++;
            i10 = iE;
        }
        int itemCount2 = getItemCount() - 1;
        int i14 = sparseIntArray.get(itemCount2);
        if (i14 == 2) {
            sparseIntArray.put(itemCount2, 1);
        } else if (i14 == 3) {
            sparseIntArray.put(itemCount2, 4);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.b = recyclerView;
        this.f26404c = recyclerView.getContext().getResources().getDimensionPixelSize(i.miuix_recyclerview_card_group_radius);
        registerAdapterDataObserver(this.f26406g);
        RecyclerView.ItemAnimator itemAnimator = this.b.getItemAnimator();
        if (itemAnimator != null) {
            this.f26405f = itemAnimator.getAddDuration();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull VH vh2, int i10) {
        SparseIntArray sparseIntArray = this.f26403a;
        int i11 = sparseIntArray.get(i10);
        float f10 = f() ? this.f26404c : 0.0f;
        boolean z4 = i10 == this.e;
        long j10 = this.f26405f;
        View view = vh2.itemView;
        if (z4) {
            RunnableC3799a runnableC3799a = new RunnableC3799a(i11, f10, view);
            if (j10 <= 0) {
                j10 = 100;
            }
            view.postDelayed(runnableC3799a, j10);
        } else {
            C3800b.a(i11, f10, view);
        }
        if (f()) {
            if (i10 != 0) {
                ViewGroup.LayoutParams layoutParams = vh2.itemView.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.topMargin = 0;
                    marginLayoutParams.bottomMargin = 0;
                    vh2.itemView.setLayoutParams(marginLayoutParams);
                }
            } else if (this.b.getItemDecorationCount() > 0) {
                RecyclerView.ItemDecoration itemDecorationAt = this.b.getItemDecorationAt(0);
                if (itemDecorationAt instanceof CardItemDecoration) {
                    ((CardItemDecoration) itemDecorationAt).getClass();
                    Rect rectC = CardItemDecoration.c(this, i10);
                    ViewGroup.LayoutParams layoutParams2 = vh2.itemView.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : layoutParams2 != null ? new ViewGroup.MarginLayoutParams(layoutParams2) : new ViewGroup.MarginLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    marginLayoutParams2.topMargin = rectC.top;
                    marginLayoutParams2.bottomMargin = rectC.bottom;
                    vh2.itemView.setLayoutParams(marginLayoutParams2);
                }
            }
        }
        if (this.d) {
            int i12 = Build.VERSION.SDK_INT;
            if (vh2.itemView.getForeground() == null) {
                TypedArray typedArrayObtainStyledAttributes = vh2.itemView.getContext().getTheme().obtainStyledAttributes(new int[]{g.cardGroupItemForegroundEffect});
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
                if (i12 <= 31 && (drawable instanceof CardStateDrawable)) {
                    int i13 = sparseIntArray.get(i10);
                    ((CardStateDrawable) drawable.mutate()).d(f() ? (int) this.f26404c : 0, i13 != 0 ? i13 : 3);
                }
                vh2.itemView.setForeground(drawable);
                typedArrayObtainStyledAttributes.recycle();
                return;
            }
            Drawable foreground = vh2.itemView.getForeground();
            int i14 = sparseIntArray.get(i10);
            if (i12 > 31 || !(foreground instanceof CardStateDrawable) || i14 == ((CardStateDrawable) foreground.mutate()).d) {
                return;
            }
            ((CardStateDrawable) foreground.mutate()).d(f() ? (int) this.f26404c : 0, i14 != 0 ? i14 : 3);
            vh2.itemView.setForeground(foreground);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        unregisterAdapterDataObserver(this.f26406g);
        this.b = null;
    }
}
