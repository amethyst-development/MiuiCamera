package vf;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.List;
import kf.C2850a;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: renamed from: vf.K, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3519K extends Lambda implements InterfaceC2906a<Type> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3521M f29486a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29487c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3519K(C3521M c3521m, int i10, We.f<? extends List<? extends Type>> fVar) {
        super(0);
        this.f29486a = c3521m;
        this.b = i10;
        this.f29487c = fVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Type inference failed for: r5v2, types: [We.f, java.lang.Object] */
    @Override // lf.InterfaceC2906a
    public final Type invoke() {
        C3521M c3521m = this.f29486a;
        Type typeC = c3521m.c();
        if (typeC instanceof Class) {
            Class cls = (Class) typeC;
            Class componentType = cls.isArray() ? cls.getComponentType() : Object.class;
            kotlin.jvm.internal.l.e(componentType, "{\n                      …                        }");
            return componentType;
        }
        boolean z4 = typeC instanceof GenericArrayType;
        int i10 = this.b;
        if (z4) {
            if (i10 == 0) {
                Type genericComponentType = ((GenericArrayType) typeC).getGenericComponentType();
                kotlin.jvm.internal.l.e(genericComponentType, "{\n                      …                        }");
                return genericComponentType;
            }
            throw new C2850a("Array type has been queried for a non-0th argument: " + c3521m);
        }
        if (!(typeC instanceof ParameterizedType)) {
            throw new C2850a("Non-generic type has been queried for arguments: " + c3521m);
        }
        Type type = (Type) ((List) this.f29487c.getValue()).get(i10);
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            kotlin.jvm.internal.l.e(lowerBounds, "argument.lowerBounds");
            Type type2 = (Type) Xe.k.H(lowerBounds);
            if (type2 == null) {
                Type[] upperBounds = wildcardType.getUpperBounds();
                kotlin.jvm.internal.l.e(upperBounds, "argument.upperBounds");
                type = (Type) Xe.k.G(upperBounds);
            } else {
                type = type2;
            }
        }
        kotlin.jvm.internal.l.e(type, "{\n                      …                        }");
        return type;
    }
}
