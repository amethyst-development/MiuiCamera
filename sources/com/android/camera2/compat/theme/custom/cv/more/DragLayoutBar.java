package com.android.camera2.compat.theme.custom.cv.more;

import A.C0589l2;
import A.S;
import A.X;
import N.a;
import Ui.g;
import Y.d;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera.ui.AbstractC1567a;
import io.reactivex.Completable;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class DragLayoutBar extends AbstractC1567a {
    private static final int FLAT_DURATION = 600;
    private static final int FOLD_DURATION = 200;
    public static final String TAG = "DragLayoutBar";
    public static final int UI_STATE_FLAT = 0;
    public static final int UI_STATE_FOLD_DOWN = -1;
    public static final int UI_STATE_FOLD_UP = 1;
    private boolean isUpAnimation;
    public float mAlpha;
    private ValueAnimator mAnimator;
    public int mBgColor;

    @UiState
    private int mCurUiState;
    private float mDegree;
    private float mExtendDimen;
    private boolean mFlatEnable;
    private Interpolator mFlatInterpolator;
    private Interpolator mFoldInterpolator;
    private float mHeight;
    private GradientDrawable mLeftDrawable;
    private float mOffset;
    private float mRadius;
    private GradientDrawable mRightDrawable;

    @UiState
    private int mTargetUiState;
    private float mWidth;
    private float mWidthMax;
    private float mWidthMin;

    public @interface UiState {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DragLayoutBar(Context context) {
        this(context, null);
    }

    private void init(Context context) {
        this.mWidthMax = context.getResources().getDimension(R.dimen.cv6);
        float dimension = context.getResources().getDimension(R.dimen.cv7);
        this.mWidthMin = dimension;
        float f10 = this.mWidthMax;
        this.mExtendDimen = f10 - dimension;
        this.mWidth = f10;
        float dimension2 = context.getResources().getDimension(R.dimen.cv4);
        this.mHeight = dimension2;
        this.mRadius = dimension2 / 2.0f;
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.mLeftDrawable = gradientDrawable;
        gradientDrawable.setSize(((int) this.mWidth) / 2, (int) this.mHeight);
        this.mLeftDrawable.setBounds(0, 0, ((int) this.mWidth) / 2, (int) this.mHeight);
        GradientDrawable gradientDrawable2 = this.mLeftDrawable;
        float f11 = this.mRadius;
        gradientDrawable2.setCornerRadii(new float[]{f11, f11, f11, f11, f11, f11, f11, f11});
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        this.mRightDrawable = gradientDrawable3;
        gradientDrawable3.setSize(((int) this.mWidth) / 2, (int) this.mHeight);
        this.mRightDrawable.setBounds(0, 0, ((int) this.mWidth) / 2, (int) this.mHeight);
        GradientDrawable gradientDrawable4 = this.mRightDrawable;
        float f12 = this.mRadius;
        gradientDrawable4.setCornerRadii(new float[]{f12, f12, f12, f12, f12, f12, f12, f12});
        updateBgColor();
        this.mFoldInterpolator = new g();
        this.mFlatInterpolator = new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.camera2.compat.theme.custom.cv.more.DragLayoutBar.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                DragLayoutBar.this.mDegree = Math.abs(20.0f * fFloatValue);
                DragLayoutBar dragLayoutBar = DragLayoutBar.this;
                dragLayoutBar.mWidth = dragLayoutBar.mWidthMax - Math.abs(DragLayoutBar.this.mExtendDimen * fFloatValue);
                if (DragLayoutBar.this.isUpAnimation) {
                    DragLayoutBar.this.mOffset = Math.abs(fFloatValue) * (-4.0f);
                } else {
                    DragLayoutBar.this.mOffset = Math.abs(fFloatValue) * 8.0f;
                }
                DragLayoutBar.this.invalidate();
            }
        });
        this.mAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.camera2.compat.theme.custom.cv.more.DragLayoutBar.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                DragLayoutBar dragLayoutBar = DragLayoutBar.this;
                dragLayoutBar.mCurUiState = dragLayoutBar.mTargetUiState;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
            }
        });
    }

    public float getTargetAlpha() {
        return this.mAlpha;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(this.mWidthMax / 2.0f, this.mLeftDrawable.getBounds().height() + this.mOffset);
        canvas.save();
        canvas.rotate(this.isUpAnimation ? 180.0f - this.mDegree : this.mDegree - 180.0f);
        this.mLeftDrawable.setSize(((int) this.mWidth) / 2, (int) this.mHeight);
        this.mLeftDrawable.setBounds(0, 0, ((int) this.mWidth) / 2, (int) this.mHeight);
        canvas.translate(-this.mRadius, (-this.mLeftDrawable.getBounds().height()) / 2.0f);
        this.mLeftDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.rotate(this.isUpAnimation ? this.mDegree : -this.mDegree);
        this.mRightDrawable.setSize(((int) this.mWidth) / 2, (int) this.mHeight);
        this.mRightDrawable.setBounds(0, 0, ((int) this.mWidth) / 2, (int) this.mHeight);
        canvas.translate(-this.mRadius, (-this.mLeftDrawable.getBounds().height()) / 2.0f);
        this.mRightDrawable.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override // com.android.camera.ui.AbstractC1567a
    public void setFlatEnable(boolean z4) {
        this.mFlatEnable = z4;
    }

    @Override // com.android.camera.ui.AbstractC1567a
    public void showWithAnim(boolean z4) {
        if (z4) {
            Completable.create(new a(this, this.mAlpha)).subscribe();
        } else {
            setVisibility(0);
        }
    }

    @Override // com.android.camera.ui.AbstractC1567a
    @UiThread
    public boolean start(@UiState int i10) {
        float fAbs;
        float f10;
        if (!this.mFlatEnable) {
            return false;
        }
        int i11 = this.mTargetUiState;
        if (i11 == i10) {
            Locale locale = Locale.ENGLISH;
            Log.w(TAG, X.g(i10, i11, "start bar animation with invalid state {", "} , and cur target state {", "}"), new Object[0]);
            return false;
        }
        this.isUpAnimation = i11 == 1 || i10 == 1;
        float f11 = 1.0f;
        float fFloatValue = this.mCurUiState == 0 ? 0.0f : 1.0f;
        this.mTargetUiState = i10;
        if (this.mAnimator.isRunning()) {
            fFloatValue = ((Float) this.mAnimator.getAnimatedValue()).floatValue();
            Log.d(TAG, S.e(fFloatValue, "cancel running animation, cur process "), new Object[0]);
            this.mAnimator.cancel();
        }
        if (i10 == 0) {
            fFloatValue = -fFloatValue;
            f11 = 0.0f;
        }
        this.mAnimator.setFloatValues(fFloatValue, f11);
        ValueAnimator valueAnimator = this.mAnimator;
        if (i10 == 0) {
            fAbs = Math.abs(f11 - fFloatValue);
            f10 = 600.0f;
        } else {
            fAbs = Math.abs(f11 - fFloatValue);
            f10 = 200.0f;
        }
        valueAnimator.setDuration((int) (fAbs * f10));
        this.mAnimator.setInterpolator(i10 == 0 ? this.mFlatInterpolator : this.mFoldInterpolator);
        Locale locale2 = Locale.ENGLISH;
        int i12 = this.mCurUiState;
        int i13 = this.mTargetUiState;
        long duration = this.mAnimator.getDuration();
        boolean z4 = this.isUpAnimation;
        StringBuilder sbB = C0589l2.b(i12, i13, "start animation with states {", "} {", "} AND duration {");
        sbB.append(duration);
        sbB.append("} , values {");
        sbB.append(fFloatValue);
        sbB.append(":");
        sbB.append(f11);
        sbB.append("} , isUp {");
        sbB.append(z4);
        sbB.append("}");
        Log.d(TAG, sbB.toString(), new Object[0]);
        this.mAnimator.start();
        return true;
    }

    @Override // com.android.camera.ui.AbstractC1567a
    public void updateBgColor() {
        this.mBgColor = d.f10231c.a(R.color.mode_select_popup_bar_color_cv, Y.a.f10219f.h());
        this.mAlpha = Color.alpha(r0) / 255.0f;
        this.mBgColor = Color.argb(255, Color.red(this.mBgColor), Color.green(this.mBgColor), Color.blue(this.mBgColor));
        setAlpha(this.mAlpha);
        this.mLeftDrawable.setColor(this.mBgColor);
        this.mRightDrawable.setColor(this.mBgColor);
        invalidate();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public DragLayoutBar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DragLayoutBar(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mCurUiState = 0;
        this.mTargetUiState = 0;
        this.mFlatEnable = true;
        init(context);
    }
}
