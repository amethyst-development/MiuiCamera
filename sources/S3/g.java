package S3;

import androidx.annotation.NonNull;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements f {
    public static g d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8384a;
    public final ConcurrentHashMap<Class<? extends S3.a>, S3.a> b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap<Class<? extends S3.a>, S3.a> f8385c = new ConcurrentHashMap<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f8386a = new g();
    }

    public final <P extends S3.a> void a(Class<P> cls, @NonNull P p10) {
        this.b.put(cls, p10);
    }

    public final <P extends S3.a> void b(Class<P> cls, P p10) {
        if (c(cls) == p10) {
            this.b.remove(cls);
        }
    }

    public final <P extends S3.a> P c(Class<P> cls) {
        ConcurrentHashMap<Class<? extends S3.a>, S3.a> concurrentHashMap = this.f8385c;
        return concurrentHashMap.get(cls) != null ? (P) concurrentHashMap.get(cls) : (P) this.b.get(cls);
    }

    public final <P extends S3.a> Optional<P> d(Class<P> cls) {
        return Optional.ofNullable(c(cls));
    }
}
