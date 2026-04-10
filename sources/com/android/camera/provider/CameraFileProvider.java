package com.android.camera.provider;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class CameraFileProvider extends FileProvider {
    public static WeakReference<CameraFileProvider> d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ProviderInfo f15867a;
    public Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15868c;

    public static Uri a(@NonNull Context context, @NonNull File file) {
        CameraFileProvider cameraFileProvider = d.get();
        if (cameraFileProvider != null) {
            cameraFileProvider.b();
        }
        return FileProvider.getUriForFile(context, "com.android.camera.fileProvider", file);
    }

    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    @SuppressLint({"MissingSuperCall"})
    public final void attachInfo(@NonNull Context context, @NonNull ProviderInfo providerInfo) {
        synchronized (this) {
            this.b = context;
            this.f15867a = providerInfo;
            d = new WeakReference<>(this);
        }
    }

    public final synchronized void b() {
        if (!this.f15868c) {
            super.attachInfo(this.b, this.f15867a);
            this.f15867a = null;
            this.b = null;
            this.f15868c = true;
        }
    }

    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    public final int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        b();
        return super.delete(uri, str, strArr);
    }

    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    @Nullable
    public final String getType(@NonNull Uri uri) {
        b();
        return super.getType(uri);
    }

    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    public final ParcelFileDescriptor openFile(@NonNull Uri uri, @NonNull String str) throws FileNotFoundException {
        b();
        return super.openFile(uri, str);
    }

    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    @NonNull
    public final Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        b();
        return super.query(uri, strArr, str, strArr2, str2);
    }
}
