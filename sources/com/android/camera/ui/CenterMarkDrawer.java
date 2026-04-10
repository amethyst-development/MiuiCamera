package com.android.camera.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.android.camera.R;
import com.android.camera.effect.EffectController;
import com.android.camera.ui.GradienterDrawer;

/* JADX INFO: loaded from: classes2.dex */
public class CenterMarkDrawer extends View {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static float f16010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static float f16011h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16012a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Paint f16013c;
    public Paint d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public GradienterDrawer.a f16014f;

    public CenterMarkDrawer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16012a = 1895825407;
        this.b = 637534208;
        this.f16014f = GradienterDrawer.a.f16356a;
        f16010g = context.getResources().getDimensionPixelSize(R.dimen.bfs);
        f16011h = context.getResources().getDimensionPixelSize(R.dimen.bfr);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f10 = EffectController.q().b;
        GradienterDrawer.a aVar = GradienterDrawer.a.d;
        GradienterDrawer.a aVar2 = GradienterDrawer.a.e;
        GradienterDrawer.a aVar3 = (f10 <= 45.0f || f10 >= 135.0f) ? (f10 < 135.0f || f10 >= 225.0f) ? (f10 <= 225.0f || f10 >= 315.0f) ? GradienterDrawer.a.f16357c : aVar : GradienterDrawer.a.b : aVar2;
        if (aVar3 != this.f16014f) {
            this.f16014f = aVar3;
        }
        if (this.e) {
            int width = getWidth();
            int height = getHeight();
            if (com.android.camera.data.data.o.K() && com.android.camera.data.data.o.n().equals("frame_line")) {
                GradienterDrawer.a aVar4 = this.f16014f;
                if (aVar4 == aVar2 || aVar4 == aVar) {
                    float f11 = width * 0.5f;
                    float f12 = f16010g / 2.0f;
                    float f13 = height * 0.5f;
                    float f14 = f16011h;
                    canvas.drawRect(f11 - f12, f13 - (f14 / 2.0f), f12 + f11, (f14 * 1.5f) + f13, this.d);
                    float f15 = f16010g / 2.0f;
                    canvas.drawRect(f11 - f15, f13, f15 + f11, f13 + f16011h, this.f16013c);
                } else {
                    float f16 = width * 0.5f;
                    float f17 = f16011h;
                    float f18 = height * 0.5f;
                    float f19 = f16010g / 2.0f;
                    canvas.drawRect(f16 - (f17 / 2.0f), f18 - f19, (f17 * 1.5f) + f16, f19 + f18, this.d);
                    float f20 = f16010g / 2.0f;
                    canvas.drawRect(f16, f18 - f20, f16 + f16011h, f20 + f18, this.f16013c);
                }
            } else {
                float f21 = width * 0.5f;
                float f22 = f16010g / 2.0f;
                float f23 = height * 0.5f;
                float f24 = f16011h;
                canvas.drawRect(f21 - f22, f23 - (f24 / 2.0f), f22 + f21, (f24 * 1.5f) + f23, this.d);
                float f25 = f16010g / 2.0f;
                canvas.drawRect(f21 - f25, f23, f25 + f21, f23 + f16011h, this.f16013c);
                float f26 = f16011h;
                float f27 = f16010g / 2.0f;
                canvas.drawRect(f21 - (f26 / 2.0f), f23 - f27, (f26 * 1.5f) + f21, f27 + f23, this.d);
                float f28 = f16010g / 2.0f;
                canvas.drawRect(f21, f23 - f28, f21 + f16011h, f28 + f23, this.f16013c);
            }
        }
        invalidate();
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (i10 == 0) {
            this.f16014f = GradienterDrawer.a.f16356a;
        }
    }

    public void setCenterMarkEnabled(boolean z4) {
        this.e = z4;
    }
}
