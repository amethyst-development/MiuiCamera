package com.xiaomi.onetrack.util;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20509a = "IdentifierManager";
    private static Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Class<?> f20510c;
    private static Method d;

    static {
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            f20510c = cls;
            b = cls.newInstance();
            d = f20510c.getMethod("getOAID", Context.class);
        } catch (Exception e) {
            r.a(f20509a, "reflect exception!", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean a() {
        return (f20510c == null || b == null) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static String a(Context context) {
        return a(context, d);
    }

    private static String a(Context context, Method method) {
        Object obj;
        if (context != null && (obj = b) != null && method != null) {
            try {
                Object objInvoke = method.invoke(obj, context);
                if (objInvoke != null) {
                    return (String) objInvoke;
                }
                return "";
            } catch (Throwable th2) {
                r.a(f20509a, "oaid invoke exception!", th2);
                return "";
            }
        }
        return "";
    }
}
