package com.xiaomi.onetrack.c;

import A.S;
import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.IntentFilter;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteBlobTooBigException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.ArrayMap;
import com.xiaomi.onetrack.api.am;
import com.xiaomi.onetrack.f.b;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20061a = "EventManager";
    private static final boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f20062c = 204800;
    private static final int d = 512000;
    private static final int e = 307200;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f20063f = 300;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f20064g = 300;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f20065h = "priority ASC, _id ASC";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f20066i = 7;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static d f20067j = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f20068l = 5242880;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static BroadcastReceiver f20069m = new e();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a f20070k;

    public static class a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f20071a = "onetrack";
        public static final String b = "events";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f20072c = "_id";
        public static final String d = "appid";
        public static final String e = "package";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f20073f = "event_name";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final String f20074g = "priority";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f20075h = "data";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f20076i = "timestamp";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f20077j = 1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f20078k = "CREATE TABLE events (_id INTEGER PRIMARY KEY AUTOINCREMENT,appid TEXT,package TEXT,event_name TEXT,priority INTEGER,data BLOB,timestamp INTEGER)";

        public a(Context context) {
            super(context, f20071a, (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(f20078k);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        }
    }

    private d() {
        Context contextA = com.xiaomi.onetrack.f.a.a();
        this.f20070k = new a(contextA);
        c();
        b(contextA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void b(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        context.registerReceiver(f20069m, intentFilter);
    }

    private void e() {
        try {
            this.f20070k.getWritableDatabase().delete("events", null, null);
            com.xiaomi.onetrack.util.r.a(f20061a, "delete table events");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void c() {
        c.a(new h(this), 1000L);
    }

    public long d() {
        try {
            return DatabaseUtils.queryNumEntries(this.f20070k.getReadableDatabase(), "events");
        } catch (Exception e2) {
            S.m(e2, new StringBuilder("getTotalEventsNumberSync failed with "), f20061a);
            return 0L;
        }
    }

    public static d a() {
        if (f20067j == null) {
            a(com.xiaomi.onetrack.f.a.b());
        }
        return f20067j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(com.xiaomi.onetrack.f.b bVar, boolean z4) throws Throwable {
        boolean z7;
        boolean z10 = false;
        try {
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.r.b(f20061a, "EventManager.addEventToDatabase exception: ", e2);
            z7 = z10;
        }
        synchronized (this.f20070k) {
            try {
                if (!bVar.i()) {
                    com.xiaomi.onetrack.util.r.c(f20061a, "addEventToDatabase event is inValid, event:" + bVar.e());
                    return false;
                }
                SQLiteDatabase writableDatabase = this.f20070k.getWritableDatabase();
                ContentValues contentValues = new ContentValues();
                contentValues.put("appid", bVar.c());
                contentValues.put("package", bVar.d());
                contentValues.put("event_name", bVar.e());
                contentValues.put("priority", Integer.valueOf(bVar.f()));
                contentValues.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                byte[] bArrB = com.xiaomi.onetrack.d.a.b(bVar.g().toString());
                if (!z4 && !"onetrack_bug_report".equals(bVar.e())) {
                    if (bArrB.length > f20062c) {
                        com.xiaomi.onetrack.util.r.b(f20061a, "Too large data, discard ***");
                        com.xiaomi.onetrack.h.d.b.a(bVar.c(), bVar.e(), com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20306o, 1);
                        a(bVar, com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20306o);
                        return false;
                    }
                } else if (bArrB.length > d) {
                    com.xiaomi.onetrack.util.r.b(f20061a, "ad or bug Too large data, discard ***");
                    com.xiaomi.onetrack.h.d.b.a(bVar.c(), bVar.e(), com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20306o, 1);
                    a(bVar, com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20306o);
                    return false;
                }
                contentValues.put("data", bArrB);
                long jInsert = writableDatabase.insert("events", null, contentValues);
                com.xiaomi.onetrack.util.r.a(f20061a, "DB-Thread: EventManager.addEventToDatabase , row=" + jInsert);
                z7 = jInsert != -1;
                if (z7) {
                    try {
                        if (com.xiaomi.onetrack.util.r.f20519a) {
                            com.xiaomi.onetrack.util.r.a(f20061a, "添加后，DB 中事件个数为 " + d());
                        }
                        com.xiaomi.onetrack.b.m.a(false);
                    } catch (Throwable th2) {
                        z10 = z7;
                        th = th2;
                        throw th;
                    }
                }
                if (z7) {
                    com.xiaomi.onetrack.h.d.b.a(bVar.c(), bVar.e(), com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20303l, 1);
                } else {
                    com.xiaomi.onetrack.h.d.b.a(bVar.c(), bVar.e(), com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20307p, 1);
                    a(bVar, com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20307p);
                }
                return z7;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public static void a(Context context) {
        if (f20067j == null) {
            synchronized (d.class) {
                try {
                    if (f20067j == null) {
                        f20067j = new d();
                    }
                } finally {
                }
            }
        }
    }

    public synchronized void a(com.xiaomi.onetrack.f.b bVar, boolean z4) {
        c.a(new g(this, bVar, z4));
    }

    public boolean a(ac acVar) {
        synchronized (this.f20070k) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                if (acVar != null) {
                    try {
                        ArrayList<y> arrayList = acVar.f20039a;
                        if (arrayList != null && arrayList.size() != 0) {
                            SQLiteDatabase writableDatabase = this.f20070k.getWritableDatabase();
                            try {
                                writableDatabase.beginTransaction();
                                for (y yVar : acVar.f20039a) {
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("appid", yVar.b());
                                    contentValues.put("package", yVar.c());
                                    contentValues.put("event_name", yVar.j());
                                    contentValues.put("priority", Integer.valueOf(yVar.g()));
                                    contentValues.put("timestamp", Long.valueOf(yVar.i()));
                                    contentValues.put("data", yVar.f());
                                    com.xiaomi.onetrack.util.r.a(f20061a, "DB-Thread: EventManager.addTransformDataToDB , row=" + writableDatabase.insert("events", null, contentValues));
                                }
                                com.xiaomi.onetrack.b.m.a(false);
                                writableDatabase.setTransactionSuccessful();
                                try {
                                    writableDatabase.endTransaction();
                                } catch (Exception e2) {
                                    com.xiaomi.onetrack.util.r.b(f20061a, "addTransformDataToDB Exception while endTransaction:" + e2);
                                }
                                return true;
                            } catch (Exception e4) {
                                e = e4;
                                sQLiteDatabase = writableDatabase;
                                com.xiaomi.onetrack.util.r.a(f20061a, "DB-Thread: addTransformDataToDB , exception:" + e.getMessage());
                                if (sQLiteDatabase != null) {
                                    try {
                                        sQLiteDatabase.endTransaction();
                                    } catch (Exception e7) {
                                        com.xiaomi.onetrack.util.r.b(f20061a, "addTransformDataToDB Exception while endTransaction:" + e7);
                                    }
                                }
                                return false;
                            } catch (Throwable th2) {
                                th = th2;
                                sQLiteDatabase = writableDatabase;
                                if (sQLiteDatabase != null) {
                                    try {
                                        sQLiteDatabase.endTransaction();
                                    } catch (Exception e10) {
                                        com.xiaomi.onetrack.util.r.b(f20061a, "addTransformDataToDB Exception while endTransaction:" + e10);
                                    }
                                }
                                throw th;
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                    }
                }
                com.xiaomi.onetrack.util.r.a(f20061a, "TransformEvent记录为空，即将返回");
                return false;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0096: MOVE (r2 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:11:0x0096 */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ac b() throws Throwable {
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursor2;
        boolean z4;
        try {
            try {
                cursorQuery = this.f20070k.getReadableDatabase().query("events", null, null, null, null, null, f20065h, String.valueOf(300));
                try {
                    int columnIndex = cursorQuery.getColumnIndex("_id");
                    int columnIndex2 = cursorQuery.getColumnIndex("appid");
                    int columnIndex3 = cursorQuery.getColumnIndex("package");
                    int columnIndex4 = cursorQuery.getColumnIndex("event_name");
                    int columnIndex5 = cursorQuery.getColumnIndex("data");
                    int columnIndex6 = cursorQuery.getColumnIndex("timestamp");
                    int columnIndex7 = cursorQuery.getColumnIndex("priority");
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int i10 = 0;
                    int i11 = 0;
                    while (true) {
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                        long j10 = cursorQuery.getLong(columnIndex);
                        String string = cursorQuery.getString(columnIndex2);
                        String string2 = cursorQuery.getString(columnIndex4);
                        String string3 = cursorQuery.getString(columnIndex3);
                        byte[] blob = cursorQuery.getBlob(columnIndex5);
                        try {
                            arrayList.add(new y(j10, null, null, string, string3, string2, blob, null, cursorQuery.getLong(columnIndex6), cursorQuery.getInt(columnIndex7)));
                            arrayList2.add(Long.valueOf(j10));
                            i10++;
                        } catch (Exception e2) {
                            com.xiaomi.onetrack.util.r.b(f20061a, "*** error ***", e2);
                        }
                        int length = i11 + blob.length;
                        if (length >= f20068l) {
                            com.xiaomi.onetrack.util.r.a(f20061a, "reached max len: " + length);
                            break;
                        }
                        i11 = length;
                    }
                    int i12 = i10;
                    if (arrayList2.size() > 0) {
                        if (!cursorQuery.isAfterLast()) {
                            z4 = false;
                        } else if (i12 == 300) {
                            com.xiaomi.onetrack.util.r.a(f20061a, "cursor max one query number");
                            z4 = false;
                        } else {
                            com.xiaomi.onetrack.util.r.a(f20061a, "cursor isAfterLast");
                            z4 = true;
                        }
                        ac acVar = new ac(arrayList, i12, arrayList2, z4);
                        try {
                            cursorQuery.close();
                        } catch (Exception unused) {
                        }
                        return acVar;
                    }
                } catch (SQLiteBlobTooBigException e4) {
                    e = e4;
                    com.xiaomi.onetrack.util.r.b(f20061a, "blob too big ***", e);
                    e();
                    if (cursorQuery == null) {
                        return null;
                    }
                } catch (Exception e7) {
                    e = e7;
                    com.xiaomi.onetrack.util.r.a(f20061a, "", e);
                    if (cursorQuery == null) {
                        return null;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursor2;
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        } catch (SQLiteBlobTooBigException e10) {
            e = e10;
            cursorQuery = null;
        } catch (Exception e11) {
            e = e11;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
            if (cursor != null) {
            }
            throw th;
        }
        try {
            cursorQuery.close();
            return null;
        } catch (Exception unused3) {
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v10, resolved type: java.lang.String */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0081: MOVE (r3 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:11:0x0081 */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public i a(int i10) {
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursor2;
        boolean z4;
        boolean z7;
        int i11;
        int i12;
        i iVar = null;
        try {
            try {
                cursorQuery = this.f20070k.getReadableDatabase().query("events", null, null, null, null, null, f20065h, String.valueOf(300));
                try {
                    int columnIndex = cursorQuery.getColumnIndex("_id");
                    int columnIndex2 = cursorQuery.getColumnIndex("appid");
                    cursorQuery.getColumnIndex("package");
                    int columnIndex3 = cursorQuery.getColumnIndex("event_name");
                    int columnIndex4 = cursorQuery.getColumnIndex("priority");
                    int columnIndex5 = cursorQuery.getColumnIndex("data");
                    int columnIndex6 = cursorQuery.getColumnIndex("timestamp");
                    JSONArray jSONArray = new JSONArray();
                    ArrayList arrayList = new ArrayList();
                    ArrayMap arrayMap = new ArrayMap();
                    boolean z10 = true;
                    boolean z11 = true;
                    int i13 = 0;
                    int i14 = 0;
                    while (true) {
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                        long j10 = cursorQuery.getLong(columnIndex);
                        cursorQuery.getLong(columnIndex6);
                        String string = cursorQuery.getString(columnIndex2);
                        byte[] blob = cursorQuery.getBlob(columnIndex5);
                        Object objA = blob != null ? com.xiaomi.onetrack.d.a.a(blob) : iVar;
                        if (z11) {
                            int i15 = cursorQuery.getInt(columnIndex4);
                            if (i15 > i10) {
                                com.xiaomi.onetrack.util.r.a(f20061a, "No records of priority[" + i10 + "], first record priority=" + i15);
                                cursorQuery.close();
                                return iVar;
                            }
                            z7 = false;
                        } else {
                            z7 = z11;
                        }
                        String str = objA;
                        JSONObject jSONObject = new JSONObject(str);
                        try {
                            jSONArray.put(jSONObject);
                            arrayList.add(Long.valueOf(j10));
                            i13++;
                            if (com.xiaomi.onetrack.util.t.b(cursorQuery.getString(columnIndex3))) {
                                i11 = columnIndex;
                                i12 = columnIndex2;
                            } else {
                                i11 = columnIndex;
                                i12 = columnIndex2;
                                try {
                                    if (com.xiaomi.onetrack.util.ae.b(jSONObject.optJSONObject(am.b).optLong(b.C0284b.f20212p, 0L))) {
                                        arrayMap.put(string, Integer.valueOf((arrayMap.get(string) == null ? 0 : ((Integer) arrayMap.get(string)).intValue()) + 1));
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    com.xiaomi.onetrack.util.r.b(f20061a, "*** error ***", e);
                                }
                            }
                        } catch (Exception e4) {
                            e = e4;
                            i11 = columnIndex;
                            i12 = columnIndex2;
                        }
                        int length = i14 + str.length();
                        if (length >= e) {
                            com.xiaomi.onetrack.util.r.a(f20061a, "reached max len: " + length);
                            break;
                        }
                        i14 = length;
                        columnIndex = i11;
                        columnIndex2 = i12;
                        z11 = z7;
                        iVar = null;
                    }
                    int i16 = i13;
                    if (arrayList.size() > 0) {
                        if (cursorQuery.isAfterLast()) {
                            if (i16 == 300) {
                                com.xiaomi.onetrack.util.r.a(f20061a, "cursor max one query number");
                                z4 = false;
                                i iVar2 = new i(jSONArray, i16, arrayList, z4, arrayMap);
                                cursorQuery.close();
                                return iVar2;
                            }
                            com.xiaomi.onetrack.util.r.a(f20061a, "cursor isAfterLast");
                        } else if (cursorQuery.getInt(columnIndex4) <= i10) {
                            z10 = false;
                        }
                        z4 = z10;
                        i iVar22 = new i(jSONArray, i16, arrayList, z4, arrayMap);
                        cursorQuery.close();
                        return iVar22;
                    }
                } catch (SQLiteBlobTooBigException e7) {
                    e = e7;
                    com.xiaomi.onetrack.util.r.b(f20061a, "blob too big ***", e);
                    e();
                    if (cursorQuery == null) {
                        return null;
                    }
                } catch (Exception e10) {
                    e = e10;
                    com.xiaomi.onetrack.util.r.a(f20061a, "", e);
                    if (cursorQuery == null) {
                        return null;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursor2;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteBlobTooBigException e11) {
            e = e11;
            cursorQuery = null;
        } catch (Exception e12) {
            e = e12;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
            if (cursor != null) {
            }
            throw th;
        }
        cursorQuery.close();
        return null;
    }

    public int a(ArrayList<Long> arrayList) {
        synchronized (this.f20070k) {
            if (arrayList != null) {
                try {
                    if (arrayList.size() != 0) {
                        try {
                            SQLiteDatabase writableDatabase = this.f20070k.getWritableDatabase();
                            boolean z4 = true;
                            StringBuilder sb2 = new StringBuilder(((Long.toString(arrayList.get(0).longValue()).length() + 1) * arrayList.size()) + 16);
                            sb2.append("_id");
                            sb2.append(" in (");
                            sb2.append(arrayList.get(0));
                            int size = arrayList.size();
                            for (int i10 = 1; i10 < size; i10++) {
                                sb2.append(com.xiaomi.onetrack.util.ab.b);
                                sb2.append(arrayList.get(i10));
                            }
                            sb2.append(")");
                            int iDelete = writableDatabase.delete("events", sb2.toString(), null);
                            com.xiaomi.onetrack.util.r.a(f20061a, "deleted events count " + iDelete);
                            long jD = a().d();
                            if (jD != 0) {
                                z4 = false;
                            }
                            com.xiaomi.onetrack.b.m.a(z4);
                            com.xiaomi.onetrack.util.r.a(f20061a, "after delete DB record remains=" + jD);
                            return iDelete;
                        } catch (Exception e2) {
                            com.xiaomi.onetrack.util.r.b(f20061a, "e=" + e2);
                            return 0;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return 0;
        }
    }

    private void a(com.xiaomi.onetrack.f.b bVar, String str, String str2) {
        if (!com.xiaomi.onetrack.h.a.a.a().b(bVar.c(), bVar.e())) {
            com.xiaomi.onetrack.util.r.a(f20061a, "trackFailedEvent, should not record");
            return;
        }
        try {
            a(am.a(bVar, str, str2), false);
            com.xiaomi.onetrack.h.a.a.a().c(bVar.c(), bVar.e());
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.r.b(f20061a, "trackFailedEvent error", e2);
        }
    }
}
