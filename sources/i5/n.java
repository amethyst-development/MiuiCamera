package i5;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import androidx.annotation.FloatRange;
import androidx.core.view.ViewCompat;
import com.android.camera.log.Log;
import com.google.android.material.color.utilities.Contrast;
import h5.AbstractC2686c;
import m.C2938j;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends AbstractC2686c {

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final float f22629P = C3294f.b(0.727f);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public Bitmap f22630I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public z f22631J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public Paint f22632K;
    public Paint L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f22633M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public C2938j f22634N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public Paint f22635O;

    @Override // h5.AbstractC2686c
    public final void a(Canvas canvas) {
        canvas.translate(this.f22366y, this.f22367z);
        canvas.rotate(this.f22344H);
        int i10 = this.f22631J.f22702a;
        if (i10 != 2) {
            if (i10 == 5) {
                this.f22347f.setAlpha(this.f22356o);
                C2938j c2938j = this.f22634N;
                if (c2938j == null) {
                    Log.e("CameraFocusPaintCenterIndicator", "drawCenterLock: ", new Object[0]);
                    return;
                }
                Rect bounds = c2938j.getBounds();
                canvas.save();
                canvas.translate((-bounds.width()) / 2.0f, ((-bounds.height()) / 2.0f) - f22629P);
                this.f22634N.draw(canvas);
                canvas.restore();
                return;
            }
            if (i10 != 6) {
                return;
            }
        }
        e0.q qVarF = Z.a.f();
        if (qVarF.B(qVarF.f21573r) == 163) {
            return;
        }
        this.f22632K.setColor(this.f22355n);
        this.f22632K.setAlpha(this.f22356o);
        Bitmap bitmap = this.f22630I;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.save();
        canvas.translate(((-this.f22630I.getWidth()) * this.f22354m) / 2.0f, ((-this.f22630I.getHeight()) * this.f22354m) / 2.0f);
        float f10 = this.f22354m;
        canvas.scale(f10, f10);
        canvas.drawBitmap(this.f22630I, 0.0f, 0.0f, this.f22632K);
        canvas.restore();
    }

    @Override // h5.AbstractC2686c
    public final void c(Context context) {
        Paint paint = this.f22347f;
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint();
        this.f22632K = paint2;
        paint2.setColor(-1);
        Paint paint3 = this.f22632K;
        Paint.Style style2 = Paint.Style.FILL;
        paint3.setStyle(style2);
        this.f22632K.setAntiAlias(true);
        Paint paint4 = new Paint();
        this.L = paint4;
        paint4.setColor(-1);
        this.L.setStyle(style2);
        this.L.setAntiAlias(true);
        this.L.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        Paint paint5 = new Paint();
        this.f22635O = paint5;
        paint5.setAntiAlias(true);
        this.f22635O.setStyle(style);
        this.f22635O.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.f22635O.setAlpha(39);
    }

    @Override // h5.AbstractC2686c
    public final void n(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10) {
        super.n(f10);
        if (this.f22633M == 5) {
            this.f22631J.getClass();
        }
    }

    public final void o(int i10) {
        C2938j c2938j;
        this.f22631J.f22702a = i10;
        this.f22633M = i10;
        if (i10 != 5 || (c2938j = this.f22634N) == null) {
            return;
        }
        c2938j.f();
    }
}
