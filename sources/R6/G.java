package R6;

import A.W;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;

/* JADX INFO: loaded from: classes2.dex */
public final class G extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class<?> f8204c;
    public final J6.i d;
    public final String e;

    public G(C1042d c1042d, Class cls, String str, J6.i iVar) {
        super(c1042d, null);
        this.f8204c = cls;
        this.d = iVar;
        this.e = str;
    }

    @Override // R6.AbstractC1040b
    public final /* bridge */ /* synthetic */ AnnotatedElement b() {
        return null;
    }

    @Override // R6.AbstractC1040b
    public final String d() {
        return this.e;
    }

    @Override // R6.AbstractC1040b
    public final Class<?> e() {
        return this.d.f3983a;
    }

    @Override // R6.AbstractC1040b
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!b7.i.s(G.class, obj)) {
            return false;
        }
        G g2 = (G) obj;
        return g2.f8204c == this.f8204c && g2.e.equals(this.e);
    }

    @Override // R6.AbstractC1040b
    public final J6.i f() {
        return this.d;
    }

    @Override // R6.j
    public final Class<?> h() {
        return this.f8204c;
    }

    @Override // R6.AbstractC1040b
    public final int hashCode() {
        return this.e.hashCode();
    }

    @Override // R6.j
    public final Member j() {
        return null;
    }

    @Override // R6.j
    public final Object k(Object obj) throws IllegalArgumentException {
        throw new IllegalArgumentException(W.h(new StringBuilder("Cannot get virtual property '"), this.e, "'"));
    }

    @Override // R6.j
    public final AbstractC1040b n(G1.l lVar) {
        return this;
    }

    @Override // R6.AbstractC1040b
    public final String toString() {
        return "[virtual " + i() + "]";
    }
}
