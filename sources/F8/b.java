package F8;

import android.util.Log;
import java.lang.reflect.Method;
import kotlin.jvm.internal.l;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import vj.j;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Method method;
        String strValue;
        l.f(chain, "chain");
        Request request = chain.request();
        j jVar = (j) request.tag(j.class);
        if (jVar != null && (method = jVar.f29686a) != null) {
            C8.a aVar = (C8.a) method.getDeclaredAnnotation(C8.a.class);
            HttpUrl httpUrlBuild = null;
            if (aVar == null || (strValue = aVar.value()) == null) {
                C8.a aVar2 = (C8.a) method.getDeclaringClass().getDeclaredAnnotation(C8.a.class);
                strValue = aVar2 != null ? aVar2.value() : null;
            }
            if (strValue != null) {
                HttpUrl httpUrlUrl = request.url();
                l.f(httpUrlUrl, "<this>");
                HttpUrl httpUrl = HttpUrl.INSTANCE.parse(strValue);
                if (httpUrl != null) {
                    try {
                        httpUrlBuild = httpUrlUrl.newBuilder().scheme(httpUrl.scheme()).host(httpUrl.host()).port(httpUrl.port()).build();
                    } catch (Exception e) {
                        Log.e("HttpUrl", "construct new HttpUrl failed", e);
                    }
                    httpUrlUrl = httpUrlBuild;
                } else {
                    Log.w("HttpUrl", strValue.concat(" is not a valid url"));
                }
                if (httpUrlUrl == null) {
                    httpUrlUrl = request.url();
                }
                request = request.newBuilder().url(httpUrlUrl).build();
            }
        }
        return chain.proceed(request);
    }
}
