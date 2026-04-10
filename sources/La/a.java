package La;

import A3.B;
import L2.k;
import La.c;
import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.util.Log;
import android.view.Surface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;
import vb.w;
import xb.C3630a;
import xb.C3631b;
import yb.C3718f;

/* JADX INFO: loaded from: classes5.dex */
public class a extends c {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final boolean f4849G = Log.isLoggable("CIRCULAR_AUDIO_ENCODER", 2);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final boolean f4850H = true;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int f4851A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f4852B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f4853C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public C3631b f4854D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final boolean f4855E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final AudioFormat f4856F;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f4857y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f4858z;

    @JacocoForceIgnore
    public a(MediaFormat mediaFormat, long j10, long j11, LinkedBlockingQueue linkedBlockingQueue) {
        int i10;
        int i11;
        super(mediaFormat, j10, j11, linkedBlockingQueue);
        this.f4855E = false;
        this.f4856F = null;
        this.f4857y = this.b.getInteger(IjkMediaMeta.IJKM_KEY_BITRATE);
        int integer = this.b.getInteger("sample-rate");
        this.f4858z = integer;
        int integer2 = this.b.getInteger("channel-count");
        this.f4851A = integer2;
        int integer3 = this.b.getInteger("pcm-encoding");
        if (integer3 == 2) {
            i10 = 2;
        } else {
            if (integer3 != 3) {
                throw new IllegalStateException("Specified Audio format is not supported.");
            }
            i10 = 1;
        }
        this.f4852B = i10 * integer2;
        this.f4853C = AudioRecord.getMinBufferSize(integer, integer2 != 2 ? 16 : 12, integer3);
        if (w.h(integer, integer2)) {
            this.f4855E = true;
            i11 = integer2 != 2 ? 16 : 12;
            com.android.camera.log.Log.d("CircularAudioEncoder", "createDirectAACAudioFormat", new Object[0]);
            this.f4856F = new AudioFormat.Builder().setEncoding(10).setChannelMask(i11).setSampleRate(integer).build();
            this.f4853C = 2000;
        } else {
            i11 = integer2 != 2 ? 16 : 12;
            com.android.camera.log.Log.d("CircularAudioEncoder", "createAudioFormat", new Object[0]);
            this.f4856F = new AudioFormat.Builder().setEncoding(integer3).setChannelMask(i11).setSampleRate(integer).build();
        }
        com.android.camera.log.Log.d("CircularAudioEncoder", " audioFormat = " + this.f4856F, new Object[0]);
        w(this.f4856F);
        this.b.setInteger("max-input-size", this.f4853C);
        com.android.camera.log.Log.d("CircularAudioEncoder", " mAudioRecordBufferSize = " + this.f4853C + ", " + this.f4854D.f30019a.getBufferSizeInFrames(), new Object[0]);
        if (!this.f4855E) {
            try {
                this.f4867k = MediaCodec.createEncoderByType(this.b.getString(IMediaFormat.KEY_MIME));
            } catch (IOException e) {
                throw new IllegalStateException("Failed to configure MediaCodec: " + e);
            }
        }
        this.f4871o = true;
    }

    @Override // La.c
    @JacocoForceIgnore
    public final void f() {
        if (this.f4871o) {
            super.f();
            try {
                C3631b c3631b = this.f4854D;
                if (c3631b != null) {
                    c3631b.e();
                }
            } catch (IllegalStateException e) {
                com.android.camera.log.Log.d("CircularAudioEncoder", "Meet exception when mAudioRecord.release(): " + e, new Object[0]);
            }
            this.f4871o = false;
        }
    }

