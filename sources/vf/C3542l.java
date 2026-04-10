package vf;

import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import java.lang.reflect.Type;
import kf.C2850a;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import rg.AbstractC3250C;

/* JADX INFO: renamed from: vf.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3542l extends Lambda implements InterfaceC2906a<Type> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC3250C f29569a;
    public final /* synthetic */ C3541k<Object>.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3541k<Object> f29570c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3542l(AbstractC3250C abstractC3250C, C3541k<Object>.a aVar, C3541k<Object> c3541k) {
        super(0);
        this.f29569a = abstractC3250C;
        this.b = aVar;
        this.f29570c = c3541k;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final Type invoke() {
        InterfaceC0755h interfaceC0755hC = this.f29569a.D0().c();
        if (!(interfaceC0755hC instanceof InterfaceC0752e)) {
            throw new C2850a("Supertype not a class: " + interfaceC0755hC);
        }
        Class<?> clsJ = X.j((InterfaceC0752e) interfaceC0755hC);
        C3541k<Object>.a aVar = this.b;
        if (clsJ == null) {
            throw new C2850a("Unsupported superclass of " + aVar + ": " + interfaceC0755hC);
        }
        C3541k<Object> c3541k = this.f29570c;
        boolean zA = kotlin.jvm.internal.l.a(c3541k.b.getSuperclass(), clsJ);
        Class<Object> cls = c3541k.b;
        if (zA) {
            Type genericSuperclass = cls.getGenericSuperclass();
            kotlin.jvm.internal.l.e(genericSuperclass, "{\n                      …ass\n                    }");
            return genericSuperclass;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        kotlin.jvm.internal.l.e(interfaces, "jClass.interfaces");
        int iK = Xe.k.K(interfaces, clsJ);
        if (iK >= 0) {
            Type type = cls.getGenericInterfaces()[iK];
            kotlin.jvm.internal.l.e(type, "{\n                      …ex]\n                    }");
            return type;
        }
        throw new C2850a("No superclass of " + aVar + " in Java reflection for " + interfaceC0755hC);
    }
}
