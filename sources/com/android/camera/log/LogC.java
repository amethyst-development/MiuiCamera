package com.android.camera.log;

import A.W;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class LogC {
    private static final String CONTINUAL = W.h(new StringBuilder(), Prefix.CAMERA_LOGTAG_PREFIX, "C_");

    private LogC() {
    }

    private static String getTag(String str) {
        return W.h(new StringBuilder(), CONTINUAL, str);
    }

    private static void logv(String str, String str2) {
        if (android.util.Log.isLoggable(CONTINUAL, 2)) {
            LogUtil.v(getTag(str), str2);
        }
    }

    public static void v(String str, String str2, Object... objArr) {
        if (objArr.length == 0) {
            logv(str, str2);
        } else {
            logv(str, String.format(Locale.ENGLISH, str2, objArr));
        }
    }
}
