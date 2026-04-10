package com.xiaomi.onetrack.api;

import A.Q;
import com.xiaomi.onetrack.CrashAnalysis;
import java.util.Arrays;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f19915a;
    final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Map f19916c;
    final /* synthetic */ String d;
    final /* synthetic */ String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f19917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ String f19918g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ long f19919h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ c f19920i;

    public f(c cVar, boolean z4, String str, Map map, String str2, String str3, String str4, String str5, long j10) {
        this.f19920i = cVar;
        this.f19915a = z4;
        this.b = str;
        this.f19916c = map;
        this.d = str2;
        this.e = str3;
        this.f19917f = str4;
        this.f19918g = str5;
        this.f19919h = j10;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.f19920i.i()) {
                return;
            }
            com.xiaomi.onetrack.h.d.b.a(this.f19920i.e.getAppId(), "onetrack_bug_report", com.xiaomi.onetrack.h.d.a.e, "", 1);
            if (this.f19915a && !Arrays.asList("java", CrashAnalysis.ANR_CRASH, CrashAnalysis.NATIVE_CRASH).contains(this.b)) {
                com.xiaomi.onetrack.util.r.c("BaseOneTrackImp", "track custom exception failed, crashType invalid!!!");
                com.xiaomi.onetrack.h.d.b.a(this.f19920i.e.getAppId(), "onetrack_bug_report", com.xiaomi.onetrack.h.d.a.f20297f, com.xiaomi.onetrack.h.d.a.f20305n, 1);
                return;
            }
            JSONObject jSONObjectD = this.f19920i.d((Map<String, Object>) this.f19916c);
            ao aoVarJ = this.f19920i.j();
            String str = this.d;
            String str2 = this.e;
            String str3 = this.b;
            String str4 = this.f19917f;
            String str5 = this.f19918g;
            long j10 = this.f19919h;
            c cVar = this.f19920i;
            aoVarJ.a("onetrack_bug_report", am.a(str, str2, str3, str4, str5, j10, cVar.e, jSONObjectD, cVar.f19911g, this.f19915a));
        } catch (Exception e) {
            Q.h(e, new StringBuilder("trackException error: "), "BaseOneTrackImp");
            if (e instanceof JSONException) {
                com.xiaomi.onetrack.h.d.b.a(this.f19920i.e.getAppId(), "onetrack_bug_report", com.xiaomi.onetrack.h.d.a.f20298g, "", 1);
                ao aoVarJ2 = this.f19920i.j();
                c cVar2 = this.f19920i;
                c.a(aoVarJ2, cVar2.e, cVar2.f19911g, "onetrack_bug_report", com.xiaomi.onetrack.h.d.a.f20298g, "");
            }
        }
    }
}
