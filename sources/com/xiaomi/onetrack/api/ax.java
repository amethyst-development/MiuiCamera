package com.xiaomi.onetrack.api;

import A.P;
import android.os.Process;
import android.text.TextUtils;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.api.bd;
import com.xiaomi.onetrack.f.b;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class ax implements ao, bd.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f19861a = "PubSubSystemImp";
    private static final int b = 102400;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f19862c = 512000;
    private static final int d = 2;
    private Configuration e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private bd f19863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.xiaomi.onetrack.util.x f19864g;

    public ax(Configuration configuration, com.xiaomi.onetrack.util.x xVar) {
        this.e = configuration;
        this.f19864g = xVar;
        bd bdVarA = bd.a();
        this.f19863f = bdVarA;
        bdVarA.a(this);
        com.xiaomi.onetrack.util.j.a(new ay(this, configuration));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        try {
            com.xiaomi.onetrack.c.s.a().b(this.e.getProjectId(), com.xiaomi.onetrack.b.o.a().d(this.e.getAppId()), this.e.getPrivateKeyId(), this.e.getAppId());
            if (TextUtils.isEmpty(this.e.getAdEventAppId())) {
                return;
            }
            com.xiaomi.onetrack.c.s.a().b(this.e.getProjectId(), com.xiaomi.onetrack.b.o.a().d(this.e.getAdEventAppId()), this.e.getPrivateKeyId(), this.e.getAdEventAppId());
        } catch (Exception e) {
            com.xiaomi.onetrack.util.r.a(f19861a, "trackCachedEvents: " + e.toString());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // com.xiaomi.onetrack.api.ao
    public void a(String str, String str2) {
        boolean zA = a(str2);
        com.xiaomi.onetrack.util.x xVar = this.f19864g;
        if (xVar != null && !xVar.a(str) && !zA) {
            com.xiaomi.onetrack.util.r.a(f19861a, "The privacy policy is not permitted, and the event is not basic or recommend event or custom dau event, skip it.");
            return;
        }
        if (!a(str, str2, zA)) {
            com.xiaomi.onetrack.h.d.b.a(this.e.getAppId(), str, com.xiaomi.onetrack.h.d.a.f20299h, com.xiaomi.onetrack.h.d.a.f20304m, 1);
            c.a(this, this.e, this.f19864g, str, com.xiaomi.onetrack.h.d.a.f20299h, com.xiaomi.onetrack.h.d.a.f20304m);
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
            com.xiaomi.onetrack.util.r.a(f19861a, sbG.toString());
        }
        String appId = this.e.getAppId();
        if (zA) {
            appId = this.e.getAdEventAppId();
        }
        String strD = com.xiaomi.onetrack.b.o.a().d(appId);
        String strA = com.xiaomi.onetrack.util.a.a();
        if (this.f19863f.a(this.e.getProjectId(), strD, this.e.getPrivateKeyId(), appId, str, str2, strA)) {
            return;
        }
        if (com.xiaomi.onetrack.util.r.f20519a) {
            com.xiaomi.onetrack.util.r.a(f19861a, "track mIOneTrackService is null! SystemImpCacheManager cache data:" + str2);
        }
        if (!al.f19800g.equals(str)) {
            com.xiaomi.onetrack.c.s.a().a(appId, str, str2, strA);
        }
        com.xiaomi.onetrack.h.d.b.a(this.e.getAppId(), str, com.xiaomi.onetrack.h.d.a.f20299h, com.xiaomi.onetrack.h.d.a.f20305n, 1);
    }

    private boolean a(String str, String str2, boolean z4) {
        if (OneTrack.isDisable()) {
            com.xiaomi.onetrack.util.r.a(f19861a, "isDisable");
            return false;
        }
        Configuration configuration = this.e;
        if (configuration != null && !TextUtils.isEmpty(configuration.getProjectId()) && !TextUtils.isEmpty(this.e.getPrivateKeyId())) {
            if (str != null && str.equals("onetrack_bug_report")) {
                return true;
            }
            if (z4) {
                if (str2 != null && str2.length() > f19862c) {
                    com.xiaomi.onetrack.util.r.a(f19861a, "ad Event size exceed limitation!");
                    return false;
                }
            } else if (str2 != null && str2.length() * 2 > b) {
                com.xiaomi.onetrack.util.r.a(f19861a, "Event size exceed limitation!");
                return false;
            }
            return true;
        }
        com.xiaomi.onetrack.util.r.a(f19861a, "projectId or pKeyId is empty, so return");
        return false;
    }

    @Override // com.xiaomi.onetrack.api.ao
    public void a(int i10) {
        this.f19863f.a(i10);
    }

    @Override // com.xiaomi.onetrack.api.ao
    public void a(boolean z4) {
        if (ar.f19847h) {
            return;
        }
        com.xiaomi.onetrack.c.j.a(this);
    }

    @Override // com.xiaomi.onetrack.api.bd.a
    public void a() {
        com.xiaomi.onetrack.util.j.a(new az(this));
    }

    private boolean a(String str) {
        try {
            return new JSONObject(str).optJSONObject(am.b).optBoolean(b.C0284b.f20194D, false);
        } catch (Throwable unused) {
            com.xiaomi.onetrack.util.r.a(f19861a, "");
            return false;
        }
    }
}
