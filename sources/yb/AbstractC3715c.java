package yb;

import A.C0594m2;
import A.Q;
import A.W;
import A3.H2;
import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.android.camera.log.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.function.IntFunction;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;
import vb.w;

/* JADX INFO: renamed from: yb.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3715c {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MediaCodec f30363c;
    public MediaFormat d;
    public Surface e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public IntFunction f30370l;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b f30376r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public HandlerThread f30377s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Handler f30378t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Integer f30379u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30362a = "CED_MiCodecEncoder@" + hashCode();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30364f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f30365g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f30366h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f30367i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f30368j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f30369k = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f30371m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f30372n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f30373o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f30374p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f30375q = 0;

    /* JADX INFO: renamed from: yb.c$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AbstractC3717e f30380a;

        public a(AbstractC3717e abstractC3717e) {
            this.f30380a = abstractC3717e;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC3717e abstractC3717e = this.f30380a;
            abstractC3717e.f30370l.apply(0);
            abstractC3717e.f30370l = null;
            Log.d(abstractC3717e.f30362a, " pause blockTimeMs reach,notify mOnPauseCallback ", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: yb.c$b */
    public interface b {
        default void a(MediaCodec mediaCodec, int i10) {
        }

        default void b() {
        }

        default void c(AbstractC3715c abstractC3715c) {
        }

        default void d(MediaFormat mediaFormat, AbstractC3715c abstractC3715c) {
        }

        default void e(Image image, i iVar) {
        }

        default void f(ByteBuffer byteBuffer, AbstractC3717e abstractC3717e, MediaCodec.BufferInfo bufferInfo) {
        }

        default void g(MediaFormat mediaFormat) {
        }
    }

    public AbstractC3715c(String str) {
        new Bundle();
        this.f30379u = null;
        this.b = str;
    }

    public static void a(AbstractC3715c abstractC3715c, MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        abstractC3715c.getClass();
        try {
            if (bufferInfo.flags != 4) {
                abstractC3715c.f30366h = System.currentTimeMillis();
                abstractC3715c.e(mediaCodec, i10, bufferInfo);
                return;
            }
            Log.d(abstractC3715c.f30362a, abstractC3715c.b + " BUFFER_FLAG_END_OF_STREAM", new Object[0]);
            synchronized (abstractC3715c.f30369k) {
                abstractC3715c.f30368j = true;
                abstractC3715c.f30369k.notifyAll();
            }
        } catch (IllegalStateException e) {
            Log.e(abstractC3715c.f30362a, "onCodecOutputBuffer err ", e);
            b bVar = abstractC3715c.f30376r;
            if (bVar != null) {
                bVar.b();
            }
        }
    }

    public final boolean b() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f30366h;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.b);
        sb2.append(" checkCodecOutTime  mLastCodecOutTimeMs = ");
        sb2.append(this.f30366h);
        Log.d(this.f30362a, C0594m2.c(jCurrentTimeMillis, ",diffTime = ", sb2), new Object[0]);
        return ((float) jCurrentTimeMillis) >= 500.0f || jCurrentTimeMillis < 0;
    }

    public abstract MediaCodec c(MediaFormat mediaFormat) throws IllegalStateException, IOException;

    public abstract void d(MediaCodec mediaCodec, int i10);

    public abstract void e(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo);

    public final void f(MediaFormat mediaFormat, int i10) throws IllegalStateException, IOException {
        String string;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.d = mediaFormat;
        int iIntValue = h() ? -10 : 0;
        MediaFormat mediaFormat2 = this.d;
        if ((mediaFormat2 == null || (string = mediaFormat2.getString(IMediaFormat.KEY_MIME)) == null) ? false : string.startsWith("audio/")) {
            iIntValue = -19;
        }
        Integer num = this.f30379u;
        if (num != null) {
            iIntValue = num.intValue();
        }
        StringBuilder sb2 = new StringBuilder();
        String str = this.b;
        HandlerThread handlerThread = new HandlerThread(W.h(sb2, str, "CodecThread"), iIntValue);
        this.f30377s = handlerThread;
        handlerThread.start();
        this.f30378t = new Handler(this.f30377s.getLooper());
        this.d.setInteger("create-input-buffers-suspended", 1);
        this.f30363c = c(mediaFormat);
        StringBuilder sbI = H2.i(str, " mMediaCodec =  ");
        sbI.append(this.f30363c.getName());
        String str2 = this.f30362a;
        Log.d(str2, sbI.toString(), new Object[0]);
        this.f30363c.setCallback(new C3714b(this), this.f30378t);
        this.f30363c.configure(mediaFormat, (Surface) null, (MediaCrypto) null, i10);
        g();
        b bVar = this.f30376r;
        if (bVar != null) {
            bVar.g(this.f30363c.getOutputFormat());
        }
        Log.d(str2, W.a(jCurrentTimeMillis, "Ms", H2.i(str, " init End >> ")), new Object[0]);
    }

    public abstract Surface g();

    public final boolean h() {
        String string;
        MediaFormat mediaFormat = this.d;
        if (mediaFormat == null || (string = mediaFormat.getString(IMediaFormat.KEY_MIME)) == null) {
            return false;
        }
        return string.startsWith("video/");
    }

    public final void i(long j10, long j11, IntFunction intFunction) {
        StringBuilder sb2 = new StringBuilder();
        String str = this.b;
        sb2.append(str);
        sb2.append(" pause E blockTimeMs = ");
        sb2.append(j11);
        String str2 = this.f30362a;
        Log.d(str2, sb2.toString(), new Object[0]);
        if (h()) {
            Bundle bundle = new Bundle();
            bundle.putInt("drop-input-frames", 1);
            bundle.putLong("drop-start-time-us", j10);
            this.f30363c.setParameters(bundle);
        }
        this.f30371m = j10;
        this.f30375q = 0L;
        this.f30370l = intFunction;
        if (j11 >= 0 && intFunction != null) {
            this.f30378t.postDelayed(new a((AbstractC3717e) this), intFunction, j11);
        }
        this.f30364f = true;
        StringBuilder sbI = H2.i(str, "pause X mPauseTimeMs = ");
        sbI.append(this.f30371m);
        Log.d(str2, sbI.toString(), new Object[0]);
    }

    public void j() {
        Log.d(this.f30362a, W.h(new StringBuilder(), this.b, " release"), new Object[0]);
        synchronized (this.f30369k) {
            try {
                MediaCodec mediaCodec = this.f30363c;
                if (mediaCodec != null) {
                    mediaCodec.release();
                    Log.d(this.f30362a, this.b + " release MediaCodec", new Object[0]);
                }
                this.f30363c = null;
                this.f30371m = 0L;
                this.f30365g = 0L;
                this.f30373o = -1L;
                HandlerThread handlerThread = this.f30377s;
                if (handlerThread != null) {
                    handlerThread.quit();
                }
                Log.d(this.f30362a, this.b + " releaseD", new Object[0]);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void k(long j10) {
        StringBuilder sb2 = new StringBuilder();
        String str = this.b;
        String str2 = this.f30362a;
        Log.d(str2, W.h(sb2, str, " resume E"), new Object[0]);
        this.f30372n = j10;
        long j11 = j10 - this.f30371m;
        this.f30375q = j11;
        this.f30374p += j11;
        if (h()) {
            Bundle bundle = new Bundle();
            bundle.putInt("drop-input-frames", 0);
            bundle.putLong("drop-start-time-us", j10);
            bundle.putInt("request-sync", 0);
            bundle.putLong("time-offset-us", -this.f30374p);
            this.f30363c.setParameters(bundle);
        }
        this.f30364f = false;
        StringBuilder sbI = H2.i(str, "resume X mResumeTimeUs = ");
        sbI.append(this.f30372n);
        sbI.append("Ms resumed currentPauseDurationUs = ");
        sbI.append(this.f30375q);
        sbI.append(",mTotalPauseDurationUs = ");
        sbI.append(this.f30374p);
        Log.d(str2, sbI.toString(), new Object[0]);
    }

    public void l() {
        Log.d(this.f30362a, W.h(new StringBuilder(), this.b, " start E"), new Object[0]);
        synchronized (this.f30369k) {
            this.f30371m = 0L;
            this.f30373o = -1L;
        }
        Log.d(this.f30362a, this.b + " starte X" + w.d(), new Object[0]);
    }

    public void m(long j10) {
        String str = this.f30362a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.b);
        sb2.append(" stop E ");
        Log.d(str, Q.d(j10, this.f30374p, sb2), new Object[0]);
        if (this.f30367i) {
            return;
        }
        if (this.f30364f) {
            j10 = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f30373o = j10 - this.f30374p;
        Bundle bundle = new Bundle();
        bundle.putLong("stop-time-us", j10);
        this.f30363c.setParameters(bundle);
        synchronized (this.f30369k) {
            while (true) {
                try {
                    if (this.f30367i || this.f30368j || j10 <= 0) {
                        break;
                    }
                    try {
                        Log.i(this.f30362a, this.b + " stop, waiting stopTimeMs reach " + this.f30373o + ",timeout 1000Ms", new Object[0]);
                        this.f30369k.wait(1000L);
                    } catch (InterruptedException e) {
                        Log.w(this.f30362a, this.b + " stop, waiting stopTimeMs reach err", e);
                        Thread.currentThread().interrupt();
                    }
                    if (b()) {
                        Log.w(this.f30362a, this.b + " stop, mediacodec output timeOut", new Object[0]);
                        break;
                    }
                    if (this.f30365g - 1000000 >= this.f30373o) {
                        Log.e(this.f30362a, this.b + " pts err, please check " + this.b + " buffer presentationTimeUs", new Object[0]);
                        throw new IllegalStateException(this.b + " presentationTimeUs err");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        n();
        this.f30365g = 0L;
        Log.d(this.f30362a, this.b + " stop X >>>>>> " + (System.currentTimeMillis() - jCurrentTimeMillis) + "Ms", new Object[0]);
    }

    public final void n() {
        Log.d(this.f30362a, W.h(new StringBuilder(), this.b, " stopMediaCodec E"), new Object[0]);
        synchronized (this.f30369k) {
            if (this.f30367i) {
                Log.d(this.f30362a, this.b + " already stoped", new Object[0]);
                return;
            }
            try {
                if (this.f30363c != null) {
                    if (this.e != null && !this.f30368j) {
                        this.f30363c.signalEndOfInputStream();
                    }
                    this.f30363c.stop();
                }
            } catch (IllegalStateException e) {
                Log.w(this.f30362a, this.b + " mediaCodec stop err", e);
            }
            b bVar = this.f30376r;
            if (bVar != null) {
                bVar.c(this);
            }
            this.f30367i = true;
            this.f30369k.notifyAll();
            Log.d(this.f30362a, W.h(new StringBuilder(), this.b, " stopMediaCodec X"), new Object[0]);
        }
    }
}
