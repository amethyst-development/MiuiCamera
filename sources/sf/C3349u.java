package sf;

import A.N2;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: sf.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3349u implements TypeVariable<GenericDeclaration>, Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC3344p f28350a;

    public C3349u(InterfaceC3344p typeParameter) {
        kotlin.jvm.internal.l.f(typeParameter, "typeParameter");
        this.f28350a = typeParameter;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TypeVariable) || !this.f28350a.getName().equals(((TypeVariable) obj).getName())) {
            return false;
        }
        getGenericDeclaration();
        throw null;
    }

    @Override // java.lang.reflect.TypeVariable
    public final Type[] getBounds() {
        List<InterfaceC3343o> upperBounds = this.f28350a.getUpperBounds();
        ArrayList arrayList = new ArrayList(Xe.m.y(upperBounds, 10));
        Iterator<T> it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(C3350v.b((InterfaceC3343o) it.next(), true));
        }
        return (Type[]) arrayList.toArray(new Type[0]);
    }

    @Override // java.lang.reflect.TypeVariable
    public final GenericDeclaration getGenericDeclaration() {
        String message = N2.g("An operation is not implemented: ", "getGenericDeclaration() is not yet supported for type variables created from KType: " + this.f28350a);
        kotlin.jvm.internal.l.f(message, "message");
        throw new We.i(message);
    }

    @Override // java.lang.reflect.TypeVariable
    public final String getName() {
        return this.f28350a.getName();
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return this.f28350a.getName();
    }

    public final int hashCode() {
        this.f28350a.getName();
        getGenericDeclaration();
        throw null;
    }

    public final String toString() {
        return this.f28350a.getName();
    }
}
