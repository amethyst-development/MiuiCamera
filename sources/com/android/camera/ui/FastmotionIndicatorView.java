package com.android.camera.ui;

import A.E3;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.android.camera.R;
import g6.C2634a;
import j6.C2797b;

/* JADX INFO: loaded from: classes2.dex */
public class FastmotionIndicatorView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f16166a;
    public final TextPaint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f16167c;
    public final Rect d;
    public final Rect e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f16168f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f16169g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f16170h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f16171i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f16172j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f16173k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f16174l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f16175m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f16176n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f16177o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f16178p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f16179q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f16180r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f16181s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f16182t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f16183u;

    public FastmotionIndicatorView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16177o = 0;
        this.f16178p = 4;
        this.f16179q = "";
        this.f16180r = "";
        this.f16181s = "";
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, E3.FastmotionIndicatorView);
            this.f16169g = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            this.f16170h = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.getBoolean(4, true);
            this.f16176n = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
            this.f16175m = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
            this.f16173k = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
            this.f16174l = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f16171i = context.getResources().getColor(R.color.zoom_popup_color_new_default);
        this.f16172j = context.getResources().getColor(R.color.mode_edit_sub_title_color);
        TextPaint textPaint = new TextPaint(1);
        this.f16166a = textPaint;
        textPaint.setAntiAlias(true);
        this.f16166a.setTextSize(this.f16169g);
        this.f16166a.setColor(this.f16171i);
        C2634a.h(this.f16166a, null);
        this.f16166a.setShadowLayer(context.getResources().getFloat(R.dimen.ddx), 0.0f, 0.0f, context.getColor(R.color.alpha70_black));
        TextPaint textPaint2 = new TextPaint(1);
        this.b = textPaint2;
        textPaint2.setAntiAlias(true);
        this.b.setTextSize(this.f16170h);
        this.b.setColor(this.f16171i);
        C2634a.h(this.b, null);
        this.b.setShadowLayer(context.getResources().getFloat(R.dimen.ddx), 0.0f, 0.0f, context.getColor(R.color.alpha70_black));
        this.b.setFontFeatureSettings("tnum");
        Paint paint = new Paint();
        this.f16167c = paint;
        paint.setAntiAlias(true);
        this.f16167c.setColor(this.f16172j);
        this.f16167c.setStyle(Paint.Style.FILL);
        this.d = new Rect();
        this.e = new Rect();
        this.f16168f = new Rect();
    }

    public final void a(String str, String str2, String str3, boolean z4, boolean z7) {
        this.f16182t = z4;
        this.f16183u = z7;
        this.f16179q = str;
        this.f16180r = str2;
        this.f16181s = str3;
        setContentDescription(str + str2 + str3);
        if (!TextUtils.isEmpty(this.f16180r) || str3.equals(getContext().getString(R.string.g8q))) {
            this.f16177o = C2797b.b() ? getResources().getDimensionPixelOffset(R.dimen.bl1) : 0;
            this.f16178p = 0;
            this.f16166a.setTextSize(getContext().getResources().getDimension(R.dimen.buh));
            this.b.setTextSize(getContext().getResources().getDimension(R.dimen.buh));
        }
        requestLayout();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (TextUtils.isEmpty(this.f16179q) || TextUtils.isEmpty(this.f16181s)) {
            return;
        }
        TextPaint textPaint = this.f16166a;
        String str = this.f16179q;
        textPaint.getTextBounds(str, 0, str.length(), this.d);
        TextPaint textPaint2 = this.b;
        String str2 = this.f16181s;
        textPaint2.getTextBounds(str2, 0, str2.length(), this.e);
        int iRound = Math.round(Math.max(Math.max(this.d.height(), this.e.height()), this.f16173k) * 1.1f);
        Paint.FontMetricsInt fontMetricsInt = this.f16166a.getFontMetricsInt();
        Paint.FontMetricsInt fontMetricsInt2 = this.b.getFontMetricsInt();
        canvas.drawText(this.f16179q, this.f16177o, ((iRound - fontMetricsInt.bottom) - fontMetricsInt.top) / 2.0f, this.f16166a);
        canvas.drawRoundRect(this.f16175m + (this.f16182t ? this.d.width() + 10 : this.d.width()) + this.f16177o, (iRound - this.f16173k) / 2.0f, this.f16177o + (this.f16182t ? this.d.width() + 10 : this.d.width()) + this.f16175m + this.f16174l, (this.f16173k + iRound) / 2.0f, 2.0f, 2.0f, this.f16167c);
        Rect rect = this.d;
        if (TextUtils.isEmpty(this.f16180r)) {
            String str3 = this.f16181s;
            boolean z4 = this.f16182t;
            int iWidth = rect.width();
            if (z4) {
                iWidth += 10;
            }
            canvas.drawText(str3, (this.f16175m * 2.0f) + iWidth + this.f16177o + this.f16174l, ((iRound - fontMetricsInt2.bottom) - fontMetricsInt2.top) / 2.0f, this.b);
            return;
        }
        Rect rect2 = new Rect();
        TextPaint textPaint3 = this.f16166a;
        String str4 = this.f16180r;
        textPaint3.getTextBounds(str4, 0, str4.length(), rect2);
        canvas.drawText(this.f16180r, (this.f16175m * 2.0f) + (this.f16182t ? rect.width() + 10 : rect.width()) + this.f16177o + this.f16174l, ((iRound - fontMetricsInt.bottom) - fontMetricsInt.top) / 2.0f, this.f16166a);
        String str5 = this.f16181s;
        boolean z7 = this.f16182t;
        int iWidth2 = rect.width();
        if (z7) {
            iWidth2 += 10;
        }
        canvas.drawText(str5, (this.f16175m * 2.0f) + rect2.width() + iWidth2 + this.f16177o + this.f16174l + this.f16176n + this.f16178p, ((iRound - fontMetricsInt2.bottom) - fontMetricsInt2.top) / 2.0f, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int iWidth;
        if (TextUtils.isEmpty(this.f16179q) || TextUtils.isEmpty(this.f16181s)) {
            super.onMeasure(i10, i11);
            return;
        }
        TextPaint textPaint = this.f16166a;
        String str = this.f16179q;
        textPaint.getTextBounds(str, 0, str.length(), this.d);
        TextPaint textPaint2 = this.b;
        String str2 = this.f16181s;
        textPaint2.getTextBounds(str2, 0, str2.length(), this.e);
        int iRound = Math.round(Math.max(Math.max(this.d.height(), this.e.height()), this.f16173k) * 1.1f);
        if (TextUtils.isEmpty(this.f16180r)) {
            iWidth = (this.f16175m * 2) + this.e.width() + (this.f16182t ? this.d.width() + 10 : this.d.width()) + this.f16174l;
        } else {
            TextPaint textPaint3 = this.f16166a;
            String str3 = this.f16180r;
            textPaint3.getTextBounds(str3, 0, str3.length(), this.f16168f);
            iWidth = this.f16176n + (this.f16175m * 2) + this.e.width() + this.f16168f.width() + (this.f16182t ? this.d.width() + 10 : this.d.width()) + this.f16174l;
        }
        if (this.f16183u) {
            iWidth = Math.round(iWidth * 1.1f);
        }
        setMeasuredDimension(iWidth, iRound);
    }
}
