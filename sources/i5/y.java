package i5;

import A.X;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Animatable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import g1.C2622c;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends h implements Animatable {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final int f22691W = X.f(R.dimen.bwq) - C3294f.b(0.665f);

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int f22692V;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f22693p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f22694q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f22695r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final w f22696s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final m f22697t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final n f22698u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final n f22699w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public z f22700x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public z f22701y;

    public y(Context context) {
        super(context);
        this.f22692V = X.f(R.dimen.bwp) - C3294f.b(0.665f);
        float fB = C3294f.b(1.33f);
        w wVar = new w(context);
        int i10 = h.f22607o;
        float f10 = i10;
        wVar.f22379U = f10;
        wVar.f22380V = f10;
        wVar.f22381W = f10;
        wVar.f22382X = f10;
        wVar.L = f10;
        wVar.f22371M = f10;
        wVar.f22357p = fB;
        int i11 = h.f22606n;
        wVar.f22368I = i11;
        wVar.q();
        this.b = wVar;
        w wVar2 = new w(context);
        float f11 = i10;
        wVar2.f22379U = f11;
        wVar2.f22380V = f11;
        wVar2.f22381W = f11;
        wVar2.f22382X = f11;
        wVar2.L = f11;
        wVar2.f22371M = f11;
        wVar2.f22357p = fB;
        wVar2.f22368I = i11;
        wVar2.q();
        this.f22696s = wVar2;
        m mVar = new m(context);
        this.f22697t = mVar;
        n nVar = new n(context);
        this.f22698u = nVar;
        n nVar2 = new n(context);
        this.f22699w = nVar2;
        this.b.l(1.0f, C3294f.b(1.33f), -1, 255);
        wVar2.l(1.0f, C3294f.b(1.33f), this.f22608a, 255);
        mVar.l(1.0f, C3294f.b(1.33f), -12778, 255);
        nVar.l(1.0f, C3294f.b(1.3f), -12778, PsExtractor.VIDEO_STREAM_MASK);
        nVar2.l(1.0f, C3294f.b(1.3f), -12778, PsExtractor.VIDEO_STREAM_MASK);
        mVar.f(-12778);
        this.b.h();
        wVar2.h();
        mVar.h();
        nVar.h();
        nVar2.h();
        this.f22695r = 1;
        this.f22617m.add(nVar);
    }

    @Override // i5.h
    @JacocoForceIgnore
    public final void b() {
    }

    @Override // i5.h
    public final n d() {
        return this.f22698u;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        int i10 = this.f22695r;
        n nVar = this.f22698u;
        if (i10 == 1) {
            canvas.save();
            this.b.a(canvas);
            canvas.restore();
            canvas.save();
            nVar.a(canvas);
            canvas.restore();
            return;
        }
        canvas.save();
        this.f22697t.a(canvas);
        this.f22699w.a(canvas);
        canvas.restore();
        canvas.save();
        this.f22696s.a(canvas);
        nVar.a(canvas);
        canvas.restore();
    }

    @Override // i5.h
    public final boolean f(Animator animator) {
        return animator != null && animator.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Animatable
    @JacocoForceIgnore
    public final boolean isRunning() {
        return false;
    }

    @Override // i5.h
    public final void k() {
        super.k();
        this.f22698u.i(0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new Ui.g());
        valueAnimatorOfFloat.addUpdateListener(new C2622c(this, 1));
        valueAnimatorOfFloat.start();
    }

    @Override // i5.h
    public final void l(int i10, boolean z4) {
        a();
        this.f22615k = i10;
        if (i10 == 5) {
            this.f22695r = 1;
        }
        this.f22616l = z4;
        if (f(this.f22613i)) {
            this.f22612h = 1;
            return;
        }
        if (f(this.f22609c)) {
            this.f22612h = 2;
            return;
        }
        int i11 = this.f22615k;
        n nVar = this.f22698u;
        if (i11 == 2 || i11 == 5) {
            nVar.o(i11);
        }
        int i12 = this.f22615k;
        if (i12 == 2) {
            nVar.f22631J = this.f22701y;
        }
        if (i12 == 5) {
            nVar.f(-12778);
            nVar.j(-12778);
            h();
        } else {
            w wVar = this.b;
            wVar.e(255);
            wVar.i(255);
            invalidateSelf();
        }
    }

    public final void n(int i10, int i11, boolean z4) {
        this.f22693p = i10;
        this.f22694q = i11;
        this.f22695r = 1;
        int i12 = this.f22692V;
        if (!z4) {
            this.b.o(i10, i11, i12, h.f22607o, C3294f.b(1.33f), h.f22606n);
            o(i10, i11);
        }
        float f10 = i10;
        float f11 = i11;
        this.f22697t.g(f10, f11, i12);
        this.f22699w.g(f10, f11, f22691W);
        invalidateSelf();
        n nVar = this.f22698u;
        nVar.o(6);
        nVar.f(-12778);
        nVar.j(-12778);
        invalidateSelf();
    }

    public final void o(int i10, int i11) {
        this.f22693p = i10;
        this.f22694q = i11;
        float f10 = i10;
        float f11 = i11;
        this.f22696s.o(f10, f11, this.f22692V, h.f22607o, C3294f.b(1.33f), h.f22606n);
        this.f22696s.n(1.0f);
        this.f22698u.g(f10, f11, f22691W);
        invalidateSelf();
    }

    public final void p() {
        if (this.f22695r == 2) {
            return;
        }
        this.f22695r = 2;
        m mVar = this.f22697t;
        mVar.f22354m = 0.18f;
        mVar.m(1.0f);
        n nVar = this.f22699w;
        nVar.f22354m = 0.18f;
        nVar.m(1.0f);
        nVar.e(0);
        nVar.i(255);
        Folme.useValue(new Object[0]).setFlags(1L).setup("split_up").setTo("split_tag", Float.valueOf(0.0f)).to("split_tag", Float.valueOf(1.0f), new AnimConfig().setEase(18, 200.0f).addListeners(new x(this)));
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public final void setAlpha(int i10) {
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
