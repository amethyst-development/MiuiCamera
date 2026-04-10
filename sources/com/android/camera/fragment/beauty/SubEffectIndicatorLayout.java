package com.android.camera.fragment.beauty;

import A.C0542c0;
import A.C0628t2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.ui.ColorImageView;
import com.xiaomi.onetrack.util.ab;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SubEffectIndicatorLayout extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f13662m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t f13663a;
    public List<H> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13664c;
    public int d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ValueAnimator f13665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f13666g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f13667h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f13668i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArgbEvaluator f13669j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f13670k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f13671l;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f13672a;

        public a(int i10) {
            this.f13672a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        @JacocoForceIgnore
        public final void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            SubEffectIndicatorLayout.this.c(this.f13672a, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            SubEffectIndicatorLayout.this.f13664c = this.f13672a;
        }
    }

    public SubEffectIndicatorLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13664c = -1;
        this.e = -1.0f;
        setWillNotDraw(false);
        Paint paint = new Paint(1);
        this.f13666g = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint paint2 = new Paint(1);
        this.f13667h = paint2;
        paint2.setStyle(style);
        this.f13668i = context.getResources().getDimensionPixelSize(R.dimen.bcf);
        this.f13669j = new ArgbEvaluator();
        this.f13671l = context.getColor(R.color.white);
        this.f13670k = com.android.camera.data.data.o.x();
    }

    public final void a(ColorImageView colorImageView, int i10, boolean z4) {
        colorImageView.setContentDescription(getContext().getString(R.string.f21) + ab.b + getContext().getString(i10));
        if (z4 && C0628t2.f402f.d) {
            colorImageView.postDelayed(new Be.f(8, this, colorImageView), 100L);
        }
    }

    public final void b(int i10, int i11) {
        if (getChildAt(i10) instanceof ColorImageView) {
            ((ColorImageView) getChildAt(i10)).setColorAndRefresh(i11);
        }
    }

    public final void c(final int i10, boolean z4) {
        if (this.f13664c != i10) {
            ValueAnimator valueAnimator = this.f13665f;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f13665f.cancel();
            }
            int height = getHeight() * this.f13664c;
            int i11 = this.f13664c;
            int i12 = this.f13668i;
            final float height2 = (getHeight() / 2.0f) + (i11 * i12) + height;
            final float height3 = (getHeight() / 2.0f) + (i12 * i10) + (getHeight() * i10);
            int i13 = this.f13671l;
            if (!z4) {
                b(this.f13664c, i13);
                b(i10, this.f13670k);
                this.f13664c = i10;
                return;
            }
            b(this.f13664c, i13);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f13665f = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(250L);
            this.f13665f.setInterpolator(new Ui.j());
            this.f13665f.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.camera.fragment.beauty.G
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    int i14 = SubEffectIndicatorLayout.f13662m;
                    SubEffectIndicatorLayout subEffectIndicatorLayout = this.f13635a;
                    subEffectIndicatorLayout.getClass();
                    float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f10 = height3;
                    float f11 = height2;
                    subEffectIndicatorLayout.e = C0542c0.d(f10, f11, fFloatValue, f11);
                    subEffectIndicatorLayout.b(i10, ((Integer) subEffectIndicatorLayout.f13669j.evaluate(fFloatValue, Integer.valueOf(subEffectIndicatorLayout.f13671l), Integer.valueOf(subEffectIndicatorLayout.f13670k))).intValue());
                    subEffectIndicatorLayout.invalidate();
                }
            });
            this.f13665f.addListener(new a(i10));
            this.f13665f.start();
        }
    }

    public int getIndicatorCount() {
        List<H> list = this.b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<View> getRotateViews() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            arrayList.add(getChildAt(i10));
        }
        return arrayList;
    }

    public List<H> getSubEffectUIS() {
        return this.b;
    }

    public View getView() {
        return this;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        H h10 = (H) view.getTag();
        if (TextUtils.isEmpty(h10.f13637a) || !(view instanceof ColorImageView)) {
            return;
        }
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            ColorImageView colorImageView = (ColorImageView) getChildAt(i10);
            if (colorImageView == view) {
                c(i10, true);
                a(colorImageView, h10.d, true);
            }
        }
        invalidate();
        t tVar = this.f13663a;
        if (tVar != null) {
            ((BaseTemplateFragment) tVar).Di(h10, 1);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d == -1) {
            this.d = getChildAt(this.f13664c).getWidth();
        }
        if (this.e == -1.0f) {
            this.e = (getHeight() / 2.0f) + (this.f13668i * this.f13664c) + (getHeight() * this.f13664c);
        }
        canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), getHeight() / 2.0f, getHeight() / 2.0f, this.f13666g);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            if (i10 == this.f13664c) {
                canvas.drawCircle(this.e, getHeight() / 2.0f, getHeight() / 2.0f, this.f13667h);
            }
        }
        super.onDraw(canvas);
    }

    public void setCheck(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            ColorImageView colorImageView = (ColorImageView) getChildAt(i10);
            if (colorImageView.getTag() != null) {
                H h10 = (H) colorImageView.getTag();
                if (h10.f13637a.equals(str)) {
                    c(i10, false);
                    t tVar = this.f13663a;
                    if (tVar != null) {
                        ((BaseTemplateFragment) tVar).Di(h10, 2);
                    }
                }
            }
        }
        invalidate();
    }

    public void setOnIndicatorChangeListener(t tVar) {
        this.f13663a = tVar;
    }

    public void setVisibility(boolean z4) {
        setVisibility(z4 ? 0 : 8);
    }
}
