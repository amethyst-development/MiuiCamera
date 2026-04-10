package Hf;

import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* JADX INFO: loaded from: classes6.dex */
public final class x extends z implements Rf.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Field f3562a;

    public x(Field member) {
        kotlin.jvm.internal.l.f(member, "member");
        this.f3562a = member;
    }

    @Override // Hf.z
    public final Member C() {
        return this.f3562a;
    }

    @Override // Rf.n
    public final Rf.w getType() {
        Type genericType = this.f3562a.getGenericType();
        kotlin.jvm.internal.l.e(genericType, "member.genericType");
        boolean z4 = genericType instanceof Class;
        if (z4) {
            Class cls = (Class) genericType;
            if (cls.isPrimitive()) {
                return new C(cls);
            }
        }
        return ((genericType instanceof GenericArrayType) || (z4 && ((Class) genericType).isArray())) ? new i(genericType) : genericType instanceof WildcardType ? new H((WildcardType) genericType) : new t(genericType);
    }

    @Override // Rf.n
    public final boolean z() {
        return this.f3562a.isEnumConstant();
    }
}
