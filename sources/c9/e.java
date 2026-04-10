package c9;

import J6.l;
import W6.s;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import d9.C2230b;
import g9.C2639a;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import k9.C2841a;

/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public static volatile e e;
    public Cd.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11745c = 1000;
    public volatile boolean d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, d> f11744a = new HashMap<>();

    public static e b() {
        if (e == null) {
            synchronized (e.class) {
                try {
                    if (e == null) {
                        e = new e();
                    }
                } finally {
                }
            }
        }
        return e;
    }

    public final d a(@NonNull Context context) {
        d dVar;
        s sVar;
        if (!this.d) {
            this.b = new Cd.c(context, this.f11745c);
            C2841a.b("LimitedDiskCacheManager", "initTrackTimes");
            Cd.c cVar = this.b;
            synchronized (cVar) {
                if (cVar.b <= 0 || TextUtils.isEmpty("aivs_track") || TextUtils.isEmpty("disk_cache_write_times")) {
                    C2841a.d("UpdateTimesController", "illegal parameter");
                } else {
                    String strA = C2230b.a((Context) cVar.d, "aivs_track", "disk_cache_write_times");
                    try {
                    } catch (IOException e2) {
                        C2841a.d("UpdateTimesController", Log.getStackTraceString(e2));
                    }
                    if (TextUtils.isEmpty(strA) || (sVar = (s) C2639a.f22223a.l(strA)) == null) {
                        cVar.f1712c = 0L;
                    } else {
                        l lVarT = sVar.t("start_time");
                        l lVarT2 = sVar.t("times");
                        if (lVarT == null || !lVarT.x() || lVarT2 == null || !lVarT2.x()) {
                            C2230b.c((Context) cVar.d, "aivs_track", "disk_cache_write_times");
                            cVar.f1712c = 0L;
                        } else {
                            cVar.f1712c = Long.valueOf(lVarT.i());
                            cVar.f1711a = lVarT2.g();
                        }
                    }
                }
            }
            this.d = true;
        }
        synchronized (e.class) {
            try {
                dVar = this.f11744a.get("aivs_track");
                if (dVar == null) {
                    Cd.c cVar2 = this.b;
                    dVar = new d();
                    dVar.f11743c = new ConcurrentHashMap<>();
                    dVar.f11742a = context;
                    dVar.b = "aivs_track";
                    dVar.d = cVar2;
                    this.f11744a.put("aivs_track", dVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dVar;
    }
}
