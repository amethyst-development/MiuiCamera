package org.apache.poi.poifs.nio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
public class ByteArrayBackedDataSource extends DataSource {
    private byte[] buffer;
    private long size;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ByteArrayBackedDataSource(byte[] bArr, int i10) {
        this.buffer = bArr;
        this.size = i10;
    }

    private void extend(long j10) {
        byte[] bArr = this.buffer;
        long length = j10 - ((long) bArr.length);
        if (length < ((double) bArr.length) * 0.25d) {
            length = (long) (((double) bArr.length) * 0.25d);
        }
        if (length < IjkMediaMeta.AV_CH_TOP_FRONT_LEFT) {
            length = 4096;
        }
        byte[] bArr2 = new byte[(int) (length + ((long) bArr.length))];
        System.arraycopy(bArr, 0, bArr2, 0, (int) this.size);
        this.buffer = bArr2;
    }

    @Override // org.apache.poi.poifs.nio.DataSource
    public void close() {
        this.buffer = null;
        this.size = -1L;
    }

    @Override // org.apache.poi.poifs.nio.DataSource
    public void copyTo(OutputStream outputStream) throws IOException {
        outputStream.write(this.buffer, 0, (int) this.size);
    }

    @Override // org.apache.poi.poifs.nio.DataSource
    public ByteBuffer read(int i10, long j10) {
        long j11 = this.size;
        if (j10 < j11) {
            return ByteBuffer.wrap(this.buffer, (int) j10, (int) Math.min(i10, j11 - j10));
        }
        throw new IndexOutOfBoundsException("Unable to read " + i10 + " bytes from " + j10 + " in stream of length " + this.size);
    }

    @Override // org.apache.poi.poifs.nio.DataSource
    public long size() {
        return this.size;
    }

    @Override // org.apache.poi.poifs.nio.DataSource
    public void write(ByteBuffer byteBuffer, long j10) {
        long jCapacity = ((long) byteBuffer.capacity()) + j10;
        if (jCapacity > this.buffer.length) {
            extend(jCapacity);
        }
        byteBuffer.get(this.buffer, (int) j10, byteBuffer.capacity());
        if (jCapacity > this.size) {
            this.size = jCapacity;
        }
    }

    public ByteArrayBackedDataSource(byte[] bArr) {
        this(bArr, bArr.length);
    }
}
