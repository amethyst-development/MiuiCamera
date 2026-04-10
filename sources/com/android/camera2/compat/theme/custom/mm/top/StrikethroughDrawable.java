package com.android.camera2.compat.theme.custom.mm.top;

import A.C0542c0;
import A.RunnableC0621s0;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.IStrikethrough;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class StrikethroughDrawable implements IStrikethrough {
    private static final int ANGLE = 45;
    private static final int STRIKETHROUGH_DURATION = 300;
    private static final String TAG = "StrikethroughDrawable";
    private final float PAINT_SHADOW_STROKE_WIDTH;
    private final float PAINT_STROKE_WIDTH;
    private final View mBindView;
    private float mChangeX;
    private float mChangeY;
    private float mEndX;
    private float mEndY;
    private final Handler mHandler;
    private final Paint mPaint;
    private final Paint mPaintShadow;
    private float mStartX;
    private float mStartY;
    private final float mStrikethroughLength;
    private ValueAnimator mValueAnimator;

    public StrikethroughDrawable(@NonNull View view) {
        float dimension = view.getContext().getResources().getDimension(R.dimen.dn5);
        this.PAINT_STROKE_WIDTH = dimension;
        float dimension2 = view.getContext().getResources().getDimension(R.dimen.dn4);
        this.PAINT_SHADOW_STROKE_WIDTH = dimension2;
        this.mStrikethroughLength = view.getContext().getResources().getDimension(R.dimen.dn3);
        this.mBindView = view;
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(dimension);
        paint.setStyle(Paint.Style.STROKE);
        Paint paint2 = new Paint();
        this.mPaintShadow = paint2;
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(dimension2);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.mHandler = new Handler(Looper.myLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showStrikethrough$0(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f10 = this.mStartX;
        this.mChangeX = C0542c0.d(this.mEndX, f10, fFloatValue, f10);
        float f11 = this.mStartY;
        this.mChangeY = C0542c0.d(this.mEndY, f11, fFloatValue, f11);
        this.mBindView.invalidate();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.IStrikethrough
    public void drawStrikethrough(Canvas canvas, ColorFilter colorFilter) {
        if (this.mEndX == 0.0f && this.mEndY == 0.0f) {
            return;
        }
        canvas.drawLine(this.mStartX, this.mStartY, this.mChangeX, this.mChangeY, this.mPaintShadow);
        this.mPaint.setColorFilter(colorFilter);
        canvas.drawLine(this.mStartX, this.mStartY, this.mChangeX, this.mChangeY, this.mPaint);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.IStrikethrough
    public void init() {
        double radians = Math.toRadians(45.0d);
        float fSin = (float) (Math.sin(radians) * ((double) this.mStrikethroughLength));
        float fCos = (float) (Math.cos(radians) * ((double) this.mStrikethroughLength));
        float dimension = this.mBindView.getResources().getDimension(R.dimen.dn9);
        float dimension2 = this.mBindView.getResources().getDimension(R.dimen.dn9);
        float f10 = dimension / 2.0f;
        float f11 = fCos / 2.0f;
        float f12 = f10 - f11;
        this.mStartX = f12;
        float f13 = dimension2 / 2.0f;
        float f14 = fSin / 2.0f;
        float f15 = f13 - f14;
        this.mStartY = f15;
        this.mChangeX = f12;
        this.mChangeY = f15;
        this.mEndX = f10 + f11;
        this.mEndY = f13 + f14;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.IStrikethrough
    public void reset() {
        Log.d(TAG, "reset", new Object[0]);
        ValueAnimator valueAnimator = this.mValueAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mValueAnimator.cancel();
        }
        this.mChangeX = this.mStartX;
        this.mChangeY = this.mStartY;
        this.mBindView.setClickable(true);
        this.mBindView.invalidate();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.IStrikethrough
    public void showStrikethrough(final IStrikethrough.IStrikethroughCallable iStrikethroughCallable, final int i10) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mValueAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new com.android.camera.ui.B(this, 1));
        this.mValueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.camera2.compat.theme.custom.mm.top.StrikethroughDrawable.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                IStrikethrough.IStrikethroughCallable iStrikethroughCallable2 = iStrikethroughCallable;
                if (iStrikethroughCallable2 != null) {
                    iStrikethroughCallable2.onShowEnd();
                    StrikethroughDrawable strikethroughDrawable = StrikethroughDrawable.this;
                    strikethroughDrawable.mChangeX = strikethroughDrawable.mStartX;
                    StrikethroughDrawable strikethroughDrawable2 = StrikethroughDrawable.this;
                    strikethroughDrawable2.mChangeY = strikethroughDrawable2.mStartY;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                IStrikethrough.IStrikethroughCallable iStrikethroughCallable2 = iStrikethroughCallable;
                if (iStrikethroughCallable2 != null) {
                    if (i10 <= 0) {
                        iStrikethroughCallable2.onShowEnd();
                        return;
                    }
                    Handler handler = StrikethroughDrawable.this.mHandler;
                    IStrikethrough.IStrikethroughCallable iStrikethroughCallable3 = iStrikethroughCallable;
                    Objects.requireNonNull(iStrikethroughCallable3);
                    handler.postDelayed(new RunnableC0621s0(iStrikethroughCallable3, 21), i10);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                StrikethroughDrawable.this.mBindView.setClickable(false);
            }
        });
        this.mValueAnimator.setDuration(300L);
        this.mValueAnimator.start();
    }
}
