package F8;

import kotlin.jvm.internal.l;
import okhttp3.CacheControl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        l.f(chain, "chain");
        Request request = chain.request();
        CacheControl cacheControl = (CacheControl) request.tag(CacheControl.class);
        if (cacheControl != null) {
            request = request.newBuilder().cacheControl(cacheControl).build();
        }
        return chain.proceed(request);
    }
}
