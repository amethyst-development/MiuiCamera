package com.android.camera.log;

import A.W;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class Log {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(String str, String str2, Object... objArr) {
        if (objArr.length == 0) {
            LogUtil.d(getTag(str), str2);
        } else {
            LogUtil.d(getTag(str), String.format(Locale.ENGLISH, str2, objArr));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void e(String str, String str2, Object... objArr) {
        if (objArr.length == 0) {
            LogUtil.e(getTag(str), str2);
        } else {
            LogUtil.e(getTag(str), String.format(str2, objArr));
        }
    }

    private static String getTag(String str) {
        return W.h(new StringBuilder(), Prefix.CAMERA_LOGTAG_PREFIX, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void i(String str, String str2, Object... objArr) {
        if (objArr.length == 0) {
            LogUtil.i(getTag(str), str2);
        } else {
            LogUtil.i(getTag(str), String.format(Locale.ENGLISH, str2, objArr));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void v(String str, String str2) {
        LogUtil.v(getTag(str), str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void w(String str, String str2, Object... objArr) {
        if (objArr.length == 0) {
            LogUtil.w(getTag(str), str2);
        } else {
            LogUtil.w(getTag(str), String.format(str2, objArr));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void v(String str, String str2, Throwable th2) {
        LogUtil.v(getTag(str), str2, th2);
    }

    public static void d(String str, String str2, Throwable th2) {
        LogUtil.d(getTag(str), str2, th2);
    }

    public static void e(String str, String str2, Throwable th2) {
        LogUtil.e(getTag(str), str2, th2);
    }

    public static void i(String str, String str2, Throwable th2) {
        LogUtil.i(getTag(str), str2, th2);
    }

    public static void w(String str, String str2, Throwable th2) {
        LogUtil.w(getTag(str), str2, th2);
    }

    public static void w(String str, Throwable th2) {
        LogUtil.w(getTag(str), th2);
    }
}
