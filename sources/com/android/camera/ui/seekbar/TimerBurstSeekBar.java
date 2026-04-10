package com.android.camera.ui.seekbar;

import A.C0542c0;
import Sb.d;
import Sb.h;
import Xb.I;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.StyleRes;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.math.MathUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import miuix.animation.Folme;
import miuix.animation.IStateStyle;
import miuix.animation.base.AnimConfig;
import miuix.animation.property.ViewProperty;
import p5.C3136b;
import p5.InterfaceC3135a;
import p5.InterfaceC3137c;
import p5.InterfaceC3138d;
import r4.C3225a;

/* JADX INFO: loaded from: classes2.dex */
public class TimerBurstSeekBar extends View {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final Paint f16988V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final TextPaint f16989W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f16990a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final TextPaint f16991a0;
    public int b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Paint f16992b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16993c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f16994c0;
    public final float d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f16995d0;
    public final float e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f16996e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f16997f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public IStateStyle f16998f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f16999g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f17000g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f17001h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f17002h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f17003i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f17004i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f17005j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f17006j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17007k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final boolean f17008k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f17009l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f17010l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f17011m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public Drawable f17012m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f17013n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public Drawable f17014n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f17015o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public InterfaceC3137c f17016o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f17017p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public InterfaceC3135a f17018p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f17019q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public InterfaceC3138d f17020q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f17021r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final int f17022r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f17023s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final int f17024s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f17025t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f17026t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f17027u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f17028u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    @StyleRes
    public int f17029v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f17030w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final a f17031w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f17032x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final b f17033x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Paint f17034y;

    public class a extends ViewProperty {
        public a() {
            super("CircleX");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // miuix.animation.property.FloatProperty
        public final float getValue(View view) {
            return TimerBurstSeekBar.this.f17017p;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, float] */
        @Override // miuix.animation.property.FloatProperty
        public final void setValue(View view, float f10) {
            TimerBurstSeekBar.this.f17017p = f10;
            view.invalidate();
        }
    }

    public class b extends ViewProperty {
        public b() {
            super("scale");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // miuix.animation.property.FloatProperty
        public final float getValue(View view) {
            return TimerBurstSeekBar.this.f17015o;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, float] */
        @Override // miuix.animation.property.FloatProperty
        public final void setValue(View view, float f10) {
            TimerBurstSeekBar.this.f17015o = f10;
            view.invalidate();
        }
    }

    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f17037a;
    }

