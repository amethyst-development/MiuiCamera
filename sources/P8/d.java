package P8;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends f<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Method f7595a;
    public final /* synthetic */ Class b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7596c;

    public d(Method method, Class cls, int i10) {
        this.f7595a = method;
        this.b = cls;
        this.f7596c = i10;
    }

    @Override // P8.f
    public final Object a() throws IllegalAccessException, InvocationTargetException {
        return this.f7595a.invoke(null, this.b, Integer.valueOf(this.f7596c));
    }

    public final String toString() {
        return this.b.getName();
    }
}
