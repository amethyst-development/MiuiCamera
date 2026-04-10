package u;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import m.C2938j;
import m.p;
import n.C2991a;
import p.o;

/* JADX INFO: loaded from: classes.dex */
public final class h extends b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    @Nullable
    public o f28648A;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RectF f28649v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final C2991a f28650w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float[] f28651x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Path f28652y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final e f28653z;

    public h(C2938j c2938j, e eVar) {
        super(c2938j, eVar);
        this.f28649v = new RectF();
        C2991a c2991a = new C2991a();
        this.f28650w = c2991a;
        this.f28651x = new float[8];
        this.f28652y = new Path();
        this.f28653z = eVar;
        c2991a.setAlpha(0);
        c2991a.setStyle(Paint.Style.FILL);
        c2991a.setColor(eVar.f28632l);
    }

    @Override // u.b, o.InterfaceC3068d
    public final void a(RectF rectF, Matrix matrix, boolean z4) {
        super.a(rectF, matrix, z4);
        RectF rectF2 = this.f28649v;
        e eVar = this.f28653z;
        rectF2.set(0.0f, 0.0f, eVar.f28630j, eVar.f28631k);
        this.f28603l.mapRect(rectF2);
        rectF.set(rectF2);
    }

    @Override // u.b, r.InterfaceC3204f
    public final <T> void g(T t10, @Nullable z.c<T> cVar) {
        super.g(t10, cVar);
        if (t10 == p.f23986y) {
            if (cVar == null) {
                this.f28648A = null;
            } else {
                this.f28648A = new o(null, cVar);
            }
        }
    }

    @Override // u.b
    public final void j(Canvas canvas, Matrix matrix, int i10) {
        e eVar = this.f28653z;
        int iAlpha = Color.alpha(eVar.f28632l);
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((((iAlpha / 255.0f) * (this.f28611t.f27368j == null ? 100 : r2.f().intValue())) / 100.0f) * (i10 / 255.0f) * 255.0f);
        C2991a c2991a = this.f28650w;
        c2991a.setAlpha(iIntValue);
        o oVar = this.f28648A;
        if (oVar != null) {
            c2991a.setColorFilter((ColorFilter) oVar.f());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f28651x;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            float f10 = eVar.f28630j;
            fArr[2] = f10;
            fArr[3] = 0.0f;
            fArr[4] = f10;
            float f11 = eVar.f28631k;
            fArr[5] = f11;
            fArr[6] = 0.0f;
            fArr[7] = f11;
            matrix.mapPoints(fArr);
            Path path = this.f28652y;
            path.reset();
            path.moveTo(fArr[0], fArr[1]);
            path.lineTo(fArr[2], fArr[3]);
            path.lineTo(fArr[4], fArr[5]);
            path.lineTo(fArr[6], fArr[7]);
            path.lineTo(fArr[0], fArr[1]);
            path.close();
            canvas.drawPath(path, c2991a);
        }
    }
}
