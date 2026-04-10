package c4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s<T> extends AbstractC1425b<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final OkHttpClient f11674f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11675c;
    public HashMap d;
    public HashMap e;

    public class a implements Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n f11676a;
        public final /* synthetic */ Object b;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(n nVar, Object obj) {
            this.f11676a = nVar;
            this.b = obj;
        }

        @Override // okhttp3.Callback
        @JacocoForceIgnore
        public final void onFailure(Call call, IOException iOException) {
            Log.e("SimpleNetworkBaseRequest", "scheduleRequest onFailure", iOException);
            n nVar = this.f11676a;
            if (nVar != null) {
                ((AbstractC1425b) nVar).e(0, iOException.getMessage());
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v7, resolved type: c4.b */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // okhttp3.Callback
        @JacocoForceIgnore
        public final void onResponse(Call call, Response response) {
            Object obj = this.b;
            boolean zIsSuccessful = response.isSuccessful();
            n nVar = this.f11676a;
            if (zIsSuccessful) {
                try {
                    s.this.k(obj, response.body().string());
                    if (nVar != null) {
                        ((AbstractC1425b) nVar).d(obj, false);
                    }
                } catch (c e) {
                    if (nVar != null) {
                        ((AbstractC1425b) nVar).e(e.f11660a, e.getMessage());
                    }
                } catch (IOException e2) {
                    if (nVar != null) {
                        ((AbstractC1425b) nVar).e(0, e2.getMessage());
                    }
                }
            } else if (nVar != null) {
                ((AbstractC1425b) nVar).e(1, response.message());
            }
            response.close();
        }
    }

    static {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f11674f = builder.connectTimeout(15L, timeUnit).writeTimeout(15L, timeUnit).readTimeout(15L, timeUnit).build();
    }

    public s(String str) {
        this.f11675c = str;
    }

    public static String j(HashMap map) {
        StringBuilder sb2 = new StringBuilder();
        try {
            for (Map.Entry entry : map.entrySet()) {
                sb2.append(URLEncoder.encode((String) entry.getKey(), "UTF-8"));
                sb2.append('=');
                sb2.append(URLEncoder.encode((String) entry.getValue(), "UTF-8"));
                sb2.append('&');
            }
            return sb2.toString();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Encoding not supported: UTF-8", e);
        }
    }

    @Override // c4.AbstractC1425b
    public final void f(n<T> nVar, @NonNull T t10) {
        String string;
        HashMap map;
        Request.Builder builder = new Request.Builder().get();
        if (this.f11675c == null || (map = this.d) == null || map.isEmpty()) {
            string = this.f11675c;
        } else {
            StringBuilder sb2 = new StringBuilder(this.f11675c);
            if (this.f11675c.indexOf(63) > 0) {
                if (!this.f11675c.endsWith("?") && !this.f11675c.endsWith("&")) {
                    sb2.append("&");
                }
                sb2.append(j(this.d));
                string = sb2.toString();
            } else {
                sb2.append("?");
                sb2.append(j(this.d));
                string = sb2.toString();
            }
        }
        Request.Builder builderUrl = builder.url(string);
        HashMap map2 = this.e;
        if (map2 != null && !map2.isEmpty()) {
            for (Map.Entry entry : this.e.entrySet()) {
                builderUrl.addHeader((String) entry.getKey(), (String) entry.getValue());
            }
        }
        f11674f.newCall(builderUrl.build()).enqueue(new a(nVar, t10));
    }

    public final void i(String str, String str2) {
        if (this.d == null) {
            this.d = new HashMap();
        }
        this.d.put(str, str2);
    }

    public abstract Object k(@Nullable Object obj, String str) throws c;
}
