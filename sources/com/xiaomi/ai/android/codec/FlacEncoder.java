package com.xiaomi.ai.android.codec;

/* JADX INFO: loaded from: classes4.dex */
public class FlacEncoder {
    private native void native_delete(long j10);

    private native byte[] native_flac_encode(long j10, byte[] bArr, int i10, int i11, int i12);

    private native byte[] native_flac_encode_32bits(long j10, byte[] bArr, int i10, int i11, int i12);

    private native long native_new();

    public final void finalize() throws Throwable {
        super.finalize();
    }
}
