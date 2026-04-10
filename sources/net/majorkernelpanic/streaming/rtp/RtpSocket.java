package net.majorkernelpanic.streaming.rtp;

import A.S;
import android.annotation.SuppressLint;
import android.os.SystemClock;
import androidx.work.WorkRequest;
import com.android.camera.log.Log;
import com.android.camera.module.LongExposureModule;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.io.OutputStream;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.util.Arrays;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import net.majorkernelpanic.streaming.rtcp.SenderReport;
import org.apache.poi.ss.formula.ptg.RefPtg;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ThreadUsage"})
public class RtpSocket implements Runnable {
    public static final int MTU = 1300;
    public static final int RTP_HDR_EXT_DATA_LENGTH = 8;
    public static final int RTP_HDR_EXT_DATA_OFFSET = 17;
    public static final int RTP_HEADER_LENGTH = 24;
    public static final String TAG = "RtpSocket";
    public static final int TRANSPORT_TCP = 1;
    public static final int TRANSPORT_UDP = 0;
    private Semaphore mBufferCommitted;
    private int mBufferIn;
    private int mBufferOut;
    private Semaphore mBufferRequested;
    private byte[] mHdrExtData;
    private final MulticastSocket mSocket;
    private int mSsrc;
    private Thread mThread;
    private long[] mTimestamps;
    private long mClock = 0;
    private long mOldTimestamp = 0;
    private int mSeq = 0;
    private int mPort = -1;
    private int mCount = 0;
    protected OutputStream mOutputStream = null;
    private final Object mHdrExtDataLock = new Object();
    private long mCacheSize = 0;
    private final int mBufferCount = LongExposureModule.NEXT_UPDATE_DELAY;
    private final byte[][] mBuffers = new byte[LongExposureModule.NEXT_UPDATE_DELAY][];
    private final DatagramPacket[] mPackets = new DatagramPacket[LongExposureModule.NEXT_UPDATE_DELAY];
    private final SenderReport mReport = new SenderReport();
    private final AverageBitrate mAverageBitrate = new AverageBitrate();
    private int mTransport = 0;
    private final byte[] mTcpHeader = {RefPtg.sid, 0, 0, 0};

    public static class Statistics {
        public static final String TAG = "Statistics";
        private int count;
        private long period;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f26808c = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private float f26809m = 0.0f;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private float f26810q = 0.0f;
        private long elapsed = 0;
        private long start = 0;
        private long duration = 0;
        private boolean initoffset = false;

        public Statistics(int i10, long j10) {
            this.count = i10;
            this.period = j10 * 1000000;
        }

        public long average() {
            long j10 = ((long) this.f26809m) - 2000000;
            if (j10 > 0) {
                return j10;
            }
            return 0L;
        }

        public void push(long j10) {
            this.duration += j10;
            long j11 = this.elapsed + j10;
            this.elapsed = j11;
            if (j11 > this.period) {
                this.elapsed = 0L;
                long jNanoTime = System.nanoTime();
                if (!this.initoffset || jNanoTime - this.start < 0) {
                    this.start = jNanoTime;
                    this.duration = 0L;
                    this.initoffset = true;
                }
                j10 -= (jNanoTime - this.start) - this.duration;
            }
            int i10 = this.f26808c;
            if (i10 < 40) {
                this.f26808c = i10 + 1;
                this.f26809m = j10;
                return;
            }
            float f10 = this.f26809m;
            float f11 = this.f26810q;
            this.f26809m = ((f10 * f11) + j10) / (f11 + 1.0f);
            if (f11 < this.count) {
                this.f26810q = f11 + 1.0f;
            }
        }
    }

