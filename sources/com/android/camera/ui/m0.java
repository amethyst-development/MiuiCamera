package com.android.camera.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.LinearLayout;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"AppCompatCustomView"})
public final class m0 extends LinearLayout {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f16953w = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16954a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16955c;
    public float d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f16956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Paint f16957g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16958h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Context f16959i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f16960j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f16961k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f16962l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f16963m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f16964n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f16965o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f16966p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f16967q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f16968r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public AdaptiveTextView f16969s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f16970t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f16971u;

    public Drawable getCircle() {
        return this.f16960j;
    }

    public float getMaxLength() {
        return this.f16968r + this.e + this.f16964n + this.f16965o;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        this.f16957g.setColor(this.f16958h);
        this.f16957g.setAlpha((int) this.f16967q);
        if (this.f16961k) {
            float width = getWidth();
            float f10 = this.f16956f;
            canvas.drawRoundRect(width, 0.0f, 0.0f, f10, f10 / 2.0f, f10 / 2.0f, this.f16957g);
        } else {
            float width2 = getWidth();
            float f11 = this.f16956f;
            canvas.drawRoundRect(0.0f, 0.0f, width2, f11, f11 / 2.0f, f11 / 2.0f, this.f16957g);
        }
        super.onDraw(canvas);
    }

    public void setCircleRes(@DrawableRes int i10) {
        this.f16960j = this.f16959i.getDrawable(i10);
    }

    public void setCurrentBgAlphaValue(float f10) {
        this.f16967q = f10;
    }

    public void setExpandAnimateLTR(boolean z4) {
        this.f16961k = z4;
    }

    public void setTextRes(@StringRes int i10) {
        this.f16970t = getContext().getString(i10);
    }

    public void setmBackgroundColor(int i10) {
        this.f16958h = i10;
    }

    public void setmBgViewAlpha(float f10) {
        this.d = f10;
    }
}
