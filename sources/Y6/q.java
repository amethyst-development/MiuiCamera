package Y6;

import J6.B;
import J6.C;
import Z6.U;
import b7.v;
import java.io.IOException;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends U {
    @Override // Z6.U, J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, C c6) throws IOException {
        if (c6.f3931a.r(B.FAIL_ON_EMPTY_BEANS)) {
            o(c6, obj);
            throw null;
        }
        super.f(obj, abstractC3745f, c6);
    }

    @Override // Z6.U, J6.n
    public final void g(Object obj, AbstractC3745f abstractC3745f, C c6, U6.h hVar) throws IOException {
        if (c6.f3931a.r(B.FAIL_ON_EMPTY_BEANS)) {
            o(c6, obj);
            throw null;
        }
        super.g(obj, abstractC3745f, c6, hVar);
    }

    public final void o(C c6, Object obj) throws J6.k {
        Class<?> cls = obj.getClass();
        boolean zA = v.a(cls);
        Class<T> cls2 = this.f10442a;
        if (zA) {
            c6.h(cls2, "No serializer found for class " + cls.getName() + " and no properties discovered to create BeanSerializer (to avoid exception, disable SerializationFeature.FAIL_ON_EMPTY_BEANS). This appears to be a native image, in which case you may need to configure reflection for the class that is to be serialized");
            throw null;
        }
        c6.h(cls2, "No serializer found for class " + cls.getName() + " and no properties discovered to create BeanSerializer (to avoid exception, disable SerializationFeature.FAIL_ON_EMPTY_BEANS)");
        throw null;
    }
}
