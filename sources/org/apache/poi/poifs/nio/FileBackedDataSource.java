package org.apache.poi.poifs.nio;

import V1.A;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import org.apache.poi.util.IOUtils;

/* JADX INFO: loaded from: classes7.dex */
public class FileBackedDataSource extends DataSource {
    private FileChannel channel;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FileBackedDataSource(File file) throws FileNotFoundException {
        if (!file.exists()) {
            throw new FileNotFoundException(file.toString());
        }
        this.channel = new RandomAccessFile(file, "r").getChannel();
    }

    @Override // org.apache.poi.poifs.nio.DataSource
    public void close() throws IOException {
        this.channel.close();
    }

    @Override // org.apache.poi.poifs.nio.DataSource
    public void copyTo(OutputStream outputStream) throws IOException {
        WritableByteChannel writableByteChannelNewChannel = Channels.newChannel(outputStream);
        FileChannel fileChannel = this.channel;
        fileChannel.transferTo(0L, fileChannel.size(), writableByteChannelNewChannel);
    }

    @Override // org.apache.poi.poifs.nio.DataSource
    public ByteBuffer read(int i10, long j10) throws IOException {
        if (j10 >= size()) {
            throw new IllegalArgumentException(A.d(j10, "Position ", " past the end of the file"));
        }
        this.channel.position(j10);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
        if (IOUtils.readFully(this.channel, byteBufferAllocate) == -1) {
            throw new IllegalArgumentException(A.d(j10, "Position ", " past the end of the file"));
        }
        byteBufferAllocate.position(0);
        return byteBufferAllocate;
    }

    @Override // org.apache.poi.poifs.nio.DataSource
    public long size() throws IOException {
        return this.channel.size();
    }

    @Override // org.apache.poi.poifs.nio.DataSource
    public void write(ByteBuffer byteBuffer, long j10) throws IOException {
        this.channel.write(byteBuffer, j10);
    }

    public FileBackedDataSource(FileChannel fileChannel) {
        this.channel = fileChannel;
    }
}
