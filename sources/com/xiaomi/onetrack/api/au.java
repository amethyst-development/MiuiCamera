package com.xiaomi.onetrack.api;

import A.P;
import android.os.Process;
import android.text.TextUtils;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.api.bd;
import com.xiaomi.onetrack.f.b;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class au implements ao, bd.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f19854a = "OneTrackSystemImp";
    private static final int b = 102400;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f19855c = 512000;
    private static final int d = 2;
    private final ConcurrentHashMap<String, String> e = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Configuration f19856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private bd f19857g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.xiaomi.onetrack.util.x f19858h;

    public au(Configuration configuration, com.xiaomi.onetrack.util.x xVar) {
        this.f19856f = configuration;
        this.f19858h = xVar;
        bd bdVarA = bd.a();
        this.f19857g = bdVarA;
        bdVarA.a(this);
        com.xiaomi.onetrack.util.j.a(new av(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        try {
            com.xiaomi.onetrack.c.s.a().c(this.f19856f.getAppId());
            if (TextUtils.isEmpty(this.f19856f.getAdEventAppId())) {
                return;
            }
            com.xiaomi.onetrack.c.s.a().c(this.f19856f.getAdEventAppId());
        } catch (Exception e) {
            com.xiaomi.onetrack.util.r.a(f19854a, "trackCachedEvents: " + e.toString());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // com.xiaomi.onetrack.api.ao
    public void a(String str, String str2) {
        boolean zA = a(str2);
        com.xiaomi.onetrack.util.x xVar = this.f19858h;
        if (xVar != null && !xVar.a(str) && !zA) {
            com.xiaomi.onetrack.util.r.a(f19854a, "The privacy policy is not permitted, and the event is not basic or recommend event or custom dau event, skip it.");
            return;
        }
        if (!a(str, str2, zA)) {
            com.xiaomi.onetrack.h.d.b.a(this.f19856f.getAppId(), str, com.xiaomi.onetrack.h.d.a.f20299h, com.xiaomi.onetrack.h.d.a.f20304m, 1);
            c.a(this, this.f19856f, this.f19858h, str, com.xiaomi.onetrack.h.d.a.f20299h, com.xiaomi.onetrack.h.d.a.f20304m);
            return;
        }
        if (com.xiaomi.onetrack.c.j.b()) {
            com.xiaomi.onetrack.c.j.a(this);
        } else if (!al.f19804k.equalsIgnoreCase(str)) {
            com.xiaomi.onetrack.c.j.a(str, str2);
            return;
        }
        if (com.xiaomi.onetrack.util.r.f20519a) {
            StringBuilder sbG = P.g("track name:", str, " data :", str2, " tid");
            sbG.append(Process.myTid());
            com.xiaomi.onetrack.util.r.a(f19854a, sbG.toString());
        }
        String appId = this.f19856f.getAppId();
        if (zA) {
            appId = this.f19856f.getAdEventAppId();
        }
        if (this.f19857g.a(str, str2, appId)) {
            return;
        }
        if (com.xiaomi.onetrack.util.r.f20519a) {
            com.xiaomi.onetrack.util.r.a(f19854a, "track mIOneTrackService is null! SystemImpCacheManager cache data:" + str2);
        }
        if (!al.f19800g.equals(str)) {
            com.xiaomi.onetrack.c.s.a().a(appId, str, str2);
        }
        com.xiaomi.onetrack.h.d.b.a(this.f19856f.getAppId(), str, com.xiaomi.onetrack.h.d.a.f20299h, com.xiaomi.onetrack.h.d.a.f20305n, 1);
    }

    private boolean a(String str, String str2, boolean z4) {
        if (OneTrack.isDisable()) {
            return false;
        }
        boolean z7 = str != null && str.equals("onetrack_bug_report");
        if (!z4 && !z7) {
            if (str2 != null && str2.length() * 2 > b) {
                com.xiaomi.onetrack.util.r.a(f19854a, "Event size exceed limitation!");
                return false;
            }
        } else if (str2 != null && str2.length() > f19855c) {
            com.xiaomi.onetrack.util.r.a(f19854a, "ad Event size exceed limitation!");
            return false;
        }
        return true;
    }

    @Override // com.xiaomi.onetrack.api.ao
    public void a(int i10) {
        this.f19857g.a(i10);
    }

    @Override // com.xiaomi.onetrack.api.ao
    public void a(boolean z4) {
        if (ar.f19847h) {
            com.xiaomi.onetrack.c.j.a(this);
        }
    }

    @Override // com.xiaomi.onetrack.api.bd.a
    public void a() {
        com.xiaomi.onetrack.util.j.a(new aw(this));
    }

    private boolean a(String str) {
        try {
            return new JSONObject(str).optJSONObject(am.b).optBoolean(b.C0284b.f20194D, false);
        } catch (Throwable unused) {
            com.xiaomi.onetrack.util.r.a(f19854a, "");
            return false;
        }
    }
}
