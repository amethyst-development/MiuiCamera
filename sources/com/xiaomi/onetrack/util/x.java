package com.xiaomi.onetrack.util;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.api.al;

/* JADX INFO: loaded from: classes6.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20556a = "custom_open";
    private static final String b = "custom_close";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f20557c = "exprience_open";
    private static final String d = "exprience_close";
    private static final String e = "PrivacyManager";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f20558l = 900000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private OneTrack.IEventHook f20559f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Configuration f20560g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f20561h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f20562i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f20563j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f20564k = 0;

    public x(Configuration configuration) {
        this.f20560g = configuration;
        this.f20561h = ac.j(t.a(configuration));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private boolean c(String str) {
        return "onetrack_dau".equals(str) || al.f19802i.equals(str);
    }

    private boolean d(String str) {
        OneTrack.IEventHook iEventHook = this.f20559f;
        return iEventHook != null && iEventHook.isCustomDauEvent(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean a(String str) {
        boolean zC;
        if (this.f20560g.isUseCustomPrivacyPolicy()) {
            r.a(e, "use custom privacy policy, the policy is ".concat(this.f20561h ? TtmlNode.TEXT_EMPHASIS_MARK_OPEN : "close"));
            zC = this.f20561h;
        } else {
            zC = c();
            r.a(e, "use system experience plan, the policy is ".concat(zC ? TtmlNode.TEXT_EMPHASIS_MARK_OPEN : "close"));
        }
        if (zC) {
            return zC;
        }
        boolean zC2 = c(str);
        boolean zB = b(str);
        boolean zD = d(str);
        StringBuilder sb2 = new StringBuilder("This event ");
        sb2.append(str);
        sb2.append(zC2 ? " is " : " is not ");
        sb2.append("basic event and ");
        sb2.append(zB ? "is" : "is not");
        sb2.append(" recommend event and ");
        sb2.append(zD ? "is" : "is not");
        sb2.append(" custom dau event");
        r.a(e, sb2.toString());
        return zC2 || zB || zD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean b(String str) {
        OneTrack.IEventHook iEventHook = this.f20559f;
        return iEventHook != null && iEventHook.isRecommendEvent(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private boolean c() {
        if (Math.abs(System.currentTimeMillis() - this.f20564k) > 900000) {
            this.f20564k = System.currentTimeMillis();
            this.f20562i = s.a(com.xiaomi.onetrack.f.a.b());
        }
        return this.f20562i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public boolean b() {
        return this.f20563j;
    }

    public void b(boolean z4) {
        this.f20563j = z4;
    }

    public void a(OneTrack.IEventHook iEventHook) {
        this.f20559f = iEventHook;
    }

    public void a(boolean z4) {
        this.f20561h = z4;
    }

    public String a() {
        if (this.f20560g.isUseCustomPrivacyPolicy()) {
            if (this.f20561h) {
                return f20556a;
            }
            return b;
        }
        if (c()) {
            return f20557c;
        }
        return d;
    }
}
