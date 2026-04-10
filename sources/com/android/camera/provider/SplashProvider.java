package com.android.camera.provider;

import Eg.E0;
import Z.a;
import a1.C1156a;
import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.xiaomi.camera.basic.Global;
import e0.q;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class SplashProvider extends ContentProvider {
    public SplashProvider() {
        new ConditionVariable();
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final Bundle call(@NonNull String str, @Nullable String str2, @Nullable Bundle bundle) {
        Bundle bundle2 = new Bundle();
        str.getClass();
        if (!str.equals("getCameraSplash")) {
            return bundle2;
        }
        Global.getApplication();
        Application application = Global.getApplication();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.G()) {
            C3290b.I(application);
        }
        Context context = getContext();
        C3290b.I(context);
        if (C3294f.t()) {
            a.g().f20614q = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation() != 0;
        }
        q qVarF = a.f();
        E0.m(null, C1156a.c(qVarF.B(qVarF.f21573r)).getModeUI(), -1);
        throw null;
    }

    @Override // android.content.ContentProvider
    @JacocoForceIgnore
    public final int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    @JacocoForceIgnore
    public final String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    @JacocoForceIgnore
    public final Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    @JacocoForceIgnore
    public final Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    @JacocoForceIgnore
    public final int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }
}
