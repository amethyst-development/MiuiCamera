package com.android.camera.fragment.zoomring;

import A.B2;
import A.C0644w3;
import A.O;
import K2.j;
import Mf.f;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import c3.ViewOnClickListenerC1423g;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import j6.C2796a;
import w7.C3593b;
import y7.C3698a;

/* JADX INFO: loaded from: classes2.dex */
public class ZoomRingView extends RecyclerView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ZoomRingAdapter f15377a;
    public LinearLayoutManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ZoomRingSnapHelper f15378c;
    public FragmentZoomRing d;
    public Camera e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Matrix f15379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f15380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f15382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f15383j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f15384k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f15385l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public SparseArray<C3698a> f15386m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f15387n;

    public class ZoomRingAdapter extends RecyclerView.Adapter<ZoomRingViewHolder> {
        public ZoomRingAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            SparseArray<C3698a> sparseArray = ZoomRingView.this.f15386m;
            return (sparseArray != null ? sparseArray.size() : 0) + 2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i10) {
            return (i10 < 1 || i10 >= getItemCount() - 1) ? 0 : 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
            FrameLayout.LayoutParams layoutParams;
            ZoomRingViewHolder zoomRingViewHolder = (ZoomRingViewHolder) viewHolder;
            ZoomRingView zoomRingView = ZoomRingView.this;
            if (zoomRingView.f15386m == null) {
                Log.w("ZoomRingView", "zoom ratio array is null!", new Object[0]);
                return;
            }
            View view = zoomRingViewHolder.itemView;
            int itemViewType = getItemViewType(i10);
            if (itemViewType == 0) {
                view.setLayoutParams(new RecyclerView.LayoutParams(zoomRingView.getHeaderOffset(), -1));
                return;
            }
            if (itemViewType != 1) {
                return;
            }
            float rotation = view.getRotation();
            float f10 = zoomRingView.f15384k;
            if (rotation != f10) {
                view.setRotation(f10);
            }
            int i11 = zoomRingView.f15384k;
            if (i11 == 90 || i11 == 270) {
                layoutParams = new FrameLayout.LayoutParams(zoomRingView.getItemViewWidth(), zoomRingView.getItemViewWidth());
                layoutParams.topMargin = (zoomRingView.getHeight() - zoomRingView.getItemViewWidth()) / 2;
            } else {
                layoutParams = new FrameLayout.LayoutParams(zoomRingView.getItemViewWidth(), -1);
            }
            int iKeyAt = zoomRingView.f15386m.keyAt(i10 - 1);
            String strValueOf = String.valueOf(iKeyAt);
            TextView textView = zoomRingViewHolder.f15390a;
            if (textView != null) {
                textView.setText(strValueOf);
            }
            view.setTag(Integer.valueOf(iKeyAt));
            view.setLayoutParams(layoutParams);
            view.setContentDescription(zoomRingView.getContext().getString(R.string.ex4, strValueOf));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            ZoomRingView zoomRingView = ZoomRingView.this;
            if (i10 == 0) {
                return new ZoomRingViewHolder(new View(zoomRingView.getContext()));
            }
            View viewInflate = LayoutInflater.from(zoomRingView.getContext()).inflate(R.layout.eod, viewGroup, false);
            viewInflate.setOnClickListener(new ViewOnClickListenerC1423g(this, 0));
            return new ZoomRingViewHolder(viewInflate);
        }
    }

    public class ZoomRingSnapHelper extends LinearSnapHelper {
        public ZoomRingSnapHelper() {
        }

        @Override // androidx.recyclerview.widget.SnapHelper
        public final int[] calculateScrollDistance(int i10, int i11) {
            int[] iArr = new int[2];
            View viewFindSnapView = findSnapView(ZoomRingView.this.b);
            if (viewFindSnapView != null) {
                int width = viewFindSnapView.getWidth();
                if (i10 <= 0) {
                    width = -width;
                }
                iArr[0] = width;
            }
            return iArr;
        }
    }

    public static class ZoomRingViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f15390a;

        public ZoomRingViewHolder(@NonNull View view) {
            super(view);
            this.f15390a = (TextView) view.findViewById(R.id.focal_length_number);
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f15391a;

        public a(int i10) {
            this.f15391a = i10;
        }
    }

    public class b implements RecyclerView.OnItemTouchListener {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public final boolean onInterceptTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
            return !ZoomRingView.this.f15387n || Z3.a.b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public final void onRequestDisallowInterceptTouchEvent(boolean z4) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public final void onTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        }
    }

    public ZoomRingView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15387n = true;
    }

    @JacocoForceIgnore
    public final int a(int i10) {
        int i11 = -1;
        if (this.f15386m == null) {
            Log.w("ZoomRingView", "zoom ratio array is null!", new Object[0]);
            return -1;
        }
        for (int i12 = 0; i12 < this.f15386m.size(); i12++) {
            if (this.f15386m.keyAt(i12) == i10) {
                StringBuilder sbG = f.g(i10, "getPosition focalLength = ", " res = ");
                int i13 = i12 + 1;
                sbG.append(i13);
                Log.d("ZoomRingView", sbG.toString(), new Object[0]);
                return i13;
            }
            int iKeyAt = this.f15386m.keyAt(i12);
            boolean z4 = C3593b.f29847h;
            if (iKeyAt == C3593b.C0436b.f29857a.i()) {
                i11 = i12 + 1;
            }
        }
        Log.d("ZoomRingView", B2.e(i10, i11, "getPosition focalLength = ", " res = "), new Object[0]);
        return i11;
    }

    @JacocoForceIgnore
    public final void b(int i10, int i11) {
        Log.d("ZoomRingView", j.g(i10, "moveToPosition focalLength = ", " anim = false"), new Object[0]);
        if (this.f15381h == i10) {
            return;
        }
        int iA = a(i10);
        if (iA == -1) {
            Log.w("ZoomRingView", "the selected position is invalid!", new Object[0]);
            return;
        }
        this.b.findViewByPosition(iA);
        this.f15381h = i10;
        this.f15382i = i10;
        this.b.scrollToPositionWithOffset(iA, getHeaderOffset());
        c(i10, i11, false, true, false);
    }

    @JacocoForceIgnore
    public final void c(int i10, int i11, boolean z4, boolean z7, boolean z10) {
        Log.d("ZoomRingView", "updateSelectedFocalLength focalLength = " + i10 + " vibrate = " + z4 + " callListener = " + z7 + " byUser = " + z10, new Object[0]);
        SparseArray<C3698a> sparseArray = this.f15386m;
        if (sparseArray == null) {
            Log.w("ZoomRingView", "zoom ratio array is null!", new Object[0]);
            return;
        }
        if (this.b == null && sparseArray.indexOfKey(i10) == -1) {
            return;
        }
        FragmentZoomRing fragmentZoomRing = this.d;
        if (fragmentZoomRing != null && z7) {
            this.f15381h = i10;
            fragmentZoomRing.ke(i10, i10, i11, z10);
        }
        if (z4) {
            this.f15383j = i10;
            Log.d("ZoomRingView", C0644w3.i("updateSelectedFocalLength vibrate focal length = ", i10), new Object[0]);
            if (Z3.a.h()) {
                return;
            }
            C1439d.f().k();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(@NonNull Canvas canvas) {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            long drawingTime = getDrawingTime();
            View childAt = getChildAt(i10);
            View viewFindSnapView = this.f15378c.findSnapView(this.b);
            if (!(childAt instanceof FrameLayout) || viewFindSnapView == null) {
                drawChild(canvas, childAt, drawingTime);
            } else {
                float pivotX = childAt.getPivotX() + childAt.getLeft();
                float pivotY = childAt.getPivotY() + childAt.getTop();
                float pivotX2 = pivotX - getPivotX();
                if (Math.abs(pivotX2) < 1.0f) {
                    pivotX2 = 0.0f;
                }
                double d = (360.0d / (this.f15380g * 6.283185307179586d)) * ((double) pivotX2);
                double dCos = Math.cos((d * 3.141592653589793d) / 180.0d);
                double dSin = (Math.sin(((d * 3.0d) * 3.141592653589793d) / 180.0d) * ((double) getItemViewWidth())) / 3.0d;
                double d10 = this.f15380g;
                double d11 = d10 - (d10 * dCos);
                childAt.setAlpha((float) dCos);
                Camera camera = this.e;
                Matrix matrix = this.f15379f;
                canvas.save();
                camera.save();
                camera.translate((float) dSin, 0.0f, (float) d11);
                camera.rotateY((float) d);
                matrix.reset();
                camera.getMatrix(matrix);
                camera.restore();
                matrix.preTranslate(-pivotX, -pivotY);
                matrix.postTranslate(pivotX, pivotY);
                canvas.concat(matrix);
                drawChild(canvas, childAt, drawingTime);
                canvas.restore();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final boolean fling(int i10, int i11) {
        boolean zFling = super.fling(i10, i11);
        if (this.f15385l) {
            return false;
        }
        return zFling;
    }

    @JacocoForceIgnore
    public int getDegree() {
        return this.f15384k;
    }

    public int getHeaderOffset() {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.e1t);
        Log.d("ZoomRingView", C0644w3.i("getHeaderOffset recyclerViewWidth = ", dimensionPixelSize), new Object[0]);
        return (dimensionPixelSize - getItemViewWidth()) / 2;
    }

    public int getItemViewWidth() {
        return getResources().getDimensionPixelSize(R.dimen.e1s);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.f15377a == null) {
            return;
        }
        accessibilityNodeInfo.setScrollable(true);
        int iA = a(this.f15381h);
        if (isEnabled() && canScrollHorizontally(-1)) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        }
        if (isEnabled() && canScrollHorizontally(-1)) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
        }
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS);
        accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(0, -1.0f, this.f15377a.getItemCount(), iA));
        accessibilityNodeInfo.setContentDescription(getContext().getString(R.string.ex4, String.valueOf(this.f15381h)));
        C2796a.f(accessibilityNodeInfo, getContext().getString(R.string.eu1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onScrollStateChanged(int i10) {
        Log.d("ZoomRingView", C0644w3.i("onScrollStateChanged state = ", i10), new Object[0]);
        if (i10 != 0) {
            return;
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        int i11 = c3593b.i();
        View viewFindSnapView = this.f15378c.findSnapView(this.b);
        if (viewFindSnapView == null) {
            Log.d("ZoomRingView", "target view is null", new Object[0]);
        } else {
            Object tag = viewFindSnapView.getTag();
            int i12 = c3593b.i();
            if (tag != null) {
                i12 = ((Integer) tag).intValue();
            }
            i11 = i12;
        }
        int i13 = i11;
        if (this.f15381h != i13) {
            this.f15385l = false;
            c(i13, 10, i13 != this.f15383j, true, true);
            this.f15383j = 0;
            LogU.i("ZoomRingView", "scroll to focal length " + this.f15381h + "mm");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onScrolled(int i10, int i11) {
        super.onScrolled(i10, i11);
        int iIntValue = this.f15382i;
        View viewFindSnapView = this.f15378c.findSnapView(this.b);
        if (viewFindSnapView == null) {
            Log.d("ZoomRingView", "target view is null", new Object[0]);
        } else {
            Object tag = viewFindSnapView.getTag();
            boolean z4 = C3593b.f29847h;
            iIntValue = tag != null ? ((Integer) tag).intValue() : C3593b.C0436b.f29857a.i();
        }
        int i12 = iIntValue;
        if (this.f15381h == i12) {
            Log.d("ZoomRingView", "onScrolled 0", new Object[0]);
        }
        if (i12 == this.f15382i) {
            return;
        }
        Log.d("ZoomRingView", "onScrolled 1", new Object[0]);
        this.f15382i = i12;
        this.f15385l = true;
        c(i12, 10, getScrollState() != 2, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean performAccessibilityAction(int i10, @Nullable Bundle bundle) {
        int minFlingVelocity;
        if (!isEnabled()) {
            return false;
        }
        if (i10 != 4096) {
            if (i10 != 8192) {
                return super.performAccessibilityAction(i10, bundle);
            }
            minFlingVelocity = (canScrollHorizontally(-1) || canScrollVertically(-1)) ? (-getMinFlingVelocity()) - 1 : 0;
        } else if (canScrollHorizontally(1) || canScrollVertically(1)) {
            minFlingVelocity = getMinFlingVelocity() + 1;
        }
        if (minFlingVelocity == 0) {
            return false;
        }
        smoothScrollBy(minFlingVelocity, minFlingVelocity, null, Integer.MIN_VALUE);
        return true;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public void setDegree(int i10) {
        this.f15384k = i10;
        this.f15377a.notifyDataSetChanged();
    }

    public void setTouchable(boolean z4) {
        Log.d("ZoomRingView", O.b("setTouchable touchable = ", z4), new Object[0]);
        this.f15387n = z4;
    }
}
