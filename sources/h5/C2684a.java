package h5;

import Wb.f;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import oa.C3103b;

/* JADX INFO: renamed from: h5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2684a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f22323a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f22324c;
    public float d = 0.0f;
    public boolean e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f22325f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ValueAnimator f22326g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ValueAnimator f22327h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f22328i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f22329j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f22330k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f22331l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f22332m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f22333n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f22334o;

    /* JADX INFO: renamed from: h5.a$a, reason: collision with other inner class name */
    public class C0307a implements Animator.AnimatorListener {
        public C0307a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        @JacocoForceIgnore
        public final void onAnimationCancel(@NonNull Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        @JacocoForceIgnore
        public final void onAnimationEnd(@NonNull Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(@NonNull Animator animator) {
            C2684a c2684a = C2684a.this;
            if (c2684a.f22334o) {
                return;
            }
            c2684a.e = !c2684a.e;
        }

        @Override // android.animation.Animator.AnimatorListener
        @JacocoForceIgnore
        public final void onAnimationStart(@NonNull Animator animator) {
        }
    }

    public C2684a(Context context) {
        Paint paint = new Paint();
        this.f22325f = paint;
        this.f22329j = 255;
        this.f22332m = 0L;
        this.f22333n = 0.0f;
        this.f22334o = true;
        float dimension = context.getResources().getDimension(C3103b.auto_hibernation_recording_time_line_width);
        this.f22328i = context.getResources().getDimension(C3103b.auto_hibernation_recording_time_line_height);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(dimension);
        paint.setColor(-1);
        this.f22330k = f.d("camera.hibernation.debug.startValue", 300.0f);
        this.f22331l = f.d("camera.hibernation.debug.skipValue", 50.0f);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.f22327h;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f22327h.removeAllListeners();
            this.f22327h.cancel();
            this.f22327h = null;
        }
        ValueAnimator valueAnimator2 = this.f22326g;
        if (valueAnimator2 != null) {
            this.e = true;
            this.d = 0.0f;
            valueAnimator2.removeAllUpdateListeners();
            this.f22326g.removeAllListeners();
            this.f22326g.cancel();
            this.f22326g = null;
        }
    }

    public final void b(long j10, float f10, boolean z4) {
        if (j10 == this.f22332m && f10 == this.f22333n && z4 == this.f22334o) {
            ValueAnimator valueAnimator = this.f22326g;
            if (valueAnimator != null) {
                valueAnimator.start();
                return;
            }
            return;
        }
        if (this.f22326g != null) {
            a();
        }
        this.f22332m = j10;
        this.f22333n = f10;
        this.f22334o = z4;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, 1.0f);
        this.f22326g = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(j10);
        this.f22326g.setInterpolator(new LinearInterpolator());
        this.f22326g.addUpdateListener(new X1.b(this, 1));
        this.f22326g.addListener(new C0307a());
        if (!z4) {
            this.f22326g.setRepeatMode(1);
            this.f22326g.setRepeatCount(-1);
        }
        this.f22326g.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        canvas.save();
        float f10 = this.f22324c;
        int i10 = 0;
        float f11 = 0.0f;
        while (i10 < 180) {
            canvas.save();
            f11 += i10 == 0 ? 0.0f : 2.0f;
            canvas.rotate(f11, this.f22323a, this.b);
            float f12 = this.d;
            if (f11 < f12) {
                i = this.e ? 255 : 102;
                float f13 = this.f22330k;
                float f14 = this.f22331l;
                if (f12 > f13 && f12 <= f13 + f14) {
                    this.f22329j = i;
                }
                if (f12 > f13 + f14) {
                    i = this.f22329j;
                }
            } else if (!this.e) {
                i = 255;
            }
            Paint paint = this.f22325f;
            paint.setAlpha(i);
            float f15 = this.f22323a;
            float f16 = this.b;
            canvas.drawLine(f15, f16 - f10, f15, (f16 - f10) + this.f22328i, paint);
            canvas.restore();
            i10++;
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public final int getOpacity() {
        return -1;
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
