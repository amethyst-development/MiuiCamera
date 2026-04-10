package com.android.camera.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import g6.C2634a;
import java.util.HashMap;
import oa.C3102a;
import oa.C3103b;
import oa.C3104c;

/* JADX INFO: loaded from: classes2.dex */
public class AutoHibernationBatteryView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15919a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f15920c;
    public final int d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextPaint f15921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f15922g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f15923h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f15924i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Drawable f15925j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Drawable f15926k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f15927l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f15928m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f15929n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f15930o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f15931p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f15932q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f15933r;

    public AutoHibernationBatteryView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15919a = 0;
        this.f15920c = "";
        this.d = context.getResources().getDimensionPixelSize(C3103b.auto_hibernation_battery_view_width);
        this.e = context.getResources().getDimensionPixelSize(C3103b.auto_hibernation_battery_view_height);
        this.f15927l = context.getResources().getDimensionPixelSize(C3103b.auto_hibernation_battery_view_gap);
        this.f15928m = context.getResources().getDimensionPixelSize(C3103b.auto_hibernation_battery_view_content_margin_left);
        this.f15929n = context.getResources().getDimensionPixelSize(C3103b.auto_hibernation_battery_view_content_margin_right);
        this.f15930o = context.getResources().getDimensionPixelSize(C3103b.auto_hibernation_battery_view_content_height);
        this.f15931p = context.getResources().getColor(C3102a.auto_hibernation_battery_nornal);
        this.f15932q = context.getResources().getColor(C3102a.auto_hibernation_battery_low);
        this.f15933r = context.getResources().getColor(C3102a.auto_hibernation_battery_charging);
        TextPaint textPaint = new TextPaint(1);
        this.f15921f = textPaint;
        textPaint.setAntiAlias(true);
        this.f15921f.setTextSize(context.getResources().getDimensionPixelSize(C3103b.auto_hibernation_battery_view_number_text_size));
        this.f15921f.setColor(this.f15931p);
        TextPaint textPaint2 = this.f15921f;
        HashMap<String, Typeface> map = C2634a.f22219a;
        textPaint2.setTypeface(Typeface.create("mipro-regular", 0));
        this.f15925j = context.getResources().getDrawable(C3104c.ic_vector_fastmotion_auto_hibernation_battery);
        this.f15926k = context.getResources().getDrawable(C3104c.ic_vector_fastmotion_auto_hibernation_battery_charging);
        Paint paint = new Paint();
        this.f15922g = paint;
        paint.setAntiAlias(true);
        this.f15922g.setColor(this.f15931p);
        this.f15923h = new Rect();
        this.f15924i = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        if (TextUtils.isEmpty(this.f15920c)) {
            return;
        }
        TextPaint textPaint = this.f15921f;
        String str = this.f15920c;
        textPaint.getTextBounds(str, 0, str.length(), this.f15923h);
        Paint.FontMetricsInt fontMetricsInt = this.f15921f.getFontMetricsInt();
        int iWidth = (((this.d - this.f15923h.width()) - this.f15925j.getIntrinsicWidth()) - this.f15927l) / 2;
        int intrinsicHeight = (this.e - this.f15925j.getIntrinsicHeight()) / 2;
        Drawable drawable = this.f15925j;
        drawable.setBounds(iWidth, intrinsicHeight, drawable.getIntrinsicWidth() + iWidth, this.f15925j.getIntrinsicHeight() + intrinsicHeight);
        this.f15925j.draw(canvas);
        int i10 = this.f15928m;
        float f10 = iWidth;
        int i11 = this.e;
        int i12 = this.f15930o;
        this.f15924i.set(i10 + f10, (i11 - i12) / 2.0f, f10 + i10 + ((((this.f15925j.getIntrinsicWidth() - this.f15929n) - i10) * this.f15919a) / 100.0f), (i11 + i12) / 2.0f);
        if (this.b) {
            this.f15922g.setColor(this.f15933r);
        } else {
            this.f15922g.setColor(this.f15919a >= 20 ? this.f15931p : this.f15932q);
        }
        canvas.drawRoundRect(this.f15924i, 2.0f, 2.0f, this.f15922g);
        if (this.b) {
            int iWidth2 = (((this.d - this.f15923h.width()) - this.f15926k.getIntrinsicWidth()) - this.f15927l) / 2;
            int intrinsicHeight2 = (this.e - this.f15926k.getIntrinsicHeight()) / 2;
            Drawable drawable2 = this.f15926k;
            drawable2.setBounds(iWidth2, intrinsicHeight2, drawable2.getIntrinsicWidth() + iWidth2, this.f15926k.getIntrinsicHeight() + intrinsicHeight2);
            this.f15926k.draw(canvas);
        }
        canvas.drawText(this.f15920c, this.f15925j.getIntrinsicWidth() + this.f15927l + iWidth, ((this.e - fontMetricsInt.bottom) - fontMetricsInt.top) / 2.0f, this.f15921f);
    }
}
