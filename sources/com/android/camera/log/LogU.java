package com.android.camera.log;

import A.N2;
import A.W;

/* JADX INFO: loaded from: classes2.dex */
public final class LogU {
    private static final String USER_ACTION_PREFIX = "[U_ACTION]: ";

    private LogU() {
    }

    private static String getMsg(String str) {
        return N2.g(USER_ACTION_PREFIX, str);
    }

    private static String getTag(String str) {
        return W.h(new StringBuilder(), Prefix.CAMERA_LOGTAG_PREFIX, str);
    }

    public static void i(String str, String str2) {
        LogUtil.i(getTag(str), getMsg(str2));
    }
}
