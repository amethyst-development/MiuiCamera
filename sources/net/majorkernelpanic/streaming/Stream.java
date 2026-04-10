package net.majorkernelpanic.streaming;

import android.media.MediaCodec;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public interface Stream {
    void configure() throws IllegalStateException, IOException;

    long getBitrate();

    int[] getDestinationPorts();

    int[] getLocalPorts();

    int getSSRC();

    String getSessionDescription() throws IllegalStateException;

    boolean isSharedMediaCodecMode();

    boolean isStreaming();

    void queueBuffer(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) throws InterruptedIOException;

    void setDestinationAddress(InetAddress inetAddress);

    void setDestinationPorts(int i10);

    void setDestinationPorts(int i10, int i11);

    void setHdrExtData(byte[] bArr);

    void setOutputStream(OutputStream outputStream, byte b);

    void setSharedMediaCodecMode(boolean z4);

    void setTimeToLive(int i10) throws IOException;

    void start() throws IllegalStateException, IOException;

    void stop();
}
