package Q6;

import b7.i;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8019a;

    static {
        a aVar;
        try {
            aVar = (a) i.h(b.class, false);
        } catch (Throwable unused) {
            aVar = null;
        }
        f8019a = aVar;
    }

    public abstract e a(Class cls);

    public abstract f b(Class cls);
}
