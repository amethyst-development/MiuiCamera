package miuix.appcompat.internal.app.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.camera2.compat.theme.custom.mm.top.O;
import ii.C2781b;
import miuix.miuixbasewidget.widget.FilterSortView;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class SecondarySegmentTabBar extends FilterSortView implements q {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f25200n = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f25201k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f25202l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public O f25203m;

    public static class a extends FilterSortView.TabView {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public ActionBar.Tab f25204n;

        public ActionBar.Tab getTab() {
            return this.f25204n;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SecondarySegmentTabBar(Context context) {
        int i10 = C3113a.c.segmentTabBarStyle;
        super(context, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, C3113a.m.SecondarySegmentTabBar, i10, 0);
        this.f25201k = typedArrayObtainStyledAttributes.getInt(C3113a.m.SecondarySegmentTabBar_segmentTabBarLayoutConfig, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f25202l = C2781b.a();
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void a(int i10) {
        if (i10 <= -1) {
            return;
        }
        int childCount = (getChildCount() - this.f25771h) + i10;
        if (getChildAt(childCount) instanceof FilterSortView.TabView) {
            removeViewAt(childCount);
        }
        this.f25771h--;
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void c(@NonNull ActionBar.Tab tab, boolean z4) {
        e(tab, -1, z4);
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void d(int i10) {
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void e(@NonNull ActionBar.Tab tab, int i10, boolean z4) {
        a aVar = new a(getContext(), null, C3113a.c.segmentTabViewStyle);
        aVar.f25204n = tab;
        String string = tab.getText().toString();
        aVar.setOnFilteredListener(this.f25772i);
        aVar.setEnabled(this.d);
        aVar.setFilterHoverListener(this.f25773j);
        this.f25770g = false;
        if (i10 < 0 || i10 > this.f25771h) {
            addView(aVar, -1);
        } else {
            addView(aVar, i10);
        }
        this.f25771h++;
        this.f25767a.add(Integer.valueOf(aVar.getId()));
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this);
        b(constraintSet);
        constraintSet.applyTo(this);
        aVar.d(string, z4);
        if (this.f25203m == null) {
            this.f25203m = new O(11);
        }
        aVar.setOnClickListener(this.f25203m);
        if (z4) {
            setFilteredTab(aVar);
        }
    }

    @Override // miuix.appcompat.internal.app.widget.q
    @NonNull
    public final ViewGroup f() {
        return this;
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void h() {
        removeAllViews();
        this.f25771h = 0;
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void j(int i10, float f10, boolean z4, boolean z7) {
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    @Override // miuix.miuixbasewidget.widget.FilterSortView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i10);
        float f10 = getContext().getResources().getDisplayMetrics().density;
        int i12 = this.f25202l;
        int i13 = this.f25201k;
        if (i13 == 0) {
            int i14 = (int) ((size * 1.0f) / f10);
            int i15 = (int) ((Ih.a.e(getContext()).x * 1.0f) / f10);
            if (i12 == 2 && i14 > 410 && i15 > 640) {
                int tabCount = getTabCount();
                int paddingRight = getPaddingRight() + getPaddingLeft();
                int i16 = ((int) ((tabCount <= 2 ? tabCount * 220 : tabCount == 3 ? tabCount * 180 : tabCount * 150) * f10)) + paddingRight;
                if (size - paddingRight >= i16 && tabCount > 0) {
                    i10 = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                }
            }
        } else if (i13 == 1) {
            int i17 = (int) ((Ih.a.e(getContext()).x * 1.0f) / f10);
            if (i12 == 2 && i17 > 640) {
            }
        } else if (i13 == 3) {
        }
        super.onMeasure(i10, i11);
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void onPageScrollStateChanged(int i10) {
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public void setParentBlurEnabled(boolean z4) {
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public void setTabSelected(int i10) {
        setFilteredTab(i10);
    }
}
