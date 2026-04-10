package com.xiaomi.onetrack.util;

import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20407a = "SystemProperties";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Throwable th2) {
            Log.e(r.a(f20407a), "get e" + th2.getMessage());
            return str2;
        }
    }

    public static String a(String str) {
        return a(str, "");
    }

    public static long a(String str, Long l8) {
        try {
            return ((Long) Class.forName("android.os.SystemProperties").getMethod("getLong", String.class, Long.TYPE).invoke(null, str, l8)).longValue();
        } catch (Throwable th2) {
            Log.e(r.a(f20407a), "getLong e" + th2.getMessage());
            return l8.longValue();
        }
    }
}
