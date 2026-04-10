package com.android.camera.features.mode.street.ui;

import Wb.f;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import com.android.camera.R;
import com.android.camera.module.LongExposureModule;
import com.android.camera2.compat.theme.MiThemeCompat;
import g6.C2634a;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class ViewfinderView extends View {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f13256f = f.c("debug.viewfinder.red_block", false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f13257a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f13258c;
    public RectF d;
    public ArrayList<RectF> e;

    public ViewfinderView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        float dimension = getResources().getDimension(R.dimen.djd);
        this.f13257a = dimension;
        float dimension2 = getResources().getDimension(R.dimen.djh);
        Paint paint = new Paint();
        this.f13258c = paint;
        paint.setAntiAlias(true);
        if (f13256f) {
            paint.setColor(SupportMenu.CATEGORY_MASK);
        } else {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(getResources().getColor(R.color.white_alpha_40));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(dimension);
        Paint paint3 = new Paint();
        paint3.setColor(getResources().getColor(R.color.white));
        paint3.setTextSize(dimension2);
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setTypeface(C2634a.b());
        C2634a.e(paint3, MiThemeCompat.getImpl().getOperationCommon().getCustomFont(), LongExposureModule.NEXT_UPDATE_DELAY);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.d;
        if (rectF == null || this.e == null) {
            return;
        }
        float f10 = rectF.left;
        float f11 = this.f13257a / 2.0f;
        canvas.drawRect(f11 + f10, f11 + rectF.top, rectF.right - f11, rectF.bottom - f11, this.b);
        Iterator<RectF> it = this.e.iterator();
        while (it.hasNext()) {
            canvas.drawRect(it.next(), this.f13258c);
        }
    }

    public void setViewfinderRect(RectF rectF) {
        this.d = rectF;
        invalidate();
    }
}
