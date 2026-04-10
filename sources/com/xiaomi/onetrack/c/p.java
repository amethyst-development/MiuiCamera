package com.xiaomi.onetrack.c;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.xiaomi.onetrack.c.n;
import java.util.Calendar;

/* JADX INFO: loaded from: classes6.dex */
class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ n f20121a;

    public p(n nVar) {
        this.f20121a = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f20121a.f20106c == null) {
            return;
        }
        synchronized (this.f20121a.f20106c) {
            Cursor cursorQuery = null;
            try {
                try {
                    SQLiteDatabase writableDatabase = this.f20121a.f20106c.getWritableDatabase();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    calendar.set(6, calendar.get(6) - 7);
                    calendar.set(11, 0);
                    calendar.set(12, 0);
                    calendar.set(13, 0);
                    String[] strArr = {Long.toString(calendar.getTimeInMillis())};
                    cursorQuery = writableDatabase.query(n.a.b, new String[]{"appid", "count(*) as count"}, "timestamp < ? ", strArr, "appid", null, null);
                    if (cursorQuery.getCount() != 0) {
                        while (cursorQuery.moveToNext()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("appid"));
                            int i10 = cursorQuery.getInt(cursorQuery.getColumnIndex(com.xiaomi.onetrack.h.b.a.f20280h));
                            com.xiaomi.onetrack.util.r.a("PubSubEventManager", "removeObsoleteEvents: appId=" + string + ", count=" + i10);
                            com.xiaomi.onetrack.h.d.b.a(string, "", com.xiaomi.onetrack.h.d.a.f20302k, "", i10);
                        }
                        com.xiaomi.onetrack.util.r.a("PubSubEventManager", "*** deleted obsolete item count=" + writableDatabase.delete(n.a.b, "timestamp < ? ", strArr));
                    }
                    long jF = n.a().f();
                    this.f20121a.a(jF == 0);
                    com.xiaomi.onetrack.util.r.a("PubSubEventManager", "after delete obsolete record remains=" + jF);
                } catch (Exception e) {
                    com.xiaomi.onetrack.util.r.d("PubSubEventManager", "remove obsolete messages failed with " + e);
                    if (cursorQuery != null) {
                    }
                }
                try {
                    cursorQuery.close();
                } catch (Exception unused) {
                }
            } catch (Throwable th2) {
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th2;
            }
        }
    }
}
