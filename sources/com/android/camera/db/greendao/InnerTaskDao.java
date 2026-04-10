package com.android.camera.db.greendao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.onetrack.api.al;
import fj.AbstractC2614a;
import fj.d;
import m0.C2939a;
import o5.C3085a;

/* JADX INFO: loaded from: classes.dex */
public final class InnerTaskDao extends AbstractC2614a<C2939a, Long> {
    public static final String TABLENAME = "inner_tasks";

    public static class Properties {

        /* JADX INFO: renamed from: Id, reason: collision with root package name */
        public static final d f12845Id = new d(0, Long.class, TtmlNode.ATTR_ID, true, "_id");
        public static final d Path = new d(1, String.class, al.f19770I, false, "media_path");
        public static final d StartTime = new d(2, Long.TYPE, "startTime", false, "start_time");
        public static final d ApplicationId = new d(3, String.class, "applicationId", false, "application_id");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.database.sqlite.SQLiteStatement, java.lang.Object] */
    @Override // fj.AbstractC2614a
    public final void c(SQLiteStatement sQLiteStatement, C2939a c2939a) {
        C2939a c2939a2 = c2939a;
        sQLiteStatement.clearBindings();
        Long l8 = c2939a2.f23997a;
        if (l8 != null) {
            sQLiteStatement.bindLong(1, l8.longValue());
        }
        String str = c2939a2.b;
        if (str != null) {
            sQLiteStatement.bindString(2, str);
        }
        sQLiteStatement.bindLong(3, c2939a2.f23998c);
        String str2 = c2939a2.d;
        if (str2 != null) {
            sQLiteStatement.bindString(4, str2);
        }
    }

    @Override // fj.AbstractC2614a
    public final void d(Object obj, C3085a c3085a) {
        C2939a c2939a = (C2939a) obj;
        ((SQLiteStatement) c3085a.f27113a).clearBindings();
        Long l8 = c2939a.f23997a;
        if (l8 != null) {
            c3085a.a(1, l8.longValue());
        }
        String str = c2939a.b;
        if (str != null) {
            c3085a.b(2, str);
        }
        c3085a.a(3, c2939a.f23998c);
        String str2 = c2939a.d;
        if (str2 != null) {
            c3085a.b(4, str2);
        }
    }

    @Override // fj.AbstractC2614a
    public final Long f(Object obj) {
        C2939a c2939a = (C2939a) obj;
        if (c2939a != null) {
            return c2939a.f23997a;
        }
        return null;
    }

    @Override // fj.AbstractC2614a
    public final Object k(Cursor cursor) {
        Long lValueOf = cursor.isNull(0) ? null : Long.valueOf(cursor.getLong(0));
        String string = cursor.isNull(1) ? null : cursor.getString(1);
        long j10 = cursor.getLong(2);
        String string2 = cursor.isNull(3) ? null : cursor.getString(3);
        C2939a c2939a = new C2939a();
        c2939a.f23997a = lValueOf;
        c2939a.b = string;
        c2939a.f23998c = j10;
        c2939a.d = string2;
        return c2939a;
    }

    @Override // fj.AbstractC2614a
    public final Long l(Cursor cursor) {
        if (cursor.isNull(0)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(0));
    }

    @Override // fj.AbstractC2614a
    public final Long o(long j10, Object obj) {
        ((C2939a) obj).f23997a = Long.valueOf(j10);
        return Long.valueOf(j10);
    }
}
