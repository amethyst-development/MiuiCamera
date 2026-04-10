package qh;

import Ih.o;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import oh.C3113a;
import rh.AbstractC3279a;

/* JADX INFO: renamed from: qh.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3196a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27764a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f27765c;
    public boolean d;
    public TypedValue e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TypedValue f27766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TypedValue f27767g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TypedValue f27768h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TypedValue f27769i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TypedValue f27770j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TypedValue f27771k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TypedValue f27772l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public DisplayMetrics f27773m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Point f27774n;

    public C3196a(Context context, AttributeSet attributeSet) {
        this.b = false;
        this.f27765c = false;
        this.f27764a = context;
        this.f27774n = new Point();
        this.f27773m = context.getResources().getDisplayMetrics();
        Point point = new Point();
        o.d(context, point);
        this.f27774n = point;
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3113a.m.Window);
        int i10 = C3113a.m.Window_windowFixedWidthMinor;
        if (typedArrayObtainStyledAttributes.hasValue(i10)) {
            TypedValue typedValue = new TypedValue();
            this.e = typedValue;
            typedArrayObtainStyledAttributes.getValue(i10, typedValue);
        }
        int i11 = C3113a.m.Window_windowFixedHeightMajor;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            TypedValue typedValue2 = new TypedValue();
            this.f27766f = typedValue2;
            typedArrayObtainStyledAttributes.getValue(i11, typedValue2);
        }
        int i12 = C3113a.m.Window_windowFixedWidthMajor;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            TypedValue typedValue3 = new TypedValue();
            this.f27767g = typedValue3;
            typedArrayObtainStyledAttributes.getValue(i12, typedValue3);
        }
        int i13 = C3113a.m.Window_windowFixedHeightMinor;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            TypedValue typedValue4 = new TypedValue();
            this.f27768h = typedValue4;
            typedArrayObtainStyledAttributes.getValue(i13, typedValue4);
        }
        int i14 = C3113a.m.Window_windowMaxWidthMinor;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            TypedValue typedValue5 = new TypedValue();
            this.f27769i = typedValue5;
            typedArrayObtainStyledAttributes.getValue(i14, typedValue5);
        }
        int i15 = C3113a.m.Window_windowMaxWidthMajor;
        if (typedArrayObtainStyledAttributes.hasValue(i15)) {
            TypedValue typedValue6 = new TypedValue();
            this.f27770j = typedValue6;
            typedArrayObtainStyledAttributes.getValue(i15, typedValue6);
        }
        int i16 = C3113a.m.Window_windowMaxHeightMajor;
        if (typedArrayObtainStyledAttributes.hasValue(i16)) {
            TypedValue typedValue7 = new TypedValue();
            this.f27772l = typedValue7;
            typedArrayObtainStyledAttributes.getValue(i16, typedValue7);
        }
        int i17 = C3113a.m.Window_windowMaxHeightMinor;
        if (typedArrayObtainStyledAttributes.hasValue(i17)) {
            TypedValue typedValue8 = new TypedValue();
            this.f27771k = typedValue8;
            typedArrayObtainStyledAttributes.getValue(i17, typedValue8);
        }
        this.b = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_isMiuixFloatingTheme, false);
        this.f27765c = AbstractC3279a.h(context);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int a(int i10, boolean z4, TypedValue typedValue, TypedValue typedValue2, TypedValue typedValue3, TypedValue typedValue4) {
        if (View.MeasureSpec.getMode(i10) != Integer.MIN_VALUE) {
            return i10;
        }
        boolean zE = o.e(this.f27764a);
        if (!zE) {
            typedValue = typedValue2;
        }
        int iC = c(typedValue, z4);
        if (iC > 0) {
            return View.MeasureSpec.makeMeasureSpec(iC, 1073741824);
        }
        if (!zE) {
            typedValue3 = typedValue4;
        }
        int iC2 = c(typedValue3, z4);
        return iC2 > 0 ? View.MeasureSpec.makeMeasureSpec(Math.min(iC2, View.MeasureSpec.getSize(i10)), Integer.MIN_VALUE) : i10;
    }

    public final void b() {
        int iIntValue;
        boolean z4 = this.d;
        Context contextThemeWrapper = this.f27764a;
        if (z4 && (contextThemeWrapper instanceof ContextThemeWrapper)) {
            ContextThemeWrapper contextThemeWrapper2 = (ContextThemeWrapper) contextThemeWrapper;
            try {
                iIntValue = ((Integer) Ci.b.c(contextThemeWrapper2, Ci.b.b(contextThemeWrapper2.getClass(), "getThemeResId", null), null)).intValue();
            } catch (RuntimeException e) {
                Log.w("FloatingABOLayoutSpec", "catch theme resource get exception", e);
                iIntValue = 0;
            }
            if (iIntValue > 0) {
                contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper.getApplicationContext(), iIntValue);
            }
        }
        this.e = Zh.d.j(contextThemeWrapper, C3113a.c.windowFixedWidthMinor);
        this.f27766f = Zh.d.j(contextThemeWrapper, C3113a.c.windowFixedHeightMajor);
        this.f27767g = Zh.d.j(contextThemeWrapper, C3113a.c.windowFixedWidthMajor);
        this.f27768h = Zh.d.j(contextThemeWrapper, C3113a.c.windowFixedHeightMinor);
        this.f27769i = Zh.d.j(contextThemeWrapper, C3113a.c.windowMaxWidthMinor);
        this.f27770j = Zh.d.j(contextThemeWrapper, C3113a.c.windowMaxWidthMajor);
        this.f27771k = Zh.d.j(contextThemeWrapper, C3113a.c.windowMaxHeightMinor);
        this.f27772l = Zh.d.j(contextThemeWrapper, C3113a.c.windowMaxHeightMajor);
        this.f27773m = contextThemeWrapper.getResources().getDisplayMetrics();
        Point point = new Point();
        o.d(contextThemeWrapper, point);
        this.f27774n = point;
    }

    public final int c(TypedValue typedValue, boolean z4) {
        int i10;
        float fraction;
        if (typedValue != null && (i10 = typedValue.type) != 0) {
            if (i10 == 5) {
                fraction = typedValue.getDimension(this.f27773m);
            } else if (i10 == 6) {
                Point point = this.f27774n;
                float f10 = z4 ? point.x : point.y;
                fraction = typedValue.getFraction(f10, f10);
            }
            return (int) fraction;
        }
        return 0;
    }
}
