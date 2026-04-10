package com.android.camera.customization;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import com.android.camera.data.data.o;

/* JADX INFO: loaded from: classes.dex */
public class BGTintTextView extends AppCompatTextView {
    public static final boolean e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f12779a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f12780c;
    public boolean d;

    static {
        e = Build.VERSION.SDK_INT > 34;
    }

    public BGTintTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12780c = null;
        this.d = false;
        if (!e) {
            setLayerType(2, null);
        }
        Paint paint = new Paint();
        this.f12779a = paint;
        paint.setAntiAlias(true);
        this.f12779a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.OVERLAY));
        this.b = 6;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.f12779a;
        Integer num = this.f12780c;
        paint.setColor(num == null ? o.x() : num.intValue());
        boolean z4 = e;
        int iSaveLayer = !z4 ? canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null) : 0;
        super.onDraw(canvas);
        if (this.d) {
            canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), getHeight() / 2.0f, getHeight() / 2.0f, this.f12779a);
        } else {
            float width = getWidth();
            float height = getHeight();
            float f10 = this.b;
            canvas.drawRoundRect(0.0f, 0.0f, width, height, f10, f10, this.f12779a);
        }
        if (z4) {
            return;
        }
        canvas.restoreToCount(iSaveLayer);
    }

    public void setBGColor(int i10) {
        this.f12780c = Integer.valueOf(i10);
        invalidate();
    }

    public void setSemicircleRectStyle(boolean z4) {
        this.d = z4;
    }
}
