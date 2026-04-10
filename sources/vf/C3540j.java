package vf;

import af.InterfaceC1188e;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: renamed from: vf.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3540j extends Lambda implements InterfaceC2906a<Type> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC3536f<Object> f29537a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3540j(AbstractC3536f<Object> abstractC3536f) {
        super(0);
        this.f29537a = abstractC3536f;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final Type invoke() {
        Type[] lowerBounds;
        AbstractC3536f<Object> abstractC3536f = this.f29537a;
        Type type = null;
        if (abstractC3536f.isSuspend()) {
            Object objD0 = Xe.u.d0(abstractC3536f.i().getParameterTypes());
            ParameterizedType parameterizedType = objD0 instanceof ParameterizedType ? (ParameterizedType) objD0 : null;
            if (kotlin.jvm.internal.l.a(parameterizedType != null ? parameterizedType.getRawType() : null, InterfaceC1188e.class)) {
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                kotlin.jvm.internal.l.e(actualTypeArguments, "continuationType.actualTypeArguments");
                Object objP = Xe.k.P(actualTypeArguments);
                WildcardType wildcardType = objP instanceof WildcardType ? (WildcardType) objP : null;
                if (wildcardType != null && (lowerBounds = wildcardType.getLowerBounds()) != null) {
                    type = (Type) Xe.k.G(lowerBounds);
                }
            }
        }
        return type == null ? abstractC3536f.i().getReturnType() : type;
    }
}
