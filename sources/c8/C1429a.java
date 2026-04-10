package c8;

import com.google.common.net.HttpHeaders;
import kotlin.jvm.internal.l;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: renamed from: c8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C1429a implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        l.f(chain, "chain");
        Response responseBuild = chain.proceed(chain.request()).newBuilder().header("Cache-Control", "public, max-age=2147483647").removeHeader(HttpHeaders.PRAGMA).build();
        l.e(responseBuild, "response.newBuilder()\n  …ma\")\n            .build()");
        return responseBuild;
    }
}
