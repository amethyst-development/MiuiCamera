package Jg;

import java.util.Arrays;
import java.util.Collection;
import java.util.ServiceConfigurationError;

/* JADX INFO: renamed from: Jg.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0897d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Collection<Eg.D> f4098a;

    static {
        try {
            f4098a = Bg.w.K(Bg.q.x(Arrays.asList(new Fg.b()).iterator()));
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }
}
