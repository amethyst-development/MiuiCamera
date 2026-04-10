package u3;

import A.C0644w3;
import K2.j;
import android.annotation.SuppressLint;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.SystemClock;
import com.android.camera.log.Log;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28700a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Thread f28701c;
    public float d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f28702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f28703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f28704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f28705i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f28706j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f28707k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f28708l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f28709m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public MediaCodec f28710n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final WeakReference<f> f28711o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MediaCodec.BufferInfo f28712p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final a f28713q;

    public interface a {
        void a(e eVar, boolean z4);

        default void d() {
        }
    }

    @SuppressLint({"ThreadUsage"})
    public e(f fVar, a aVar) {
        String strD = d();
        this.f28700a = strD;
        Object obj = new Object();
        this.b = obj;
        this.f28711o = new WeakReference<>(fVar);
        fVar.getClass();
        if (this instanceof g) {
            if (fVar.e != null) {
                throw new IllegalArgumentException("video encoder already added!");
            }
            fVar.e = (g) this;
        } else {
            if (!(this instanceof C3408d)) {
                throw new IllegalArgumentException("unsupported encoder!");
            }
            if (fVar.f28716f != null) {
                throw new IllegalArgumentException("audio encoder already added!");
            }
            fVar.f28716f = (C3408d) this;
        }
        fVar.b = (fVar.e != null ? 1 : 0) + (fVar.f28716f == null ? 0 : 1);
        this.f28713q = aVar;
        synchronized (obj) {
            this.f28712p = new MediaCodec.BufferInfo();
            this.e = false;
            Thread thread = new Thread(this, strD);
            this.f28701c = thread;
            thread.start();
            while (!this.e) {
                try {
                    this.b.wait();
                } catch (InterruptedException e) {
                    Log.e(this.f28700a, "Exception occurred: " + e.getMessage(), e);
                }
            }
        }
    }

    public final void a() {
        int iAddTrack;
        boolean z4;
        boolean z7;
        boolean z10;
        boolean z11;
        f fVar = this.f28711o.get();
        if (fVar == null) {
            Log.w(this.f28700a, "muxer is unexpectedly null", new Object[0]);
            return;
        }
        MediaCodec mediaCodec = this.f28710n;
        if (mediaCodec == null) {
            return;
        }
        try {
            ByteBuffer[] outputBuffers = mediaCodec.getOutputBuffers();
            int i10 = 0;
            while (this.f28704h) {
                if (this.f28702f) {
                    this.f28702f = System.currentTimeMillis() < this.f28703g;
                }
                try {
                    int iDequeueOutputBuffer = this.f28710n.dequeueOutputBuffer(this.f28712p, 50000L);
                    if (iDequeueOutputBuffer == -1) {
                        if (!this.f28707k && (i10 = i10 + 1) > 5) {
                            return;
                        }
                    } else if (iDequeueOutputBuffer == -3) {
                        Log.d(this.f28700a, "INFO_OUTPUT_BUFFERS_CHANGED", new Object[0]);
                        outputBuffers = this.f28710n.getOutputBuffers();
                    } else if (iDequeueOutputBuffer == -2) {
                        Log.d(this.f28700a, "INFO_OUTPUT_FORMAT_CHANGED", new Object[0]);
                        if (this.f28708l) {
                            throw new RuntimeException("format changed twice");
                        }
                        MediaFormat outputFormat = this.f28710n.getOutputFormat();
                        synchronized (fVar) {
                            if (fVar.d) {
                                throw new IllegalStateException("muxer already started");
                            }
                            iAddTrack = fVar.f28714a.addTrack(outputFormat);
                            Log.v("MediaMuxerWrapper", "addTrack: trackNum=" + fVar.b + " trackIndex=" + iAddTrack + " format=" + outputFormat);
                        }
                        this.f28709m = iAddTrack;
                        synchronized (this.b) {
                            z4 = this.f28706j;
                        }
                        if (z4) {
                            continue;
                        } else {
                            this.f28708l = true;
                            synchronized (fVar) {
                                try {
                                    Log.d("MediaMuxerWrapper", "start: startedCount=" + fVar.f28715c, new Object[0]);
                                    int i11 = fVar.f28715c + 1;
                                    fVar.f28715c = i11;
                                    int i12 = fVar.b;
                                    if (i12 > 0 && i11 == i12) {
                                        fVar.f28714a.start();
                                        fVar.d = true;
                                        fVar.notifyAll();
                                        Log.d("MediaMuxerWrapper", "MediaMuxer started", new Object[0]);
                                    }
                                    z7 = fVar.d;
                                } finally {
                                }
                            }
                            if (z7) {
                                continue;
                            } else {
                                synchronized (fVar) {
                                    do {
                                        try {
                                            synchronized (fVar) {
                                                z10 = fVar.d;
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    } while (!this.f28706j);
                                    return;
                                }
                                if (!z10) {
                                    try {
                                        fVar.wait(100L);
                                    } catch (InterruptedException unused) {
                                        return;
                                    }
                                }
                            }
                        }
                    } else if (iDequeueOutputBuffer < 0) {
                        Log.w(this.f28700a, C0644w3.i("drain: unexpected status: ", iDequeueOutputBuffer), new Object[0]);
                    } else {
                        ByteBuffer byteBuffer = outputBuffers[iDequeueOutputBuffer];
                        if (byteBuffer == null) {
                            throw new RuntimeException(j.g(iDequeueOutputBuffer, "encoderOutputBuffer ", " was null"));
                        }
                        if ((this.f28712p.flags & 2) != 0) {
                            Log.d(this.f28700a, "drain: BUFFER_FLAG_CODEC_CONFIG", new Object[0]);
                            this.f28712p.size = 0;
                        }
                        if (this.f28712p.size != 0) {
                            if (this.f28708l) {
                                synchronized (this.b) {
                                    z11 = this.f28706j;
                                }
                                if (!z11 && !this.f28702f) {
                                    MediaCodec.BufferInfo bufferInfo = this.f28712p;
                                    bufferInfo.presentationTimeUs = (long) (bufferInfo.presentationTimeUs * ((double) this.d));
                                    int i13 = this.f28709m;
                                    synchronized (fVar) {
                                        if (fVar.f28715c > 0) {
                                            Log.v("MediaMuxerWrapper", " trackIndex = " + i13 + "  presentationTimeUs = " + bufferInfo.presentationTimeUs + " size = " + bufferInfo.size);
                                            fVar.f28714a.writeSampleData(i13, byteBuffer, bufferInfo);
                                        }
                                    }
                                }
                            }
                            i10 = 0;
                        }
                        this.f28710n.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        if ((this.f28712p.flags & 4) != 0) {
                            this.f28704h = false;
                            return;
                        }
                    }
                } catch (IllegalStateException e) {
                    Log.e(this.f28700a, "dequeueOutputBuffer() failed:" + e.getMessage(), new Object[0]);
                    return;
                }
            }
        } catch (IllegalStateException e2) {
            Log.e(this.f28700a, "getOutputBuffers() failed", e2);
        }
    }

    public final synchronized void b(ByteBuffer byteBuffer, int i10, long j10) {
        MediaCodec mediaCodec;
        try {
            if (this.f28704h && (mediaCodec = this.f28710n) != null) {
                ByteBuffer[] inputBuffers = mediaCodec.getInputBuffers();
                while (true) {
                    if (!this.f28704h) {
                        break;
                    }
                    int iDequeueInputBuffer = this.f28710n.dequeueInputBuffer(50000L);
                    if (iDequeueInputBuffer >= 0) {
                        ByteBuffer byteBuffer2 = inputBuffers[iDequeueInputBuffer];
                        byteBuffer2.clear();
                        if (byteBuffer != null) {
                            byteBuffer2.put(byteBuffer);
                        }
                        if (i10 <= 0) {
                            this.f28707k = true;
                            Log.d(this.f28700a, "send BUFFER_FLAG_END_OF_STREAM", new Object[0]);
                            this.f28710n.queueInputBuffer(iDequeueInputBuffer, 0, 0, j10, 4);
                        } else {
                            this.f28710n.queueInputBuffer(iDequeueInputBuffer, 0, i10, j10, 0);
                        }
                    }
                }
            }
        } finally {
        }
    }

    public final boolean c() {
        synchronized (this.b) {
            try {
                if (this.f28704h && !this.f28706j) {
                    this.f28705i++;
                    this.b.notifyAll();
                    return true;
                }
                Log.w(this.f28700a, "frameAvailableSoon: requestStop=" + this.f28706j, new Object[0]);
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract String d();

    public final void e() {
        if (this.f28701c != null) {
            try {
                if (!this.f28706j) {
                    this.f28701c.join(4000L);
                }
                this.f28701c = null;
            } catch (InterruptedException e) {
                Log.e(this.f28700a, "join interrupted", e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void f() {
        boolean zC;
        MediaCodec mediaCodec = this.f28710n;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
                this.f28710n.release();
                this.f28710n = null;
            } catch (Exception e) {
                Log.e(this.f28700a, "failed releasing MediaCodec", e);
            }
        }
        if (this.f28708l) {
            WeakReference<f> weakReference = this.f28711o;
            f fVar = weakReference != null ? weakReference.get() : null;
            if (fVar != null) {
                try {
                    zC = fVar.c();
                } catch (Exception e2) {
                    Log.e(this.f28700a, "failed stopping muxer", e2);
                    if (this.f28713q != null) {
                        this.f28713q.d();
                    }
                    zC = true;
                }
            }
        } else {
            zC = false;
        }
        this.f28704h = false;
        a aVar = this.f28713q;
        if (aVar != null) {
            aVar.a(this, zC);
        }
        this.f28712p = null;
    }

    public void g() {
        Log.d(this.f28700a, "signalEndOfInputStream", new Object[0]);
        b(null, 0, SystemClock.uptimeMillis() * 1000);
    }

    public boolean h(long j10, boolean z4) {
        Log.d(this.f28700a, "startRecording", new Object[0]);
        synchronized (this.b) {
            this.f28703g = System.currentTimeMillis() + j10;
            this.f28702f = true;
            this.f28704h = true;
            this.f28706j = false;
            this.b.notifyAll();
        }
        return true;
    }

    public void i() {
        Log.d(this.f28700a, "stopRecording", new Object[0]);
        synchronized (this.b) {
            try {
                if (this.f28704h && !this.f28706j) {
                    this.f28702f = false;
                    this.f28706j = true;
                    this.b.notifyAll();
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z4;
        boolean z7;
        synchronized (this.b) {
            this.f28706j = false;
            this.f28705i = 0;
            this.e = true;
            this.b.notify();
        }
        while (true) {
            synchronized (this.b) {
                try {
                    z4 = this.f28706j;
                    int i10 = this.f28705i;
                    z7 = i10 > 0;
                    if (z7) {
                        this.f28705i = i10 - 1;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (z4) {
                break;
            }
            if (z7) {
                a();
            } else {
                synchronized (this.b) {
                    if (!this.f28706j) {
                        try {
                            this.b.wait();
                        } catch (InterruptedException e) {
                            Log.e(this.f28700a, "Exception occurred: " + e.getMessage(), new Object[0]);
                            Log.d(this.f28700a, "encoder thread exiting", new Object[0]);
                            synchronized (this.b) {
                            }
                        }
                    }
                }
            }
            Log.d(this.f28700a, "encoder thread exiting", new Object[0]);
            synchronized (this.b) {
                this.f28706j = true;
                this.f28704h = false;
            }
            Log.d(this.f28700a, "encoder thread exiting X", new Object[0]);
            return;
        }
        a();
        g();
        a();
        f();
        Log.d(this.f28700a, "encoder thread exiting", new Object[0]);
        synchronized (this.b) {
        }
    }
}
