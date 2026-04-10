package vb;

import A.W;
import V1.A;
import android.media.AudioParaManger;
import android.media.MediaCodec;
import android.media.MediaMuxer;
import com.android.camera.log.Log;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends AbstractC3502a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k f29315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MediaMuxer f29316g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public yb.h f29318i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public yb.h f29319j;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public o f29326q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final a f29327r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f29328s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f29317h = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f29320k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f29321l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f29322m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f29323n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f29324o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile boolean f29325p = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f29329t = "";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f29330u = "";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final SimpleDateFormat f29331v = new SimpleDateFormat("yyyyMMdd-HHmmss-SSS", Locale.US);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f29332w = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f29333x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f29334y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Object f29335z = new Object();

    public class a implements AudioParaManger.TuneListener {
        public a() {
        }

        public final void onTuneAudioData(byte[] bArr) {
            n nVar = n.this;
            nVar.f29328s++;
            if (!nVar.f29317h || nVar.f29323n < 0) {
                return;
            }
            long jE = w.e();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length);
            byteBufferAllocate.put(bArr);
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            bufferInfo.set(0, byteBufferAllocate.limit(), jE, 1);
            nVar.f(nVar.f29316g, nVar.f29323n, byteBufferAllocate, bufferInfo);
        }

        public final void onTuneCtrlData(byte[] bArr) {
            Log.d("CED_CinemaMp4Recorder", "AudioParaManger onTuneCtrlData bytesLength = " + bArr.length + ", " + Thread.currentThread().getName() + ", " + Thread.currentThread().getId(), new Object[0]);
            n nVar = n.this;
            if (nVar.e.f29358v) {
                if (nVar.f29317h && nVar.f29324o >= 0) {
                    Log.d("CED_CinemaMp4Recorder", "write4ChAudioMetaData start", new Object[0]);
                    long jE = w.e();
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length);
                    byteBufferAllocate.put(bArr);
                    MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                    bufferInfo.set(0, byteBufferAllocate.limit(), jE, 4);
                    nVar.f(nVar.f29316g, nVar.f29324o, byteBufferAllocate, bufferInfo);
                    Log.d("CED_CinemaMp4Recorder", "write4ChAudioMetaData Done", new Object[0]);
                }
                synchronized (n.this.f29335z) {
                    n nVar2 = n.this;
                    nVar2.f29334y = true;
                    nVar2.f29335z.notifyAll();
                }
            }
        }
    }

    public n() {
        k kVar = new k();
        this.f29315f = kVar;
        kVar.f29306w = new Nf.j(this);
        this.f29327r = new a();
    }

    @Override // vb.AbstractC3502a
    public final void b(q qVar) {
        super.b(qVar);
        k kVar = this.f29315f;
        if (kVar != null) {
            kVar.b(this.e);
        }
    }

    public final boolean c() {
        if (this.f29332w && this.f29320k >= 0 && this.f29321l >= 0 && this.f29322m >= 0) {
            q qVar = this.e;
            if (!qVar.f29340a || !qVar.f29358v || (this.f29323n >= 0 && this.f29324o >= 0)) {
                return true;
            }
        }
        return false;
    }

    public final void d() {
        Log.d("CED_CinemaMp4Recorder", " reset ", new Object[0]);
        k kVar = this.f29315f;
        if (kVar != null) {
            kVar.n();
        }
        this.f29320k = -1;
        this.f29321l = -1;
        this.f29324o = -1;
        this.f29322m = -1;
        this.f29333x = 0L;
        this.f29334y = false;
        this.f29317h = false;
    }

    public final void e(com.android.camera.module.video.v vVar) {
        long jE = w.e();
        Log.d("CED_CinemaMp4Recorder", A.c(jE, " stopRecorder "), new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29325p = false;
        k kVar = this.f29315f;
        if (kVar != null) {
            kVar.t(vVar, w.e());
        }
        yb.h hVar = this.f29318i;
        if (hVar != null) {
            hVar.m(jE);
        }
        yb.h hVar2 = this.f29319j;
        if (hVar2 != null) {
            hVar2.m(jE);
        }
        if (this.e.f29358v && this.f29328s > 0 && !this.f29334y) {
            synchronized (this.f29335z) {
                while (!this.f29334y) {
                    try {
                        Log.d("CED_CinemaMp4Recorder", " waiting... audioRaw to be Written", new Object[0]);
                        this.f29335z.wait();
                    } catch (InterruptedException e) {
                        Log.w("CED_CinemaMp4Recorder", "depth waiting Audio4ChMetaWriterDone failed", e);
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
        Log.d("CED_CinemaMp4Recorder", " stopDepth", new Object[0]);
        synchronized (this.f29335z) {
            MediaMuxer mediaMuxer = this.f29316g;
            if (mediaMuxer != null) {
                try {
                    mediaMuxer.stop();
                    this.f29316g.release();
                    this.f29316g = null;
                    Log.d("CED_CinemaMp4Recorder", " depthMediaMuxer End.................... ", new Object[0]);
                } catch (Exception e2) {
                    Log.w("CED_CinemaMp4Recorder", "mDepthMediaMuxer stop failed", e2);
                    a(90004);
                }
            }
        }
        d();
        Log.d("CED_CinemaMp4Recorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder(" stopRecorder -------------End >>>>>>>>>>>>>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    public final void f(MediaMuxer mediaMuxer, int i10, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        if (this.f29325p && mediaMuxer != null) {
            if (mediaMuxer != this.f29316g || this.f29317h) {
                mediaMuxer.writeSampleData(i10, byteBuffer, bufferInfo);
            }
        }
    }
}
