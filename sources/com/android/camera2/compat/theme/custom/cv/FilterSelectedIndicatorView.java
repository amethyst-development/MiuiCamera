package com.android.camera2.compat.theme.custom.cv;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public class FilterSelectedIndicatorView extends View {
    private float mInner;
    private int mInnerRadius;
    private float mOuter;
    private int mOuterRadius;
    private Paint mPaint;
    private Path mPath;
    private int mPathColor;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public FilterSelectedIndicatorView(Context context) {
        this(context, null, -1, 0);
    }

    private void init() {
        this.mPath = new Path();
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setColor(this.mPathColor);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mInnerRadius = getContext().getResources().getDimensionPixelSize(R.dimen.bv0);
        this.mOuterRadius = getContext().getResources().getDimensionPixelSize(R.dimen.bv_);
        this.mOuter = 0.0f;
        this.mInner = getContext().getResources().getDimensionPixelSize(R.dimen.dw7);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mPath.reset();
        this.mPaint.setColor(this.mPathColor);
        Path path = this.mPath;
        float f10 = this.mOuter;
        float width = getWidth() - this.mOuter;
        float height = getHeight() - this.mOuter;
        int i10 = this.mOuterRadius;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(f10, f10, width, height, i10, i10, direction);
        Path path2 = this.mPath;
        float f11 = this.mInner;
        float width2 = getWidth() - this.mInner;
        float height2 = getHeight() - this.mInner;
        int i11 = this.mInnerRadius;
        path2.addRoundRect(f11, f11, width2, height2, i11, i11, direction);
        this.mPath.setFillType(Path.FillType.EVEN_ODD);
        canvas.drawPath(this.mPath, this.mPaint);
    }

    public void setSelectedIndicatorViewColor(int i10) {
        this.mPathColor = i10;
        invalidate();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FilterSelectedIndicatorView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1, 0);
    }

    @JacocoForceIgnore
    public FilterSelectedIndicatorView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public FilterSelectedIndicatorView(Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.mPathColor = -1;
        init();
    }
}
