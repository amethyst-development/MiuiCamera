package com.android.camera.provider;

import F2.f;
import S3.g;
import V3.m1;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public class VideoRecordInfoProvider extends ContentProvider {
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public UriMatcher f15869a;

    static {
        Uri.withAppendedPath(Uri.parse("content://com.android.camera.video.record.info.provider"), "video_record_state");
    }

    @Override // android.content.ContentProvider
    public final int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        UriMatcher uriMatcher = new UriMatcher(-1);
        this.f15869a = uriMatcher;
        uriMatcher.addURI("com.android.camera.video.record.info.provider", "video_record_state", 1);
        return false;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        Log.v("VideoRecordInfoProvider", "query uri: " + uri);
        if (this.f15869a.match(uri) != 1) {
            return null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"camera_video_record_module", "camera_video_record_quality", "camera_video_record_fps", "camera_video_record_quality_fps_display_string", "camera_video_record_state", "camera_video_record_high_spec"});
        g.a.f8386a.d(m1.class).ifPresent(new f(4, this, matrixCursor));
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public final int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }
}
