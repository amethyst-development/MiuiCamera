package V;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f8836a;
    public Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Paint f8837c;
    public Paint d;
    public Paint e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Paint f8838f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HashMap<Integer, Float> f8839g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HashMap<Integer, Rect> f8840h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f8841i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f8842j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f8843k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8844l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8845m;

    public class a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f8846a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(g gVar) {
            this.f8846a = gVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        @JacocoForceIgnore
        public final void onAnimationCancel(@NonNull Animator animator) {
            b bVar = b.this;
            HashMap<Integer, Float> map = bVar.f8839g;
            g gVar = this.f8846a;
            map.remove(Integer.valueOf(gVar.f8851a));
            bVar.f8840h.remove(Integer.valueOf(gVar.f8851a));
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NonNull Animator animator) {
            b bVar = b.this;
            HashMap<Integer, Float> map = bVar.f8839g;
            g gVar = this.f8846a;
            map.remove(Integer.valueOf(gVar.f8851a));
            bVar.f8840h.remove(Integer.valueOf(gVar.f8851a));
        }

        @Override // android.animation.Animator.AnimatorListener
        @JacocoForceIgnore
        public final void onAnimationRepeat(@NonNull Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(@NonNull Animator animator) {
            HashMap<Integer, Rect> map = b.this.f8840h;
            g gVar = this.f8846a;
            map.put(Integer.valueOf(gVar.f8851a), gVar.f8854g);
        }
    }

    public final void a(Canvas canvas, Rect rect, g gVar) {
        String strValueOf;
        int i10 = this.f8845m;
        if (i10 == 1) {
            strValueOf = String.valueOf(gVar.f8851a);
        } else if (i10 != 2) {
            return;
        } else {
            strValueOf = String.valueOf(gVar.b);
        }
        canvas.drawText(strValueOf, rect.left, rect.top, this.f8838f);
    }

    public final Rect b(Rect rect, Rect rect2, g gVar) {
        if (rect == null) {
            rect = rect2;
        }
        HashMap<Integer, Float> map = this.f8839g;
        float fFloatValue = map.containsKey(Integer.valueOf(gVar.f8851a)) ? map.get(Integer.valueOf(gVar.f8851a)).floatValue() : 1.0f;
        return new Rect((int) (((rect2.left - r7) * fFloatValue) + rect.left), (int) (((rect2.top - r0) * fFloatValue) + rect.top), (int) (((rect2.right - r1) * fFloatValue) + rect.right), (int) (((rect2.bottom - r5) * fFloatValue) + rect.bottom));
    }

    public final void c(Canvas canvas, Paint paint, Rect rect, float f10, float f11, float f12, boolean z4) {
        float f13;
        float f14;
        Context context = this.b;
        float dimension = context.getResources().getDimension(R.dimen.bu2);
        float dimension2 = context.getResources().getDimension(R.dimen.bu3);
        float dimension3 = context.getResources().getDimension(R.dimen.bu4);
        if (rect.height() < dimension3 || rect.width() < dimension3) {
            double dMin = Math.min(rect.height(), rect.width()) / dimension3;
            dimension2 = (float) (((double) dimension2) * dMin);
            dimension = (float) (((double) dimension) * dMin);
        }
        float f15 = dimension;
        if (z4) {
            f13 = dimension2 - f10;
            f14 = this.f8841i;
        } else {
            f13 = dimension2 - f10;
            f14 = this.f8842j;
        }
        float f16 = (dimension2 - (f13 * f14)) + f12;
        float f17 = (dimension2 - ((dimension2 - f11) * f14)) + f12;
        float f18 = rect.top;
        float f19 = rect.bottom;
        float f20 = rect.right;
        float f21 = rect.left;
        float f22 = f18 + f17;
        float f23 = f18 + f15;
        float f24 = f21 + f15;
        float f25 = f21 + f16;
        float f26 = 2.0f * f15;
        float f27 = f21 + f26;
        float f28 = f18 + f26;
        RectF rectF = new RectF(f21, f18, f27, f28);
        canvas.drawLines(new float[]{f21, f22, f21, f23, f24, f18, f25, f18}, paint);
        canvas.drawArc(rectF, 180.0f, 90.0f, false, paint);
        float f29 = f19 - f17;
        float f30 = f19 - f15;
        float f31 = f20 - f15;
        float f32 = f20 - f16;
        float[] fArr = {f20, f29, f20, f30, f31, f19, f32, f19};
        float f33 = f20 - f26;
        float f34 = f19 - f26;
        RectF rectF2 = new RectF(f33, f34, f20, f19);
        canvas.drawLines(fArr, paint);
        canvas.drawArc(rectF2, 0.0f, 90.0f, false, paint);
        float[] fArr2 = {f21, f29, f21, f30, f24, f19, f25, f19};
        RectF rectF3 = new RectF(f21, f34, f27, f19);
        canvas.drawLines(fArr2, paint);
        canvas.drawArc(rectF3, 90.0f, 90.0f, false, paint);
        RectF rectF4 = new RectF(f33, f18, f20, f28);
        canvas.drawLines(new float[]{f20, f22, f20, f23, f31, f18, f32, f18}, paint);
        canvas.drawArc(rectF4, 270.0f, 90.0f, false, paint);
    }

    public final void d(g gVar) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new V.a(0, this, gVar));
        valueAnimatorOfFloat.addListener(new a(gVar));
        valueAnimatorOfFloat.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        int i10 = 0;
        for (g gVar : this.f8836a) {
            int i11 = gVar.f8852c;
            HashMap<Integer, Rect> map = this.f8840h;
            int i12 = gVar.f8851a;
            Rect rect = gVar.d;
            if (i11 != 1) {
                Paint paint = this.e;
                if (i11 == 2) {
                    int i13 = gVar.b;
                    int i14 = gVar.e;
                    if (i13 != i14 && i13 >= 0 && i14 >= 0) {
                        d(gVar);
                    }
                    Rect rectB = b(map.get(Integer.valueOf(i12)), rect, gVar);
                    int i15 = gVar.f8852c;
                    int i16 = gVar.f8853f;
                    if (i15 != i16 && i16 != 0) {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setDuration(300L);
                        valueAnimatorOfFloat.setInterpolator(new d(this));
                        valueAnimatorOfFloat.start();
                    }
                    c(canvas, paint, rectB, rectB.width() / 2.0f, rectB.height() / 2.0f, 0.0f, false);
                    a(canvas, rectB, gVar);
                } else if (i11 == 3) {
                    int i17 = gVar.f8853f;
                    if (i11 != i17) {
                        if (i17 == 2) {
                            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            valueAnimatorOfFloat2.setDuration(300L);
                            valueAnimatorOfFloat2.setInterpolator(new c(this, i10));
                            valueAnimatorOfFloat2.start();
                        }
                        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat3.setDuration(300L);
                        valueAnimatorOfFloat3.setInterpolator(new e(this, i10));
                        valueAnimatorOfFloat3.start();
                        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat4.setDuration(300L);
                        valueAnimatorOfFloat4.setInterpolator(new f(this, 0));
                        valueAnimatorOfFloat4.setStartDelay(1300L);
                        valueAnimatorOfFloat4.start();
                    }
                    c(canvas, paint, rect, rect.width() / 2.0f, rect.height() / 2.0f, 0.5f, true);
                    float f10 = rect.left;
                    float f11 = rect.top;
                    float f12 = rect.right;
                    float f13 = rect.bottom;
                    float f14 = (f12 + f10) / 2.0f;
                    float f15 = this.f8844l;
                    canvas.drawLine(f14, f11, f14, (this.f8843k * f15) + f11, paint);
                    canvas.drawLine(f14, f13, f14, f13 - (f15 * this.f8843k), paint);
                    float f16 = (f11 + f13) / 2.0f;
                    canvas.drawLine(f10, f16, (f15 * this.f8843k) + f10, f16, paint);
                    canvas.drawLine(f12, f16, f12 - (f15 * this.f8843k), f16, paint);
                    a(canvas, rect, gVar);
                } else if (i11 == 4) {
                    canvas.drawRect(rect, this.d);
                }
            } else {
                int i18 = gVar.b;
                int i19 = gVar.e;
                if (i18 != i19 && i18 >= 0 && i19 >= 0) {
                    d(gVar);
                }
                Rect rectB2 = b(map.get(Integer.valueOf(i12)), rect, gVar);
                c(canvas, this.f8837c, rectB2, rectB2.width() / 2, rectB2.height() / 2, 0.3f, true);
                a(canvas, rectB2, gVar);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public final void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
    }
}
