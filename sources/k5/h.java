package k5;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f23261a;
    public i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23262c;
    public float d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f23263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f23264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f23265h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f23266i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ValueAnimator f23267j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ValueAnimator f23268k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ValueAnimator f23269l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ValueAnimator f23270m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f23271n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f23272o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f23273p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f23274q;

    public final void a() {
        ValueAnimator valueAnimator = this.f23267j;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f23267j.cancel();
            this.f23267j = null;
        }
        ValueAnimator valueAnimator2 = this.f23269l;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.f23269l.cancel();
            this.f23269l = null;
        }
        ValueAnimator valueAnimator3 = this.f23268k;
        if (valueAnimator3 != null && valueAnimator3.isRunning()) {
            this.f23268k.cancel();
            this.f23268k = null;
        }
        ValueAnimator valueAnimator4 = this.f23270m;
        if (valueAnimator4 == null || !valueAnimator4.isRunning()) {
            return;
        }
        this.f23270m.cancel();
        this.f23270m = null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        if (!this.f23262c || canvas == null) {
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, this.f23264g, this.f23265h, null, 31);
        canvas.save();
        this.f23261a.b(canvas);
        canvas.restore();
        canvas.save();
        this.b.b(canvas);
        canvas.restore();
        canvas.restoreToCount(iSaveLayer);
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
