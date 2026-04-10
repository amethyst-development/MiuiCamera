package com.xiaomi.onetrack.util;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Method f20442a;
    private static Method b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f20443c;

    static {
        try {
            Class<?> cls = Class.forName("miui.util.FeatureParser");
            f20442a = cls.getMethod("getString", String.class);
            b = cls.getMethod("getBoolean", String.class);
            f20443c = cls.getMethod("getInteger", String.class);
        } catch (Throwable unused) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String a(String str) {
        Method method = f20442a;
        if (method == null) {
            return "";
        }
        try {
            return String.valueOf(method.invoke(null, str));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean a(String str, boolean z4) {
        Method method = b;
        if (method == null) {
            return z4;
        }
        try {
            return ((Boolean) method.invoke(null, str, Boolean.valueOf(z4))).booleanValue();
        } catch (Throwable unused) {
            return z4;
        }
    }

    public static int a(String str, int i10) {
        Method method = f20443c;
        if (method == null) {
            return i10;
        }
        try {
            return ((Integer) method.invoke(null, str, Integer.valueOf(i10))).intValue();
        } catch (Throwable unused) {
            return i10;
        }
    }
}
