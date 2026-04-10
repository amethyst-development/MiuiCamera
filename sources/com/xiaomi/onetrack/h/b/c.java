package com.xiaomi.onetrack.h.b;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Pair;
import com.xiaomi.onetrack.h.c.a;
import com.xiaomi.onetrack.util.o;
import com.xiaomi.onetrack.util.r;
import java.io.Closeable;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
class c implements Callable<com.xiaomi.onetrack.h.c.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ b f20289a;

    public c(b bVar) {
        this.f20289a = bVar;
    }

    /* JADX DEBUG: Method merged with bridge method: call()Ljava/lang/Object; */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.xiaomi.onetrack.h.c.a call() throws Exception {
        try {
            SQLiteDatabase readableDatabase = this.f20289a.d.getReadableDatabase();
            Pair pairA = this.f20289a.a(readableDatabase, (Cursor) null);
            if (pairA == null) {
                return null;
            }
            return new a.C0285a().a(((Integer) pairA.first).intValue()).a((String) pairA.second).a(this.f20289a.a(readableDatabase, (Cursor) null, ((Integer) pairA.first).intValue(), (String) pairA.second)).b(this.f20289a.b(readableDatabase, null, ((Integer) pairA.first).intValue(), (String) pairA.second)).a();
        } catch (Exception e) {
            r.b("OTMonitorDBManager", "getMonitorInfo error: " + e.getMessage());
            return null;
        } finally {
            o.b((Closeable) null);
        }
        o.b((Closeable) null);
    }
}
