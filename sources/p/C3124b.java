package p;

import z.C3731a;

/* JADX INFO: renamed from: p.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3124b extends AbstractC3128f<Integer> {
    @Override // p.AbstractC3123a
    public final Object g(C3731a c3731a, float f10) {
        return Integer.valueOf(k(c3731a, f10));
    }

    public final int k(C3731a<Integer> c3731a, float f10) {
        Integer num = c3731a.b;
        if (num == null || c3731a.f30539c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        Integer num2 = num;
        int iIntValue = num2.intValue();
        Integer num3 = c3731a.f30539c;
        int iIntValue2 = num3.intValue();
        z.c<A> cVar = this.e;
        if (cVar != 0) {
            c3731a.f30540f.getClass();
            e();
            Integer num4 = (Integer) cVar.b(num2, num3);
            if (num4 != null) {
                return num4.intValue();
            }
        }
        return Ag.a.o(y.f.b(f10, 0.0f, 1.0f), iIntValue, iIntValue2);
    }
}
