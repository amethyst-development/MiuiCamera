package com.xiaomi.asr.engine.jni;

/* JADX INFO: loaded from: classes4.dex */
public class MultiWakeupEngineInterface {
    public static void loadLibrary(String str) {
        System.loadLibrary(str);
    }

    public native String wakeupDebugFeedData(byte[] bArr, int i10);

    public native int wakeupDestroy();

    public native WakeupInfo wakeupFeedData(byte[] bArr, int i10, int i11, WakeupInfo wakeupInfo);

    public native int wakeupGetFrameSize();

    public native int wakeupInit(String str);

    public native int wakeupReset();

    public native String wakeupVersion();
}
