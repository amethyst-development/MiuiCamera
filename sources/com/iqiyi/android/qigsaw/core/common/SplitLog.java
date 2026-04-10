package com.iqiyi.android.qigsaw.core.common;

import A3.H2;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public class SplitLog {
    private static final String TAG = "Split.SplitLog";
    private static Logger defaultLogger;
    private static Logger splitLogImp;

    public interface Logger {
        void d(String str, String str2, Throwable th2);

        void d(String str, String str2, Object... objArr);

        void e(String str, String str2, Throwable th2);

        void e(String str, String str2, Object... objArr);

        void i(String str, String str2, Throwable th2);

        void i(String str, String str2, Object... objArr);

        void printErrStackTrace(String str, Throwable th2, String str2, Object... objArr);

        void v(String str, String str2, Throwable th2);

        void v(String str, String str2, Object... objArr);

        void w(String str, String str2, Throwable th2);

        void w(String str, String str2, Object... objArr);
    }

    static {
        Logger logger = new Logger() { // from class: com.iqiyi.android.qigsaw.core.common.SplitLog.1
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
            public void d(String str, String str2, Object... objArr) {
                if (objArr != null && objArr.length != 0) {
                    str2 = String.format(str2, objArr);
                }
                Log.d(str, str2);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
            public void e(String str, String str2, Object... objArr) {
                if (objArr != null && objArr.length != 0) {
                    str2 = String.format(str2, objArr);
                }
                Log.e(str, str2);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
            public void i(String str, String str2, Object... objArr) {
                if (objArr != null && objArr.length != 0) {
                    str2 = String.format(str2, objArr);
                }
                Log.i(str, str2);
            }

            @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
            public void printErrStackTrace(String str, Throwable th2, String str2, Object... objArr) {
                if (objArr != null && objArr.length != 0) {
                    str2 = String.format(str2, objArr);
                }
                if (str2 == null) {
                    str2 = "";
                }
                StringBuilder sbI = H2.i(str2, "  ");
                sbI.append(Log.getStackTraceString(th2));
                Log.e(str, sbI.toString());
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
            public void v(String str, String str2, Object... objArr) {
                if (objArr != null && objArr.length != 0) {
                    str2 = String.format(str2, objArr);
                }
                Log.v(str, str2);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
            public void w(String str, String str2, Object... objArr) {
                if (objArr != null && objArr.length != 0) {
                    str2 = String.format(str2, objArr);
                }
                Log.w(str, str2);
            }

            @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
            public void d(String str, String str2, Throwable th2) {
                Log.d(str, str2, th2);
            }

            @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
            public void e(String str, String str2, Throwable th2) {
                Log.e(str, str2, th2);
            }

            @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
            public void i(String str, String str2, Throwable th2) {
                Log.i(str, str2, th2);
            }

            @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
            public void v(String str, String str2, Throwable th2) {
                Log.v(str, str2, th2);
            }

            @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
            public void w(String str, String str2, Throwable th2) {
                Log.w(str, str2, th2);
            }
        };
        defaultLogger = logger;
        splitLogImp = logger;
    }

    private SplitLog() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(String str, String str2, Object... objArr) {
        Logger logger = splitLogImp;
        if (logger != null) {
            logger.d(str, str2, objArr);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void e(String str, String str2, Object... objArr) {
        Logger logger = splitLogImp;
        if (logger != null) {
            logger.e(str, str2, objArr);
        }
    }

    public static Logger getImpl() {
        return splitLogImp;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void i(String str, String str2, Object... objArr) {
        Logger logger = splitLogImp;
        if (logger != null) {
            logger.i(str, str2, objArr);
        }
    }

    public static void printErrStackTrace(String str, Throwable th2, String str2, Object... objArr) {
        Logger logger = splitLogImp;
        if (logger != null) {
            logger.printErrStackTrace(str, th2, str2, objArr);
        }
    }

    public static void setSplitLogImp(Logger logger) {
        splitLogImp = logger;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void v(String str, String str2, Object... objArr) {
        Logger logger = splitLogImp;
        if (logger != null) {
            logger.v(str, str2, objArr);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void w(String str, String str2, Object... objArr) {
        Logger logger = splitLogImp;
        if (logger != null) {
            logger.w(str, str2, objArr);
        }
    }

    public static void d(String str, String str2, Throwable th2) {
        Logger logger = splitLogImp;
        if (logger != null) {
            logger.d(str, str2, th2);
        }
    }

    public static void e(String str, String str2, Throwable th2) {
        Logger logger = splitLogImp;
        if (logger != null) {
            logger.e(str, str2, th2);
        }
    }

    public static void i(String str, String str2, Throwable th2) {
        Logger logger = splitLogImp;
        if (logger != null) {
            logger.i(str, str2, th2);
        }
    }

    public static void v(String str, String str2, Throwable th2) {
        Logger logger = splitLogImp;
        if (logger != null) {
            logger.v(str, str2, th2);
        }
    }

    public static void w(String str, String str2, Throwable th2) {
        Logger logger = splitLogImp;
        if (logger != null) {
            logger.w(str, str2, th2);
        }
    }
}
