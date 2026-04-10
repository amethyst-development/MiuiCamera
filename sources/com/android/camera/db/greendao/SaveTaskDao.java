package com.android.camera.db.greendao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.onetrack.api.al;
import fj.AbstractC2614a;
import fj.d;
import m0.C2940b;
import o5.C3085a;

/* JADX INFO: loaded from: classes.dex */
public final class SaveTaskDao extends AbstractC2614a<C2940b, Long> {
    public static final String TABLENAME = "tasks";

    public static class Properties {
        public static final d ApplicationId;
        public static final d BucketId;
        public static final d CaptureTimestamp;
        public static final d DateTaken;
        public static final d FullImageReceived;
        public static final d Height;
        public static final d JpegRotation;
        public static final d MimeType;
        public static final d MiviBgServiceId;
        public static final d NoGaussian;
        public static final d Percentage;
        public static final d ProgressAnimType;
        public static final d Size;
        public static final d Status;
        public static final d ThumbnailPath;
        public static final d Width;

        /* JADX INFO: renamed from: Id, reason: collision with root package name */
        public static final d f12846Id = new d(0, Long.class, TtmlNode.ATTR_ID, true, "_id");
        public static final d StartTime = new d(1, Long.class, "startTime", false, "start_time");
        public static final d MediaStoreId = new d(2, Long.class, "mediaStoreId", false, "media_store_id");
        public static final d Path = new d(3, String.class, al.f19770I, false, "media_path");

        static {
            Class cls = Integer.TYPE;
            Status = new d(4, cls, "status", false, "progress_status");
            Percentage = new d(5, cls, "percentage", false, "progress_percentage");
            JpegRotation = new d(6, cls, "jpegRotation", false, "jpeg_rotation");
            NoGaussian = new d(7, cls, "noGaussian", false, "no_gaussian");
            ApplicationId = new d(8, String.class, "applicationId", false, "application_id");
            ThumbnailPath = new d(9, String.class, "thumbnailPath", false, "thumbnail_path");
            Size = new d(10, Long.class, "size", false, "size");
            MimeType = new d(11, String.class, "mimeType", false, "mime_type");
            DateTaken = new d(12, Long.class, "dateTaken", false, "date_taken");
            Width = new d(13, cls, "width", false, "width");
            Height = new d(14, cls, "height", false, "height");
            BucketId = new d(15, String.class, "bucketId", false, "bucket_id");
            ProgressAnimType = new d(16, cls, "progressAnimType", false, "progress_anim_type");
            CaptureTimestamp = new d(17, Long.class, "captureTimestamp", false, "capture_timestamp");
            FullImageReceived = new d(18, cls, "finalImageReceived", false, "final_image_received");
            MiviBgServiceId = new d(19, cls, "miviBgServiceId", false, "mivi_bg_service_id");
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.database.sqlite.SQLiteStatement, java.lang.Object] */
    @Override // fj.AbstractC2614a
    public final void c(SQLiteStatement sQLiteStatement, C2940b c2940b) {
        C2940b c2940b2 = c2940b;
        sQLiteStatement.clearBindings();
        Long l8 = c2940b2.f23999a;
        if (l8 != null) {
            sQLiteStatement.bindLong(1, l8.longValue());
        }
        Long l10 = c2940b2.b;
        if (l10 != null) {
            sQLiteStatement.bindLong(2, l10.longValue());
        }
        Long l11 = c2940b2.f24000c;
        if (l11 != null) {
            sQLiteStatement.bindLong(3, l11.longValue());
        }
        String str = c2940b2.d;
        if (str != null) {
            sQLiteStatement.bindString(4, str);
        }
        sQLiteStatement.bindLong(5, c2940b2.e);
        sQLiteStatement.bindLong(6, c2940b2.f24001f);
        sQLiteStatement.bindLong(7, c2940b2.f24002g);
        sQLiteStatement.bindLong(8, c2940b2.f24003h);
        sQLiteStatement.bindString(9, c2940b2.f24004i);
        String str2 = c2940b2.f24005j;
        if (str2 != null) {
            sQLiteStatement.bindString(10, str2);
        }
        sQLiteStatement.bindLong(11, c2940b2.f24006k);
        String str3 = c2940b2.f24007l;
        if (str3 != null) {
            sQLiteStatement.bindString(12, str3);
        }
        sQLiteStatement.bindLong(13, c2940b2.f24008m);
        sQLiteStatement.bindLong(14, c2940b2.f24009n);
        sQLiteStatement.bindLong(15, c2940b2.f24010o);
        String str4 = c2940b2.f24011p;
        if (str4 != null) {
            sQLiteStatement.bindString(16, str4);
        }
        sQLiteStatement.bindLong(17, c2940b2.f24012q);
        sQLiteStatement.bindLong(18, c2940b2.f24013r);
        sQLiteStatement.bindLong(19, c2940b2.f24014s);
        sQLiteStatement.bindLong(20, c2940b2.f24015t);
    }

