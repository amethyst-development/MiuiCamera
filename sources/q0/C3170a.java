package q0;

import A.M2;
import A.N2;
import A.O;
import A3.H2;
import Wg.b;
import Xb.t;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.basic.Global;
import java.io.File;
import java.util.Locale;
import l0.C2862b;
import m0.C2940b;
import o0.C3074b;
import q4.d;

/* JADX INFO: renamed from: q0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3170a {
    public static void a(Context context, long j10) {
        Uri uriWithAppendedId = ContentUris.withAppendedId(Uri.parse("content://com.xiaomi.camera.parallelservice.provider.SpecialTypesProvider/processing"), j10);
        if (context != null) {
            Log.v("DbUtil", "deleteInProvider resultUri: " + uriWithAppendedId);
            context.getContentResolver().delete(uriWithAppendedId, null, null);
        }
    }

    public static void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C2862b.b().getClass();
        C2940b c2940bG = C3074b.G(str);
        if (c2940bG == null) {
            return;
        }
        Log.d("DbUtil", "delete task record: " + c2940bG, new Object[0]);
        if (c2940bG.b()) {
            a(Global.getApplication(), c2940bG.f24000c.longValue());
        } else {
            C2862b.b().getClass();
            b.y(c2940bG);
        }
    }

    public static void c(Context context, C2940b c2940b) {
        Long l8 = c2940b.f24000c;
        Locale locale = Locale.ENGLISH;
        M2.g("DbUtil", "algo db: finish: " + l8 + " | " + c2940b.d);
        if (l8 != null) {
            a(context, l8.longValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0154 A[Catch: all -> 0x0150, TRY_LEAVE, TryCatch #0 {all -> 0x0150, blocks: (B:34:0x00b8, B:45:0x014b, B:50:0x0154, B:60:0x016c, B:59:0x0169, B:36:0x00cc, B:38:0x00d2, B:40:0x010a, B:42:0x0110, B:44:0x0129, B:52:0x0158, B:56:0x0164), top: B:67:0x00b8, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0158 A[Catch: all -> 0x0152, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0152, blocks: (B:36:0x00cc, B:38:0x00d2, B:40:0x010a, B:42:0x0110, B:44:0x0129, B:52:0x0158), top: B:69:0x00cc, outer: #0 }] */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(Context context, C2940b c2940b, int i10) {
        Uri uri = null;
        String str = c2940b == null ? null : c2940b.f24005j;
        Log.d("DbUtil", N2.g("removeAssociatedThumbnailFile: ", str), new Object[0]);
        if (str == null || !str.startsWith(d.d(context))) {
            return;
        }
        if (i10 >= 3) {
            Log.d("DbUtil", "copyThumbnailFile: E", new Object[0]);
            if (c2940b == null) {
                Log.d("DbUtil", "copyThumbnailFile: saveTask null", new Object[0]);
            } else if (c2940b.f24000c == null) {
                Log.d("DbUtil", "copyThumbnailFile: media store id null", new Object[0]);
            } else if (TextUtils.isEmpty(c2940b.f24011p)) {
                Log.d("DbUtil", "copyThumbnailFile: bucket id null", new Object[0]);
            } else {
                String str2 = c2940b.f24005j;
                if (TextUtils.isEmpty(str2)) {
                    Log.d("DbUtil", "copyThumbnailFile: thumbnail file path null", new Object[0]);
                } else if (!H2.l(str2)) {
                    Log.d("DbUtil", "copyThumbnailFile: thumbnail file does not exist", new Object[0]);
                } else if (TextUtils.isEmpty(t.g(new File(str2)))) {
                    Log.d("DbUtil", "copyThumbnailFile: title null", new Object[0]);
                } else if (TextUtils.isEmpty(new File(str2).getName())) {
                    Log.d("DbUtil", "copyThumbnailFile: displayName null", new Object[0]);
                } else {
                    Uri uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, c2940b.f24000c.longValue());
                    try {
                        Cursor cursorQuery = context.getContentResolver().query(uriWithAppendedId, new String[]{"_id", "_data", "bucket_id", "is_pending"}, null, null);
                        if (cursorQuery != null) {
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    Log.d("DbUtil", "copyThumbnailFile:   _id = " + cursorQuery.getString(0), new Object[0]);
                                    Log.d("DbUtil", "copyThumbnailFile: _data = " + cursorQuery.getString(1), new Object[0]);
                                    if (!c2940b.f24011p.equals(cursorQuery.getString(2)) || cursorQuery.getInt(3) <= 0) {
                                        Log.d("DbUtil", "copyThumbnailFile: ignored!", new Object[0]);
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                    } else {
                                        Log.d("DbUtil", "copyThumbnailFile: transfer: " + uriWithAppendedId, new Object[0]);
                                        if (d.g(context, uriWithAppendedId, c2940b.f24005j)) {
                                            LogK.i("DbUtil", String.format(Locale.ENGLISH, "SmallPicture: copyThumbnailFile: transfer: %s", uriWithAppendedId));
                                            ContentValues contentValues = new ContentValues();
                                            contentValues.put("is_pending", (Integer) 0);
                                            context.getContentResolver().update(uriWithAppendedId, contentValues, null, null);
                                            cursorQuery.close();
                                            uri = uriWithAppendedId;
                                        }
                                    }
                                }
                            } finally {
                            }
                        }
                    } catch (Throwable th2) {
                        Log.d("DbUtil", "copyThumbnailFile: failed!", th2);
                    }
                }
            }
            Log.d("DbUtil", N2.d(uri, "copyThumbnailFile: X: "), new Object[0]);
        }
        File file = new File(str);
        if (file.isFile()) {
            Log.d("DbUtil", "removeThumbnailFile: E", new Object[0]);
            Log.d("DbUtil", O.b("removeThumbnailFile: X: ", file.delete()), new Object[0]);
        }
    }
}
