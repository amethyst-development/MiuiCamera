package com.xiaomi.continuity.jni;

import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class NInputStream extends InputStream {
    private final NInputReader mNReader;

    public NInputStream(NInputReader nInputReader) {
        this.mNReader = nInputReader;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.InputStream
    public int read() {
        return this.mNReader.read();
    }

    @Override // java.io.InputStream
    public long skip(long j10) {
        return this.mNReader.skip(j10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        return this.mNReader.read(bArr, i10, i11);
    }
}
