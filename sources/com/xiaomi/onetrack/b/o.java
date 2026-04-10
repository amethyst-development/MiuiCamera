package com.xiaomi.onetrack.b;

import A.S;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Process;
import android.text.TextUtils;
import com.xiaomi.onetrack.util.ab;
import com.xiaomi.onetrack.util.r;
import com.xiaomi.onetrack.util.s;
import com.xiaomi.onetrack.util.z;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20023a = "PubSubConfigManager";
    private static volatile o d = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f20024g = "_";
    private ConcurrentHashMap<String, n> b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ConcurrentHashMap<String, String> f20025c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f20026f = "ot";
    private a e = new a(com.xiaomi.onetrack.f.a.a());

    public static class a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f20027a = "ot_ps_project_info";
        public static final String b = "project_info";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f20028c = "_id";
        public static final String d = "appId";
        public static final String e = "projectId";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f20029f = "privateKeyId";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final String f20030g = "topics";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f20031h = "tokenBean";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f20032i = "timestamp";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f20033j = 1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f20034k = "CREATE TABLE project_info (_id INTEGER PRIMARY KEY AUTOINCREMENT,appId TEXT,projectId TEXT,privateKeyId TEXT,topics BLOB,tokenBean TEXT,timestamp INTEGER)";

        public a(Context context) {
            super(context, f20027a, (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(f20034k);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        }
    }

    private o() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static o a() {
        if (d == null) {
            synchronized (o.class) {
                try {
                    if (d == null) {
                        d = new o();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private n d() {
        a().a(com.xiaomi.onetrack.util.a.f20366j, "onetrack_active", com.xiaomi.onetrack.util.a.f20368l, com.xiaomi.onetrack.util.a.f20369m);
        return b(a.e, com.xiaomi.onetrack.util.a.f20366j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public n b(String str) {
        String str2 = this.f20025c.get(str);
        return ab.b(str2) ? a(str2) : b("appId", str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void c(String str) {
        synchronized (this.e) {
            try {
                this.e.getWritableDatabase().delete(a.b, "projectId=?", new String[]{str});
            } catch (Exception e) {
                r.d(f20023a, "delete project id info failed with " + e);
            }
        }
    }

    public String d(String str) {
        if (r.f20519a) {
            r.a(f20023a, "getDefaultTopic：" + this.f20026f + f20024g + str + f20024g + s.n());
        }
        return this.f20026f + f20024g + str + f20024g + s.n();
    }

    public com.xiaomi.onetrack.i.a b() {
        com.xiaomi.onetrack.i.a aVarA;
        if (this.b.get(com.xiaomi.onetrack.util.a.f20366j) != null) {
            aVarA = this.b.get(com.xiaomi.onetrack.util.a.f20366j).a();
            if (a(aVarA)) {
                r.a(f20023a, "getTokenBean memory cache is valid");
                return aVarA;
            }
        } else {
            aVarA = null;
        }
        n nVarB = b(a.e, com.xiaomi.onetrack.util.a.f20366j);
        if (nVarB == null) {
            nVarB = d();
        }
        if (aVarA == null) {
            com.xiaomi.onetrack.i.a aVarA2 = nVarB.a();
            if (a(aVarA2)) {
                this.b.put(com.xiaomi.onetrack.util.a.f20366j, nVarB);
                r.a(f20023a, "getTokenBean db cache is valid");
                return aVarA2;
            }
        }
        com.xiaomi.onetrack.i.a aVarA3 = a(com.xiaomi.onetrack.util.a.f20366j, com.xiaomi.onetrack.util.a.f20368l);
        if (!a(aVarA3)) {
            return null;
        }
        nVarB.a(aVarA3);
        a(nVarB);
        return aVarA3;
    }

    public n a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        n nVar = this.b.get(str);
        return nVar == null ? b(a.e, str) : nVar;
    }

    public com.xiaomi.onetrack.i.a c() {
        try {
            n nVarB = b(a.e, com.xiaomi.onetrack.util.a.f20366j);
            if (nVarB == null) {
                nVarB = d();
            }
            com.xiaomi.onetrack.i.a aVarA = a(com.xiaomi.onetrack.util.a.f20366j, nVarB.f20020c);
            if (a(aVarA)) {
                nVarB.a(aVarA);
                a(nVarB);
            } else {
                nVarB.b();
                this.b.put(com.xiaomi.onetrack.util.a.f20366j, nVarB);
                b(com.xiaomi.onetrack.util.a.f20366j, nVarB);
            }
            return aVarA;
        } catch (Exception e) {
            S.m(e, new StringBuilder("forceRefreshToken Exception："), f20023a);
            return null;
        }
    }

    public void a(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        n nVarA = a(str);
        if (nVarA == null) {
            n nVar = new n();
            nVar.b = str;
            nVar.f20020c = str3;
            nVar.d.add(str2);
            nVar.f20019a = str4;
            nVar.f20021f = System.currentTimeMillis();
            a(nVar);
            return;
        }
        if (str.equals(nVarA.b) && str3.equals(nVarA.f20020c) && !nVarA.d.contains(str2)) {
            nVarA.d.add(str2);
            nVarA.f20021f = System.currentTimeMillis();
            a(nVarA);
        }
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 0, expect 1 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0092: MOVE (r6 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:16:0x0091 */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[Catch: all -> 0x00c6, SYNTHETIC, TryCatch #4 {, blocks: (B:28:0x00c4, B:27:0x00af, B:50:0x010b, B:36:0x00ce, B:37:0x00e0, B:58:0x012a, B:57:0x0115, B:49:0x00f8, B:53:0x010f, B:45:0x00f2, B:32:0x00c8, B:23:0x00a9), top: B:66:0x000e, inners: #1, #3, #7, #8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private n b(String str, String str2) {
        Throwable th2;
        Cursor cursorQuery;
        Cursor cursor;
        String str3;
        String str4;
        int columnIndex;
        int columnIndex2;
        int columnIndex3;
        int columnIndex4;
        int columnIndex5;
        int columnIndex6;
        List<String> list;
        synchronized (this.e) {
            Cursor cursor2 = null;
            try {
                try {
                    cursorQuery = this.e.getWritableDatabase().query(a.b, null, str + "=?", new String[]{str2}, null, null, null);
                    try {
                        columnIndex = cursorQuery.getColumnIndex(a.e);
                        columnIndex2 = cursorQuery.getColumnIndex("appId");
                        columnIndex3 = cursorQuery.getColumnIndex(a.f20029f);
                        columnIndex4 = cursorQuery.getColumnIndex(a.f20030g);
                        columnIndex5 = cursorQuery.getColumnIndex(a.f20031h);
                        columnIndex6 = cursorQuery.getColumnIndex("timestamp");
                    } catch (Exception e) {
                        e = e;
                        r.a(f20023a, "exception while getConfig", e);
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Throwable th3) {
                                str3 = f20023a;
                                str4 = "closeSafely e: " + th3.getMessage();
                                r.b(str3, str4);
                            }
                        }
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    cursor2 = cursor;
                    if (cursor2 == null) {
                        try {
                            cursor2.close();
                            throw th2;
                        } catch (Throwable th5) {
                            r.b(f20023a, "closeSafely e: " + th5.getMessage());
                            throw th2;
                        }
                    }
                    throw th2;
                }
            } catch (Exception e2) {
                e = e2;
                cursorQuery = null;
            } catch (Throwable th6) {
                th2 = th6;
                if (cursor2 == null) {
                }
            }
            if (cursorQuery.moveToNext()) {
                n nVar = new n();
                nVar.b = cursorQuery.getString(columnIndex);
                nVar.f20019a = cursorQuery.getString(columnIndex2);
                nVar.f20020c = cursorQuery.getString(columnIndex3);
                Object objA = com.xiaomi.onetrack.util.d.a(cursorQuery.getBlob(columnIndex4));
                if ((objA instanceof List) && (list = (List) objA) != null && !list.isEmpty()) {
                    nVar.d = list;
                }
                String string = cursorQuery.getString(columnIndex5);
                if (ab.b(string)) {
                    nVar.e = string;
                }
                nVar.f20021f = cursorQuery.getLong(columnIndex6);
                try {
                    cursorQuery.close();
                } catch (Throwable th7) {
                    r.b(f20023a, "closeSafely e: " + th7.getMessage());
                }
                return nVar;
            }
            try {
                cursorQuery.close();
            } catch (Throwable th8) {
                str3 = f20023a;
                str4 = "closeSafely e: " + th8.getMessage();
                r.b(str3, str4);
            }
            return null;
        }
    }

    public void a(n nVar) {
        if (nVar == null || TextUtils.isEmpty(nVar.b)) {
            return;
        }
        this.f20025c.put(nVar.f20019a, nVar.b);
        this.b.put(nVar.b, nVar);
        a(nVar.b, nVar);
    }

    public com.xiaomi.onetrack.i.a a(String str, String str2) {
        com.xiaomi.onetrack.i.a aVar = null;
        try {
            try {
                if (!s.a(f20023a) && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && com.xiaomi.onetrack.i.b.a().b()) {
                    HashMap map = new HashMap();
                    map.put("timestamp", String.valueOf(System.currentTimeMillis()));
                    String strA = com.xiaomi.onetrack.g.b.a(str2, z.a().f(), map);
                    com.xiaomi.onetrack.i.a aVarA = com.xiaomi.onetrack.i.a.a(strA);
                    if (aVarA != null) {
                        try {
                            if (aVarA.f20322a == 0) {
                                r.a(f20023a, "getToken success");
                                com.xiaomi.onetrack.i.b.a().d();
                                return aVarA;
                            }
                        } catch (Exception e) {
                            e = e;
                            aVar = aVarA;
                            com.xiaomi.onetrack.i.b.a().c();
                            r.a(f20023a, "getNewToken e:" + e.getMessage());
                            return aVar;
                        }
                    }
                    if (aVarA != null && aVarA.f20322a == -10) {
                        com.xiaomi.onetrack.i.b.a().c();
                        r.a(f20023a, "postGetToken invalid ,response:" + strA);
                        this.b.remove(str);
                        c(str);
                        return null;
                    }
                    com.xiaomi.onetrack.i.b.a().c();
                    r.a(f20023a, "postGetToken responseData response:" + strA);
                    return null;
                }
                return null;
            } catch (Exception e2) {
                e = e2;
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(String str, n nVar) {
        Throwable th2;
        SQLiteDatabase writableDatabase;
        Exception e;
        String str2;
        String str3;
        synchronized (this.e) {
            try {
            } catch (Exception e2) {
                r.a(f20023a, "addProjectBeanToDB Exception:" + e2.getMessage());
            }
            if (TextUtils.isEmpty(str) || nVar == null || TextUtils.isEmpty(nVar.b)) {
                return;
            }
            try {
                writableDatabase = this.e.getWritableDatabase();
                try {
                    try {
                        writableDatabase.beginTransaction();
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("appId", nVar.f20019a);
                        contentValues.put(a.e, nVar.b);
                        contentValues.put(a.f20029f, nVar.f20020c);
                        contentValues.put("timestamp", Long.valueOf(nVar.f20021f));
                        List<String> list = nVar.d;
                        if (list != null) {
                            contentValues.put(a.f20030g, com.xiaomi.onetrack.util.d.a(list));
                        }
                        String str4 = nVar.e;
                        if (str4 != null) {
                            contentValues.put(a.f20031h, str4);
                        }
                        if (DatabaseUtils.queryNumEntries(writableDatabase, a.b, "projectId=?", new String[]{nVar.b}) > 0) {
                            writableDatabase.update(a.b, contentValues, "projectId=?", new String[]{nVar.b});
                        } else {
                            writableDatabase.insert(a.b, null, contentValues);
                        }
                        writableDatabase.setTransactionSuccessful();
                        try {
                            writableDatabase.endTransaction();
                        } catch (Exception e4) {
                            str2 = f20023a;
                            str3 = "addProjectBeanToDB Exception while endTransaction:" + e4.getMessage();
                            r.b(str2, str3);
                        }
                    } catch (Exception e7) {
                        e = e7;
                        r.b(f20023a, "updateToDb error: ", e);
                        if (writableDatabase != null) {
                            try {
                                writableDatabase.endTransaction();
                            } catch (Exception e10) {
                                str2 = f20023a;
                                str3 = "addProjectBeanToDB Exception while endTransaction:" + e10.getMessage();
                                r.b(str2, str3);
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (writableDatabase != null) {
                        try {
                            writableDatabase.endTransaction();
                        } catch (Exception e11) {
                            r.b(f20023a, "addProjectBeanToDB Exception while endTransaction:" + e11.getMessage());
                        }
                    }
                    throw th2;
                }
            } catch (Exception e12) {
                e = e12;
                writableDatabase = null;
            } catch (Throwable th4) {
                th2 = th4;
                writableDatabase = null;
                if (writableDatabase != null) {
                }
                throw th2;
            }
        }
    }

    private void b(String str, n nVar) {
        String str2;
        String str3;
        synchronized (this.e) {
            try {
            } catch (Exception e) {
                r.a(f20023a, "addProjectBeanToDB Exception:" + e.getMessage());
            }
            if (TextUtils.isEmpty(str) || nVar == null || TextUtils.isEmpty(nVar.b)) {
                return;
            }
            SQLiteDatabase writableDatabase = null;
            try {
                try {
                    writableDatabase = this.e.getWritableDatabase();
                    writableDatabase.beginTransaction();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("timestamp", Long.valueOf(nVar.f20021f));
                    contentValues.put(a.f20031h, nVar.e);
                    if (DatabaseUtils.queryNumEntries(writableDatabase, a.b, "projectId=?", new String[]{nVar.b}) > 0) {
                        writableDatabase.update(a.b, contentValues, "projectId=?", new String[]{nVar.b});
                    }
                    if (r.f20519a) {
                        r.a(f20023a, "forceRefreshTokenToDB: " + contentValues.toString() + "tid:" + Process.myTid());
                    }
                    writableDatabase.setTransactionSuccessful();
                    try {
                        writableDatabase.endTransaction();
                    } catch (Throwable th2) {
                        str2 = f20023a;
                        str3 = "forceRefreshTokenToDB endTransactionSafely e: " + th2.getMessage();
                        r.b(str2, str3);
                    }
                } catch (Throwable th3) {
                    if (writableDatabase != null) {
                        try {
                            writableDatabase.endTransaction();
                        } catch (Throwable th4) {
                            r.b(f20023a, "forceRefreshTokenToDB endTransactionSafely e: " + th4.getMessage());
                        }
                    }
                    throw th3;
                }
            } catch (Exception e2) {
                r.b(f20023a, "updateToDb error: ", e2);
                if (writableDatabase != null) {
                    try {
                        writableDatabase.endTransaction();
                    } catch (Throwable th5) {
                        str2 = f20023a;
                        str3 = "forceRefreshTokenToDB endTransactionSafely e: " + th5.getMessage();
                        r.b(str2, str3);
                    }
                }
            }
        }
    }

    public boolean a(com.xiaomi.onetrack.i.a aVar) {
        if (aVar == null) {
            return false;
        }
        try {
            if (!TextUtils.isEmpty(aVar.d) && aVar.e > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int iNextInt = aVar.e - new Random().nextInt(aVar.e / 14);
                long j10 = ((jCurrentTimeMillis - aVar.f20324f) / 1000) + 180;
                r.a(f20023a, "interval:" + j10 + "_currentTimeMillis:" + jCurrentTimeMillis + "_token.local_time:" + aVar.f20324f);
                if (j10 >= iNextInt) {
                    r.a(f20023a, "interval:" + j10 + "_localExpiresTime:" + iNextInt + "_isValid:false");
                    return false;
                }
                r.a(f20023a, "interval:" + j10 + "_localExpiresTime:" + iNextInt + "_isValid:true");
                return true;
            }
            return false;
        } catch (Exception e) {
            S.m(e, new StringBuilder("isLocalTokenValid Exception:"), f20023a);
            return true;
        }
    }
}
