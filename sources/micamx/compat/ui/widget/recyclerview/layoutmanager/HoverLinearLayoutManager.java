package micamx.compat.ui.widget.recyclerview.layoutmanager;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import fh.b;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import micamx.compat.ui.widget.recyclerview.CamXAdapter;
import micamx.compat.ui.widget.recyclerview.listener.SnapLinearSmoothScroller;

/* JADX INFO: loaded from: classes6.dex */
public class HoverLinearLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CamXAdapter f24251a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f24252c;
    public View d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f24254g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f24255h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f24256i;

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Parcelable f24257a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f24258c;

        public class a implements Parcelable.Creator<SavedState> {
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState();
                savedState.f24257a = parcel.readParcelable(SavedState.class.getClassLoader());
                savedState.b = parcel.readInt();
                savedState.f24258c = parcel.readInt();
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
            parcel.writeParcelable(this.f24257a, i10);
            parcel.writeInt(this.b);
            parcel.writeInt(this.f24258c);
        }
    }

    public class a extends RecyclerView.AdapterDataObserver {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onChanged() {
            HoverLinearLayoutManager hoverLinearLayoutManager = HoverLinearLayoutManager.this;
            hoverLinearLayoutManager.b.clear();
            int itemCount = hoverLinearLayoutManager.f24251a.getItemCount();
            for (int i10 = 0; i10 < itemCount; i10++) {
                if (hoverLinearLayoutManager.f24251a.g(i10)) {
                    hoverLinearLayoutManager.b.add(Integer.valueOf(i10));
                }
            }
            if (hoverLinearLayoutManager.d == null || hoverLinearLayoutManager.b.contains(Integer.valueOf(hoverLinearLayoutManager.e))) {
                return;
            }
            hoverLinearLayoutManager.g(null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i10, int i11) {
            HoverLinearLayoutManager hoverLinearLayoutManager = HoverLinearLayoutManager.this;
            int size = hoverLinearLayoutManager.b.size();
            if (size > 0) {
                for (int iA = HoverLinearLayoutManager.a(hoverLinearLayoutManager, i10); iA != -1 && iA < size; iA++) {
                    ArrayList arrayList = hoverLinearLayoutManager.b;
                    arrayList.set(iA, Integer.valueOf(((Integer) arrayList.get(iA)).intValue() + i11));
                }
            }
            for (int i12 = i10; i12 < i10 + i11; i12++) {
                if (hoverLinearLayoutManager.f24251a.g(i12)) {
                    int iA2 = HoverLinearLayoutManager.a(hoverLinearLayoutManager, i12);
                    if (iA2 != -1) {
                        hoverLinearLayoutManager.b.add(iA2, Integer.valueOf(i12));
                    } else {
                        hoverLinearLayoutManager.b.add(Integer.valueOf(i12));
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i10, int i11, int i12) {
            int i13;
            HoverLinearLayoutManager hoverLinearLayoutManager = HoverLinearLayoutManager.this;
            int size = hoverLinearLayoutManager.b.size();
            if (size > 0) {
                for (int iA = HoverLinearLayoutManager.a(hoverLinearLayoutManager, Math.min(i10, i11)); iA != -1 && iA < size; iA++) {
                    int iIntValue = ((Integer) hoverLinearLayoutManager.b.get(iA)).intValue();
                    if (iIntValue >= i10 && iIntValue < i10 + i12) {
                        i13 = (i11 - i10) + iIntValue;
                    } else if (i10 < i11 && iIntValue >= i10 + i12 && iIntValue <= i11) {
                        i13 = iIntValue - i12;
                    } else if (i10 <= i11 || iIntValue < i11 || iIntValue > i10) {
                        return;
                    } else {
                        i13 = iIntValue + i12;
                    }
                    if (i13 == iIntValue) {
                        return;
                    }
                    hoverLinearLayoutManager.b.set(iA, Integer.valueOf(i13));
                    Integer num = (Integer) hoverLinearLayoutManager.b.remove(iA);
                    int iA2 = HoverLinearLayoutManager.a(hoverLinearLayoutManager, num.intValue());
                    ArrayList arrayList = hoverLinearLayoutManager.b;
                    if (iA2 != -1) {
                        arrayList.add(iA2, num);
                    } else {
                        arrayList.add(num);
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i10, int i11) {
            HoverLinearLayoutManager hoverLinearLayoutManager = HoverLinearLayoutManager.this;
            int size = hoverLinearLayoutManager.b.size();
            if (size > 0) {
                int i12 = i10 + i11;
                for (int i13 = i12 - 1; i13 >= i10; i13--) {
                    int iD = hoverLinearLayoutManager.d(i13);
                    if (iD != -1) {
                        hoverLinearLayoutManager.b.remove(iD);
                        size--;
                    }
                }
                if (hoverLinearLayoutManager.d != null && !hoverLinearLayoutManager.b.contains(Integer.valueOf(hoverLinearLayoutManager.e))) {
                    hoverLinearLayoutManager.g(null);
                }
                for (int iA = HoverLinearLayoutManager.a(hoverLinearLayoutManager, i12); iA != -1 && iA < size; iA++) {
                    ArrayList arrayList = hoverLinearLayoutManager.b;
                    arrayList.set(iA, Integer.valueOf(((Integer) arrayList.get(iA)).intValue() - i11));
                }
            }
        }
    }

    public HoverLinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.b = new ArrayList(0);
        this.f24252c = new a();
        this.e = -1;
        this.f24253f = -1;
        this.f24254g = 0;
        this.f24255h = true;
        this.f24256i = 0;
    }

    public static int a(HoverLinearLayoutManager hoverLinearLayoutManager, int i10) {
        ArrayList arrayList = hoverLinearLayoutManager.b;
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
        View view;
        int i10 = this.f24256i + 1;
        this.f24256i = i10;
        if (i10 != 1 || (view = this.d) == null) {
            return;
        }
        attachView(view);
    }

    public final void c() {
        View view;
        int i10 = this.f24256i - 1;
        this.f24256i = i10;
        if (i10 != 0 || (view = this.d) == null) {
            return;
        }
        detachView(view);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return super.canScrollHorizontally() && this.f24255h;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return super.canScrollVertically() && this.f24255h;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollExtent(RecyclerView.State state) {
        c();
        int iComputeHorizontalScrollExtent = super.computeHorizontalScrollExtent(state);
        b();
        return iComputeHorizontalScrollExtent;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollOffset(RecyclerView.State state) {
        c();
        int iComputeHorizontalScrollOffset = super.computeHorizontalScrollOffset(state);
        b();
        return iComputeHorizontalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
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

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollOffset(RecyclerView.State state) {
        c();
        int iComputeVerticalScrollOffset = super.computeVerticalScrollOffset(state);
        b();
        return iComputeVerticalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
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

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final int findFirstCompletelyVisibleItemPosition() {
        c();
        int iFindFirstCompletelyVisibleItemPosition = super.findFirstCompletelyVisibleItemPosition();
        b();
        return iFindFirstCompletelyVisibleItemPosition;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final int findFirstVisibleItemPosition() {
        c();
        int iFindFirstVisibleItemPosition = super.findFirstVisibleItemPosition();
        b();
        return iFindFirstVisibleItemPosition;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final int findLastCompletelyVisibleItemPosition() {
        c();
        int iFindLastCompletelyVisibleItemPosition = super.findLastCompletelyVisibleItemPosition();
        b();
        return iFindLastCompletelyVisibleItemPosition;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final int findLastVisibleItemPosition() {
        c();
        int iFindLastVisibleItemPosition = super.findLastVisibleItemPosition();
        b();
        return iFindLastVisibleItemPosition;
    }

    public final void g(@Nullable RecyclerView.Recycler recycler) {
        View view = this.d;
        this.d = null;
        this.e = -1;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        this.f24251a.getClass();
        stopIgnoringView(view);
        removeView(view);
        if (recycler != null) {
            recycler.recycleView(view);
        }
    }

    public final void h(RecyclerView.Adapter adapter) {
        CamXAdapter camXAdapter = this.f24251a;
        a aVar = this.f24252c;
        if (camXAdapter != null) {
            camXAdapter.unregisterAdapterDataObserver(aVar);
        }
        if (!(adapter instanceof CamXAdapter)) {
            this.f24251a = null;
            this.b.clear();
        } else {
            CamXAdapter camXAdapter2 = (CamXAdapter) adapter;
            this.f24251a = camXAdapter2;
            camXAdapter2.registerAdapterDataObserver(aVar);
            aVar.onChanged();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(RecyclerView.Recycler recycler, boolean z4) {
        View view;
        float height;
        View childAt;
        int viewAdapterPosition;
        float width;
        float fMin;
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
                            if (view2 != null && getItemViewType(view2) != this.f24251a.getItemViewType(iIntValue)) {
                                g(recycler);
                            }
                            if (this.d == null) {
                                View viewForPosition = recycler.getViewForPosition(iIntValue);
                                this.f24251a.getClass();
                                addView(viewForPosition);
                                f(viewForPosition);
                                ignoreView(viewForPosition);
                                this.d = viewForPosition;
                                this.e = iIntValue;
                                this.f24256i = 1;
                            }
                            if (z4 || getPosition(this.d) != iIntValue) {
                                recycler.bindViewToPosition(this.d, iIntValue);
                                this.e = iIntValue;
                                f(this.d);
                                if (this.f24253f != -1) {
                                    ViewTreeObserver viewTreeObserver = this.d.getViewTreeObserver();
                                    viewTreeObserver.addOnGlobalLayoutListener(new b(this, viewTreeObserver));
                                }
                            }
                            if (iIntValue2 != -1 && (childAt2 = getChildAt((iIntValue2 - viewAdapterPosition) + i10)) != this.d) {
                                view = childAt2;
                            }
                            View view3 = this.d;
                            if (getOrientation() != 1) {
                                width = getReverseLayout() ? (getWidth() - view3.getWidth()) + 0.0f : 0.0f;
                                if (view != null) {
                                    if (getReverseLayout()) {
                                        width = Math.max(view.getRight() + (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin : 0), width);
                                    } else {
                                        width = Math.min((view.getLeft() - (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin : 0)) - view3.getWidth(), width);
                                    }
                                }
                            } else {
                                width = 0.0f;
                            }
                            view3.setTranslationX(width);
                            View view4 = this.d;
                            if (getOrientation() == 1) {
                                height = getReverseLayout() ? 0.0f + (getHeight() - view4.getHeight()) : 0.0f;
                                if (view != null) {
                                    if (getReverseLayout()) {
                                        fMin = Math.max(view.getBottom() + (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin : 0), height);
                                    } else {
                                        fMin = Math.min((view.getTop() - (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin : 0)) - view4.getHeight(), height);
                                    }
                                    height = fMin;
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

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final View onFocusSearchFailed(View view, int i10, RecyclerView.Recycler recycler, RecyclerView.State state) {
        c();
        View viewOnFocusSearchFailed = super.onFocusSearchFailed(view, i10, recycler, state);
        b();
        return viewOnFocusSearchFailed;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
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
            this.f24253f = savedState.b;
            this.f24254g = savedState.f24258c;
            parcelable = savedState.f24257a;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.f24257a = super.onSaveInstanceState();
        savedState.b = this.f24253f;
        savedState.f24258c = this.f24254g;
        return savedState;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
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
        this.f24253f = -1;
        this.f24254g = Integer.MIN_VALUE;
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
            this.f24253f = i10;
            this.f24254g = i11;
            super.scrollToPositionWithOffset(i10, i11);
        } else {
            if (i11 == Integer.MIN_VALUE) {
                i11 = 0;
            }
            super.scrollToPositionWithOffset(i10, this.d.getHeight() + i11);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i10, RecyclerView.Recycler recycler, RecyclerView.State state) {
        c();
        int iScrollVerticallyBy = super.scrollVerticallyBy(i10, recycler, state);
        b();
        if (iScrollVerticallyBy != 0) {
            i(recycler, false);
        }
        return iScrollVerticallyBy;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i10) {
        Context context = recyclerView.getContext();
        l.f(context, "context");
        SnapLinearSmoothScroller snapLinearSmoothScroller = new SnapLinearSmoothScroller(context);
        snapLinearSmoothScroller.setTargetPosition(i10);
        startSmoothScroll(snapLinearSmoothScroller);
    }
}
