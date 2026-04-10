package com.android.camera.log;

import A.W;
import androidx.concurrent.futures.a;

/* JADX INFO: loaded from: classes2.dex */
public final class LogD {
    private static final String DEBUG;
    private static final String DEBUG_PRE;

    static {
        StringBuilder sb2 = new StringBuilder();
        String str = Prefix.CAMERA_LOGTAG_PREFIX;
        DEBUG = W.h(sb2, str, "DEBUG");
        DEBUG_PRE = a.g(str, "[DEBUG]:");
    }

    private LogD() {
    }

    public static void d(String str, String str2) {
        if (android.util.Log.isLoggable(DEBUG, 3)) {
            LogUtil.d(getTag(str), getMsg(str2));
        }
    }

    private static String getMsg(String str) {
        return W.h(new StringBuilder(), DEBUG_PRE, str);
    }

    private static String getTag(String str) {
        return W.h(new StringBuilder(), Prefix.CAMERA_LOGTAG_PREFIX, str);
    }

    public static void v(String str, String str2) {
        if (android.util.Log.isLoggable(DEBUG, 2)) {
            LogUtil.v(getTag(str), getMsg(str2));
        }
    }
}
