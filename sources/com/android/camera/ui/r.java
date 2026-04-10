package com.android.camera.ui;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes2.dex */
public final class r {
    public static boolean a(int i10, int i11) {
        return (i11 & i10) == i10;
    }

    public static void b(int i10, int i11, Canvas canvas, int i12, int i13, Paint paint, int i14) {
        float f10 = i10;
        float f11 = f10 / 2.0f;
        float f12 = i11 / 2.0f;
        float f13 = (i11 - i10) / 2.0f;
        if (a(4, i14)) {
            int iSave = canvas.save();
            canvas.rotate(90.0f, f11, f12);
            canvas.translate(0.0f, f13);
            canvas.drawRect(0.0f - f13, 0.0f, f10 + f13, i12, paint);
            canvas.restoreToCount(iSave);
        }
        if (a(1, i14)) {
            int iSave2 = canvas.save();
            canvas.rotate(-90.0f, f11, f12);
            canvas.translate(0.0f, f13);
            canvas.drawRect(0.0f - f13, 0.0f, f10 + f13, i12, paint);
            canvas.restoreToCount(iSave2);
        }
        if (a(2, i14)) {
            int iSave3 = canvas.save();
            canvas.drawRect(0.0f, 0.0f, f10, i13, paint);
            canvas.restoreToCount(iSave3);
        }
        if (a(8, i14)) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f, f11, f12);
            canvas.drawRect(0.0f, 0.0f, f10, i13, paint);
            canvas.restoreToCount(iSave4);
        }
    }

    public static Paint c(int i10) {
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, i10, new int[]{ViewCompat.MEASURED_STATE_MASK, -1728053248, 0}, new float[]{0.0f, 0.3f, 2.0f}, Shader.TileMode.CLAMP);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        return paint;
    }
}
