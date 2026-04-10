package c9;

import J6.l;
import W6.s;
import com.xiaomi.ai.android.utils.NetworkUtils;
import g9.C2639a;
import l9.C2895a;

/* JADX INFO: renamed from: c9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C1431a extends fj.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Z8.e f11731c;

    public final C2895a e() {
        W6.a aVarJ;
        C2895a c2895a;
        synchronized (this) {
            try {
                l lVarA = ((s) this.b).A("data");
                lVarA.getClass();
                if (lVarA instanceof W6.a) {
                    aVarJ = (W6.a) ((s) this.b).A("data");
                } else {
                    aVarJ = C2639a.f22223a.j();
                    ((s) this.b).I("data", aVarJ);
                }
                c2895a = new C2895a();
                c2895a.b = this;
                s sVarK = C2639a.f22223a.k();
                c2895a.f23836a = sVarK;
                sVarK.F("type", "client.perf.log.keep-alive");
                c2895a.f23837c = true;
                aVarJ.D(sVarK);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        String strC = NetworkUtils.c(this.f11731c.f10515l);
        c2895a.d("network", strC);
        if ("WIFI".equals(strC)) {
            c2895a.c("network.wifi.signal.level", NetworkUtils.d(this.f11731c.f10515l));
        } else {
            c2895a.d("network.data.carrier.type", NetworkUtils.e(this.f11731c.f10515l));
        }
        return c2895a;
    }
}
