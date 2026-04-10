package Hf;

import Rf.InterfaceC1047a;
import ag.C1196c;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends E implements Rf.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f3560a;
    public final v b;

    public t(Type reflectType) {
        v rVar;
        kotlin.jvm.internal.l.f(reflectType, "reflectType");
        this.f3560a = reflectType;
        if (reflectType instanceof Class) {
            rVar = new r((Class) reflectType);
        } else if (reflectType instanceof TypeVariable) {
            rVar = new F((TypeVariable) reflectType);
        } else {
            if (!(reflectType instanceof ParameterizedType)) {
                throw new IllegalStateException("Not a classifier type (" + reflectType.getClass() + "): " + reflectType);
            }
            Type rawType = ((ParameterizedType) reflectType).getRawType();
            kotlin.jvm.internal.l.d(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            rVar = new r((Class) rawType);
        }
        this.b = rVar;
    }

    @Override // Hf.E
    public final Type C() {
        return this.f3560a;
    }

    @Override // Hf.E, Rf.d
    public final InterfaceC1047a a(C1196c fqName) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [Hf.v, Rf.i] */
    @Override // Rf.j
    public final Rf.i f() {
        return this.b;
    }

    @Override // Rf.d
    public final Collection<InterfaceC1047a> getAnnotations() {
        return Xe.w.f10168a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003b  */
    @Override // Rf.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList j() {
        Rf.l c6;
        List<Type> listC = C0873d.c(this.f3560a);
        ArrayList arrayList = new ArrayList(Xe.m.y(listC, 10));
        for (Type type : listC) {
            kotlin.jvm.internal.l.f(type, "type");
            boolean z4 = type instanceof Class;
            if (z4) {
                Class cls = (Class) type;
                c6 = cls.isPrimitive() ? new C(cls) : ((type instanceof GenericArrayType) || (z4 && ((Class) type).isArray())) ? new i(type) : type instanceof WildcardType ? new H((WildcardType) type) : new t(type);
            }
            arrayList.add(c6);
        }
        return arrayList;
    }

    @Override // Rf.j
    public final String m() {
        return this.f3560a.toString();
    }

    @Override // Rf.j
    public final String n() {
        throw new UnsupportedOperationException("Type not found: " + this.f3560a);
    }

    @Override // Rf.j
    public final boolean t() {
        Type type = this.f3560a;
        if (!(type instanceof Class)) {
            return false;
        }
        TypeVariable[] typeParameters = ((Class) type).getTypeParameters();
        kotlin.jvm.internal.l.e(typeParameters, "getTypeParameters()");
        return !(typeParameters.length == 0);
    }
}
