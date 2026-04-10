package K4;

import A.C0594m2;
import A.P;
import java.util.concurrent.TimeUnit;
import lf.InterfaceC2906a;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4236a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [K4.u.<clinit>():void] */
    public /* synthetic */ j(int i10) {
        this.f4236a = i10;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f4236a) {
            case 0:
                return C0594m2.b("pref_beautify_nevus_wipe_switch", false);
            case 1:
                return C0594m2.b("pref_front_denoise", false);
            case 2:
                return C0594m2.b("pref_retain_ai_scene_key", true);
            default:
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                OkHttpClient.Builder builderConnectTimeout = builder.readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit).connectTimeout(30L, timeUnit);
                HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(new P(2));
                httpLoggingInterceptor.level(HttpLoggingInterceptor.Level.NONE);
                return builderConnectTimeout.addInterceptor(httpLoggingInterceptor).build();
        }
    }
}
