package com.xiaomi.onetrack.c;

import A.S;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteBlobTooBigException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.xiaomi.onetrack.api.am;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.poi.ss.usermodel.DateUtil;

/* JADX INFO: loaded from: classes6.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20098a = "PubSubEventManager";
    private static n b = null;
    private static final int d = 1000;
    private static final int e = 204800;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f20099f = 512000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f20100g = 307200;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f20101h = 7;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f20102i = 300;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f20103j = "priority ASC, _id ASC";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile boolean f20104k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f20105l = 5242880;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f20106c = new a(com.xiaomi.onetrack.f.a.a());

    public static class a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f20107a = "ot_ps_sdk";
        public static final String b = "otps_events";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f20108c = "_id";
        public static final String d = "appid";
        public static final String e = "package";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f20109f = "projectid";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final String f20110g = "topic";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f20111h = "data";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f20112i = "attribute";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final String f20113j = "timestamp";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final String f20114k = "event_name";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final String f20115l = "priority";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int f20116m = 1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f20117n = "CREATE TABLE otps_events (_id INTEGER PRIMARY KEY AUTOINCREMENT,appid TEXT,package TEXT,event_name TEXT,projectid TEXT,topic TEXT,data BLOB,attribute BLOB,priority INTEGER,timestamp INTEGER)";

        public a(Context context) {
            super(context, f20107a, (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(f20117n);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        }
    }

    private n() {
        d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b() {
        if (b == null) {
            synchronized (n.class) {
                try {
                    if (b == null) {
                        b = new n();
                    }
                } finally {
                }
            }
        }
    }

    private void g() {
        try {
            this.f20106c.getWritableDatabase().delete(a.b, null, null);
            a(true);
            com.xiaomi.onetrack.util.r.a(f20098a, "delete table otps_events");
        } catch (Exception e2) {
            S.m(e2, new StringBuilder("delete table error: "), f20098a);
        }
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0096: MOVE (r2 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:11:0x0096 */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ac c() throws Throwable {
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursor2;
        boolean z4;
        try {
            try {
                cursorQuery = this.f20106c.getReadableDatabase().query(a.b, null, null, null, null, null, f20103j, String.valueOf(300));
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
                            com.xiaomi.onetrack.util.r.b(f20098a, "*** error ***", e2);
                        }
                        int length = i11 + blob.length;
                        if (length >= f20105l) {
                            com.xiaomi.onetrack.util.r.a(f20098a, "reached max len: " + length);
                            break;
                        }
                        i11 = length;
                    }
                    int i12 = i10;
                    if (arrayList2.size() > 0) {
                        if (!cursorQuery.isAfterLast()) {
                            z4 = false;
                        } else if (i12 == 300) {
                            com.xiaomi.onetrack.util.r.a(f20098a, "cursor max one query number");
                            z4 = false;
                        } else {
                            com.xiaomi.onetrack.util.r.a(f20098a, "cursor isAfterLast");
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
                    com.xiaomi.onetrack.util.r.b(f20098a, "blob too big ***", e);
                    g();
                    if (cursorQuery == null) {
                        return null;
                    }
                } catch (Exception e7) {
                    e = e7;
                    com.xiaomi.onetrack.util.r.a(f20098a, "", e);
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

    public void d() {
        c.a(new p(this));
    }

    public synchronized boolean e() {
        return f20104k;
    }

    public long f() {
        return DatabaseUtils.queryNumEntries(this.f20106c.getReadableDatabase(), a.b);
    }

    public static n a() {
        if (b == null) {
            b();
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str, String str2, com.xiaomi.onetrack.f.b bVar, Map<String, String> map, boolean z4) throws Throwable {
        boolean z7 = false;
        try {
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.r.b(f20098a, "addEvent exception: ", e2);
        }
        synchronized (this.f20106c) {
            if (bVar != null) {
                try {
                    if (bVar.i() && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                        byte[] bArrB = com.xiaomi.onetrack.d.a.b(bVar.g().toString());
                        if (!z4 && !"onetrack_bug_report".equals(bVar.e())) {
                            if (bArrB.length > e) {
                                com.xiaomi.onetrack.util.r.b(f20098a, "Too large data, discard ***");
                                com.xiaomi.onetrack.h.d.b.a(bVar.c(), bVar.e(), com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20306o, 1);
                                a(str, str2, bVar, map, com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20306o);
                                return false;
                            }
                        } else if (bArrB.length > f20099f) {
                            com.xiaomi.onetrack.util.r.b(f20098a, "ad or bug Too large data, discard ***");
                            com.xiaomi.onetrack.h.d.b.a(bVar.c(), bVar.e(), com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20306o, 1);
                            a(str, str2, bVar, map, com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20306o);
                            return false;
                        }
                        SQLiteDatabase writableDatabase = this.f20106c.getWritableDatabase();
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("appid", bVar.c());
                        contentValues.put("package", bVar.d());
                        contentValues.put("event_name", bVar.e());
                        contentValues.put(a.f20109f, str);
                        contentValues.put(a.f20110g, str2);
                        contentValues.put("attribute", com.xiaomi.onetrack.util.d.a((Object) map));
                        contentValues.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                        contentValues.put("data", bArrB);
                        contentValues.put("priority", Integer.valueOf(bVar.f()));
                        long jInsert = writableDatabase.insert(a.b, null, contentValues);
                        com.xiaomi.onetrack.util.r.a(f20098a, "DB-Thread: addOTMessageToDatabase , row=" + jInsert);
                        boolean z10 = jInsert != -1;
                        if (z10) {
                            try {
                                if (com.xiaomi.onetrack.util.r.f20519a) {
                                    com.xiaomi.onetrack.util.r.a(f20098a, "添加后，DB 中事件个数为 " + f());
                                }
                                a(false);
                            } catch (Throwable th2) {
                                th = th2;
                                z7 = z10;
                                throw th;
                            }
                        }
                        z7 = z10;
                        if (z7) {
                            com.xiaomi.onetrack.h.d.b.a(bVar.c(), bVar.e(), com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20303l, 1);
                        } else {
                            com.xiaomi.onetrack.h.d.b.a(bVar.c(), bVar.e(), com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20307p, 1);
                            a(str, str2, bVar, map, com.xiaomi.onetrack.h.d.a.f20300i, com.xiaomi.onetrack.h.d.a.f20307p);
                        }
                        return z7;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            com.xiaomi.onetrack.util.r.c(f20098a, "addEventToDatabase message is inValid. topic:" + str2 + ", data EventName:" + bVar.e() + ", projectId:" + str);
            return false;
        }
    }

    public synchronized void a(String str, String str2, com.xiaomi.onetrack.f.b bVar, Map<String, String> map, boolean z4) {
        c.a(new o(this, str, str2, bVar, map, z4));
    }

    public boolean a(ac acVar) {
        synchronized (this.f20106c) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                if (acVar != null) {
                    try {
                        ArrayList<y> arrayList = acVar.f20039a;
                        if (arrayList != null && arrayList.size() != 0) {
                            SQLiteDatabase writableDatabase = this.f20106c.getWritableDatabase();
                            try {
                                writableDatabase.beginTransaction();
                                for (y yVar : acVar.f20039a) {
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("appid", yVar.b());
                                    contentValues.put("package", yVar.c());
                                    contentValues.put("event_name", yVar.j());
                                    contentValues.put(a.f20109f, yVar.d());
                                    contentValues.put(a.f20110g, yVar.e());
                                    contentValues.put("attribute", com.xiaomi.onetrack.util.d.a((Object) yVar.h()));
                                    contentValues.put("timestamp", Long.valueOf(yVar.i()));
                                    contentValues.put("data", yVar.f());
                                    contentValues.put("priority", Integer.valueOf(yVar.g()));
                                    com.xiaomi.onetrack.util.r.a(f20098a, "DB-Thread: EventManager.addTransformDataToDB , row=" + writableDatabase.insert(a.b, null, contentValues));
                                }
                                a(false);
                                writableDatabase.setTransactionSuccessful();
                                try {
                                    writableDatabase.endTransaction();
                                } catch (Exception e2) {
                                    com.xiaomi.onetrack.util.r.b(f20098a, "addTransformDataToDB Exception while endTransaction:" + e2);
                                }
                                return true;
                            } catch (Exception e4) {
                                e = e4;
                                sQLiteDatabase = writableDatabase;
                                com.xiaomi.onetrack.util.r.a(f20098a, "DB-Thread: addTransformDataToDB , exception:" + e.getMessage());
                                if (sQLiteDatabase != null) {
                                    try {
                                        sQLiteDatabase.endTransaction();
                                    } catch (Exception e7) {
                                        com.xiaomi.onetrack.util.r.b(f20098a, "addTransformDataToDB Exception while endTransaction:" + e7);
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
                                        com.xiaomi.onetrack.util.r.b(f20098a, "addTransformDataToDB Exception while endTransaction:" + e10);
                                    }
                                }
                                throw th;
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                    }
                }
                com.xiaomi.onetrack.util.r.a(f20098a, "TransformEvent记录为空，即将返回");
                return false;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r33v0, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r33v1, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r33v2, resolved type: java.lang.String */
    /* JADX WARN: Can't wrap try/catch for region: R(11:7|(2:9|(5:99|11|89|12|13)(1:20))(1:21)|(1:23)(1:24)|25|(1:(1:32)(6:34|94|35|36|39|(2:42|(2:101|44)(1:46))(2:100|41)))(1:29)|30|94|35|36|39|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:49|(2:51|(5:53|60|85|61|62)(1:54))(2:56|(1:58)(1:59))|55|60|85|61|62) */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00f4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f5, code lost:
    
        com.xiaomi.onetrack.util.r.b(com.xiaomi.onetrack.c.n.f20098a, "*** error ***", r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00aa: MOVE (r3 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:15:0x00aa */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0185 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q a(int i10) {
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursor2;
        boolean z4;
        boolean z7;
        Map map;
        Map map2;
        q qVar = null;
        try {
            try {
                cursorQuery = this.f20106c.getReadableDatabase().query(a.b, null, null, null, null, null, f20103j, String.valueOf(300));
                try {
                    int columnIndex = cursorQuery.getColumnIndex("_id");
                    cursorQuery.getColumnIndex("appid");
                    int columnIndex2 = cursorQuery.getColumnIndex(a.f20109f);
                    int columnIndex3 = cursorQuery.getColumnIndex(a.f20110g);
                    int columnIndex4 = cursorQuery.getColumnIndex("data");
                    int columnIndex5 = cursorQuery.getColumnIndex("attribute");
                    int columnIndex6 = cursorQuery.getColumnIndex("timestamp");
                    int columnIndex7 = cursorQuery.getColumnIndex("priority");
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    boolean z10 = true;
                    boolean z11 = true;
                    int i11 = 0;
                    int i12 = 0;
                    while (true) {
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                        long j10 = cursorQuery.getLong(columnIndex);
                        String string = cursorQuery.getString(columnIndex2);
                        String string2 = cursorQuery.getString(columnIndex3);
                        byte[] blob = cursorQuery.getBlob(columnIndex5);
                        byte[] blob2 = cursorQuery.getBlob(columnIndex4);
                        long j11 = cursorQuery.getLong(columnIndex6);
                        if (z11) {
                            int i13 = cursorQuery.getInt(columnIndex7);
                            if (i13 > i10) {
                                com.xiaomi.onetrack.util.r.a(f20098a, "ps no records of priority[" + i10 + "], first record priority=" + i13);
                                try {
                                    cursorQuery.close();
                                } catch (Exception unused) {
                                }
                                return qVar;
                            }
                            z7 = false;
                        } else {
                            z7 = z11;
                        }
                        String strA = blob2 != null ? com.xiaomi.onetrack.d.a.a(blob2) : qVar;
                        Object objA = com.xiaomi.onetrack.util.d.a(blob);
                        if (objA != null && (objA instanceof Map)) {
                            map2 = (Map) objA;
                        } else if (objA == null) {
                            map2 = new HashMap();
                        } else {
                            map = null;
                            arrayList.add(new m(j10, string, string2, strA, map, j11));
                            arrayList2.add(Long.valueOf(j10));
                            i11++;
                            int length = i12 + strA.length();
                            if (arrayList.size() >= 1000) {
                                break;
                            }
                            if (length >= f20100g) {
                                com.xiaomi.onetrack.util.r.a(f20098a, "reached max len: " + length);
                                break;
                            }
                            i12 = length;
                            z11 = z7;
                            qVar = null;
                        }
                        map = map2;
                        arrayList.add(new m(j10, string, string2, strA, map, j11));
                        arrayList2.add(Long.valueOf(j10));
                        i11++;
                        int length2 = i12 + strA.length();
                        if (arrayList.size() >= 1000) {
                        }
                    }
                    int i14 = i11;
                    if (arrayList2.size() > 0) {
                        if (cursorQuery.isAfterLast()) {
                            if (i14 == 300) {
                                com.xiaomi.onetrack.util.r.a(f20098a, "cursor max one query number");
                                z4 = false;
                                q qVar2 = new q(arrayList, i14, arrayList2, z4);
                                cursorQuery.close();
                                return qVar2;
                            }
                            com.xiaomi.onetrack.util.r.a(f20098a, "cursor isAfterLast");
                        } else if (cursorQuery.getInt(columnIndex7) <= i10) {
                            z10 = false;
                        }
                        z4 = z10;
                        q qVar22 = new q(arrayList, i14, arrayList2, z4);
                        cursorQuery.close();
                        return qVar22;
                    }
                } catch (SQLiteBlobTooBigException e2) {
                    e = e2;
                    com.xiaomi.onetrack.util.r.b(f20098a, "blob too big ***", e);
                    g();
                    if (cursorQuery == null) {
                        return null;
                    }
                } catch (Exception e4) {
                    e = e4;
                    com.xiaomi.onetrack.util.r.a(f20098a, "", e);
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
        } catch (SQLiteBlobTooBigException e7) {
            e = e7;
            cursorQuery = null;
        } catch (Exception e10) {
            e = e10;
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

    public int b(List<m> list) {
        synchronized (this.f20106c) {
            if (list != null) {
                try {
                    if (list.size() != 0) {
                        try {
                            SQLiteDatabase writableDatabase = this.f20106c.getWritableDatabase();
                            boolean z4 = true;
                            StringBuilder sb2 = new StringBuilder(((Long.toString(list.get(0).b()).length() + 1) * list.size()) + 16);
                            sb2.append("_id");
                            sb2.append(" in (");
                            int size = list.size();
                            boolean z7 = false;
                            for (int i10 = 0; i10 < size; i10++) {
                                if (com.xiaomi.onetrack.util.ae.a(list.get(i10).g(), DateUtil.DAY_MILLISECONDS)) {
                                    if (i10 == size - 1) {
                                        sb2.append(list.get(i10).b());
                                    } else {
                                        sb2.append(list.get(i10).b());
                                        sb2.append(com.xiaomi.onetrack.util.ab.b);
                                    }
                                    z7 = true;
                                }
                            }
                            sb2.append(")");
                            if (!z7) {
                                return 0;
                            }
                            com.xiaomi.onetrack.util.r.a(f20098a, "*** *** deleted events sb id " + sb2.toString());
                            int iDelete = writableDatabase.delete(a.b, sb2.toString(), null);
                            com.xiaomi.onetrack.util.r.a(f20098a, "*** *** deleted events count " + iDelete);
                            long jF = a().f();
                            if (jF != 0) {
                                z4 = false;
                            }
                            a(z4);
                            com.xiaomi.onetrack.util.r.a(f20098a, "after delete DB record remains=" + jF);
                            return iDelete;
                        } catch (Exception e2) {
                            com.xiaomi.onetrack.util.r.b(f20098a, "e=" + e2);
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

    private void a(String str, String str2, com.xiaomi.onetrack.f.b bVar, Map<String, String> map, String str3, String str4) {
        if (!com.xiaomi.onetrack.h.a.a.a().b(bVar.c(), bVar.e())) {
            com.xiaomi.onetrack.util.r.a(f20098a, "trackFailedEvent, should not record");
            return;
        }
        try {
            a(str, str2, am.a(bVar, str3, str4), map, false);
            com.xiaomi.onetrack.h.a.a.a().c(bVar.c(), bVar.e());
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.r.b(f20098a, "trackFailedEvent error", e2);
        }
    }

    public int a(List<m> list) {
        if (list == null || list.size() == 0) {
            return 0;
        }
        ArrayList<Long> arrayList = new ArrayList<>();
        Iterator<m> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(it.next().b()));
        }
        return a(arrayList);
    }

    public int a(ArrayList<Long> arrayList) {
        int iDelete;
        synchronized (this.f20106c) {
            try {
                try {
                    SQLiteDatabase writableDatabase = this.f20106c.getWritableDatabase();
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
                    iDelete = writableDatabase.delete(a.b, sb2.toString(), null);
                    com.xiaomi.onetrack.util.r.a(f20098a, "*** *** deleted events count " + iDelete);
                    long jF = a().f();
                    if (jF != 0) {
                        z4 = false;
                    }
                    a(z4);
                    com.xiaomi.onetrack.util.r.a(f20098a, "after delete DB record remains=" + jF);
                } catch (Exception e2) {
                    com.xiaomi.onetrack.util.r.b(f20098a, "e=" + e2);
                    return 0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iDelete;
    }

    public synchronized void a(boolean z4) {
        f20104k = z4;
    }
}