    public TimerBurstSeekBar(Context context, AttributeSet attributeSet) {
        float f10;
        float f11;
        super(context, attributeSet, -1, 0);
        this.f17019q = 0;
        this.f17032x = -1;
        this.f17000g0 = false;
        this.f17002h0 = false;
        this.f17004i0 = false;
        this.f17006j0 = false;
        this.f17008k0 = true;
        this.f17010l0 = true;
        this.f17029v0 = h.CameraSeekBar;
        this.f17031w0 = new a();
        this.f17033x0 = new b();
        this.f16990a = context;
        this.f16993c = getResources().getDimensionPixelSize(Sb.c.seek_bar_timer_rl_seek_container_height) + getResources().getDimensionPixelSize(Sb.c.seek_bar_timer_rl_seek_scale);
        this.f16999g = this.f16990a.getResources().getDimensionPixelSize(Sb.c.seek_bar_timer_circle_low_cv) / 2;
        this.f16990a.getResources().getDimensionPixelSize(Sb.c.seek_bar_timer_inner_low_height);
        this.f16997f = this.f16990a.getResources().getDimensionPixelSize(r1) / 2;
        this.e = this.f16990a.getResources().getDimensionPixelSize(Sb.c.seek_bar_timer_inner_high_height) / 2;
        this.d = this.f16990a.getResources().getDimensionPixelSize(r2) / 2;
        this.f17026t0 = context.getColor(Sb.b.white_alpha_12);
        this.f17022r0 = this.f16990a.getResources().getDimensionPixelSize(Sb.c.timer_menu_csb_slide_margin_top);
        this.f17024s0 = this.f16990a.getResources().getDimensionPixelSize(Sb.c.timer_menu_csb_slide_inner_radius);
        this.f17017p = this.d;
        this.f17001h = this.f16990a.getResources().getDimensionPixelSize(Sb.c.seek_bar_timer_infinity_height);
        this.f17003i = this.f16990a.getResources().getDimensionPixelSize(Sb.c.seek_bar_timer_infinity_width);
        this.f17005j = this.f16990a.getResources().getDimensionPixelSize(Sb.c.seek_bar_timer_between_infinity_and_number_height_delta);
        TextPaint textPaint = new TextPaint();
        this.f16989W = textPaint;
        textPaint.setAntiAlias(true);
        TextPaint textPaint2 = this.f16989W;
        Resources resources = this.f16990a.getResources();
        int i10 = Sb.c.camera_seek_bar_default_text_size;
        textPaint2.setTextSize(resources.getDimensionPixelSize(i10));
        TextPaint textPaint3 = this.f16989W;
        Paint.Align align = Paint.Align.CENTER;
        textPaint3.setTextAlign(align);
        TextPaint textPaint4 = new TextPaint();
        this.f16991a0 = textPaint4;
        textPaint4.setAntiAlias(true);
        this.f16991a0.setTextSize(this.f16990a.getResources().getDimensionPixelSize(i10));
        this.f16991a0.setTextAlign(align);
        Paint paint = new Paint();
        this.f17034y = paint;
        paint.setAntiAlias(true);
        this.f17034y.setStrokeWidth(context.getResources().getDimensionPixelSize(Sb.c.slide_switch_button_back_ground));
        this.f17034y.setStyle(Paint.Style.STROKE);
        Paint paint2 = new Paint();
        this.f16988V = paint2;
        paint2.setAntiAlias(true);
        this.f16988V.setStyle(Paint.Style.FILL);
        boolean zB = I.b(context);
        this.f16995d0 = zB;
        if (zB) {
            f10 = this.d;
            f11 = this.f17003i / 2.0f;
        } else {
            f10 = this.b;
            f11 = this.f17003i;
        }
        int iRound = Math.round(f10 - f11);
        this.f17007k = iRound;
        this.f17007k = getPaddingStart() + iRound;
        int iRound2 = Math.round(((this.f16989W.getTextSize() - this.f17001h) / 2.0f) + this.f17005j);
        this.f17011m = iRound2;
        this.f17009l = Math.round(iRound2 - this.f17001h);
        this.f17013n = Math.round(this.f17007k + this.f17003i);
    }

    private Drawable getInfinityNormalDrawable() {
        if (this.f17012m0 == null) {
            this.f17012m0 = ResourcesCompat.getDrawable(getResources(), d.ic_timerburst_infinity_config_normal, null);
        }
        return this.f17012m0;
    }

    private Drawable getInfinitySelectedDrawable() {
        if (this.f17014n0 == null) {
            this.f17014n0 = ResourcesCompat.getDrawable(getResources(), d.ic_timerburst_infinity_config_selected, null);
        }
        return this.f17014n0;
    }

    private Paint getPinPointPaint() {
        if (this.f16992b0 == null) {
            Paint paint = new Paint();
            this.f16992b0 = paint;
            paint.setStyle(Paint.Style.FILL);
            this.f16992b0.setColor(-1);
            this.f16992b0.setAntiAlias(true);
        }
        return this.f16992b0;
    }

    public final float a(int i10, c cVar) {
        if (Integer.MAX_VALUE / this.f17025t == i10) {
            i10 = this.f17030w;
        }
        int i11 = this.f17021r;
        int i12 = this.f17030w;
        float f10 = (i10 - i11) / (i12 - i11);
        if (cVar != null) {
            if (f10 < 0.03f || i10 == i11) {
                cVar.f17037a = 1;
            } else if (0.89f < f10 && f10 < 0.92f) {
                cVar.f17037a = 2;
            } else if (f10 > 0.92f && f10 < 1.0f) {
                cVar.f17037a = 4;
            } else if (i10 == i12 || f10 == 1.0f) {
                cVar.f17037a = 3;
            } else {
                cVar.f17037a = 0;
            }
        }
        if (i10 == i11) {
            return this.d;
        }
        if (i10 == i12) {
            return this.b - this.d;
        }
        float f11 = f10 < 0.03f ? (f10 / 0.03f) * 0.1f : f10 > 0.98f ? (((f10 - 0.98f) / 0.02f) * 0.1f) + 0.9f : (((f10 - 0.03f) / 0.95000005f) * 0.79999995f) + 0.1f;
        float f12 = this.d;
        float f13 = this.b;
        return MathUtils.clamp(((f13 - (2.0f * f12)) * f11) + f12, f12 + 1.0f, (f13 - f12) - 1.0f);
    }

