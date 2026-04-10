package com.xiaomi.microfilm.vlog.vv.page;

import A.C0542c0;
import Mf.f;
import android.annotation.SuppressLint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes6.dex */
public class PagerGridLayoutManager extends RecyclerView.LayoutManager implements RecyclerView.SmoothScroller.ScrollVectorProvider {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f19009l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f19010m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public RecyclerView f19012o;
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19002c = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19005h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19006i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f19007j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f19008k = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f19011n = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f19013p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f19014q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f19015r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a f19016s = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SparseArray<Rect> f19004g = new SparseArray<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19001a = 1;
    public final int d = 2;
    public final int e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19003f = 8;

    public interface a {
        void a(int i10);
    }

    public final void a(RecyclerView.Recycler recycler, Rect rect, int i10) {
        View viewForPosition = recycler.getViewForPosition(i10);
        Rect rectB = b(i10);
        if (!Rect.intersects(rect, rectB)) {
            removeAndRecycleView(viewForPosition, recycler);
            return;
        }
        addView(viewForPosition);
        measureChildWithMargins(viewForPosition, this.f19007j, this.f19008k);
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewForPosition.getLayoutParams();
        layoutDecorated(viewForPosition, getPaddingLeft() + (rectB.left - this.b) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, getPaddingTop() + (rectB.top - this.f19002c) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, getPaddingLeft() + ((rectB.right - this.b) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin), getPaddingTop() + ((rectB.bottom - this.f19002c) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
    }

    public final Rect b(int i10) {
        int iF;
        SparseArray<Rect> sparseArray = this.f19004g;
        Rect rect = sparseArray.get(i10);
        if (rect == null) {
            rect = new Rect();
            int i11 = this.f19003f;
            int i12 = i10 / i11;
            int iG = 0;
            if (canScrollHorizontally()) {
                iG = g() * i12;
                iF = 0;
            } else {
                iF = f() * i12;
            }
            int i13 = i10 % i11;
            int i14 = this.e;
            int i15 = i13 / i14;
            int i16 = i13 - (i14 * i15);
            int i17 = this.f19005h;
            int i18 = (i16 * i17) + iG;
            int i19 = this.f19006i;
            int i20 = (i15 * i19) + iF;
            rect.left = i18;
            rect.top = i20;
            rect.right = i18 + i17;
            rect.bottom = i20 + i19;
            sparseArray.put(i10, rect);
        }
        return rect;
    }

    public final int c() {
        int i10;
        if (canScrollVertically()) {
            int iF = f();
            int i11 = this.f19002c;
            if (i11 <= 0 || iF <= 0) {
                return 0;
            }
            i10 = i11 / iF;
            if (i11 % iF <= iF / 2) {
                return i10;
            }
        } else {
            int iG = g();
            int i12 = this.b;
            if (i12 <= 0 || iG <= 0) {
                return 0;
            }
            i10 = i12 / iG;
            if (i12 % iG <= iG / 2) {
                return i10;
            }
        }
        return i10 + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return this.f19001a == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @JacocoForceIgnore
    public final boolean canScrollVertically() {
        return this.f19001a == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public final PointF computeScrollVectorForPosition(int i10) {
        PointF pointF = new PointF();
        int[] iArrD = d(i10);
        pointF.x = iArrD[0];
        pointF.y = iArrD[1];
        return pointF;
    }

    public final int[] d(int i10) {
        int[] iArr = new int[2];
        int i11 = i10 / this.f19003f;
        if (canScrollHorizontally()) {
            iArr[0] = g() * i11;
            iArr[1] = 0;
        } else {
            iArr[0] = 0;
            iArr[1] = f() * i11;
        }
        return new int[]{iArr[0] - this.b, iArr[1] - this.f19002c};
    }

    public final int e() {
        if (getItemCount() <= 0) {
            return 0;
        }
        int itemCount = getItemCount();
        int i10 = this.f19003f;
        int i11 = itemCount / i10;
        return getItemCount() % i10 != 0 ? i11 + 1 : i11;
    }

    public final int f() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    public final int g() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @JacocoForceIgnore
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @SuppressLint({"CheckResult"})
    public final void h(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z4) {
        if (state.isPreLayout()) {
            return;
        }
        Rect rect = new Rect(this.b - this.f19005h, this.f19002c - this.f19006i, g() + this.b + this.f19005h, f() + this.f19002c + this.f19006i);
        rect.intersect(0, 0, g() + this.f19009l, f() + this.f19010m);
        int iC = c();
        int i10 = this.f19003f;
        int i11 = (iC * i10) - (i10 * 2);
        int i12 = i11 >= 0 ? i11 : 0;
        int itemCount = (i10 * 4) + i12;
        if (itemCount > getItemCount()) {
            itemCount = getItemCount();
        }
        detachAndScrapAttachedViews(recycler);
        if (z4) {
            while (i12 < itemCount) {
                a(recycler, rect, i12);
                i12++;
            }
        } else {
            for (int i13 = itemCount - 1; i13 >= i12; i13--) {
                a(recycler, rect, i13);
            }
        }
    }

    @JacocoForceIgnore
    public final void i(int i10) {
        int iG;
        int iF;
        if (i10 < 0 || i10 >= this.f19014q) {
            Log.e("PagerGridLayoutManager", C0542c0.k(f.g(i10, "pageIndex = ", " is out of bounds, mast in [0, "), ")", this.f19014q), new Object[0]);
            return;
        }
        if (this.f19012o == null) {
            Log.e("PagerGridLayoutManager", "RecyclerView Not Found!", new Object[0]);
            return;
        }
        if (canScrollVertically()) {
            iF = (f() * i10) - this.f19002c;
            iG = 0;
        } else {
            iG = (g() * i10) - this.b;
            iF = 0;
        }
        this.f19012o.scrollBy(iG, iF);
        k(i10, false);
    }

    public final void j(int i10) {
        if (i10 >= 0) {
            this.f19014q = i10;
        }
    }

    public final void k(int i10, boolean z4) {
        a aVar;
        if (i10 == this.f19015r) {
            return;
        }
        if (this.f19011n || !z4) {
            this.f19015r = i10;
        }
        if ((!z4 || this.f19013p) && i10 >= 0 && (aVar = this.f19016s) != null) {
            aVar.a(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f19012o = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (state.isPreLayout() || !state.didStructureChange()) {
            return;
        }
        if (getItemCount() == 0) {
            removeAndRecycleAllViews(recycler);
            j(0);
            k(0, false);
            return;
        }
        j(e());
        k(c(), false);
        int itemCount = getItemCount();
        int i10 = this.f19003f;
        int i11 = itemCount / i10;
        if (getItemCount() % i10 != 0) {
            i11++;
        }
        if (canScrollHorizontally()) {
            int iG = g() * (i11 - 1);
            this.f19009l = iG;
            this.f19010m = 0;
            if (this.b > iG) {
                this.b = iG;
            }
        } else {
            this.f19009l = 0;
            int iF = f() * (i11 - 1);
            this.f19010m = iF;
            if (this.f19002c > iF) {
                this.f19002c = iF;
            }
        }
        if (this.f19005h <= 0) {
            this.f19005h = g() / this.e;
        }
        if (this.f19006i <= 0) {
            this.f19006i = f() / this.d;
        }
        this.f19007j = g() - this.f19005h;
        this.f19008k = f() - this.f19006i;
        for (int i12 = 0; i12 < i10 * 2; i12++) {
            b(i12);
        }
        if (this.b == 0 && this.f19002c == 0) {
            for (int i13 = 0; i13 < i10 && i13 < getItemCount(); i13++) {
                View viewForPosition = recycler.getViewForPosition(i13);
                addView(viewForPosition);
                measureChildWithMargins(viewForPosition, this.f19007j, this.f19008k);
            }
        }
        h(recycler, state, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        if (state.isPreLayout()) {
            return;
        }
        j(e());
        k(c(), false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i10, int i11) {
        super.onMeasure(recycler, state, i10, i11);
        int size = View.MeasureSpec.getSize(i10);
        int mode = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode != 1073741824 && size > 0) {
            mode = 1073741824;
        }
        if (mode2 != 1073741824 && size2 > 0) {
            mode2 = 1073741824;
        }
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(size, mode), View.MeasureSpec.makeMeasureSpec(size2, mode2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onScrollStateChanged(int i10) {
        super.onScrollStateChanged(i10);
        if (i10 == 0) {
            k(c(), false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i10, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i11 = this.b;
        int i12 = i11 + i10;
        int i13 = this.f19009l;
        if (i12 > i13) {
            i10 = i13 - i11;
        } else if (i12 < 0) {
            i10 = 0 - i11;
        }
        this.b = i11 + i10;
        k(c(), true);
        offsetChildrenHorizontal(-i10);
        if (i10 > 0) {
            h(recycler, state, true);
        } else {
            h(recycler, state, false);
        }
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @JacocoForceIgnore
    public final void scrollToPosition(int i10) {
        i(i10 / this.f19003f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @JacocoForceIgnore
    public final int scrollVerticallyBy(int i10, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i11 = this.f19002c;
        int i12 = i11 + i10;
        int i13 = this.f19010m;
        if (i12 > i13) {
            i10 = i13 - i11;
        } else if (i12 < 0) {
            i10 = 0 - i11;
        }
        this.f19002c = i11 + i10;
        k(c(), true);
        offsetChildrenVertical(-i10);
        if (i10 > 0) {
            h(recycler, state, true);
        } else {
            h(recycler, state, false);
        }
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @JacocoForceIgnore
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i10) {
        int i11 = this.f19003f;
        int i12 = i10 / i11;
        if (i12 < 0 || i12 >= this.f19014q) {
            Log.e("PagerGridLayoutManager", C0542c0.k(new StringBuilder("pageIndex is outOfIndex, must in [0, "), ").", this.f19014q), new Object[0]);
            return;
        }
        if (this.f19012o == null) {
            Log.e("PagerGridLayoutManager", "RecyclerView Not Found!", new Object[0]);
            return;
        }
        int iC = c();
        if (Math.abs(i12 - iC) > 3) {
            if (i12 > iC) {
                i(i12 - 3);
            } else if (i12 < iC) {
                i(i12 + 3);
            }
        }
        PagerGridSmoothScroller pagerGridSmoothScroller = new PagerGridSmoothScroller(this.f19012o);
        pagerGridSmoothScroller.setTargetPosition(i12 * i11);
        startSmoothScroll(pagerGridSmoothScroller);
    }
}
