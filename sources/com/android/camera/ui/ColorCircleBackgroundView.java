package com.android.camera.ui;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public class ColorCircleBackgroundView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f16017a;
    public boolean b;

    public ColorCircleBackgroundView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setLayerType(2, null);
        Paint paint = new Paint();
        this.f16017a = paint;
        paint.setAntiAlias(true);
        this.f16017a.setStyle(Paint.Style.FILL);
        this.f16017a.setColor(a(0));
        new ArgbEvaluator();
    }

    public static int a(int i10) {
        return i10 == 0 ? Y.d.f10231c.a(R.color.background_normal, true) : com.android.camera.data.data.o.x();
    }

    public final void b(boolean z4) {
        if (this.b == z4) {
            return;
        }
        this.b = z4;
        this.f16017a.setColor(a(z4 ? 1 : 0));
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, Math.min(getWidth() / 2, getHeight() / 2), this.f16017a);
    }
}