    @JacocoForceIgnore
    public final float b(int i10, c cVar) {
        if (Integer.MAX_VALUE / this.f17025t == i10) {
            i10 = this.f17030w;
        }
        int i11 = this.f17021r;
        int i12 = this.f17030w;
        float f10 = (i10 - i11) / (i12 - i11);
        if (cVar != null) {
            if (f10 < 0.03f || i10 == i11) {
                cVar.f17037a = 1;
            } else if (0.89f < f10 && f10 < 0.92f) {
                cVar.f17037a = 2;
            } else if (f10 > 0.92f && f10 < 1.0f) {
                cVar.f17037a = 4;
            } else if (i10 == i12 || f10 == 1.0f) {
                cVar.f17037a = 3;
            } else {
                cVar.f17037a = 0;
            }
        }
        if (i10 == i12) {
            return this.d;
        }
        if (i10 == i11) {
            return this.b - this.d;
        }
        float f11 = f10 < 0.03f ? (f10 / 0.03f) * 0.1f : f10 > 0.98f ? (((f10 - 0.98f) / 0.02f) * 0.1f) + 0.9f : (((f10 - 0.03f) / 0.95000005f) * 0.79999995f) + 0.1f;
        float f12 = this.b;
        float f13 = this.d;
        return MathUtils.clamp(f12 - (((f12 - (2.0f * f13)) * f11) + f13), f13 + 1.0f, (f12 - f13) - 1.0f);
    }

    public final int c(float f10, c cVar) {
        if (!this.f17004i0) {
            float f11 = this.d;
            float f12 = this.b;
            float f13 = (f10 - f11) / (f12 - (2.0f * f11));
            if (f13 < 0.1f) {
                cVar.f17037a = 1;
            } else if (f13 > 0.9f) {
                cVar.f17037a = 2;
            } else {
                cVar.f17037a = 0;
            }
            if (f10 == f11) {
                return this.f17021r;
            }
            if (f10 == f12 - f11) {
                return this.f17023s;
            }
            float f14 = f13 < 0.1f ? (f13 / 0.1f) * 0.03f : f13 > 0.9f ? (((f13 - 0.9f) / 0.1f) * 0.03f) + 0.97f : (((f13 - 0.1f) / 0.8f) * 0.94f) + 0.03f;
            return MathUtils.clamp(Math.round(f14 * (this.f17023s - r1)) + this.f17021r, this.f17021r + 1, this.f17023s - 1);
        }
        if (!this.f16995d0) {
            float f15 = this.d;
            float f16 = this.b;
            float f17 = (f10 - f15) / (f16 - (2.0f * f15));
            if (f10 == f15 || f17 < 0.1f) {
                cVar.f17037a = 1;
            } else if (f10 == f16 - f15 || f17 == 1.0f) {
                cVar.f17037a = 3;
            } else if (f17 > 0.82421046f && f17 < 0.9265306f) {
                cVar.f17037a = 2;
            } else if (f17 <= 0.9265306f || f17 >= 1.0f) {
                cVar.f17037a = 0;
            } else {
                cVar.f17037a = 4;
            }
            if (f10 == f15) {
                return this.f17021r;
            }
            if (f10 == f16 - f15) {
                return this.f17030w;
            }
            float fD = f17 < 0.1f ? (f17 / 0.1f) * 0.03f : f17 > 0.9f ? C0542c0.d(f17, 0.9f, 0.19999999f, 0.98f) : (((f17 - 0.1f) / 0.79999995f) * 0.95000005f) + 0.03f;
            return MathUtils.clamp(Math.round(fD * (this.f17030w - r1)) + this.f17021r, this.f17021r + 1, this.f17030w - 1);
        }
        float f18 = this.d;
        float f19 = this.b;
        float f20 = (f10 - f18) / (f19 - (2.0f * f18));
        if (f10 == f19 - f18 || f20 > 0.9f) {
            cVar.f17037a = 1;
        } else if (f10 == f18 || f20 == 0.0f) {
            cVar.f17037a = 3;
        } else if (f20 < 0.17578954f && f20 > 0.0734694f) {
            cVar.f17037a = 2;
        } else if (f20 >= 0.0734694f || f20 <= 0.0f) {
            cVar.f17037a = 0;
        } else {
            cVar.f17037a = 4;
        }
        if (f10 == f18) {
            return this.f17030w;
        }
        if (f10 == f19 - f18) {
            return this.f17021r;
        }
        float fD2 = f20 < 0.1f ? (f20 / 0.1f) * 0.03f : f20 > 0.9f ? C0542c0.d(f20, 0.9f, 0.19999999f, 0.98f) : (((f20 - 0.1f) / 0.79999995f) * 0.95000005f) + 0.03f;
        int i10 = this.f17030w;
        int i11 = this.f17021r;
        return MathUtils.clamp((i10 + i11) - (Math.round(fD2 * (i10 - i11)) + i11), this.f17021r + 1, this.f17030w - 1);
    }

