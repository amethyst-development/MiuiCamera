package b7;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import z6.InterfaceC3754o;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<Enum<?>> f11444a;
    public final InterfaceC3754o[] b;

    public m(Class<Enum<?>> cls, InterfaceC3754o[] interfaceC3754oArr) {
        this.f11444a = cls;
        cls.getEnumConstants();
        this.b = interfaceC3754oArr;
    }

    public static m a(L6.n<?> nVar, Class<Enum<?>> cls) {
        Annotation[] annotationArr = i.f11433a;
        Class<Enum<?>> superclass = cls.getSuperclass() != Enum.class ? cls.getSuperclass() : cls;
        Enum<?>[] enumConstants = superclass.getEnumConstants();
        if (enumConstants == null) {
            throw new IllegalArgumentException("Cannot determine enum constants for Class ".concat(cls.getName()));
        }
        String[] strArrL = nVar.d().l(superclass, enumConstants, new String[enumConstants.length]);
        InterfaceC3754o[] interfaceC3754oArr = new InterfaceC3754o[enumConstants.length];
        int length = enumConstants.length;
        for (int i10 = 0; i10 < length; i10++) {
            Enum<?> r42 = enumConstants[i10];
            String strName = strArrL[i10];
            if (strName == null) {
                strName = r42.name();
            }
            interfaceC3754oArr[r42.ordinal()] = new C6.j(strName);
        }
        return new m(cls, interfaceC3754oArr);
    }
}
