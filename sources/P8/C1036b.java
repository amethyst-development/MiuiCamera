package P8;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: P8.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C1036b extends f<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Constructor f7592a;
    public final /* synthetic */ Class b;

    public C1036b(Constructor constructor, Class cls) {
        this.f7592a = constructor;
        this.b = cls;
    }

    @Override // P8.f
    public final Object a() throws IllegalAccessException, InstantiationException, InvocationTargetException {
        return this.f7592a.newInstance(null);
    }

    public final String toString() {
        return this.b.getName();
    }
}
