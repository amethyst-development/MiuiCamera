package p;

import android.graphics.PointF;
import z.C3731a;

/* JADX INFO: renamed from: p.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3127e extends AbstractC3128f<Integer> {
    @Override // p.AbstractC3123a
    public final Object g(C3731a c3731a, float f10) {
        return Integer.valueOf(k(c3731a, f10));
    }

    public final int k(C3731a<Integer> c3731a, float f10) {
        if (c3731a.b == null || c3731a.f30539c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        z.c<A> cVar = this.e;
        Integer num = c3731a.b;
        if (cVar != 0) {
            c3731a.f30540f.getClass();
            Integer num2 = c3731a.f30539c;
            e();
            Integer num3 = (Integer) cVar.b(num, num2);
            if (num3 != null) {
                return num3.intValue();
            }
        }
        if (c3731a.f30543i == 784923401) {
            c3731a.f30543i = num.intValue();
        }
        int i10 = c3731a.f30543i;
        if (c3731a.f30544j == 784923401) {
            c3731a.f30544j = c3731a.f30539c.intValue();
        }
        int i11 = c3731a.f30544j;
        PointF pointF = y.f.f30219a;
        return (int) ((f10 * (i11 - i10)) + i10);
    }
}
