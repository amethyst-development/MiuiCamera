package net.majorkernelpanic.streaming.rtp;

import A.C0542c0;
import A.C0589l2;
import A3.H2;
import V1.A;
import com.android.camera.log.Log;
import com.xiaomi.onetrack.util.ab;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import net.majorkernelpanic.streaming.io.ArrayByteBufferPool;
import net.majorkernelpanic.streaming.io.ByteBufferPool;
import okhttp3.internal.connection.RealConnection;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractPacketizer {
    protected static final int MAXPACKETSIZE = 1272;
    private static final String TAG = "AbstractPacketizer";
    protected static final int rtphl = 24;
    protected byte[] buffer;
    protected final ByteBufferPool mByteBufferPool;
    protected final LinkedBlockingQueue<ByteBuffer> mByteBufferQueue;
    private boolean mStarted = false;
    protected RtpSocket socket;
    protected long ts;

    public AbstractPacketizer(ByteBufferPool byteBufferPool) {
        this.socket = null;
        this.ts = 0L;
        if (byteBufferPool == null) {
            this.mByteBufferPool = createByteBufferPool();
        } else {
            this.mByteBufferPool = byteBufferPool;
        }
        this.mByteBufferQueue = new LinkedBlockingQueue<>();
        int iNextInt = new Random().nextInt();
        this.ts = new Random().nextInt();
        RtpSocket rtpSocket = new RtpSocket();
        this.socket = rtpSocket;
        rtpSocket.setSSRC(iNextInt);
    }

    public static int fill(ByteBuffer byteBuffer, byte[] bArr, int i10, int i11) {
        int length = bArr.length;
        int i12 = i10 + i11;
        if ((i10 | i11 | i12 | (length - i12)) < 0) {
            throw new IndexOutOfBoundsException(C0542c0.k(C0589l2.b(i10, i11, "offset = ", ", len = ", " out of bounds (size = "), ")", length));
        }
        int iMin = Math.min(byteBuffer.remaining(), i11);
        byteBuffer.get(bArr, i10, iMin);
        return iMin;
    }

    public static String printBuffer(byte[] bArr, int i10, int i11) {
        String strB = "";
        while (i10 < i11) {
            strB = A.b(bArr[i10] & 255, H2.i(strB, ab.b));
            i10++;
        }
        return strB;
    }

    public ByteBufferPool createByteBufferPool() {
        return new ArrayByteBufferPool(0, 2048, 65536, 8, 2097152L, 2097152L);
    }

    public ByteBuffer dequeueBuffer(int i10, boolean z4) {
        if (this.mStarted) {
            return this.mByteBufferPool.acquire(i10, z4);
        }
        return null;
    }

    public RtpSocket getRtpSocket() {
        return this.socket;
    }

    public int getSSRC() {
        return this.socket.getSSRC();
    }

    public void queueBuffer(ByteBuffer byteBuffer) throws InterruptedIOException {
        if (this.mStarted) {
            try {
                this.mByteBufferQueue.put(byteBuffer);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                InterruptedIOException interruptedIOException = new InterruptedIOException(e.getMessage());
                interruptedIOException.initCause(e);
                throw interruptedIOException;
            }
        }
    }

    public void setDestination(InetAddress inetAddress, int i10, int i11) {
        this.socket.setDestination(inetAddress, i10, i11);
    }

    public void setHdrExtData(byte[] bArr) {
        this.socket.setHdrExtData(bArr);
    }

    public void setSSRC(int i10) {
        this.socket.setSSRC(i10);
    }

    public void setTimeToLive(int i10) throws IOException {
        this.socket.setTimeToLive(i10);
    }

    public void start() {
        this.mStarted = true;
    }

    public void stop() {
        this.mStarted = false;
        Log.d(TAG, "Statistics of ByteBufferPool in " + this + ":", new Object[0]);
        this.mByteBufferPool.statistics();
        this.mByteBufferPool.clear();
        this.mByteBufferQueue.clear();
    }

    public static class Statistics {
        public static final String TAG = "Statistics";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f26804c;
        private int count;
        private long duration;
        private long elapsed;
        private boolean initoffset;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private float f26805m;
        private long period;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private float f26806q;
        private long start;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Statistics() {
            this.count = 700;
            this.f26804c = 0;
            this.f26805m = 0.0f;
            this.f26806q = 0.0f;
            this.elapsed = 0L;
            this.start = 0L;
            this.duration = 0L;
            this.period = RealConnection.IDLE_CONNECTION_HEALTHY_NS;
            this.initoffset = false;
        }

        public long average() {
            long j10 = (long) this.f26805m;
            this.duration += j10;
            return j10;
        }

        public void push(long j10) {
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
                j10 += (jNanoTime - this.start) - this.duration;
            }
            int i10 = this.f26804c;
            if (i10 < 5) {
                this.f26804c = i10 + 1;
                this.f26805m = j10;
                return;
            }
            float f10 = this.f26805m;
            float f11 = this.f26806q;
            this.f26805m = ((f10 * f11) + j10) / (f11 + 1.0f);
            if (f11 < this.count) {
                this.f26806q = f11 + 1.0f;
            }
        }

        public void reset() {
            this.initoffset = false;
            this.f26806q = 0.0f;
            this.f26805m = 0.0f;
            this.f26804c = 0;
            this.elapsed = 0L;
            this.start = 0L;
            this.duration = 0L;
        }

        public Statistics(int i10, int i11) {
            this.f26804c = 0;
            this.f26805m = 0.0f;
            this.f26806q = 0.0f;
            this.elapsed = 0L;
            this.start = 0L;
            this.duration = 0L;
            this.initoffset = false;
            this.count = i10;
            this.period = i11;
        }
    }
}
