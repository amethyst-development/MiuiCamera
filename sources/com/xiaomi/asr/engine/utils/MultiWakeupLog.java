package com.xiaomi.asr.engine.utils;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class MultiWakeupLog {
    private static final String TAG = "MultiWakeupLog";
    private static boolean isPrintLog = true;

    public static void d(String str) {
        if (isPrintLog) {
            Log.d(TAG, str);
        }
    }

    public static void e(String str) {
        if (isPrintLog) {
            Log.e(TAG, str);
        }
    }

    public static void i(String str) {
        if (isPrintLog) {
            Log.i(TAG, str);
        }
    }

    public static void openLog(boolean z4) {
        isPrintLog = z4;
    }

    public static void w(String str) {
        if (isPrintLog) {
            Log.w(TAG, str);
        }
    }
}
