package com.android.camera.log;

/* JADX INFO: loaded from: classes2.dex */
public final class DumpTrace {
    private DumpTrace() {
    }

    private static String getCaller(StackTraceElement[] stackTraceElementArr, int i10) {
        int i11 = i10 + 4;
        return i11 >= stackTraceElementArr.length ? "<bottom of call stack>" : stackTraceElementArr[i11].toString();
    }

    public static String getCallers(int i10) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append(getCaller(stackTrace, i11));
            sb2.append(", ");
        }
        return sb2.toString();
    }
}
