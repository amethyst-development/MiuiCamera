package com.android.camera.log;

import A.W;
import Wb.f;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.Locale;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class LogUtil {
    public static final int ASSERT = 7;
    public static final int DEBUG = 3;
    private static final boolean DEBUG_OS;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    private static final boolean IS_RELEASED;
    public static final boolean IS_USER_STABLE;
    private static int LOG_LEVEL = 0;
    private static final String MARKET_NAME;
    private static final String PROP_DEV_APP_LOG = "persist.sys.miui.cam.tmp_level";
    private static final String PROP_STABLE_APP_LOG = "persist.sys.miui.cam.log_level";
    private static final String PROP_STABLE_SYSTEM_LOG = "persist.logd.limit";
    private static final String TAG;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;

    static {
        String strH = W.h(new StringBuilder(), Prefix.CAMERA_LOGTAG_PREFIX, "LogUtil");
        TAG = strH;
        boolean z4 = C3594c.d;
        boolean z7 = z4 && !C3594c.b;
        IS_USER_STABLE = z7;
        String strB = f.b("ro.product.marketname", "");
        MARKET_NAME = strB;
        boolean zEqualsIgnoreCase = Build.DEVICE.equalsIgnoreCase(strB);
        IS_RELEASED = !zEqualsIgnoreCase;
        String str = Build.TYPE;
        DEBUG_OS = "userdebug".equals(str) || "eng".equals(str) || f.c("persist.sys.miui.cam.force_on", z4 ^ true);
        if (!z7 || zEqualsIgnoreCase) {
            LOG_LEVEL = getAppLogLevel(PROP_DEV_APP_LOG, 2);
            android.util.Log.i(strH, "devLog=" + LOG_LEVEL);
            return;
        }
        LOG_LEVEL = Math.min(getSystemLogLevel(4), getAppLogLevel(PROP_STABLE_APP_LOG, 4));
        android.util.Log.i(strH, "stableLog=" + LOG_LEVEL);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(String str, String str2) {
        if (isLoggable(str, 3)) {
            FileLogger.d(str, str2);
            android.util.Log.d(str, str2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void e(String str, String str2) {
        if (isLoggable(str, 6)) {
            FileLogger.e(str, str2);
            android.util.Log.e(str, str2);
        }
    }

    private static int getAppLogLevel(@NonNull String str, int i10) {
        int iIntValue;
        String strA = f.a(str);
        if (TextUtils.isEmpty(strA)) {
            iIntValue = i10;
        } else {
            try {
                iIntValue = Integer.valueOf(strA).intValue();
            } catch (NumberFormatException unused) {
                android.util.Log.w(TAG, str + "'s value should be an integer");
                iIntValue = i10;
            }
        }
        if (iIntValue >= 2 && iIntValue <= 7) {
            return iIntValue;
        }
        String str2 = TAG;
        Locale locale = Locale.ENGLISH;
        android.util.Log.w(str2, str + "'s value " + iIntValue + " is not between 2 and 7");
        return i10;
    }

    private static int getSystemLogLevel(int i10) {
        String strA = f.a(PROP_STABLE_SYSTEM_LOG);
        if (TextUtils.isEmpty(strA)) {
            return i10;
        }
        String lowerCase = strA.toLowerCase();
        lowerCase.getClass();
        switch (lowerCase) {
            case "off":
                return 7;
            case "info":
                return 4;
            case "warn":
                return 5;
            case "debug":
                return 3;
            case "error":
                return 6;
            case "verbose":
                return 2;
            default:
                return i10;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void i(String str, String str2, Throwable th2) {
        if (isLoggable(str, 4)) {
            FileLogger.i(str, str2, th2);
            android.util.Log.i(str, str2, th2);
        }
    }

    public static boolean isDebugOsBuild() {
        return DEBUG_OS;
    }

    public static boolean isLoggable(String str, int i10) {
        return LOG_LEVEL <= i10 || android.util.Log.isLoggable(Prefix.CAMERA_LOGTAG_PREFIX, i10);
    }

    public static void log(int i10, String str, String str2) {
        if (isLoggable(str, i10)) {
            FileLogger.log(i10, str, str2);
            android.util.Log.println(i10, str, str2);
        }
    }

    public static void setLogLevel(int i10) {
        if (i10 < 2 || i10 > 7) {
            return;
        }
        android.util.Log.i(TAG, String.format("setLogLevel: min(%d, %d)", Integer.valueOf(LOG_LEVEL), Integer.valueOf(i10)));
        LOG_LEVEL = Math.min(LOG_LEVEL, i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void v(String str, String str2) {
        if (isLoggable(str, 2)) {
            FileLogger.v(str, str2);
            android.util.Log.v(str, str2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void w(String str, String str2) {
        if (isLoggable(str, 5)) {
            FileLogger.w(str, str2);
            android.util.Log.w(str, str2);
        }
    }

    public static void d(String str, String str2, Throwable th2) {
        if (isLoggable(str, 3)) {
            FileLogger.d(str, str2, th2);
            android.util.Log.d(str, str2, th2);
        }
    }

    public static void e(String str, String str2, Throwable th2) {
        if (isLoggable(str, 6)) {
            FileLogger.e(str, str2, th2);
            android.util.Log.e(str, str2, th2);
        }
    }

    public static void i(String str, String str2) {
        if (isLoggable(str, 4)) {
            FileLogger.i(str, str2);
            android.util.Log.i(str, str2);
        }
    }

    public static void v(String str, String str2, Throwable th2) {
        if (isLoggable(str, 2)) {
            FileLogger.v(str, str2, th2);
            android.util.Log.v(str, str2, th2);
        }
    }

    public static void w(String str, Throwable th2) {
        if (isLoggable(str, 5)) {
            FileLogger.w(str, "", th2);
            android.util.Log.w(str, th2);
        }
    }

    public static void w(String str, String str2, Throwable th2) {
        if (isLoggable(str, 5)) {
            FileLogger.w(str, str2, th2);
            android.util.Log.w(str, str2, th2);
        }
    }
}
