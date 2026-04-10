package com.android.camera2.compat.theme.common;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.android.camera.R;
import com.android.camera.data.data.o;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public interface MiThemeOperationZoomInterface {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    default void drawZoomToggleSelectBackground(Canvas canvas, boolean z4, boolean z7, int i10, float f10, float f11, int i11, int i12, float f12, int i13, float f13, Paint paint) {
        float f14;
        float f15;
        float f16;
        float f17;
        float f18 = i10 / 2.0f;
        if (z4) {
            boolean z10 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                if (f10 == -1.0f) {
                    f10 = (i13 * f12) + ((i12 / 2.0f) - (f18 * f12));
                }
                f14 = i11 / 2.0f;
                f15 = (f12 / 2.0f) + f10;
            } else {
                if (f10 == -1.0f) {
                    if (z7) {
                        f16 = (i11 / 2.0f) - (f18 * f12);
                        f17 = (i10 - 1) - i13;
                    } else {
                        f16 = (i11 / 2.0f) - (f18 * f12);
                        f17 = i13;
                    }
                    f10 = (f17 * f12) + f16;
                }
                f14 = (f12 / 2.0f) + f10;
                f15 = i12 / 2.0f;
            }
        }
        canvas.drawCircle(f14, f15, f13, paint);
    }

    default void drawZoomToggleSingleSelectBackground(Context context, Canvas canvas, float f10, float f11, float f12, float f13, Paint paint) {
        canvas.drawCircle(f10, f11, f12, paint);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    default void drawZoomToggleTotalBackground(Canvas canvas, boolean z4, float f10, float f11, float f12, int i10, int i11, float f13, float f14, Paint paint) {
        float f15;
        float f16;
        float f17;
        float f18;
        float f19 = ((f12 * 2.0f) + f10) / 2.0f;
        if (z4) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                float f20 = i10;
                f15 = ((f20 - f10) / 2.0f) - f12;
                float f21 = i11 / 2.0f;
                float f22 = f13 * f11;
                float f23 = (f11 - f10) / 2.0f;
                f16 = (((f21 - f22) + f23) - f14) - f12;
                f17 = ((f20 + f10) / 2.0f) + f12;
                f18 = ((f21 + f22) - f23) + f14;
            } else {
                float f24 = i10 / 2.0f;
                float f25 = f13 * f11;
                float f26 = (f11 - f10) / 2.0f;
                f15 = (((f24 - f25) + f26) - f14) - f12;
                float f27 = i11;
                f16 = ((f27 - f10) / 2.0f) - f12;
                f17 = ((f24 + f25) - f26) + f14 + f12;
                f18 = (f27 + f10) / 2.0f;
            }
        }
        canvas.drawRoundRect(f15, f16, f17, f18 + f12, f19, f19, paint);
    }

    default void drawZoomToggleTotalBackgroundStroke(Context context, Canvas canvas, boolean z4, float f10, float f11, float f12, int i10, int i11, float f13, float f14, Paint paint) {
    }

    default int getScaleRingPaintColor() {
        return Y.d.f10231c.a(R.color.scale_zoom_view_scale_ring_color, true);
    }

    default int getStopPointLinetPaintColor() {
        return Y.d.f10231c.a(R.color.scale_zoom_view_stop_point_line_color, true);
    }

    default int getZoomToggleBackgroundPaddingRes() {
        return R.dimen.e1e;
    }

    default boolean isSupportNewSlideLite() {
        return false;
    }

    default void setZoomToggleSelectTextColor(Paint paint) {
        paint.setColor(o.x());
    }
}
