package Y8;

import A.M2;
import A.W;
import J6.l;
import J6.t;
import Z8.j;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import d9.C2230b;
import g9.C2639a;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import k9.C2841a;
import org.apache.poi.ss.usermodel.DateUtil;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Z8.e f10291a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10292c;
    public volatile boolean d;

    public final W6.a a(String str) {
        W6.a aVarJ;
        synchronized (j.class) {
            try {
                String strD = d(str);
                aVarJ = null;
                if (!M2.b(strD)) {
                    try {
                        t tVar = C2639a.f22223a;
                        aVarJ = tVar.j();
                        W6.a aVar = (W6.a) tVar.l(strD);
                        if (aVar != null && aVar.b.size() > 0) {
                            Iterator it = aVar.b.iterator();
                            while (it.hasNext()) {
                                aVarJ.b.addAll(((W6.a) C2639a.f22223a.l(((l) it.next()).l())).b);
                            }
                        }
                        C2841a.b("TrackCapability", "readLocal  key:" + str + " ,size = " + aVarJ.b.size());
                    } catch (IOException e) {
                        C2841a.d("TrackCapability", Log.getStackTraceString(e));
                    }
                }
                f(str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aVarJ;
    }

    public final void b(String str, String str2) {
        c9.e eVarB = c9.e.b();
        Context context = this.f10291a.f10515l;
        String strH = W.h(new StringBuilder(), this.b, str);
        boolean z4 = this.f10292c;
        eVarB.getClass();
        if (context == null || TextUtils.isEmpty("aivs_track") || TextUtils.isEmpty(strH)) {
            C2841a.d("LimitedDiskCacheManager", "writeKeyValue ERROR,illegal  parameter!");
            return;
        }
        if (!z4) {
            C2230b.b(context, "aivs_track", strH, str2);
            return;
        }
        c9.d dVarA = eVarB.a(context);
        synchronized (dVarA) {
            try {
                Cd.c cVar = dVarA.d;
                if (((Long) cVar.f1712c).longValue() < 0) {
                    C2841a.c("UpdateTimesController", "isTimeLimit :not init limit");
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis() - ((Long) cVar.f1712c).longValue();
                    if (!(jCurrentTimeMillis > 0 && jCurrentTimeMillis <= DateUtil.DAY_MILLISECONDS) || cVar.f1711a <= cVar.b) {
                        dVarA.f11743c.remove(dVarA.a(strH));
                        dVarA.d.a();
                        C2230b.b(dVarA.f11742a, dVarA.b, strH, str2);
                    }
                }
                System.currentTimeMillis();
                dVarA.f11743c.put(dVarA.a(strH), Ec.a.c(str2));
                System.currentTimeMillis();
                Context context2 = dVarA.f11742a;
                String str3 = dVarA.b;
                if (C2230b.a(context2, str3, strH) != null) {
                    C2230b.c(context2, str3, strH);
                    dVarA.d.a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean c(String str, String str2, W6.a aVar) {
        W6.a aVarJ;
        long jLongValue;
        synchronized (j.class) {
            try {
                if (M2.b(str)) {
                    C2841a.b("TrackCapability", "saveTrackData :empty key");
                    return false;
                }
                if (M2.b(str2) && (aVar == null || aVar.b.size() == 0)) {
                    C2841a.b("TrackCapability", "saveTrackData :empty");
                    return false;
                }
                String strD = d(str);
                if (M2.b(strD)) {
                    aVarJ = null;
                } else {
                    try {
                        aVarJ = (W6.a) C2639a.f22223a.l(strD);
                    } catch (IOException e) {
                        f(str);
                        C2841a.d("TrackCapability", Log.getStackTraceString(e));
                        aVarJ = null;
                    }
                }
                if (aVarJ == null) {
                    aVarJ = C2639a.f22223a.j();
                }
                if (!M2.b(str2)) {
                    aVarJ.E(str2);
                }
                if (aVar != null && aVar.b.size() > 0) {
                    aVarJ.b.addAll(aVar.b);
                }
                Object obj = ((HashMap) this.f10291a.b.f5872a).get("track.max_local_track_length");
                if (obj == null) {
                    jLongValue = 0;
                } else {
                    try {
                        jLongValue = ((Long) obj).longValue();
                    } catch (ClassCastException unused) {
                        jLongValue = 0;
                    }
                }
                System.currentTimeMillis();
                long length = aVarJ.b.size() > 0 ? aVarJ.toString().getBytes().length : 0L;
                System.currentTimeMillis();
                if (length > jLongValue) {
                    C2841a.c("TrackCapability", str.concat(",save error: cache full !!! "));
                    return false;
                }
                b(str, aVarJ.toString());
                aVarJ.toString();
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String d(String str) {
        c9.e eVarB = c9.e.b();
        Context context = this.f10291a.f10515l;
        String strH = W.h(new StringBuilder(), this.b, str);
        boolean z4 = this.f10292c;
        eVarB.getClass();
        if (context == null || TextUtils.isEmpty("aivs_track") || TextUtils.isEmpty(strH)) {
            C2841a.d("LimitedDiskCacheManager", "readKeyValue ERROR,illegal  parameter!");
            return null;
        }
        if (!z4) {
            return context.getSharedPreferences("aivs_track", 0).getString(strH, null);
        }
        c9.d dVarA = eVarB.a(context);
        synchronized (dVarA) {
            System.currentTimeMillis();
            String strB = Ec.a.b(dVarA.f11743c.get(dVarA.a(strH)));
            System.currentTimeMillis();
            if (!M2.b(strB)) {
                return strB;
            }
            return C2230b.a(dVarA.f11742a, dVarA.b, strH);
        }
    }

    public abstract boolean e(String str);

    public final void f(String str) {
        c9.e eVarB = c9.e.b();
        Context context = this.f10291a.f10515l;
        String strH = W.h(new StringBuilder(), this.b, str);
        boolean z4 = this.f10292c;
        eVarB.getClass();
        if (context == null || TextUtils.isEmpty("aivs_track") || TextUtils.isEmpty(strH)) {
            C2841a.d("LimitedDiskCacheManager", "removeKeyValue ERROR,illegal  parameter!");
            return;
        }
        if (!z4) {
            C2230b.c(context, "aivs_track", strH);
            return;
        }
        c9.d dVarA = eVarB.a(context);
        synchronized (dVarA) {
            Context context2 = dVarA.f11742a;
            String str2 = dVarA.b;
            if (C2230b.a(context2, str2, strH) != null) {
                C2230b.c(context2, str2, strH);
                dVarA.d.a();
            }
            if (dVarA.f11743c.get(dVarA.a(strH)) != null) {
                dVarA.f11743c.remove(dVarA.a(strH));
            }
        }
    }
}
