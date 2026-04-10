package Lg;

import Jg.w;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f5011a;
    public static final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f5012c;
    public static final int d;
    public static final long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f5013f;

    static {
        String property;
        int i10 = w.f4125a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f5011a = property;
        b = bc.f.q(100000L, 1L, Long.MAX_VALUE, "kotlinx.coroutines.scheduler.resolution.ns");
        int i11 = w.f4125a;
        if (i11 < 2) {
            i11 = 2;
        }
        f5012c = bc.f.r("kotlinx.coroutines.scheduler.core.pool.size", i11, 1, 0, 8);
        d = bc.f.r("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        e = TimeUnit.SECONDS.toNanos(bc.f.q(60L, 1L, Long.MAX_VALUE, "kotlinx.coroutines.scheduler.keep.alive.sec"));
        f5013f = e.f5007a;
    }
}
