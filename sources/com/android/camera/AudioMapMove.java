package com.android.camera;

import A.C0542c0;
import A.C0547d0;
import A.C0552e0;
import A.E3;
import Ui.e;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes.dex */
public class AudioMapMove extends View {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final float f12021V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final float f12022W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f12023a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final float f12024a0;
    public final boolean b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f12025b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f12026c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f12027c0;
    public float d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f12028d0;
    public final long e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f12029e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f12030f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f12031f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ValueAnimator f12032g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f12033g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ValueAnimator f12034h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f12035h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f12036i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public float f12037i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f12038j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public float f12039j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f12040k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public float f12041k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f12042l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public float f12043l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f12044m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public float f12045m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f12046n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f12047n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f12048o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public a f12049o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f12050p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f12051p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f12052q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float f12053r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f12054s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f12055t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f12056u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f12057w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float f12058x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float f12059y;

    public interface a {
        void setPressAudioMapPressAnimator();

        void setUpAudioMapPressAnimator();

        void setVolumeControlValue(float f10);
    }

    public AudioMapMove(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12043l0 = 0.0f;
        this.f12045m0 = 0.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E3.AudioMap);
        this.b = typedArrayObtainStyledAttributes.getBoolean(0, true);
        this.e = typedArrayObtainStyledAttributes.getInt(3, 150);
        this.f12030f = typedArrayObtainStyledAttributes.getInt(3, 80);
        this.f12044m = getResources().getDimensionPixelSize(R.dimen.b_p);
        this.f12052q = getResources().getDimensionPixelSize(R.dimen.b_y);
        this.f12050p = getResources().getDimensionPixelSize(R.dimen.ba2);
        this.f12046n = getResources().getDimensionPixelSize(R.dimen.b_z);
        this.f12053r = getResources().getDimensionPixelSize(R.dimen.ba0);
        this.f12048o = getResources().getDimensionPixelSize(R.dimen.ba1);
        this.f12023a = getResources().getDimensionPixelSize(R.dimen.b_o);
        this.f12055t = getResources().getColor(R.color.audio_map_green_color);
        this.f12054s = getResources().getColor(R.color.audio_map_gradients_color);
        this.f12056u = getResources().getColor(R.color.audio_map_yellow_color);
        this.f12057w = getResources().getColor(R.color.audio_map_orange_color);
        this.f12058x = getResources().getDimensionPixelSize(R.dimen.b_r);
        this.f12059y = getResources().getDimensionPixelSize(R.dimen.b_n);
        this.f12021V = getResources().getDimensionPixelSize(R.dimen.b_s);
        this.f12022W = getResources().getDimensionPixelSize(R.dimen.b_t);
        this.f12024a0 = getResources().getDimensionPixelSize(R.dimen.b_r);
        this.f12035h0 = getResources().getDimensionPixelSize(R.dimen.b_r);
        this.f12037i0 = getResources().getDimensionPixelSize(R.dimen.b_r);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f12036i = paint;
        paint.setAntiAlias(this.b);
        this.f12036i.setStrokeWidth(1.0f);
        Paint paint2 = new Paint();
        this.f12038j = paint2;
        paint2.setAntiAlias(this.b);
        this.f12038j.setStrokeWidth(2.0f);
    }

    public static void a(AudioMapMove audioMapMove) {
        audioMapMove.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j10 = audioMapMove.f12051p0;
        if (j10 == 0 || jElapsedRealtime - j10 >= 33) {
            audioMapMove.f12051p0 = jElapsedRealtime;
            audioMapMove.invalidate();
        }
    }

    public final void b(float f10, float f11) {
        float f12 = (this.f12047n0 ? this.f12044m : this.f12052q) / 100.0f;
        int[] iArr = {(int) (f10 * f12), (int) (f11 * f12)};
        this.f12043l0 = this.f12035h0;
        this.f12045m0 = this.f12037i0;
        float f13 = this.f12024a0;
        float f14 = iArr[0];
        this.f12039j0 = f13 + f14;
        float f15 = iArr[1];
        this.f12041k0 = f13 + f15;
        this.f12031f0 = this.f12028d0;
        this.f12025b0 = f14;
        this.f12033g0 = this.f12029e0;
        this.f12027c0 = f15;
        ValueAnimator valueAnimator = this.f12032g;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f12032g.cancel();
        }
        if (this.f12032g == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f12032g = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(this.e);
            C0542c0.p(this.f12032g);
            this.f12032g.addUpdateListener(new C0547d0(this));
        }
        this.f12032g.start();
        ValueAnimator valueAnimator2 = this.f12034h;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.f12034h.cancel();
        }
        if (this.f12034h == null) {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f12034h = valueAnimatorOfFloat2;
            valueAnimatorOfFloat2.setDuration(this.f12030f);
            this.f12034h.setInterpolator(new e());
            this.f12034h.addUpdateListener(new C0552e0(this));
        }
        this.f12034h.start();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f12047n0) {
            canvas.save();
            float f10 = this.f12024a0;
            float f11 = this.f12058x;
            float f12 = this.f12023a;
            int[] iArr = {this.f12055t, this.f12054s, this.f12056u, this.f12057w};
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.f12036i.setShader(new LinearGradient(f10, f11, f12, f10, iArr, (float[]) null, tileMode));
            float f13 = this.f12025b0;
            float f14 = this.f12024a0;
            float f15 = f13 < f14 ? f14 : f13;
            this.f12025b0 = f15;
            float f16 = this.f12027c0;
            if (f16 < f14) {
                f16 = f14;
            }
            this.f12027c0 = f16;
            canvas.drawRect(f14, this.f12058x, f15, this.f12059y, this.f12036i);
            canvas.drawRect(this.f12024a0, this.f12021V, this.f12027c0, this.f12022W, this.f12036i);
            float f17 = this.f12024a0;
            this.f12038j.setShader(new LinearGradient(f17, this.f12058x, this.f12023a, f17, new int[]{this.f12055t, this.f12054s, this.f12056u, this.f12057w}, (float[]) null, tileMode));
            float f18 = this.f12028d0;
            float f19 = this.f12025b0;
            if (f18 <= f19) {
                this.f12031f0 = f19;
                canvas.drawLine(f19, this.f12058x, f19, this.f12059y, this.f12038j);
            } else {
                canvas.drawLine(f18, this.f12058x, f18, this.f12059y, this.f12038j);
            }
            float f20 = this.f12029e0;
            float f21 = this.f12027c0;
            if (f20 <= f21) {
                this.f12033g0 = f21;
                canvas.drawLine(f21, this.f12021V, f21, this.f12022W, this.f12038j);
            } else {
                canvas.drawLine(f20, this.f12021V, f20, this.f12022W, this.f12038j);
            }
            canvas.restore();
            return;
        }
        canvas.save();
        float f22 = this.f12046n;
        float f23 = this.f12048o;
        float f24 = f22 + this.f12050p;
        float f25 = f23 + this.f12052q;
        int[] iArr2 = {this.f12057w, this.f12056u, this.f12054s, this.f12055t};
        Shader.TileMode tileMode2 = Shader.TileMode.REPEAT;
        this.f12036i.setShader(new LinearGradient(f22, f23, f24, f25, iArr2, (float[]) null, tileMode2));
        float f26 = this.f12025b0;
        float f27 = this.f12024a0;
        if (f26 < f27) {
            f26 = f27;
        }
        this.f12025b0 = f26;
        float f28 = this.f12027c0;
        if (f28 >= f27) {
            f27 = f28;
        }
        this.f12027c0 = f27;
        float f29 = this.f12046n;
        float height = getHeight() - this.f12025b0;
        float f30 = this.f12048o;
        canvas.drawRect(f29, height, f30 + this.f12046n, f30 + this.f12052q, this.f12036i);
        canvas.drawRect(this.f12053r, getHeight() - this.f12027c0, this.f12046n + this.f12050p, this.f12048o + this.f12052q, this.f12036i);
        float f31 = this.f12046n;
        float f32 = this.f12048o;
        this.f12038j.setShader(new LinearGradient(f31, f32, f31 + this.f12050p, f32 + this.f12052q, new int[]{this.f12057w, this.f12056u, this.f12054s, this.f12055t}, (float[]) null, tileMode2));
        float f33 = this.f12028d0;
        float f34 = this.f12025b0;
        if (f33 <= f34) {
            this.f12031f0 = f34;
            canvas.drawLine(this.f12046n, getHeight() - this.f12025b0, this.f12048o + this.f12046n, getHeight() - this.f12025b0, this.f12038j);
        } else {
            canvas.drawLine(this.f12046n, getHeight() - this.f12028d0, this.f12048o + this.f12046n, getHeight() - this.f12028d0, this.f12038j);
        }
        float f35 = this.f12029e0;
        float f36 = this.f12027c0;
        if (f35 <= f36) {
            this.f12033g0 = f36;
            canvas.drawLine(this.f12053r, getHeight() - this.f12027c0, this.f12046n + this.f12050p, getHeight() - this.f12027c0, this.f12038j);
        } else {
            canvas.drawLine(this.f12053r, getHeight() - this.f12029e0, this.f12046n + this.f12050p, getHeight() - this.f12029e0, this.f12038j);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x2 = motionEvent.getX();
        float y10 = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f12040k = x2;
            this.f12042l = y10;
            a aVar = this.f12049o0;
            if (aVar != null) {
                aVar.setPressAudioMapPressAnimator();
            }
            return true;
        }
        if (action == 1) {
            a aVar2 = this.f12049o0;
            if (aVar2 != null) {
                aVar2.setUpAudioMapPressAnimator();
            }
        } else if (action == 2) {
            float f10 = this.f12040k - x2;
            this.f12040k = x2;
            float f11 = y10 - this.f12042l;
            this.f12042l = y10;
            a aVar3 = this.f12049o0;
            if (aVar3 != null) {
                if (!this.f12047n0) {
                    f10 = f11;
                }
                aVar3.setVolumeControlValue(f10);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setIsHorizontal(boolean z4) {
        this.f12047n0 = z4;
    }

    public void setOnAudioMapPressAnimatorListener(a aVar) {
        Log.d("AudioMapMove", "setOnAudioMapPressAnimatorListener()", new Object[0]);
        this.f12049o0 = aVar;
    }
}
