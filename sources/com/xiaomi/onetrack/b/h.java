package com.xiaomi.onetrack.b;

import A.C0594m2;
import A.Q;
import A.S;
import android.content.ContentValues;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.xiaomi.onetrack.util.r;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f19996a = "ConfigDbManager";
    private static final String b = "quality";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f19997f = 100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f19998c;
    private ConcurrentHashMap<String, k> d;
    private ConcurrentHashMap<String, Boolean> e;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final h f19999a = new h(null);

        private a() {
        }
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.xiaomi.onetrack.b.h.<init>():void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ h(i iVar) {
        this();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public void c(ArrayList<k> arrayList) {
        JSONObject jSONObjectOptJSONObject;
        for (k kVar : arrayList) {
            JSONObject jSONObject = kVar.e;
            if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject(b)) != null) {
                com.xiaomi.onetrack.h.a.a.a().a(kVar.f20002a, jSONObjectOptJSONObject);
            }
        }
    }

    public int d(String str) {
        JSONObject jSONObject;
        k kVarF = f(str);
        if (kVarF == null || (jSONObject = kVarF.e) == null) {
            return 0;
        }
        return jSONObject.optInt("version");
    }

    public int e(String str) {
        JSONObject jSONObject;
        try {
            k kVarF = f(str);
            if (kVarF != null && (jSONObject = kVarF.e) != null && jSONObject.has("nvc")) {
                return kVarF.e.optInt("nvc", 0);
            }
        } catch (Exception e) {
            S.m(e, new StringBuilder("getNewVersionConfig error: "), f19996a);
        }
        return 0;
    }

    public k f(String str) {
        r.a(f19996a, "getAppConfigData start, appId: " + str);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            a(str);
        } catch (Exception e) {
            S.m(e, new StringBuilder("getConfig error: "), f19996a);
        }
        return this.d.get(str);
    }

    public JSONObject g(String str) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        k kVarF = f(str);
        return (kVarF == null || (jSONObject = kVarF.e) == null) ? jSONObject2 : jSONObject.optJSONObject(b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private h() {
        this.d = new ConcurrentHashMap<>();
        this.e = new ConcurrentHashMap<>();
        this.f19998c = new g(com.xiaomi.onetrack.f.a.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX INFO: Access modifiers changed from: private */
    public void b(ArrayList<k> arrayList) throws Throwable {
        StringBuilder sb2;
        SQLiteDatabase writableDatabase;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                writableDatabase = this.f19998c.getWritableDatabase();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            writableDatabase.beginTransaction();
            for (k kVar : arrayList) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("app_id", kVar.f20002a);
                contentValues.put("timestamp", Long.valueOf(kVar.f20003c));
                JSONObject jSONObject = kVar.e;
                if (jSONObject != null) {
                    contentValues.put(g.e, jSONObject.toString());
                }
                String str = kVar.d;
                if (str != null) {
                    contentValues.put(g.f19991f, str);
                }
                if (DatabaseUtils.queryNumEntries(writableDatabase, g.b, "app_id=?", new String[]{kVar.f20002a}) > 0) {
                    r.a(f19996a, "database updated, row: " + writableDatabase.update(g.b, contentValues, "app_id=?", new String[]{kVar.f20002a}));
                } else {
                    r.a(f19996a, "database inserted, row: " + writableDatabase.insert(g.b, null, contentValues));
                }
                this.e.put(kVar.f20002a, Boolean.TRUE);
            }
            writableDatabase.setTransactionSuccessful();
            try {
                writableDatabase.endTransaction();
            } catch (Exception e2) {
                e = e2;
                sb2 = new StringBuilder("Exception while endTransaction:");
                sb2.append(e);
                r.b(f19996a, sb2.toString());
            }
        } catch (Exception e4) {
            e = e4;
            sQLiteDatabase = writableDatabase;
            r.b(f19996a, "updateToDb error: ", e);
            if (sQLiteDatabase != null) {
                try {
                    sQLiteDatabase.endTransaction();
                } catch (Exception e7) {
                    e = e7;
                    sb2 = new StringBuilder("Exception while endTransaction:");
                    sb2.append(e);
                    r.b(f19996a, sb2.toString());
                }
            }
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabase = writableDatabase;
            if (sQLiteDatabase != null) {
                try {
                    sQLiteDatabase.endTransaction();
                } catch (Exception e10) {
                    r.b(f19996a, "Exception while endTransaction:" + e10);
                }
            }
            throw th;
        }
    }

    public static h a() {
        return a.f19999a;
    }

    public void a(ArrayList<k> arrayList) {
        com.xiaomi.onetrack.c.c.a(new i(this, arrayList));
    }

    public String c(String str) {
        k kVarF = f(str);
        if (kVarF != null) {
            return kVarF.d;
        }
        return "";
    }

    public synchronized void a(String str) {
        if (!this.e.containsKey(str) || this.e.get(str).booleanValue() || this.d.get(str) == null) {
            FutureTask futureTask = new FutureTask(new j(this, str));
            com.xiaomi.onetrack.c.c.a(futureTask);
            try {
                k kVar = (k) futureTask.get(5L, TimeUnit.SECONDS);
                if (kVar != null) {
                    this.d.put(str, kVar);
                    this.e.put(str, Boolean.FALSE);
                }
            } catch (Exception e) {
                r.b(f19996a, "getConfig error: " + e.toString());
            }
        }
    }

    public boolean a(String str, String str2, String str3, boolean z4) {
        try {
            JSONObject jSONObjectA = a(str, str2);
            if (jSONObjectA == null) {
                r.a(f19996a, "config not available, use default value");
                return z4;
            }
            return jSONObjectA.getBoolean(str3);
        } catch (Exception e) {
            Q.h(e, new StringBuilder("getBoolean: "), f19996a);
            return z4;
        }
    }

    public String a(String str, String str2, String str3, String str4) {
        try {
            JSONObject jSONObjectA = a(str, str2);
            if (jSONObjectA == null) {
                r.a(f19996a, "config not available, use default value");
                return str4;
            }
            return jSONObjectA.getString(str3);
        } catch (Exception e) {
            Q.h(e, new StringBuilder("getString: "), f19996a);
            return str4;
        }
    }

    public String b(String str) {
        JSONObject jSONObject;
        k kVarF = f(str);
        if (kVarF != null && (jSONObject = kVarF.e) != null) {
            return jSONObject.optString(com.xiaomi.onetrack.b.a.f19961g);
        }
        return "";
    }

    public boolean b(String str, String str2) {
        JSONObject jSONObject;
        try {
            k kVarF = f(str);
            if (kVarF == null || (jSONObject = kVarF.e) == null || !jSONObject.has(str2)) {
                return false;
            }
            return kVarF.e.optBoolean(str2);
        } catch (Exception e) {
            Q.h(e, new StringBuilder("getAppLevelBoolean"), f19996a);
            return false;
        }
    }

    public int a(String str, String str2, String str3, int i10) {
        try {
            JSONObject jSONObjectA = a(str, str2);
            if (jSONObjectA == null) {
                r.a(f19996a, "config not available, use default value");
                return i10;
            }
            return jSONObjectA.getInt(str3);
        } catch (Exception e) {
            Q.h(e, new StringBuilder("getInt: "), f19996a);
            return i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(JSONObject jSONObject) {
        try {
            int iOptInt = jSONObject.optInt(com.xiaomi.onetrack.b.a.e, 100);
            if (iOptInt < 0 || iOptInt > 100) {
                return 100;
            }
            return iOptInt;
        } catch (Exception e) {
            r.a(f19996a, "getCommonSample Exception:" + e.getMessage());
            return 100;
        }
    }

    public long a(String str, String str2, String str3, long j10) {
        try {
            JSONObject jSONObjectA = a(str, str2);
            if (jSONObjectA == null) {
                r.a(f19996a, "config not available, use default value");
                return j10;
            }
            return jSONObjectA.getLong(str3);
        } catch (Exception e) {
            Q.h(e, new StringBuilder("getLong: "), f19996a);
            return j10;
        }
    }

    public double a(String str, String str2, String str3, double d) {
        try {
            JSONObject jSONObjectA = a(str, str2);
            if (jSONObjectA == null) {
                r.a(f19996a, "config not available, use default value");
                return d;
            }
            return jSONObjectA.getDouble(str3);
        } catch (Exception e) {
            Q.h(e, new StringBuilder("getDouble: "), f19996a);
            return d;
        }
    }

    public JSONObject a(String str, String str2) {
        JSONObject jSONObject;
        JSONArray jSONArrayOptJSONArray;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                a(str);
                k kVar = this.d.get(str);
                if (kVar != null && (jSONObject = kVar.e) != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("events")) != null) {
                    for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                        if (TextUtils.equals(str2, jSONObject2.optString("event"))) {
                            if (r.f20519a) {
                                r.a(f19996a, "getEventConfig:" + jSONObject2.toString());
                            }
                            return jSONObject2;
                        }
                    }
                }
            } catch (Exception e) {
                C0594m2.m(e, new StringBuilder("getEventConfig error: "), f19996a);
            }
        }
        return null;
    }

    public long a(JSONObject jSONObject, String str, String str2) {
        int iOptInt;
        int iOptInt2;
        k kVar;
        if (TextUtils.isEmpty(str)) {
            return 100L;
        }
        try {
            a(str);
            if (this.d.get(str) != null) {
                if (jSONObject != null) {
                    iOptInt2 = jSONObject.has(com.xiaomi.onetrack.b.a.f19966l) ? jSONObject.optInt(com.xiaomi.onetrack.b.a.f19966l, -1) : -1;
                    iOptInt = jSONObject.has(com.xiaomi.onetrack.b.a.e) ? jSONObject.optInt(com.xiaomi.onetrack.b.a.e, -1) : -1;
                } else {
                    iOptInt = -1;
                    iOptInt2 = -1;
                }
                if (iOptInt2 != -1) {
                    iOptInt = iOptInt2;
                } else if (iOptInt == -1) {
                    iOptInt = -1;
                }
                if (iOptInt == -1 && (kVar = this.d.get(str)) != null) {
                    r.a(f19996a, "will return common sample " + kVar.b);
                    return kVar.b;
                }
                r.a(f19996a, "will return event sample " + iOptInt);
                return iOptInt;
            }
        } catch (Exception e) {
            Q.h(e, new StringBuilder("getAppEventSample"), f19996a);
        }
        r.a(f19996a, "will return def sample");
        return 100L;
    }
}
