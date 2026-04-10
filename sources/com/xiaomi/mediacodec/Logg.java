package com.xiaomi.mediacodec;

/* JADX INFO: loaded from: classes6.dex */
public class Logg {
    public static native void Log(String str, int i10);

    public static void LogD(String str) {
        Log(str, 1);
    }

    public static void LogE(String str) {
        Log(str, 4);
    }

    public static void LogI(String str) {
        Log(str, 2);
    }

    public static void LogW(String str) {
        Log(str, 3);
    }
}
