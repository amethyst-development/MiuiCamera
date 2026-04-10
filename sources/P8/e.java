package P8;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends f<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Method f7597a;
    public final /* synthetic */ Class b;

    public e(Method method, Class cls) {
        this.f7597a = method;
        this.b = cls;
    }

    @Override // P8.f
    public final Object a() throws IllegalAccessException, InvocationTargetException {
        return this.f7597a.invoke(null, this.b, Object.class);
    }

    public final String toString() {
        return this.b.getName();
    }
}
