package com.xiaomi.onetrack.h.b;

import A.S;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Pair;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.xiaomi.onetrack.util.ae;
import com.xiaomi.onetrack.util.o;
import com.xiaomi.onetrack.util.r;
import java.util.HashMap;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f20287a = 7;
    private static final String b = "OTMonitorDBManager";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static b f20288c;
    private a d = new a(com.xiaomi.onetrack.f.a.a());

    private b() {
        c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private Pair<Integer, String> c(SQLiteDatabase sQLiteDatabase, Cursor cursor) {
        try {
            Cursor cursorQuery = sQLiteDatabase.query(a.b, new String[]{"app_id", "date"}, "date < ? ", new String[]{String.valueOf(ae.a(0))}, null, null, "date DESC", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            if (cursorQuery == null || !cursorQuery.moveToNext()) {
                return null;
            }
            return new Pair<>(Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("date"))), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("app_id")));
        } catch (Exception e) {
            S.m(e, new StringBuilder("getKeyFromEventStats error: "), b);
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public com.xiaomi.onetrack.h.c.a b() {
        try {
            FutureTask futureTask = new FutureTask(new c(this));
            com.xiaomi.onetrack.h.d.b.a(futureTask);
            com.xiaomi.onetrack.h.c.a aVar = (com.xiaomi.onetrack.h.c.a) futureTask.get(10L, TimeUnit.SECONDS);
            if (aVar != null) {
                return aVar;
            }
            return null;
        } catch (Exception e) {
            S.m(e, new StringBuilder("getRequestFailedInfo futureTask error: "), b);
            return null;
        }
    }

    public static b a() {
        if (f20288c == null) {
            synchronized (b.class) {
                try {
                    if (f20288c == null) {
                        f20288c = new b();
                    }
                } finally {
                }
            }
        }
        return f20288c;
    }

    public void a(String str, int i10, String str2, String str3, int i11) {
        try {
            synchronized (this.d) {
                try {
                    SQLiteDatabase writableDatabase = this.d.getWritableDatabase();
                    int iA = a(writableDatabase, str, i10, str2, str3);
                    r.a(b, "addAppStatsRecord countInDB: " + iA);
                    if (iA > 0) {
                        writableDatabase.execSQL("UPDATE app_stats SET count = count + ? WHERE app_id = ? AND date = ? AND stage = ? AND reason = ?", new Object[]{Integer.valueOf(i11), str, Integer.valueOf(i10), str2, str3});
                    } else {
                        writableDatabase.execSQL("INSERT INTO app_stats (app_id, date, stage, reason, count) VALUES (?, ?, ?, ?, ?)", new Object[]{str, Integer.valueOf(i10), str2, str3, Integer.valueOf(i11)});
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception e) {
            S.m(e, new StringBuilder("addAppStatsRecord error: "), b);
        }
    }

    private Pair<Integer, String> b(SQLiteDatabase sQLiteDatabase, Cursor cursor) {
        try {
            Cursor cursorQuery = sQLiteDatabase.query(a.f20276a, new String[]{"app_id", "date"}, "date < ? ", new String[]{String.valueOf(ae.a(0))}, null, null, "date DESC", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            if (cursorQuery == null || !cursorQuery.moveToNext()) {
                return null;
            }
            return new Pair<>(Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("date"))), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("app_id")));
        } catch (Exception e) {
            S.m(e, new StringBuilder("getKeyFromAppStats error: "), b);
            return null;
        }
    }

    public void c() {
        com.xiaomi.onetrack.h.d.b.a(new d(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, Integer> b(SQLiteDatabase sQLiteDatabase, Cursor cursor, int i10, String str) {
        HashMap<String, Integer> map = new HashMap<>();
        try {
            Cursor cursorQuery = sQLiteDatabase.query(a.b, new String[]{"event", a.f20280h}, "app_id = ? AND date = ?", new String[]{str, String.valueOf(i10)}, null, null, null);
            while (cursorQuery.moveToNext()) {
                map.put(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("event")), Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(a.f20280h))));
            }
        } catch (Exception e) {
            S.m(e, new StringBuilder("getEventStats error: "), b);
        }
        return map;
    }

    public void a(String str, int i10, String str2, int i11) {
        try {
            synchronized (this.d) {
                try {
                    SQLiteDatabase writableDatabase = this.d.getWritableDatabase();
                    int iA = a(writableDatabase, str, i10, str2);
                    r.a(b, "addEventStatsRecord countInDB: " + iA);
                    if (iA > 0) {
                        writableDatabase.execSQL("UPDATE event_stats SET count = count + ? WHERE app_id = ? AND date = ? AND event = ?", new Object[]{Integer.valueOf(i11), str, Integer.valueOf(i10), str2});
                    } else {
                        writableDatabase.execSQL("INSERT INTO event_stats (app_id, date, event, count) VALUES (?, ?, ?, ?)", new Object[]{str, Integer.valueOf(i10), str2, Integer.valueOf(i11)});
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception e) {
            S.m(e, new StringBuilder("addEventStatsRecord error: "), b);
        }
    }

    private int a(SQLiteDatabase sQLiteDatabase, String str, int i10, String str2, String str3) {
        Cursor cursorQuery = null;
        int i11 = 0;
        try {
            try {
                cursorQuery = sQLiteDatabase.query(a.f20276a, new String[]{a.f20280h}, "app_id = ? AND date = ? AND stage = ? AND reason = ?", new String[]{str, String.valueOf(i10), str2, str3}, null, null, null);
                if (cursorQuery != null && cursorQuery.moveToFirst()) {
                    i11 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(a.f20280h));
                }
            } catch (Exception e) {
                r.b(b, "getAppStatsRecordCount error: " + e.getMessage());
            }
            return i11;
        } finally {
            o.b(cursorQuery);
        }
    }

    private int a(SQLiteDatabase sQLiteDatabase, String str, int i10, String str2) {
        Cursor cursorQuery = null;
        int i11 = 0;
        try {
            try {
                cursorQuery = sQLiteDatabase.query(a.b, new String[]{a.f20280h}, "app_id = ? AND date = ? AND event = ?", new String[]{str, String.valueOf(i10), str2}, null, null, null);
                if (cursorQuery != null && cursorQuery.moveToFirst()) {
                    i11 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(a.f20280h));
                }
            } catch (Exception e) {
                r.b(b, "getEventStatsRecordCount error: " + e.getMessage());
            }
            return i11;
        } finally {
            o.b(cursorQuery);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Pair<Integer, String> a(SQLiteDatabase sQLiteDatabase, Cursor cursor) {
        Pair<Integer, String> pairB = b(sQLiteDatabase, cursor);
        return pairB == null ? c(sQLiteDatabase, cursor) : pairB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, HashMap<String, Integer>> a(SQLiteDatabase sQLiteDatabase, Cursor cursor, int i10, String str) {
        HashMap<String, HashMap<String, Integer>> map = new HashMap<>();
        try {
            Cursor cursorQuery = sQLiteDatabase.query(a.f20276a, new String[]{a.f20278f, a.f20279g, a.f20280h}, "app_id = ? AND date = ?", new String[]{str, String.valueOf(i10)}, "stage, reason", null, null);
            while (cursorQuery.moveToNext()) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(a.f20278f));
                String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(a.f20279g));
                int i11 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(a.f20280h));
                if (map.containsKey(string)) {
                    map.get(string).put(string2, Integer.valueOf(i11));
                } else {
                    HashMap<String, Integer> map2 = new HashMap<>();
                    map2.put(string2, Integer.valueOf(i11));
                    map.put(string, map2);
                }
            }
        } catch (Exception e) {
            S.m(e, new StringBuilder("getAppStats error: "), b);
        }
        return map;
    }

    public void a(int i10, String str) {
        try {
            synchronized (this.d) {
                SQLiteDatabase writableDatabase = this.d.getWritableDatabase();
                writableDatabase.delete(a.f20276a, "date = ? AND app_id = ?", new String[]{String.valueOf(i10), str});
                writableDatabase.delete(a.b, "date = ? AND app_id = ?", new String[]{String.valueOf(i10), str});
            }
        } catch (Exception e) {
            S.m(e, new StringBuilder("deleteOTMonitorInfo error: "), b);
        }
    }
}
