package Xi;

import Yi.c;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class a extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10217a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10218c;
    public final ArrayList<View> d;

    public a(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.d = new ArrayList<>();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, c.FlowLayout, 0, 0);
        this.f10217a = typedArrayObtainStyledAttributes.getDimensionPixelSize(c.FlowLayout_lineSpacing, 0);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(c.FlowLayout_itemSpacing, 0);
        this.f10218c = typedArrayObtainStyledAttributes.getInt(c.FlowLayout_lineGravity, 4);
        typedArrayObtainStyledAttributes.recycle();
    }

    private int getVisibleChildrenCount() {
        ArrayList<View> arrayList = this.d;
        arrayList.clear();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0) {
                arrayList.add(childAt);
            }
        }
        return arrayList.size();
    }

    public final void a(View view, boolean z4, int i10, int i11, int i12, int i13) {
        int i14;
        int i15 = this.f10218c;
        if (i15 == 4) {
            i14 = ((i11 - i10) - (i13 - this.b)) / 2;
        } else {
            if (i15 != 2) {
                throw new IllegalStateException("Unexpected line gravity: " + this.f10218c);
            }
            i14 = i12 + this.b;
        }
        if (z4) {
            i14 = -i14;
        }
        view.offsetLeftAndRight(i14);
    }

    public int getItemSpacing() {
        return this.b;
    }

    public int getLineSpacing() {
        return this.f10217a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        int i14;
        int marginEnd;
        int i15;
        int i16;
        int i17;
        if (getChildCount() == 0) {
            return;
        }
        boolean z7 = ViewCompat.getLayoutDirection(this) == 1;
        int paddingRight = z7 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z7 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int measuredWidth = getMeasuredWidth();
        int i18 = measuredWidth - paddingLeft;
        int visibleChildrenCount = getVisibleChildrenCount();
        int i19 = paddingTop;
        int i20 = paddingRight;
        int i21 = i18;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int measuredWidth2 = 0;
        while (i24 < visibleChildrenCount) {
            ArrayList<View> arrayList = this.d;
            View view = arrayList.get(i24);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i25 = paddingTop;
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int marginStart = MarginLayoutParamsCompat.getMarginStart(marginLayoutParams);
                marginEnd = MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams);
                i14 = marginStart;
            } else {
                i14 = 0;
                marginEnd = 0;
            }
            if (view.getMeasuredWidth() + i20 + i14 > i18) {
                i17 = this.f10217a + i19;
                i16 = i24;
                i15 = paddingRight;
            } else {
                i15 = i20;
                i16 = i22;
                i17 = i25;
            }
            int i26 = i15 + i14;
            int i27 = i23;
            int measuredWidth3 = view.getMeasuredWidth() + i26;
            int i28 = paddingRight;
            int measuredHeight = view.getMeasuredHeight() + i17;
            if (z7) {
                view.layout(measuredWidth - measuredWidth3, i17, (measuredWidth - i15) - i14, measuredHeight);
            } else {
                view.layout(i26, i17, measuredWidth3, measuredHeight);
            }
            if (this.f10218c != 1 && i16 == i24 && i16 != 0) {
                int i29 = i27;
                while (i29 < i16) {
                    int i30 = measuredHeight;
                    a(arrayList.get(i29), z7, paddingLeft, measuredWidth, i21, measuredWidth2);
                    i29++;
                    arrayList = arrayList;
                    i24 = i24;
                    i17 = i17;
                    i16 = i16;
                    i19 = i19;
                    measuredHeight = i30;
                    measuredWidth = measuredWidth;
                }
            }
            int i31 = i16;
            int i32 = i17;
            int i33 = i19;
            int i34 = measuredHeight;
            int i35 = measuredWidth;
            ArrayList<View> arrayList2 = arrayList;
            int i36 = i24;
            measuredWidth2 = view.getMeasuredWidth() + i14 + marginEnd + this.b + i15;
            i21 = i18 - measuredWidth2;
            if (this.f10218c != 1 && i36 == visibleChildrenCount - 1) {
                for (int i37 = i31; i37 <= i36; i37++) {
                    a(arrayList2.get(i37), z7, paddingLeft, i35, i21, measuredWidth2);
                }
            }
            i19 = i33 < i34 ? i34 : i33;
            i24 = i36 + 1;
            paddingRight = i28;
            measuredWidth = i35;
            i20 = measuredWidth2;
            paddingTop = i32;
            i22 = i31;
            i23 = i22;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int paddingLeft;
        int i15;
        int size = View.MeasureSpec.getSize(i10);
        int mode = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i11);
        int i16 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft2 = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i16 - getPaddingRight();
        int i17 = paddingTop;
        int i18 = 0;
        int i19 = 0;
        while (i18 < getChildCount()) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() == 8) {
                i15 = paddingRight;
            } else {
                measureChild(childAt, i10, i11);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i14 = marginLayoutParams.leftMargin;
                    i13 = marginLayoutParams.rightMargin;
                } else {
                    i13 = 0;
                    i14 = 0;
                }
                int i20 = paddingLeft2;
                if (childAt.getMeasuredWidth() + paddingLeft2 + i14 > paddingRight) {
                    paddingLeft = getPaddingLeft();
                    i17 = this.f10217a + paddingTop;
                } else {
                    paddingLeft = i20;
                }
                i15 = paddingRight;
                int measuredWidth = childAt.getMeasuredWidth() + paddingLeft + i14;
                int measuredHeight = childAt.getMeasuredHeight() + i17;
                if (measuredWidth > i19) {
                    i19 = measuredWidth;
                }
                int measuredWidth2 = childAt.getMeasuredWidth() + i14 + i13 + this.b + paddingLeft;
                if (i18 == getChildCount() - 1) {
                    i19 += i13;
                }
                paddingLeft2 = measuredWidth2;
                if (paddingTop < measuredHeight) {
                    paddingTop = measuredHeight;
                }
            }
            i18++;
            paddingRight = i15;
        }
        int paddingRight2 = getPaddingRight() + i19;
        int paddingBottom = getPaddingBottom() + paddingTop;
        if (mode != Integer.MIN_VALUE) {
            i12 = 1073741824;
            if (mode != 1073741824) {
                size = paddingRight2;
            }
        } else {
            i12 = 1073741824;
            size = Math.min(paddingRight2, size);
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(paddingBottom, size2);
        } else if (mode2 != i12) {
            size2 = paddingBottom;
        }
        setMeasuredDimension(size, size2);
    }

    public void setItemSpacing(int i10) {
        this.b = i10;
    }

    public void setLineSpacing(int i10) {
        this.f10217a = i10;
    }
}
