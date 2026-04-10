package org.apache.poi.openxml4j.opc.internal;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public final class MemoryPackagePartOutputStream extends OutputStream {
    private ByteArrayOutputStream _buff = new ByteArrayOutputStream();
    private MemoryPackagePart _part;

    public MemoryPackagePartOutputStream(MemoryPackagePart memoryPackagePart) {
        this._part = memoryPackagePart;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        flush();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this._buff.flush();
        MemoryPackagePart memoryPackagePart = this._part;
        byte[] bArr = memoryPackagePart.data;
        if (bArr != null) {
            byte[] bArr2 = new byte[this._buff.size() + bArr.length];
            byte[] bArr3 = this._part.data;
            System.arraycopy(bArr3, 0, bArr2, 0, bArr3.length);
            byte[] byteArray = this._buff.toByteArray();
            System.arraycopy(byteArray, 0, bArr2, this._part.data.length, byteArray.length);
            this._part.data = bArr2;
        } else {
            memoryPackagePart.data = this._buff.toByteArray();
        }
        this._buff.reset();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.OutputStream
    public void write(int i10) {
        this._buff.write(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        this._buff.write(bArr, i10, i11);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this._buff.write(bArr);
    }
}
