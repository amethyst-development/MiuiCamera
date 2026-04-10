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
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import fh.ViewTreeObserverOnGlobalLayoutListenerC2612a;
import java.util.ArrayList;
import micamx.compat.ui.widget.recyclerview.CamXAdapter;

/* JADX INFO: loaded from: classes6.dex */
public class HoverGridLayoutManager extends GridLayoutManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CamXAdapter f24243a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f24244c;
    public View d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24245f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f24246g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f24247h;

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Parcelable f24248a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f24249c;

        public class a implements Parcelable.Creator<SavedState> {
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState();
                savedState.f24248a = parcel.readParcelable(SavedState.class.getClassLoader());
                savedState.b = parcel.readInt();
                savedState.f24249c = parcel.readInt();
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
            parcel.writeParcelable(this.f24248a, i10);
            parcel.writeInt(this.b);
            parcel.writeInt(this.f24249c);
        }
    }

    public class a extends RecyclerView.AdapterDataObserver {
        public a() {
        }

        public final void a(int i10) {
            HoverGridLayoutManager hoverGridLayoutManager = HoverGridLayoutManager.this;
            Integer num = (Integer) hoverGridLayoutManager.b.remove(i10);
            int iA = HoverGridLayoutManager.a(hoverGridLayoutManager, num.intValue());
            if (iA != -1) {
                hoverGridLayoutManager.b.add(iA, num);
            } else {
                hoverGridLayoutManager.b.add(num);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onChanged() {
            HoverGridLayoutManager hoverGridLayoutManager = HoverGridLayoutManager.this;
            hoverGridLayoutManager.b.clear();
            int itemCount = hoverGridLayoutManager.f24243a.getItemCount();
            for (int i10 = 0; i10 < itemCount; i10++) {
                if (hoverGridLayoutManager.f24243a.g(i10)) {
                    hoverGridLayoutManager.b.add(Integer.valueOf(i10));
                }
            }
            if (hoverGridLayoutManager.d == null || hoverGridLayoutManager.b.contains(Integer.valueOf(hoverGridLayoutManager.e))) {
                return;
            }
            hoverGridLayoutManager.g(null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i10, int i11) {
            HoverGridLayoutManager hoverGridLayoutManager = HoverGridLayoutManager.this;
            int size = hoverGridLayoutManager.b.size();
            if (size > 0) {
                for (int iA = HoverGridLayoutManager.a(hoverGridLayoutManager, i10); iA != -1 && iA < size; iA++) {
                    ArrayList arrayList = hoverGridLayoutManager.b;
                    arrayList.set(iA, Integer.valueOf(((Integer) arrayList.get(iA)).intValue() + i11));
                }
            }
            for (int i12 = i10; i12 < i10 + i11; i12++) {
                if (hoverGridLayoutManager.f24243a.g(i12)) {
                    int iA2 = HoverGridLayoutManager.a(hoverGridLayoutManager, i12);
                    if (iA2 != -1) {
                        hoverGridLayoutManager.b.add(iA2, Integer.valueOf(i12));
                    } else {
                        hoverGridLayoutManager.b.add(Integer.valueOf(i12));
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i10, int i11, int i12) {
            HoverGridLayoutManager hoverGridLayoutManager = HoverGridLayoutManager.this;
            int size = hoverGridLayoutManager.b.size();
            if (size > 0) {
                if (i10 < i11) {
                    for (int iA = HoverGridLayoutManager.a(hoverGridLayoutManager, i10); iA != -1 && iA < size; iA++) {
                        int iIntValue = ((Integer) hoverGridLayoutManager.b.get(iA)).intValue();
                        if (iIntValue >= i10 && iIntValue < i10 + i12) {
                            hoverGridLayoutManager.b.set(iA, Integer.valueOf(iIntValue - (i11 - i10)));
                            a(iA);
                        } else {
                            if (iIntValue < i10 + i12 || iIntValue > i11) {
                                return;
                            }
                            hoverGridLayoutManager.b.set(iA, Integer.valueOf(iIntValue - i12));
                            a(iA);
                        }
                    }
                    return;
                }
                for (int iA2 = HoverGridLayoutManager.a(hoverGridLayoutManager, i11); iA2 != -1 && iA2 < size; iA2++) {
                    int iIntValue2 = ((Integer) hoverGridLayoutManager.b.get(iA2)).intValue();
                    if (iIntValue2 >= i10 && iIntValue2 < i10 + i12) {
                        hoverGridLayoutManager.b.set(iA2, Integer.valueOf((i11 - i10) + iIntValue2));
                        a(iA2);
                    } else {
                        if (iIntValue2 < i11 || iIntValue2 > i10) {
                            return;
                        }
                        hoverGridLayoutManager.b.set(iA2, Integer.valueOf(iIntValue2 + i12));
                        a(iA2);
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i10, int i11) {
            HoverGridLayoutManager hoverGridLayoutManager = HoverGridLayoutManager.this;
            int size = hoverGridLayoutManager.b.size();
            if (size > 0) {
                int i12 = i10 + i11;
                for (int i13 = i12 - 1; i13 >= i10; i13--) {
                    int iD = hoverGridLayoutManager.d(i13);
                    if (iD != -1) {
                        hoverGridLayoutManager.b.remove(iD);
                        size--;
                    }
                }
                if (hoverGridLayoutManager.d != null && !hoverGridLayoutManager.b.contains(Integer.valueOf(hoverGridLayoutManager.e))) {
                    hoverGridLayoutManager.g(null);
                }
                for (int iA = HoverGridLayoutManager.a(hoverGridLayoutManager, i12); iA != -1 && iA < size; iA++) {
                    ArrayList arrayList = hoverGridLayoutManager.b;
                    arrayList.set(iA, Integer.valueOf(((Integer) arrayList.get(iA)).intValue() - i11));
                }
            }
        }
    }

    public HoverGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.b = new ArrayList(0);
        this.f24244c = new a();
        this.e = -1;
        this.f24245f = -1;
        this.f24246g = 0;
        this.f24247h = true;
    }

    public static int a(HoverGridLayoutManager hoverGridLayoutManager, int i10) {
        ArrayList arrayList = hoverGridLayoutManager.b;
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

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return super.canScrollHorizontally() && this.f24247h;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return super.canScrollVertically() && this.f24247h;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollExtent(RecyclerView.State state) {
        c();
        int iComputeHorizontalScrollExtent = super.computeHorizontalScrollExtent(state);
        b();
        return iComputeHorizontalScrollExtent;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollOffset(RecyclerView.State state) {
        c();
        int iComputeHorizontalScrollOffset = super.computeHorizontalScrollOffset(state);
        b();
        return iComputeHorizontalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollRange(RecyclerView.State state) {
        c();
        int iComputeHorizontalScrollRange = super.computeHorizontalScrollRange(state);
        b();
        return iComputeHorizontalScrollRange;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public final PointF computeScrollVectorForPosition(int i10) {
        c();
        PointF pointFComputeScrollVectorForPosition = super.computeScrollVectorForPosition(i10);
        b();
        return pointFComputeScrollVectorForPosition;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollExtent(RecyclerView.State state) {
        c();
        int iComputeVerticalScrollExtent = super.computeVerticalScrollExtent(state);
        b();
        return iComputeVerticalScrollExtent;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollOffset(RecyclerView.State state) {
        c();
        int iComputeVerticalScrollOffset = super.computeVerticalScrollOffset(state);
        b();
        return iComputeVerticalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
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
        this.f24243a.getClass();
        stopIgnoringView(view);
        removeView(view);
        if (recycler != null) {
            recycler.recycleView(view);
        }
    }

    public final void h(RecyclerView.Adapter adapter) {
        CamXAdapter camXAdapter = this.f24243a;
        a aVar = this.f24244c;
        if (camXAdapter != null) {
            camXAdapter.unregisterAdapterDataObserver(aVar);
        }
        if (!(adapter instanceof CamXAdapter)) {
            this.f24243a = null;
            this.b.clear();
        } else {
            CamXAdapter camXAdapter2 = (CamXAdapter) adapter;
            this.f24243a = camXAdapter2;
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
                            if (view2 != null && getItemViewType(view2) != this.f24243a.getItemViewType(iIntValue)) {
                                g(recycler);
                            }
                            if (this.d == null) {
                                View viewForPosition = recycler.getViewForPosition(iIntValue);
                                this.f24243a.getClass();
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
                                if (this.f24245f != -1) {
                                    ViewTreeObserver viewTreeObserver = this.d.getViewTreeObserver();
                                    viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC2612a(this, viewTreeObserver));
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

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        super.onAdapterChanged(adapter, adapter2);
        h(adapter2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        h(recyclerView.getAdapter());
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final View onFocusSearchFailed(View view, int i10, RecyclerView.Recycler recycler, RecyclerView.State state) {
        c();
        View viewOnFocusSearchFailed = super.onFocusSearchFailed(view, i10, recycler, state);
        b();
        return viewOnFocusSearchFailed;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        c();
        super.onLayoutChildren(recycler, state);
        b();
        if (state.isPreLayout()) {
            return;
        }
        i(recycler, true);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f24245f = savedState.b;
            this.f24246g = savedState.f24249c;
            parcelable = savedState.f24248a;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.f24248a = super.onSaveInstanceState();
        savedState.b = this.f24245f;
        savedState.f24249c = this.f24246g;
        return savedState;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i10, RecyclerView.Recycler recycler, RecyclerView.State state) {
        c();
        int iScrollHorizontallyBy = super.scrollHorizontallyBy(i10, recycler, state);
        b();
        if (iScrollHorizontallyBy != 0) {
            i(recycler, false);
        }
        return iScrollHorizontallyBy;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i10) {
        scrollToPositionWithOffset(i10, Integer.MIN_VALUE);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void scrollToPositionWithOffset(int i10, int i11) {
        this.f24245f = -1;
        this.f24246g = Integer.MIN_VALUE;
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
            this.f24245f = i10;
            this.f24246g = i11;
            super.scrollToPositionWithOffset(i10, i11);
        } else {
            if (i11 == Integer.MIN_VALUE) {
                i11 = 0;
            }
            super.scrollToPositionWithOffset(i10, this.d.getHeight() + i11);
        }
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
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
