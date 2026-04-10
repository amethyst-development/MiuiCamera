package com.google.android.exoplayer2.util;

import A3.H2;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.net.UnknownHostException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes3.dex */
public final class Log {
    public static final int LOG_LEVEL_ALL = 0;
    public static final int LOG_LEVEL_ERROR = 3;
    public static final int LOG_LEVEL_INFO = 1;
    public static final int LOG_LEVEL_OFF = Integer.MAX_VALUE;
    public static final int LOG_LEVEL_WARNING = 2;
    private static int logLevel = 0;
    private static boolean logStackTraces = true;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface LogLevel {
    }

    private Log() {
    }

    @Pure
    private static String appendThrowableString(String str, @Nullable Throwable th2) {
        String throwableString = getThrowableString(th2);
        if (TextUtils.isEmpty(throwableString)) {
            return str;
        }
        StringBuilder sbI = H2.i(str, "\n  ");
        sbI.append(throwableString.replace("\n", "\n  "));
        sbI.append('\n');
        return sbI.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Pure
    public static void d(@Size(max = 23) String str, String str2) {
        if (logLevel == 0) {
            android.util.Log.d(str, str2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Pure
    public static void e(@Size(max = 23) String str, String str2) {
        if (logLevel <= 3) {
            android.util.Log.e(str, str2);
        }
    }

    @Pure
    public static int getLogLevel() {
        return logLevel;
    }

    @Nullable
    @Pure
    public static String getThrowableString(@Nullable Throwable th2) {
        if (th2 == null) {
            return null;
        }
        return isCausedByUnknownHostException(th2) ? "UnknownHostException (no network)" : !logStackTraces ? th2.getMessage() : android.util.Log.getStackTraceString(th2).trim().replace("\t", "    ");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Pure
    public static void i(@Size(max = 23) String str, String str2) {
        if (logLevel <= 1) {
            android.util.Log.i(str, str2);
        }
    }

    @Pure
    private static boolean isCausedByUnknownHostException(@Nullable Throwable th2) {
        while (th2 != null) {
            if (th2 instanceof UnknownHostException) {
                return true;
            }
            th2 = th2.getCause();
        }
        return false;
    }

    public static void setLogLevel(int i10) {
        logLevel = i10;
    }

    public static void setLogStackTraces(boolean z4) {
        logStackTraces = z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Pure
    public static void w(@Size(max = 23) String str, String str2) {
        if (logLevel <= 2) {
            android.util.Log.w(str, str2);
        }
    }

    @Pure
    public static void d(@Size(max = 23) String str, String str2, @Nullable Throwable th2) {
        d(str, appendThrowableString(str2, th2));
    }

    @Pure
    public static void e(@Size(max = 23) String str, String str2, @Nullable Throwable th2) {
        e(str, appendThrowableString(str2, th2));
    }

    @Pure
    public static void i(@Size(max = 23) String str, String str2, @Nullable Throwable th2) {
        i(str, appendThrowableString(str2, th2));
    }

    @Pure
    public static void w(@Size(max = 23) String str, String str2, @Nullable Throwable th2) {
        w(str, appendThrowableString(str2, th2));
    }
}
