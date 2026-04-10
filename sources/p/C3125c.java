package p;

import z.C3731a;

/* JADX INFO: renamed from: p.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3125c extends AbstractC3128f<Float> {
    public C3125c() {
        throw null;
    }

    @Override // p.AbstractC3123a
    public final Object g(C3731a c3731a, float f10) {
        return Float.valueOf(l(c3731a, f10));
    }

    public final float k() {
        return l(b(), d());
    }

    public final float l(C3731a<Float> c3731a, float f10) {
        if (c3731a.b == null || c3731a.f30539c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        z.c<A> cVar = this.e;
        Float f11 = c3731a.b;
        if (cVar != 0) {
            c3731a.f30540f.getClass();
            Float f12 = c3731a.f30539c;
            e();
            Float f13 = (Float) cVar.b(f11, f12);
            if (f13 != null) {
                return f13.floatValue();
            }
        }
        if (c3731a.f30541g == -3987645.8f) {
            c3731a.f30541g = f11.floatValue();
        }
        float f14 = c3731a.f30541g;
        if (c3731a.f30542h == -3987645.8f) {
            c3731a.f30542h = c3731a.f30539c.floatValue();
        }
        return y.f.d(f14, c3731a.f30542h, f10);
    }
}
