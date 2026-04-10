package com.android.camera2.compat.theme.custom.cv.tab;

import Ui.j;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.ui.C1578i;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class CapsuleLayoutCV extends C1578i {
    private int mExtraHeightSize;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public CapsuleLayoutCV(@NonNull Context context) {
        this(context, null);
    }

    @Override // com.android.camera.ui.C1578i, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        this.mOffset = (int) ((this.mTarget.getMeasuredWidth() * this.mProgress) / 2.0f);
        View view = this.mTarget;
        view.layout((view.getMeasuredWidth() / 2) - this.mOffset, 0, (this.mTarget.getMeasuredWidth() / 2) + this.mOffset, this.mTarget.getMeasuredHeight() + this.mExtraHeightSize);
    }

    @Override // com.android.camera.ui.C1578i, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        ensureTarget();
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        measureChild(this.mTarget, i10, i11);
        if (size > this.mTarget.getMeasuredWidth()) {
            size = this.mTarget.getMeasuredWidth();
        }
        if (size2 > this.mTarget.getMeasuredHeight()) {
            size2 = this.mTarget.getMeasuredHeight();
        }
        if (mode != 1073741824) {
            size = this.mTarget.getMeasuredWidth();
        }
        if (mode2 != 1073741824) {
            size2 = this.mTarget.getMeasuredHeight() + this.mExtraHeightSize;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // com.android.camera.ui.C1578i
    public void start() {
        if (this.mShowAnimator == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.mShowAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(500L);
            this.isAnimatorEnd = Boolean.FALSE;
            this.mShowAnimator.setInterpolator(new j() { // from class: com.android.camera2.compat.theme.custom.cv.tab.CapsuleLayoutCV.1
                @Override // Ui.j, android.animation.TimeInterpolator
                public float getInterpolation(float f10) {
                    ((C1578i) CapsuleLayoutCV.this).mProgress = super.getInterpolation(f10);
                    CapsuleLayoutCV capsuleLayoutCV = CapsuleLayoutCV.this;
                    capsuleLayoutCV.setAlpha(((C1578i) capsuleLayoutCV).mProgress);
                    if (C3594c.f29859c) {
                        ((C1578i) CapsuleLayoutCV.this).mProgress = 1.0f;
                    } else {
                        CapsuleLayoutCV.this.invalidate();
                        CapsuleLayoutCV.this.requestLayout();
                    }
                    return ((C1578i) CapsuleLayoutCV.this).mProgress;
                }
            });
            this.mShowAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.camera2.compat.theme.custom.cv.tab.CapsuleLayoutCV.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    CapsuleLayoutCV.this.setAlpha(1.0f);
                    ((C1578i) CapsuleLayoutCV.this).isAnimatorEnd = Boolean.TRUE;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    CapsuleLayoutCV.this.setVisibility(0);
                    ((C1578i) CapsuleLayoutCV.this).isAnimatorEnd = Boolean.FALSE;
                }
            });
        }
        this.mShowAnimator.start();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public CapsuleLayoutCV(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public CapsuleLayoutCV(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mExtraHeightSize = context.getResources().getDimensionPixelSize(R.dimen.cv9);
    }
}
