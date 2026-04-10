package com.xiaomi.onetrack.c;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.Calendar;

/* JADX INFO: loaded from: classes6.dex */
class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f20082a;

    public h(d dVar) {
        this.f20082a = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f20082a.f20070k == null) {
            return;
        }
        synchronized (this.f20082a.f20070k) {
            Cursor cursorQuery = null;
            try {
                try {
                    SQLiteDatabase writableDatabase = this.f20082a.f20070k.getWritableDatabase();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    calendar.set(6, calendar.get(6) - 7);
                    calendar.set(11, 0);
                    calendar.set(12, 0);
                    calendar.set(13, 0);
                    String[] strArr = {Long.toString(calendar.getTimeInMillis())};
                    cursorQuery = writableDatabase.query("events", new String[]{"appid", "count(*) as count"}, "timestamp < ? ", strArr, "appid", null, null);
                    if (cursorQuery.getCount() != 0) {
                        while (cursorQuery.moveToNext()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("appid"));
                            int i10 = cursorQuery.getInt(cursorQuery.getColumnIndex(com.xiaomi.onetrack.h.b.a.f20280h));
                            com.xiaomi.onetrack.util.r.a("EventManager", "removeObsoleteEvents: appId=" + string + ", count=" + i10);
                            com.xiaomi.onetrack.h.d.b.a(string, "", com.xiaomi.onetrack.h.d.a.f20302k, "", i10);
                        }
                        com.xiaomi.onetrack.util.r.a("EventManager", "*** deleted obsolete item count=" + writableDatabase.delete("events", "timestamp < ? ", strArr));
                    }
                    long jD = d.a().d();
                    com.xiaomi.onetrack.b.m.a(jD == 0);
                    com.xiaomi.onetrack.util.r.a("EventManager", "after delete obsolete record remains=" + jD);
                } catch (Exception e) {
                    com.xiaomi.onetrack.util.r.d("EventManager", "remove obsolete events failed with " + e);
                    if (cursorQuery != null) {
                    }
                }
                cursorQuery.close();
            } catch (Throwable th2) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th2;
            }
        }
    }
}
