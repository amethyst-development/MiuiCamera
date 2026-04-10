package I6;

import I6.o;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f3702a;
    public static final ThreadLocal<SoftReference<a>> b;

    static {
        boolean zEquals;
        try {
            zEquals = com.xiaomi.onetrack.util.a.f20365i.equals(System.getProperty("com.fasterxml.jackson.core.util.BufferRecyclers.trackReusableBuffers"));
        } catch (SecurityException unused) {
            zEquals = false;
        }
        f3702a = zEquals ? o.a.f3728a : null;
        b = new ThreadLocal<>();
    }
}
