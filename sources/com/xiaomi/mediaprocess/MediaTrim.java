package com.xiaomi.mediaprocess;

/* JADX INFO: loaded from: classes6.dex */
public class MediaTrim {

    public interface Callback {
    }

    private static native int MediaTrimJni(String str, String str2, long j10, long j11, int i10, int i11, Callback callback);

    private static native int cancelmediatrimJni(String str);
}
