package i5;

import A.X;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Animatable;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.B;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.xiaomi.camera.basic.Global;
import s0.C3294f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: renamed from: i5.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2758c extends h implements Animatable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f22588u = X.f(R.dimen.bwq) - C3294f.b(0.665f);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AnimatorSet f22589p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f22590q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f22591r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f22592s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f22593t;

    /* JADX INFO: renamed from: i5.c$a */
    public class a extends Ui.j {
        public a() {
        }

        @Override // Ui.j, android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float interpolation = super.getInterpolation(f10);
            C2758c c2758c = C2758c.this;
            c2758c.d.n(interpolation);
            c2758c.invalidateSelf();
            return interpolation;
        }
    }

    public C2758c(Context context) {
        super(context);
        this.f22590q = 8;
        this.f22591r = -1.0f;
        this.f22592s = -1.0f;
        this.b.l(1.0f, C3294f.b(1.33f), -1, 255);
        this.d.l(1.0f, C3294f.b(1.33f), -1, 255);
        this.e.l(1.0f, C3294f.b(1.0f), -1, 255);
        this.f22610f.l(1.0f, C3294f.b(1.33f), -1, PsExtractor.VIDEO_STREAM_MASK);
        this.b.h();
        this.d.h();
        this.e.h();
        this.f22610f.h();
        this.f22617m.add(this.f22610f);
        this.f22617m.add(this.d);
        this.f22593t = Global.getApplication().getResources().getDimensionPixelSize(R.dimen.bwp) - C3294f.b(0.665f);
    }

    @Override // i5.h
    public final void b() {
        AnimatorSet animatorSet = this.f22589p;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.f22589p.cancel();
        }
        this.f22589p = null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        if (canvas == null || this.f22591r == -1.0f || this.f22592s == -1.0f) {
            return;
        }
        canvas.save();
        this.b.b(canvas);
        canvas.restore();
        canvas.save();
        this.f22610f.b(canvas);
        canvas.restore();
        if (this.f22590q == 0) {
            canvas.save();
            this.d.b(canvas);
            canvas.restore();
        }
        canvas.save();
        int i10 = this.f22615k;
        s sVar = this.e;
        if (i10 == 5) {
            sVar.f(-12778);
            sVar.e(192);
        } else {
            sVar.c(null);
        }
        sVar.b(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public final int getOpacity() {
        return -1;
    }

    @Override // i5.h
    public final Animator h() {
        Log.d("CameraFocusAnimateDrawable", "start3ALockSuccessAnimation() called", new Object[0]);
        r rVar = this.d;
        rVar.f(-12778);
        rVar.j(-12778);
        rVar.e(255);
        rVar.i(255);
        this.f22589p = (AnimatorSet) super.h();
        return null;
    }

    @Override // android.graphics.drawable.Animatable
    @JacocoForceIgnore
    public final boolean isRunning() {
        ValueAnimator valueAnimator = this.f22609c;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    @Override // i5.h
    public final void k() {
        this.d.e = 8;
        if (this.f22615k == 2) {
            this.f22610f.o(0);
        }
        invalidateSelf();
        super.k();
    }

    @Override // i5.h
    public final void l(int i10, boolean z4) {
        a();
        this.f22615k = i10;
        this.f22616l = z4;
        if (!z4) {
            this.f22615k = 0;
        }
        if (f(this.f22613i)) {
            this.f22612h = 1;
            return;
        }
        if (f(this.f22609c)) {
            this.f22612h = 2;
            return;
        }
        int i11 = this.f22615k;
        n nVar = this.f22610f;
        if (i11 == 2) {
            nVar.o(i11);
            nVar.f(-1);
            nVar.j(-1);
        }
        int i12 = this.f22615k;
        if (i12 == 5) {
            nVar.o(i12);
            h();
            return;
        }
        r rVar = this.d;
        rVar.e(255);
        rVar.i(255);
        w wVar = this.b;
        wVar.e(255);
        wVar.i(255);
        invalidateSelf();
    }

    @Override // i5.h
    public final void m() {
        if (f(this.f22609c)) {
            this.f22609c.removeAllListeners();
        }
        super.m();
        n nVar = this.f22610f;
        nVar.f(-1);
        nVar.j(-1);
        r rVar = this.d;
        int i10 = this.f22608a;
        rVar.f(i10);
        rVar.j(i10);
    }

    public final void n(int i10, int i11, boolean z4) {
        float f10 = i10;
        this.f22591r = f10;
        float f11 = i11;
        this.f22592s = f11;
        int i12 = this.f22593t;
        if (!z4) {
            this.b.o(f10, f11, i12, h.f22607o, C3294f.b(1.33f), h.f22606n);
        }
        float f12 = i12;
        r rVar = this.d;
        rVar.g(f10, f11, f12);
        rVar.f22653P = false;
        rVar.e = 8;
        this.e.g(f10, f11, f12);
        n nVar = this.f22610f;
        nVar.o(0);
        nVar.g(f10, f11, f22588u);
    }

    public final void o() {
        r rVar = this.d;
        rVar.e = 0;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 255);
        valueAnimatorOfInt.setInterpolator(new Ui.j());
        valueAnimatorOfInt.addUpdateListener(new B(this, 2));
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.start();
        rVar.f22354m = 1.66f;
        rVar.m(1.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setInterpolator(new a());
        valueAnimatorOfFloat.start();
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public final void setAlpha(@IntRange(from = 0, to = IjkMediaMeta.AV_CH_LAYOUT_7POINT1_WIDE_BACK) int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Animatable
    @JacocoForceIgnore
    public final void start() {
    }

    @Override // android.graphics.drawable.Animatable
    @JacocoForceIgnore
    public final void stop() {
    }
}
