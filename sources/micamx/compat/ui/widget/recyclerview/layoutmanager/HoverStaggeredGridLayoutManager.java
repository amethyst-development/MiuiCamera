package micamx.compat.ui.widget.recyclerview.layoutmanager;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import fh.c;
import java.util.ArrayList;
import micamx.compat.ui.widget.recyclerview.CamXAdapter;

/* JADX INFO: loaded from: classes6.dex */
public class HoverStaggeredGridLayoutManager extends StaggeredGridLayoutManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CamXAdapter f24260a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f24261c;
    public View d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f24263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f24264h;

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Parcelable f24265a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f24266c;

        public class a implements Parcelable.Creator<SavedState> {
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState();
                savedState.f24265a = parcel.readParcelable(SavedState.class.getClassLoader());
                savedState.b = parcel.readInt();
                savedState.f24266c = parcel.readInt();
                return savedState;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            parcel.writeParcelable(this.f24265a, i10);
            parcel.writeInt(this.b);
            parcel.writeInt(this.f24266c);
        }
    }

    public class a extends RecyclerView.AdapterDataObserver {
        public a() {
        }

        public final void a(int i10) {
            HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager = HoverStaggeredGridLayoutManager.this;
            Integer num = (Integer) hoverStaggeredGridLayoutManager.b.remove(i10);
            int iA = HoverStaggeredGridLayoutManager.a(hoverStaggeredGridLayoutManager, num.intValue());
            if (iA != -1) {
                hoverStaggeredGridLayoutManager.b.add(iA, num);
            } else {
                hoverStaggeredGridLayoutManager.b.add(num);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onChanged() {
            HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager = HoverStaggeredGridLayoutManager.this;
            hoverStaggeredGridLayoutManager.b.clear();
            int itemCount = hoverStaggeredGridLayoutManager.f24260a.getItemCount();
            for (int i10 = 0; i10 < itemCount; i10++) {
                if (hoverStaggeredGridLayoutManager.f24260a.g(i10)) {
                    hoverStaggeredGridLayoutManager.b.add(Integer.valueOf(i10));
                }
            }
            if (hoverStaggeredGridLayoutManager.d == null || hoverStaggeredGridLayoutManager.b.contains(Integer.valueOf(hoverStaggeredGridLayoutManager.e))) {
                return;
            }
            hoverStaggeredGridLayoutManager.g(null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i10, int i11) {
            HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager = HoverStaggeredGridLayoutManager.this;
            int size = hoverStaggeredGridLayoutManager.b.size();
            if (size > 0) {
                for (int iA = HoverStaggeredGridLayoutManager.a(hoverStaggeredGridLayoutManager, i10); iA != -1 && iA < size; iA++) {
                    ArrayList arrayList = hoverStaggeredGridLayoutManager.b;
                    arrayList.set(iA, Integer.valueOf(((Integer) arrayList.get(iA)).intValue() + i11));
                }
            }
            for (int i12 = i10; i12 < i10 + i11; i12++) {
                if (hoverStaggeredGridLayoutManager.f24260a.g(i12)) {
                    int iA2 = HoverStaggeredGridLayoutManager.a(hoverStaggeredGridLayoutManager, i12);
                    if (iA2 != -1) {
                        hoverStaggeredGridLayoutManager.b.add(iA2, Integer.valueOf(i12));
                    } else {
                        hoverStaggeredGridLayoutManager.b.add(Integer.valueOf(i12));
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i10, int i11, int i12) {
            HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager = HoverStaggeredGridLayoutManager.this;
            int size = hoverStaggeredGridLayoutManager.b.size();
            if (size > 0) {
                if (i10 < i11) {
                    for (int iA = HoverStaggeredGridLayoutManager.a(hoverStaggeredGridLayoutManager, i10); iA != -1 && iA < size; iA++) {
                        int iIntValue = ((Integer) hoverStaggeredGridLayoutManager.b.get(iA)).intValue();
                        if (iIntValue >= i10 && iIntValue < i10 + i12) {
                            hoverStaggeredGridLayoutManager.b.set(iA, Integer.valueOf(iIntValue - (i11 - i10)));
                            a(iA);
                        } else {
                            if (iIntValue < i10 + i12 || iIntValue > i11) {
                                return;
                            }
                            hoverStaggeredGridLayoutManager.b.set(iA, Integer.valueOf(iIntValue - i12));
                            a(iA);
                        }
                    }
                    return;
                }
                for (int iA2 = HoverStaggeredGridLayoutManager.a(hoverStaggeredGridLayoutManager, i11); iA2 != -1 && iA2 < size; iA2++) {
                    int iIntValue2 = ((Integer) hoverStaggeredGridLayoutManager.b.get(iA2)).intValue();
                    if (iIntValue2 >= i10 && iIntValue2 < i10 + i12) {
                        hoverStaggeredGridLayoutManager.b.set(iA2, Integer.valueOf((i11 - i10) + iIntValue2));
                        a(iA2);
                    } else {
                        if (iIntValue2 < i11 || iIntValue2 > i10) {
                            return;
                        }
                        hoverStaggeredGridLayoutManager.b.set(iA2, Integer.valueOf(iIntValue2 + i12));
                        a(iA2);
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i10, int i11) {
            HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager = HoverStaggeredGridLayoutManager.this;
            int size = hoverStaggeredGridLayoutManager.b.size();
            if (size > 0) {
                int i12 = i10 + i11;
                for (int i13 = i12 - 1; i13 >= i10; i13--) {
                    int iD = hoverStaggeredGridLayoutManager.d(i13);
                    if (iD != -1) {
                        hoverStaggeredGridLayoutManager.b.remove(iD);
                        size--;
                    }
                }
                if (hoverStaggeredGridLayoutManager.d != null && !hoverStaggeredGridLayoutManager.b.contains(Integer.valueOf(hoverStaggeredGridLayoutManager.e))) {
                    hoverStaggeredGridLayoutManager.g(null);
                }
                for (int iA = HoverStaggeredGridLayoutManager.a(hoverStaggeredGridLayoutManager, i12); iA != -1 && iA < size; iA++) {
                    ArrayList arrayList = hoverStaggeredGridLayoutManager.b;
                    arrayList.set(iA, Integer.valueOf(((Integer) arrayList.get(iA)).intValue() - i11));
                }
            }
        }
    }

    public HoverStaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.b = new ArrayList(0);
        this.f24261c = new a();
        this.e = -1;
        this.f24262f = -1;
        this.f24263g = 0;
        this.f24264h = true;
    }

    public static int a(HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager, int i10) {
        ArrayList arrayList = hoverStaggeredGridLayoutManager.b;
        int size = arrayList.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) / 2;
            if (i12 > 0) {
                int i13 = i12 - 1;
                if (((Integer) arrayList.get(i13)).intValue() >= i10) {
                    size = i13;
                }
            }
            if (((Integer) arrayList.get(i12)).intValue() >= i10) {
                return i12;
            }
            i11 = i12 + 1;
        }
        return -1;
    }

    public final void b() {
        View view = this.d;
        if (view != null) {
            attachView(view);
        }
    }

    public final void c() {
        View view = this.d;
        if (view != null) {
            detachView(view);
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return super.canScrollHorizontally() && this.f24264h;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return super.canScrollVertically() && this.f24264h;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollExtent(RecyclerView.State state) {
        c();
        int iComputeHorizontalScrollExtent = super.computeHorizontalScrollExtent(state);
        b();
        return iComputeHorizontalScrollExtent;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollOffset(RecyclerView.State state) {
        c();
        int iComputeHorizontalScrollOffset = super.computeHorizontalScrollOffset(state);
        b();
        return iComputeHorizontalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollRange(RecyclerView.State state) {
        c();
        int iComputeHorizontalScrollRange = super.computeHorizontalScrollRange(state);
        b();
        return iComputeHorizontalScrollRange;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public final PointF computeScrollVectorForPosition(int i10) {
        c();
        PointF pointFComputeScrollVectorForPosition = super.computeScrollVectorForPosition(i10);
        b();
        return pointFComputeScrollVectorForPosition;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollExtent(RecyclerView.State state) {
        c();
        int iComputeVerticalScrollExtent = super.computeVerticalScrollExtent(state);
        b();
        return iComputeVerticalScrollExtent;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollOffset(RecyclerView.State state) {
        c();
        int iComputeVerticalScrollOffset = super.computeVerticalScrollOffset(state);
        b();
        return iComputeVerticalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollRange(RecyclerView.State state) {
        c();
        int iComputeVerticalScrollRange = super.computeVerticalScrollRange(state);
        b();
        return iComputeVerticalScrollRange;
    }

    public final int d(int i10) {
        ArrayList arrayList = this.b;
        int size = arrayList.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) / 2;
            if (((Integer) arrayList.get(i12)).intValue() > i10) {
                size = i12 - 1;
            } else {
                if (((Integer) arrayList.get(i12)).intValue() >= i10) {
                    return i12;
                }
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    public final int e(int i10) {
        ArrayList arrayList = this.b;
        int size = arrayList.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) / 2;
            if (((Integer) arrayList.get(i12)).intValue() <= i10) {
                if (i12 < arrayList.size() - 1) {
                    i11 = i12 + 1;
                    if (((Integer) arrayList.get(i11)).intValue() <= i10) {
                    }
                }
                return i12;
            }
            size = i12 - 1;
        }
        return -1;
    }

    public final void f(View view) {
        measureChildWithMargins(view, 0, 0);
        if (getOrientation() == 1) {
            view.layout(getPaddingLeft(), 0, getWidth() - getPaddingRight(), view.getMeasuredHeight());
        } else {
            view.layout(0, getPaddingTop(), view.getMeasuredWidth(), getHeight() - getPaddingBottom());
        }
    }

    public final void g(@Nullable RecyclerView.Recycler recycler) {
        View view = this.d;
        this.d = null;
        this.e = -1;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        this.f24260a.getClass();
        stopIgnoringView(view);
        removeView(view);
        if (recycler != null) {
            recycler.recycleView(view);
        }
    }

    public final void h(RecyclerView.Adapter adapter) {
        CamXAdapter camXAdapter = this.f24260a;
        a aVar = this.f24261c;
        if (camXAdapter != null) {
            camXAdapter.unregisterAdapterDataObserver(aVar);
        }
        if (!(adapter instanceof CamXAdapter)) {
            this.f24260a = null;
            this.b.clear();
        } else {
            CamXAdapter camXAdapter2 = (CamXAdapter) adapter;
            this.f24260a = camXAdapter2;
            camXAdapter2.registerAdapterDataObserver(aVar);
            aVar.onChanged();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(RecyclerView.Recycler recycler, boolean z4) {
        View view;
        float height;
        View childAt;
        int viewAdapterPosition;
        float width;
        View childAt2;
        RecyclerView.LayoutParams layoutParams;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int childCount = getChildCount();
        if (size > 0 && childCount > 0) {
            int i10 = 0;
            while (true) {
                view = null;
                if (i10 >= childCount) {
                    childAt = null;
                    viewAdapterPosition = -1;
                    i10 = -1;
                    break;
                }
                childAt = getChildAt(i10);
                layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                if (!layoutParams.isItemRemoved() && !layoutParams.isViewInvalid()) {
                    if (getOrientation() == 1) {
                        if (getReverseLayout()) {
                            if (childAt.getTranslationY() + childAt.getTop() <= getHeight() + 0.0f) {
                                break;
                            }
                        } else if (childAt.getBottom() - childAt.getTranslationY() >= 0.0f) {
                            break;
                        }
                    } else if (getReverseLayout()) {
                        if (childAt.getTranslationX() + childAt.getLeft() <= getWidth() + 0.0f) {
                            break;
                        }
                    } else if (childAt.getRight() - childAt.getTranslationX() >= 0.0f) {
                        break;
                    }
                }
                i10++;
            }
            viewAdapterPosition = layoutParams.getViewAdapterPosition();
            if (childAt != null && viewAdapterPosition != -1) {
                int iE = e(viewAdapterPosition);
                int iIntValue = iE != -1 ? ((Integer) arrayList.get(iE)).intValue() : -1;
                int i11 = iE + 1;
                int iIntValue2 = size > i11 ? ((Integer) arrayList.get(i11)).intValue() : -1;
                if (iIntValue != -1) {
                    if (iIntValue != viewAdapterPosition) {
                        if (iIntValue2 != iIntValue + 1) {
                            View view2 = this.d;
                            if (view2 != null && getItemViewType(view2) != this.f24260a.getItemViewType(iIntValue)) {
                                g(recycler);
                            }
                            if (this.d == null) {
                                View viewForPosition = recycler.getViewForPosition(iIntValue);
                                this.f24260a.getClass();
                                addView(viewForPosition);
                                f(viewForPosition);
                                ignoreView(viewForPosition);
                                this.d = viewForPosition;
                                this.e = iIntValue;
                            }
                            if (z4 || getPosition(this.d) != iIntValue) {
                                recycler.bindViewToPosition(this.d, iIntValue);
                                this.e = iIntValue;
                                f(this.d);
                                if (this.f24262f != -1) {
                                    ViewTreeObserver viewTreeObserver = this.d.getViewTreeObserver();
                                    viewTreeObserver.addOnGlobalLayoutListener(new c(this, viewTreeObserver));
                                }
                            }
                            if (iIntValue2 != -1 && (childAt2 = getChildAt((iIntValue2 - viewAdapterPosition) + i10)) != this.d) {
                                view = childAt2;
                            }
                            View view3 = this.d;
                            if (getOrientation() != 1) {
                                width = getReverseLayout() ? (getWidth() - view3.getWidth()) + 0.0f : 0.0f;
                                if (view != null) {
                                    width = getReverseLayout() ? Math.max(view.getRight(), width) : Math.min(view.getLeft() - view3.getWidth(), width);
                                }
                            } else {
                                width = 0.0f;
                            }
                            view3.setTranslationX(width);
                            View view4 = this.d;
                            if (getOrientation() == 1) {
                                height = getReverseLayout() ? 0.0f + (getHeight() - view4.getHeight()) : 0.0f;
                                if (view != null) {
                                    height = getReverseLayout() ? Math.max(view.getBottom(), height) : Math.min(view.getTop() - view4.getHeight(), height);
                                }
                            }
                            view4.setTranslationY(height);
                            return;
                        }
                    } else if (getOrientation() == 1) {
                        if (getReverseLayout()) {
                            if (childAt.getBottom() - childAt.getTranslationY() > getHeight() + 0.0f) {
                            }
                        } else if (childAt.getTranslationY() + childAt.getTop() < 0.0f) {
                        }
                    } else if (getReverseLayout()) {
                        if (childAt.getRight() - childAt.getTranslationX() > getWidth() + 0.0f) {
                        }
                    } else if (childAt.getTranslationX() + childAt.getLeft() < 0.0f) {
                    }
                }
            }
        }
        if (this.d != null) {
            g(recycler);
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        super.onAdapterChanged(adapter, adapter2);
        h(adapter2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        h(recyclerView.getAdapter());
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final View onFocusSearchFailed(View view, int i10, RecyclerView.Recycler recycler, RecyclerView.State state) {
        c();
        View viewOnFocusSearchFailed = super.onFocusSearchFailed(view, i10, recycler, state);
        b();
        return viewOnFocusSearchFailed;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        c();
        super.onLayoutChildren(recycler, state);
        b();
        if (state.isPreLayout()) {
            return;
        }
        i(recycler, true);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f24262f = savedState.b;
            this.f24263g = savedState.f24266c;
            parcelable = savedState.f24265a;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.f24265a = super.onSaveInstanceState();
        savedState.b = this.f24262f;
        savedState.f24266c = this.f24263g;
        return savedState;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i10, RecyclerView.Recycler recycler, RecyclerView.State state) {
        c();
        int iScrollHorizontallyBy = super.scrollHorizontallyBy(i10, recycler, state);
        b();
        if (iScrollHorizontallyBy != 0) {
            i(recycler, false);
        }
        return iScrollHorizontallyBy;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i10) {
        scrollToPositionWithOffset(i10, Integer.MIN_VALUE);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager
    public final void scrollToPositionWithOffset(int i10, int i11) {
        this.f24262f = -1;
        this.f24263g = Integer.MIN_VALUE;
        int iE = e(i10);
        if (iE == -1 || d(i10) != -1) {
            super.scrollToPositionWithOffset(i10, i11);
            return;
        }
        int i12 = i10 - 1;
        if (d(i12) != -1) {
            super.scrollToPositionWithOffset(i12, i11);
            return;
        }
        if (this.d == null || iE != d(this.e)) {
            this.f24262f = i10;
            this.f24263g = i11;
            super.scrollToPositionWithOffset(i10, i11);
        } else {
            if (i11 == Integer.MIN_VALUE) {
                i11 = 0;
            }
            super.scrollToPositionWithOffset(i10, this.d.getHeight() + i11);
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i10, RecyclerView.Recycler recycler, RecyclerView.State state) {
        c();
        int iScrollVerticallyBy = super.scrollVerticallyBy(i10, recycler, state);
        b();
        if (iScrollVerticallyBy != 0) {
            i(recycler, false);
        }
        return iScrollVerticallyBy;
    }
}
