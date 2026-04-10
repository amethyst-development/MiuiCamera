package a9;

import J6.l;
import J6.t;
import W6.s;
import Y8.g;
import Y8.h;
import Z8.e;
import android.text.TextUtils;
import android.util.Log;
import com.xiaomi.ai.android.utils.NetworkUtils;
import f9.E3;
import g9.C2639a;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import k9.C2841a;
import m9.C2969c;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends h {
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final OkHttpClient f10822f;

    public class a implements Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f10823a;

        public a(String str) {
            this.f10823a = str;
        }

        @Override // okhttp3.Callback
        public final void onFailure(Call call, IOException iOException) {
            C2841a.d("TrackCapabilityImpl", "onEventTrack: onFailure");
            if (iOException != null) {
                C2841a.d("TrackCapabilityImpl", Log.getStackTraceString(iOException));
            }
            c cVar = c.this;
            if (cVar.c("track_failed_info", this.f10823a, null)) {
                cVar.d = true;
            }
        }

        @Override // okhttp3.Callback
        public final void onResponse(Call call, Response response) {
            if (response == null || !response.isSuccessful()) {
                C2841a.d("TrackCapabilityImpl", "onEventTrack: onResponse " + response + ", " + this.f10823a);
                c cVar = c.this;
                if (cVar.c("track_failed_info", this.f10823a, null)) {
                    cVar.d = true;
                }
            } else {
                C2841a.b("TrackCapabilityImpl", "onEventTrack: success");
                if (NetworkUtils.b(c.this.f10291a.f10515l) == E3.f22128c) {
                    c cVar2 = c.this;
                    g gVar = (g) cVar2.f10291a.a(g.class);
                    if (gVar == null) {
                        C2841a.d("TrackCapabilityImpl", "addTrackTimes: StorageCapability not register");
                    } else {
                        String str = new SimpleDateFormat("yyyyMMdd", Locale.US).format(Long.valueOf(System.currentTimeMillis()));
                        cVar2.e++;
                        s sVarK = new t().k();
                        sVarK.D(cVar2.e, str);
                        gVar.c("track_times", sVarK.toString());
                    }
                }
                if (c.this.d) {
                    c.this.f10291a.f10518o.c();
                }
            }
            if (response != null) {
                try {
                    response.close();
                } catch (Exception e) {
                    C2841a.d("TrackCapabilityImpl", Log.getStackTraceString(e));
                }
            }
        }
    }

    public c(e eVar) {
        s sVar;
        this.f10292c = false;
        this.d = false;
        this.f10291a = eVar;
        int iB = eVar.b.b("aivs.env", 0);
        this.b = iB == 2 ? "staging" : iB == 1 ? "preview" : "production";
        this.f10292c = eVar.b.a("LimitedDiskCache.enable", false);
        this.f10822f = new OkHttpClient.Builder().addInterceptor(new C2969c()).connectTimeout(eVar.b.b("connection.connect_timeout", 0), TimeUnit.SECONDS).build();
        g gVar = (g) eVar.a(g.class);
        if (gVar == null) {
            C2841a.d("TrackCapabilityImpl", "loadTrackTimes: StorageCapability not register");
            return;
        }
        String str = new SimpleDateFormat("yyyyMMdd", Locale.US).format(Long.valueOf(System.currentTimeMillis()));
        String strA = gVar.a("track_times");
        try {
            if (!TextUtils.isEmpty(strA) && (sVar = (s) C2639a.f22223a.l(strA)) != null) {
                l lVarA = sVar.A(str);
                if (lVarA != null && lVarA.x()) {
                    this.e = lVarA.g();
                    return;
                }
                gVar.b("track_times");
            }
        } catch (IOException e) {
            C2841a.d("TrackCapabilityImpl", Log.getStackTraceString(e));
        }
        this.e = 0;
    }

    @Override // Y8.h
    public final boolean e(String str) {
        e eVar = this.f10291a;
        if (NetworkUtils.b(eVar.f10515l) == E3.f22128c && this.e > eVar.b.b("track.max_track_times", 0)) {
            C2841a.b("TrackCapabilityImpl", "onEventTrack: reach max track time " + eVar.b.b("track.max_track_times", 0) + " in 4g");
            return false;
        }
        if (NetworkUtils.a(eVar.f10515l)) {
            RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), str);
            Request.Builder builder = new Request.Builder();
            int iB = eVar.b.b("aivs.env", 0);
            this.f10822f.newCall(builder.url(iB == 0 ? "https://tracker.ai.xiaomi.com/track/perf/v2" : (iB == 1 || iB == 3) ? "https://tracker-preview.ai.xiaomi.com/track/perf/v2" : "http://tracker-staging.ai.srv/track/perf/v2").post(requestBodyCreate).build()).enqueue(new a(str));
        } else {
            C2841a.d("TrackCapabilityImpl", "onEventTrack:network is not available");
            if (c("track_failed_info", str, null)) {
                this.d = true;
            }
        }
        return true;
    }
}
