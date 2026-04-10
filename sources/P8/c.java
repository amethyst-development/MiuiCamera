package P8;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends f<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Method f7593a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Class f7594c;

    public c(Method method, Object obj, Class cls) {
        this.f7593a = method;
        this.b = obj;
        this.f7594c = cls;
    }

    @Override // P8.f
    public final Object a() throws IllegalAccessException, InvocationTargetException {
        return this.f7593a.invoke(this.b, this.f7594c);
    }

    public final String toString() {
        return this.f7594c.getName();
    }
}
