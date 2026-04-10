package com.android.camera.ui;

import A.E3;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public class NormalRoundView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f16471a;
    public final GradientDrawable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16472c;
    public final int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f16473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f16474g;

    public NormalRoundView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16473f = new Path();
        this.f16474g = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E3.NormalRoundView);
        this.f16471a = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        this.d = dimension;
        this.e = Y.d.f10231c.a(R.color.mode_icon_bg, true);
        typedArrayObtainStyledAttributes.recycle();
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.b = gradientDrawable;
        gradientDrawable.setCornerRadius(getResources().getDimension(R.dimen.cul));
        gradientDrawable.setSize(getResources().getDimensionPixelSize(R.dimen.cul), getResources().getDimensionPixelSize(R.dimen.cul));
        gradientDrawable.setColor(Y.d.f10231c.a(android.R.color.transparent, true));
        gradientDrawable.setStroke(dimension, this.e);
        gradientDrawable.setCornerRadius(this.f16471a);
        setBackground(gradientDrawable);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int iSave = canvas.save();
        canvas.clipPath(this.f16473f);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    public float getCornerRadius() {
        return this.f16471a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iSave = canvas.save();
        float width = getWidth();
        float height = getHeight();
        Path path = this.f16473f;
        path.reset();
        RectF rectF = this.f16474g;
        rectF.set(0.0f, 0.0f, width, height);
        float f10 = this.f16471a;
        path.addRoundRect(rectF, f10, f10, Path.Direction.CCW);
        path.close();
        canvas.clipPath(path);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        GradientDrawable gradientDrawable = this.b;
        if (gradientDrawable != null) {
            gradientDrawable.setSize(i10, i11);
        }
        Path path = this.f16473f;
        path.reset();
        float f10 = this.f16471a;
        path.addRoundRect(0.0f, 0.0f, i10, i11, f10, f10, Path.Direction.CW);
        path.close();
    }

    public void setCornerRadius(float f10) {
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        this.f16471a = f10;
        GradientDrawable gradientDrawable = this.b;
        if (gradientDrawable != null) {
            gradientDrawable.setCornerRadius(f10);
            invalidateDrawable(gradientDrawable);
            invalidate();
        }
    }

    public void setFill(boolean z4) {
        this.f16472c = z4;
        this.e = Y.d.f10231c.a(R.color.mode_icon_bg, true);
        GradientDrawable gradientDrawable = this.b;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(this.f16472c ? Y.d.f10231c.a(R.color.mode_icon_bg, true) : 0);
            if (this.f16472c) {
                this.b.setStroke(0, 0);
            } else {
                this.b.setStroke(this.d, this.e);
            }
            invalidateDrawable(this.b);
            invalidate();
        }
    }
}
