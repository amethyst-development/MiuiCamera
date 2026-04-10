package com.xiaomi.microfilm.vlog;

import Mc.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.android.camera.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class VVProgressView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f18853a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18854c;

    public VVProgressView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a();
        Paint paint = new Paint();
        aVar.f5250f = paint;
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(context.getColor(R.color.vv_progress_bg_color));
        Paint paint2 = new Paint();
        aVar.f5251g = paint2;
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        paint2.setColor(context.getColor(R.color.vv_progress_line_color));
        Paint paint3 = new Paint();
        aVar.f5252h = paint3;
        paint3.setAntiAlias(true);
        paint3.setStyle(style);
        paint3.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        aVar.f5253i = context.getResources().getDimensionPixelSize(R.dimen.dvd);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.h_v, new int[]{android.R.attr.textSize, android.R.attr.textColor});
        int color = typedArrayObtainStyledAttributes.getColor(typedArrayObtainStyledAttributes.getIndex(1), -1);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(typedArrayObtainStyledAttributes.getIndex(0), 0);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint4 = new Paint();
        paint4.setColor(color);
        paint4.setStyle(style);
        paint4.setTextSize(dimensionPixelSize);
        paint4.setTextAlign(Paint.Align.LEFT);
        paint4.setAntiAlias(true);
        paint4.setAlpha(192);
        aVar.f5249c = new RectF();
        this.f18853a = aVar;
        aVar.setCallback(this);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.f18853a;
        if (aVar != null) {
            aVar.setCallback(null);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        a aVar = this.f18853a;
        if (aVar != null) {
            aVar.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            super.onMeasure(i10, i11);
            return;
        }
        this.b = View.MeasureSpec.getSize(i10);
        int size = View.MeasureSpec.getSize(i11);
        this.f18854c = size;
        setMeasuredDimension(this.b, size);
        a aVar = this.f18853a;
        if (aVar != null) {
            float f10 = this.b;
            float f11 = this.f18854c;
            aVar.f5248a = f10;
            aVar.b = f11;
            aVar.f5249c.set(0.0f, 0.0f, f10, f11);
        }
    }

    public void setDurationList(List<Long> list) {
        a aVar = this.f18853a;
        aVar.e = 0L;
        aVar.d = list;
        Iterator<Long> it = list.iterator();
        while (it.hasNext()) {
            long jLongValue = it.next().longValue();
            aVar.e = Math.abs(jLongValue) + aVar.e;
        }
    }
}
