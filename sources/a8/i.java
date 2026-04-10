package a8;

import androidx.annotation.RestrictTo;
import d8.InterfaceC2228a;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2228a f10790a;
    public final ThreadPoolExecutor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c8.c f10791c;
    public final ConcurrentHashMap<c8.d, Future<String>> d;

    public i(InterfaceC2228a api, ThreadPoolExecutor sourceExecutor, c8.c cacheManager) {
        l.f(api, "api");
        l.f(sourceExecutor, "sourceExecutor");
        l.f(cacheManager, "cacheManager");
        this.f10790a = api;
        this.b = sourceExecutor;
        this.f10791c = cacheManager;
        this.d = new ConcurrentHashMap<>();
    }

    public final void a(c8.d dVar) {
        ConcurrentHashMap<c8.d, Future<String>> concurrentHashMap = this.d;
        if (concurrentHashMap.get(dVar) == null) {
            Future<String> futureSubmit = this.b.submit(new h(this.f10790a, dVar, this.f10791c));
            l.e(futureSubmit, "sourceExecutor.submit(\n …cheManager)\n            )");
            concurrentHashMap.put(dVar, futureSubmit);
        }
    }
}
