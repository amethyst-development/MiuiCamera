package com.google.android.play.core.splitcompat.util;

import A.B2;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.RestrictTo;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class PlayCore {
    private String mTag;

    public PlayCore(String str) {
        String str2 = "UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ";
        String strValueOf = String.valueOf(str);
        this.mTag = strValueOf.length() != 0 ? str2.concat(strValueOf) : str2;
    }

    private int log(int i10, String str, Object[] objArr) {
        if (Log.isLoggable("PlayCore", i10)) {
            return Log.i("PlayCore", logInternal(this.mTag, str, objArr));
        }
        return 0;
    }

    private static String logInternal(String str, String str2, Object... objArr) {
        String strG = B2.g(str, " : ", str2);
        if (objArr == null || objArr.length <= 0) {
            return strG;
        }
        try {
            return String.format(Locale.US, strG, objArr);
        } catch (Throwable th2) {
            Log.e("PlayCore", strG.length() != 0 ? "Unable to format ".concat(strG) : "Unable to format ", th2);
            return strG + " [" + TextUtils.join(", ", objArr) + "]";
        }
    }

    public int debug(String str, Object... objArr) {
        return log(3, str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int error(String str, Object... objArr) {
        return log(6, str, objArr);
    }

    public int info(String str, Object... objArr) {
        return log(4, str, objArr);
    }

    public int warn(String str, Object... objArr) {
        return log(5, str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public int error(Throwable th2, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", logInternal(this.mTag, str, objArr), th2);
        }
        return 0;
    }
}
