package com.xiaomi.onetrack.util.oaid;

import android.content.Context;
import android.os.SystemClock;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.C;
import com.xiaomi.onetrack.util.oaid.helpers.b;
import com.xiaomi.onetrack.util.oaid.helpers.h;
import com.xiaomi.onetrack.util.p;
import com.xiaomi.onetrack.util.r;
import com.xiaomi.onetrack.util.s;
import com.xiaomi.onetrack.util.y;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20449a = "a";
    private static volatile a b;
    private static long d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile String f20450c = "";
    private final int e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile int f20451f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f20452g = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static a a() {
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        b = new a();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    private boolean d() {
        if (this.f20451f > 3) {
            return true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jAbs = Math.abs(jElapsedRealtime - d);
        if (this.f20451f == 1) {
            if (jAbs < C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
                return true;
            }
        } else if (this.f20451f == 2) {
            if (jAbs < WorkRequest.MIN_BACKOFF_MILLIS) {
                return true;
            }
        } else if (this.f20451f == 3 && jAbs < 60000) {
            return true;
        }
        r.a(f20449a, "get time：" + this.f20451f);
        d = jElapsedRealtime;
        return false;
    }

    public void b() {
        this.f20451f = 0;
    }

    public boolean c() {
        return (this.f20450c == null || this.f20450c.equals("")) ? false : true;
    }

    public void a(boolean z4) {
        this.f20452g = z4;
        r.a(f20449a, "setCloseOaidDependMsaSDK：" + this.f20452g);
    }

    public String a(Context context) {
        String strA;
        synchronized (this.f20450c) {
            try {
                if (y.a()) {
                    if (!r.f20519a) {
                        r.b(f20449a, "getOaid() throw exception : Don't use it on the main thread");
                        return "";
                    }
                    throw new IllegalStateException("Don't use it on the main thread");
                }
                if (this.f20450c != null && !this.f20450c.equals("")) {
                    return this.f20450c;
                }
                if (d()) {
                    r.a(f20449a, "isNotAllowedGetOaid");
                    return this.f20450c;
                }
                if (s.b()) {
                    this.f20450c = p.a(context);
                    this.f20451f++;
                    return this.f20450c;
                }
                if (!this.f20452g && (strA = new h().a(context)) != null && !strA.equals("")) {
                    this.f20450c = strA;
                    this.f20451f++;
                    return strA;
                }
                String strA2 = new b().a(context);
                if (strA2 != null && !strA2.equals("")) {
                    this.f20450c = strA2;
                    this.f20451f++;
                    return strA2;
                }
                this.f20451f++;
                return this.f20450c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
