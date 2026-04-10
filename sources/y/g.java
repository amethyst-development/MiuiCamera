package y;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import java.io.Closeable;
import m.C2931c;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PathMeasure f30220a = new PathMeasure();
    public static final Path b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Path f30221c = new Path();
    public static final float[] d = new float[4];
    public static final float e = (float) (Math.sqrt(2.0d) / 2.0d);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static float f30222f = -1.0f;

    public static void a(Path path, float f10, float f11, float f12) {
        PathMeasure pathMeasure = f30220a;
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f10 == 1.0f && f11 == 0.0f) {
            C2931c.a();
            return;
        }
        if (length < 1.0f || Math.abs((f11 - f10) - 1.0f) < 0.01d) {
            C2931c.a();
            return;
        }
        float f13 = f10 * length;
        float f14 = f11 * length;
        float f15 = f12 * length;
        float fMin = Math.min(f13, f14) + f15;
        float fMax = Math.max(f13, f14) + f15;
        if (fMin >= length && fMax >= length) {
            fMin = f.c(fMin, length);
            fMax = f.c(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = f.c(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = f.c(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            C2931c.a();
            return;
        }
        if (fMin >= fMax) {
            fMin -= length;
        }
        Path path2 = b;
        path2.reset();
        pathMeasure.getSegment(fMin, fMax, path2, true);
        Path path3 = f30221c;
        if (fMax > length) {
            path3.reset();
            pathMeasure.getSegment(0.0f, fMax % length, path3, true);
            path2.addPath(path3);
        } else if (fMin < 0.0f) {
            path3.reset();
            pathMeasure.getSegment(fMin + length, length, path3, true);
            path2.addPath(path3);
        }
        path.set(path2);
        C2931c.a();
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static float c() {
        if (f30222f == -1.0f) {
            f30222f = Resources.getSystem().getDisplayMetrics().density;
        }
        return f30222f;
    }

    public static float d(Matrix matrix) {
        float[] fArr = d;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f10 = e;
        fArr[2] = f10;
        fArr[3] = f10;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    public static void e(Canvas canvas, Paint paint, RectF rectF) {
        canvas.saveLayer(rectF, paint);
        C2931c.a();
    }
}
