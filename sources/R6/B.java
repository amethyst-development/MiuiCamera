package R6;

import y6.AbstractC3670K;
import y6.C3676Q;
import y6.InterfaceC3673N;

/* JADX INFO: loaded from: classes2.dex */
public final class B {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final B f8166f = new B(J6.x.e, Object.class, null, false, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J6.x f8167a;
    public final Class<? extends AbstractC3670K<?>> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class<? extends InterfaceC3673N> f8168c;
    public final Class<?> d;
    public final boolean e;

    public B() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Incorrect type for immutable var: ssa=java.lang.Class<? extends y6.N>, code=java.lang.Class, for r5v0, types: [java.lang.Class<? extends y6.N>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public B(J6.x xVar, Class<?> cls, Class<? extends AbstractC3670K<?>> cls2, boolean z4, Class cls3) {
        this.f8167a = xVar;
        this.d = cls;
        this.b = cls2;
        this.e = z4;
        this.f8168c = cls3 == null ? C3676Q.class : cls3;
    }

    public final String toString() {
        return "ObjectIdInfo: propName=" + this.f8167a + ", scope=" + b7.i.z(this.d) + ", generatorType=" + b7.i.z(this.b) + ", alwaysAsId=" + this.e;
    }
}
