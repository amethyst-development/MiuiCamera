package vf;

import Bf.InterfaceC0749b;
import Bf.InterfaceC0767u;
import Bf.d0;
import ag.C1199f;
import cg.C1456d;
import hg.C2718b;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import rg.AbstractC3250C;
import sf.InterfaceC3338j;
import sf.InterfaceC3339k;
import vf.C3525Q;

/* JADX INFO: renamed from: vf.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3509A implements InterfaceC3338j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ InterfaceC3339k<Object>[] f29448f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC3536f<?> f29449a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC3338j.a f29450c;
    public final C3525Q.a d;
    public final C3525Q.a e;

    /* JADX INFO: renamed from: vf.A$a */
    public static final class a extends Lambda implements InterfaceC2906a<List<? extends Annotation>> {
        public a() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final List<? extends Annotation> invoke() {
            return X.d(C3509A.this.e());
        }
    }

    static {
        kotlin.jvm.internal.E e = kotlin.jvm.internal.D.f23411a;
        f29448f = new InterfaceC3339k[]{e.f(new kotlin.jvm.internal.v(e.b(C3509A.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;")), e.f(new kotlin.jvm.internal.v(e.b(C3509A.class), "annotations", "getAnnotations()Ljava/util/List;"))};
    }

    public C3509A(AbstractC3536f<?> callable, int i10, InterfaceC3338j.a aVar, InterfaceC2906a<? extends Bf.J> interfaceC2906a) {
        kotlin.jvm.internal.l.f(callable, "callable");
        this.f29449a = callable;
        this.b = i10;
        this.f29450c = aVar;
        this.d = C3525Q.a(null, interfaceC2906a);
        this.e = C3525Q.a(null, new a());
    }

    @Override // sf.InterfaceC3338j
    public final boolean a() {
        Bf.J jE = e();
        d0 d0Var = jE instanceof d0 ? (d0) jE : null;
        if (d0Var != null) {
            return C2718b.a(d0Var);
        }
        return false;
    }

    @Override // sf.InterfaceC3338j
    public final boolean b() {
        Bf.J jE = e();
        return (jE instanceof d0) && ((d0) jE).v0() != null;
    }

    public final Bf.J e() {
        InterfaceC3339k<Object> interfaceC3339k = f29448f[0];
        Object objInvoke = this.d.invoke();
        kotlin.jvm.internal.l.e(objInvoke, "<get-descriptor>(...)");
        return (Bf.J) objInvoke;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3509A) {
            C3509A c3509a = (C3509A) obj;
            if (kotlin.jvm.internal.l.a(this.f29449a, c3509a.f29449a)) {
                if (this.b == c3509a.b) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // sf.InterfaceC3330b
    public final List<Annotation> getAnnotations() {
        InterfaceC3339k<Object> interfaceC3339k = f29448f[1];
        Object objInvoke = this.e.invoke();
        kotlin.jvm.internal.l.e(objInvoke, "<get-annotations>(...)");
        return (List) objInvoke;
    }

    @Override // sf.InterfaceC3338j
    public final int getIndex() {
        return this.b;
    }

    @Override // sf.InterfaceC3338j
    public final InterfaceC3338j.a getKind() {
        return this.f29450c;
    }

    @Override // sf.InterfaceC3338j
    public final String getName() {
        Bf.J jE = e();
        d0 d0Var = jE instanceof d0 ? (d0) jE : null;
        if (d0Var == null || d0Var.d().j0()) {
            return null;
        }
        C1199f name = d0Var.getName();
        kotlin.jvm.internal.l.e(name, "valueParameter.name");
        if (name.b) {
            return null;
        }
        return name.b();
    }

    @Override // sf.InterfaceC3338j
    public final C3521M getType() {
        AbstractC3250C type = e().getType();
        kotlin.jvm.internal.l.e(type, "descriptor.type");
        return new C3521M(type, new C3510B(this));
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f29449a.hashCode() * 31);
    }

    public final String toString() {
        String strB;
        C1456d c1456d = C3527T.f29500a;
        StringBuilder sb2 = new StringBuilder();
        int iOrdinal = this.f29450c.ordinal();
        if (iOrdinal == 0) {
            sb2.append("instance parameter");
        } else if (iOrdinal == 1) {
            sb2.append("extension receiver parameter");
        } else if (iOrdinal == 2) {
            sb2.append("parameter #" + this.b + ' ' + getName());
        }
        sb2.append(" of ");
        InterfaceC0749b interfaceC0749bL = this.f29449a.l();
        if (interfaceC0749bL instanceof Bf.M) {
            strB = C3527T.c((Bf.M) interfaceC0749bL);
        } else {
            if (!(interfaceC0749bL instanceof InterfaceC0767u)) {
                throw new IllegalStateException(("Illegal callable: " + interfaceC0749bL).toString());
            }
            strB = C3527T.b((InterfaceC0767u) interfaceC0749bL);
        }
        sb2.append(strB);
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
