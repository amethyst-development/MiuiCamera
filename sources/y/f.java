package y;

import A.C0542c0;
import android.graphics.PointF;
import androidx.annotation.FloatRange;
import com.google.android.material.color.utilities.Contrast;
import java.util.ArrayList;
import o.j;
import r.C3203e;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PointF f30219a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f12, f10));
    }

    public static int c(float f10, float f11) {
        int i10 = (int) f10;
        int i11 = (int) f11;
        int i12 = i10 / i11;
        int i13 = i10 % i11;
        if (!((i10 ^ i11) >= 0) && i13 != 0) {
            i12--;
        }
        return i10 - (i11 * i12);
    }

    public static float d(float f10, float f11, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f12) {
        return C0542c0.d(f11, f10, f12, f10);
    }

    public static void e(C3203e c3203e, int i10, ArrayList arrayList, C3203e c3203e2, j jVar) {
        if (c3203e.a(i10, jVar.getName())) {
            String name = jVar.getName();
            c3203e2.getClass();
            C3203e c3203e3 = new C3203e(c3203e2);
            c3203e3.f27791a.add(name);
            C3203e c3203e4 = new C3203e(c3203e3);
            c3203e4.b = jVar;
            arrayList.add(c3203e4);
        }
    }
}
