package com.android.camera.ois.ui;

import Sb.b;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public class OISCircleView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f15829a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f15830c;
    public float d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f15831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f15832g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f15833h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f15834i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f15835j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f15836k;

    public OISCircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15830c = context;
        Paint paint = new Paint();
        this.f15829a = paint;
        Resources resources = this.f15830c.getResources();
        int i10 = b.common_color_f5a92d;
        paint.setColor(resources.getColor(i10));
        this.f15829a.setStyle(Paint.Style.STROKE);
        this.f15829a.setStrokeWidth(7.0f);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setColor(this.f15830c.getResources().getColor(i10));
        this.b.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.d, this.e, 50.0f, this.f15829a);
        canvas.drawCircle(this.f15831f, this.f15832g, 40.0f, this.b);
    }

    public void setOutsideLocation(String str) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i10 = displayMetrics.widthPixels;
        this.d = i10 / 2;
        this.f15831f = i10 / 2;
        this.f15836k = displayMetrics.heightPixels;
        this.f15835j = i10;
        str.getClass();
        if (str.equals("1x1")) {
            int i11 = displayMetrics.heightPixels;
            this.e = (int) (((double) i11) / 2.5d);
            this.f15832g = (int) (((double) i11) / 2.5d);
        } else if (str.equals("4x3")) {
            int i12 = displayMetrics.heightPixels;
            this.e = (int) (((double) (i12 / 5)) * 2.3d);
            this.f15832g = (int) (((double) (i12 / 5)) * 2.3d);
        } else {
            int i13 = displayMetrics.heightPixels;
            this.e = (int) (((double) i13) / 2.6d);
            this.f15832g = (int) (((double) i13) / 2.6d);
        }
        this.f15833h = this.f15831f;
        this.f15834i = this.f15832g;
        invalidate();
        setVisibility(8);
        Log.d("OISCircleView", "mOutsideX = " + this.d + ",mOutsideY = " + this.e + ",mInsideX = " + this.f15831f + ",mInsideY = " + this.f15832g, new Object[0]);
    }
}
