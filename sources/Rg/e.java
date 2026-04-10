package Rg;

import kotlin.jvm.internal.D;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e {

    public static final class a extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f8285a = new a();
    }

    public static final class b extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f8286a = new b();
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public final String toString() {
        String simpleName = D.f23411a.b(getClass()).getSimpleName();
        l.c(simpleName);
        return simpleName;
    }
}
