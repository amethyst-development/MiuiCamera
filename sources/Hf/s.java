package Hf;

import ag.C1199f;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.WildcardType;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends AbstractC0875f implements Rf.h {
    public final Class<?> b;

    public s(C1199f c1199f, Class<?> cls) {
        super(c1199f);
        this.b = cls;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: java.lang.Class<?> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Rf.h
    public final E a() {
        Class<?> cls = this.b;
        return cls.isPrimitive() ? new C(cls) : ((cls instanceof GenericArrayType) || cls.isArray()) ? new i(cls) : cls instanceof WildcardType ? new H((WildcardType) cls) : new t(cls);
    }
}
