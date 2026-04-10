package com.android.camera.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.android.camera.ui.StrokeMarqueeTextView;

/* JADX INFO: loaded from: classes2.dex */
public class StrokeMarqueeTextView extends StrokeAdaptiveTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f16632a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16633c;
    public CharSequence d;
    public float e;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte f16634a = 0;
        public final float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f16635c;
        public float d;
        public float e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f16636f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f16637g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f16638h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public ValueAnimator f16639i;

        public a(float f10) {
            this.b = f10 * 0.03f;
        }
    }

    public StrokeMarqueeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        init(context, attributeSet);
        this.f16632a = new a(getResources().getDisplayMetrics().density);
        this.b = Xb.I.b(getContext());
    }

    private float getEllipsizedTextWidth() {
        if (this.e == 0.0f) {
            this.e = getTextWidth(this.d);
        }
        return this.e;
    }

    public final void a(Canvas canvas, CharSequence charSequence) {
        if (canvas == null || charSequence == null || charSequence.length() == 0) {
            return;
        }
        canvas.drawText(charSequence, 0, charSequence.length(), getCompoundPaddingLeft(), getBaseline(), this.mStrokePaint);
        canvas.drawText(charSequence, 0, charSequence.length(), getCompoundPaddingLeft(), getBaseline(), getPaint());
    }

    @Override // com.android.camera.ui.StrokeAdaptiveTextView
    public final int getHeightMeasureSpec(int i10) {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return View.MeasureSpec.makeMeasureSpec((int) (this.mStrokePaint.getStrokeWidth() + getCompoundPaddingBottom() + getCompoundPaddingTop() + (fontMetrics.descent - fontMetrics.top)), 1073741824);
    }

    @Override // android.widget.TextView, android.view.View
    public float getLeftFadingEdgeStrength() {
        a aVar = this.f16632a;
        if (aVar.f16634a == 0) {
            return super.getLeftFadingEdgeStrength();
        }
        float f10 = aVar.f16638h;
        if (f10 <= aVar.f16637g) {
            return f10 / getHorizontalFadingEdgeLength();
        }
        return 0.0f;
    }

    @Override // android.widget.TextView, android.view.View
    public float getRightFadingEdgeStrength() {
        a aVar = this.f16632a;
        return aVar.f16634a == 0 ? super.getRightFadingEdgeStrength() : (aVar.d - aVar.f16638h) / getHorizontalFadingEdgeLength();
    }

    public float getViewWidth() {
        return this.f16633c;
    }

    @Override // com.android.camera.ui.StrokeAdaptiveTextView
    public final int getWidthMeasureSpec(int i10, float f10) {
        return f10 == 0.0f ? i10 : View.MeasureSpec.makeMeasureSpec(this.f16633c, 1073741824);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setMarquee(false);
    }

    @Override // com.android.camera.ui.StrokeAdaptiveTextView, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        getPaint().setColor(getCurrentTextColor());
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        a aVar = this.f16632a;
        boolean z4 = aVar.f16634a == 2;
        boolean z7 = this.b;
        if (z4) {
            canvas.translate(z7 ? aVar.f16638h - (getTextWidth() - this.f16633c) : -aVar.f16638h, 0.0f);
        } else {
            canvas.translate(z7 ? aVar.f16638h - (getEllipsizedTextWidth() - this.f16633c) : -aVar.f16638h, 0.0f);
        }
        if (aVar.f16634a == 2) {
            a(canvas, this.mText);
        } else {
            a(canvas, this.d);
        }
        if (aVar.f16634a == 2 && aVar.f16638h > aVar.e) {
            canvas.translate(z7 ? -aVar.f16636f : aVar.f16636f, 0.0f);
            a(canvas, this.mText);
        }
        canvas.restore();
    }

    @Override // com.android.camera.ui.StrokeAdaptiveTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (getTextWidth() == 0.0f) {
            super.onMeasure(i10, i11);
            this.f16633c = getMeasuredWidth();
        } else {
            this.f16633c = View.MeasureSpec.getSize(i10);
            super.onMeasure(i10, i11);
        }
    }

    @Override // android.widget.TextView
    public final boolean setFrame(int i10, int i11, int i12, int i13) {
        if (this.d == null) {
            this.d = TextUtils.ellipsize(this.mText, this.mStrokePaint, ((this.f16633c - getCompoundPaddingRight()) - getCompoundPaddingLeft()) - this.mStrokePaint.getStrokeWidth(), TextUtils.TruncateAt.END);
        }
        setMarquee(true);
        return super.setFrame(i10, i11, i12, i13);
    }

    public void setMarquee(boolean z4) {
        ValueAnimator valueAnimator;
        TextPaint textPaint;
        final a aVar = this.f16632a;
        if (aVar != null) {
            if ((!(aVar.f16634a == 0)) == z4) {
                return;
            }
        }
        if (!z4) {
            setHorizontalFadingEdgeEnabled(false);
            if (aVar.f16634a == 0 || (valueAnimator = aVar.f16639i) == null) {
                return;
            }
            valueAnimator.cancel();
            return;
        }
        CharSequence charSequence = this.mText;
        if (charSequence == null || this.d == null || (textPaint = this.mStrokePaint) == null) {
            return;
        }
        float fMeasureText = textPaint.measureText(charSequence, 0, charSequence.length());
        TextPaint textPaint2 = this.mStrokePaint;
        CharSequence charSequence2 = this.d;
        float fMeasureText2 = textPaint2.measureText(charSequence2, 0, charSequence2.length());
        if (isSelected() && aVar.f16634a == 0 && fMeasureText != fMeasureText2) {
            setHorizontalFadingEdgeEnabled(true);
            if (getLayout() != null) {
                aVar.f16634a = (byte) 1;
                aVar.f16638h = 0.0f;
                float textWidth = getTextWidth();
                float viewWidth = getViewWidth();
                float f10 = 0.33333334f * viewWidth;
                float f11 = (textWidth - viewWidth) + f10;
                aVar.e = f11;
                float f12 = f11 + viewWidth;
                aVar.f16635c = f12;
                aVar.f16636f = f10 + textWidth;
                aVar.f16637g = (viewWidth * 0.16666667f) + textWidth;
                aVar.d = f11 + textWidth + textWidth;
                ValueAnimator valueAnimator2 = aVar.f16639i;
                if (valueAnimator2 == null) {
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    } else {
                        float f13 = aVar.b;
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, (f13 * 1200.0f) + f12);
                        aVar.f16639i = valueAnimatorOfFloat;
                        valueAnimatorOfFloat.setDuration((long) ((aVar.f16635c / f13) + 1200.0f));
                        aVar.f16639i.setStartDelay(1200L);
                        aVar.f16639i.setInterpolator(new LinearInterpolator());
                        aVar.f16639i.setRepeatCount(-1);
                        aVar.f16639i.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.camera.ui.n0
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                                StrokeMarqueeTextView.a aVar2 = aVar;
                                aVar2.getClass();
                                float fFloatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                aVar2.f16638h = fFloatValue;
                                if (fFloatValue > aVar2.f16635c) {
                                    return;
                                }
                                this.invalidate();
                            }
                        });
                        aVar.f16639i.addListener(new o0(aVar, this));
                        aVar.f16639i.start();
                    }
                }
                aVar.f16639i.start();
            }
        }
    }
}
