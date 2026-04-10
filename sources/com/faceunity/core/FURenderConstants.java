package com.faceunity.core;

import android.annotation.SuppressLint;
import android.app.Application;
import com.google.android.exoplayer2.util.MimeTypes;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\u0004H\u0003R\u001a\u0010\u0003\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/faceunity/core/FURenderConstants;", "", "()V", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "getApplication$annotations", "getApplication", "()Landroid/app/Application;", "mApplication", "reflectionGetApplication", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FURenderConstants {
    public static final FURenderConstants INSTANCE = new FURenderConstants();
    private static volatile Application mApplication;

    private FURenderConstants() {
    }

    public static final Application getApplication() {
        if (mApplication != null) {
            Application application = mApplication;
            l.c(application);
            return application;
        }
        mApplication = INSTANCE.reflectionGetApplication();
        Application application2 = mApplication;
        l.c(application2);
        return application2;
    }

    public static /* synthetic */ void getApplication$annotations() {
    }

    @SuppressLint({"PrivateApi"})
    private final Application reflectionGetApplication() throws IllegalAccessException, InvocationTargetException {
        Object objInvoke = Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
        if (objInvoke != null) {
            return (Application) objInvoke;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.app.Application");
    }
}
