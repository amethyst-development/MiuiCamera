package miuix.pickerwidget.internal.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import li.j;

/* JADX INFO: loaded from: classes6.dex */
public class ProperPaddingViewGroup extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f25951a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25952c;
    public final int d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25954g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f25955h;

    public ProperPaddingViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        TypedArray typedArrayObtainStyledAttributes = null;
        this.f25955h = null;
        this.f25951a = context.getResources().getDisplayMetrics().density;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.ProperPaddingViewGroup);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.ProperPaddingViewGroup_horizontalPadding, 0);
            this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.ProperPaddingViewGroup_horizontalPaddingStart, dimensionPixelSize);
            this.f25952c = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.ProperPaddingViewGroup_horizontalPaddingEnd, dimensionPixelSize);
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.ProperPaddingViewGroup_smallHorizontalPadding, 0);
            this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.ProperPaddingViewGroup_smallHorizontalPaddingStart, dimensionPixelSize2);
            this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.ProperPaddingViewGroup_smallHorizontalPaddingEnd, dimensionPixelSize2);
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable th2) {
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
            throw th2;
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() > 1) {
            throw new IllegalStateException("Only one child view can be added into the ProperPaddingViewGroup!");
        }
        this.f25955h = getChildAt(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        int i14 = getLayoutDirection() == 1 ? this.f25954g : this.f25953f;
        this.f25955h.layout(i14, 0, this.f25955h.getMeasuredWidth() + i14, this.f25955h.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i10);
        float f10 = size;
        float f11 = this.f25951a;
        if (f10 / f11 <= 340.0f) {
            int i12 = ((int) (f10 - (f11 * 290.0f))) / 2;
            if (i12 < 0) {
                i12 = 0;
            }
            int i13 = i12 / 2;
            this.f25953f = this.d + i13;
            this.f25954g = this.e + i13;
        } else {
            this.f25953f = this.b;
            this.f25954g = this.f25952c;
        }
        this.f25955h.measure(ViewGroup.getChildMeasureSpec(i10, this.f25953f + this.f25954g, this.f25955h.getLayoutParams().width), ViewGroup.getChildMeasureSpec(i11, 0, this.f25955h.getLayoutParams().height));
        setMeasuredDimension(size, this.f25955h.getMeasuredHeight());
    }
}
