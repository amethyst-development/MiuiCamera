package com.xiaomi.onetrack.c;

import A.S;
import A.W;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteBlobTooBigException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.xiaomi.onetrack.api.bd;
import com.xiaomi.onetrack.c.b;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f20127a = 104857600;
    private static final String b = "SystemImpCacheManager";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f20128c = "systemimp_cache";
    private static String d = "systemimp_cache_%s";
    private static volatile s e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f20129f = "system_imp_cache_manager";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f20130h = 307200;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f20131j = "_id ASC";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f20132k = 100;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f20133l = 7;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f20134g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f20135i;

    public static class a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f20136a = "onetrack_cache";
        public static final String b = "events";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f20137c = "_id";
        public static final String d = "appid";
        public static final String e = "event_name";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f20138f = "data";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final String f20139g = "attribute";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f20140h = "timestamp";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f20141i = 1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f20142j = "CREATE TABLE events (_id INTEGER PRIMARY KEY AUTOINCREMENT,appid TEXT,event_name TEXT,data TEXT,attribute TEXT,timestamp INTEGER)";

        public a(Context context) {
            super(context, f20136a, (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(f20142j);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        }
    }

    private s() {
        try {
            this.f20135i = new a(com.xiaomi.onetrack.f.a.a());
            HandlerThread handlerThread = new HandlerThread(f20129f);
            handlerThread.start();
            this.f20134g = new Handler(handlerThread.getLooper());
            c();
        } catch (Throwable th2) {
            com.xiaomi.onetrack.util.r.b(b, "SystemImpCacheManager init Throwable: " + th2.getMessage());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b() {
        if (e == null) {
            synchronized (s.class) {
                try {
                    if (e == null) {
                        e = new s();
                    }
                } finally {
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str, String str2, String str3, String str4) {
        try {
            synchronized (this.f20135i) {
                try {
                    com.xiaomi.onetrack.util.r.a(b, "addEvent->appId: " + str + ", eventName: " + str2);
                    File databasePath = com.xiaomi.onetrack.f.a.a().getDatabasePath(this.f20135i.getDatabaseName());
                    if (databasePath != null && databasePath.length() > 104857600) {
                        com.xiaomi.onetrack.util.r.c(b, "DB size is " + databasePath.length() + " bytes, exceed max size!");
                        return;
                    }
                    SQLiteDatabase writableDatabase = this.f20135i.getWritableDatabase();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("appid", str);
                    contentValues.put("event_name", str2);
                    contentValues.put("attribute", str4);
                    contentValues.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                    byte[] bArrB = com.xiaomi.onetrack.d.a.b(str3);
                    if (bArrB == null) {
                        com.xiaomi.onetrack.util.r.c(b, "encryptedBytes is null");
                        return;
                    }
                    contentValues.put("data", com.xiaomi.onetrack.d.c.a(bArrB));
                    long jInsert = writableDatabase.insert("events", null, contentValues);
                    com.xiaomi.onetrack.util.r.a(b, "doSaveCacheData , row=" + jInsert);
                    if (jInsert == -1) {
                        com.xiaomi.onetrack.util.r.c(b, "doSaveCacheData failed");
                    } else if (com.xiaomi.onetrack.util.r.f20519a) {
                        com.xiaomi.onetrack.util.r.a(b, "添加后，DB 中事件个数为 " + d());
                    }
                } finally {
                }
            }
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.r.b(b, "doSaveData exception: ", e2);
        }
    }

    private static String e() {
        Context contextA = com.xiaomi.onetrack.f.a.a();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(contextA.getFilesDir().getAbsolutePath());
        return W.h(sb2, File.separator, f20128c);
    }

    private void f() {
        try {
            this.f20135i.getWritableDatabase().delete("events", null, null);
            com.xiaomi.onetrack.util.r.a(b, "delete table events");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public long d() {
        try {
            return DatabaseUtils.queryNumEntries(this.f20135i.getReadableDatabase(), "events");
        } catch (Exception e2) {
            S.m(e2, new StringBuilder("getTotalCacheEventsNumberSync failed with "), b);
            return 0L;
        }
    }

    public static s a() {
        if (e == null) {
            b();
        }
        return e;
    }

    public void a(String str, String str2, String str3) {
        if (this.f20134g == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.f20134g.post(new t(this, str, str2, str3));
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006f, code lost:
    
        r0[r1].delete();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void b(String str) {
        File file;
        try {
            com.xiaomi.onetrack.util.r.a(b, "removeObsoleteFile->appId: " + str);
            file = new File(e());
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.r.b(b, "systemimp removeObsoleteEvent error: " + e2.toString());
        }
        if (file.exists() && file.isDirectory()) {
            String str2 = String.format(d, str);
            com.xiaomi.onetrack.util.r.a(b, "removeObsoleteFile->dirFile: " + file.getAbsolutePath() + ", fileName: " + str2);
            File[] fileArrListFiles = file.listFiles();
            int i10 = 0;
            while (true) {
                if (i10 < fileArrListFiles.length) {
                    if (fileArrListFiles[i10].isFile() && fileArrListFiles[i10].getName().equalsIgnoreCase(str2)) {
                        break;
                    } else {
                        i10++;
                    }
                } else {
                    break;
                }
            }
        }
    }

    public void a(String str, String str2, String str3, String str4) {
        if (this.f20134g == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.f20134g.post(new u(this, str, str2, str3, str4));
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00b6: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:22:0x00b6 */
    public b a(String str) {
        Closeable closeable;
        Cursor cursorQuery;
        Closeable closeable2;
        boolean z4;
        synchronized (this.f20135i) {
            try {
                try {
                    try {
                        com.xiaomi.onetrack.util.r.a(b, "getCacheEventsDataSync start");
                        cursorQuery = this.f20135i.getReadableDatabase().query("events", new String[]{"_id", "event_name", "data", "attribute"}, "appid = ? ", new String[]{str}, null, null, f20131j, String.valueOf(100));
                        try {
                            int columnIndex = cursorQuery.getColumnIndex("_id");
                            int columnIndex2 = cursorQuery.getColumnIndex("event_name");
                            int columnIndex3 = cursorQuery.getColumnIndex("data");
                            int columnIndex4 = cursorQuery.getColumnIndex("attribute");
                            ArrayList arrayList = new ArrayList();
                            int length = 0;
                            while (cursorQuery.moveToNext()) {
                                try {
                                    long j10 = cursorQuery.getLong(columnIndex);
                                    String string = cursorQuery.getString(columnIndex2);
                                    String string2 = cursorQuery.getString(columnIndex3);
                                    String string3 = cursorQuery.getString(columnIndex4);
                                    String strA = string2 != null ? com.xiaomi.onetrack.d.a.a(com.xiaomi.onetrack.d.c.a(string2)) : null;
                                    if (TextUtils.isEmpty(strA)) {
                                        continue;
                                    } else {
                                        b.a aVar = new b.a();
                                        aVar.f20057a = j10;
                                        aVar.b = string;
                                        aVar.f20058c = strA;
                                        aVar.d = string3;
                                        arrayList.add(aVar);
                                        length += strA.length();
                                        if (length >= f20130h) {
                                            com.xiaomi.onetrack.util.r.a(b, "reached max len: " + length);
                                            break;
                                        }
                                        continue;
                                    }
                                } catch (Throwable th2) {
                                    com.xiaomi.onetrack.util.r.b(b, "Finally *** error ***", th2);
                                }
                            }
                            if (arrayList.size() > 0) {
                                if (!cursorQuery.isAfterLast()) {
                                    z4 = false;
                                } else if (arrayList.size() == 100) {
                                    com.xiaomi.onetrack.util.r.a(b, "reach max number per one query ");
                                    z4 = false;
                                } else {
                                    com.xiaomi.onetrack.util.r.a(b, "cursor isAfterLast");
                                    z4 = true;
                                }
                                b bVar = new b(arrayList, z4);
                                com.xiaomi.onetrack.util.o.a(cursorQuery);
                                return bVar;
                            }
                        } catch (SQLiteBlobTooBigException e2) {
                            e = e2;
                            com.xiaomi.onetrack.util.r.b(b, "blob too big ***", e);
                            f();
                        } catch (Exception e4) {
                            e = e4;
                            com.xiaomi.onetrack.util.r.b(b, "getEventsDataSync error", e);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        closeable = closeable2;
                        com.xiaomi.onetrack.util.o.a(closeable);
                        throw th;
                    }
                } catch (SQLiteBlobTooBigException e7) {
                    e = e7;
                    cursorQuery = null;
                } catch (Exception e10) {
                    e = e10;
                    cursorQuery = null;
                } catch (Throwable th4) {
                    th = th4;
                    closeable = null;
                    com.xiaomi.onetrack.util.o.a(closeable);
                    throw th;
                }
                com.xiaomi.onetrack.util.o.a(cursorQuery);
                return null;
            } finally {
            }
        }
    }

    public void b(String str, String str2, String str3, String str4) {
        if (this.f20134g != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
            this.f20134g.post(new w(this, str, str2, str3, str4));
        } else {
            com.xiaomi.onetrack.util.r.a(b, "trackPubSubSystemImpCache has id is null");
        }
    }

    public void c(String str) {
        if (this.f20134g != null && !TextUtils.isEmpty(str)) {
            this.f20134g.post(new v(this, str));
        } else {
            com.xiaomi.onetrack.util.r.a(b, "trackPubSubSystemImpCache has id is null");
        }
    }

    public void c() {
        this.f20134g.post(new x(this));
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f2, code lost:
    
        com.xiaomi.onetrack.util.r.a(com.xiaomi.onetrack.c.s.b, "满足条件的记录为空，即将返回, appId=" + r20);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void a(String str, String str2, String str3, String str4, boolean z4) {
        ArrayList<b.a> arrayList;
        boolean zA;
        try {
            try {
                ArrayList<Long> arrayList2 = new ArrayList<>();
                int i10 = 0;
                while (true) {
                    if (i10 > 10000) {
                        com.xiaomi.onetrack.util.r.a(b, "exceed max cycle count, maxCount: " + i10);
                        break;
                    }
                    com.xiaomi.onetrack.util.r.a(b, "cycle start");
                    arrayList2.clear();
                    b bVarA = a(str4);
                    if (bVarA == null || (arrayList = bVarA.f20056a) == null || arrayList.size() == 0) {
                        break;
                    }
                    int i11 = 0;
                    while (true) {
                        if (i11 >= bVarA.f20056a.size()) {
                            break;
                        }
                        b.a aVar = bVarA.f20056a.get(i11);
                        String str5 = aVar.b;
                        String str6 = aVar.f20058c;
                        if (z4) {
                            String strA = aVar.d;
                            if (TextUtils.isEmpty(strA)) {
                                strA = com.xiaomi.onetrack.util.a.a();
                            }
                            zA = bd.a().a(str, str2, str3, str4, str5, str6, strA);
                        } else {
                            zA = bd.a().a(str5, str6, str4);
                        }
                        if (!zA) {
                            com.xiaomi.onetrack.util.r.a(b, "Failed to trackEvent by binder, break!");
                            break;
                        } else {
                            arrayList2.add(Long.valueOf(aVar.f20057a));
                            i11++;
                        }
                    }
                    if (a(arrayList2) == 0) {
                        com.xiaomi.onetrack.util.r.b(b, "Delete DB failed!,eventIds.size:" + arrayList2.size());
                        break;
                    }
                    if (arrayList2.size() != bVarA.f20056a.size()) {
                        com.xiaomi.onetrack.util.r.c(b, "Failed to trackEvent by binder, exit cycle!");
                        break;
                    } else {
                        if (bVarA.b) {
                            com.xiaomi.onetrack.util.r.a(b, "No more records for appId=" + str4);
                            break;
                        }
                        i10++;
                    }
                }
            } catch (Exception e2) {
                com.xiaomi.onetrack.util.r.b(b, "trackSystemImpCache error: " + e2.getMessage());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public int a(ArrayList<Long> arrayList) {
        synchronized (this.f20135i) {
            if (arrayList != null) {
                try {
                    if (arrayList.size() != 0) {
                        try {
                            SQLiteDatabase writableDatabase = this.f20135i.getWritableDatabase();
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
                            com.xiaomi.onetrack.util.r.a(b, "*** *** deleted events count " + iDelete);
                            com.xiaomi.onetrack.util.r.a(b, "after delete DB record remains=" + d());
                            return iDelete;
                        } catch (Exception e2) {
                            com.xiaomi.onetrack.util.r.b(b, "deleteEventsSync error, e: ", e2);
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
}
