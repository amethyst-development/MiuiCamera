package com.xiaomi.camera.mivi.util;

import A.N2;
import A.P;
import A.Q;
import A.W;
import android.text.TextUtils;
import androidx.concurrent.futures.a;

/* JADX INFO: loaded from: classes5.dex */
public final class LogPrefixUtil {
    private static final String C_AFTER = "]";
    private static final String C_EMPTY = " ";
    private static final String C_H = "-";
    private static final String C_PRE = "[";
    private static final String END = "END";
    private static final String KEY_PROCESS_PREFIX = "[K_PROCESS]";
    private static final String START = "START";

    private LogPrefixUtil() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String getPrefix(String str, int i10, String str2) {
        String strE = a.e(i10, "");
        if (i10 == 0) {
            strE = END;
        } else if (i10 == 1) {
            strE = START;
        }
        return TextUtils.isEmpty(str2) ? N2.h("[K_PROCESS][", str, C_H, strE, "] ") : W.h(P.g("[K_PROCESS][", str, C_H, strE, "]["), str2, "] ");
    }

    public static String getPrefix(String str) {
        return TextUtils.isEmpty(str) ? "" : Q.e(C_PRE, str, "] ");
    }
}
