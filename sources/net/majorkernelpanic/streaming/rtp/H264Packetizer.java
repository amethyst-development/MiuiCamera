package net.majorkernelpanic.streaming.rtp;

import android.annotation.SuppressLint;
import com.android.camera.log.Log;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.nio.ByteBuffer;
import net.majorkernelpanic.streaming.io.ByteBufferPool;
import net.majorkernelpanic.streaming.rtp.AbstractPacketizer;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ThreadUsage"})
public class H264Packetizer extends AbstractPacketizer implements Runnable {
    public static final String TAG = "H264Packetizer";
    private int count;
    private long delay;
    private byte[] header;
    private long oldtime;
    private byte[] pps;
    private byte[] sps;
    private byte[] stapa;
    private final AbstractPacketizer.Statistics stats;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Thread f26807t;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public H264Packetizer() {
        this(null);
    }

    private void send(ByteBuffer byteBuffer) throws InterruptedException, IOException {
        long j10 = byteBuffer.getLong();
        boolean z4 = (byteBuffer.getInt() & 1) != 0;
        if (AbstractPacketizer.fill(byteBuffer, this.header, 0, 5) == 5) {
            byte[] bArr = this.header;
            if (bArr[0] == 0 && bArr[1] == 0 && bArr[2] == 0 && bArr[3] == 1) {
                int iRemaining = byteBuffer.remaining();
                int i10 = iRemaining + 1;
                this.ts = j10 * 1000;
                if (((this.header[4] & 31) == 5 || z4) && this.sps != null && this.pps != null) {
                    this.buffer = this.socket.requestBuffer();
                    this.socket.markNextPacket();
                    this.socket.updateTimestamp(this.ts);
                    byte[] bArr2 = this.stapa;
                    System.arraycopy(bArr2, 0, this.buffer, 24, bArr2.length);
                    this.socket.commitBuffer(this.stapa.length + 24);
                }
                if (i10 <= 1248) {
                    byte[] bArrRequestBuffer = this.socket.requestBuffer();
                    this.buffer = bArrRequestBuffer;
                    bArrRequestBuffer[24] = this.header[4];
                    AbstractPacketizer.fill(byteBuffer, bArrRequestBuffer, 25, iRemaining);
                    this.socket.updateTimestamp(this.ts);
                    this.socket.markNextPacket();
                    this.socket.commitBuffer(iRemaining + 25);
                    return;
                }
                byte[] bArr3 = this.header;
                byte b = bArr3[4];
                byte b4 = (byte) (b & 31);
                bArr3[1] = b4;
                bArr3[1] = (byte) (b4 + UnsignedBytes.MAX_POWER_OF_TWO);
                byte b10 = (byte) (b & 96);
                bArr3[0] = b10;
                bArr3[0] = (byte) (b10 + Ascii.FS);
                int i11 = 1;
                while (i11 < i10) {
                    byte[] bArrRequestBuffer2 = this.socket.requestBuffer();
                    this.buffer = bArrRequestBuffer2;
                    byte[] bArr4 = this.header;
                    bArrRequestBuffer2[24] = bArr4[0];
                    bArrRequestBuffer2[25] = bArr4[1];
                    this.socket.updateTimestamp(this.ts);
                    int iFill = AbstractPacketizer.fill(byteBuffer, this.buffer, 26, 1246);
                    i11 += iFill;
                    if (i11 >= i10) {
                        byte[] bArr5 = this.buffer;
                        bArr5[25] = (byte) (bArr5[25] + 64);
                        this.socket.markNextPacket();
                    }
                    this.socket.commitBuffer(iFill + 26);
                    byte[] bArr6 = this.header;
                    bArr6[1] = (byte) (bArr6[1] & Ascii.DEL);
                }
                return;
            }
        }
        Log.e(TAG, "NAL units are not preceded by 0x00000001", new Object[0]);
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.d(TAG, "H264 packetizer started !", new Object[0]);
        this.stats.reset();
        this.count = 0;
        this.socket.setCacheSize(0L);
        while (!Thread.interrupted()) {
            try {
                this.oldtime = System.nanoTime();
                ByteBuffer byteBufferTake = this.mByteBufferQueue.take();
                if (byteBufferTake == null) {
                    Log.v(TAG, "No buffer available...");
                } else {
                    send(byteBufferTake);
                    this.mByteBufferPool.release(byteBufferTake);
                    this.stats.push(System.nanoTime() - this.oldtime);
                    this.delay = this.stats.average();
                }
            } catch (IOException e) {
                Log.d(TAG, "H264 packetizer exception", e);
            } catch (InterruptedException e2) {
                Log.d(TAG, "H264 packetizer exception", e2);
                Thread.currentThread().interrupt();
            }
        }
        Log.d(TAG, "H264 packetizer stopped !", new Object[0]);
    }

    public void setStreamParameters(byte[] bArr, byte[] bArr2) {
        this.pps = bArr;
        this.sps = bArr2;
        if (bArr == null || bArr2 == null) {
            return;
        }
        byte[] bArr3 = new byte[bArr2.length + bArr.length + 5];
        this.stapa = bArr3;
        bArr3[0] = 24;
        bArr3[1] = (byte) (bArr2.length >> 8);
        bArr3[2] = (byte) (bArr2.length & 255);
        bArr3[bArr2.length + 3] = (byte) (bArr.length >> 8);
        bArr3[bArr2.length + 4] = (byte) (bArr.length & 255);
        System.arraycopy(bArr2, 0, bArr3, 3, bArr2.length);
        System.arraycopy(bArr, 0, this.stapa, bArr2.length + 5, bArr.length);
    }

    @Override // net.majorkernelpanic.streaming.rtp.AbstractPacketizer
    public void start() {
        super.start();
        if (this.f26807t == null) {
            Thread thread = new Thread(this);
            this.f26807t = thread;
            thread.start();
        }
    }

    @Override // net.majorkernelpanic.streaming.rtp.AbstractPacketizer
    public void stop() {
        super.stop();
        Thread thread = this.f26807t;
        if (thread != null) {
            thread.interrupt();
            try {
                this.f26807t.join();
            } catch (InterruptedException unused) {
            }
            this.f26807t = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public H264Packetizer(ByteBufferPool byteBufferPool) {
        super(byteBufferPool);
        this.f26807t = null;
        this.delay = 0L;
        this.oldtime = 0L;
        this.stats = new AbstractPacketizer.Statistics();
        this.sps = null;
        this.pps = null;
        this.stapa = null;
        this.header = new byte[5];
        this.count = 0;
        this.socket.setClockFrequency(90000L);
    }
}
