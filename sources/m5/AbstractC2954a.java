package m5;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import h5.AbstractC2686c;
import s0.C3294f;

/* JADX INFO: renamed from: m5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public abstract class AbstractC2954a extends AbstractC2686c {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public float f24051I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f24052J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public Paint f24053K;
    public Paint L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Paint f24054M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public Paint f24055N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public Paint f24056O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public TextPaint f24057P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Point f24058Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public Point f24059R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public Point f24060S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Rect f24061T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public float f24062U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f24063V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public String f24064W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public Point f24065X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public Point f24066Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f24067Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Drawable f24068a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Drawable f24069b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f24070c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f24071d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f24072e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f24073f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f24074g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f24075h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public float f24076i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public float f24077j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f24078k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f24079l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f24080m0;

    @Override // h5.AbstractC2686c
    public final void c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.h_x, new int[]{android.R.attr.shadowColor, android.R.attr.shadowRadius});
        this.f24052J = typedArrayObtainStyledAttributes.getColor(typedArrayObtainStyledAttributes.getIndex(0), Integer.MIN_VALUE);
        this.f24051I = typedArrayObtainStyledAttributes.getFloat(typedArrayObtainStyledAttributes.getIndex(1), this.f24051I);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f24053K = paint;
        paint.setAntiAlias(true);
        Paint paint2 = this.f24053K;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.f24053K.setStrokeWidth(2.0f);
        this.f24053K.setColor(637534208);
        Paint paint3 = new Paint();
        this.L = paint3;
        paint3.setAntiAlias(true);
        this.L.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint();
        this.f24054M = paint4;
        paint4.setStyle(style);
        this.f24054M.setColor(-1);
        this.f24054M.setAntiAlias(true);
        this.f24054M.setStrokeWidth(C3294f.b(1.818f));
        this.f24054M.setShadowLayer(this.f24051I, 0.0f, 0.0f, this.f24052J);
        Paint paint5 = new Paint();
        this.f24055N = paint5;
        paint5.setAntiAlias(true);
        Paint paint6 = this.f24055N;
        Paint.Style style2 = Paint.Style.FILL;
        paint6.setStyle(style2);
        this.f24055N.setColor(-1);
        this.f24055N.setAlpha(127);
        Paint paint7 = new Paint();
        this.f24056O = paint7;
        paint7.setAntiAlias(true);
        this.f24056O.setStrokeWidth(C3294f.b(1.818f));
        this.f24056O.setStyle(style2);
        this.f24056O.setColor(this.f24063V);
        TextPaint textPaint = new TextPaint();
        this.f24057P = textPaint;
        textPaint.setAntiAlias(true);
        this.f24057P.setColor(-1);
        this.f24057P.setTextAlign(Paint.Align.CENTER);
        this.f24057P.setTextSize(C3294f.b(10.182f));
        this.f24057P.setFakeBoldText(true);
        this.f24057P.setShadowLayer(this.f24051I, 0.0f, 0.0f, this.f24052J);
    }

    public final void o(float f10) {
        this.f24057P.setAlpha(Math.round(255.0f * f10));
        if (f10 > 0.8f) {
            this.f24057P.setShadowLayer(this.f24051I, 0.0f, 0.0f, this.f24052J);
        } else {
            this.f24057P.clearShadowLayer();
        }
        float f11 = this.f24077j0;
        this.f24075h0 = f11 - ((f11 - this.f24076i0) * f10);
    }
}
