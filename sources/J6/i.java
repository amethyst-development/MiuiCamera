package J6;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.List;
import org.apache.poi.hssf.record.BOFRecord;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i extends H6.a implements Serializable, Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f3983a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3984c;
    public final Object d;
    public final boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public i(Class<?> cls, int i10, Object obj, Object obj2, boolean z4) {
        this.f3983a = cls;
        this.b = cls.getName().hashCode() + i10;
        this.f3984c = obj;
        this.d = obj2;
        this.e = z4;
    }

    public final boolean A() {
        return this.f3983a == Object.class;
    }

    public boolean B() {
        return false;
    }

    public final boolean C(Class<?> cls) {
        Class<?> cls2 = this.f3983a;
        return cls2 == cls || cls.isAssignableFrom(cls2);
    }

    public final boolean D(Class<?> cls) {
        Class<?> cls2 = this.f3983a;
        return cls2 == cls || cls2.isAssignableFrom(cls);
    }

    public abstract i E(Class<?> cls, a7.n nVar, i iVar, i[] iVarArr);

    public abstract i F(i iVar);

    public abstract i G(Object obj);

    /* JADX INFO: renamed from: H */
    public abstract i Q(j jVar);

    public i I(i iVar) {
        Object obj = iVar.d;
        i iVarK = obj != this.d ? K(obj) : this;
        Object obj2 = this.f3984c;
        Object obj3 = iVar.f3984c;
        return obj3 != obj2 ? iVarK.L(obj3) : iVarK;
    }

    /* JADX INFO: renamed from: J */
    public abstract i R();

    public abstract i K(Object obj);

    public abstract i L(Object obj);

    public abstract i e(int i10);

    public abstract boolean equals(Object obj);

    public abstract int g();

    public final i h(int i10) {
        i iVarE = e(i10);
        return iVarE == null ? a7.o.o() : iVarE;
    }

    public final int hashCode() {
        return this.b;
    }

    public abstract i i(Class<?> cls);

    public abstract a7.n j();

    public i k() {
        return null;
    }

    public abstract StringBuilder l(StringBuilder sb2);

    public abstract StringBuilder m(StringBuilder sb2);

    public abstract List<i> n();

    public i o() {
        return null;
    }

    /* JADX DEBUG: Method merged with bridge method: a()LJ6/i; */
    @Override // H6.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public i a() {
        return null;
    }

    public abstract i q();

    public boolean r() {
        return true;
    }

    public boolean s() {
        return g() > 0;
    }

    public boolean t() {
        return (this.d == null && this.f3984c == null) ? false : true;
    }

    public abstract String toString();

    public final boolean u(Class<?> cls) {
        return this.f3983a == cls;
    }

    public boolean v() {
        return Modifier.isAbstract(this.f3983a.getModifiers());
    }

    public boolean w() {
        return false;
    }

    public boolean x() {
        Class<?> cls = this.f3983a;
        if ((cls.getModifiers() & BOFRecord.VERSION) == 0) {
            return true;
        }
        return cls.isPrimitive();
    }

    public abstract boolean y();

    public final boolean z() {
        Annotation[] annotationArr = b7.i.f11433a;
        return Enum.class.isAssignableFrom(this.f3983a);
    }

    public i(a7.m mVar) {
        this.f3983a = mVar.f3983a;
        this.b = mVar.b;
        this.f3984c = mVar.f3984c;
        this.d = mVar.d;
        this.e = mVar.e;
    }
}
