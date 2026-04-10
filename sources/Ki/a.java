package Ki;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import miuix.smooth.d;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f4482c;
    public float d;
    public final RectF e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f4483f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Path f4485h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Path f4486i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f4487j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4481a = 0;
    public int b = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f4484g = new Paint(1);

    public a() {
        Paint paint = new Paint(1);
        this.f4483f = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f4485h = new Path();
        this.f4486i = new Path();
        this.f4487j = new d();
        this.e = new RectF();
    }

    public final Path a(Path path, RectF rectF, float[] fArr, float f10, float f11, float f12) {
        d.b bVarA;
        d dVar = this.f4487j;
        if (fArr == null) {
            dVar.getClass();
            bVarA = d.a(rectF, new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, f11, f12);
        } else {
            dVar.getClass();
            bVarA = d.a(rectF, fArr, f11, f12);
        }
        dVar.getClass();
        Path path2 = path == null ? new Path() : path;
        path2.reset();
        if (bVarA != null) {
            d.a aVar = bVarA.d;
            if (aVar == null || bVarA.e == null || bVarA.f26505f == null || bVarA.f26506g == null) {
                path2.addRect(new RectF(0.0f, 0.0f, bVarA.f26503a, bVarA.b), Path.Direction.CCW);
            } else {
                float f13 = aVar.f26500g;
                if (f13 != 0.0f) {
                    path2.arcTo(aVar.f26497a, (float) (((aVar.f26499f + 3.141592653589793d) * 180.0d) / 3.141592653589793d), f13);
                } else {
                    PointF pointF = aVar.f26501h[0];
                    path2.moveTo(pointF.x, pointF.y);
                }
                d.a aVar2 = bVarA.d;
                if (aVar2.f26498c != 0.0d) {
                    PointF[] pointFArr = aVar2.f26501h;
                    PointF pointF2 = pointFArr[1];
                    float f14 = pointF2.x;
                    float f15 = pointF2.y;
                    PointF pointF3 = pointFArr[2];
                    float f16 = pointF3.x;
                    float f17 = pointF3.y;
                    PointF pointF4 = pointFArr[3];
                    path2.cubicTo(f14, f15, f16, f17, pointF4.x, pointF4.y);
                }
                if (!d.c(bVarA.f26503a, bVarA.d.b, bVarA.e.b, bVarA.f26504c)) {
                    PointF pointF5 = bVarA.e.f26501h[0];
                    path2.lineTo(pointF5.x, pointF5.y);
                }
                d.a aVar3 = bVarA.e;
                if (aVar3.f26498c != 0.0d) {
                    PointF[] pointFArr2 = aVar3.f26501h;
                    PointF pointF6 = pointFArr2[1];
                    float f18 = pointF6.x;
                    float f19 = pointF6.y;
                    PointF pointF7 = pointFArr2[2];
                    float f20 = pointF7.x;
                    float f21 = pointF7.y;
                    PointF pointF8 = pointFArr2[3];
                    path2.cubicTo(f18, f19, f20, f21, pointF8.x, pointF8.y);
                }
                d.a aVar4 = bVarA.e;
                float f22 = aVar4.f26500g;
                if (f22 != 0.0f) {
                    path2.arcTo(aVar4.f26497a, (float) (((aVar4.e + 4.71238898038469d) * 180.0d) / 3.141592653589793d), f22);
                }
                d.a aVar5 = bVarA.e;
                if (aVar5.d != 0.0d) {
                    PointF[] pointFArr3 = aVar5.f26502i;
                    PointF pointF9 = pointFArr3[1];
                    float f23 = pointF9.x;
                    float f24 = pointF9.y;
                    PointF pointF10 = pointFArr3[2];
                    float f25 = pointF10.x;
                    float f26 = pointF10.y;
                    PointF pointF11 = pointFArr3[3];
                    path2.cubicTo(f23, f24, f25, f26, pointF11.x, pointF11.y);
                }
                if (!d.b(bVarA.b, bVarA.e.b, bVarA.f26505f.b, bVarA.f26504c)) {
                    PointF pointF12 = bVarA.f26505f.f26502i[0];
                    path2.lineTo(pointF12.x, pointF12.y);
                }
                d.a aVar6 = bVarA.f26505f;
                if (aVar6.d != 0.0d) {
                    PointF[] pointFArr4 = aVar6.f26502i;
                    PointF pointF13 = pointFArr4[1];
                    float f27 = pointF13.x;
                    float f28 = pointF13.y;
                    PointF pointF14 = pointFArr4[2];
                    float f29 = pointF14.x;
                    float f30 = pointF14.y;
                    PointF pointF15 = pointFArr4[3];
                    path2.cubicTo(f27, f28, f29, f30, pointF15.x, pointF15.y);
                }
                d.a aVar7 = bVarA.f26505f;
                float f31 = aVar7.f26500g;
                if (f31 != 0.0f) {
                    path2.arcTo(aVar7.f26497a, (float) ((aVar7.f26499f * 180.0d) / 3.141592653589793d), f31);
                }
                d.a aVar8 = bVarA.f26505f;
                if (aVar8.f26498c != 0.0d) {
                    PointF[] pointFArr5 = aVar8.f26501h;
                    PointF pointF16 = pointFArr5[1];
                    float f32 = pointF16.x;
                    float f33 = pointF16.y;
                    PointF pointF17 = pointFArr5[2];
                    float f34 = pointF17.x;
                    float f35 = pointF17.y;
                    PointF pointF18 = pointFArr5[3];
                    path2.cubicTo(f32, f33, f34, f35, pointF18.x, pointF18.y);
                }
                if (!d.c(bVarA.f26503a, bVarA.f26505f.b, bVarA.f26506g.b, bVarA.f26504c)) {
                    PointF pointF19 = bVarA.f26506g.f26501h[0];
                    path2.lineTo(pointF19.x, pointF19.y);
                }
                d.a aVar9 = bVarA.f26506g;
                if (aVar9.f26498c != 0.0d) {
                    PointF[] pointFArr6 = aVar9.f26501h;
                    PointF pointF20 = pointFArr6[1];
                    float f36 = pointF20.x;
                    float f37 = pointF20.y;
                    PointF pointF21 = pointFArr6[2];
                    float f38 = pointF21.x;
                    float f39 = pointF21.y;
                    PointF pointF22 = pointFArr6[3];
                    path2.cubicTo(f36, f37, f38, f39, pointF22.x, pointF22.y);
                }
                d.a aVar10 = bVarA.f26506g;
                float f40 = aVar10.f26500g;
                if (f40 != 0.0f) {
                    path2.arcTo(aVar10.f26497a, (float) (((aVar10.e + 1.5707963267948966d) * 180.0d) / 3.141592653589793d), f40);
                }
                d.a aVar11 = bVarA.f26506g;
                if (aVar11.d != 0.0d) {
                    PointF[] pointFArr7 = aVar11.f26502i;
                    PointF pointF23 = pointFArr7[1];
                    float f41 = pointF23.x;
                    float f42 = pointF23.y;
                    PointF pointF24 = pointFArr7[2];
                    float f43 = pointF24.x;
                    float f44 = pointF24.y;
                    PointF pointF25 = pointFArr7[3];
                    path2.cubicTo(f41, f42, f43, f44, pointF25.x, pointF25.y);
                }
                if (!d.b(bVarA.b, bVarA.f26506g.b, bVarA.d.b, bVarA.f26504c)) {
                    PointF pointF26 = bVarA.d.f26502i[0];
                    path2.lineTo(pointF26.x, pointF26.y);
                }
                d.a aVar12 = bVarA.d;
                if (aVar12.d != 0.0d) {
                    PointF[] pointFArr8 = aVar12.f26502i;
                    PointF pointF27 = pointFArr8[1];
                    float f45 = pointF27.x;
                    float f46 = pointF27.y;
                    PointF pointF28 = pointFArr8[2];
                    float f47 = pointF28.x;
                    float f48 = pointF28.y;
                    PointF pointF29 = pointFArr8[3];
                    path2.cubicTo(f45, f46, f47, f48, pointF29.x, pointF29.y);
                }
                path2.close();
            }
        }
        return path2;
    }
}
