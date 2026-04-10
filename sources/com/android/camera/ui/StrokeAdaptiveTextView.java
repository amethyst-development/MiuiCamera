package com.android.camera.ui;

import A.E3;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public class StrokeAdaptiveTextView extends AdaptiveTextView {
    private static final String TAG = "StrokeAdaptiveTextView";
    protected boolean isOnlyShowIcon;
    protected float mDrawnStartX;
    protected float mDrawnStartY;
    private boolean mEnableStroke;
    protected int mGravity;
    protected TextPaint mStrokePaint;
    protected float mStrokeWidth;
    protected CharSequence mText;
    private float mTextWidth;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public StrokeAdaptiveTextView(Context context) {
        this(context, null, 0);
    }

    private void updateDrawnStart() {
        if (getIncludeFontPadding()) {
            this.mDrawnStartX = (this.mStrokeWidth / 2.0f) + getCompoundPaddingLeft();
        } else {
            this.mDrawnStartX = getCompoundPaddingLeft();
        }
        int i10 = this.mGravity;
        if ((i10 & 17) != 0) {
            this.mDrawnStartY = ((getHeight() - getLineHeight()) / 2.0f) + getBaseline() + this.mStrokeWidth;
        } else if ((i10 & 80) != 0) {
            this.mDrawnStartY = getBaseline() + this.mStrokeWidth;
        } else {
            this.mDrawnStartY = getBaseline();
        }
    }

    public int getHeightMeasureSpec(int i10) {
        return i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public float getTextWidth() {
        if (this.mTextWidth == 0.0f) {
            this.mTextWidth = getTextWidth(this.mText);
        }
        return this.mTextWidth;
    }

    public int getWidthMeasureSpec(int i10, float f10) {
        return View.MeasureSpec.makeMeasureSpec((int) (f10 + 1.0f), 1073741824);
    }

    public void init(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E3.StrokeAdaptiveTextView);
        this.mStrokeWidth = typedArrayObtainStyledAttributes.getDimension(1, context.getResources().getDimensionPixelSize(R.dimen.bf7));
        int color = typedArrayObtainStyledAttributes.getColor(0, context.getColor(R.color.alpha24_black));
        typedArrayObtainStyledAttributes.recycle();
        initStrokePaint(color);
    }

    public void initStrokePaint(int i10) {
        TextPaint textPaint = new TextPaint(getPaint());
        this.mStrokePaint = textPaint;
        textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.mStrokePaint.setColor(i10);
        this.mStrokePaint.setStrokeWidth(this.mStrokeWidth);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.isOnlyShowIcon) {
            super.onDraw(canvas);
            return;
        }
        if (this.mEnableStroke) {
            CharSequence charSequence = this.mText;
            canvas.drawText(charSequence, 0, charSequence.length(), this.mDrawnStartX, this.mDrawnStartY, this.mStrokePaint);
        }
        getPaint().setColor(getCurrentTextColor());
        CharSequence charSequence2 = this.mText;
        canvas.drawText(charSequence2, 0, charSequence2.length(), this.mDrawnStartX, this.mDrawnStartY, getPaint());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
        updateDrawnStart();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.isOnlyShowIcon) {
            super.onMeasure(i10, i11);
            return;
        }
        TextPaint textPaint = this.mStrokePaint;
        if (textPaint != null) {
            textPaint.setTextSize(getPaint().getTextSize());
        }
        float textWidth = getTextWidth(this.mText);
        if (textWidth == 0.0f) {
            super.onMeasure(i10, i11);
        } else {
            super.onMeasure(getWidthMeasureSpec(i10, textWidth), getHeightMeasureSpec(i11));
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        this.mText = charSequence;
    }

    public void setEnableStroke(boolean z4) {
        this.mEnableStroke = z4;
    }

    @Override // android.widget.TextView
    public void setGravity(int i10) {
        this.mGravity = i10;
    }

    @Override // android.widget.TextView
    public void setTypeface(@Nullable Typeface typeface) {
        TextPaint textPaint = this.mStrokePaint;
        if (textPaint != null && textPaint.getTypeface() != typeface) {
            this.mStrokePaint.setTypeface(typeface);
        }
        super.setTypeface(typeface);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public StrokeAdaptiveTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StrokeAdaptiveTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mEnableStroke = true;
        init(context, attributeSet);
    }

    public float getTextWidth(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        if (getIncludeFontPadding()) {
            return this.mStrokePaint.getStrokeWidth() + getPaint().measureText(charSequence.toString()) + getCompoundPaddingLeft() + getCompoundPaddingRight();
        }
        return getPaint().measureText(charSequence.toString()) + getCompoundPaddingLeft() + getCompoundPaddingRight();
    }
}