    @Override // La.c
    @JacocoForceIgnore
    public final void g() {
        boolean z4 = f4850H;
        if (z4) {
            com.android.camera.log.Log.d("CircularAudioEncoder", "start(): E", new Object[0]);
        }
        if (!this.f4871o) {
            com.android.camera.log.Log.d("CircularAudioEncoder", "start(): not initialized yet", new Object[0]);
            return;
        }
        if (this.f4870n) {
            com.android.camera.log.Log.d("CircularAudioEncoder", "start(): encoder is already running", new Object[0]);
            return;
        }
        this.f4869m.a();
        if (!this.f4855E) {
            this.f4867k.configure(this.b, (Surface) null, (MediaCrypto) null, 1);
            MediaCodec mediaCodec = this.f4867k;
            Na.b bVar = this.f4864h;
            bVar.a();
            mediaCodec.setCallback(this, new Handler(bVar.d));
        }
        this.f4874r = false;
        this.f4875s = false;
        t();
        try {
            if (this.f4854D == null) {
                w(this.f4856F);
            }
            this.f4854D.f();
            if (this.f4855E) {
                com.android.camera.log.Log.d("CircularAudioEncoder", "initAACMediaFormat ", new Object[0]);
                synchronized (this) {
                    this.f4874r = true;
                    MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(MimeTypes.AUDIO_AAC, this.f4858z, this.f4851A);
                    this.f4868l = mediaFormatCreateAudioFormat;
                    mediaFormatCreateAudioFormat.setByteBuffer("csd-0", w.a(this.f4858z, this.f4851A));
                    this.f4868l.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, this.f4857y);
                    notifyAll();
                    this.f4862f.forEach(new B(this, 5));
                }
            }
            this.f4870n = true;
            this.f4872p = 0L;
            if (z4) {
                com.android.camera.log.Log.d("CircularAudioEncoder", "start(): X", new Object[0]);
            }
        } catch (IllegalStateException e) {
            com.android.camera.log.Log.e("CircularAudioEncoder", "startRecording(): failed " + e, new Object[0]);
        }
    }

    @Override // La.c
    @JacocoForceIgnore
    public final void h() {
        boolean z4 = f4850H;
        if (z4) {
            com.android.camera.log.Log.d("CircularAudioEncoder", "stop(): E", new Object[0]);
        }
        if (!this.f4871o) {
            com.android.camera.log.Log.d("CircularAudioEncoder", "stop(): not initialized yet", new Object[0]);
            return;
        }
        if (!this.f4870n) {
            com.android.camera.log.Log.d("CircularAudioEncoder", "stop(): not buffering yet", new Object[0]);
            return;
        }
        this.f4870n = false;
        String str = this.f4860a;
        com.android.camera.log.Log.i(str, "doStop(): E", new Object[0]);
        v();
        com.android.camera.log.Log.i(str, "doStop(): X", new Object[0]);
        if (z4) {
            com.android.camera.log.Log.d("CircularAudioEncoder", "mAudioRecord.stop(): E", new Object[0]);
        }
        try {
            this.f4854D.g();
            if (this.f4855E) {
                this.f4854D.e();
                this.f4854D = null;
            }
        } catch (IllegalStateException e) {
            com.android.camera.log.Log.d("CircularAudioEncoder", "Meet exception when mAudioRecord.stop(): " + e, new Object[0]);
        }
        boolean z7 = f4850H;
        if (z7) {
            com.android.camera.log.Log.d("CircularAudioEncoder", "mAudioRecord.stop(): X", new Object[0]);
        }
        if (z7) {
            com.android.camera.log.Log.d("CircularAudioEncoder", "clear pending snapshot requests: E", new Object[0]);
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this.f4862f) {
            arrayList.addAll(this.f4862f);
            this.f4862f.clear();
        }
        if (z7) {
            com.android.camera.log.Log.d("CircularAudioEncoder", "cleared " + arrayList.size() + " snapshot requests.", new Object[0]);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((c.d) it.next()).d();
            } catch (InterruptedException e2) {
                com.android.camera.log.Log.d("CircularAudioEncoder", "Failed to putEos: " + e2, new Object[0]);
            }
        }
        boolean z10 = f4850H;
        if (z10) {
            com.android.camera.log.Log.d("CircularAudioEncoder", "clear pending snapshot requests: X", new Object[0]);
        }
        if (z10) {
            com.android.camera.log.Log.d("CircularAudioEncoder", "stop() X", new Object[0]);
        }
    }

    @Override // La.c, android.media.MediaCodec.Callback
    @JacocoForceIgnore
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
        C3718f c3718fTake;
        boolean z4 = f4849G;
        if (z4) {
            com.android.camera.log.Log.v("CircularAudioEncoder", "audioCodec.onInputBufferAvailable(): E");
        }
        if (!this.f4870n) {
            com.android.camera.log.Log.d("CircularAudioEncoder", "audioCodec: already End of Stream", new Object[0]);
            return;
        }
        if (z4) {
            com.android.camera.log.Log.v("CircularAudioEncoder", "audioCodec.dequeueInputBuffer(): E");
        }
        ByteBuffer inputBuffer = mediaCodec.getInputBuffer(i10);
        if (z4) {
            com.android.camera.log.Log.v("CircularAudioEncoder", "audioCodec.dequeueInputBuffer(" + i10 + "): X");
        }
        C3630a c3630a = this.f4854D.f30024i;
        c3630a.getClass();
        try {
            c3718fTake = c3630a.f30018a.take();
        } catch (InterruptedException unused) {
            com.android.camera.log.Log.w("CED_AudioInputBufferQueue", "getLastAudioBufferSync take failed", new Object[0]);
            Thread.currentThread().interrupt();
            c3718fTake = null;
        }
        if (c3718fTake == null) {
            return;
        }
        boolean z7 = f4849G;
        if (z7) {
            com.android.camera.log.Log.v("CircularAudioEncoder", "audioCodec.queueInputBuffer(): E");
        }
        inputBuffer.clear();
        inputBuffer.put(c3718fTake.f30381a);
        int iPosition = inputBuffer.position();
        int i11 = iPosition / this.f4852B;
        long j10 = c3718fTake.f30382c;
        int i12 = this.f4870n ? 0 : 4;
        this.f4879w = j10;
        this.f4867k.queueInputBuffer(i10, 0, iPosition, j10, i12);
        if (z7) {
            com.android.camera.log.Log.v("CircularAudioEncoder", "audioCodec.queueInputBuffer(): X");
            com.android.camera.log.Log.v("CircularAudioEncoder", "audioCodec.onInputBufferAvailable(): X");
        }
    }

    public final void w(AudioFormat audioFormat) {
        C3631b c3631b = new C3631b();
        this.f4854D = c3631b;
        c3631b.d(audioFormat, this.f4853C, 1, this.f4857y, 1);
        if (this.f4854D.f30019a.getRecordingState() == 0) {
            this.f4854D.e();
            throw new IllegalStateException("Failed to initialize AudioRecord");
        }
        if (this.f4855E) {
            this.f4854D.f30031p = new k(this, 1);
        }
    }
}
