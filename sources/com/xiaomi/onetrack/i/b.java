package com.xiaomi.onetrack.i;

import A.C0589l2;
import android.text.TextUtils;
import com.xiaomi.onetrack.util.ac;
import com.xiaomi.onetrack.util.r;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20327a = "TokenChecker";
    private static final int b = 10;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f20328c = 4;
    private static final int d = 1800;
    private static final String e = "nextRequestTime";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f20329f = "failedCount";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f20330g = "invalidCount";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static long f20331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static int f20332i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static int f20333j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static long f20334k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int f20335l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static int f20336m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static volatile b f20337n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private JSONObject f20338o;

    private b() {
        this.f20338o = null;
        try {
            String strC = ac.C();
            if (TextUtils.isEmpty(strC)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strC);
            this.f20338o = jSONObject;
            long jOptLong = jSONObject.optLong(e, 0L);
            f20334k = jOptLong;
            f20331h = jOptLong;
            int iOptInt = this.f20338o.optInt(f20329f, 0);
            f20335l = iOptInt;
            f20332i = iOptInt;
            int iOptInt2 = this.f20338o.optInt(f20330g, 0);
            f20336m = iOptInt2;
            f20333j = iOptInt2;
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static b a() {
        if (f20337n == null) {
            synchronized (b.class) {
                try {
                    if (f20337n == null) {
                        f20337n = new b();
                    }
                } finally {
                }
            }
        }
        return f20337n;
    }

    private void g() {
        try {
            if (this.f20338o == null) {
                this.f20338o = new JSONObject();
            }
            long j10 = f20331h;
            if (j10 == f20334k && f20332i == f20335l && f20333j == f20336m) {
                return;
            }
            this.f20338o.put(e, j10);
            this.f20338o.put(f20329f, f20332i);
            this.f20338o.put(f20330g, f20333j);
            ac.r(this.f20338o.toString());
            f20334k = f20331h;
            f20335l = f20332i;
            f20336m = f20333j;
        } catch (Exception unused) {
        }
    }

    public boolean b() {
        boolean z4 = true;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j10 = f20331h;
            if (jCurrentTimeMillis < j10 && j10 - jCurrentTimeMillis <= 1800000) {
                z4 = false;
                r.b(f20327a, "not allow update,  nextRequestTime：" + f20331h);
                return false;
            }
            return true;
        } catch (Exception e2) {
            r.b(f20327a, "checkAllowUpdate check error：", e2);
            return z4;
        }
    }

    public void c() {
        f20332i++;
        f20331h = (((long) a(f20332i)) * 1000) + System.currentTimeMillis();
        r.a(f20327a, "addFiledCount nextRequestTime：" + f20331h);
        g();
    }

    public void d() {
        if (f20333j >= 2) {
            return;
        }
        f20332i = 0;
        f20331h = 0L;
        g();
    }

    public void e() {
        int i10 = f20333j + 1;
        f20333j = i10;
        if (i10 >= 2) {
            c();
        }
        g();
    }

    public void f() {
        f20332i = 0;
        f20333j = 0;
        f20331h = 0L;
        g();
    }

    public static int a(int i10) {
        int i11;
        int iMin;
        int iNextInt = 0;
        if (i10 <= 0) {
            return 0;
        }
        int iMin2 = d;
        if (i10 >= 5) {
            iMin = 1200;
        } else {
            try {
                iMin = Math.min(d, ((int) Math.pow(4.0d, i10 - 1)) * 10);
            } catch (Exception e2) {
                e = e2;
                i11 = 0;
                iMin = 0;
            }
            try {
                iMin2 = Math.min(d, ((int) Math.pow(4.0d, i10)) * 10);
            } catch (Exception e4) {
                e = e4;
                i11 = 0;
                StringBuilder sbB = C0589l2.b(iNextInt, iMin, "getRetryInterval exception maxIntervalSec：", "_minIntervalSec:", "_randomIntervalSec:");
                sbB.append(i11);
                r.a(f20327a, sbB.toString());
                r.a(f20327a, "getRetryInterval exception：" + e);
                return i11;
            }
        }
        try {
            iNextInt = new Random().nextInt((iMin2 - iMin) + 1) + iMin;
            r.a(f20327a, "getRetryInterval failedCount：" + i10 + " ,randomIntervalSec:" + iNextInt);
            return iNextInt;
        } catch (Exception e7) {
            e = e7;
            i11 = iNextInt;
            iNextInt = iMin2;
            StringBuilder sbB2 = C0589l2.b(iNextInt, iMin, "getRetryInterval exception maxIntervalSec：", "_minIntervalSec:", "_randomIntervalSec:");
            sbB2.append(i11);
            r.a(f20327a, sbB2.toString());
            r.a(f20327a, "getRetryInterval exception：" + e);
            return i11;
        }
    }
}
