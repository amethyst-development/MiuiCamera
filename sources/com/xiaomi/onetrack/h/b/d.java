package com.xiaomi.onetrack.h.b;

import A.S;
import android.database.sqlite.SQLiteDatabase;
import com.xiaomi.onetrack.util.ae;

/* JADX INFO: loaded from: classes6.dex */
class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ b f20290a;

    public d(b bVar) {
        this.f20290a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            synchronized (this.f20290a.d) {
                SQLiteDatabase writableDatabase = this.f20290a.d.getWritableDatabase();
                writableDatabase.delete(a.f20276a, "date < ?", new String[]{String.valueOf(ae.a(7))});
                writableDatabase.delete(a.b, "date < ?", new String[]{String.valueOf(ae.a(7))});
            }
        } catch (Exception e) {
            S.m(e, new StringBuilder("removeObsoleteInfo error: "), "OTMonitorDBManager");
        }
    }
}