    @SuppressLint({"ResourceType"})
    public final String d(int i10) {
        InterfaceC3138d interfaceC3138d = this.f17020q0;
        if (interfaceC3138d != null) {
            return interfaceC3138d.a(i10);
        }
        return (i10 * this.f17025t) + "";
    }

    public final void e() {
        this.f16989W.setColor(C3225a.a(this.f16990a, this.f17029v0, Sb.a.normalTextColor));
        this.f16991a0.setColor(C3225a.a(this.f16990a, this.f17029v0, Sb.a.currentTextColor));
        this.f17034y.setColor(C3225a.a(this.f16990a, this.f17029v0, Sb.a.backgroundColor));
        getPinPointPaint().setColor(this.f16994c0 ? C3225a.a(this.f16990a, this.f17029v0, Sb.a.overPinCircleColor) : C3225a.a(this.f16990a, this.f17029v0, Sb.a.pinCircleColor));
        DrawableCompat.setTint(getInfinityNormalDrawable(), C3225a.a(this.f16990a, this.f17029v0, Sb.a.infinityConfigColor));
        DrawableCompat.setTint(getInfinitySelectedDrawable(), C3225a.a(this.f16990a, this.f17029v0, Sb.a.infinityConfigSelectedColor));
    }

    public final void f() {
        IStateStyle iStateStyleState = Folme.useAt(this).state();
        b bVar = this.f17033x0;
        iStateStyleState.setTo(bVar, Float.valueOf(this.f17015o)).to(bVar, Float.valueOf(0.0f), new AnimConfig().setEase(-2, 0.9f, 0.3f));
    }

