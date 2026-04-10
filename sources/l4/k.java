package l4;

import android.app.Application;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public final class k {
    @JacocoForceIgnore
    public static Uri a(Application application, String str) {
        try {
            Cursor cursorQuery = application.getContentResolver().query(MediaStore.Files.getContentUri("external"), new String[]{"_id", "media_type"}, "_data = ?", new String[]{str}, "");
            try {
                if (!cursorQuery.moveToNext()) {
                    cursorQuery.close();
                    return null;
                }
                long j10 = cursorQuery.getInt(0);
                int i10 = cursorQuery.getInt(1);
                if (i10 == 1) {
                    Uri uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.getContentUri("external"), j10);
                    cursorQuery.close();
                    return uriWithAppendedId;
                }
                if (i10 == 3) {
                    Uri uriWithAppendedId2 = ContentUris.withAppendedId(MediaStore.Video.Media.getContentUri("external"), j10);
                    cursorQuery.close();
                    return uriWithAppendedId2;
                }
                Uri uriWithAppendedId3 = ContentUris.withAppendedId(MediaStore.Files.getContentUri("external"), j10);
                cursorQuery.close();
                return uriWithAppendedId3;
            } finally {
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public static String b(Context context, Uri uri) {
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
            try {
                if (!cursorQuery.moveToNext()) {
                    cursorQuery.close();
                    return null;
                }
                String string = cursorQuery.getString(0);
                cursorQuery.close();
                return string;
            } finally {
            }
        } catch (Exception unused) {
            return null;
        }
        return null;
    }

    public static boolean c(Context context, Uri uri) {
        if (context != null && uri != null && Build.VERSION.SDK_INT >= 30) {
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"is_trashed"}, null, null, null);
                try {
                    if (cursorQuery.moveToNext()) {
                        boolean z4 = cursorQuery.getInt(0) == 1;
                        cursorQuery.close();
                        return z4;
                    }
                    cursorQuery.close();
                } finally {
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
