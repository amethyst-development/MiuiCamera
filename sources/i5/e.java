package i5;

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
import androidx.annotation.UiThread;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.C;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import s0.C3294f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends h implements Animatable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f22596p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f22597q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public AnimatorSet f22598r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ValueAnimator f22599s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f22600t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f22601u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f22602w;

    public class a extends Ui.j {
        public a() {
        }

        @Override // Ui.j, android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float interpolation = super.getInterpolation(f10);
            e eVar = e.this;
            eVar.d.n(interpolation);
            eVar.f22611g.n(interpolation);
            eVar.invalidateSelf();
            return interpolation;
        }
    }

    public e(Context context) {
        super(context);
        this.f22600t = 8;
        this.f22601u = -1.0f;
        this.f22602w = -1.0f;
        this.f22596p = context.getResources().getDimensionPixelSize(R.dimen.bwp) - C3294f.b(0.665f);
        this.f22597q = context.getResources().getDimensionPixelSize(R.dimen.bwq) - C3294f.b(0.665f);
        this.b.l(1.0f, C3294f.b(1.33f), -1, 255);
        this.d.l(1.0f, C3294f.b(1.33f), -1, 255);
        this.e.l(1.0f, C3294f.b(1.0f), -1, 255);
        this.f22611g.l(1.0f, C3294f.b(1.33f), -1, 255);
        this.f22610f.l(1.0f, C3294f.b(1.33f), -1, PsExtractor.VIDEO_STREAM_MASK);
        this.b.h();
        this.d.h();
        this.f22611g.h();
        this.e.h();
        this.f22610f.h();
        this.f22617m.add(this.f22610f);
        this.f22617m.add(this.d);
        this.f22617m.add(this.f22611g);
    }

    @Override // i5.h
    public final void b() {
        AnimatorSet animatorSet = this.f22598r;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.f22598r.cancel();
        }
        this.f22598r = null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        if (canvas == null || this.f22601u == -1.0f || this.f22602w == -1.0f) {
            return;
        }
        canvas.save();
        this.b.b(canvas);
        canvas.restore();
        canvas.save();
        this.f22610f.b(canvas);
        canvas.restore();
        if (this.f22600t == 0) {
            canvas.save();
            this.d.b(canvas);
            canvas.restore();
            canvas.save();
            this.f22611g.b(canvas);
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
        Log.d("CameraFocusAnimateMacroDrawable", "start3ALockSuccessAnimation() called", new Object[0]);
        r rVar = this.d;
        rVar.f(-12778);
        rVar.j(-12778);
        rVar.e(255);
        rVar.i(255);
        v vVar = this.f22611g;
        vVar.f(-12778);
        vVar.j(-12778);
        vVar.e(255);
        vVar.i(255);
        this.f22598r = (AnimatorSet) super.h();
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
        this.f22611g.e = 8;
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
        v vVar = this.f22611g;
        vVar.e(255);
        vVar.i(255);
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
        ValueAnimator valueAnimator = this.f22599s;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f22599s.cancel();
        }
        super.m();
        n nVar = this.f22610f;
        nVar.f(-1);
        nVar.j(-1);
        r rVar = this.d;
        int i10 = this.f22608a;
        rVar.f(i10);
        rVar.j(i10);
        v vVar = this.f22611g;
        vVar.f(i10);
        vVar.j(i10);
    }

    public final void n(int i10, int i11) {
        float f10 = i10;
        this.f22601u = f10;
        float f11 = i11;
        this.f22602w = f11;
        w wVar = this.b;
        int i12 = this.f22596p;
        wVar.o(f10, f11, i12, h.f22607o, C3294f.b(1.33f), h.f22606n);
        r rVar = this.d;
        rVar.g(f10, f11, i12);
        v vVar = this.f22611g;
        vVar.g(f10, f11, i12);
        rVar.f22653P = false;
        vVar.f22679O = false;
        rVar.e = 8;
        vVar.e = 8;
        this.e.g(f10, f11, i12);
        n nVar = this.f22610f;
        nVar.o(0);
        nVar.g(f10, f11, this.f22597q);
    }

    @UiThread
    public final void o(int i10) {
        this.f22600t = i10;
        this.d.e = i10;
        this.f22611g.e = i10;
        invalidateSelf();
    }

    public final void p() {
        ValueAnimator valueAnimator = this.f22599s;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f22599s.cancel();
        }
        r rVar = this.d;
        rVar.e = 0;
        v vVar = this.f22611g;
        vVar.e = 0;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 255);
        this.f22599s = valueAnimatorOfInt;
        valueAnimatorOfInt.setInterpolator(new Ui.j());
        this.f22599s.addUpdateListener(new C(this, 2));
        this.f22599s.setDuration(200L);
        this.f22599s.start();
        rVar.f22354m = 1.66f;
        rVar.m(1.0f);
        vVar.f22354m = 1.66f;
        vVar.m(1.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f22599s = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f22599s.setInterpolator(new a());
        this.f22599s.start();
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
