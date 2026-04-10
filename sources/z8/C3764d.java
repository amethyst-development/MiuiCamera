package z8;

import A.W;
import N7.a;
import android.util.Log;
import com.google.gson.Gson;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.l;
import okhttp3.Cache;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import vj.f;
import vj.v;
import wj.g;

/* JADX INFO: renamed from: z8.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3764d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadPoolExecutor f30652a;
    public static final LinkedHashSet b;

    /* JADX INFO: renamed from: z8.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f30653a;
        public final Integer b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Integer f30654c;
        public final Map<String, String> d;
        public final C0460a e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final G8.b f30655f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final OkHttpClient.Builder f30656g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final f.a f30657h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final ExecutorService f30658i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final List<Interceptor> f30659j;

        /* JADX INFO: renamed from: z8.d$a$a, reason: collision with other inner class name */
        public static final class C0460a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final File f30660a;

            public C0460a(File file) {
                this.f30660a = file;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C0460a) {
                    return this.f30660a.equals(((C0460a) obj).f30660a);
                }
                return false;
            }

            public final int hashCode() {
                return Long.hashCode(8388608L) + (this.f30660a.hashCode() * 31);
            }

            public final String toString() {
                return "Cache(cacheFile=" + this.f30660a + ", cacheSize=8388608)";
            }
        }

        public a() {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public a(String baseUrl, C0460a c0460a, a.b bVar, yj.a aVar, List list, int i10) {
            c0460a = (i10 & 16) != 0 ? null : c0460a;
            bVar = (i10 & 32) != 0 ? null : bVar;
            aVar = (i10 & 128) != 0 ? null : aVar;
            list = (i10 & 512) != 0 ? null : list;
            l.f(baseUrl, "baseUrl");
            this.f30653a = baseUrl;
            this.b = null;
            this.f30654c = null;
            this.d = null;
            this.e = c0460a;
            this.f30655f = bVar;
            this.f30656g = null;
            this.f30657h = aVar;
            this.f30658i = null;
            this.f30659j = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.a(this.f30653a, aVar.f30653a) && l.a(this.b, aVar.b) && l.a(this.f30654c, aVar.f30654c) && l.a(this.d, aVar.d) && l.a(this.e, aVar.e) && l.a(this.f30655f, aVar.f30655f) && l.a(this.f30656g, aVar.f30656g) && l.a(this.f30657h, aVar.f30657h) && l.a(this.f30658i, aVar.f30658i) && l.a(this.f30659j, aVar.f30659j);
        }

        public final int hashCode() {
            int iHashCode = this.f30653a.hashCode() * 31;
            Integer num = this.b;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.f30654c;
            int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Map<String, String> map = this.d;
            int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
            C0460a c0460a = this.e;
            int iHashCode5 = (iHashCode4 + (c0460a == null ? 0 : c0460a.hashCode())) * 31;
            G8.b bVar = this.f30655f;
            int iHashCode6 = (iHashCode5 + (bVar == null ? 0 : bVar.hashCode())) * 31;
            OkHttpClient.Builder builder = this.f30656g;
            int iHashCode7 = (iHashCode6 + (builder == null ? 0 : builder.hashCode())) * 31;
            f.a aVar = this.f30657h;
            int iHashCode8 = (iHashCode7 + (aVar == null ? 0 : aVar.hashCode())) * 31;
            ExecutorService executorService = this.f30658i;
            int iHashCode9 = (iHashCode8 + (executorService == null ? 0 : executorService.hashCode())) * 31;
            List<Interceptor> list = this.f30659j;
            return iHashCode9 + (list != null ? list.hashCode() : 0);
        }

        public final String toString() {
            return "Options(baseUrl=" + this.f30653a + ", connectTimeout=" + this.b + ", callTimeout=" + this.f30654c + ", headers=" + this.d + ", cache=" + this.e + ", logger=" + this.f30655f + ", client=" + this.f30656g + ", converterFactory=" + this.f30657h + ", callExecutor=" + this.f30658i + ", interceptors=" + this.f30659j + ')';
        }
    }

    /* JADX INFO: renamed from: z8.d$b */
    public static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f30661a = new AtomicInteger();

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable r10) {
            l.f(r10, "r");
            Thread thread = new Thread(r10, "NetServiceThread-" + this.f30661a.getAndIncrement());
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }

    /* JADX INFO: renamed from: z8.d$c */
    public static final class c extends ProxySelector {
        @Override // java.net.ProxySelector
        public final void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
            ProxySelector.getDefault().connectFailed(uri, socketAddress, iOException);
        }

        @Override // java.net.ProxySelector
        public final List<Proxy> select(URI uri) {
            try {
                List<Proxy> listSelect = ProxySelector.getDefault().select(uri);
                l.e(listSelect, "{\n                    ge…ct(uri)\n                }");
                return listSelect;
            } catch (Exception e) {
                Log.e("ApiServiceManager", "select proxy failed\n", e);
                return Bg.l.q(Proxy.NO_PROXY);
            }
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f30652a = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new b());
        b = new LinkedHashSet();
    }

    public static final v a(a aVar) {
        OkHttpClient.Builder builderEventListenerFactory = aVar.f30656g;
        if (builderEventListenerFactory == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            long jIntValue = aVar.b != null ? r3.intValue() : 10L;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            builderEventListenerFactory = builder.connectTimeout(jIntValue, timeUnit).readTimeout(10L, timeUnit).writeTimeout(10L, timeUnit).addInterceptor(new F8.b()).addInterceptor(new F8.a()).eventListenerFactory(new W(23));
        }
        if (aVar.f30654c != null) {
            builderEventListenerFactory.callTimeout(r1.intValue(), TimeUnit.SECONDS);
        }
        Map<String, String> map = aVar.d;
        if (map != null) {
            builderEventListenerFactory.addInterceptor(new F8.c(map));
        }
        a.C0460a c0460a = aVar.e;
        if (c0460a != null) {
            builderEventListenerFactory.cache(new Cache(c0460a.f30660a, 8388608L));
        }
        List<Interceptor> list = aVar.f30659j;
        if (list != null) {
            Iterator<Interceptor> it = list.iterator();
            while (it.hasNext()) {
                builderEventListenerFactory.addInterceptor(it.next());
            }
        }
        HttpLoggingInterceptor.Logger logger = G8.a.f3082a;
        builderEventListenerFactory.proxySelector(new c());
        ExecutorService executorService = f30652a;
        Scheduler schedulerFrom = Schedulers.from(executorService);
        l.e(schedulerFrom, "from(defaultExecutor)");
        A8.a aVar2 = new A8.a(new g(schedulerFrom));
        v.b bVar = new v.b();
        ExecutorService executorService2 = aVar.f30658i;
        if (executorService2 != null) {
            executorService = executorService2;
        }
        Objects.requireNonNull(executorService, "executor == null");
        bVar.f29778f = executorService;
        bVar.e.add(aVar2);
        f.a aVar3 = aVar.f30657h;
        if (aVar3 == null) {
            aVar3 = new xj.a(new Gson());
        }
        bVar.d.add(aVar3);
        bVar.a(aVar.f30653a);
        OkHttpClient okHttpClientBuild = builderEventListenerFactory.build();
        Objects.requireNonNull(okHttpClientBuild, "client == null");
        bVar.b = okHttpClientBuild;
        return bVar.b();
    }
}
