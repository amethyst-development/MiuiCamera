package com.android.camera.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import w7.C3594c;

/* JADX INFO: renamed from: com.android.camera.ui.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1578i extends FrameLayout {
    private static final String TAG = "CapsuleLayout";
    protected Boolean isAnimatorEnd;
    protected int mOffset;
    protected float mProgress;
    protected ValueAnimator mShowAnimator;
    protected View mTarget;
    protected int mTargetId;

    /* JADX INFO: renamed from: com.android.camera.ui.i$a */
    public class a extends Ui.g {
        public a() {
        }

        @Override // Ui.g, android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float interpolation = super.getInterpolation(f10);
            C1578i c1578i = C1578i.this;
            c1578i.mProgress = interpolation;
            c1578i.setAlpha(c1578i.mProgress);
            if (C3594c.f29859c) {
                c1578i.mProgress = 1.0f;
            } else {
                c1578i.invalidate();
                c1578i.requestLayout();
            }
            return c1578i.mProgress;
        }
    }

    /* JADX INFO: renamed from: com.android.camera.ui.i$b */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            C1578i.this.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            C1578i.this.setVisibility(0);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C1578i(@NonNull Context context) {
        this(context, null);
    }

    public void ensureTarget() {
        if (this.mTarget == null) {
            int i10 = this.mTargetId;
            if (i10 == -1) {
                throw new IllegalArgumentException("invalid target Id");
            }
            this.mTarget = findViewById(i10);
        }
        if (this.mTarget == null) {
            throw new IllegalArgumentException("fail to get target");
        }
    }

    public Boolean getAnimatorEnd() {
        return this.isAnimatorEnd;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        this.mOffset = (int) ((this.mTarget.getMeasuredWidth() * this.mProgress) / 4.0f);
        View view = this.mTarget;
        view.layout((view.getMeasuredWidth() / 4) - this.mOffset, 0, ((this.mTarget.getMeasuredWidth() * 3) / 4) + this.mOffset, this.mTarget.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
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
            size2 = this.mTarget.getMeasuredHeight();
        }
        setMeasuredDimension(size, size2);
    }

    public void setTarget(@NonNull View view) {
        this.mTarget = view;
    }

    public void start() {
        if (this.mShowAnimator == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.mShowAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(300L);
            this.mShowAnimator.setInterpolator(new a());
            this.mShowAnimator.addListener(new b());
        }
        this.mShowAnimator.start();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C1578i(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public C1578i(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mProgress = 1.0f;
        this.isAnimatorEnd = Boolean.TRUE;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Sb.i.CapsuleLayout);
        this.mTargetId = typedArrayObtainStyledAttributes.getResourceId(Sb.i.CapsuleLayout_target, -1);
        typedArrayObtainStyledAttributes.recycle();
    }
}
