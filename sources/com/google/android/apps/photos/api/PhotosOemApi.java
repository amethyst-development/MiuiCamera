package com.google.android.apps.photos.api;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.android.camera.R;

/* JADX INFO: loaded from: classes.dex */
public final class PhotosOemApi {
    public static final int INITIAL_VERSION = 1;
    public static final String METHOD_VERSION = "version";
    public static final String METHOD_VERSION_KEY_VERSION_INT = "version";
    public static final String PATH_DELETE = "delete";
    public static final String PATH_PROCESSING_DATA = "processing";
    public static final String PATH_SPECIAL_TYPE_DATA = "data";
    public static final String PATH_SPECIAL_TYPE_ID = "type";

    public static String getAuthority(Context context) {
        return context.getString(R.string.gki);
    }

    private static Uri.Builder getBaseBuilder(Context context) {
        return new Uri.Builder().scheme("content").authority(getAuthority(context));
    }

    public static Uri getDeleteUri(Context context, long j10) {
        return getBaseBuilder(context).appendPath(PATH_DELETE).appendPath(String.valueOf(j10)).build();
    }

    public static long getMediaStoreIdFromQueryTypeUri(Uri uri) {
        return Long.parseLong(Uri.decode(uri.getLastPathSegment()));
    }

    public static Uri getQueryDataUri(Context context, String str) {
        return getBaseBuilder(context).appendPath("data").appendEncodedPath(Uri.encode(str)).build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Uri getQueryProcessingUri(Context context, long j10) {
        return getBaseBuilder(context).appendPath(PATH_PROCESSING_DATA).appendPath(String.valueOf(j10)).build();
    }

    public static Uri getQueryTypeUri(Context context, long j10) {
        return getBaseBuilder(context).appendPath("type").appendPath(String.valueOf(j10)).build();
    }

    @Nullable
    public static String getSpecialTypeId(Context context, long j10) {
        Cursor cursorQuery = context.getContentResolver().query(getQueryTypeUri(context, j10), null, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    return cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(SpecialTypeIdQuery.SPECIAL_TYPE_ID));
                }
            } finally {
                cursorQuery.close();
            }
        }
        return cursorQuery != null ? null : null;
    }

    public static String getSpecialTypeIdFromQueryDataUri(Uri uri) {
        return Uri.decode(uri.getLastPathSegment());
    }

    public static int getVersion(Context context) {
        Bundle bundleCall = context.getContentResolver().call(new Uri.Builder().scheme("content").authority(getAuthority(context)).build(), "version", (String) null, (Bundle) null);
        if (bundleCall == null) {
            return 1;
        }
        return bundleCall.getInt("version");
    }

    public static Uri getQueryProcessingUri(Context context) {
        return getBaseBuilder(context).appendPath(PATH_PROCESSING_DATA).build();
    }
}
