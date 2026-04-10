package i5;

import A.X;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.android.camera.R;
import h5.AbstractC2686c;
import java.util.Locale;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends AbstractC2686c {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public float f22663I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final int f22664J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final int f22665K;
    public final int L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final int f22666M;

    public s(Context context) {
        super(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.h_v, new int[]{android.R.attr.textSize, android.R.attr.textColor});
        this.f22665K = typedArrayObtainStyledAttributes.getColor(typedArrayObtainStyledAttributes.getIndex(1), -1);
        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(typedArrayObtainStyledAttributes.getIndex(0), 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f22664J = context.getResources().getDimensionPixelSize(R.dimen.bws);
        this.f22666M = X.f(R.dimen.bwp) - C3294f.b(0.665f);
    }

    @Override // h5.AbstractC2686c
    public final void a(Canvas canvas) {
        float f10 = this.f22663I;
        if (f10 == 0.0f) {
            return;
        }
        String str = f10 < 0.0f ? "-" : "+";
        String str2 = String.format(Locale.ENGLISH, "%s %.1f", str, Float.valueOf(Math.abs(f10)));
        Paint paint = this.f22347f;
        canvas.drawText(str2, (this.f22366y - (paint.measureText(str2) / 2.0f)) - (paint.measureText(str) / 2.0f), (this.f22367z - this.f22666M) - this.f22664J, paint);
    }

    @Override // h5.AbstractC2686c
    public final void c(Context context) {
        int i10 = this.f22665K;
        Paint paint = this.f22347f;
        paint.setColor(i10);
        paint.setStyle(Paint.Style.FILL);
        paint.setTextSize(this.L);
        paint.setTextAlign(Paint.Align.LEFT);
        paint.setAntiAlias(true);
        paint.setAlpha(192);
    }
}
