package com.android.camera.provider;

import C7.a;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class CameraDumpLogProvider extends a {
    public boolean d;

    @Override // C7.a, android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // C7.a, android.content.ContentProvider
    @Nullable
    public final ParcelFileDescriptor openFile(@NonNull Uri uri, @NonNull String str) {
        synchronized (this) {
            try {
                if (!this.d) {
                    super.onCreate();
                    this.d = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return super.openFile(uri, str);
    }

    @Override // C7.a, android.content.ContentProvider
    @Nullable
    public final Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        synchronized (this) {
            try {
                if (!this.d) {
                    super.onCreate();
                    this.d = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return super.query(uri, strArr, str, strArr2, str2);
    }
}
