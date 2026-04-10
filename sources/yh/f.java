package yh;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30523a;
    public Rh.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Path f30524c;
    public float d;

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.save();
        if (this.b != null) {
            canvas.clipOutPath(this.f30524c);
            Rh.c cVar = this.b;
            float f10 = this.f30523a;
            if (!cVar.f8296c) {
                canvas.drawRoundRect(cVar.f8300i, f10, f10, cVar.f8301j);
            }
        }
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Rh.c cVar = this.b;
        if (cVar.f8303l) {
            return;
        }
        cVar.a(this, true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        Rh.c cVar;
        if (configuration.densityDpi == this.d || (cVar = this.b) == null) {
            return;
        }
        boolean zD = Zh.d.d(getContext(), C3113a.c.isLightTheme, true);
        cVar.d = zD;
        cVar.d(zD, (configuration.densityDpi * 1.0f) / 160.0f, cVar.b);
        cVar.c(this);
    }

    @Override // android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
        Rh.c cVar = this.b;
        if (cVar != null) {
            cVar.f8300i.set(0.0f, 0.0f, i12 - i10, i13 - i11);
            Path path = this.f30524c;
            path.reset();
            RectF rectF = this.b.f8300i;
            float f10 = this.f30523a;
            path.addRoundRect(rectF, f10, f10, Path.Direction.CW);
        }
    }

    public void setShadowHostViewRadius(int i10) {
        this.f30523a = i10;
        Path path = this.f30524c;
        path.reset();
        RectF rectF = this.b.f8300i;
        float f10 = this.f30523a;
        path.addRoundRect(rectF, f10, f10, Path.Direction.CW);
    }
}
