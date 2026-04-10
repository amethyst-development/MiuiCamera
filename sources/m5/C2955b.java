package m5;

import android.graphics.Canvas;
import android.graphics.Point;
import androidx.core.math.MathUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import s0.C3290b;

/* JADX INFO: renamed from: m5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public final class C2955b extends AbstractC2954a {
    @Override // h5.AbstractC2686c
    public final void a(Canvas canvas) {
        canvas.save();
        boolean zU = C3290b.U();
        Point point = this.f24060S;
        Point point2 = this.f24065X;
        Point point3 = this.f24059R;
        Point point4 = this.f24058Q;
        if (zU) {
            canvas.rotate(this.f24079l0, this.f24072e0 / 2, (point4.y - 20) - (this.f24069b0.getIntrinsicHeight() / 2));
            this.f24069b0.draw(canvas);
            canvas.restore();
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, this.f24072e0, this.f24070c0, null, 31);
            canvas.drawRoundRect((point4.x - (this.f24073f0 / 2.0f)) - (this.f24053K.getStrokeWidth() / 2.0f), point4.y - (this.f24053K.getStrokeWidth() / 2.0f), (this.f24073f0 / 2.0f) + point3.x + (this.f24053K.getStrokeWidth() / 2.0f), (this.f24053K.getStrokeWidth() / 2.0f) + point3.y, 1.0f, 1.0f, this.f24053K);
            float f10 = point4.x;
            float f11 = this.f24073f0 / 2.0f;
            canvas.drawRoundRect(f10 - f11, point4.y, f11 + point3.x, point3.y, 1.0f, 1.0f, this.f24055N);
            canvas.drawLine(point2.x, point2.y, point.x, point.y, this.f24056O);
            canvas.drawRect((this.f24072e0 / 2) - this.f24056O.getStrokeWidth(), point2.y - (this.f24062U / 2.0f), this.f24056O.getStrokeWidth() + (this.f24072e0 / 2), (this.f24062U / 2.0f) + point2.y, this.L);
            float f12 = point.y;
            float f13 = point4.y;
            float f14 = this.f24075h0;
            float fClamp = MathUtils.clamp(f12, f13 + f14, point3.y - f14);
            canvas.drawRect(((this.f24072e0 / 2) - this.f24056O.getStrokeWidth()) - this.f24053K.getStrokeWidth(), ((fClamp - this.f24075h0) - (this.f24054M.getStrokeWidth() / 2.0f)) - this.f24062U, this.f24056O.getStrokeWidth() + (this.f24072e0 / 2) + this.f24053K.getStrokeWidth(), (this.f24054M.getStrokeWidth() / 2.0f) + this.f24075h0 + fClamp + this.f24062U, this.L);
            canvas.restoreToCount(iSaveLayer);
            canvas.drawCircle(point.x, fClamp, this.f24075h0, this.f24054M);
            canvas.save();
            canvas.rotate(this.f24079l0, this.f24072e0 / 2, fClamp);
            canvas.drawText(this.f24064W, this.f24072e0 / 2, fClamp + this.f24078k0, this.f24057P);
            canvas.restore();
            canvas.save();
            canvas.rotate(this.f24079l0, this.f24072e0 / 2, (this.f24068a0.getIntrinsicHeight() / 2) + point3.y + 20);
            this.f24068a0.draw(canvas);
        } else {
            canvas.rotate(this.f24079l0, (point4.x - 20) - (this.f24068a0.getIntrinsicWidth() / 2), this.f24070c0 / 2);
            this.f24068a0.draw(canvas);
            canvas.restore();
            int iSaveLayer2 = canvas.saveLayer(0.0f, 0.0f, this.f24072e0, this.f24070c0, null, 31);
            canvas.drawRoundRect(point4.x - (this.f24053K.getStrokeWidth() / 2.0f), (point4.y - (this.f24073f0 / 2.0f)) - (this.f24053K.getStrokeWidth() / 2.0f), (this.f24053K.getStrokeWidth() / 2.0f) + point3.x, (this.f24073f0 / 2.0f) + point3.y + (this.f24053K.getStrokeWidth() / 2.0f), 1.0f, 1.0f, this.f24053K);
            float f15 = point4.x;
            float f16 = point4.y;
            float f17 = this.f24073f0 / 2.0f;
            canvas.drawRoundRect(f15, f16 - f17, point3.x, f17 + point3.y, 1.0f, 1.0f, this.f24055N);
            canvas.drawLine(point2.x, point2.y, point.x, point.y, this.f24056O);
            canvas.drawRect(point2.x - (this.f24062U / 2.0f), (this.f24070c0 / 2) - this.f24056O.getStrokeWidth(), (this.f24062U / 2.0f) + point2.x, this.f24056O.getStrokeWidth() + (this.f24070c0 / 2), this.L);
            float f18 = point.x;
            float f19 = point4.x;
            float f20 = this.f24075h0;
            float fClamp2 = MathUtils.clamp(f18, f19 + f20, point3.x - f20);
            canvas.drawRect(((fClamp2 - this.f24075h0) - (this.f24054M.getStrokeWidth() / 2.0f)) - this.f24062U, (this.f24070c0 / 2) - this.f24056O.getStrokeWidth(), (this.f24054M.getStrokeWidth() / 2.0f) + this.f24075h0 + fClamp2 + this.f24062U, this.f24054M.getStrokeWidth() + (this.f24070c0 / 2), this.L);
            canvas.restoreToCount(iSaveLayer2);
            canvas.drawCircle(fClamp2, point.y, this.f24075h0, this.f24054M);
            canvas.save();
            canvas.rotate(this.f24079l0, fClamp2, this.f24070c0 / 2);
            canvas.drawText(this.f24064W, fClamp2, this.f24078k0, this.f24057P);
            canvas.restore();
            canvas.save();
            canvas.rotate(this.f24079l0, (this.f24069b0.getIntrinsicWidth() / 2) + point3.x + 20, this.f24070c0 / 2);
            this.f24069b0.draw(canvas);
        }
        canvas.restore();
    }
}
