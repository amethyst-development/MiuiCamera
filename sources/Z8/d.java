package Z8;

import A.M2;
import A.N;
import J6.t;
import android.content.Context;
import b9.C1363a;
import d9.C2230b;
import g9.C2639a;
import h9.C2693b;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadPoolExecutor;
import k9.C2841a;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import z6.C3749j;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f10501a;
    public Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f10502c;
    public String d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f10503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public OkHttpClient f10504g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10505h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ScheduledFuture<?> f10506i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SecureRandom f10507j;

    public static void b(d dVar, long j10) {
        C2841a.b("CloudControlManager", "startNext: " + ((j10 / 1000) / 60) + " min");
        c cVar = dVar.f10502c;
        if (cVar == null) {
            C2841a.b("CloudControlManager", "startNext error ,has been released");
            return;
        }
        if (dVar.f10506i != null) {
            C2841a.b("CloudControlManager", "remove last task");
            ScheduledFuture<?> scheduledFuture = dVar.f10506i;
            ThreadPoolExecutor threadPoolExecutor = C2693b.f22387a;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            } else {
                C2841a.c("GlobalThread", "removeCallBacks error,empty future");
            }
        }
        try {
            dVar.f10506i = C2693b.a(cVar, j10);
        } catch (RejectedExecutionException e) {
            C2841a.d("CloudControlManager", C2841a.e(e));
        }
    }

    public static long c(d dVar, int i10) {
        long jA = dVar.a("cloud_config_last_request_time");
        if (jA >= System.currentTimeMillis() || jA < 0) {
            C2841a.b("CloudControlManager", "getNextInterval remove error num");
            C2230b.c(dVar.b, "aivs_cloud_control", "cloud_config_last_request_time");
            return 0L;
        }
        if (jA == 0) {
            return 0L;
        }
        return (((long) (i10 * 60)) * 1000) - (System.currentTimeMillis() - jA);
    }

    public static void d(d dVar) {
        C2230b.b(dVar.b, "aivs_cloud_control", "cloud_config_last_request_time", String.valueOf(System.currentTimeMillis()));
        int iB = dVar.f10501a.b.b("aivs.env", 0);
        HttpUrl.Builder builderNewBuilder = HttpUrl.parse(iB == 0 ? "https://cloudcontrol.ai.xiaomi.com/aivs/v1.0/config" : (iB == 1 || iB == 3) ? "https://cloudcontrol-preview.ai.xiaomi.com/aivs/v1.0/config" : "http://cloudcontrol-staging.ai.xiaomi.com/aivs/v1.0/config").newBuilder();
        builderNewBuilder.addQueryParameter("client_id", dVar.d);
        builderNewBuilder.addQueryParameter("did", dVar.e);
        builderNewBuilder.addQueryParameter("uid", dVar.f10503f);
        C1363a c1363a = null;
        try {
            Response responseExecute = dVar.f10504g.newCall(new Request.Builder().url(builderNewBuilder.build()).get().build()).execute();
            if (responseExecute.isSuccessful()) {
                String strString = responseExecute.body().string();
                C2841a.b("CloudControlManager", "getCloudConfigFromNet body: " + strString);
                t tVar = C2639a.f22223a;
                tVar.getClass();
                t.b(strString, "content");
                try {
                    try {
                        c1363a = (C1363a) tVar.d(tVar.b.k(C1363a.class), tVar.f4022a.e(strString));
                    } catch (IOException e) {
                        throw J6.k.g(e);
                    }
                } catch (C3749j e2) {
                    throw e2;
                }
            } else {
                String string = responseExecute.toString();
                if (responseExecute.body() != null) {
                    string = string + ", body=" + responseExecute.body().string();
                }
                C2841a.d("CloudControlManager", "parse error" + string);
            }
        } catch (Exception e4) {
            C2841a.d("CloudControlManager", C2841a.e(e4));
        }
        if (c1363a == null || dVar.f10502c == null) {
            C2841a.b("CloudControlManager", "applyCloudConfig: aivsCloudConfigBean == null or mUpdateRunnable == null");
            return;
        }
        C2841a.b("CloudControlManager", "applyCloudConfig: aivsCloudConfigBean:" + c1363a);
        C2841a.d("CloudControlManager", "applyCloudConfig: error,illegal version :0");
    }

    public final long a(String str) {
        String strA = C2230b.a(this.b, "aivs_cloud_control", str);
        try {
            if (M2.b(strA)) {
                return 0L;
            }
            return Long.parseLong(strA);
        } catch (NumberFormatException e) {
            StringBuilder sbI = N.i("get key error key:", str, " error:");
            sbI.append(C2841a.e(e));
            C2841a.c("CloudControlManager", sbI.toString());
            return 0L;
        }
    }
}
