package a8;

import We.n;
import android.content.Context;
import b8.EnumC1361a;
import com.google.gson.Gson;
import d8.InterfaceC2228a;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import okhttp3.Cache;
import okhttp3.OkHttpClient;
import vj.v;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c8.c f10778a;
    public final InterfaceC2228a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f10779c;

    public static final class a implements b8.c {
        public a() {
        }

        @Override // b8.c
        public final void a(EnumC1361a enumC1361a) {
            if (enumC1361a == EnumC1361a.b) {
                ConcurrentHashMap<c8.d, Future<String>> concurrentHashMap = ((i) e.this.f10779c.getValue()).d;
                for (Future<String> future : concurrentHashMap.values()) {
                    if (!future.isDone()) {
                        future.cancel(true);
                    }
                }
                concurrentHashMap.clear();
            }
        }
    }

    public static final class b extends Lambda implements InterfaceC2906a<i> {
        public b() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final i invoke() {
            e eVar = e.this;
            InterfaceC2228a api = eVar.b;
            l.e(api, "api");
            return new i(api, C1167b.f10772a, eVar.f10778a);
        }
    }

    public e(Context context, b8.d dVar, c8.c cacheManager) {
        l.f(cacheManager, "cacheManager");
        this.f10778a = cacheManager;
        OkHttpClient okHttpClientBuild = new OkHttpClient.Builder().cache((Cache) cacheManager.f11727c.getValue()).addInterceptor(cacheManager.d).build();
        v.b bVar = new v.b();
        Objects.requireNonNull(okHttpClientBuild, "client == null");
        bVar.b = okHttpClientBuild;
        bVar.d.add(new xj.a(new Gson()));
        bVar.a("https://cnbj1.fds.api.xiaomi.com");
        this.b = (InterfaceC2228a) bVar.b().b(InterfaceC2228a.class);
        this.f10779c = Ag.a.w(new b());
        dVar.f11461a.add(new a());
    }

    public final d a(String jsonUrl) {
        l.f(jsonUrl, "jsonUrl");
        return new d((i) this.f10779c.getValue(), jsonUrl);
    }
}
