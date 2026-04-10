package com.xiaomi.onetrack.api;

import A.N;
import A.Q;
import A.S;
import android.text.TextUtils;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.f.b;
import com.xiaomi.onetrack.util.DeviceUtil;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class ba implements ao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f19868a = "PubSubTrackLocalImp";
    private static final int b = 102400;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f19869c = 512000;
    private static final int d = 2;
    private Configuration e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.xiaomi.onetrack.util.x f19870f;

    public ba(Configuration configuration, com.xiaomi.onetrack.util.x xVar) {
        this.e = configuration;
        this.f19870f = xVar;
        com.xiaomi.onetrack.util.j.a(new bb(this, configuration));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private boolean b(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2) {
        String strA = "";
        try {
            JSONObject jSONObjectA = com.xiaomi.onetrack.b.h.a().a(str, str2);
            String strA2 = com.xiaomi.onetrack.b.m.a(jSONObjectA, str2, com.xiaomi.onetrack.b.a.f19960f, "");
            String strOptString = jSONObject2 == null ? "" : jSONObject2.optString(al.f19792ae);
            com.xiaomi.onetrack.util.r.a(f19868a, "tip: " + strOptString + ", needIds: " + strA2);
            if (c(strOptString, strA2)) {
                if (com.xiaomi.onetrack.b.m.a(jSONObjectA, str2, com.xiaomi.onetrack.b.a.f19958a, false)) {
                    com.xiaomi.onetrack.util.r.a(f19868a, " This event disabled tracking data , skip it.");
                    com.xiaomi.onetrack.h.d.b.a(this.e.getAppId(), str2, com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20304m, 1);
                    c.a(this, this.e, this.f19870f, str2, com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20304m);
                    return false;
                }
                if (!b(jSONObjectA, str, str2)) {
                    com.xiaomi.onetrack.util.r.a(f19868a, " This event should not upload by sampling , skip it.");
                    com.xiaomi.onetrack.h.d.b.a(this.e.getAppId(), str2, com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20305n, 1);
                    c.a(this, this.e, this.f19870f, str2, com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20305n);
                    return false;
                }
                strA = com.xiaomi.onetrack.b.m.a(jSONObjectA, str2, com.xiaomi.onetrack.b.a.f19961g, "");
            }
            String strB = com.xiaomi.onetrack.b.h.a().b(str);
            com.xiaomi.onetrack.util.r.a(f19868a, "bannedParamsForApp: " + strB + ", bannedParamsForEvent: " + strA);
            Set<String> setA = com.xiaomi.onetrack.util.ab.a(strB, strA, com.xiaomi.onetrack.util.ab.b);
            a(jSONObject, setA);
            a(jSONObject2, setA);
            return true;
        } catch (Exception e) {
            S.m(e, new StringBuilder("oldEventOrNeedIdByCloudControl error："), f19868a);
            return true;
        }
    }

    private boolean c(String str, String str2) {
        List<String> listA;
        if (TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String[] strArrSplit = str.split(com.xiaomi.onetrack.util.ab.f20373a);
            if (strArrSplit != null && strArrSplit.length >= 5 && (listA = com.xiaomi.onetrack.util.ab.a(str2, com.xiaomi.onetrack.util.ab.b)) != null) {
                if (listA.contains(strArrSplit[4])) {
                    return true;
                }
            }
        } catch (Exception e) {
            Q.h(e, new StringBuilder("isMatchId error："), f19868a);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.xiaomi.onetrack.api.ao
    public void a(String str, String str2) {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = null;
        try {
            jSONObject = new JSONObject(str2);
            try {
                jSONObjectOptJSONObject = jSONObject.optJSONObject(am.b);
                try {
                    jSONObjectOptJSONObject2 = jSONObject.optJSONObject(am.f19820a);
                } catch (JSONException e) {
                    e = e;
                    com.xiaomi.onetrack.util.r.a(f19868a, " data JSONException e:" + e.getMessage());
                }
            } catch (JSONException e2) {
                e = e2;
                jSONObjectOptJSONObject = null;
            }
        } catch (JSONException e4) {
            e = e4;
            jSONObject = null;
            jSONObjectOptJSONObject = null;
        }
        JSONObject jSONObject2 = jSONObjectOptJSONObject2;
        JSONObject jSONObject3 = jSONObject;
        JSONObject jSONObject4 = jSONObjectOptJSONObject;
        boolean zA = a(jSONObject4);
        com.xiaomi.onetrack.util.x xVar = this.f19870f;
        if (xVar != null && !xVar.a(str) && !zA) {
            com.xiaomi.onetrack.util.r.a(f19868a, "The privacy policy is not permitted, and the event is not basic or recommend event or custom dau event, skip it.");
            return;
        }
        if (!a(str, str2, zA)) {
            com.xiaomi.onetrack.h.d.b.a(this.e.getAppId(), str, com.xiaomi.onetrack.h.d.a.f20299h, com.xiaomi.onetrack.h.d.a.f20304m, 1);
            c.a(this, this.e, this.f19870f, str, com.xiaomi.onetrack.h.d.a.f20299h, com.xiaomi.onetrack.h.d.a.f20304m);
            return;
        }
        if (!com.xiaomi.onetrack.c.j.b()) {
            com.xiaomi.onetrack.util.r.a(f19868a, "track network is unaccessable, cta");
            com.xiaomi.onetrack.c.j.a(str, str2);
            return;
        }
        com.xiaomi.onetrack.c.j.a(this);
        if (com.xiaomi.onetrack.util.r.f20519a && !str.equalsIgnoreCase("onetrack_bug_report")) {
            com.xiaomi.onetrack.util.r.a(f19868a, "track data:" + str2);
        }
        if (zA) {
            com.xiaomi.onetrack.b.a.a().b(this.e.getAdEventAppId());
        }
        com.xiaomi.onetrack.b.a.a().b(this.e.getAppId());
        a(str, jSONObject3, jSONObject4, jSONObject2, zA);
    }

    @Override // com.xiaomi.onetrack.api.ao
    public void a(int i10) {
        if (i10 == 2) {
            com.xiaomi.onetrack.c.a.a(new bc(this));
        }
    }

    @Override // com.xiaomi.onetrack.api.ao
    public void a(boolean z4) {
        if (ar.f19847h) {
            return;
        }
        com.xiaomi.onetrack.c.j.a(this);
    }

    public boolean a(String str, String str2, boolean z4) {
        if (!OneTrack.isDisable() && !OneTrack.isUseSystemNetTrafficOnly()) {
            Configuration configuration = this.e;
            if (configuration != null && !TextUtils.isEmpty(configuration.getProjectId()) && !TextUtils.isEmpty(this.e.getPrivateKeyId())) {
                if (str != null && str.equals("onetrack_bug_report")) {
                    return true;
                }
                if (z4) {
                    if (str2 != null && str2.length() > f19869c) {
                        com.xiaomi.onetrack.util.r.a(f19868a, "ad Event size exceed limitation!");
                        return false;
                    }
                } else if (str2 != null && str2.length() * 2 > b) {
                    com.xiaomi.onetrack.util.r.a(f19868a, "Event size exceed limitation!");
                    return false;
                }
                return true;
            }
            com.xiaomi.onetrack.util.r.a(f19868a, "projectId or pKeyId is empty, so return");
            return false;
        }
        com.xiaomi.onetrack.util.r.a(f19868a, "Tracking data is disabled or onetrack use system net traffic only, skip it.");
        return false;
    }

    private boolean b(String str, String str2) {
        List<String> listA;
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            try {
                String[] strArrSplit = str.split(com.xiaomi.onetrack.util.ab.f20373a);
                if (strArrSplit != null && strArrSplit.length >= 5 && (listA = com.xiaomi.onetrack.util.ab.a(str2, com.xiaomi.onetrack.util.ab.b)) != null) {
                    if (listA.contains(strArrSplit[4])) {
                        return true;
                    }
                }
            } catch (Exception e) {
                Q.h(e, new StringBuilder("isMatchId error："), f19868a);
            }
        }
        return false;
    }

    private void a(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, boolean z4) {
        String appId = this.e.getAppId();
        if (z4) {
            appId = this.e.getAdEventAppId();
        }
        String str2 = appId;
        if (a(str2, str, jSONObject2, jSONObject3)) {
            String projectId = this.e.getProjectId();
            String strD = com.xiaomi.onetrack.b.o.a().d(str2);
            Map<String, String> mapB = com.xiaomi.onetrack.util.a.b();
            if (z4) {
                com.xiaomi.onetrack.f.d.b(projectId, strD, str2, com.xiaomi.onetrack.f.a.e(), str, jSONObject.toString(), mapB);
            } else {
                com.xiaomi.onetrack.f.d.a(projectId, strD, str2, com.xiaomi.onetrack.f.a.e(), str, jSONObject.toString(), mapB);
            }
        }
    }

    private boolean b(JSONObject jSONObject, String str, String str2) {
        if (com.xiaomi.onetrack.f.b.a(this.f19870f.b())) {
            com.xiaomi.onetrack.util.r.a(f19868a, "basicModeEnable is open,notUploadBySampling return false");
            return true;
        }
        long jA = com.xiaomi.onetrack.b.h.a().a(jSONObject, str, str2);
        long jAbs = Math.abs(DeviceUtil.b(com.xiaomi.onetrack.f.a.b()).hashCode()) % 100;
        boolean z4 = jA > jAbs;
        com.xiaomi.onetrack.util.r.a(f19868a, "shouldUploadBySampling " + str2 + ",  shouldUpload=" + z4 + ", sample=" + jA + ", val=" + jAbs);
        return z4;
    }

    private boolean a(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2) {
        String strOptString;
        String strA;
        boolean z4;
        JSONArray jSONArrayA;
        if (com.xiaomi.onetrack.b.m.b(str)) {
            com.xiaomi.onetrack.util.r.a(f19868a, str + ",This appId and device in whiteList");
            return true;
        }
        if (com.xiaomi.onetrack.b.m.c(str)) {
            com.xiaomi.onetrack.util.r.a(f19868a, "This app disabled tracking data, skip it.");
            return false;
        }
        if (!com.xiaomi.onetrack.b.m.a(str)) {
            com.xiaomi.onetrack.util.r.a(f19868a, "This appId " + str + " is oldUploadByCloudControl");
            return b(str, str2, jSONObject, jSONObject2);
        }
        if (jSONObject2 == null) {
            strOptString = "";
        } else {
            try {
                strOptString = jSONObject2.optString(al.f19792ae);
            } catch (Exception e) {
                S.m(e, new StringBuilder("shouldUploadByCloudControl error："), f19868a);
                return true;
            }
        }
        JSONObject jSONObjectA = com.xiaomi.onetrack.b.h.a().a(str, str2);
        StringBuilder sb2 = new StringBuilder("eventConfig: ");
        sb2.append(jSONObjectA != null ? jSONObjectA.toString() : "");
        com.xiaomi.onetrack.util.r.a(f19868a, sb2.toString());
        if (TextUtils.isEmpty(strOptString) || (jSONArrayA = com.xiaomi.onetrack.b.m.a(jSONObjectA, str2, com.xiaomi.onetrack.b.a.f19967m, (JSONArray) null)) == null) {
            strA = "";
            z4 = false;
        } else {
            for (int i10 = 0; i10 < jSONArrayA.length(); i10++) {
                JSONObject jSONObject3 = jSONArrayA.getJSONObject(i10);
                String strA2 = com.xiaomi.onetrack.b.m.a(jSONObject3, str2, com.xiaomi.onetrack.b.a.f19968n, "");
                a(strA2, strOptString, "needIds: %s, tip: %s");
                if (b(strOptString, strA2)) {
                    if (a(jSONObject3, str, str2)) {
                        return false;
                    }
                    strA = com.xiaomi.onetrack.b.m.a(jSONObject3, str2, com.xiaomi.onetrack.b.a.f19961g, "");
                    z4 = true;
                }
            }
            strA = "";
            z4 = false;
        }
        if (!z4 && jSONObjectA != null) {
            if (a(jSONObjectA, str, str2)) {
                return false;
            }
            strA = com.xiaomi.onetrack.b.m.a(jSONObjectA, str2, com.xiaomi.onetrack.b.a.f19961g, "");
        }
        String strB = com.xiaomi.onetrack.b.h.a().b(str);
        com.xiaomi.onetrack.util.r.a(f19868a, "bannedParamsForApp: " + strB + ", bannedParamsForEvent: " + strA);
        Set<String> setA = com.xiaomi.onetrack.util.ab.a(strB, strA, com.xiaomi.onetrack.util.ab.b);
        a(jSONObject, setA);
        a(jSONObject2, setA);
        return true;
    }

    private boolean a(JSONObject jSONObject, String str, String str2) {
        if (com.xiaomi.onetrack.b.m.a(jSONObject, str2, com.xiaomi.onetrack.b.a.f19958a, false)) {
            com.xiaomi.onetrack.util.r.a(f19868a, " This event disabled tracking data , skip it.");
            com.xiaomi.onetrack.h.d.b.a(this.e.getAppId(), str2, com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20304m, 1);
            c.a(this, this.e, this.f19870f, str2, com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20304m);
            return true;
        }
        if (!a(jSONObject, str2)) {
            com.xiaomi.onetrack.util.r.a(f19868a, "This event should not upload by Cycle , skip it.");
            com.xiaomi.onetrack.h.d.b.a(this.e.getAppId(), str2, com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20305n, 1);
            c.a(this, this.e, this.f19870f, str2, com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20308q);
            return true;
        }
        if (b(jSONObject, str, str2)) {
            return false;
        }
        com.xiaomi.onetrack.util.r.a(f19868a, " This event should not upload by sampling , skip it.");
        com.xiaomi.onetrack.h.d.b.a(this.e.getAppId(), str2, com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20305n, 1);
        c.a(this, this.e, this.f19870f, str2, com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20305n);
        return true;
    }

    private void a(JSONObject jSONObject, Set<String> set) {
        if (jSONObject == null || set == null || set.size() == 0) {
            com.xiaomi.onetrack.util.r.a(f19868a, "jsonObject is null or bannedParams is empty");
            return;
        }
        com.xiaomi.onetrack.util.r.a(f19868a, "jsonObject: " + jSONObject.toString() + ", bannedParams: " + set.toString());
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                if (set.contains(itKeys.next())) {
                    itKeys.remove();
                }
            }
        } catch (Exception e) {
            Q.h(e, new StringBuilder("filterParams error："), f19868a);
        }
    }

    private boolean a(JSONObject jSONObject) {
        try {
            return jSONObject.optBoolean(b.C0284b.f20194D, false);
        } catch (Throwable unused) {
            com.xiaomi.onetrack.util.r.a(f19868a, "");
            return false;
        }
    }

    private boolean a(JSONObject jSONObject, String str) {
        boolean z4 = true;
        try {
            String strA = com.xiaomi.onetrack.b.m.a(jSONObject, str, com.xiaomi.onetrack.b.a.f19965k, "");
            if (TextUtils.isEmpty(strA)) {
                return true;
            }
            com.xiaomi.onetrack.util.r.a(f19868a, "shouldUploadByCycle " + str + "_cycle: " + strA);
            String[] strArrSplit = strA.split(com.xiaomi.onetrack.util.ab.b);
            int iD = com.xiaomi.onetrack.util.ae.d();
            int iC = com.xiaomi.onetrack.util.ae.c();
            int length = strArrSplit.length;
            boolean z7 = true;
            int i10 = 0;
            while (i10 < length) {
                try {
                    String str2 = strArrSplit[i10];
                    int i11 = Integer.parseInt(str2.substring(1));
                    if (str2.startsWith("w")) {
                        if (iD == i11) {
                            return true;
                        }
                    } else if (str2.startsWith("m") && iC == i11) {
                        return true;
                    }
                    i10++;
                    z7 = false;
                } catch (Exception e) {
                    e = e;
                    z4 = z7;
                }
            }
            return z7;
        } catch (Exception e2) {
            e = e2;
        }
        StringBuilder sbI = N.i("shouldUploadByCycle ", str, "_exception: ");
        sbI.append(e.getMessage());
        com.xiaomi.onetrack.util.r.a(f19868a, sbI.toString());
        return z4;
    }

    private void a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return;
        }
        com.xiaomi.onetrack.util.r.a(f19868a, String.format(str3, str, str2));
    }
}
