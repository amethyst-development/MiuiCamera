package vj;

import javax.annotation.Nullable;
import okhttp3.Response;

/* JADX INFO: loaded from: classes8.dex */
public final class u<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Response f29770a;

    @Nullable
    public final T b;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public u(Response response, @Nullable Object obj) {
        this.f29770a = response;
        this.b = obj;
    }

    public final String toString() {
        return this.f29770a.toString();
    }
}
