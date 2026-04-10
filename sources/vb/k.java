package vb;

import A.C0644w3;
import A.W;
import V1.A;
import android.annotation.SuppressLint;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.util.Pair;
import android.view.Surface;
import com.android.camera.log.Log;
import com.android.camera.module.video.B;
import com.android.camera.module.video.x;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.IntFunction;
import p4.C3134a;
import ta.RunnableC3375c;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import wb.C3598a;
import xb.C3631b;
import yb.C3713a;
import yb.C3718f;
import yb.i;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends AbstractC3502a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public MediaMuxer f29264A;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Surface f29266C;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public long f29273J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public long f29274K;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Thread f29282T;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public i f29286X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public HandlerThread f29287Y;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MediaMuxer f29291h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public yb.h f29294k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C3713a f29295l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public yb.i f29296m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MediaFormat f29299p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public MediaFormat f29300q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public j f29304u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public h f29305v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Nf.j f29306w;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f29289f = "CED_BaseMediaCodecRecorder@" + hashCode();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f29292i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f29293j = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f29297n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f29298o = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f29301r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f29302s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile boolean f29303t = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f29307x = "";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public FileDescriptor f29308y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public File f29309z = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public volatile boolean f29265B = false;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public long f29267D = 0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public long f29268E = 0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f29269F = 0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public long f29270G = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public long f29271H = 0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final Object f29272I = new Object();
    public final AtomicLong L = new AtomicLong();

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f29275M = false;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f29276N = false;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f29277O = false;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public i.a f29279Q = new i.a();

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f29280R = false;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f29281S = false;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public volatile boolean f29283U = true;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final LinkedBlockingQueue<C3718f> f29284V = new LinkedBlockingQueue<>();

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final LinkedBlockingQueue<C3718f> f29285W = new LinkedBlockingQueue<>();

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f29288Z = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C3631b f29290g = new C3631b();

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final ExecutorService f29278P = Executors.newWorkStealingPool();

    public class a implements Callable<Boolean> {
        public a() {
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public final Boolean call() throws Exception {
            k.this.f29294k.l();
            return Boolean.TRUE;
        }
    }

    public class b implements Callable<Boolean> {
        public b() {
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public final Boolean call() throws Exception {
            k kVar = k.this;
            if (kVar.e.f29340a) {
                kVar.f29290g.f();
                if (kVar.f29281S && kVar.f29298o < 0) {
                    MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(MimeTypes.AUDIO_AAC, kVar.f29290g.f30019a.getSampleRate(), kVar.f29290g.f30019a.getChannelCount());
                    mediaFormatCreateAudioFormat.setByteBuffer("csd-0", w.a(kVar.f29290g.f30019a.getSampleRate(), kVar.f29290g.f30019a.getChannelCount()));
                    mediaFormatCreateAudioFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, kVar.e.d);
                    kVar.f29300q = mediaFormatCreateAudioFormat;
                    kVar.d();
                }
                C3713a c3713a = kVar.f29295l;
                if (c3713a != null) {
                    c3713a.l();
                }
            }
            return Boolean.TRUE;
        }
    }

    public static void c(k kVar, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        B b4;
        C3134a c3134a;
        if (kVar.v(kVar.f29291h, kVar.f29297n, byteBuffer, bufferInfo)) {
            if (kVar.f29268E <= 0) {
                synchronized (kVar.f29272I) {
                    long j10 = bufferInfo.presentationTimeUs;
                    kVar.f29268E = j10;
                    Pd.a aVar = kVar.d;
                    if (aVar != null && (b4 = ((x) aVar.f7933a).e) != null && (c3134a = b4.f15705i) != null) {
                        Log.d("VideoFile", "setVideoFirstFrameUs : " + j10, new Object[0]);
                        c3134a.f27447l = j10;
                    }
                    kVar.f29272I.notifyAll();
                }
            }
            kVar.f29269F = bufferInfo.presentationTimeUs;
        }
        kVar.f(true, false);
        kVar.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0093 A[Catch: all -> 0x0083, DONT_GENERATE, TRY_LEAVE, TryCatch #2 {, blocks: (B:18:0x003f, B:20:0x0043, B:22:0x0047, B:24:0x007d, B:29:0x0086, B:30:0x0093), top: B:62:0x003f, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        String str = this.f29289f;
        StringBuilder sb2 = new StringBuilder("addAVTracks hasVideo = ");
        sb2.append(this.f29299p != null);
        sb2.append(", hasAudio = ");
        sb2.append(this.f29300q != null);
        Log.i(str, sb2.toString(), new Object[0]);
        MediaFormat mediaFormat = this.f29299p;
        if (mediaFormat != null) {
            if (this.f29300q == null && this.e.f29340a) {
                return;
            }
            synchronized (this.f29272I) {
                MediaMuxer mediaMuxer = this.f29291h;
                if (mediaMuxer != null && this.f29297n < 0) {
                    try {
                        this.f29299p = mediaFormat;
                        this.f29297n = mediaMuxer.addTrack(mediaFormat);
                        this.L.addAndGet(w.c(mediaFormat));
                        Log.i(this.f29289f, " mediaMuxer.addVideoTrack   videoTackID = " + this.f29297n + ",videoDelayTimeUs = " + this.f29267D, new Object[0]);
                    } catch (IllegalArgumentException e) {
                        Log.w(this.f29289f, "MediaMuxer addtrack failed", e);
                        a(90003);
                    }
                    if (h()) {
                        this.f29272I.notifyAll();
                    }
                }
            }
            MediaFormat mediaFormat2 = this.f29300q;
            if (mediaFormat2 != null) {
                synchronized (this.f29272I) {
                    try {
                        MediaMuxer mediaMuxer2 = this.f29291h;
                        if (mediaMuxer2 != null && this.f29298o < 0) {
                            this.f29300q = mediaFormat2;
                            this.f29298o = mediaMuxer2.addTrack(mediaFormat2);
                            this.L.addAndGet(w.c(mediaFormat2));
                            Log.i(this.f29289f, " mediaMuxer.addAudioTrack   audioTackID = " + this.f29298o, new Object[0]);
                            synchronized (this.f29272I) {
                                if (h()) {
                                    this.f29272I.notifyAll();
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    } finally {
                    }
                }
            }
        }
    }

    public final void e() {
        LinkedBlockingQueue<C3718f> linkedBlockingQueue = this.f29284V;
        String str = this.f29289f;
        if (linkedBlockingQueue != null) {
            Log.d(str, "clearOutputMediaBufferQueue video " + linkedBlockingQueue.size(), new Object[0]);
            linkedBlockingQueue.forEach(new C3503b(0));
            linkedBlockingQueue.clear();
        }
        LinkedBlockingQueue<C3718f> linkedBlockingQueue2 = this.f29285W;
        if (linkedBlockingQueue2 != null) {
            Log.d(str, "clearOutputMediaBufferQueue audio " + linkedBlockingQueue2.size(), new Object[0]);
            linkedBlockingQueue2.forEach(new com.android.camera.fragment.s(29, (byte) 0));
            linkedBlockingQueue2.clear();
        }
    }

    public final synchronized void f(boolean z4, boolean z7) {
        long j10;
        long j11;
        final long j12;
        final long j13;
        try {
            long j14 = this.f29273J;
            if (j14 > 0 && !this.f29277O) {
                if (!z4 || this.f29269F - this.f29268E < j14 * 1000) {
                    j10 = -1;
                    j11 = -1;
                } else {
                    Log.d(this.f29289f, "exceedsFileDurationLimit True mMaxDurationMs = " + this.f29273J + " , mVideoCurrentFrameMs = " + this.f29269F + ", mVideoFirstFrameMs = " + this.f29268E, new Object[0]);
                    long j15 = this.f29271H;
                    j10 = this.f29269F;
                    if (j15 >= j10) {
                        j10 = 0;
                    }
                    this.f29277O = true;
                    j11 = 0;
                }
                if (!z7 || this.f29271H - this.f29270G < this.f29273J * 1000) {
                    j12 = j11;
                    j13 = j10;
                } else {
                    Log.d(this.f29289f, "exceedsFileDurationLimit True mMaxDurationMs = " + this.f29273J + " , mAudioCurrentFrameMs = " + this.f29271H + ", mAudioFirstFrameMs = " + this.f29270G, new Object[0]);
                    long j16 = this.f29269F;
                    long j17 = this.f29271H;
                    if (j16 >= j17) {
                        j17 = 0;
                    }
                    this.f29277O = true;
                    j12 = j17;
                    j13 = 0;
                }
                if (this.f29277O) {
                    this.f29278P.execute(new Runnable() { // from class: vb.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            long j18 = j13;
                            long j19 = j12;
                            k kVar = this.f29255a;
                            kVar.r(j18, j19, null);
                            kVar.f29253c.post(new N9.b(kVar, 800, 2));
                        }
                    });
                }
            }
        } finally {
        }
    }

    public final synchronized void g() {
        if (this.f29274K > 0 && this.f29299p != null) {
            synchronized (this.f29272I) {
                try {
                    long integer = (long) ((((this.f29267D / 1000000.0d) * ((double) this.f29299p.getInteger(IjkMediaMeta.IJKM_KEY_BITRATE))) / 8.0d) + this.L.get() + 3072);
                    if (!this.f29275M && integer >= this.f29274K * 0.9f) {
                        this.f29253c.post(new N9.b(this, IMediaPlayer.MEDIA_INFO_METADATA_UPDATE, 2));
                        this.f29275M = true;
                    }
                    if (!this.f29276N && integer >= this.f29274K * 0.95f) {
                        Log.d(this.f29289f, "exceedsFileSizeLimit mMaxFileSizeBytes  Reached..............mAudioCurrentFrameMs = " + this.f29271H + ",mVideoCurrentFrameMs = " + this.f29269F, new Object[0]);
                        this.f29276N = true;
                        this.f29278P.execute(new RunnableC3375c(this, 1));
                    }
                } finally {
                }
            }
        }
    }

    public final boolean h() {
        int i10 = this.f29297n;
        return i10 >= 0 && i10 < Integer.MAX_VALUE && (this.f29298o >= 0 || !this.e.f29340a);
    }

    public final void i(long j10, IntFunction intFunction) {
        Log.d(this.f29289f, "pauseRecord", new Object[0]);
        long jE = w.e();
        C3713a c3713a = this.f29295l;
        if (c3713a != null) {
            c3713a.i(jE, j10, null);
        }
        C3631b c3631b = this.f29290g;
        if (c3631b != null) {
            c3631b.getClass();
            long jD = w.d();
            Log.d("CED_MAudioRecorder", "pauseRecord ", new Object[0]);
            c3631b.d = true;
            C3598a c3598a = c3631b.f30028m;
            if (c3598a != null) {
                c3598a.f29905f = true;
            }
            Log.d("CED_MAudioRecorder", "pauseRecord clear queue", new Object[0]);
            c3631b.f30024i.a();
            Log.d("CED_MAudioRecorder", "pauseRecord " + (w.d() - jD) + "Ms", new Object[0]);
        }
        yb.h hVar = this.f29294k;
        if (hVar != null) {
            hVar.i(jE, j10, intFunction);
        }
        Log.d(this.f29289f, "pauseRecord  pauseD", new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0136  */
    @SuppressLint({"WrongConstant"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j() throws IllegalStateException, IOException {
        boolean z4;
        int i10;
        q qVar = this.e;
        if (qVar == null) {
            throw new IllegalArgumentException("mParameter must not be null");
        }
        int i11 = qVar.f29351o;
        String str = this.f29289f;
        if (i11 > 0) {
            Log.d(str, C0644w3.i("setMaxDuration maxDurationMs = ", i11), new Object[0]);
            this.f29273J = i11;
        }
        long j10 = this.e.f29352p;
        if (j10 > 0) {
            p(j10);
        }
        q qVar2 = this.e;
        ExecutorService executorService = this.f29278P;
        Log.d(str, "setMediaRecorderParameter " + qVar2, new Object[0]);
        int i12 = 2;
        boolean z7 = true;
        if (qVar2.f29341c == 3) {
            if (w.g(qVar2.f29360x)) {
                int[] iArr = qVar2.f29360x;
                Log.i("CED_RecorderUtils", A.g(new StringBuilder("getAudioConfig getAudioRecordMode "), iArr), new Object[0]);
                if (!w.g(iArr) || iArr == null) {
                    i10 = -1;
                } else {
                    i10 = iArr[iArr.length == 5 ? (char) 3 : (char) 4];
                }
                z4 = i10 == 2;
            } else {
                z4 = !qVar2.f29359w;
            }
        }
        this.f29281S = z4 && w.h(qVar2.e, qVar2.b);
        this.f29304u = new j(this);
        this.f29305v = new h(this);
        try {
            Future futureSubmit = executorService.submit(new f(this));
            if (((Boolean) executorService.submit(new g(this)).get()).booleanValue() && ((Boolean) futureSubmit.get()).booleanValue()) {
                Log.d(str, "initWithMediaRecorderParameter  succ ", new Object[0]);
            }
            if (this.f29307x != null) {
                Log.d(str, "prepare()  outFilePath = " + this.f29307x, new Object[0]);
                String str2 = this.f29307x;
                int i13 = this.e.f29348l;
                if (i13 != 1) {
                    if (i13 != 2) {
                        switch (i13) {
                            case 9:
                                i12 = 1;
                                break;
                            case 10:
                                i12 = 3;
                                break;
                            case 11:
                                i12 = 4;
                                break;
                            default:
                                i12 = 0;
                                break;
                        }
                    }
                }
                this.f29291h = new MediaMuxer(str2, i12);
            } else if (this.f29308y != null) {
                Log.d(str, "prepare()  outFileDescriptor = " + this.f29308y, new Object[0]);
                FileDescriptor fileDescriptor = this.f29308y;
                int i14 = this.e.f29348l;
                if (i14 != 1) {
                    if (i14 != 2) {
                        switch (i14) {
                            case 9:
                                i12 = 1;
                                break;
                            case 10:
                                i12 = 3;
                                break;
                            case 11:
                                i12 = 4;
                                break;
                            default:
                                i12 = 0;
                                break;
                        }
                    }
                }
                this.f29291h = new MediaMuxer(fileDescriptor, i12);
            }
            int i15 = this.e.f29353q;
            if (i15 != -1) {
                this.f29291h.setOrientationHint(i15);
            }
            Pair<Float, Float> pair = this.e.f29350n;
            if (pair != null) {
                this.f29291h.setLocation(((Float) pair.first).floatValue(), ((Float) this.e.f29350n.second).floatValue());
            }
            if (!this.e.f29338A && !SystemProperties.getBoolean("camera.debug.recoder.cpoutbuffer", true)) {
                z7 = false;
            }
            this.f29288Z = z7;
            Log.d(str, "prepare()  enableCopyOutBuffer = " + this.f29288Z, new Object[0]);
            if (this.f29288Z) {
                Log.d(str, "prepareMuxerThread E", new Object[0]);
                if (this.f29287Y == null) {
                    HandlerThread handlerThread = new HandlerThread("CodecRecordMediaMuxer");
                    this.f29287Y = handlerThread;
                    handlerThread.start();
                    this.f29286X = new i(this, this.f29287Y.getLooper());
                }
                Log.d(str, "prepareMuxerThread X", new Object[0]);
            }
        } catch (InterruptedException e) {
            Log.w(str, "initWithMediaRecorderParameter err", e);
            throw new IllegalStateException(e.getCause());
        } catch (ExecutionException e2) {
            if (!(e2.getCause() instanceof IOException)) {
                throw new IllegalStateException(e2.getCause());
            }
            throw new IOException(e2.getCause());
        } catch (RejectedExecutionException e4) {
            Log.w(str, "initWithMediaRecorderParameter err full", e4);
            throw new IllegalStateException(e4.getCause());
        }
    }

    public final void k() {
        String str = this.f29289f;
        Log.d(str, "quitMuxerThread E", new Object[0]);
        HandlerThread handlerThread = this.f29287Y;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        this.f29287Y = null;
        e();
        Log.d(str, "quitMuxerThread X", new Object[0]);
    }

    public final void l() {
        Log.d(this.f29289f, " release ", new Object[0]);
        synchronized (this.f29272I) {
            try {
                try {
                    MediaMuxer mediaMuxer = this.f29291h;
                    if (mediaMuxer != null) {
                        mediaMuxer.release();
                    }
                    this.f29291h = null;
                } catch (IllegalStateException e) {
                    Log.w(this.f29289f, "MediaMuxer release err", e);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        k();
        yb.h hVar = this.f29294k;
        if (hVar != null) {
            hVar.j();
        }
        this.f29294k = null;
        C3713a c3713a = this.f29295l;
        if (c3713a != null) {
            c3713a.j();
        }
        this.f29295l = null;
        m();
        C3631b c3631b = this.f29290g;
        if (c3631b != null) {
            c3631b.e();
        }
        this.f29290g = null;
        e();
        yb.i iVar = this.f29296m;
        if (iVar != null) {
            iVar.j();
            this.f29296m = null;
        }
        this.f29278P.shutdown();
    }

    public final void m() {
        synchronized (this.f29272I) {
            this.f29283U = true;
            this.f29272I.notifyAll();
            this.f29282T = null;
        }
    }

    public final void n() {
        Log.d(this.f29289f, " reset ", new Object[0]);
        this.f29297n = -1;
        this.f29298o = -1;
        this.f29301r = -1;
        this.f29302s = -1;
        this.f29267D = 0L;
        this.f29292i = false;
        this.f29268E = 0L;
        this.f29269F = 0L;
        this.f29265B = false;
        this.f29275M = false;
        this.f29277O = false;
        this.L.set(0L);
        this.f29276N = false;
        yb.h hVar = this.f29294k;
        if (hVar != null) {
            hVar.j();
        }
        C3713a c3713a = this.f29295l;
        if (c3713a != null) {
            c3713a.j();
        }
        synchronized (this.f29272I) {
            try {
                try {
                    MediaMuxer mediaMuxer = this.f29291h;
                    if (mediaMuxer != null) {
                        mediaMuxer.release();
                    }
                    this.f29291h = null;
                } catch (IllegalStateException e) {
                    Log.w(this.f29289f, "MediaMuxer release err", e);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m();
        C3631b c3631b = this.f29290g;
        if (c3631b != null) {
            c3631b.e();
        }
        e();
    }

    public final void o() {
        Log.d(this.f29289f, " resumeRecorder ", new Object[0]);
        long jE = w.e();
        yb.h hVar = this.f29294k;
        if (hVar != null) {
            hVar.k(jE);
        }
        C3713a c3713a = this.f29295l;
        if (c3713a != null) {
            c3713a.k(jE);
        }
        C3631b c3631b = this.f29290g;
        if (c3631b != null) {
            long jD = w.d();
            Log.d("CED_MAudioRecorder", "resumeRecord E", new Object[0]);
            c3631b.f30024i.a();
            c3631b.d = false;
            C3598a c3598a = c3631b.f30028m;
            if (c3598a != null) {
                c3598a.f29905f = false;
            }
            if (!c3631b.f30027l) {
                synchronized (c3631b.f30025j) {
                    Log.d("CED_MAudioRecorder", "resumeRecord notifyAll lock", new Object[0]);
                    c3631b.f30025j.notifyAll();
                }
            }
            Log.d("CED_MAudioRecorder", "resumeRecord X " + (w.d() - jD) + "Ms", new Object[0]);
        }
        Log.d(this.f29289f, " resumeRecorder End.......", new Object[0]);
    }

    public final void p(long j10) throws IllegalArgumentException {
        Log.d(this.f29289f, A.c(j10, "setMaxFileSize maxFilesizeBytes = "), new Object[0]);
        this.f29274K = j10;
    }

    @SuppressLint({"ExecutorSubmit"})
    public final void q() {
        Log.d(this.f29289f, "startRecord", new Object[0]);
        this.f29267D = w.e();
        this.f29303t = true;
        try {
            Future futureSubmit = this.f29278P.submit(new a());
            Future futureSubmit2 = this.f29278P.submit(new b());
            if (((Boolean) futureSubmit.get()).booleanValue() && ((Boolean) futureSubmit2.get()).booleanValue()) {
                Log.d(this.f29289f, "startRecord mediaMuxer startTimeMs " + w.d(), new Object[0]);
            }
        } catch (InterruptedException e) {
            Log.w(this.f29289f, "startRecord err", e);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e2) {
            throw new IllegalStateException(e2.getCause());
        } catch (RejectedExecutionException e4) {
            Log.w(this.f29289f, "startRecord err full", e4);
            throw new IllegalStateException(e4.getCause());
        }
    }

    @SuppressLint({"ExecutorSubmit"})
    public final void r(long j10, long j11, com.android.camera.module.video.v vVar) throws IllegalStateException {
        ExecutorService executorService = this.f29278P;
        String str = this.f29289f;
        try {
            Future futureSubmit = executorService.submit(new l(this, j10, vVar));
            if (((Boolean) executorService.submit(new m(this, j11)).get()).booleanValue() && ((Boolean) futureSubmit.get()).booleanValue()) {
                Log.d(str, "stopEncoder  succ ", new Object[0]);
            }
        } catch (InterruptedException e) {
            Log.e(str, "stopEncoder err", e);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e2) {
            throw new IllegalStateException(e2.getCause());
        } catch (RejectedExecutionException e4) {
            Log.e(str, "stopEncoder err full", e4);
            throw new IllegalStateException(e4.getCause());
        }
    }

    public final void s() {
        Log.d(this.f29289f, "stopMuxer E " + Thread.currentThread().getName() + ", " + Thread.currentThread().getId(), new Object[0]);
        synchronized (this.f29272I) {
            if (this.f29291h == null) {
                Log.d(this.f29289f, "stopMuxer  hasEnd ", new Object[0]);
                return;
            }
            try {
                if (this.f29292i) {
                    this.f29291h.stop();
                } else {
                    Log.d(this.f29289f, "stopMuxer  mMediaMuxer not started ", new Object[0]);
                }
                this.f29291h.release();
                this.f29291h = null;
                this.f29292i = false;
                this.f29265B = false;
                this.f29293j = false;
                k();
                Log.d(this.f29289f, "stopMuxer X ", new Object[0]);
            } catch (IllegalStateException e) {
                Log.w(this.f29289f, "MediaMuxer stop failed", e);
                a(90004);
            }
        }
    }

    public final void t(com.android.camera.module.video.v vVar, long j10) throws IllegalStateException {
        Log.d(this.f29289f, A.c(j10, "stopRecord E stopTimeUs "), new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jUptimeMillis = SystemClock.uptimeMillis();
        while (true) {
            if (h()) {
                break;
            }
            synchronized (this.f29272I) {
                try {
                    try {
                        Log.w(this.f29289f, "waiting AV track to ready " + ((Object) 2000L) + "Ms, videoTrack = " + this.f29297n + ",audioTrack = " + this.f29298o, new Object[0]);
                        this.f29272I.wait(2000L);
                        if (SystemClock.uptimeMillis() - jUptimeMillis >= 2000) {
                            break;
                        }
                    } catch (InterruptedException e) {
                        Log.w(this.f29289f, "waiting video track err", e);
                        Thread.currentThread().interrupt();
                    }
                } finally {
                }
            }
        }
        Log.d(this.f29289f, "waitAVTrackReady isReady = " + h(), new Object[0]);
        if (!h()) {
            r(0L, 0L, vVar);
            Log.e(this.f29289f, "Track is not available, videoTackID = " + this.f29297n + ",audioTackID = " + this.f29298o, new Object[0]);
        }
        r(j10, j10, vVar);
        s();
        this.f29303t = false;
        Log.d(this.f29289f, "stopRecord E release video thumbnail decoder info", new Object[0]);
        synchronized (this.f29279Q) {
            i.a aVar = this.f29279Q;
            if (aVar != null) {
                ByteBuffer byteBuffer = aVar.f30383a;
                if (byteBuffer != null) {
                    byteBuffer.clear();
                    aVar.f30383a = null;
                }
                if (aVar.b != null) {
                    aVar.b = null;
                }
                ByteBuffer byteBuffer2 = aVar.f30384c;
                if (byteBuffer2 != null) {
                    byteBuffer2.clear();
                    aVar.f30384c = null;
                }
            }
        }
        Log.d(this.f29289f, "stopRecord X release video thumbnail decoder info", new Object[0]);
        Log.d(this.f29289f, "stopRecord AVFistFrameUs v=" + this.f29268E + ",a=" + this.f29270G + ",AVLastFrameUs v=" + this.f29269F + ",a=" + this.f29271H, new Object[0]);
        Log.d(this.f29289f, W.a(jCurrentTimeMillis, "Ms", new StringBuilder("stopRecord X >>>>>> ")), new Object[0]);
    }

    public final void u(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        long j10 = this.f29268E;
        if (j10 > 0 && bufferInfo.presentationTimeUs >= j10 && v(this.f29291h, this.f29298o, byteBuffer, bufferInfo)) {
            if (this.f29270G <= 0) {
                this.f29270G = bufferInfo.presentationTimeUs;
            }
            this.f29271H = bufferInfo.presentationTimeUs;
        }
        f(false, true);
        g();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean v(MediaMuxer mediaMuxer, int i10, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        if (i10 >= 0 && i10 < Integer.MAX_VALUE && i10 != Integer.MAX_VALUE && this.f29303t && this.f29265B && mediaMuxer != null && (mediaMuxer != this.f29291h || this.f29292i)) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                mediaMuxer.writeSampleData(i10, byteBuffer, bufferInfo);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (jCurrentTimeMillis2 > 30) {
                    Log.w(this.f29289f, "writeSampleData " + jCurrentTimeMillis2 + "Ms, trackIndex = " + i10 + " size = " + bufferInfo.size + ", flags = " + bufferInfo.flags + ", pts = " + bufferInfo.presentationTimeUs + ",mVideoOutputMediaBufferQueueSize = " + this.f29284V.size() + ",mAudioOutputMediaBufferQueue = " + this.f29285W.size(), new Object[0]);
                }
                this.L.addAndGet(byteBuffer.limit());
                return true;
            } catch (IllegalArgumentException e) {
                Log.w(this.f29289f, "writeSampleData error " + mediaMuxer, e);
                if (this.f29288Z) {
                    byteBuffer.clear();
                }
                return false;
            } catch (IllegalStateException e2) {
                Log.w(this.f29289f, "writeSampleData error " + mediaMuxer, e2);
                if (this.f29288Z) {
                }
                return false;
            }
        }
        return false;
    }
}
