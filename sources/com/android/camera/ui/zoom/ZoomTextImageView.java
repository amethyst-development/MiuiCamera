package com.android.camera.ui.zoom;

import A.X;
import M.i;
import P5.C0998h;
import Ui.g;
import Y.a;
import Y.d;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Keep;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.module.LongExposureModule;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.common.MiThemeOperationZoomInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import f0.b0;
import f0.u0;
import g6.C2634a;
import java.util.Iterator;
import kotlin.jvm.internal.l;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;
import w9.C3596a;
import w9.b;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public class ZoomTextImageView extends View {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f17157V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f17158W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17159a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f17160a0;
    public int b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f17161b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17162c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f17163c0;
    public String d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f17164d0;
    public final Paint e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f17165e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f17166f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f17167f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f17168g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f17169g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f17170h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f17171h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextPaint f17172i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public float f17173i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextPaint f17174j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f17175j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextPaint f17176k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f17177k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f17178l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public float f17179l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f17180m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public float[] f17181m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f17182n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f17183o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f17184p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f17185q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f17186r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f17187s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ObjectAnimator f17188t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f17189u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f17190w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f17191x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f17192y;

    public ZoomTextImageView(Context context, boolean z4, boolean z7) {
        super(context, null, -1, -1);
        this.b = 160;
        this.f17178l = true;
        this.f17163c0 = 0.0f;
        this.f17164d0 = 0.0f;
        this.f17165e0 = 0.0f;
        this.f17167f0 = 0.0f;
        this.f17169g0 = 0.0f;
        this.f17177k0 = false;
        this.f17179l0 = 23.0f;
        Paint paint = new Paint(1);
        this.e = paint;
        paint.setTextSize(getResources().getDimensionPixelSize(R.dimen.e11));
        if (MiThemeCompat.getImpl().getOperationCommon().getCustomFont() != null) {
            C2634a.e(this.e, MiThemeCompat.getImpl().getOperationCommon().getCustomFont(), LongExposureModule.NEXT_UPDATE_DELAY);
        } else {
            C2634a.h(this.e, Typeface.create("sans-serif-medium", 0));
        }
        Paint paint2 = new Paint(this.e);
        this.f17170h = paint2;
        paint2.setTextSize(getResources().getDimensionPixelSize(R.dimen.e12));
        this.f17166f = new Paint(1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.h_x, new int[]{android.R.attr.shadowColor, android.R.attr.shadowRadius});
        this.f17180m = typedArrayObtainStyledAttributes.getFloat(typedArrayObtainStyledAttributes.getIndex(1), this.f17180m);
        typedArrayObtainStyledAttributes.getColor(typedArrayObtainStyledAttributes.getIndex(0), Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        this.f17183o = getResources().getColor(R.color.zoom_button_background_color);
        Paint paint3 = new Paint(this.e);
        this.f17168g = paint3;
        paint3.setTextSize(getResources().getDimensionPixelSize(R.dimen.e13));
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.bf7);
        int color = context.getColor(R.color.alpha24_black);
        TextPaint textPaint = new TextPaint(this.e);
        this.f17172i = textPaint;
        Paint.Style style = Paint.Style.STROKE;
        textPaint.setStyle(style);
        this.f17172i.setColor(color);
        this.f17172i.setStrokeWidth(dimensionPixelSize);
        TextPaint textPaint2 = new TextPaint(this.f17170h);
        this.f17174j = textPaint2;
        textPaint2.setStyle(style);
        this.f17174j.setColor(color);
        this.f17174j.setStrokeWidth(dimensionPixelSize);
        TextPaint textPaint3 = new TextPaint(this.f17168g);
        this.f17176k = textPaint3;
        textPaint3.setStyle(style);
        this.f17176k.setColor(color);
        this.f17176k.setStrokeWidth(dimensionPixelSize);
    }

    public final void a(Canvas canvas, String str, float f10, float f11, Paint paint) {
        if (this.f17178l) {
            canvas.drawText(str, f10, f11, paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i10, boolean z4) {
        int iA;
        boolean z7 = false;
        boolean zI = a.f10219f.i();
        int iB = ((u0) Z.a.i().v(u0.class)).b();
        this.f17186r = d.f10231c.a(R.color.zoom_button_digits_text_color_cv, zI);
        this.f17187s = getResources().getColor(R.color.zoom_button_digits_text_select_color, null);
        this.e.setColor(this.f17186r);
        this.f17170h.setColor(this.f17186r);
        this.f17168g.setColor(this.f17186r);
        int color = getResources().getColor(R.color.zoom_button_background_color, null);
        int i11 = this.f17159a;
        int i12 = R.color.zoom_button_background_select_color;
        if (i11 == 0 || i11 == 1) {
            i.m(this);
            this.f17166f.setStyle(Paint.Style.FILL);
            int iA2 = z4 ? d.f10231c.a(R.color.zoom_button_background_1_1_color, zI) : d.f10231c.a(R.color.zoom_button_background_color, zI);
            this.f17183o = iA2;
            this.f17185q = d.f10231c.a(R.color.zoom_button_background_select_color, zI);
            if (this.f17182n) {
                return;
            }
            setBackgroundColor(iA2);
            return;
        }
        if (i11 == 2) {
            i.m(this);
            this.f17166f.setStyle(Paint.Style.FILL);
            int iA3 = z4 ? d.f10231c.a(R.color.zoom_button_background_1_1_color, zI) : d.f10231c.a(R.color.zoom_button_background_color, zI);
            this.f17183o = iA3;
            this.f17185q = d.f10231c.a(R.color.zoom_button_background_select_color, zI);
            setBackgroundColor(iA3);
            return;
        }
        if (i11 != 5 && i11 != 6 && i11 != 7 && i11 != 9) {
            this.f17166f.setStyle(Paint.Style.FILL);
            this.f17183o = d.f10231c.a(R.color.zoom_button_ring_color_cv, zI);
            int iA4 = d.f10231c.a(R.color.zoom_button_background_select_color, zI);
            this.f17185q = iA4;
            setBackgroundColor(iA4);
            if (this.f17159a == 4) {
                int iA5 = d.f10231c.a(R.color.zoom_button_index_select_color, zI);
                this.f17185q = iA5;
                this.f17170h.setColor(iA5);
                Typeface typefaceCreate = Typeface.create("mipro-medium", 0);
                C2634a.h(this.e, typefaceCreate);
                C2634a.h(this.f17170h, typefaceCreate);
                if (iB == 0) {
                    this.f17185q = d.f10231c.a(R.color.zoom_ratio_toggle_view_square_bg_color, zI);
                }
            }
            if (iB == 4) {
                this.f17183o = d.f10231c.a(R.color.zoom_ratio_toggle_view_square_bg_color, zI);
                this.f17185q = d.f10231c.a(R.color.zoom_ratio_toggle_view_square_bg_color, zI);
            }
            if (this.f17182n) {
                invalidate();
                return;
            }
            return;
        }
        this.f17166f.setStyle(Paint.Style.FILL);
        this.f17183o = d.f10231c.a(R.color.zoom_button_ring_color_cv, zI);
        boolean z10 = (iB != 4 || C3294f.f28108n || zI) ? false : true;
        if (C3290b.Y()) {
            if ((iB == 0 || iB == 1) && !zI) {
                z7 = true;
            }
            z10 = z7;
        } else {
            boolean z11 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.c()) {
                if (C3290b.Q() || z10) {
                }
                z10 = z7;
            } else if (C3594c.f29859c) {
                boolean z12 = i10 == 167 || i10 == 180;
                if ((iB == 4 && C3294f.f28108n) || (iB == 5 && !z12 && !C3294f.f28108n)) {
                }
                z10 = z7;
            } else if (C3594c.d()) {
                if (C3290b.P() || z10) {
                }
                z10 = z7;
            }
        }
        d dVar = d.f10231c;
        if (C3290b.c() || C3290b.U()) {
            iA = dVar.a(R.color.panel_entrance_bg_pad_color, zI);
        } else {
            if (z10) {
                i12 = R.color.zoom_ratio_toggle_view_square_bg_color;
            }
            iA = dVar.a(i12, zI);
        }
        this.f17185q = iA;
        if (z10) {
            this.f17183o = d.f10231c.a(R.color.zoom_ratio_toggle_view_square_bg_color, zI);
        }
        setBackgroundColor(color);
    }

    public final void c(int i10, int i11) {
        this.f17159a = i10;
        this.b = i11;
        b(i11, false);
    }

    public final void d(float f10, boolean z4) {
        String strValueOf;
        float fZ = Ag.a.z(f10);
        String strValueOf2 = ((fZ * 10.0f) % 10.0f == 0.0f || fZ >= 100.0f) ? String.valueOf((int) fZ) : String.valueOf(fZ);
        if (!this.f17177k0) {
            setText(strValueOf2);
            if (z4) {
                setContentDescription("");
                return;
            } else {
                String strValueOf3 = String.valueOf(fZ);
                setContentDescription(TextUtils.isEmpty(strValueOf3) ? "" : getContext().getString(R.string.es7, strValueOf3));
                return;
            }
        }
        if (this.f17181m0 != null) {
            int i10 = 0;
            while (true) {
                float[] fArr = this.f17181m0;
                if (i10 >= fArr.length) {
                    strValueOf = String.valueOf((int) fZ);
                    break;
                } else {
                    if (Math.abs(fZ - fArr[i10]) < 0.05f) {
                        strValueOf = String.valueOf((int) this.f17181m0[i10 + 1]);
                        break;
                    }
                    i10 += 2;
                }
            }
        } else {
            strValueOf = String.valueOf(Math.round((fZ / 1.0f) * this.f17179l0));
        }
        String str = this.d;
        if (str != null && !str.equals("")) {
            strValueOf = this.d;
        }
        if (h.Q0(this.b) && !C0998h.z1() && !TextUtils.isEmpty(strValueOf)) {
            b0 b0Var = (b0) Z.a.i().v(b0.class);
            float f11 = Float.parseFloat(strValueOf);
            C3596a c3596a = b0Var.f21786a;
            if (c3596a != null) {
                Iterator<b> it = c3596a.f29875h.iterator();
                l.e(it, "iterator(...)");
                float f12 = -1.0f;
                float f13 = 0.0f;
                while (it.hasNext()) {
                    b next = it.next();
                    float fAbs = (float) Math.abs(f11 - next.f29887c);
                    if (fAbs < f12 || f12 < 0.0f) {
                        f13 = next.f29887c;
                        f12 = fAbs;
                    }
                }
                f11 = f13;
            }
            strValueOf = String.valueOf((int) f11);
        }
        setText(strValueOf);
        setContentDescription(TextUtils.isEmpty(strValueOf) ? "" : getContext().getString(R.string.erx, strValueOf));
    }

    public final void e(boolean z4, boolean z7) {
        if (this.f17182n == z4) {
            return;
        }
        ObjectAnimator objectAnimator = this.f17188t;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.f17188t.cancel();
            this.f17188t.end();
        }
        this.f17182n = z4;
        setSelected(z4);
        if (!z7) {
            this.f17184p = z4 ? this.f17185q : this.f17183o;
            invalidate();
            return;
        }
        if (z4) {
            this.f17188t = ObjectAnimator.ofInt(this, TtmlNode.ATTR_TTS_BACKGROUND_COLOR, this.f17183o, this.f17185q);
        } else {
            this.f17188t = ObjectAnimator.ofInt(this, TtmlNode.ATTR_TTS_BACKGROUND_COLOR, this.f17185q, this.f17183o);
        }
        this.f17188t.setDuration(200L);
        this.f17188t.setEvaluator(new ArgbEvaluator());
        this.f17188t.setInterpolator(new g());
        this.f17188t.start();
    }

    public String getCurrentText() {
        return this.f17162c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        String str;
        float f10;
        if (this.f17190w == 0) {
            this.f17190w = getWidth();
        }
        if (this.f17191x == 0) {
            this.f17191x = getHeight();
        }
        if (this.f17192y == 0) {
            this.f17192y = getPaddingLeft();
        }
        if (this.f17157V == 0) {
            this.f17157V = getPaddingRight();
        }
        if (this.f17158W == 0) {
            this.f17158W = getPaddingTop();
        }
        if (this.f17160a0 == 0) {
            this.f17160a0 = getPaddingBottom();
        }
        this.f17161b0 = ((this.f17191x - this.f17158W) - this.f17160a0) / 2.0f;
        int i10 = this.f17159a;
        switch (i10) {
            case 0:
                if (this.f17162c != null) {
                    this.f17166f.setColor(this.f17184p);
                    float f11 = this.f17161b0;
                    canvas.drawCircle(this.f17192y + f11, this.f17158W + f11, f11, this.f17166f);
                    if (this.f17182n) {
                        this.e.setColor(this.f17187s);
                    } else {
                        this.e.setColor(this.f17186r);
                    }
                    canvas.save();
                    float f12 = this.f17189u;
                    float f13 = this.f17161b0;
                    canvas.rotate(f12, this.f17192y + f13, f13 + this.f17158W);
                    canvas.translate(0.0f, this.f17161b0 + this.f17158W);
                    if (this.f17182n) {
                        a(canvas, this.f17162c, (this.f17192y + this.f17161b0) - ((this.f17171h0 + this.f17163c0) / 2.0f), ((-this.f17173i0) / 2.0f) + 1.0f, this.f17172i);
                        canvas.drawText(this.f17162c, (this.f17192y + this.f17161b0) - ((this.f17171h0 + this.f17163c0) / 2.0f), ((-this.f17173i0) / 2.0f) + 1.0f, this.e);
                        a(canvas, "x", X.e(((this.f17190w - r0) - this.f17157V) + this.f17171h0, this.f17163c0, 2.0f, this.f17192y), ((-this.f17164d0) / 2.0f) + 1.0f, this.f17172i);
                        canvas.drawText("x", X.e(((this.f17190w - r0) - this.f17157V) + this.f17171h0, this.f17163c0, 2.0f, this.f17192y), ((-this.f17164d0) / 2.0f) + 1.0f, this.e);
                    } else {
                        a(canvas, this.f17162c, (this.f17192y + this.f17161b0) - (this.f17171h0 / 2.0f), ((-this.f17173i0) / 2.0f) + 1.0f, this.f17172i);
                        canvas.drawText(this.f17162c, (this.f17192y + this.f17161b0) - (this.f17171h0 / 2.0f), ((-this.f17173i0) / 2.0f) + 1.0f, this.e);
                    }
                    canvas.restore();
                }
                break;
            case 1:
                if (this.f17162c != null) {
                    if (this.f17182n) {
                        this.e.setColor(this.f17187s);
                    } else {
                        this.e.setColor(this.f17186r);
                    }
                    this.f17166f.setColor(this.f17184p);
                    float f14 = this.f17161b0;
                    canvas.drawCircle(this.f17192y + f14, this.f17158W + f14, f14, this.f17166f);
                    canvas.save();
                    float f15 = this.f17189u;
                    float f16 = this.f17161b0;
                    canvas.rotate(f15, this.f17192y + f16, f16 + this.f17158W);
                    canvas.translate(0.0f, this.f17161b0 + this.f17158W);
                    a(canvas, this.f17162c, (this.f17192y + this.f17161b0) - ((this.f17171h0 + this.f17163c0) / 2.0f), ((-this.f17173i0) / 2.0f) + 1.0f, this.f17172i);
                    canvas.drawText(this.f17162c, (this.f17192y + this.f17161b0) - ((this.f17171h0 + this.f17163c0) / 2.0f), ((-this.f17173i0) / 2.0f) + 1.0f, this.e);
                    a(canvas, "x", X.e(((this.f17190w - r0) - this.f17157V) + this.f17171h0, this.f17163c0, 2.0f, this.f17192y), ((-this.f17164d0) / 2.0f) + 1.0f, this.f17172i);
                    canvas.drawText("x", X.e(((this.f17190w - r0) - this.f17157V) + this.f17171h0, this.f17163c0, 2.0f, this.f17192y), ((-this.f17164d0) / 2.0f) + 1.0f, this.e);
                    canvas.restore();
                }
                break;
            case 2:
                if (this.f17162c != null) {
                    this.f17166f.setColor(this.f17183o);
                    float f17 = this.f17161b0;
                    canvas.drawCircle(this.f17192y + f17, this.f17158W + f17, f17, this.f17166f);
                    canvas.save();
                    float f18 = this.f17189u;
                    float f19 = this.f17161b0;
                    canvas.rotate(f18, this.f17192y + f19, f19 + this.f17158W);
                    canvas.translate(0.0f, this.f17161b0 + this.f17158W);
                    a(canvas, this.f17162c, (this.f17192y + this.f17161b0) - ((this.f17171h0 + this.f17163c0) / 2.0f), ((-this.f17173i0) / 2.0f) + 1.0f, this.f17172i);
                    canvas.drawText(this.f17162c, (this.f17192y + this.f17161b0) - ((this.f17171h0 + this.f17163c0) / 2.0f), ((-this.f17173i0) / 2.0f) + 1.0f, this.e);
                    a(canvas, "x", X.e(((this.f17190w - r0) - this.f17157V) + this.f17171h0, this.f17163c0, 2.0f, this.f17192y), ((-this.f17164d0) / 2.0f) + 1.0f, this.f17172i);
                    canvas.drawText("x", X.e(((this.f17190w - r0) - this.f17157V) + this.f17171h0, this.f17163c0, 2.0f, this.f17192y), ((-this.f17164d0) / 2.0f) + 1.0f, this.e);
                    canvas.restore();
                }
                break;
            case 3:
                if (this.f17162c != null) {
                    this.f17166f.setColor(this.f17184p);
                    canvas.save();
                    float f20 = this.f17189u + 0.0f;
                    float f21 = this.f17161b0;
                    canvas.rotate(f20, this.f17192y + f21, f21 + this.f17158W);
                    canvas.translate(0.0f, this.f17161b0 + this.f17158W);
                    if (this.f17182n) {
                        MiThemeCompat.getImpl().getOperationZoom().setZoomToggleSelectTextColor(this.e);
                        a(canvas, this.f17162c, (this.f17192y + this.f17161b0) - ((this.f17171h0 + this.f17163c0) / 2.0f), ((-this.f17173i0) / 2.0f) + 1.0f, this.f17172i);
                        canvas.drawText(this.f17162c, (this.f17192y + this.f17161b0) - ((this.f17171h0 + this.f17163c0) / 2.0f), ((-this.f17173i0) / 2.0f) + 1.0f, this.e);
                        a(canvas, "x", X.e(((this.f17190w - r0) - this.f17157V) + this.f17171h0, this.f17163c0, 2.0f, this.f17192y), ((-this.f17164d0) / 2.0f) + 1.0f, this.f17172i);
                        canvas.drawText("x", X.e(((this.f17190w - r0) - this.f17157V) + this.f17171h0, this.f17163c0, 2.0f, this.f17192y), ((-this.f17164d0) / 2.0f) + 1.0f, this.e);
                    } else {
                        this.e.setColor(this.f17186r);
                        a(canvas, this.f17162c, (this.f17192y + this.f17161b0) - (this.f17171h0 / 2.0f), ((-this.f17173i0) / 2.0f) + 1.0f, this.f17172i);
                        canvas.drawText(this.f17162c, (this.f17192y + this.f17161b0) - (this.f17171h0 / 2.0f), ((-this.f17173i0) / 2.0f) + 1.0f, this.e);
                    }
                    canvas.restore();
                }
                break;
            case 4:
                if (this.f17162c != null) {
                    this.e.setColor(this.f17186r);
                    if (this.f17182n) {
                        MiThemeCompat.getImpl().getOperationZoom().setZoomToggleSelectTextColor(this.e);
                        this.f17166f.setColor(this.f17184p);
                        MiThemeOperationZoomInterface operationZoom = MiThemeCompat.getImpl().getOperationZoom();
                        Context context = getContext();
                        float f22 = this.f17161b0;
                        str = "x";
                        f10 = 2.0f;
                        operationZoom.drawZoomToggleSingleSelectBackground(context, canvas, f22 + this.f17192y, f22 + this.f17158W, f22, getContext().getResources().getDimensionPixelSize(MiThemeCompat.getImpl().getOperationZoom().getZoomToggleBackgroundPaddingRes()), this.f17166f);
                    } else {
                        str = "x";
                        f10 = 2.0f;
                    }
                    canvas.save();
                    float f23 = this.f17189u;
                    float f24 = this.f17161b0;
                    canvas.rotate(f23, this.f17192y + f24, f24 + this.f17158W);
                    canvas.translate(0.0f, this.f17161b0 + this.f17158W);
                    if (this.f17182n) {
                        float f25 = f10;
                        a(canvas, this.f17162c, (this.f17192y + this.f17161b0) - ((this.f17171h0 + this.f17163c0) / f10), ((-this.f17173i0) / f10) + 1.0f, this.f17172i);
                        canvas.drawText(this.f17162c, (this.f17192y + this.f17161b0) - ((this.f17171h0 + this.f17163c0) / f25), ((-this.f17173i0) / f25) + 1.0f, this.e);
                        a(canvas, "x", X.e(((this.f17190w - r0) - this.f17157V) + this.f17171h0, this.f17163c0, f25, this.f17192y), ((-this.f17164d0) / f25) + 1.0f, this.f17172i);
                        canvas.drawText(str, X.e(((this.f17190w - r0) - this.f17157V) + this.f17171h0, this.f17163c0, f25, this.f17192y), ((-this.f17164d0) / f25) + 1.0f, this.e);
                    } else {
                        float f26 = f10;
                        a(canvas, this.f17162c, (this.f17192y + this.f17161b0) - (this.f17171h0 / f26), ((-this.f17173i0) / f26) + 1.0f, this.f17172i);
                        canvas.drawText(this.f17162c, (this.f17192y + this.f17161b0) - (this.f17171h0 / f26), ((-this.f17173i0) / f26) + 1.0f, this.e);
                    }
                    canvas.restore();
                }
                break;
            case 5:
            case 6:
                if (this.f17162c != null) {
                    if (i10 == 6) {
                        this.f17166f.setColor(this.f17185q);
                    } else {
                        this.f17166f.setColor(this.f17183o);
                    }
                    int i11 = this.f17192y;
                    MiThemeOperationZoomInterface operationZoom2 = MiThemeCompat.getImpl().getOperationZoom();
                    Context context2 = getContext();
                    float f27 = this.f17161b0;
                    float f28 = i11;
                    operationZoom2.drawZoomToggleSingleSelectBackground(context2, canvas, f27 + f28, this.f17158W + f27, f27 - (this.f17166f.getStrokeWidth() / 2.0f), getContext().getResources().getDimensionPixelSize(MiThemeCompat.getImpl().getOperationZoom().getZoomToggleBackgroundPaddingRes()), this.f17166f);
                    canvas.save();
                    float f29 = this.f17189u;
                    float f30 = this.f17161b0;
                    canvas.rotate(f29, f30 + f28, f30 + this.f17158W);
                    canvas.translate(0.0f, this.f17161b0 + this.f17158W);
                    a(canvas, this.f17162c, (this.f17161b0 + f28) - ((this.f17171h0 + this.f17163c0) / 2.0f), ((-this.f17173i0) / 2.0f) + 1.0f, this.f17172i);
                    canvas.drawText(this.f17162c, (f28 + this.f17161b0) - ((this.f17171h0 + this.f17163c0) / 2.0f), ((-this.f17173i0) / 2.0f) + 1.0f, this.e);
                    a(canvas, "x", X.e(((this.f17190w - this.f17192y) - this.f17157V) + this.f17171h0, this.f17163c0, 2.0f, f28), ((-this.f17164d0) / 2.0f) + 1.0f, this.f17172i);
                    canvas.drawText("x", X.e(((this.f17190w - this.f17192y) - this.f17157V) + this.f17171h0, this.f17163c0, 2.0f, f28), ((-this.f17164d0) / 2.0f) + 1.0f, this.e);
                    canvas.restore();
                }
                break;
            case 7:
                if (this.f17162c != null) {
                    int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.ccy);
                    this.f17166f.setColor(this.f17183o);
                    canvas.drawRoundRect((this.f17166f.getStrokeWidth() / 2.0f) + 0.0f, (this.f17166f.getStrokeWidth() / 2.0f) + this.f17158W, (this.f17190w + 0.0f) - (this.f17166f.getStrokeWidth() / 2.0f), (this.f17191x - this.f17160a0) - (this.f17166f.getStrokeWidth() / 2.0f), this.f17161b0 - (this.f17166f.getStrokeWidth() / 2.0f), this.f17161b0 - (this.f17166f.getStrokeWidth() / 2.0f), this.f17166f);
                    canvas.save();
                    canvas.translate(0.0f, this.f17161b0 + this.f17158W);
                    float f31 = dimensionPixelSize;
                    a(canvas, this.f17162c, (this.f17161b0 + f31) - ((this.f17171h0 + this.f17165e0) / 2.0f), ((-this.f17173i0) / 2.0f) + 1.0f, this.f17172i);
                    canvas.drawText(this.f17162c, (this.f17161b0 + f31) - ((this.f17171h0 + this.f17165e0) / 2.0f), ((-this.f17173i0) / 2.0f) + 1.0f, this.e);
                    a(canvas, "mm", X.e(((this.f17190w - this.f17192y) - this.f17157V) + this.f17171h0, this.f17165e0, 2.0f, f31), ((-this.f17164d0) / 2.0f) + 1.0f, this.f17172i);
                    canvas.drawText("mm", X.e(((this.f17190w - this.f17192y) - this.f17157V) + this.f17171h0, this.f17165e0, 2.0f, f31), ((-this.f17164d0) / 2.0f) + 1.0f, this.e);
                    canvas.restore();
                }
                break;
            case 8:
                if (this.f17162c != null) {
                    this.f17166f.setColor(this.f17184p);
                    if (this.f17182n) {
                        MiThemeCompat.getImpl().getOperationZoom().setZoomToggleSelectTextColor(this.e);
                    } else {
                        this.e.setColor(this.f17186r);
                    }
                    canvas.save();
                    float f32 = this.f17189u;
                    float f33 = this.f17161b0;
                    canvas.rotate(f32, this.f17192y + f33, f33 + this.f17158W);
                    canvas.translate(0.0f, this.f17161b0 + this.f17158W);
                    a(canvas, this.f17162c, (this.f17192y + this.f17161b0) - ((this.f17171h0 + this.f17163c0) / 2.0f), ((-this.f17173i0) / 2.0f) + 1.0f, this.f17172i);
                    canvas.drawText(this.f17162c, (this.f17192y + this.f17161b0) - ((this.f17171h0 + this.f17163c0) / 2.0f), ((-this.f17173i0) / 2.0f) + 1.0f, this.e);
                    a(canvas, "x", X.e(((this.f17190w - r0) - this.f17157V) + this.f17171h0, this.f17163c0, 2.0f, this.f17192y), ((-this.f17164d0) / 2.0f) + 1.0f, this.f17172i);
                    canvas.drawText("x", X.e(((this.f17190w - r0) - this.f17157V) + this.f17171h0, this.f17163c0, 2.0f, this.f17192y), ((-this.f17164d0) / 2.0f) + 1.0f, this.e);
                    canvas.restore();
                }
                break;
            case 9:
                if (this.f17162c != null) {
                    this.f17166f.setColor(this.f17183o);
                    int i12 = this.f17192y;
                    float f34 = this.f17161b0;
                    float f35 = i12;
                    canvas.drawCircle(f34 + f35, this.f17158W + f34, f34 - (this.f17166f.getStrokeWidth() / 2.0f), this.f17166f);
                    canvas.save();
                    float f36 = this.f17189u;
                    float f37 = this.f17161b0;
                    canvas.rotate(f36, f37 + f35, f37 + this.f17158W);
                    canvas.translate(0.0f, this.f17161b0 + this.f17158W);
                    a(canvas, this.f17162c, (this.f17161b0 + f35) - (this.f17171h0 / 2.0f), 0.0f, this.f17172i);
                    canvas.drawText(this.f17162c, (this.f17161b0 + f35) - (this.f17171h0 / 2.0f), 0.0f, this.e);
                    float f38 = this.f17161b0;
                    a(canvas, "mm", (f38 + f35) - (this.f17165e0 / 2.0f), f38 + this.f17173i0, this.f17176k);
                    float f39 = this.f17161b0;
                    canvas.drawText("mm", (f35 + f39) - (this.f17165e0 / 2.0f), f39 + this.f17173i0, this.f17168g);
                    canvas.restore();
                }
                break;
            case 10:
                if (this.f17162c != null) {
                    this.f17166f.setColor(this.f17184p);
                    if (this.f17175j0) {
                        float f40 = this.f17161b0;
                        canvas.drawCircle(this.f17192y + f40, this.f17158W + f40, f40, this.f17166f);
                    }
                    MiThemeCompat.getImpl().getOperationZoom().setZoomToggleSelectTextColor(this.e);
                    MiThemeCompat.getImpl().getOperationZoom().setZoomToggleSelectTextColor(this.f17170h);
                    canvas.save();
                    float f41 = this.f17189u;
                    float f42 = this.f17161b0;
                    canvas.rotate(f41, this.f17192y + f42, f42 + this.f17158W);
                    canvas.translate(0.0f, this.f17161b0 + this.f17158W);
                    a(canvas, this.f17162c, (this.f17192y + this.f17161b0) - (this.f17171h0 / 2.0f), 0.0f, this.f17172i);
                    canvas.drawText(this.f17162c, (this.f17192y + this.f17161b0) - (this.f17171h0 / 2.0f), 0.0f, this.e);
                    float f43 = (this.f17192y + this.f17161b0) - (this.f17167f0 / 2.0f);
                    float f44 = this.f17164d0;
                    a(canvas, "mm", f43, (-f44) - ((f44 - this.f17169g0) / 2.0f), this.f17174j);
                    float f45 = (this.f17192y + this.f17161b0) - (this.f17167f0 / 2.0f);
                    float f46 = this.f17164d0;
                    canvas.drawText("mm", f45, (-f46) - ((f46 - this.f17169g0) / 2.0f), this.f17170h);
                    canvas.restore();
                }
                break;
            case 11:
                if (this.f17162c != null) {
                    this.f17166f.setColor(this.f17184p);
                    canvas.save();
                    float f47 = this.f17189u + 0.0f;
                    float f48 = this.f17161b0;
                    canvas.rotate(f47, this.f17192y + f48, f48 + this.f17158W);
                    canvas.translate(0.0f, this.f17161b0 + this.f17158W);
                    if (this.f17182n) {
                        a(canvas, this.f17162c, (this.f17192y + this.f17161b0) - ((this.f17171h0 + this.f17163c0) / 2.0f), ((-this.f17173i0) / 2.0f) + 1.0f, this.f17172i);
                        canvas.drawText(this.f17162c, (this.f17192y + this.f17161b0) - ((this.f17171h0 + this.f17163c0) / 2.0f), ((-this.f17173i0) / 2.0f) + 1.0f, this.e);
                        a(canvas, "x", X.e(((this.f17190w - r0) - this.f17157V) + this.f17171h0, this.f17163c0, 2.0f, this.f17192y), ((-this.f17164d0) / 2.0f) + 1.0f, this.f17172i);
                        canvas.drawText("x", X.e(((this.f17190w - r0) - this.f17157V) + this.f17171h0, this.f17163c0, 2.0f, this.f17192y), ((-this.f17164d0) / 2.0f) + 1.0f, this.e);
                    } else {
                        a(canvas, this.f17162c, (this.f17192y + this.f17161b0) - (this.f17171h0 / 2.0f), 0.0f, this.f17172i);
                        canvas.drawText(this.f17162c, (this.f17192y + this.f17161b0) - (this.f17171h0 / 2.0f), 0.0f, this.e);
                        float f49 = (this.f17192y + this.f17161b0) - (this.f17167f0 / 2.0f);
                        float f50 = this.f17164d0;
                        a(canvas, "mm", f49, (-f50) - ((f50 - this.f17169g0) / 2.0f), this.f17174j);
                        float f51 = (this.f17192y + this.f17161b0) - (this.f17167f0 / 2.0f);
                        float f52 = this.f17164d0;
                        canvas.drawText("mm", f51, (-f52) - ((f52 - this.f17169g0) / 2.0f), this.f17170h);
                    }
                    canvas.restore();
                }
                break;
        }
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEvent(int i10) {
        if (i10 != 4) {
            super.sendAccessibilityEvent(i10);
        }
    }

    @Override // android.view.View
    @Keep
    public void setBackgroundColor(int i10) {
        this.f17184p = i10;
        invalidate();
    }

    public void setBaseFocalLens(float f10) {
        this.f17179l0 = f10;
    }

    public void setEnableStroke(boolean z4) {
        this.f17178l = z4;
    }

    public void setFocalLengthMap(float[] fArr) {
        this.f17181m0 = fArr;
    }

    public void setIsShowRatioAsFocalLens(boolean z4) {
        this.f17177k0 = z4;
    }

    public void setIsVerType(boolean z4) {
    }

    @Override // android.view.View
    public void setRotation(float f10) {
        this.f17189u = f10;
        invalidate();
    }

    public void setText(String str) {
        this.f17162c = str;
        this.f17163c0 = this.e.measureText("x");
        this.f17165e0 = this.f17168g.measureText("mm");
        this.f17167f0 = this.f17170h.measureText("mm");
        this.f17169g0 = this.f17170h.descent() + this.f17170h.ascent();
        this.f17164d0 = this.e.descent() + this.e.ascent();
        this.f17171h0 = this.e.measureText(this.f17162c);
        this.f17173i0 = this.f17164d0;
        invalidate();
    }

    public void setZoomRatioFocal(String str) {
        this.d = str;
    }
}
