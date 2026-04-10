package J3;

import com.android.camera.log.Log;
import com.iqiyi.android.qigsaw.core.common.SplitLog;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements SplitLog.Logger {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
    public final void d(String str, String str2, Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            str2 = String.format(str2, objArr);
        }
        Log.d(str, str2, new Object[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
    public final void e(String str, String str2, Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            str2 = String.format(str2, objArr);
        }
        Log.e(str, str2, new Object[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
    public final void i(String str, String str2, Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            str2 = String.format(str2, objArr);
        }
        Log.i(str, str2, new Object[0]);
    }

    @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
    public final void printErrStackTrace(String str, Throwable th2, String str2, Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            str2 = String.format(str2, objArr);
        }
        if (str2 == null) {
            str2 = "";
        }
        Log.e(str, str2, th2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
    public final void v(String str, String str2, Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            str2 = String.format(str2, objArr);
        }
        Log.v(str, str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
    public final void w(String str, String str2, Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            str2 = String.format(str2, objArr);
        }
        Log.w(str, str2, new Object[0]);
    }

    @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
    public final void d(String str, String str2, Throwable th2) {
        Log.d(str, str2, th2);
    }

    @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
    public final void e(String str, String str2, Throwable th2) {
        Log.e(str, str2, th2);
    }

    @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
    public final void i(String str, String str2, Throwable th2) {
        Log.i(str, str2, th2);
    }

    @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
    public final void v(String str, String str2, Throwable th2) {
        Log.v(str, str2, th2);
    }

    @Override // com.iqiyi.android.qigsaw.core.common.SplitLog.Logger
    public final void w(String str, String str2, Throwable th2) {
        Log.w(str, str2, th2);
    }
}
