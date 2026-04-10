package rf;

import A.C0589l2;
import kotlin.jvm.internal.l;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: renamed from: rf.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C3247e extends Ec.a {
    public static float q(float f10, float f11) {
        return f10 < f11 ? f11 : f10;
    }

    public static float r(float f10, float f11, float f12) {
        if (f11 <= f12) {
            return f10 < f11 ? f11 : f10 > f12 ? f12 : f10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f12 + " is less than minimum " + f11 + NameUtil.PERIOD);
    }

    public static int s(int i10, int i11, int i12) {
        if (i11 <= i12) {
            return i10 < i11 ? i11 : i10 > i12 ? i12 : i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i12 + " is less than minimum " + i11 + NameUtil.PERIOD);
    }

    public static long t(long j10, long j11, long j12) {
        if (j11 <= j12) {
            return j10 < j11 ? j11 : j10 > j12 ? j12 : j10;
        }
        StringBuilder sbC = C0589l2.c(j12, "Cannot coerce value to an empty range: maximum ", " is less than minimum ");
        sbC.append(j11);
        sbC.append(NameUtil.PERIOD);
        throw new IllegalArgumentException(sbC.toString());
    }

    public static C3244b u(C3246d c3246d, int i10) {
        l.f(c3246d, "<this>");
        boolean z4 = i10 > 0;
        Integer numValueOf = Integer.valueOf(i10);
        if (z4) {
            if (c3246d.f27964c <= 0) {
                i10 = -i10;
            }
            return new C3244b(c3246d.f27963a, c3246d.b, i10);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + NameUtil.PERIOD);
    }

    public static C3246d v(int i10, int i11) {
        if (i11 > Integer.MIN_VALUE) {
            return new C3246d(i10, i11 - 1, 1);
        }
        C3246d c3246d = C3246d.d;
        return C3246d.d;
    }
}
