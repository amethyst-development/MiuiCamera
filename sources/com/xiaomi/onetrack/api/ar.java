package com.xiaomi.onetrack.api;

import android.content.Context;
import com.xiaomi.onetrack.Configuration;

/* JADX INFO: loaded from: classes6.dex */
public class ar extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile boolean f19847h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f19848i = "OneTrackImp";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ao f19849j;

    public ar(Context context, Configuration configuration) {
        super(context, configuration);
    }

    private boolean m() {
        if (com.xiaomi.onetrack.util.r.f20519a) {
            com.xiaomi.onetrack.util.r.a(f19848i, "enable:" + l() + " isSupportPBSystem: " + n());
        }
        return l() && n();
    }

    private static boolean n() {
        try {
            int i10 = com.xiaomi.onetrack.f.a.b().getPackageManager().getPackageInfo(bd.f19873a, 0).versionCode;
            if (i10 >= 2024040800) {
                return true;
            }
            com.xiaomi.onetrack.util.r.a(f19848i, "system analytics version: " + i10);
        } catch (Throwable th2) {
            com.xiaomi.onetrack.util.r.b(f19848i, "isSupportEmptyEvent error:" + th2.getMessage());
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.xiaomi.onetrack.api.c
    public void a(Context context) {
        if (com.xiaomi.onetrack.util.s.b(null)) {
            f19847h = true;
            if (com.xiaomi.onetrack.util.s.b() && k() && b()) {
                this.f19908a = new au(this.e, this.f19911g);
            } else {
                this.f19908a = new as(context, this.e, this.f19911g);
            }
            ah.a().a(this.f19908a);
            return;
        }
        f19847h = false;
        if (com.xiaomi.onetrack.util.s.b() && m() && b()) {
            this.f19849j = new ax(this.e, this.f19911g);
        } else {
            this.f19849j = new ba(this.e, this.f19911g);
        }
        ah.a().a(this.f19849j);
    }

    @Override // com.xiaomi.onetrack.api.c
    public ao j() {
        if (f19847h) {
            if (this.f19908a == null) {
                a(this.f19909c);
            }
            com.xiaomi.onetrack.util.r.a(f19848i, "getTrackImp mIOneTrack" + this.f19908a);
            return this.f19908a;
        }
        if (this.f19849j == null) {
            a(this.f19909c);
        }
        com.xiaomi.onetrack.util.r.a(f19848i, "getTrackImp mIPubSubTrack" + this.f19849j);
        return this.f19849j;
    }

    @Override // com.xiaomi.onetrack.api.c
    public boolean a() {
        return f19847h ? com.xiaomi.onetrack.util.s.b() && k() && b() : com.xiaomi.onetrack.util.s.b() && m() && b();
    }

    public static void a(String str, String str2) {
        boolean zB = com.xiaomi.onetrack.util.s.b(str2);
        if (f19847h != zB) {
            f19847h = zB;
            com.xiaomi.onetrack.util.r.a(f19848i, "channel changed to ".concat(f19847h ? "OneTrack" : "PubSub"));
        }
        com.xiaomi.onetrack.c.z.a().a(str, zB);
    }
}
