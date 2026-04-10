package mj;

import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.Channel;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements ByteChannel, Channel, Closeable, ReadableByteChannel, WritableByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileChannel f26658a;

    public a(FileChannel fileChannel) throws FileNotFoundException {
        this.f26658a = fileChannel;
    }

    public final void a(long j10) throws IOException {
        this.f26658a.position(j10);
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f26658a.close();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return this.f26658a.isOpen();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) throws IOException {
        return this.f26658a.read(byteBuffer);
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) throws IOException {
        return this.f26658a.write(byteBuffer);
    }
}
