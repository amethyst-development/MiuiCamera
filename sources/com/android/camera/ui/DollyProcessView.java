package com.android.camera.ui;

import A.M2;
import S3.g;
import V3.InterfaceC1064d;
import V3.InterfaceC1101w;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.features.mode.cinematic.FragmentCinematicDollyProcess;
import com.android.camera.ui.zoom.ZoomTextImageView;
import java.util.function.Consumer;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class DollyProcessView extends ViewGroup implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f16047a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16048c;
    public final int d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f16049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f16050g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f16051h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f16052i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f16053j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ValueAnimator f16054k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f16055l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f16056m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f16057n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f16058o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f16059p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public b f16060q;

    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(@NonNull Animator animator) {
            DollyProcessView dollyProcessView = DollyProcessView.this;
            dollyProcessView.f16051h = dollyProcessView.f16050g;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NonNull Animator animator) {
            DollyProcessView dollyProcessView = DollyProcessView.this;
            dollyProcessView.f16051h = dollyProcessView.f16050g;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(@NonNull Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(@NonNull Animator animator) {
            DollyProcessView dollyProcessView = DollyProcessView.this;
            dollyProcessView.f16051h = dollyProcessView.f16050g;
        }
    }

    public interface b {
    }

    public DollyProcessView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, -1);
        this.f16050g = -1.0f;
        this.f16055l = 1.0f;
        this.f16056m = 3.0f;
        this.f16058o = -1;
        this.f16059p = true;
        setWillNotDraw(false);
        this.e = getResources().getDimensionPixelSize(R.dimen.e1h);
        this.d = context.getResources().getDimensionPixelSize(R.dimen.bhg);
        this.f16049f = getResources().getDimensionPixelSize(R.dimen.e1e);
        this.b = this.e + this.d;
        Paint paint = new Paint();
        this.f16047a = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint(1);
        this.f16052i = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f16052i.setColor(Y.d.f10231c.a(R.color.zoom_button_background_select_color, true));
        Paint paint3 = new Paint(1);
        this.f16053j = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        this.f16053j.setStrokeWidth(getContext().getResources().getDimensionPixelSize(R.dimen.bph));
        this.f16053j.setStrokeCap(Paint.Cap.ROUND);
        this.f16053j.setColor(Y.d.f10231c.a(R.color.zoom_button_digits_text_color_cv, true));
        int i10 = 0;
        while (i10 < 2) {
            ZoomTextImageView zoomTextImageView = new ZoomTextImageView(getContext(), false, false);
            zoomTextImageView.invalidate();
            zoomTextImageView.c(8, 227);
            zoomTextImageView.d(i10 == 0 ? 1.0f : 3.0f, false);
            zoomTextImageView.setTag(Integer.valueOf(i10));
            zoomTextImageView.setFocusable(false);
            zoomTextImageView.setOnClickListener(new F1.k(this, 2));
            addView(zoomTextImageView, new ViewGroup.LayoutParams(this.e + this.d, -2));
            i10++;
        }
    }

    private void setEntryViewEnable(boolean z4) {
        for (int i10 = 0; i10 < 2; i10++) {
            ((ZoomTextImageView) getChildAt(i10)).setEnabled(z4);
        }
    }

    public final void a() {
        for (int i10 = 0; i10 < 2; i10++) {
            ZoomTextImageView zoomTextImageView = (ZoomTextImageView) getChildAt(i10);
            zoomTextImageView.f17190w = 0;
            zoomTextImageView.f17191x = 0;
            zoomTextImageView.f17192y = 0;
            zoomTextImageView.f17157V = 0;
            zoomTextImageView.f17158W = 0;
            zoomTextImageView.f17160a0 = 0;
            zoomTextImageView.invalidate();
        }
        if (this.f16054k == null) {
            this.f16050g = -1.0f;
            invalidate();
        }
    }

    public final void b() {
        setEntryViewEnable(false);
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f16054k = valueAnimator;
        boolean z4 = this.f16059p;
        valueAnimator.setFloatValues(z4 ? 3.1415927f : 0.0f, z4 ? 9.424778f : 6.2831855f);
        this.f16054k.setInterpolator(new LinearInterpolator());
        this.f16054k.setDuration(700L);
        this.f16054k.setRepeatCount(-1);
        this.f16054k.addUpdateListener(new C1581l(this, 0));
        this.f16054k.addListener(new a());
        M2.i(this.f16054k);
        this.f16054k.start();
    }

    public final void c() {
        setEntryViewEnable(true);
        ValueAnimator valueAnimator = this.f16054k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f16054k = null;
        }
    }

    public float[] getZoomRange() {
        return new float[]{this.f16055l, this.f16056m};
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iIndexOfChild;
        b bVar = this.f16060q;
        if ((bVar == null || ((FragmentCinematicDollyProcess) bVar).wc()) && getVisibility() == 0 && (iIndexOfChild = indexOfChild(view)) != this.f16058o) {
            setToggle(-1);
            if (iIndexOfChild == 0) {
                this.f16059p = false;
                b bVar2 = this.f16060q;
                final float f10 = this.f16056m;
                final float f11 = this.f16055l;
                final float f12 = this.f16057n;
                ((FragmentCinematicDollyProcess) bVar2).getClass();
                InterfaceC1064d.impl().ifPresent(new Uc.b(8));
                g.a.f8386a.d(InterfaceC1101w.class).ifPresent(new Consumer() { // from class: com.android.camera.features.mode.cinematic.g
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        ((InterfaceC1101w) obj).Ed(f10, f11, f12, false);
                    }
                });
            } else if (iIndexOfChild == 1) {
                this.f16059p = true;
                b bVar3 = this.f16060q;
                final float f13 = this.f16055l;
                final float f14 = this.f16056m;
                final float f15 = this.f16057n;
                ((FragmentCinematicDollyProcess) bVar3).getClass();
                InterfaceC1064d.impl().ifPresent(new Uc.b(8));
                g.a.f8386a.d(InterfaceC1101w.class).ifPresent(new Consumer() { // from class: com.android.camera.features.mode.cinematic.g
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        ((InterfaceC1101w) obj).Ed(f13, f14, f15, false);
                    }
                });
            }
            b();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i10 = this.f16058o;
        int childCount = getChildCount();
        float f10 = childCount / 2.0f;
        int width = getWidth();
        int height = getHeight();
        int i11 = this.b;
        float f11 = this.e;
        float f12 = f11 / 2.0f;
        int iA = Y.d.f10231c.a(R.color.zoom_ratio_toggle_view_bg_color, true);
        int iB = ((f0.u0) Z.a.i().v(f0.u0.class)).b();
        if (C3290b.P() || (iB == 4 && !C3294f.f28108n && !Y.a.f10219f.b)) {
            iA = Y.d.f10231c.a(R.color.zoom_ratio_toggle_view_square_bg_color, true);
        }
        if (childCount > 1) {
            float f13 = width / 2.0f;
            float f14 = i11;
            float f15 = f10 * f14;
            float f16 = f13 - f15;
            float f17 = (i11 - r4) / 2.0f;
            float f18 = this.f16049f;
            float f19 = ((f16 + f17) - 0.0f) - f18;
            float f20 = ((height - r4) / 2.0f) - f18;
            float f21 = ((f13 + f15) - f17) + 0.0f + f18;
            float f22 = f18 + ((height + r4) / 2.0f);
            if (this.f16050g == -1.0f) {
                float fE = A.X.e(f21, f19, 2.0f, f19);
                this.f16050g = fE;
                this.f16051h = fE;
            }
            float fE2 = A.X.e(f22, f20, 2.0f, f20);
            float f23 = f11 / 8.0f;
            float fTan = f23 / ((float) Math.tan(45));
            if (!this.f16059p) {
                this.f16051h -= fTan;
            }
            float f24 = this.f16051h + 10.0f;
            int iSave = canvas.save();
            this.f16047a.setColor(iA);
            this.f16047a.setStyle(Paint.Style.FILL);
            float f25 = ((this.f16049f * 2) + r4) / 2.0f;
            canvas.drawRoundRect(f19, f20, f21, f22, f25, f25, this.f16047a);
            canvas.restoreToCount(iSave);
            if (this.f16059p) {
                float f26 = this.f16051h;
                float f27 = fE2 - f23;
                canvas.drawLine(f26 - fTan, f27, f26, fE2, this.f16053j);
                float f28 = this.f16051h;
                float f29 = fE2 + f23;
                canvas.drawLine(f28, fE2, f28 - fTan, f29, this.f16053j);
                float f30 = f24 - fTan;
                canvas.drawLine(f30, f27, f24, fE2, this.f16053j);
                canvas.drawLine(f24, fE2, f30, f29, this.f16053j);
            } else {
                float f31 = this.f16051h;
                float f32 = fE2 - f23;
                canvas.drawLine(f31 + fTan, f32, f31, fE2, this.f16053j);
                float f33 = this.f16051h;
                float f34 = fE2 + f23;
                canvas.drawLine(f33, fE2, f33 + fTan, f34, this.f16053j);
                float f35 = f24 + fTan;
                canvas.drawLine(f35, f32, f24, fE2, this.f16053j);
                canvas.drawLine(f24, fE2, f35, f34, this.f16053j);
            }
            float f36 = f16 + 0;
            float f37 = f16 + (i11 * i10);
            if (i10 != -1) {
                if (i10 != 0) {
                    f36 = f37;
                }
                canvas.drawCircle((f14 / 2.0f) + f36, height / 2.0f, f12, this.f16052i);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    @SuppressLint({"DrawAllocation"})
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        this.f16048c = this.b / 2;
        int paddingRight = getPaddingRight() + getPaddingLeft() + this.f16048c;
        int width = ((getWidth() / 2) - Math.round(this.b * (2 / 2.0f))) - paddingRight;
        int i14 = 0;
        while (i14 < 2) {
            View childAt = getChildAt(i14);
            int i15 = this.d / 2;
            int height = getHeight();
            int i16 = this.b;
            int iB = androidx.appcompat.widget.a.b(height, i16, 2, i15);
            if (i14 == 0 || i14 == 1) {
                i16 += paddingRight;
            }
            childAt.setLayoutParams(new ViewGroup.LayoutParams(i16, getHeight()));
            int i17 = i16 + width;
            childAt.layout(width, 0, i17, getHeight());
            int i18 = this.d / 2;
            if (i14 == 0) {
                i18 += paddingRight;
            }
            childAt.setPadding(i18, iB, i14 == 1 ? (this.d / 2) + paddingRight : this.d / 2, iB);
            i14++;
            width = i17;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int childCount = getChildCount();
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            if (getChildAt(i13).getVisibility() != 8) {
                i12 += this.b;
            }
        }
        this.f16048c = this.b / 2;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(K2.j.c(this.f16048c, 2, getPaddingRight() + getPaddingLeft(), i12), getSuggestedMinimumWidth()), i10, 0), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + this.b, getSuggestedMinimumHeight()), i11, 0));
    }

    public void setIndexClickListener(b bVar) {
        this.f16060q = bVar;
    }

    @Override // android.view.View
    public void setRotation(float f10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt != null) {
                childAt.setRotation(f10);
            }
        }
    }

    public void setToggle(int i10) {
        this.f16058o = i10;
        ZoomTextImageView zoomTextImageView = (ZoomTextImageView) getChildAt(0);
        ZoomTextImageView zoomTextImageView2 = (ZoomTextImageView) getChildAt(1);
        if (i10 == -1) {
            zoomTextImageView.e(false, false);
            zoomTextImageView2.e(false, false);
        } else if (i10 == 0) {
            zoomTextImageView.e(true, false);
            zoomTextImageView2.e(false, false);
        } else {
            zoomTextImageView.e(false, false);
            zoomTextImageView2.e(true, false);
        }
        invalidate();
    }

    public void setZoomSpeed(float f10) {
        this.f16057n = f10;
    }
}
