package com.xiaomi.onetrack.a;

import A.S;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteBlobTooBigException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.xiaomi.onetrack.b.m;
import com.xiaomi.onetrack.util.ab;
import com.xiaomi.onetrack.util.r;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f19688a = "AdMonitorManager";
    private static final int b = 204800;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f19689c = 100;
    private static final int d = 4;
    private static final int e = 300;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f19690f = "_id ASC";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f19691g = 7;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static a f19692h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C0282a f19693i = new C0282a(com.xiaomi.onetrack.f.a.a());

    /* JADX INFO: renamed from: com.xiaomi.onetrack.a.a$a, reason: collision with other inner class name */
    public static class C0282a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f19694a = "onetrack_ad";
        public static final String b = "monitor";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f19695c = "_id";
        public static final String d = "appid";
        public static final String e = "package";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f19696f = "event_name";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final String f19697g = "url";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f19698h = "timestamp";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f19699i = "send_count";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f19700j = 1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f19701k = "CREATE TABLE monitor (_id INTEGER PRIMARY KEY AUTOINCREMENT,appid TEXT,package TEXT,event_name TEXT,url TEXT,send_count INTEGER DEFAULT 0,timestamp INTEGER)";

        public C0282a(Context context) {
            super(context, f19694a, (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(f19701k);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        }
    }

    private a() {
        c();
    }

    private void f() {
        try {
            this.f19693i.getWritableDatabase().delete(C0282a.b, null, null);
            r.a(f19688a, "delete table monitor");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0095: MOVE (r9 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:17:0x0095 */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ec A[Catch: all -> 0x00d9, PHI: r10
      0x00ec: PHI (r10v4 android.database.Cursor) = (r10v3 android.database.Cursor), (r10v5 android.database.Cursor) binds: [B:42:0x00ea, B:46:0x00fa] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #3 {, blocks: (B:30:0x00d4, B:31:0x00d7, B:51:0x0101, B:52:0x0104, B:43:0x00ec, B:48:0x00fd), top: B:56:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0101 A[Catch: all -> 0x00d9, TryCatch #3 {, blocks: (B:30:0x00d4, B:31:0x00d7, B:51:0x0101, B:52:0x0104, B:43:0x00ec, B:48:0x00fd), top: B:56:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.xiaomi.onetrack.a.c.a b() {
        Cursor cursorQuery;
        Cursor cursor;
        int i10;
        synchronized (this.f19693i) {
            Cursor cursor2 = null;
            try {
                try {
                    cursorQuery = this.f19693i.getReadableDatabase().query(C0282a.b, null, null, null, null, null, f19690f);
                    try {
                        int columnIndex = cursorQuery.getColumnIndex("_id");
                        cursorQuery.getColumnIndex("appid");
                        cursorQuery.getColumnIndex("package");
                        cursorQuery.getColumnIndex("event_name");
                        int columnIndex2 = cursorQuery.getColumnIndex("timestamp");
                        int columnIndex3 = cursorQuery.getColumnIndex("url");
                        int columnIndex4 = cursorQuery.getColumnIndex(C0282a.f19699i);
                        ArrayList arrayList = new ArrayList();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        int i11 = 0;
                        while (true) {
                            if (!cursorQuery.moveToNext()) {
                                i10 = i11;
                                break;
                            }
                            int i12 = cursorQuery.getInt(columnIndex4);
                            long j10 = cursorQuery.getLong(columnIndex2);
                            if (a(jCurrentTimeMillis, j10, i12)) {
                                int i13 = cursorQuery.getInt(columnIndex);
                                String string = cursorQuery.getString(columnIndex3);
                                com.xiaomi.onetrack.a.b.a aVar = new com.xiaomi.onetrack.a.b.a();
                                aVar.b(string);
                                aVar.a(i13);
                                aVar.a(j10);
                                aVar.b(i12);
                                arrayList.add(aVar);
                                i10 = i11 + 1;
                                if (i10 >= 100) {
                                    break;
                                }
                                i11 = i10;
                            }
                        }
                        boolean z4 = true;
                        if (arrayList.size() > 0) {
                            r.a(f19688a, "get ad monitor size :" + arrayList.size());
                            if (cursorQuery.isAfterLast()) {
                                r.a(f19688a, "cursor isAfterLast");
                            } else {
                                z4 = false;
                            }
                        }
                        com.xiaomi.onetrack.a.c.a aVar2 = new com.xiaomi.onetrack.a.c.a(i10, arrayList, z4);
                        cursorQuery.close();
                        return aVar2;
                    } catch (SQLiteBlobTooBigException e2) {
                        e = e2;
                        r.b(f19688a, "blob too big ***", e);
                        f();
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    } catch (Exception e4) {
                        e = e4;
                        r.a(f19688a, "", e);
                        if (cursorQuery != null) {
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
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
                if (cursor2 != null) {
                }
                throw th;
            }
        }
    }

    public void c() {
        com.xiaomi.onetrack.a.a.a.a(new c(this), 1000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0096 A[Catch: all -> 0x0074, TryCatch #2 {, blocks: (B:15:0x0070, B:26:0x0091, B:30:0x0096, B:31:0x0099, B:25:0x008e), top: B:36:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d() {
        Cursor cursor;
        synchronized (this.f19693i) {
            try {
                SQLiteDatabase writableDatabase = this.f19693i.getWritableDatabase();
                String[] strArr = {Long.toString(4L)};
                Cursor cursorQuery = writableDatabase.query(C0282a.b, new String[]{"timestamp"}, "send_count >= ? ", strArr, null, null, f19690f);
                try {
                    if (cursorQuery.getCount() != 0) {
                        r.a(f19688a, "*** deleted obsolete ad monitor count=" + writableDatabase.delete(C0282a.b, "send_count >= ? ", strArr));
                    }
                    if (r.f20519a) {
                        r.a(f19688a, "after delete obsolete ad monitor record remains=" + e());
                    }
                    cursorQuery.close();
                } catch (Exception e2) {
                    e = e2;
                    cursor = cursorQuery;
                    try {
                        r.d(f19688a, "remove obsolete ad monitor failed with " + e);
                        if (cursor != null) {
                            cursor.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    cursor = cursorQuery;
                    if (cursor != null) {
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                cursor = null;
            } catch (Throwable th4) {
                th = th4;
                cursor = null;
            }
        }
    }

    public long e() {
        try {
            return DatabaseUtils.queryNumEntries(this.f19693i.getReadableDatabase(), C0282a.b);
        } catch (Exception e2) {
            S.m(e2, new StringBuilder("getTotalEventsNumberSync failed with "), f19688a);
            return 0L;
        }
    }

    public static a a() {
        if (f19692h == null) {
            a(com.xiaomi.onetrack.f.a.a());
        }
        return f19692h;
    }

    public static void a(Context context) {
        if (f19692h == null) {
            synchronized (a.class) {
                try {
                    if (f19692h == null) {
                        f19692h = new a();
                    }
                } finally {
                }
            }
        }
    }

    public void a(com.xiaomi.onetrack.f.b bVar) {
        try {
            com.xiaomi.onetrack.a.a.a.a(new b(this, bVar));
        } catch (Throwable th2) {
            r.a(f19688a, "filterAdMonitor Throwable：" + th2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long a(com.xiaomi.onetrack.a.b.a aVar) {
        synchronized (this.f19693i) {
            try {
                if (!aVar.h()) {
                    r.c(f19688a, "addAdMonitorToDatabase event is inValid, event:" + aVar.a());
                    return -1L;
                }
                SQLiteDatabase writableDatabase = this.f19693i.getWritableDatabase();
                ContentValues contentValues = new ContentValues();
                contentValues.put("appid", aVar.e());
                contentValues.put("package", aVar.f());
                contentValues.put("event_name", aVar.a());
                contentValues.put("timestamp", Long.valueOf(aVar.d()));
                contentValues.put("url", aVar.c());
                long jInsert = writableDatabase.insert(C0282a.b, null, contentValues);
                r.a(f19688a, "DB-Thread: AdMonitorManager.addAdMonitorToDatabase , row=" + jInsert);
                if (r.f20519a) {
                    r.a(f19688a, "添加后，ad monitor url 中事件个数为 " + e());
                }
                return jInsert;
            } catch (Throwable th2) {
                r.a(f19688a, "addAdMonitorToDatabase Throwable：" + th2.getMessage());
                return -1L;
            }
        }
    }

    public int a(ArrayList<Integer> arrayList) {
        synchronized (this.f19693i) {
            if (arrayList != null) {
                try {
                    if (arrayList.size() != 0) {
                        try {
                            SQLiteDatabase writableDatabase = this.f19693i.getWritableDatabase();
                            StringBuilder sb2 = new StringBuilder(((Long.toString(arrayList.get(0).intValue()).length() + 1) * arrayList.size()) + 16);
                            sb2.append("_id");
                            sb2.append(" in (");
                            sb2.append(arrayList.get(0));
                            int size = arrayList.size();
                            for (int i10 = 1; i10 < size; i10++) {
                                sb2.append(ab.b);
                                sb2.append(arrayList.get(i10));
                            }
                            sb2.append(")");
                            int iDelete = writableDatabase.delete(C0282a.b, sb2.toString(), null);
                            r.a(f19688a, "*** *** deleted ad monitor count " + iDelete);
                            if (r.f20519a) {
                                r.a(f19688a, "after delete ad monitor record remains=" + e());
                            }
                            return iDelete;
                        } catch (Exception e2) {
                            r.b(f19688a, "e=" + e2);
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

    /* JADX DEBUG: Another duplicated slice has different insns count: {[GOTO]}, finally: {[GOTO, CONST_STR, CONSTRUCTOR, CONST_STR, INVOKE, INVOKE, INVOKE, INVOKE, INVOKE, MOVE_EXCEPTION, INVOKE, INVOKE, MOVE_EXCEPTION, IF] complete} */
    public void b(ArrayList<Integer> arrayList) {
        String str;
        String str2;
        synchronized (this.f19693i) {
            try {
            } catch (Throwable th2) {
                r.a(f19688a, "addAdMonitorsRetryCount Throwable:" + th2.getMessage());
            } finally {
            }
            if (arrayList != null) {
                if (arrayList.size() > 0) {
                    SQLiteDatabase writableDatabase = null;
                    try {
                        try {
                            writableDatabase = this.f19693i.getWritableDatabase();
                            writableDatabase.beginTransaction();
                            for (Integer num : arrayList) {
                                num.intValue();
                                writableDatabase.execSQL("update " + C0282a.b + " set " + C0282a.f19699i + " = " + C0282a.f19699i + " + 1 where _id = " + num);
                            }
                            writableDatabase.setTransactionSuccessful();
                            try {
                                writableDatabase.endTransaction();
                                writableDatabase.close();
                            } catch (Exception e2) {
                                str = f19688a;
                                str2 = "addAdMonitorsRetryCount endTransaction error: " + e2.getMessage();
                                r.b(str, str2);
                            }
                        } catch (Exception e4) {
                            r.b(f19688a, "addAdMonitorsRetryCount Exception: " + e4.getMessage());
                            if (writableDatabase != null) {
                                try {
                                    writableDatabase.endTransaction();
                                    writableDatabase.close();
                                } catch (Exception e7) {
                                    str = f19688a;
                                    str2 = "addAdMonitorsRetryCount endTransaction error: " + e7.getMessage();
                                    r.b(str, str2);
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
        }
    }

    public boolean a(long j10, long j11, int i10) {
        if (i10 <= 0) {
            return true;
        }
        if (i10 < 4) {
            return Math.abs(j10 - j11) >= ((long) m.a(i10 - 1));
        }
        return false;
    }
}
