package fi;

import Ih.k;
import Zh.h;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import di.c;
import java.util.ArrayList;

/* JADX INFO: renamed from: fi.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2613a extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22176a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22177c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f22179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f22180h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f22181i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f22182j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f22183k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f22184l;

    public C2613a(Context context) {
        super(context, null, 0, 0);
        this.f22180h = false;
        this.f22182j = 0;
        this.f22183k = new ArrayList();
        this.f22184l = new ArrayList();
        b();
    }

    public static boolean a(View view) {
        return view.getVisibility() == 8;
    }

    public final void b() {
        Context context = getContext();
        Resources resources = getResources();
        this.f22176a = resources.getDimensionPixelSize(c.miuix_appcompat_filter_sort_view2_tab_gap);
        this.b = resources.getDimensionPixelSize(c.miuix_appcompat_filter_sort_view2_vertical_padding_top);
        this.f22177c = resources.getDimensionPixelSize(c.miuix_appcompat_filter_sort_view2_vertical_padding_bottom);
        this.e = k.c(context, 220.0f);
        this.f22178f = k.c(context, 180.0f);
        this.f22179g = k.c(context, 150.0f);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i10 = configuration.densityDpi;
        if (i10 != this.d) {
            this.d = i10;
            b();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        int i14 = i12 - i10;
        int childCount = getChildCount();
        int i15 = this.b;
        int iB = this.f22180h ? androidx.appcompat.widget.a.b(i14, this.f22181i, 2, getPaddingStart()) : getPaddingStart();
        int i16 = iB;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (!a(childAt)) {
                int measuredWidth = childAt.getMeasuredWidth() + i16;
                h.e(this, childAt, i16, i15, measuredWidth, childAt.getMeasuredHeight() + i15);
                i16 = measuredWidth + this.f22176a;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12 = 0;
        this.f22180h = false;
        this.f22181i = 0;
        int childCount = getChildCount();
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            if (!a(getChildAt(i14))) {
                i13++;
            }
        }
        if (i13 <= 0) {
            super.onMeasure(i10, i11);
            return;
        }
        int i15 = this.f22182j;
        if (i15 == 2) {
            int i16 = i13 > 1 ? (i13 - 1) * this.f22176a : 0;
            super.onMeasure(i10, i11);
            int childCount2 = getChildCount();
            int i17 = 0;
            while (i12 < childCount2) {
                View childAt = getChildAt(i12);
                if (!a(childAt)) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    i17 += measuredWidth;
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                }
                i12++;
            }
            setMeasuredDimension(getPaddingEnd() + getPaddingStart() + i17 + i16, getMeasuredHeight() + this.b + this.f22177c);
            return;
        }
        if (i15 != 0) {
            if (i15 != 1) {
                throw new IllegalStateException("Unexpected layout mode: " + this.f22182j);
            }
            int paddingEnd = getPaddingEnd() + getPaddingStart();
            int i18 = i13 > 1 ? (i13 - 1) * this.f22176a : 0;
            int size = View.MeasureSpec.getSize(i10);
            int i19 = (size - paddingEnd) - i18;
            int childCount3 = getChildCount();
            int i20 = 0;
            for (int i21 = 0; i21 < childCount3; i21++) {
                View childAt2 = getChildAt(i21);
                if (i13 <= 2) {
                    childAt2.setMinimumWidth(this.e);
                    i20 = this.e;
                } else if (i13 == 3) {
                    childAt2.setMinimumWidth(this.f22178f);
                    i20 = this.f22178f;
                } else {
                    childAt2.setMinimumWidth(this.f22179g);
                    i20 = this.f22179g;
                }
            }
            super.onMeasure(i10, i11);
            int i22 = 0;
            for (int i23 = 0; i23 < childCount3; i23++) {
                View childAt3 = getChildAt(i23);
                if (!a(childAt3)) {
                    int measuredWidth2 = childAt3.getMeasuredWidth();
                    i22 += measuredWidth2;
                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                }
            }
            this.f22181i = i18 + i22;
            setMeasuredDimension(size, getMeasuredHeight() + this.b + this.f22177c);
            if (i22 < i19 - i20) {
                this.f22180h = true;
                return;
            }
        }
        ArrayList arrayList = this.f22183k;
        arrayList.clear();
        ArrayList arrayList2 = this.f22184l;
        arrayList2.clear();
        int childCount4 = getChildCount();
        for (int i24 = 0; i24 < childCount4; i24++) {
            getChildAt(i24).setMinimumWidth(0);
        }
        super.onMeasure(i10, i11);
        int paddingEnd2 = getPaddingEnd() + getPaddingStart();
        int i25 = i13 > 1 ? (i13 - 1) * this.f22176a : 0;
        int size2 = View.MeasureSpec.getSize(i10);
        int i26 = (size2 - paddingEnd2) - i25;
        int i27 = i26 / i13;
        int i28 = i26 % i13;
        int i29 = 0;
        int i30 = 0;
        int i31 = 0;
        int i32 = 0;
        while (i29 < childCount4) {
            View childAt4 = getChildAt(i29);
            childAt4.setMinimumWidth(i12);
            if (!a(childAt4)) {
                int measuredWidth3 = childAt4.getMeasuredWidth();
                int i33 = i30 + measuredWidth3;
                if (measuredWidth3 > i27) {
                    arrayList.add(childAt4);
                    i32 += measuredWidth3;
                } else {
                    arrayList2.add(childAt4);
                    i31 += measuredWidth3;
                }
                childAt4.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth3, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                i30 = i33;
            }
            i29++;
            i12 = 0;
        }
        int measuredHeight = getMeasuredHeight() + this.b + this.f22177c;
        if (i30 > i26) {
            setMeasuredDimension(i30 + i25 + paddingEnd2, measuredHeight);
            return;
        }
        if (arrayList.isEmpty()) {
            int i34 = 0;
            while (i34 < childCount4) {
                View childAt5 = getChildAt(i34);
                if (!a(childAt5)) {
                    childAt5.measure(View.MeasureSpec.makeMeasureSpec((i34 < i28 ? 1 : 0) + i27, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt5.getMeasuredHeight(), 1073741824));
                }
                i34++;
            }
        } else if (i31 > 0) {
            int size3 = arrayList2.size();
            int i35 = i26 - i32;
            for (int i36 = 0; i36 < size3; i36++) {
                View view = (View) arrayList2.get(i36);
                int measuredWidth4 = (int) (((view.getMeasuredWidth() * 1.0f) / i31) * i35);
                if (!a(view)) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, 1073741824), View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824));
                }
            }
        }
        setMeasuredDimension(size2, measuredHeight);
    }

    public void setTabViewLayoutMode(int i10) {
        if (this.f22182j != i10) {
            this.f22182j = i10;
            requestLayout();
        }
    }
}
