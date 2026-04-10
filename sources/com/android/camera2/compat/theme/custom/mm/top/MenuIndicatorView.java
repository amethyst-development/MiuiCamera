package com.android.camera2.compat.theme.custom.mm.top;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.provider.Settings;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import miuix.animation.utils.EaseManager;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"AppCompatCustomView"})
public class MenuIndicatorView extends ImageView {
    public static final int ARROW_DOWN = 2;
    public static final int ARROW_DOWN_2_UP = 4;
    public static final int ARROW_UP = 1;
    public static final int ARROW_UP_2_DOWN = 3;
    private static final String TAG = "MenuIndicatorView";
    private double lenA;
    private double mAngle;
    private int mCenterX;
    private int mCenterY;
    private ValueAnimator mDownValues;
    private int mDuration;
    private int mLeftStartY;
    private int mLeftX;
    private int mLeftY;
    private Paint mPaint;
    private int mRightStartY;
    private int mRightX;
    private int mRightY;
    private int mState;
    private ValueAnimator mUpValues;
    private int mVertexEndY;
    private int mVertexStartY;
    private int mVertexX;
    private int mVertexY;
    private double tan;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public MenuIndicatorView(Context context) {
        super(context);
        this.mState = 2;
        this.mAngle = 90.0d;
        this.mDuration = 300;
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getArrowStateDesc(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "null" : "ARROW_DOWN_2_UP" : "ARROW_UP_2_DOWN" : "ARROW_DOWN" : "ARROW_UP";
    }

    private void init() {
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setStrokeWidth(4.0f);
        this.mPaint.setStrokeCap(Paint.Cap.SQUARE);
        refreshPaintColor();
        this.tan = Math.tan(((this.mAngle / 2.0d) / 180.0d) * 3.141592653589793d);
        int dimension = (int) getResources().getDimension(R.dimen.dn2);
        try {
        } catch (Exception e) {
            Log.w("DisplayHelper", A.W.d(e, "Failed to read KEY_SCREEN_ZOOM_LEVEL settings "), new Object[0]);
        }
        boolean z4 = Settings.System.getInt(getContext().getContentResolver(), "key_screen_zoom_level") > 1;
        setPadding(z4 ? 0 : dimension, dimension, z4 ? 0 : dimension, dimension);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$update$0(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        this.mVertexY = this.mVertexStartY - iIntValue;
        this.mLeftY = this.mLeftStartY + iIntValue;
        this.mRightY = this.mRightStartY + iIntValue;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$update$1(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        this.mVertexY = this.mVertexStartY + iIntValue;
        this.mLeftY = this.mLeftStartY - iIntValue;
        this.mRightY = this.mRightStartY - iIntValue;
        invalidate();
    }

    @JacocoForceIgnore
    private void refreshPaintColor() {
        int i10 = this.mState;
        if (i10 == 1) {
            this.mPaint.setColor(com.android.camera.data.data.o.x());
        } else if (i10 == 2) {
            this.mPaint.setColor(Y.d.f10231c.a(R.color.top_bar_menu_indicator_text_color_mm, Y.a.f10219f.j()));
        }
    }

    private void update() {
        int i10 = 1;
        int i11 = 3;
        int i12 = this.mState;
        if (i12 == 1) {
            this.mState = 3;
            int i13 = (int) (((double) this.mCenterY) + this.lenA);
            this.mVertexEndY = i13;
            int i14 = this.mVertexY;
            this.mVertexStartY = i14;
            this.mLeftStartY = this.mLeftY;
            this.mRightStartY = this.mRightY;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i13 - i14);
            this.mDownValues = valueAnimatorOfInt;
            valueAnimatorOfInt.setInterpolator(EaseManager.getInterpolator(-2, 0.9f, 0.3f));
            this.mDownValues.setDuration(this.mDuration);
            this.mDownValues.addUpdateListener(new com.android.camera.ui.A(this, i10));
            this.mDownValues.addListener(new AnimatorListenerAdapter() { // from class: com.android.camera2.compat.theme.custom.mm.top.MenuIndicatorView.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    super.onAnimationCancel(animator);
                    MenuIndicatorView.this.mState = 2;
                    MenuIndicatorView.this.setEnabled(true);
                    StringBuilder sb2 = new StringBuilder("onAnimationCancel: ");
                    MenuIndicatorView menuIndicatorView = MenuIndicatorView.this;
                    sb2.append(menuIndicatorView.getArrowStateDesc(menuIndicatorView.mState));
                    Log.d(MenuIndicatorView.TAG, sb2.toString(), new Object[0]);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    MenuIndicatorView.this.mState = 2;
                    MenuIndicatorView.this.setEnabled(true);
                    StringBuilder sb2 = new StringBuilder("onAnimationEnd: ");
                    MenuIndicatorView menuIndicatorView = MenuIndicatorView.this;
                    sb2.append(menuIndicatorView.getArrowStateDesc(menuIndicatorView.mState));
                    Log.d(MenuIndicatorView.TAG, sb2.toString(), new Object[0]);
                }
            });
            this.mDownValues.start();
            Log.d(TAG, "update: " + getArrowStateDesc(this.mState), new Object[0]);
            return;
        }
        if (i12 == 2) {
            this.mState = 4;
            int i15 = (int) (((double) this.mCenterY) - this.lenA);
            this.mVertexEndY = i15;
            int i16 = this.mVertexY;
            this.mVertexStartY = i16;
            this.mLeftStartY = this.mLeftY;
            this.mRightStartY = this.mRightY;
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, i16 - i15);
            this.mUpValues = valueAnimatorOfInt2;
            valueAnimatorOfInt2.setInterpolator(EaseManager.getInterpolator(-2, 0.9f, 0.3f));
            this.mUpValues.setDuration(this.mDuration);
            this.mUpValues.addUpdateListener(new N0.a(this, i11));
            this.mUpValues.addListener(new AnimatorListenerAdapter() { // from class: com.android.camera2.compat.theme.custom.mm.top.MenuIndicatorView.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    super.onAnimationCancel(animator);
                    MenuIndicatorView.this.mState = 1;
                    MenuIndicatorView.this.setEnabled(true);
                    StringBuilder sb2 = new StringBuilder("onAnimationCancel: ");
                    MenuIndicatorView menuIndicatorView = MenuIndicatorView.this;
                    sb2.append(menuIndicatorView.getArrowStateDesc(menuIndicatorView.mState));
                    Log.d(MenuIndicatorView.TAG, sb2.toString(), new Object[0]);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    MenuIndicatorView.this.mState = 1;
                    MenuIndicatorView.this.setEnabled(true);
                    StringBuilder sb2 = new StringBuilder("onAnimationEnd: ");
                    MenuIndicatorView menuIndicatorView = MenuIndicatorView.this;
                    sb2.append(menuIndicatorView.getArrowStateDesc(menuIndicatorView.mState));
                    Log.d(MenuIndicatorView.TAG, sb2.toString(), new Object[0]);
                }
            });
            this.mUpValues.start();
            Log.d(TAG, "update: " + getArrowStateDesc(this.mState), new Object[0]);
            return;
        }
        if (i12 == 3) {
            this.mDownValues.cancel();
            this.mState = 2;
            Log.d(TAG, "update: " + getArrowStateDesc(this.mState), new Object[0]);
            update();
            setEnabled(true);
            return;
        }
        if (i12 != 4) {
            return;
        }
        this.mState = 1;
        this.mUpValues.cancel();
        Log.d(TAG, "update: " + getArrowStateDesc(this.mState), new Object[0]);
        update();
        setEnabled(true);
    }

    public void collapse() {
        if (this.mState == 2) {
            return;
        }
        setEnabled(false);
        Log.d(TAG, "collapse: " + getArrowStateDesc(this.mState), new Object[0]);
        update();
    }

    public void expand() {
        if (this.mState == 1) {
            return;
        }
        setEnabled(false);
        Log.d(TAG, "expand: " + getArrowStateDesc(this.mState), new Object[0]);
        update();
    }

    public boolean isExpanding() {
        int i10 = this.mState;
        return i10 == 1 || i10 == 4;
    }

    @Override // android.widget.ImageView, android.view.View
    @JacocoForceIgnore
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        refreshPaintColor();
        this.mCenterX = getWidth() / 2;
        this.mCenterY = getHeight() / 2;
        double dimension = (int) getResources().getDimension(R.dimen.dna);
        this.lenA = dimension;
        double dRound = Math.round(dimension * this.tan);
        int i10 = this.mState;
        if (i10 == 2) {
            int i11 = this.mCenterX;
            this.mVertexX = i11;
            int i12 = this.mCenterY;
            double d = this.lenA;
            int i13 = (int) (((double) i12) + d);
            this.mVertexY = i13;
            int i14 = (int) (dRound * 2.0d);
            int i15 = i11 - i14;
            this.mLeftX = i15;
            int i16 = (int) (((double) i12) - d);
            this.mLeftY = i16;
            this.mRightX = i14 + i11;
            this.mRightY = (int) (((double) i12) - d);
            canvas.drawLine(i15, i16, i11, i13, this.mPaint);
            canvas.drawLine(this.mVertexX, this.mVertexY, this.mRightX, this.mRightY, this.mPaint);
            return;
        }
        if (i10 != 1) {
            if (i10 == 3) {
                this.mPaint.setColor(Y.d.f10231c.a(R.color.top_bar_menu_indicator_text_color_mm, Y.a.f10219f.j()));
                canvas.drawLine(this.mLeftX, this.mLeftY, this.mVertexX, this.mVertexY, this.mPaint);
                canvas.drawLine(this.mVertexX, this.mVertexY, this.mRightX, this.mRightY, this.mPaint);
                return;
            } else {
                if (i10 == 4) {
                    this.mPaint.setColor(com.android.camera.data.data.o.x());
                    canvas.drawLine(this.mLeftX, this.mLeftY, this.mVertexX, this.mVertexY, this.mPaint);
                    canvas.drawLine(this.mVertexX, this.mVertexY, this.mRightX, this.mRightY, this.mPaint);
                    return;
                }
                return;
            }
        }
        int i17 = this.mCenterX;
        this.mVertexX = i17;
        int i18 = this.mCenterY;
        double d10 = this.lenA;
        int i19 = (int) (((double) i18) - d10);
        this.mVertexY = i19;
        int i20 = (int) (dRound * 2.0d);
        int i21 = i17 - i20;
        this.mLeftX = i21;
        int i22 = (int) (((double) i18) + d10);
        this.mLeftY = i22;
        this.mRightX = i20 + i17;
        this.mRightY = (int) (((double) i18) + d10);
        canvas.drawLine(i21, i22, i17, i19, this.mPaint);
        canvas.drawLine(this.mVertexX, this.mVertexY, this.mRightX, this.mRightY, this.mPaint);
    }

    public void refreshTheme(int i10) {
        GradientDrawable gradientDrawable = (GradientDrawable) getDrawable();
        gradientDrawable.setColor(i10);
        setImageDrawable(gradientDrawable);
        refreshPaintColor();
        invalidate();
    }

    public void setState(int i10) {
        if (this.mState == i10) {
            return;
        }
        ValueAnimator valueAnimator = this.mUpValues;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mUpValues.cancel();
        }
        ValueAnimator valueAnimator2 = this.mDownValues;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.mDownValues.cancel();
        }
        this.mState = i10;
        refreshPaintColor();
        invalidate();
        Log.d(TAG, "setState: " + getArrowStateDesc(this.mState), new Object[0]);
    }

    @JacocoForceIgnore
    public MenuIndicatorView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mState = 2;
        this.mAngle = 90.0d;
        this.mDuration = 300;
        init();
    }

    @JacocoForceIgnore
    public MenuIndicatorView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mState = 2;
        this.mAngle = 90.0d;
        this.mDuration = 300;
        init();
    }
}
