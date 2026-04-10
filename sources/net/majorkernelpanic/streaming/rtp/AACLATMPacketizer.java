package net.majorkernelpanic.streaming.rtp;

import android.annotation.SuppressLint;
import com.android.camera.log.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import net.majorkernelpanic.streaming.io.ByteBufferPool;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ThreadUsage"})
public class AACLATMPacketizer extends AbstractPacketizer implements Runnable {
    private static final String TAG = "AACLATMPacketizer";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Thread f26803t;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AACLATMPacketizer() {
        this(null);
    }

    private void send(ByteBuffer byteBuffer) throws InterruptedException, IOException {
        long j10 = byteBuffer.getLong();
        byteBuffer.getInt();
        int i10 = 1;
        int iRemaining = byteBuffer.remaining() + 1;
        while (i10 < iRemaining) {
            byte[] bArrRequestBuffer = this.socket.requestBuffer();
            this.buffer = bArrRequestBuffer;
            int iFill = AbstractPacketizer.fill(byteBuffer, bArrRequestBuffer, 28, 1244);
            i10 += iFill;
            long j11 = this.ts;
            long j12 = 1000 * j10;
            this.ts = j12;
            if (j11 > j12) {
                this.socket.commitBuffer();
            } else {
                this.socket.markNextPacket();
                this.socket.updateTimestamp(this.ts);
                byte[] bArr = this.buffer;
                bArr[24] = 0;
                bArr[25] = 16;
                bArr[26] = (byte) (iFill >> 5);
                byte b = (byte) (iFill << 3);
                bArr[27] = b;
                bArr[27] = (byte) (b & 248);
                this.socket.commitBuffer(iFill + 28);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.d(TAG, "AAC LATM packetizer started !", new Object[0]);
        while (!Thread.interrupted()) {
            try {
                ByteBuffer byteBufferTake = this.mByteBufferQueue.take();
                if (byteBufferTake == null) {
                    Log.v(TAG, "No buffer available...");
                } else {
                    send(byteBufferTake);
                    this.mByteBufferPool.release(byteBufferTake);
                }
            } catch (IOException | ArrayIndexOutOfBoundsException e) {
                Log.d(TAG, "AAC LATM packetizer exception", e);
            } catch (InterruptedException e2) {
                Log.d(TAG, "AAC LATM packetizer exception", e2);
                Thread.currentThread().interrupt();
            }
        }
        Log.d(TAG, "AAC LATM packetizer stopped!", new Object[0]);
    }

    public void setSamplingRate(int i10) {
        this.socket.setClockFrequency(i10);
    }

    @Override // net.majorkernelpanic.streaming.rtp.AbstractPacketizer
    public void start() {
        super.start();
        if (this.f26803t == null) {
            Thread thread = new Thread(this);
            this.f26803t = thread;
            thread.start();
        }
    }

    @Override // net.majorkernelpanic.streaming.rtp.AbstractPacketizer
    public void stop() {
        super.stop();
        Thread thread = this.f26803t;
        if (thread != null) {
            thread.interrupt();
            try {
                this.f26803t.join();
            } catch (InterruptedException unused) {
            }
            this.f26803t = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public AACLATMPacketizer(ByteBufferPool byteBufferPool) {
        super(byteBufferPool);
        this.socket.setCacheSize(0L);
    }
}
