package Cd;

import J6.t;
import W6.n;
import W6.s;
import android.content.Context;
import android.text.TextUtils;
import d9.C2230b;
import java.io.Serializable;
import java.util.concurrent.locks.ReentrantLock;
import k9.C2841a;
import org.apache.poi.ss.usermodel.DateUtil;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1711a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Serializable f1712c;
    public final Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c(Context context, int i10) {
        this.f1712c = -1L;
        this.f1711a = 0;
        this.b = i10;
        this.d = context;
    }

    public synchronized void a() {
        if (this.b > 0 && !TextUtils.isEmpty("aivs_track") && !TextUtils.isEmpty("disk_cache_write_times")) {
            if (((Long) this.f1712c).longValue() < 0) {
                C2841a.c("UpdateTimesController", "addTrackTimes,not init  return");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - ((Long) this.f1712c).longValue();
            if (jCurrentTimeMillis > 0 && jCurrentTimeMillis <= DateUtil.DAY_MILLISECONDS) {
                this.f1711a++;
            } else {
                this.f1712c = Long.valueOf(System.currentTimeMillis());
                this.f1711a = 1;
            }
            s sVarK = new t().k();
            long jLongValue = ((Long) this.f1712c).longValue();
            sVarK.f9809a.getClass();
            sVarK.b.put("start_time", new n(jLongValue));
            sVarK.D(this.f1711a, "times");
            C2230b.b((Context) this.d, "aivs_track", "disk_cache_write_times", sVarK.toString());
            C2841a.b("UpdateTimesController", "disk_cache_write_times addTrackTimes:" + this.f1711a + " in " + ((Long) this.f1712c) + " max " + this.b);
            return;
        }
        C2841a.d("UpdateTimesController", "illegal parameter");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Type inference failed for: r0v1, types: [Cd.b[], java.io.Serializable] */
    public c() {
        this.f1712c = new b[128];
        this.d = new ReentrantLock(true);
    }
}