    public RtpSocket() {
        resetFifo();
        for (int i10 = 0; i10 < this.mBufferCount; i10++) {
            this.mBuffers[i10] = new byte[MTU];
            this.mPackets[i10] = new DatagramPacket(this.mBuffers[i10], 1);
            this.mBuffers[i10][0] = (byte) Integer.parseInt("10010000", 2);
            byte[] bArr = this.mBuffers[i10];
            bArr[1] = 96;
            bArr[12] = -66;
            bArr[13] = -34;
            bArr[14] = 0;
            bArr[15] = 2;
            bArr[16] = 22;
        }
        try {
            this.mSocket = new MulticastSocket();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    private void resetFifo() {
        this.mCount = 0;
        this.mBufferIn = 0;
        this.mBufferOut = 0;
        this.mTimestamps = new long[this.mBufferCount];
        this.mBufferRequested = new Semaphore(this.mBufferCount);
        this.mBufferCommitted = new Semaphore(0);
        this.mReport.reset();
        this.mAverageBitrate.reset();
    }

    private void sendTCP() {
        synchronized (this.mOutputStream) {
            int length = this.mPackets[this.mBufferOut].getLength();
            Log.d(TAG, "sent " + length, new Object[0]);
            byte[] bArr = this.mTcpHeader;
            bArr[2] = (byte) (length >> 8);
            bArr[3] = (byte) (length & 255);
            try {
                this.mOutputStream.write(bArr);
                this.mOutputStream.write(this.mBuffers[this.mBufferOut], 0, length);
            } catch (Exception unused) {
            }
        }
    }

    private void setLong(byte[] bArr, long j10, int i10, int i11) {
        while (true) {
            i11--;
            if (i11 < i10) {
                return;
            }
            bArr[i11] = (byte) (j10 % 256);
            j10 >>= 8;
        }
    }

    private void updateHdrExtData() {
        synchronized (this.mHdrExtDataLock) {
            try {
                byte[] bArr = this.mHdrExtData;
                if (bArr == null) {
                    return;
                }
                if (bArr.length > 7) {
                    Log.d(TAG, "updateHeaderExtension: hdr ext data length must <= 7 bytes", new Object[0]);
                    return;
                }
                Log.d(TAG, "updateHeaderExtension:" + this.mHdrExtData.length, new Object[0]);
                byte[] bArr2 = this.mHdrExtData;
                System.arraycopy(bArr2, 0, this.mBuffers[this.mBufferIn], 17, bArr2.length);
                this.mHdrExtData = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void updateSequence() {
        byte[] bArr = this.mBuffers[this.mBufferIn];
        int i10 = this.mSeq + 1;
        this.mSeq = i10;
        setLong(bArr, i10, 2, 4);
    }

    public void close() {
        this.mSocket.close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void commitBuffer() throws IOException {
        if (this.mThread == null) {
            Thread thread = new Thread(this);
            this.mThread = thread;
            thread.start();
        }
        int i10 = this.mBufferIn + 1;
        this.mBufferIn = i10;
        if (i10 >= this.mBufferCount) {
            this.mBufferIn = 0;
        }
        this.mBufferCommitted.release();
    }

    public long getBitrate() {
        return this.mAverageBitrate.average();
    }

    public int[] getLocalPorts() {
        return new int[]{this.mSocket.getLocalPort(), this.mReport.getLocalPort()};
    }

    public int getPort() {
        return this.mPort;
    }

    public int getSSRC() {
        return this.mSsrc;
    }

    public void markNextPacket() {
        byte[] bArr = this.mBuffers[this.mBufferIn];
        bArr[1] = (byte) (bArr[1] | UnsignedBytes.MAX_POWER_OF_TWO);
    }

    public byte[] requestBuffer() throws InterruptedException {
        this.mBufferRequested.acquire();
        byte[] bArr = this.mBuffers[this.mBufferIn];
        bArr[1] = (byte) (bArr[1] & Ascii.DEL);
        return bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        Statistics statistics = new Statistics(50, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        try {
            Thread.sleep(this.mCacheSize);
            long j10 = 0;
            while (this.mBufferCommitted.tryAcquire(4L, TimeUnit.SECONDS)) {
                long j11 = this.mOldTimestamp;
                if (j11 != 0) {
                    long j12 = this.mTimestamps[this.mBufferOut];
                    if (j12 - j11 > 0) {
                        statistics.push(j12 - j11);
                        long jAverage = statistics.average() / 1000000;
                        if (this.mCacheSize > 0) {
                            Thread.sleep(jAverage);
                        }
                    } else if (j12 - j11 < 0) {
                        Log.e(TAG, "TS: " + this.mTimestamps[this.mBufferOut] + " OLD: " + this.mOldTimestamp, new Object[0]);
                    }
                    j10 += this.mTimestamps[this.mBufferOut] - this.mOldTimestamp;
                    if (j10 > 500000000 || j10 < 0) {
                        j10 = 0;
                    }
                }
                this.mReport.update(this.mPackets[this.mBufferOut].getLength(), ((this.mTimestamps[this.mBufferOut] / 100) * (this.mClock / 1000)) / WorkRequest.MIN_BACKOFF_MILLIS);
                long[] jArr = this.mTimestamps;
                int i10 = this.mBufferOut;
                this.mOldTimestamp = jArr[i10];
                int i11 = this.mCount;
                this.mCount = i11 + 1;
                if (i11 > 30) {
                    if (this.mTransport == 0) {
                        this.mSocket.send(this.mPackets[i10]);
                    } else {
                        sendTCP();
                    }
                    Arrays.fill(this.mBuffers[this.mBufferOut], 17, 24, (byte) 0);
                }
                int i12 = this.mBufferOut + 1;
                this.mBufferOut = i12;
                if (i12 >= this.mBufferCount) {
                    this.mBufferOut = 0;
                }
                this.mBufferRequested.release();
            }
        } catch (Exception e) {
            Log.w(TAG, S.h(e, new StringBuilder("socket run: ")), new Object[0]);
        }
        this.mThread = null;
        resetFifo();
    }

    public void setCacheSize(long j10) {
        this.mCacheSize = j10;
    }

    public void setClockFrequency(long j10) {
        this.mClock = j10;
    }

    public void setDestination(InetAddress inetAddress, int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return;
        }
        this.mTransport = 0;
        this.mPort = i10;
        for (int i12 = 0; i12 < this.mBufferCount; i12++) {
            this.mPackets[i12].setPort(i10);
            this.mPackets[i12].setAddress(inetAddress);
        }
        this.mReport.setDestination(inetAddress, i11);
    }

    public void setHdrExtData(byte[] bArr) {
        synchronized (this.mHdrExtDataLock) {
            this.mHdrExtData = bArr;
        }
    }

    public void setOutputStream(OutputStream outputStream, byte b) {
        if (outputStream != null) {
            this.mTransport = 1;
            this.mOutputStream = outputStream;
            this.mTcpHeader[1] = b;
            this.mReport.setOutputStream(outputStream, (byte) (b + 1));
        }
    }

    public void setSSRC(int i10) {
        this.mSsrc = i10;
        for (int i11 = 0; i11 < this.mBufferCount; i11++) {
            setLong(this.mBuffers[i11], i10, 8, 12);
        }
        this.mReport.setSSRC(this.mSsrc);
    }

    public void setTimeToLive(int i10) throws IOException {
        this.mSocket.setTimeToLive(i10);
    }

    public void updateTimestamp(long j10) {
        long[] jArr = this.mTimestamps;
        int i10 = this.mBufferIn;
        jArr[i10] = j10;
        setLong(this.mBuffers[i10], ((this.mClock / 1000) * (j10 / 100)) / WorkRequest.MIN_BACKOFF_MILLIS, 4, 8);
    }

    public static class AverageBitrate {
        private static final long RESOLUTION = 200;
        private int mCount;
        private long mDelta;
        private long[] mElapsed;
        private int mIndex;
        private long mNow;
        private long mOldNow;
        private final int mSize;
        private long[] mSum;
        private int mTotal;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public AverageBitrate() {
            this.mSize = 25;
            reset();
        }

        public int average() {
            long j10 = 0;
            long j11 = 0;
            for (int i10 = 0; i10 < this.mSize; i10++) {
                j11 += this.mSum[i10];
                j10 += this.mElapsed[i10];
            }
            return (int) (j10 > 0 ? (j11 * RtspMediaSource.DEFAULT_TIMEOUT_MS) / j10 : 0L);
        }

        public void push(int i10) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.mNow = jElapsedRealtime;
            int i11 = this.mCount;
            if (i11 > 0) {
                long j10 = (jElapsedRealtime - this.mOldNow) + this.mDelta;
                this.mDelta = j10;
                int i12 = this.mTotal + i10;
                this.mTotal = i12;
                if (j10 > RESOLUTION) {
                    long[] jArr = this.mSum;
                    int i13 = this.mIndex;
                    jArr[i13] = i12;
                    this.mTotal = 0;
                    this.mElapsed[i13] = j10;
                    this.mDelta = 0L;
                    int i14 = i13 + 1;
                    this.mIndex = i14;
                    if (i14 >= this.mSize) {
                        this.mIndex = 0;
                    }
                }
            }
            this.mOldNow = jElapsedRealtime;
            this.mCount = i11 + 1;
        }

        public void reset() {
            int i10 = this.mSize;
            this.mSum = new long[i10];
            this.mElapsed = new long[i10];
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.mNow = jElapsedRealtime;
            this.mOldNow = jElapsedRealtime;
            this.mCount = 0;
            this.mDelta = 0L;
            this.mTotal = 0;
            this.mIndex = 0;
        }

        public AverageBitrate(int i10) {
            this.mSize = i10 / 200;
            reset();
        }
    }

    public void commitBuffer(int i10) throws IOException {
        updateSequence();
        updateHdrExtData();
        this.mPackets[this.mBufferIn].setLength(i10);
        this.mAverageBitrate.push(i10);
        int i11 = this.mBufferIn + 1;
        this.mBufferIn = i11;
        if (i11 >= this.mBufferCount) {
            this.mBufferIn = 0;
        }
        this.mBufferCommitted.release();
        if (this.mThread == null) {
            Thread thread = new Thread(this);
            this.mThread = thread;
            thread.start();
        }
    }
}
