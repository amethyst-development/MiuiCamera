package net.majorkernelpanic.streaming;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.HandlerThread;
import com.android.camera.log.Log;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import net.majorkernelpanic.streaming.rtp.AbstractPacketizer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class MediaStream extends MediaCodec.Callback implements Stream {
    protected static final String TAG = "MediaStream";
    protected InetAddress mDestination;
    protected MediaCodec mMediaCodec;
    protected HandlerThread mMediaCodecHandlerThread;
    protected AbstractPacketizer mPacketizer = null;
    protected boolean mStreaming = false;
    protected boolean mConfigured = false;
    protected int mRtpPort = 0;
    protected int mRtcpPort = 0;
    protected byte mChannelIdentifier = 0;
    protected OutputStream mOutputStream = null;
    private int mTTL = 64;
    protected boolean mSharedMediaCodecMode = false;

    @Override // net.majorkernelpanic.streaming.Stream
    public synchronized void configure() throws IllegalStateException, IOException {
        try {
            if (this.mStreaming) {
                throw new IllegalStateException("Can't be called while streaming.");
            }
            AbstractPacketizer abstractPacketizer = this.mPacketizer;
            if (abstractPacketizer != null) {
                abstractPacketizer.setDestination(this.mDestination, this.mRtpPort, this.mRtcpPort);
                this.mPacketizer.getRtpSocket().setOutputStream(this.mOutputStream, this.mChannelIdentifier);
                Log.d(TAG, "configure: dest = " + this.mDestination + ", ports = (" + this.mRtpPort + ", " + this.mRtcpPort + ")", new Object[0]);
            }
            this.mConfigured = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // net.majorkernelpanic.streaming.Stream
    public long getBitrate() {
        if (this.mStreaming) {
            return this.mPacketizer.getRtpSocket().getBitrate();
        }
        return 0L;
    }

    @Override // net.majorkernelpanic.streaming.Stream
    public int[] getDestinationPorts() {
        return new int[]{this.mRtpPort, this.mRtcpPort};
    }

    @Override // net.majorkernelpanic.streaming.Stream
    public int[] getLocalPorts() {
        return this.mPacketizer.getRtpSocket().getLocalPorts();
    }

    @Override // net.majorkernelpanic.streaming.Stream
    public int getSSRC() {
        return this.mPacketizer.getSSRC();
    }

    @Override // net.majorkernelpanic.streaming.Stream
    public abstract String getSessionDescription();

    @Override // net.majorkernelpanic.streaming.Stream
    public boolean isSharedMediaCodecMode() {
        return this.mSharedMediaCodecMode;
    }

    @Override // net.majorkernelpanic.streaming.Stream
    public boolean isStreaming() {
        return this.mStreaming;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
    }

    @Override // android.media.MediaCodec.Callback
    public synchronized void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
    }

    @Override // android.media.MediaCodec.Callback
    public synchronized void onOutputBufferAvailable(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        ByteBuffer outputBuffer;
        if (this.mMediaCodec == null) {
            return;
        }
        try {
            try {
                outputBuffer = mediaCodec.getOutputBuffer(i10);
            } catch (InterruptedIOException unused) {
                Log.d(TAG, "Failed to queue codec output buffer to packetizer", new Object[0]);
            }
            if (outputBuffer != null) {
                queueBuffer(outputBuffer, bufferInfo);
                return;
            }
            return;
        } finally {
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
    }

    @Override // net.majorkernelpanic.streaming.Stream
    public synchronized void queueBuffer(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) throws InterruptedIOException {
        AbstractPacketizer abstractPacketizer;
        if (this.mStreaming && (abstractPacketizer = this.mPacketizer) != null) {
            int i10 = bufferInfo.size + 12;
            ByteBuffer byteBufferDequeueBuffer = abstractPacketizer.dequeueBuffer(i10, byteBuffer.isDirect());
            if (byteBufferDequeueBuffer != null) {
                byteBuffer.position(bufferInfo.offset);
                byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                byteBufferDequeueBuffer.clear().limit(i10);
                byteBufferDequeueBuffer.putLong(bufferInfo.presentationTimeUs);
                byteBufferDequeueBuffer.putInt(bufferInfo.flags);
                byteBufferDequeueBuffer.put(byteBuffer);
                byteBufferDequeueBuffer.flip();
                this.mPacketizer.queueBuffer(byteBufferDequeueBuffer);
            }
        }
    }

    @Override // net.majorkernelpanic.streaming.Stream
    public void setDestinationAddress(InetAddress inetAddress) {
        this.mDestination = inetAddress;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // net.majorkernelpanic.streaming.Stream
    public void setDestinationPorts(int i10) {
        if (i10 % 2 == 1) {
            this.mRtpPort = i10 - 1;
            this.mRtcpPort = i10;
        } else {
            this.mRtpPort = i10;
            this.mRtcpPort = i10 + 1;
        }
    }

    @Override // net.majorkernelpanic.streaming.Stream
    public void setHdrExtData(byte[] bArr) {
        AbstractPacketizer abstractPacketizer = this.mPacketizer;
        if (abstractPacketizer != null) {
            abstractPacketizer.setHdrExtData(bArr);
        }
    }

    @Override // net.majorkernelpanic.streaming.Stream
    public void setOutputStream(OutputStream outputStream, byte b) {
        this.mOutputStream = outputStream;
        this.mChannelIdentifier = b;
    }

    @Override // net.majorkernelpanic.streaming.Stream
    public void setSharedMediaCodecMode(boolean z4) {
        this.mSharedMediaCodecMode = z4;
    }

    @Override // net.majorkernelpanic.streaming.Stream
    public void setTimeToLive(int i10) throws IOException {
        this.mTTL = i10;
    }

    @Override // net.majorkernelpanic.streaming.Stream
    public synchronized void start() throws IllegalStateException, IOException {
        if (this.mDestination == null) {
            throw new IllegalStateException("No destination ip address set for the stream !");
        }
        if (this.mRtpPort <= 0 || this.mRtcpPort <= 0) {
            throw new IllegalStateException("No destination ports set for the stream !");
        }
        this.mPacketizer.setTimeToLive(this.mTTL);
        startStreaming();
    }

    public abstract void startStreaming() throws IOException;

    @Override // net.majorkernelpanic.streaming.Stream
    public synchronized void stop() {
        if (this.mStreaming) {
            try {
                this.mPacketizer.stop();
            } catch (Exception e) {
                Log.w(TAG, "stop: " + e.getMessage(), new Object[0]);
            }
            MediaCodec mediaCodec = this.mMediaCodec;
            if (mediaCodec != null) {
                try {
                    mediaCodec.stop();
                    this.mMediaCodec.release();
                    this.mMediaCodec = null;
                } catch (Exception unused) {
                }
            }
            HandlerThread handlerThread = this.mMediaCodecHandlerThread;
            if (handlerThread != null) {
                handlerThread.quit();
                this.mMediaCodecHandlerThread = null;
            }
            this.mStreaming = false;
        }
    }

    @Override // net.majorkernelpanic.streaming.Stream
    public void setDestinationPorts(int i10, int i11) {
        this.mRtpPort = i10;
        this.mRtcpPort = i11;
        this.mOutputStream = null;
    }
}
