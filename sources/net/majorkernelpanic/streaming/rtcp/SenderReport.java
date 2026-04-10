package net.majorkernelpanic.streaming.rtcp;

import android.os.SystemClock;
import com.google.android.exoplayer2.C;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.io.OutputStream;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import org.apache.poi.ss.formula.ptg.RefPtg;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
public class SenderReport {
    public static final int MTU = 1500;
    private static final int PACKET_LENGTH = 28;
    private long delta;
    private long interval;
    private byte[] mBuffer;
    private int mOctetCount;
    private OutputStream mOutputStream;
    private int mPacketCount;
    private int mPort;
    private int mSSRC;
    private byte[] mTcpHeader;
    private int mTransport;
    private long now;
    private long oldnow;
    private DatagramPacket upack;
    private MulticastSocket usock;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SenderReport(int i10) throws IOException {
        this.mOutputStream = null;
        this.mBuffer = new byte[1500];
        this.mPort = -1;
        this.mOctetCount = 0;
        this.mPacketCount = 0;
        this.mSSRC = i10;
    }

    private void send(long j10, long j11) throws IOException {
        long j12 = j10 / 1000000000;
        long j13 = ((j10 - (j12 * 1000000000)) * IjkMediaMeta.AV_CH_WIDE_RIGHT) / 1000000000;
        setLong(j12, 8, 12);
        setLong(j13, 12, 16);
        setLong(j11, 16, 20);
        if (this.mTransport == 0) {
            this.upack.setLength(28);
            this.usock.send(this.upack);
        } else {
            synchronized (this.mOutputStream) {
                try {
                    this.mOutputStream.write(this.mTcpHeader);
                    this.mOutputStream.write(this.mBuffer, 0, 28);
                } catch (Exception unused) {
                }
            }
        }
    }

    private void setLong(long j10, int i10, int i11) {
        while (true) {
            i11--;
            if (i11 < i10) {
                return;
            }
            this.mBuffer[i11] = (byte) (j10 % 256);
            j10 >>= 8;
        }
    }

    public void close() {
        this.usock.close();
    }

    public int getLocalPort() {
        return this.usock.getLocalPort();
    }

    public int getPort() {
        return this.mPort;
    }

    public int getSSRC() {
        return this.mSSRC;
    }

    public void reset() {
        this.mPacketCount = 0;
        this.mOctetCount = 0;
        setLong(0, 20, 24);
        setLong(this.mOctetCount, 24, 28);
        this.oldnow = 0L;
        this.now = 0L;
        this.delta = 0L;
    }

    public void setDestination(InetAddress inetAddress, int i10) {
        this.mTransport = 0;
        this.mPort = i10;
        this.upack.setPort(i10);
        this.upack.setAddress(inetAddress);
    }

    public void setInterval(long j10) {
        this.interval = j10;
    }

    public void setOutputStream(OutputStream outputStream, byte b) {
        this.mTransport = 1;
        this.mOutputStream = outputStream;
        this.mTcpHeader[1] = b;
    }

    public void setSSRC(int i10) {
        this.mSSRC = i10;
        setLong(i10, 4, 8);
        this.mPacketCount = 0;
        this.mOctetCount = 0;
        setLong(0, 20, 24);
        setLong(this.mOctetCount, 24, 28);
    }

    public void update(int i10, long j10) throws IOException {
        int i11 = this.mPacketCount + 1;
        this.mPacketCount = i11;
        this.mOctetCount += i10;
        setLong(i11, 20, 24);
        setLong(this.mOctetCount, 24, 28);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.now = jElapsedRealtime;
        long j11 = this.delta;
        long j12 = this.oldnow;
        long j13 = j11 + (j12 != 0 ? jElapsedRealtime - j12 : 0L);
        this.delta = j13;
        this.oldnow = jElapsedRealtime;
        long j14 = this.interval;
        if (j14 <= 0 || j13 < j14) {
            return;
        }
        send(System.nanoTime(), j10);
        this.delta = 0L;
    }

    public SenderReport() {
        this.mOutputStream = null;
        byte[] bArr = new byte[1500];
        this.mBuffer = bArr;
        this.mPort = -1;
        this.mOctetCount = 0;
        this.mPacketCount = 0;
        this.mTransport = 0;
        this.mTcpHeader = new byte[]{RefPtg.sid, 0, 0, Ascii.FS};
        bArr[0] = (byte) Integer.parseInt("10000000", 2);
        this.mBuffer[1] = -56;
        setLong(6L, 2, 4);
        try {
            this.usock = new MulticastSocket();
            this.upack = new DatagramPacket(this.mBuffer, 1);
            this.interval = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
