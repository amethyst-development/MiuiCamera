package tc;

import P9.B;
import android.os.Handler;
import android.os.Looper;
import com.google.gson.Gson;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import w7.C3594c;

/* JADX INFO: renamed from: tc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3378a {
    public static final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static OkHttpClient f28534c;
    public static C3378a d;
    public static final Gson e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f28535a;

    static {
        b = C3594c.f29867m ? B.g(-1898253120, "\uf4a8\uf4b4\uf4b4\uf4b0\uf4b3\uf4fa\uf4ef\uf4ef\uf4a1\uf4b6\uf4a1\uf4b4\uf4a1\uf4b2\uf4ed\uf4a1\uf4a9\uf4ee\uf4a5\uf4ae\uf4a7\uf4a9\uf4ae\uf4a5\uf4ee\uf4a9\uf4ae\uf4b4\uf4ac\uf4ee\uf4ad\uf4a9\uf4ee\uf4a3\uf4af\uf4ad\uf4ef\uf4b0\uf4b2\uf4a5\uf4b6\uf4a9\uf4a5\uf4b7\uf4ef\uf4a9\uf4ad\uf4a1\uf4a7\uf4a5\uf490\uf4b2\uf4a5\uf4b6\uf4a9\uf4a5\uf4b7") : B.g(-1898253120, "\uf4a8\uf4b4\uf4b4\uf4b0\uf4b3\uf4fa\uf4ef\uf4ef\uf4a1\uf4b6\uf4a1\uf4b4\uf4a1\uf4b2\uf4ed\uf4a1\uf4a9\uf4ee\uf4a5\uf4ae\uf4a7\uf4a9\uf4ae\uf4a5\uf4ee\uf4ad\uf4a9\uf4ee\uf4a3\uf4af\uf4ad\uf4ef\uf4b0\uf4b2\uf4a5\uf4b6\uf4a9\uf4a5\uf4b7\uf4ef\uf4a9\uf4ad\uf4a1\uf4a7\uf4a5\uf490\uf4b2\uf4a5\uf4b6\uf4a9\uf4a5\uf4b7");
        e = new Gson();
    }

    public C3378a() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f28534c = builder.connectTimeout(60L, timeUnit).readTimeout(60L, timeUnit).writeTimeout(60L, timeUnit).build();
        this.f28535a = new Handler(Looper.getMainLooper());
    }
}
