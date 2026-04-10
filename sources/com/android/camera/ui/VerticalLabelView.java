package com.android.camera.ui;

import A.C0644w3;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public class VerticalLabelView extends AppCompatTextView {
    public static final int ORIENTATION_DOWN_TO_UP = 1;
    public static final int ORIENTATION_LEFT_TO_RIGHT = 2;
    public static final int ORIENTATION_RIGHT_TO_LEFT = 3;
    public static final int ORIENTATION_UP_TO_DOWN = 0;
    private static final String TAG = "VerticalLabelView";
    private int direction;
    Path path;
    Rect textBounds;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VerticalLabelView(Context context) {
        super(context);
        this.textBounds = new Rect();
        this.path = new Path();
        this.direction = 2;
    }

    private static float getTextMetricsHeight(Paint paint) {
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        return (fontMetrics.bottom - fontMetrics.top) + fontMetrics.leading;
    }

    private int measureHeight(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode != 1073741824) {
            int compoundPaddingRight = getCompoundPaddingRight() + getCompoundPaddingLeft() + this.textBounds.width();
            size = mode == Integer.MIN_VALUE ? Math.min(compoundPaddingRight, size) : compoundPaddingRight;
        }
        Log.d(TAG, C0644w3.i("measureHeight: ", size), new Object[0]);
        return size;
    }

    private int measureWidth(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode != 1073741824) {
            int compoundPaddingBottom = getCompoundPaddingBottom() + getCompoundPaddingTop() + ((int) getTextMetricsHeight(getPaint()));
            size = mode == Integer.MIN_VALUE ? Math.min(compoundPaddingBottom, size) : compoundPaddingBottom;
        }
        Log.d(TAG, C0644w3.i("measureWidth: ", size), new Object[0]);
        return size;
    }

    public int getDirection() {
        return this.direction;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        this.path.reset();
        int i10 = this.direction;
        if (i10 == 0) {
            int width = (getWidth() - this.textBounds.height()) >> 1;
            int height = (getHeight() - this.textBounds.width()) >> 1;
            int width2 = (getWidth() - this.textBounds.height()) >> 1;
            int iWidth = (this.textBounds.width() + getHeight()) >> 1;
            this.path.moveTo(width, height);
            this.path.lineTo(width2, iWidth);
        } else if (i10 == 1) {
            int iHeight = (this.textBounds.height() + getWidth()) >> 1;
            int iWidth2 = (this.textBounds.width() + getHeight()) >> 1;
            int iHeight2 = (this.textBounds.height() + getWidth()) >> 1;
            int height2 = (getHeight() - this.textBounds.width()) >> 1;
            this.path.moveTo(iHeight, iWidth2);
            this.path.lineTo(iHeight2, height2);
        } else if (i10 == 2) {
            int width3 = (getWidth() - this.textBounds.width()) >> 1;
            int iHeight3 = (this.textBounds.height() + getHeight()) >> 1;
            int iWidth3 = (this.textBounds.width() + getWidth()) >> 1;
            int iHeight4 = (this.textBounds.height() + getHeight()) >> 1;
            this.path.moveTo(width3, iHeight3);
            this.path.lineTo(iWidth3, iHeight4);
        } else if (i10 == 3) {
            int iWidth4 = (this.textBounds.width() + getWidth()) >> 1;
            int height3 = (getHeight() - this.textBounds.height()) >> 1;
            int width4 = (getWidth() - this.textBounds.width()) >> 1;
            int height4 = (getHeight() - this.textBounds.height()) >> 1;
            this.path.moveTo(iWidth4, height3);
            this.path.lineTo(width4, height4);
        }
        getPaint().setColor(getCurrentTextColor());
        canvas.drawTextOnPath(getText().toString(), this.path, 0.0f, 0.0f, getPaint());
        canvas.restore();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        getPaint().getTextBounds(getText().toString(), 0, getText().length(), this.textBounds);
        int i12 = this.direction;
        if (i12 == 2 || i12 == 3) {
            setMeasuredDimension(measureHeight(i10), measureWidth(i11));
        } else if (i12 == 0 || i12 == 1) {
            setMeasuredDimension(measureWidth(i10), measureHeight(i11));
        }
    }

    public void setDirection(int i10) {
        this.direction = i10;
        requestLayout();
        invalidate();
    }

    public VerticalLabelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.textBounds = new Rect();
        this.path = new Path();
        this.direction = 2;
    }

    public VerticalLabelView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.textBounds = new Rect();
        this.path = new Path();
        this.direction = 2;
    }
}
