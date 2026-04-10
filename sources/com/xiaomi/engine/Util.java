package com.xiaomi.engine;

import A.C0644w3;
import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
class Util {
    private static final String TAG = "Util";

    public static void assertOrNot(int i10, @NonNull String str, @NonNull String str2) {
        if (i10 == 0) {
            Locale locale = Locale.ENGLISH;
            Log.d(str, str2 + ": succeed");
            return;
        }
        String statusDescription = toStatusDescription(i10);
        Locale locale2 = Locale.ENGLISH;
        Log.e(str, str2 + ": error " + statusDescription);
    }

    public static void dumpMetaDataToLog(Object obj) {
        Log.d(TAG, "dumpMetaDataToLog: ===============================================");
        try {
            obj.getClass().getMethod("dumpToLog", null).invoke(obj, null);
        } catch (Exception e) {
            Log.e(TAG, "dumpMetaDataToLog: ", e);
        }
        Log.d(TAG, "dumpMetaDataToLog: ===============================================");
    }

    private static String toStatusDescription(int i10) {
        if (i10 == 0) {
            return "OK";
        }
        switch (i10) {
            case -2147483647:
                return "INVALID_PARAM";
            case -2147483646:
                return "NO_MEMORY";
            case ResultCode.MIAS_MAP_FAILED /* -2147483645 */:
                return "MAP_FAILED";
            case -2147483644:
                return "UNMAP_FAILED";
            case ResultCode.MIAS_OPEN_FAILED /* -2147483643 */:
                return "OPEN_FAILED";
            case ResultCode.MIAS_INVALID_CALL /* -2147483642 */:
                return "INVALID_CALL";
            default:
                return C0644w3.i("UNKNOWN_ERROR_", i10);
        }
    }
}
