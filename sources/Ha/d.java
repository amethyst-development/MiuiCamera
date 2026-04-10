package Ha;

import Ha.i;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import android.util.Range;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes5.dex */
public class d implements AutoCloseable, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final boolean f3339Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public e f3340Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3341a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public SurfaceTexture f3342a0;
    public final int b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Surface f3343b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3344c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Surface f3345c0;
    public final int d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Ha.c f3346d0;
    public final double e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Ha.b f3347e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MediaCodec f3348f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f3349f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MediaFormat f3350g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i.c f3352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Handler f3354i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3355j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3356k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3357l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f3358m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f3359n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f3360o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3361p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f3362q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f3363r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3364s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3365t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Rect f3366u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Rect f3367w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ByteBuffer f3368x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ArrayList<ByteBuffer> f3369y = new ArrayList<>();

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final ArrayList<ByteBuffer> f3337V = new ArrayList<>();

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final ArrayList<Integer> f3338W = new ArrayList<>();

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final float[] f3351g0 = new float[16];

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final AtomicBoolean f3353h0 = new AtomicBoolean(false);

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            d.this.c();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                d.this.d();
            } catch (Exception unused) {
            }
        }
    }

    public static abstract class c {
    }

    /* JADX INFO: renamed from: Ha.d$d, reason: collision with other inner class name */
    public abstract class AbstractC0046d extends MediaCodec.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3372a;
        public final /* synthetic */ f b;

        public AbstractC0046d(f fVar) {
            this.b = fVar;
        }

        @Override // android.media.MediaCodec.Callback
        public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
            f fVar = this.b;
            if (mediaCodec != fVar.f3348f) {
                return;
            }
            Log.e("EncoderBase", "onError: " + codecException);
            fVar.d();
            i.c cVar = fVar.f3352h;
            if (codecException == null) {
                cVar.a(null);
            } else {
                cVar.a(codecException);
            }
        }

        @Override // android.media.MediaCodec.Callback
        public final void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
            f fVar = this.b;
            if (mediaCodec != fVar.f3348f || fVar.f3365t) {
                return;
            }
            fVar.f3338W.add(Integer.valueOf(i10));
            fVar.c();
        }

        @Override // android.media.MediaCodec.Callback
        public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
            if (mediaCodec != this.b.f3348f || this.f3372a) {
                return;
            }
            if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
                ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(i10);
                outputBuffer.position(bufferInfo.offset);
                outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                e eVar = this.b.f3340Z;
                if (eVar != null) {
                    long j10 = bufferInfo.presentationTimeUs;
                    synchronized (eVar) {
                        eVar.f3375f = j10;
                        eVar.a();
                    }
                }
                i.c cVar = this.b.f3352h;
                if (!cVar.f3409a) {
                    g gVar = cVar.b;
                    if (gVar.f3401j == null) {
                        cVar.a(new IllegalStateException("Output buffer received before format info"));
                    } else {
                        if (gVar.f3402k < gVar.e * gVar.f3396c) {
                            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                            bufferInfo2.set(outputBuffer.position(), outputBuffer.remaining(), 0L, 0);
                            gVar.f3398g.writeSampleData(gVar.f3401j[gVar.f3402k / gVar.f3396c], outputBuffer, bufferInfo2);
                        }
                        int i11 = gVar.f3402k + 1;
                        gVar.f3402k = i11;
                        if (i11 == gVar.e * gVar.f3396c) {
                            cVar.a(null);
                        }
                    }
                }
            }
            this.f3372a |= (bufferInfo.flags & 4) != 0;
            mediaCodec.releaseOutputBuffer(i10, false);
            if (this.f3372a) {
                f fVar = this.b;
                fVar.d();
                fVar.f3352h.a(null);
            }
        }
    }

    public class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f3373a;
        public long b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f3374c = -1;
        public long d = -1;
        public long e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f3375f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f3376g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ f f3377h;

        public e(f fVar, boolean z4) {
            this.f3377h = fVar;
            this.f3373a = z4;
        }

        public final void a() {
            if (this.f3376g) {
                return;
            }
            long j10 = this.d;
            f fVar = this.f3377h;
            if (j10 < 0) {
                long j11 = this.b;
                if (j11 >= 0 && this.f3374c >= j11) {
                    long j12 = this.e;
                    if (j12 < 0) {
                        fVar.f3354i.post(new Ha.e(this));
                        this.f3376g = true;
                        return;
                    }
                    this.d = j12;
                }
            }
            long j13 = this.d;
            if (j13 < 0 || j13 > this.f3375f) {
                return;
            }
            fVar.f3354i.post(new Ha.e(this));
            this.f3376g = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0227  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d(int i10, int i11, boolean z4, int i12, int i13, int i14, int i15, @Nullable Handler handler, @NonNull i.c cVar) throws IOException {
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        boolean z7;
        boolean zIsSizeSupported;
        MediaCodecInfo[] mediaCodecInfoArr;
        int i16;
        boolean z10;
        Looper looper;
        boolean z11;
        int i17;
        int i18;
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        String str;
        int i19;
        int i20;
        int i21;
        String str2;
        MediaCodecInfo.EncoderCapabilities encoderCapabilities;
        boolean z12 = false;
        if (i10 < 0 || i11 < 0 || i12 < 0 || i12 > 100) {
            throw new IllegalArgumentException("invalid encoder inputs");
        }
        this.f3341a = "HEIC";
        int i22 = 512;
        this.b = 512;
        this.f3344c = 512;
        this.d = 32;
        this.e = 0.25d;
        if (!"HEIC".equals("AVIF")) {
            if ("HEIC".equals("HEIC")) {
                try {
                    MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("image/vnd.android.heic");
                    this.f3348f = mediaCodecCreateEncoderByType;
                    capabilitiesForType = mediaCodecCreateEncoderByType.getCodecInfo().getCapabilitiesForType("image/vnd.android.heic");
                    if (!capabilitiesForType.getVideoCapabilities().isSizeSupported(i10, i11)) {
                        this.f3348f.release();
                        this.f3348f = null;
                        throw new Exception();
                    }
                    z10 = z4;
                    z12 = true;
                } catch (Exception unused) {
                    MediaCodecInfo[] codecInfos = f.f3379i0.getCodecInfos();
                    int length = codecInfos.length;
                    String name = null;
                    int i23 = 0;
                    while (true) {
                        if (i23 >= length) {
                            break;
                        }
                        MediaCodecInfo mediaCodecInfo = codecInfos[i23];
                        if (mediaCodecInfo.isEncoder()) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType2 = mediaCodecInfo.getCapabilitiesForType(MimeTypes.VIDEO_H265);
                                if (!capabilitiesForType2.getVideoCapabilities().isSizeSupported(i22, i22)) {
                                    continue;
                                } else if (capabilitiesForType2.getEncoderCapabilities().isBitrateModeSupported(0)) {
                                    name = mediaCodecInfo.getName();
                                    break;
                                } else if (name == null) {
                                    name = mediaCodecInfo.getName();
                                }
                            } catch (IllegalArgumentException unused2) {
                                continue;
                            }
                        }
                        i23++;
                        i22 = 512;
                    }
                    MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(name);
                    this.f3348f = mediaCodecCreateByCodecName;
                    capabilitiesForType = mediaCodecCreateByCodecName.getCodecInfo().getCapabilitiesForType(MimeTypes.VIDEO_H265);
                    z7 = z4 & (i10 > this.b || i11 > this.f3344c);
                    zIsSizeSupported = capabilitiesForType.getVideoCapabilities().isSizeSupported(i10, i11);
                    z10 = z7 | (!zIsSizeSupported);
                    z12 = false;
                }
            } else {
                Log.e("EncoderBase", "Not supported mime type: " + this.f3341a);
                z10 = z4;
                capabilitiesForType = null;
            }
            this.f3355j = i13;
            this.f3352h = cVar;
            looper = handler == null ? handler.getLooper() : null;
            if (looper == null) {
                HandlerThread handlerThread = new HandlerThread("HeifEncoderThread", -2);
                handlerThread.start();
                looper = handlerThread.getLooper();
            }
            this.f3354i = new Handler(looper);
            z11 = i13 != 1 || i13 == 2;
            int i24 = !z11 ? 2130708361 : 2135033992;
            boolean z13 = !(z10 || z12) || i13 == 2;
            this.f3339Y = z13;
            this.f3356k = i10;
            this.f3357l = i11;
            this.f3363r = z10;
            if (z10) {
                int i25 = this.d;
                i17 = (((i10 + i25) - 1) / i25) * i25;
                i18 = i11;
                codecCapabilities = capabilitiesForType;
                str = "EncoderBase";
                i19 = 1;
                i20 = 1;
            } else {
                i17 = this.b;
                i18 = this.f3344c;
                str = "EncoderBase";
                i20 = ((i11 + i18) - 1) / i18;
                codecCapabilities = capabilitiesForType;
                i19 = ((i10 + i17) - 1) / i17;
            }
            MediaFormat mediaFormatCreateVideoFormat = !z12 ? MediaFormat.createVideoFormat("image/vnd.android.heic", i10, i11) : MediaFormat.createVideoFormat(MimeTypes.VIDEO_H265, i17, i18);
            if (z10) {
                mediaFormatCreateVideoFormat.setInteger("tile-width", i17);
                mediaFormatCreateVideoFormat.setInteger("tile-height", i18);
                mediaFormatCreateVideoFormat.setInteger("grid-cols", i19);
                mediaFormatCreateVideoFormat.setInteger("grid-rows", i20);
            }
            if (i14 > -1) {
                mediaFormatCreateVideoFormat.setInteger("color-range", i14);
            }
            if (i15 > -1) {
                mediaFormatCreateVideoFormat.setInteger("color-standard", i15);
            }
            if (z12) {
                this.f3358m = i17;
                this.f3359n = i18;
                this.f3360o = i20;
                this.f3361p = i19;
            } else {
                this.f3358m = i10;
                this.f3359n = i11;
                this.f3360o = 1;
                this.f3361p = 1;
            }
            i21 = this.f3360o * this.f3361p;
            this.f3362q = i21;
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 0);
            mediaFormatCreateVideoFormat.setInteger("color-format", i24);
            mediaFormatCreateVideoFormat.setInteger("frame-rate", i21);
            if (i21 <= 1) {
                mediaFormatCreateVideoFormat.setInteger("operating-rate", 120);
            } else {
                mediaFormatCreateVideoFormat.setInteger("operating-rate", 30);
            }
            if (z11 || z13) {
                str2 = str;
            } else {
                str2 = str;
                Log.d(str2, "Setting fixed pts gap");
                mediaFormatCreateVideoFormat.setLong("max-pts-gap-to-encoder", -1000000L);
            }
            encoderCapabilities = codecCapabilities.getEncoderCapabilities();
            if (encoderCapabilities.isBitrateModeSupported(0)) {
                if (encoderCapabilities.isBitrateModeSupported(2)) {
                    Log.d(str2, "Setting bitrate mode to constant bitrate");
                    mediaFormatCreateVideoFormat.setInteger("bitrate-mode", 2);
                } else {
                    Log.d(str2, "Setting bitrate mode to variable bitrate");
                    mediaFormatCreateVideoFormat.setInteger("bitrate-mode", 1);
                }
                mediaFormatCreateVideoFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, ((Integer) codecCapabilities.getVideoCapabilities().getBitrateRange().clamp(Integer.valueOf((int) (((((((double) (i10 * i11)) * 1.5d) * 8.0d) * this.e) * ((double) i12)) / 100.0d)))).intValue());
            } else {
                Log.d(str2, "Setting bitrate mode to constant quality");
                Range<Integer> qualityRange = encoderCapabilities.getQualityRange();
                Log.d(str2, "Quality range: " + qualityRange);
                mediaFormatCreateVideoFormat.setInteger("bitrate-mode", 0);
                mediaFormatCreateVideoFormat.setInteger("quality", (int) ((((double) ((((Integer) qualityRange.getUpper()).intValue() - ((Integer) qualityRange.getLower()).intValue()) * i12)) / 100.0d) + ((double) ((Integer) qualityRange.getLower()).intValue())));
            }
            this.f3350g = mediaFormatCreateVideoFormat;
            this.f3367w = new Rect(0, 0, this.f3358m, this.f3359n);
            this.f3366u = new Rect();
        }
        MediaCodecInfo[] codecInfos2 = Ha.a.f3331i0.getCodecInfos();
        int length2 = codecInfos2.length;
        int i26 = 0;
        String name2 = null;
        while (true) {
            if (i26 >= length2) {
                break;
            }
            MediaCodecInfo mediaCodecInfo2 = codecInfos2[i26];
            if (mediaCodecInfo2.isEncoder()) {
                try {
                    MediaCodecInfo.CodecCapabilities capabilitiesForType3 = mediaCodecInfo2.getCapabilitiesForType(MimeTypes.VIDEO_AV1);
                    mediaCodecInfoArr = codecInfos2;
                    i16 = length2;
                    if (!capabilitiesForType3.getVideoCapabilities().isSizeSupported(512, 512)) {
                        continue;
                    } else if (capabilitiesForType3.getEncoderCapabilities().isBitrateModeSupported(0)) {
                        name2 = mediaCodecInfo2.getName();
                        break;
                    } else if (name2 == null) {
                        name2 = mediaCodecInfo2.getName();
                    }
                } catch (IllegalArgumentException unused3) {
                    mediaCodecInfoArr = codecInfos2;
                    i16 = length2;
                }
            } else {
                mediaCodecInfoArr = codecInfos2;
                i16 = length2;
            }
            i26++;
            codecInfos2 = mediaCodecInfoArr;
            length2 = i16;
        }
        MediaCodec mediaCodecCreateByCodecName2 = MediaCodec.createByCodecName(name2);
        this.f3348f = mediaCodecCreateByCodecName2;
        capabilitiesForType = mediaCodecCreateByCodecName2.getCodecInfo().getCapabilitiesForType(MimeTypes.VIDEO_AV1);
        z7 = z4 & (i10 > this.b || i11 > this.f3344c);
        zIsSizeSupported = capabilitiesForType.getVideoCapabilities().isSizeSupported(i10, i11);
        z10 = z7 | (!zIsSizeSupported);
        z12 = false;
        this.f3355j = i13;
        this.f3352h = cVar;
        if (handler == null) {
        }
        if (looper == null) {
        }
        this.f3354i = new Handler(looper);
        if (i13 != 1) {
        }
        if (!z11) {
        }
        if (z10) {
        }
        this.f3339Y = z13;
        this.f3356k = i10;
        this.f3357l = i11;
        this.f3363r = z10;
        if (z10) {
        }
        if (!z12) {
        }
        if (z10) {
        }
        if (i14 > -1) {
        }
        if (i15 > -1) {
        }
        if (z12) {
        }
        i21 = this.f3360o * this.f3361p;
        this.f3362q = i21;
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 0);
        mediaFormatCreateVideoFormat.setInteger("color-format", i24);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", i21);
        if (i21 <= 1) {
        }
        if (z11) {
            str2 = str;
        }
        encoderCapabilities = codecCapabilities.getEncoderCapabilities();
        if (encoderCapabilities.isBitrateModeSupported(0)) {
        }
        this.f3350g = mediaFormatCreateVideoFormat;
        this.f3367w = new Rect(0, 0, this.f3358m, this.f3359n);
        this.f3366u = new Rect();
    }

    public final void a(@Nullable byte[] bArr) {
        ByteBuffer byteBufferRemove;
        synchronized (this.f3369y) {
            while (!this.f3365t && this.f3369y.isEmpty()) {
                try {
                    this.f3369y.wait();
                } catch (InterruptedException unused) {
                }
            }
            byteBufferRemove = this.f3365t ? null : this.f3369y.remove(0);
        }
        if (byteBufferRemove == null) {
            return;
        }
        byteBufferRemove.clear();
        if (bArr != null) {
            byteBufferRemove.put(bArr);
        }
        byteBufferRemove.flip();
        synchronized (this.f3337V) {
            this.f3337V.add(byteBufferRemove);
        }
        this.f3354i.post(new a());
    }

    public final void b() {
        int i10 = this.f3358m;
        int i11 = this.f3359n;
        GLES20.glViewport(0, 0, i10, i11);
        for (int i12 = 0; i12 < this.f3360o; i12++) {
            for (int i13 = 0; i13 < this.f3361p; i13++) {
                int i14 = i13 * i10;
                int i15 = i12 * i11;
                Rect rect = this.f3366u;
                rect.set(i14, i15, i14 + i10, i15 + i11);
                try {
                    this.f3347e0.a(this.f3349f0, h.f3391h, rect);
                    Ha.c cVar = this.f3346d0;
                    int i16 = this.f3364s;
                    this.f3364s = i16 + 1;
                    EGLExt.eglPresentationTimeANDROID(cVar.f3335a, cVar.f3336c, (((((long) i16) * 1000000) / ((long) this.f3362q)) + 132) * 1000);
                    Ha.c cVar2 = this.f3346d0;
                    EGL14.eglSwapBuffers(cVar2.f3335a, cVar2.f3336c);
                } catch (RuntimeException e2) {
                    if (!this.f3353h0.get()) {
                        throw e2;
                    }
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x017b, code lost:
    
        throw new java.lang.IllegalArgumentException("src and dst rect size are different!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        int i10;
        int i11;
        while (true) {
            if (!this.f3365t && this.f3368x == null) {
                synchronized (this.f3337V) {
                    this.f3368x = this.f3337V.isEmpty() ? null : this.f3337V.remove(0);
                }
            }
            ByteBuffer byteBuffer = this.f3365t ? null : this.f3368x;
            if (byteBuffer == null || this.f3338W.isEmpty()) {
                return;
            }
            int iIntValue = this.f3338W.remove(0).intValue();
            boolean z4 = this.f3364s % this.f3362q == 0 && byteBuffer.remaining() == 0;
            if (!z4) {
                Image inputImage = this.f3348f.getInputImage(iIntValue);
                int i12 = this.f3358m;
                int i13 = this.f3364s;
                int i14 = this.f3361p;
                int i15 = (i13 % i14) * i12;
                int i16 = this.f3359n;
                int i17 = ((i13 / i14) % this.f3360o) * i16;
                this.f3366u.set(i15, i17, i12 + i15, i16 + i17);
                int i18 = this.f3356k;
                int i19 = this.f3357l;
                Rect rect = this.f3366u;
                Rect rect2 = this.f3367w;
                if (rect.width() != rect2.width() || rect.height() != rect2.height()) {
                    break;
                }
                if (i18 % 2 != 0 || i19 % 2 != 0 || rect.left % 2 != 0 || rect.top % 2 != 0 || rect.right % 2 != 0 || rect.bottom % 2 != 0 || rect2.left % 2 != 0 || rect2.top % 2 != 0 || rect2.right % 2 != 0 || rect2.bottom % 2 != 0) {
                    break;
                }
                Image.Plane[] planes = inputImage.getPlanes();
                int i20 = 0;
                while (i20 < planes.length) {
                    ByteBuffer buffer = planes[i20].getBuffer();
                    int pixelStride = planes[i20].getPixelStride();
                    int iMin = Math.min(rect.width(), i18 - rect.left);
                    int iMin2 = Math.min(rect.height(), i19 - rect.top);
                    if (i20 > 0) {
                        i11 = ((i20 + 3) * (i18 * i19)) / 4;
                        i10 = 2;
                    } else {
                        i10 = 1;
                        i11 = 0;
                    }
                    int i21 = iMin / i10;
                    if (i21 <= 0) {
                        break;
                    }
                    byte[] bArr = new byte[i21];
                    int i22 = iIntValue;
                    int i23 = i19;
                    int i24 = 0;
                    while (i24 < iMin2 / i10) {
                        int i25 = iMin2;
                        byteBuffer.position((rect.left / i10) + ((((rect.top / i10) + i24) * i18) / i10) + i11);
                        buffer.position(((rect2.left * pixelStride) / i10) + (planes[i20].getRowStride() * ((rect2.top / i10) + i24)));
                        byteBuffer.get(bArr);
                        for (int i26 = 0; i26 < i21; i26++) {
                            buffer.put(bArr[i26]);
                            if (pixelStride > 1 && i26 != i21 - 1) {
                                buffer.position((buffer.position() + pixelStride) - 1);
                            }
                        }
                        i24++;
                        iMin2 = i25;
                    }
                    i20++;
                    i19 = i23;
                    iIntValue = i22;
                }
            }
            int i27 = iIntValue;
            MediaCodec mediaCodec = this.f3348f;
            int iCapacity = z4 ? 0 : mediaCodec.getInputBuffer(i27).capacity();
            int i28 = this.f3364s;
            this.f3364s = i28 + 1;
            mediaCodec.queueInputBuffer(i27, 0, iCapacity, ((((long) i28) * 1000000) / ((long) this.f3362q)) + 132, z4 ? 4 : 0);
            if (z4 || this.f3364s % this.f3362q == 0) {
                synchronized (this.f3369y) {
                    this.f3365t |= z4;
                    this.f3369y.add(this.f3368x);
                    this.f3369y.notifyAll();
                }
                this.f3368x = null;
            }
        }
        throw new IllegalArgumentException("src or dst are not aligned!");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f3369y) {
            this.f3365t = true;
            this.f3369y.notifyAll();
        }
        this.f3354i.postAtFrontOfQueue(new b());
    }

    public final void d() {
        this.f3353h0.set(true);
        try {
            try {
                MediaCodec mediaCodec = this.f3348f;
                if (mediaCodec != null) {
                    mediaCodec.stop();
                    this.f3348f.release();
                }
            } catch (Exception e2) {
                StringBuilder sb2 = new StringBuilder("stopInternal error : ");
                StringWriter stringWriter = new StringWriter();
                e2.printStackTrace(new PrintWriter((Writer) stringWriter, true));
                sb2.append(stringWriter.getBuffer().toString());
                Log.e("EncoderBase", sb2.toString());
            }
            synchronized (this.f3369y) {
                this.f3365t = true;
                this.f3369y.notifyAll();
            }
            synchronized (this) {
                try {
                    try {
                        Ha.b bVar = this.f3347e0;
                        if (bVar != null && bVar.e != null) {
                            bVar.e = null;
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th2) {
                        this.f3347e0 = null;
                        throw th2;
                    }
                    this.f3347e0 = null;
                    try {
                        Ha.c cVar = this.f3346d0;
                        if (cVar != null) {
                            cVar.b();
                        }
                    } catch (Exception unused2) {
                    } catch (Throwable th3) {
                        this.f3346d0 = null;
                        throw th3;
                    }
                    this.f3346d0 = null;
                    try {
                        SurfaceTexture surfaceTexture = this.f3342a0;
                        if (surfaceTexture != null) {
                            surfaceTexture.release();
                        }
                    } catch (Exception unused3) {
                    } catch (Throwable th4) {
                        this.f3342a0 = null;
                        throw th4;
                    }
                    this.f3342a0 = null;
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        } finally {
            this.f3348f = null;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this) {
            try {
                Ha.c cVar = this.f3346d0;
                if (cVar == null) {
                    return;
                }
                EGLDisplay eGLDisplay = cVar.f3335a;
                EGLSurface eGLSurface = cVar.f3336c;
                if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, cVar.b)) {
                    throw new RuntimeException("eglMakeCurrent failed");
                }
                surfaceTexture.updateTexImage();
                surfaceTexture.getTransformMatrix(this.f3351g0);
                long timestamp = surfaceTexture.getTimestamp();
                e eVar = this.f3340Z;
                int i10 = this.f3364s;
                int i11 = this.f3362q;
                boolean z4 = true;
                long j10 = ((((long) ((i10 + i11) - 1)) * 1000000) / ((long) i11)) + 132;
                synchronized (eVar) {
                    try {
                        long j11 = eVar.b;
                        if (j11 >= 0 && timestamp > j11) {
                            z4 = false;
                        }
                        if (z4) {
                            eVar.e = j10;
                        }
                        eVar.f3374c = timestamp;
                        eVar.a();
                    } finally {
                    }
                }
                if (z4) {
                    b();
                }
                surfaceTexture.releaseTexImage();
                EGLDisplay eGLDisplay2 = this.f3346d0.f3335a;
                EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
                if (!EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface2, eGLSurface2, EGL14.EGL_NO_CONTEXT)) {
                    throw new RuntimeException("eglMakeCurrent failed");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
