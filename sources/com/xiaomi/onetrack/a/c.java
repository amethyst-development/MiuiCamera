package com.xiaomi.onetrack.a;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.xiaomi.onetrack.a.a;
import com.xiaomi.onetrack.util.r;
import java.util.Calendar;

/* JADX INFO: loaded from: classes6.dex */
class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f19713a;

    public c(a aVar) {
        this.f19713a = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d0 A[Catch: all -> 0x00ae, TryCatch #5 {, blocks: (B:18:0x00aa, B:29:0x00cb, B:33:0x00d0, B:34:0x00d3, B:28:0x00c8), top: B:39:0x0018 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        Cursor cursor;
        SQLiteDatabase writableDatabase;
        String[] strArr;
        Cursor cursorQuery;
        if (this.f19713a.f19693i == null) {
            return;
        }
        synchronized (this.f19713a.f19693i) {
            try {
                writableDatabase = this.f19713a.f19693i.getWritableDatabase();
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.set(6, calendar.get(6) - 7);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                strArr = new String[]{Long.toString(calendar.getTimeInMillis())};
                cursorQuery = writableDatabase.query(a.C0282a.b, new String[]{"timestamp"}, "timestamp < ? ", strArr, null, null, "timestamp ASC");
            } catch (Exception e) {
                e = e;
                cursor = null;
            } catch (Throwable th2) {
                th = th2;
                cursor = null;
            }
            try {
                if (cursorQuery.getCount() != 0) {
                    r.a("AdMonitorManager", "*** deleted obsolete ad monitor count=" + writableDatabase.delete(a.C0282a.b, "timestamp < ? ", strArr));
                }
                if (r.f20519a) {
                    r.a("AdMonitorManager", "after delete obsolete ad monitor record remains=" + this.f19713a.e());
                }
                cursorQuery.close();
            } catch (Exception e2) {
                e = e2;
                cursor = cursorQuery;
                try {
                    r.d("AdMonitorManager", "remove obsolete ad monitor failed with " + e);
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (cursor != null) {
                        cursor.close();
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
