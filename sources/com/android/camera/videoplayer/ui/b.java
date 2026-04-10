package com.android.camera.videoplayer.ui;

import android.content.Context;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.TextureView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends TextureView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f17228a;
    public Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f17229c;
    public float d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f17230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f17231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f17232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f17234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Matrix f17235k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f17236l;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f17237a;
        public static final /* synthetic */ a[] b;

        static {
            a aVar = new a("CENTER_CROP", 0);
            f17237a = aVar;
            b = new a[]{aVar, new a("TOP", 1), new a("BOTTOM", 2), new a("FILL", 3)};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) b.clone();
        }
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17229c = 0.0f;
        this.d = 0.0f;
        this.e = 1.0f;
        this.f17230f = 1.0f;
        this.f17231g = 0.0f;
        this.f17232h = 1.0f;
        this.f17233i = 0;
        this.f17234j = 0;
        this.f17235k = new Matrix();
    }

    public final void f() {
        Matrix matrix = this.f17235k;
        matrix.reset();
        float f10 = this.e;
        float f11 = this.f17232h;
        matrix.setScale(f10 * f11, this.f17230f * f11, this.f17229c, this.d);
        matrix.postRotate(this.f17231g, this.f17229c, this.d);
        setTransform(matrix);
    }

    public final void g() {
        float f10 = this.e;
        float f11 = this.f17232h;
        float f12 = f10 * f11;
        float f13 = this.f17230f * f11;
        Matrix matrix = this.f17235k;
        matrix.reset();
        matrix.setScale(f12, f13, this.f17229c, this.d);
        matrix.postTranslate(this.f17233i, this.f17234j);
        setTransform(matrix);
    }

    public float getContentAspectRatio() {
        if (this.f17228a == null || this.b == null) {
            return 0.0f;
        }
        return r0.intValue() / this.b.intValue();
    }

    public final Integer getContentHeight() {
        return this.b;
    }

    public float getContentScale() {
        return this.f17232h;
    }

    public final Integer getContentWidth() {
        return this.f17228a;
    }

    public final float getContentX() {
        return this.f17233i;
    }

    public final float getContentY() {
        return this.f17234j;
    }

    @Override // android.view.View
    public float getPivotX() {
        return this.f17229c;
    }

    @Override // android.view.View
    public float getPivotY() {
        return this.d;
    }

    @Override // android.view.View
    public float getRotation() {
        return this.f17231g;
    }

    public Integer getScaledContentHeight() {
        return Integer.valueOf((int) (this.f17230f * this.f17232h * getMeasuredHeight()));
    }

    public Integer getScaledContentWidth() {
        return Integer.valueOf((int) (this.e * this.f17232h * getMeasuredWidth()));
    }

    public final void h() {
        float f10;
        float f11;
        float f12;
        float f13;
        if (this.f17228a == null || this.b == null) {
            throw new RuntimeException("null content size");
        }
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float fIntValue = this.f17228a.intValue();
        float fIntValue2 = this.b.intValue();
        int iOrdinal = this.f17236l.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1 && iOrdinal != 2) {
            if (iOrdinal == 3) {
                if (measuredWidth > measuredHeight) {
                    f10 = (fIntValue * measuredHeight) / (fIntValue2 * measuredWidth);
                    f11 = 1.0f;
                } else {
                    f11 = (fIntValue2 * measuredWidth) / (fIntValue * measuredHeight);
                    f10 = 1.0f;
                }
            }
            f10 = 1.0f;
            f11 = 1.0f;
        } else if (fIntValue > measuredWidth && fIntValue2 > measuredHeight) {
            f10 = fIntValue / measuredWidth;
            f11 = fIntValue2 / measuredHeight;
        } else if (fIntValue < measuredWidth && fIntValue2 < measuredHeight) {
            float f14 = measuredHeight / fIntValue2;
            f11 = measuredWidth / fIntValue;
            f10 = f14;
        } else if (measuredWidth > fIntValue) {
            f11 = (measuredWidth / fIntValue) / (measuredHeight / fIntValue2);
            f10 = 1.0f;
        } else {
            if (measuredHeight > fIntValue2) {
                f10 = (measuredHeight / fIntValue2) / (measuredWidth / fIntValue);
                f11 = 1.0f;
            }
            f10 = 1.0f;
            f11 = 1.0f;
        }
        int iOrdinal2 = this.f17236l.ordinal();
        if (iOrdinal2 == 0) {
            f12 = measuredHeight / 2.0f;
            f13 = measuredWidth / 2.0f;
        } else if (iOrdinal2 == 1) {
            f13 = 0.0f;
            f12 = 0.0f;
        } else if (iOrdinal2 == 2) {
            f13 = measuredWidth;
            f12 = measuredHeight;
        } else {
            if (iOrdinal2 != 3) {
                throw new IllegalStateException("pivotPointX, pivotPointY for ScaleType " + this.f17236l + " are not defined");
            }
            f13 = this.f17229c;
            f12 = this.d;
        }
        int iOrdinal3 = this.f17236l.ordinal();
        float f15 = (iOrdinal3 == 0 || iOrdinal3 == 1 || iOrdinal3 == 2) ? this.b.intValue() > this.f17228a.intValue() ? measuredWidth / (measuredWidth * f10) : measuredHeight / (measuredHeight * f11) : 1.0f;
        this.e = f10 * f15;
        this.f17230f = f15 * f11;
        this.f17229c = f13;
        this.d = f12;
        f();
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f17228a == null || this.b == null) {
            return;
        }
        h();
    }

    public final void setContentHeight(int i10) {
        this.b = Integer.valueOf(i10);
    }

    public void setContentScale(float f10) {
        this.f17232h = f10;
        f();
    }

    public final void setContentWidth(int i10) {
        this.f17228a = Integer.valueOf(i10);
    }

    public final void setContentX(float f10) {
        this.f17233i = ((int) f10) - ((getMeasuredWidth() - getScaledContentWidth().intValue()) / 2);
        g();
    }

    public final void setContentY(float f10) {
        this.f17234j = ((int) f10) - ((getMeasuredHeight() - getScaledContentHeight().intValue()) / 2);
        g();
    }

    @Override // android.view.View
    public void setPivotX(float f10) {
        this.f17229c = f10;
    }

    @Override // android.view.View
    public void setPivotY(float f10) {
        this.d = f10;
    }

    @Override // android.view.View
    public void setRotation(float f10) {
        this.f17231g = f10;
        f();
    }

    public void setScaleType(a aVar) {
        this.f17236l = aVar;
    }
}