    public final void g(int i10, boolean z4) {
        this.f17028u0 = z4;
        this.f17026t0 = i10;
        this.f16988V.setColor(i10);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f17018p0 = null;
        this.f17016o0 = null;
        this.f17020q0 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x017d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f10;
        float f11;
        int i10;
        float f12;
        float f13;
        int i11;
        boolean z4;
        float fB;
        if (this.f16996e0) {
            this.b = (getWidth() - getPaddingStart()) - getPaddingEnd();
            c cVar = new c();
            float f14 = this.f17017p;
            if (f14 == 0.0f || this.f17027u != c(f14, cVar)) {
                int i12 = this.f17027u;
                if (this.f17004i0) {
                    fB = this.f16995d0 ? b(i12, cVar) : a(i12, cVar);
                } else {
                    int i13 = this.f17021r;
                    int i14 = this.f17023s;
                    float f15 = (i12 - i13) / (i14 - i13);
                    if (f15 < 0.03f) {
                        cVar.f17037a = 1;
                    } else if (f15 > 0.97f) {
                        cVar.f17037a = 2;
                    } else {
                        cVar.f17037a = 0;
                    }
                    if (i12 == i13) {
                        fB = this.d;
                    } else if (i12 == i14) {
                        fB = this.b - this.d;
                    } else {
                        float f16 = f15 < 0.03f ? (f15 / 0.03f) * 0.1f : f15 > 0.97f ? (((f15 - 0.97f) / 0.03f) * 0.1f) + 0.9f : (((f15 - 0.03f) / 0.94f) * 0.8f) + 0.1f;
                        float f17 = this.d;
                        float f18 = this.b;
                        fB = MathUtils.clamp(((f18 - (f17 * 2.0f)) * f16) + f17, f17 + 1.0f, (f18 - f17) - 1.0f);
                    }
                }
                this.f17017p = fB;
            }
            if (this.f16995d0 && !this.f17004i0) {
                this.f17017p = this.b - this.f17017p;
            }
            this.f17019q = cVar.f17037a;
            this.f16996e0 = false;
        }
        float f19 = this.f17022r0;
        canvas.save();
        canvas.drawRoundRect(getPaddingStart() + 3.0f, ((this.f16993c - (this.d * 2.0f)) + 3.0f) - this.f17022r0, (getPaddingStart() + this.b) - 3.0f, (this.f16993c - 3.0f) - this.f17022r0, f19, f19, this.f17034y);
        canvas.restore();
        float f20 = this.f16997f;
        float f21 = (((this.e - f20) * this.f17015o) / 100.0f) + f20;
        float f22 = this.f17024s0;
        canvas.save();
        float paddingStart = ((this.f16995d0 ? this.f17017p : this.d) - f21) + getPaddingStart();
        float f23 = this.f16993c;
        float f24 = this.d;
        canvas.drawRoundRect(paddingStart, ((f23 - f24) - f21) - this.f17022r0, (this.f16995d0 ? this.b - f24 : this.f17017p) + f21 + getPaddingStart(), ((this.f16993c - this.d) + f21) - this.f17022r0, f22, f22, this.f16988V);
        canvas.restore();
        int i15 = this.f17032x;
        if (i15 > 0) {
            if (this.f16995d0) {
                z4 = (this.f16999g * 4.0f) + b(i15, null) > this.f17017p;
            } else if (a(i15, null) - (this.f16999g * 4.0f) < this.f17017p) {
            }
            this.f16994c0 = z4;
            float fB2 = this.f16995d0 ? b(this.f17032x, null) : a(this.f17032x, null);
            getPinPointPaint().setColor(this.f16994c0 ? C3225a.a(this.f16990a, this.f17029v0, Sb.a.overPinCircleColor) : C3225a.a(this.f16990a, this.f17029v0, Sb.a.pinCircleColor));
            canvas.save();
            canvas.drawCircle(fB2 + getPaddingStart(), ((this.f16993c - this.d) - (f21 / 2.0f)) + (this.f17022r0 / 3), this.f16999g, getPinPointPaint());
            canvas.restore();
        }
        Rect rect = new Rect();
        float f25 = ((this.f17015o * (-10.0f)) / 100.0f) + 10.0f;
        if (this.f17019q != 1 && !this.f17002h0) {
            canvas.save();
            Paint.FontMetrics fontMetrics = this.f16989W.getFontMetrics();
            this.f16989W.getTextBounds(d(this.f17021r), 0, d(this.f17021r).length(), rect);
            float f26 = fontMetrics.bottom;
            float fHeight = (((f26 - fontMetrics.top) / 2.0f) + (rect.height() / 2.0f)) - f26;
            if (this.f16995d0) {
                canvas.drawText(d(this.f17021r), (getPaddingStart() + this.b) - (rect.width() / 2.0f), fHeight + f25, this.f16989W);
            } else {
                canvas.drawText(d(this.f17021r), (rect.width() / 2.0f) + getPaddingStart(), fHeight + f25, this.f16989W);
            }
            canvas.restore();
        }
        if (this.f17010l0 && (i11 = this.f17019q) != 2 && i11 != 4 && !this.f17002h0) {
            canvas.save();
            Paint.FontMetrics fontMetrics2 = this.f16989W.getFontMetrics();
            this.f16989W.getTextBounds(d(this.f17023s), 0, d(this.f17023s).length(), rect);
            float f27 = fontMetrics2.bottom;
            float fHeight2 = (((f27 - fontMetrics2.top) / 2.0f) + (rect.height() / 2.0f)) - f27;
            if (this.f17004i0) {
                float f28 = this.b;
                float f29 = this.d;
                float f30 = ((f28 - (f29 * 2.0f)) * 0.9f) + f29;
                if (this.f16995d0) {
                    canvas.drawText(d(this.f17023s), (getPaddingStart() + this.b) - f30, fHeight2 + f25, this.f16989W);
                } else {
                    canvas.drawText(d(this.f17023s), getPaddingStart() + f30, fHeight2 + f25, this.f16989W);
                }
            } else if (this.f16995d0) {
                canvas.drawText(d(this.f17023s), (rect.width() / 2.0f) + getPaddingStart(), fHeight2 + f25, this.f16989W);
            } else {
                canvas.drawText(d(this.f17023s), (getPaddingStart() + this.b) - (rect.width() / 2.0f), fHeight2 + f25, this.f16989W);
            }
            canvas.restore();
        }
        if (this.f17004i0 && (i10 = this.f17019q) != 3 && i10 != 4 && !this.f17002h0) {
            canvas.save();
            Paint.FontMetrics fontMetrics3 = this.f16989W.getFontMetrics();
            this.f16989W.getTextBounds(d(this.f17023s), 0, d(this.f17023s).length(), rect);
            float f31 = fontMetrics3.bottom;
            float fHeight3 = (((f31 - fontMetrics3.top) / 2.0f) + (rect.height() / 2.0f)) - f31;
            if (this.f16995d0) {
                f12 = this.d;
                f13 = this.f17003i / 2.0f;
            } else {
                f12 = this.b;
                f13 = this.f17003i;
            }
            int iRound = Math.round(f12 - f13);
            this.f17007k = iRound;
            this.f17007k = getPaddingStart() + iRound;
            int iRound2 = Math.round(((fHeight3 + f25) - ((this.f16989W.getTextSize() - this.f17001h) / 2.0f)) + this.f17005j);
            this.f17011m = iRound2;
            this.f17009l = Math.round(iRound2 - this.f17001h);
            this.f17013n = Math.round(this.f17007k + this.f17003i);
            getInfinityNormalDrawable().setBounds(this.f17007k, this.f17009l, this.f17013n, this.f17011m);
            getInfinityNormalDrawable().draw(canvas);
            canvas.restore();
        }
        canvas.save();
        Paint.FontMetrics fontMetrics4 = this.f16989W.getFontMetrics();
        this.f16989W.getTextBounds(d(this.f17023s), 0, d(this.f17023s).length(), rect);
        float f32 = fontMetrics4.bottom;
        float fHeight4 = (((f32 - fontMetrics4.top) / 2.0f) + (rect.height() / 2.0f)) - f32;
        int i16 = this.f17027u;
        if (i16 == this.f17030w || i16 == Integer.MAX_VALUE / this.f17025t) {
            if (this.f16995d0) {
                f10 = this.d;
                f11 = this.f17003i / 2.0f;
            } else {
                f10 = this.b;
                f11 = this.f17003i;
            }
            int iRound3 = Math.round(f10 - f11);
            this.f17007k = iRound3;
            this.f17007k = getPaddingStart() + iRound3;
            int iRound4 = Math.round(((fHeight4 + f25) - ((this.f16989W.getTextSize() - this.f17001h) / 2.0f)) + this.f17005j);
            this.f17011m = iRound4;
            this.f17009l = Math.round(iRound4 - this.f17001h);
            this.f17013n = Math.round(this.f17007k + this.f17003i);
            getInfinitySelectedDrawable().setBounds(this.f17007k, this.f17009l, this.f17013n, this.f17011m);
            getInfinitySelectedDrawable().draw(canvas);
        } else {
            this.f16991a0.getTextBounds(d(i16), 0, d(this.f17027u).length(), rect);
            Paint.FontMetrics fontMetrics5 = this.f16991a0.getFontMetrics();
            float fHeight5 = rect.height() / 2;
            float f33 = fontMetrics5.bottom;
            float f34 = (((f33 - fontMetrics5.top) / 2.0f) + fHeight5) - f33;
            float fWidth = this.f17017p;
            if (fWidth - (rect.width() / 2.0f) < 0.0f) {
                fWidth = (fWidth - this.d) + (rect.width() / 2.0f);
            } else if ((rect.width() / 2.0f) + fWidth > this.b) {
                fWidth = (fWidth + this.d) - (rect.width() / 2.0f);
            }
            canvas.drawText(d(this.f17027u), getPaddingStart() + fWidth, f34 + f25, this.f16991a0);
        }
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i10;
        if (!isEnabled()) {
            return false;
        }
        motionEvent.setLocation(motionEvent.getX() - getPaddingStart(), motionEvent.getY());
        int action = motionEvent.getAction();
        a aVar = this.f17031w0;
        if (action == 0) {
            InterfaceC3135a interfaceC3135a = this.f17018p0;
            if (interfaceC3135a != null) {
                interfaceC3135a.a();
            }
            this.f16998f0 = Folme.useAt(this).state().setTo(aVar, Float.valueOf(this.f17017p));
        } else if (action == 1) {
            f();
            this.f17000g0 = false;
            InterfaceC3135a interfaceC3135a2 = this.f17018p0;
            if (interfaceC3135a2 != null) {
                interfaceC3135a2.d();
            }
        } else if (action != 2) {
            if (action == 3) {
            }
        } else if (!this.f17000g0) {
            f();
            this.f17000g0 = true;
        }
        if (this.f17008k0 && !this.f17028u0) {
            return false;
        }
        c cVar = new c();
        float x2 = motionEvent.getX();
        float f10 = this.d;
        float fClamp = MathUtils.clamp(x2, f10, this.b - f10);
        int iC = c(fClamp, cVar);
        if (this.f16995d0 && !this.f17004i0) {
            iC = (this.f17023s + this.f17021r) - iC;
            int i11 = cVar.f17037a;
            if (i11 == 1) {
                cVar.f17037a = 2;
            } else if (i11 == 2) {
                cVar.f17037a = 1;
            }
        }
        boolean z4 = iC != this.f17027u;
        this.f17027u = iC;
        this.f17019q = cVar.f17037a;
        IStateStyle iStateStyle = this.f16998f0;
        if (iStateStyle == null) {
            return true;
        }
        iStateStyle.to(aVar, Float.valueOf(fClamp), new AnimConfig().setEase(-2, 0.9f, 0.3f));
        if (!z4) {
            return true;
        }
        InterfaceC3135a interfaceC3135a3 = this.f17018p0;
        if (interfaceC3135a3 != null && (((i10 = this.f17032x) > 0 && i10 == iC) || (this.f17004i0 && this.f17006j0 && this.f17023s == iC))) {
            interfaceC3135a3.c();
        }
        this.f17006j0 = iC < this.f17023s;
        if (iC == this.f17030w) {
            iC = Integer.MAX_VALUE / this.f17025t;
        }
        this.f17016o0.G6(this, fClamp, iC, this.f17025t);
        return true;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        if (i10 != 0) {
            Folme.clean(this);
        }
    }

