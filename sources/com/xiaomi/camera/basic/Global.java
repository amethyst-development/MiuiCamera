package com.xiaomi.camera.basic;

import A.S;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.xiaomi.onetrack.util.ab;

/* JADX INFO: loaded from: classes4.dex */
public class Global {
    public static final int APP_CURRENT_SETTINGS_VERSION = 6;
    private static final String TAG = "Global";
    private static Application sApp;
    private static String sApplicationId;
    private static boolean sIsDebug;
    private static int sVersionCode;
    private static String sVersionName;

    public static int getAppCurrentVersion() {
        try {
            return Integer.parseInt(sVersionName.split(ab.f20373a)[0]);
        } catch (Exception e) {
            Log.e(TAG, S.h(e, new StringBuilder("getAppCurrentVersion: ")), new Object[0]);
            return 6;
        }
    }

    public static Application getApplication() {
        return sApp;
    }

    public static String getApplicationId() {
        return sApplicationId;
    }

    public static Context getContext() {
        return sApp.getBaseContext();
    }

    public static int getVersionCode() {
        return sVersionCode;
    }

    public static String getVersionName() {
        return sVersionName;
    }

    public static void init(Application application, boolean z4, String str, int i10, String str2) {
        sApp = application;
        sIsDebug = z4;
        sVersionName = str;
        sVersionCode = i10;
        sApplicationId = str2;
    }

    public static boolean isDebug() {
        return sIsDebug;
    }

    public static boolean isMainProcess() {
        return TextUtils.equals(Application.getProcessName(), sApplicationId);
    }
}
