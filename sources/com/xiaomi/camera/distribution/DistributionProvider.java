package com.xiaomi.camera.distribution;

import We.n;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.tracing.Trace;
import com.android.camera.log.Log;
import ga.a;
import ga.b;
import ga.c;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/xiaomi/camera/distribution/DistributionProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "distribution_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DistributionProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public final Bundle call(String method, String str, Bundle bundle) {
        l.f(method, "method");
        Iterator it = ((Set) a.f22230a.getValue()).iterator();
        while (it.hasNext()) {
            Bundle bundleCall = ((c) it.next()).call(method, str, bundle);
            if (bundleCall != null) {
                return bundleCall;
            }
        }
        return super.call(method, str, bundle);
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        l.f(uri, "uri");
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        l.f(uri, "uri");
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        l.f(uri, "uri");
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        if (getContext() == null) {
            throw new b("Context cannot be null");
        }
        Context context = getContext();
        l.c(context);
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            Log.w("DistributionProvider", "Deferring initialization because `applicationContext` is null.", new Object[0]);
            return true;
        }
        n nVar = a.f22230a;
        try {
            try {
                Trace.beginSection("Distribution");
                Log.d("AppDistributor", "discoverAndInitialize: E", new Object[0]);
                ProviderInfo providerInfo = applicationContext.getPackageManager().getProviderInfo(new ComponentName(applicationContext.getPackageName(), DistributionProvider.class.getName()), 128);
                l.e(providerInfo, "context.packageManager\n …ageManager.GET_META_DATA)");
                Bundle bundle = providerInfo.metaData;
                if (bundle != null) {
                    a.a(applicationContext, bundle, this);
                }
                Log.d("AppDistributor", "discoverAndInitialize: X", new Object[0]);
                return true;
            } catch (PackageManager.NameNotFoundException e) {
                throw new b(e);
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        l.f(uri, "uri");
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        l.f(uri, "uri");
        throw new IllegalStateException("Not allowed.");
    }
}
