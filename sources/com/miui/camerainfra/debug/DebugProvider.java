package com.miui.camerainfra.debug;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/miui/camerainfra/debug/DebugProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "debug-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DebugProvider extends ContentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f18081a = new LinkedHashMap();

    @Override // android.content.ContentProvider
    public final Bundle call(String method, String str, Bundle bundle) {
        l.f(method, "method");
        Bundle bundle2 = new Bundle();
        Context context = getContext();
        if (context != null) {
            String str2 = context.getPackageName() + ".permission.DebugProvider";
            Context context2 = getContext();
            if (context2 == null || context2.checkCallingPermission(str2) != 0) {
                Log.i("DebugProvider", "permission denied");
                return bundle2;
            }
        }
        bundle2.putBinder(method, (IBinder) f18081a.get(method));
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        l.f(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        l.f(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        l.f(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        l.f(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        l.f(uri, "uri");
        return 0;
    }
}
