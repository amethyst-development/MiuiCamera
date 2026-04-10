package com.android.camera.log;

import A.N2;
import A.W;

/* JADX INFO: loaded from: classes2.dex */
public final class LogK {
    private static final String KEY_PROCESS_PREFIX = "[K_PROCESS]: ";

    private LogK() {
    }

    public static void d(String str, String str2) {
        LogUtil.d(getTag(str), getMsg(str2));
    }

    public static void e(String str, String str2) {
        LogUtil.e(getTag(str), getMsg(str2));
    }

    private static String getMsg(String str) {
        return N2.g(KEY_PROCESS_PREFIX, str);
    }

    private static String getTag(String str) {
        return W.h(new StringBuilder(), Prefix.CAMERA_LOGTAG_PREFIX, str);
    }

    public static void i(String str, String str2) {
        LogUtil.i(getTag(str), getMsg(str2));
    }

    public static void v(String str, String str2) {
        LogUtil.v(getTag(str), getMsg(str2));
    }

    public static void w(String str, String str2) {
        LogUtil.w(getTag(str), getMsg(str2));
    }
}
