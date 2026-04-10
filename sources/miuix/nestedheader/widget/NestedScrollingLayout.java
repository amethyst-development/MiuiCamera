package miuix.nestedheader.widget;

import Kh.d;
import Kh.e;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import gi.C2658c;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class NestedScrollingLayout extends FrameLayout implements NestedScrollingParent3, NestedScrollingChild3, Kh.b, Kh.a {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f25916V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f25917W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f25918a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f25919a0;
    public final int[] b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f25920b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f25921c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f25922c0;
    public Boolean d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f25923d0;
    public boolean e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f25924e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f25925f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f25926f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f25927g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f25928g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25929h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final ArrayList f25930h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f25931i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f25932j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f25933k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f25934l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f25935m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f25936n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f25937o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f25938p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f25939q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f25940r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f25941s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f25942t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final NestedScrollingParentHelper f25943u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final NestedScrollingChildHelper f25944w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f25945x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f25946y;

    public class a implements e {
        public a() {
        }

        @Override // Kh.e
        public final void a(int i10, int i11) {
            NestedScrollingLayout nestedScrollingLayout = NestedScrollingLayout.this;
            if (nestedScrollingLayout.f25937o) {
                int i12 = nestedScrollingLayout.f25939q - (i10 - i11);
                nestedScrollingLayout.f25939q = i12;
                if (nestedScrollingLayout.f25933k < nestedScrollingLayout.f25935m || i12 < 0) {
                    return;
                }
                float measuredHeight = nestedScrollingLayout.getMeasuredHeight();
                double dMin = Math.min(Math.min((Math.abs(i12) * 1.0f) / measuredHeight, 1.0f), 1.0f);
                nestedScrollingLayout.f25940r = (int) (((float) (((Math.pow(dMin, 3.0d) / 3.0d) - Math.pow(dMin, 2.0d)) + dMin)) * measuredHeight * nestedScrollingLayout.f25938p);
                nestedScrollingLayout.b();
            }
        }
    }

    public interface b {
        void a();

        void b();

        void c();
    }

    public NestedScrollingLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f25918a = new int[2];
        this.b = new int[2];
        this.d = null;
        this.f25932j = new int[2];
        this.f25939q = 0;
        this.f25940r = 0;
        this.f25941s = 0;
        this.f25942t = 0;
        this.f25917W = true;
        this.f25919a0 = 0L;
        this.f25920b0 = 0L;
        this.f25922c0 = false;
        this.f25923d0 = false;
        this.f25924e0 = false;
        this.f25930h0 = new ArrayList();
        this.f25943u = new NestedScrollingParentHelper(this);
        this.f25944w = new NestedScrollingChildHelper(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2658c.NestedScrollingLayout);
        this.f25925f = typedArrayObtainStyledAttributes.getResourceId(C2658c.NestedScrollingLayout_scrollableView, R.id.list);
        this.f25926f0 = typedArrayObtainStyledAttributes.getBoolean(C2658c.NestedScrollingLayout_selfScrollFirst, true);
        this.f25936n = typedArrayObtainStyledAttributes.getBoolean(C2658c.NestedScrollingLayout_headerClose, false);
        this.f25937o = typedArrayObtainStyledAttributes.getBoolean(C2658c.NestedScrollingLayout_overScrollTo, false);
        this.f25938p = typedArrayObtainStyledAttributes.getFloat(C2658c.NestedScrollingLayout_overScrollToRatio, 0.5f);
        this.f25928g0 = typedArrayObtainStyledAttributes.getInt(C2658c.NestedScrollingLayout_scrollType, 0);
        typedArrayObtainStyledAttributes.recycle();
        setNestedScrollingEnabled(true);
    }

    public void a(int i10, int i11) {
        this.f25941s = i10;
        this.f25942t = i11;
    }

    public final void b() {
        c(this.f25933k);
    }

    public void c(int i10) {
    }

    public void d() {
        b();
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedPreScroll(int i10, int i11, @Nullable int[] iArr, @Nullable int[] iArr2, int i12) {
        return this.f25944w.dispatchNestedPreScroll(i10, i11, iArr, iArr2, i12);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14) {
        return this.f25944w.dispatchNestedScroll(i10, i11, i12, i13, iArr, i14);
    }

    public final void e(int i10, int i11, boolean z4, boolean z7, boolean z10, boolean z11, boolean z12) {
        if (i10 > i11) {
            Log.w("NestedScrollingLayout", "wrong scrolling range: [%d, %d], making from=to");
            i10 = i11;
        }
        this.f25934l = i10;
        this.f25935m = i11;
        this.f25923d0 = z4;
        this.f25924e0 = z7;
        if (this.f25933k < i10) {
            this.f25933k = i10;
        }
        if (this.f25933k > i11 && i11 >= 0) {
            this.f25933k = i11;
        }
        boolean z13 = z10 && this.f25917W;
        if ((z13 || z11 || z12) && z4) {
            if (this.f25917W && this.f25936n) {
                this.f25933k = getHeaderCloseProgress();
            } else {
                this.f25933k = 0;
            }
            this.f25917W = false;
        } else if (z13 || z11) {
            this.f25933k = 0;
            this.f25917W = false;
        }
        b();
    }

    public boolean getAcceptedNestedFlingInConsumedProgress() {
        return this.f25945x;
    }

    public int getHeaderCloseProgress() {
        return this.f25921c ? this.f25934l + this.f25929h : this.f25934l;
    }

    public int getHeaderProgressFrom() {
        return this.f25921c ? this.f25934l + this.f25929h : this.f25934l;
    }

    public int getHeaderProgressTo() {
        return this.f25921c ? this.f25934l + this.f25929h : this.f25934l;
    }

    public int getNestedScrollableValue() {
        return getScrollingFrom();
    }

    public int getScrollType() {
        return this.f25928g0;
    }

    public int getScrollableViewMaxHeightWithoutOverlay() {
        return getMeasuredHeight() < this.f25929h ? getMeasuredHeight() : getMeasuredHeight() - this.f25929h;
    }

    public int getScrollingFrom() {
        return this.f25934l;
    }

    public int getScrollingProgress() {
        return this.f25933k;
    }

    public int getScrollingTo() {
        return this.f25935m;
    }

    public int getStickyScrollToOnNested() {
        return this.f25934l + this.f25929h;
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean hasNestedScrollingParent(int i10) {
        return this.f25944w.hasNestedScrollingParent(i10);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        return this.f25944w.isNestedScrollingEnabled();
    }

    @Override // Kh.a
    public final void m(Rect rect) {
        int i10 = this.f25929h;
        int i11 = rect.top;
        if (i10 == i11 && this.f25931i == rect.bottom) {
            return;
        }
        this.f25929h = Math.max(0, i11);
        this.f25931i = Math.max(0, rect.bottom);
        requestLayout();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: android.view.View */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    @RequiresApi(api = 21)
    public void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(this.f25925f);
        this.f25927g = viewFindViewById;
        if (viewFindViewById == 0) {
            throw new IllegalArgumentException("The scrollableView attribute is required and must refer to a valid child.");
        }
        if (viewFindViewById instanceof d) {
            ((d) viewFindViewById).b(new a());
        } else {
            this.f25937o = false;
        }
        this.f25927g.setNestedScrollingEnabled(true);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
        d();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f25927g.getLayoutParams().height == -1) {
            if (this.f25921c) {
                if (getClipToPadding()) {
                    return;
                }
                this.f25927g.measure(View.MeasureSpec.makeMeasureSpec(this.f25927g.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                return;
            }
            this.f25927g.measure(View.MeasureSpec.makeMeasureSpec(this.f25927g.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getScrollableViewMaxHeightWithoutOverlay(), 1073741824));
            Log.d("NestedScrollingLayout", "onMeasure in NoOverlayMode mScrollableView " + this.f25927g.getMeasuredHeight() + " viewHeight " + getMeasuredHeight());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(@NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
        if (i12 != 0) {
            if (!this.f25945x) {
                this.f25920b0 = SystemClock.elapsedRealtime();
            }
            this.f25945x = true;
        } else {
            this.f25946y = true;
        }
        if (i11 > iArr[1]) {
            int iMax = Math.max(0, Math.min(this.f25935m, this.f25933k - i11));
            int i13 = this.f25933k;
            int i14 = i13 - iMax;
            if (i13 != iMax && i13 >= 0) {
                this.f25933k = iMax;
                b();
                iArr[1] = iArr[1] + i14;
            }
        }
        if (this.f25926f0 && this.f25933k >= getHeaderCloseProgress() && i11 > iArr[1]) {
            int iMax2 = Math.max(getHeaderCloseProgress(), this.f25933k - i11);
            int i15 = this.f25933k - iMax2;
            this.f25933k = iMax2;
            b();
            iArr[1] = iArr[1] + i15;
        }
        int i16 = i10 - iArr[0];
        int i17 = i11 - iArr[1];
        NestedScrollingChildHelper nestedScrollingChildHelper = this.f25944w;
        int[] iArr2 = this.f25932j;
        if (nestedScrollingChildHelper.dispatchNestedPreScroll(i16, i17, iArr2, null, i12)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
        if (i11 > iArr[1]) {
            int iMax3 = Math.max(getScrollingFrom(), Math.min(this.f25935m, this.f25933k - i11));
            int i18 = this.f25933k - iMax3;
            this.f25933k = iMax3;
            b();
            iArr[1] = iArr[1] + i18;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        onNestedScroll(view, i10, i11, i12, i13, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i10, int i11) {
        onNestedScrollAccepted(view, view2, i10);
        if (i11 != 0) {
            this.f25916V = true;
        } else {
            this.f25916V = false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onStartNestedScroll(View view, View view2, int i10) {
        return this.f25944w.startNestedScroll(i10) || (isEnabled() && ((i10 & 2) != 0));
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(@NonNull View view, int i10) {
        this.f25943u.onStopNestedScroll(view, i10);
        ArrayList arrayList = this.f25930h0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((b) it.next()).c();
        }
        stopNestedScroll(i10);
        if (this.f25946y) {
            this.f25946y = false;
            if (this.f25945x || this.f25916V) {
                return;
            }
        } else if (this.f25945x) {
            this.f25945x = false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((b) it2.next()).a();
        }
    }

    public void setEnableOverScrollTo(boolean z4) {
        if (this.f25927g instanceof d) {
            this.f25937o = z4;
        }
    }

    public void setHeaderCloseOnInit(boolean z4) {
        this.f25936n = z4;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z4) {
        this.f25944w.setNestedScrollingEnabled(z4);
    }

    public void setOverScrollToRatio(float f10) {
        this.f25938p = f10;
    }

    public void setScrollType(int i10) {
        this.f25928g0 = i10;
    }

    public void setSelfScrollFirst(boolean z4) {
        this.f25926f0 = z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean startNestedScroll(int i10) {
        return this.f25944w.startNestedScroll(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingChild2
    public final void stopNestedScroll(int i10) {
        this.f25944w.stopNestedScroll(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13, int i14) {
        onNestedScroll(view, i10, i11, i12, i13, 0, this.f25918a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean startNestedScroll(int i10, int i11) {
        return this.f25944w.startNestedScroll(i10, i11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final void stopNestedScroll() {
        this.f25944w.stopNestedScroll();
    }

    @Override // androidx.core.view.NestedScrollingChild3
    public final void dispatchNestedScroll(int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14, @NonNull int[] iArr2) {
        this.f25944w.dispatchNestedScroll(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
        int i15;
        boolean z4;
        int i16;
        if (!this.f25926f0 && !this.e && i13 < 0 && this.f25933k < getHeaderProgressTo()) {
            int iMax = Math.max(this.f25934l, Math.min(getHeaderProgressTo(), this.f25933k - i13));
            int i17 = this.f25933k - iMax;
            this.f25933k = iMax;
            b();
            iArr[1] = iArr[1] + i17;
        }
        if (i13 < 0 && this.f25933k < getStickyScrollToOnNested() && this.f25921c) {
            int iMax2 = Math.max(this.f25934l, Math.min(getStickyScrollToOnNested(), this.f25933k - i13));
            int i18 = this.f25933k - iMax2;
            this.f25933k = iMax2;
            b();
            iArr[1] = iArr[1] + i18;
        }
        int i19 = iArr[0];
        int i20 = iArr[1];
        dispatchNestedScroll(i19, i20, i12 - i19, i13 - i20, this.b, i14, iArr);
        int i21 = i13 - iArr[1];
        if (i13 >= 0 || i21 == 0) {
            return;
        }
        int i22 = this.f25933k;
        int i23 = i22 - i21;
        boolean z7 = i14 == 0;
        int i24 = this.f25934l;
        boolean z10 = i23 > i24;
        boolean z11 = this.f25924e0;
        boolean z12 = z11 && !this.f25923d0 && !z7 && z10 && i22 == i24;
        boolean z13 = z11 && !this.f25923d0 && !z7 && i22 >= (i16 = this.f25935m) && i23 >= i16;
        boolean z14 = z11 && !z7 && this.f25923d0 && ((!(z4 = this.f25922c0) && i23 < 0) || (z4 && this.f25919a0 <= this.f25920b0));
        if (z7 || !z11 || z13 || z14) {
            i15 = this.f25935m;
        } else {
            i15 = z12 ? i24 : 0;
        }
        if (this.e) {
            i15 = this.f25935m;
        }
        int iMax3 = Math.max(i24, Math.min(i15, i23));
        int i25 = this.f25933k - iMax3;
        this.f25933k = iMax3;
        b();
        iArr[0] = iArr[0];
        iArr[1] = iArr[1] + i25;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i10, int i11) {
        Iterator it = this.f25930h0.iterator();
        while (it.hasNext()) {
            ((b) it.next()).b();
        }
        return this.f25944w.startNestedScroll(i10, i11) || onStartNestedScroll(view, view, i10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f25943u.onNestedScrollAccepted(view, view2, i10);
        startNestedScroll(i10 & 2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        onNestedPreScroll(view, i10, i11, iArr, 0);
    }
}