    public void setForceHideEdgeValue(boolean z4) {
        this.f17002h0 = z4;
    }

    public void setMoveStateListener(InterfaceC3135a interfaceC3135a) {
        this.f17018p0 = interfaceC3135a;
    }

    public void setNeedDrawMax(boolean z4) {
        this.f17010l0 = z4;
    }

    public void setPinValue(int i10) {
        if (i10 < this.f17021r || i10 > this.f17023s) {
            return;
        }
        this.f17032x = i10;
    }

    public void setSeekBarConfig(C3136b c3136b) {
        this.f16996e0 = true;
        this.f17017p = c3136b.d;
        int[] iArr = c3136b.f27448a;
        this.f17021r = iArr[0];
        int i10 = iArr[1];
        this.f17023s = i10;
        this.f17030w = i10 + 1;
        this.f16995d0 = I.b(this.f16990a);
        this.f17027u = c3136b.b;
        setPinValue(c3136b.f27449c);
        this.f17025t = c3136b.e;
        this.f17020q0 = c3136b.f27450f;
        this.f17004i0 = c3136b.f27451g;
        this.f17006j0 = true;
        this.f17029v0 = c3136b.f27452h;
        this.f17026t0 = c3136b.f27454j;
        e();
        this.f16988V.setColor(this.f17026t0);
        invalidate();
        Typeface typeface = c3136b.f27453i;
        if (typeface != null) {
            this.f16989W.setTypeface(typeface);
            this.f16991a0.setTypeface(typeface);
        }
        setForceHideEdgeValue(c3136b.f27456l);
        setMoveStateListener(c3136b.f27457m);
        setSeekBarValueListener(c3136b.f27458n);
        invalidate();
    }

    public void setSeekBarValueListener(InterfaceC3137c interfaceC3137c) {
        this.f17016o0 = interfaceC3137c;
    }
}
