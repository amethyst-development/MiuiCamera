package com.xiaomi.onetrack.c;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.Calendar;

/* JADX INFO: loaded from: classes6.dex */
class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ s f20150a;

    public x(s sVar) {
        this.f20150a = sVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        Cursor cursor;
        SQLiteDatabase writableDatabase;
        String[] strArr;
        Cursor cursorQuery;
        if (this.f20150a.f20135i == null) {
            return;
        }
        synchronized (this.f20150a.f20135i) {
            try {
                try {
                    writableDatabase = this.f20150a.f20135i.getWritableDatabase();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    calendar.set(6, calendar.get(6) - 7);
                    calendar.set(11, 0);
                    calendar.set(12, 0);
                    calendar.set(13, 0);
                    strArr = new String[]{Long.toString(calendar.getTimeInMillis())};
                    cursorQuery = writableDatabase.query("events", new String[]{"timestamp"}, "timestamp < ? ", strArr, null, null, "timestamp ASC");
                } catch (Exception unused) {
                }
            } catch (Exception e) {
                e = e;
                cursor = null;
            } catch (Throwable th2) {
                th = th2;
                cursor = null;
            }
            try {
                if (cursorQuery.getCount() != 0) {
                    com.xiaomi.onetrack.util.r.a("SystemImpCacheManager", "*** deleted obsolete item count=" + writableDatabase.delete("events", "timestamp < ? ", strArr));
                }
                com.xiaomi.onetrack.util.r.a("SystemImpCacheManager", "after delete obsolete record remains=" + this.f20150a.d());
                cursorQuery.close();
            } catch (Exception e2) {
                e = e2;
                cursor = cursorQuery;
                try {
                    com.xiaomi.onetrack.util.r.d("SystemImpCacheManager", "remove obsolete messages failed with " + e);
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                cursor = cursorQuery;
                if (cursor != null) {
                }
                throw th;
            }
        }
    }
}