    @Override // fj.AbstractC2614a
    public final void d(Object obj, C3085a c3085a) {
        C2940b c2940b = (C2940b) obj;
        ((SQLiteStatement) c3085a.f27113a).clearBindings();
        Long l8 = c2940b.f23999a;
        if (l8 != null) {
            c3085a.a(1, l8.longValue());
        }
        Long l10 = c2940b.b;
        if (l10 != null) {
            c3085a.a(2, l10.longValue());
        }
        Long l11 = c2940b.f24000c;
        if (l11 != null) {
            c3085a.a(3, l11.longValue());
        }
        String str = c2940b.d;
        if (str != null) {
            c3085a.b(4, str);
        }
        c3085a.a(5, c2940b.e);
        c3085a.a(6, c2940b.f24001f);
        c3085a.a(7, c2940b.f24002g);
        c3085a.a(8, c2940b.f24003h);
        c3085a.b(9, c2940b.f24004i);
        String str2 = c2940b.f24005j;
        if (str2 != null) {
            c3085a.b(10, str2);
        }
        c3085a.a(11, c2940b.f24006k);
        String str3 = c2940b.f24007l;
        if (str3 != null) {
            c3085a.b(12, str3);
        }
        c3085a.a(13, c2940b.f24008m);
        c3085a.a(14, c2940b.f24009n);
        c3085a.a(15, c2940b.f24010o);
        String str4 = c2940b.f24011p;
        if (str4 != null) {
            c3085a.b(16, str4);
        }
        c3085a.a(17, c2940b.f24012q);
        c3085a.a(18, c2940b.f24013r);
        c3085a.a(19, c2940b.f24014s);
        c3085a.a(20, c2940b.f24015t);
    }

    @Override // fj.AbstractC2614a
    public final Long f(Object obj) {
        C2940b c2940b = (C2940b) obj;
        if (c2940b != null) {
            return c2940b.f23999a;
        }
        return null;
    }

    @Override // fj.AbstractC2614a
    public final Object k(Cursor cursor) {
        Long lValueOf = cursor.isNull(0) ? null : Long.valueOf(cursor.getLong(0));
        Long lValueOf2 = cursor.isNull(1) ? null : Long.valueOf(cursor.getLong(1));
        Long lValueOf3 = cursor.isNull(2) ? null : Long.valueOf(cursor.getLong(2));
        String string = cursor.isNull(3) ? null : cursor.getString(3);
        int i10 = cursor.getInt(4);
        int i11 = cursor.getInt(5);
        int i12 = cursor.getInt(6);
        int i13 = cursor.getInt(7);
        String string2 = cursor.getString(8);
        String string3 = cursor.isNull(9) ? null : cursor.getString(9);
        long j10 = cursor.isNull(10) ? 0L : cursor.getLong(10);
        String string4 = cursor.isNull(11) ? null : cursor.getString(11);
        long j11 = cursor.isNull(12) ? 0L : cursor.getLong(12);
        int i14 = cursor.isNull(13) ? 0 : cursor.getInt(13);
        int i15 = cursor.isNull(14) ? 0 : cursor.getInt(14);
        String string5 = cursor.isNull(15) ? null : cursor.getString(15);
        int i16 = cursor.isNull(16) ? 0 : cursor.getInt(16);
        long j12 = cursor.isNull(17) ? 0L : cursor.getLong(17);
        int i17 = cursor.isNull(18) ? 0 : cursor.getInt(18);
        int i18 = cursor.isNull(19) ? 0 : cursor.getInt(19);
        C2940b c2940b = new C2940b();
        c2940b.f23999a = lValueOf;
        c2940b.b = lValueOf2;
        c2940b.f24000c = lValueOf3;
        c2940b.d = string;
        c2940b.e = i10;
        c2940b.f24001f = i11;
        c2940b.f24002g = i12;
        c2940b.f24003h = i13;
        c2940b.f24004i = string2;
        c2940b.f24005j = string3;
        c2940b.f24006k = j10;
        c2940b.f24007l = string4;
        c2940b.f24008m = j11;
        c2940b.f24009n = i14;
        c2940b.f24010o = i15;
        c2940b.f24011p = string5;
        c2940b.f24012q = i16;
        c2940b.f24013r = j12;
        c2940b.f24014s = i17;
        c2940b.f24015t = i18;
        return c2940b;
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
        ((C2940b) obj).f23999a = Long.valueOf(j10);
        return Long.valueOf(j10);
    }
}
