package u3;

import A.B2;
import A.C0644w3;
import A.N2;
import Ge.a;
import android.graphics.Rect;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.opengl.EGLContext;
import android.text.TextUtils;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import u3.e;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends e {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final int[] f28718W = {2130708361};

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    @Nullable
    public final Ge.a f28719V;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f28720r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f28721s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f28722t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public h f28723u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Surface f28724w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public EGLContext f28725x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    public final Ge.a f28726y;

    public g(EGLContext eGLContext, @Nullable Ge.a aVar, @Nullable Ge.a aVar2, String str, f fVar, e.a aVar3, int i10, int i11) {
        super(fVar, aVar3);
        this.f28720r = MimeTypes.VIDEO_H264;
        String str2 = this.f28700a;
        Locale locale = Locale.ENGLISH;
        Log.d(str2, B2.e(i10, i11, "init: videoSize=", "x"), new Object[0]);
        this.f28721s = i10;
        this.f28722t = i11;
        this.f28726y = aVar;
        this.f28719V = aVar2;
        if (str != null && !TextUtils.isEmpty(str)) {
            this.f28720r = str;
        }
        this.f28723u = h.a(i10, i11, this.f28700a);
        this.f28725x = eGLContext;
    }

    @Override // u3.e
    public final String d() {
        return "MediaVideoEncoder";
    }

    @Override // u3.e
    public final void f() {
        Log.d(this.f28700a, "release", new Object[0]);
        Surface surface = this.f28724w;
        if (surface != null) {
            surface.release();
            this.f28724w = null;
        }
        h hVar = this.f28723u;
        if (hVar != null) {
            hVar.e();
            this.f28725x = null;
            this.f28723u = null;
        }
        super.f();
    }

    @Override // u3.e
    public final void g() {
        String str = this.f28700a;
        Log.d(str, "signalEndOfInputStream", new Object[0]);
        try {
            MediaCodec mediaCodec = this.f28710n;
            if (mediaCodec != null) {
                mediaCodec.signalEndOfInputStream();
            }
        } catch (IllegalStateException e) {
            Log.e(str, "failed signalEndOfInputStream", e);
        }
        this.f28707k = true;
    }

    @Override // u3.e
    public final boolean h(long j10, boolean z4) {
        super.h(j10, z4);
        return true;
    }

    public final void j(Q0.e eVar) {
        if (!c() || this.f28702f) {
            return;
        }
        h hVar = this.f28723u;
        hVar.getClass();
        ArrayList arrayList = new ArrayList();
        Q0.e eVar2 = new Q0.e();
        eVar2.a(eVar.d, eVar.f7955c, new Rect(0, 0, hVar.f28729f, hVar.f28730g));
        eVar2.f7956f = eVar.f7956f;
        eVar2.f7957g = eVar.f7957g;
        arrayList.add(eVar2);
        hVar.b(arrayList);
        this.f28723u.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b1, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k() throws IOException {
        int i10;
        String str = this.f28700a;
        Log.v(str, "prepare>>>");
        this.f28709m = -1;
        this.f28708l = false;
        this.f28707k = false;
        StringBuilder sb2 = new StringBuilder("selectVideoCodec>>>");
        String str2 = this.f28720r;
        sb2.append(str2);
        Log.v(str, sb2.toString());
        int codecCount = MediaCodecList.getCodecCount();
        MediaCodecInfo mediaCodecInfo = null;
        for (int i11 = 0; i11 < codecCount; i11++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i11);
            if (codecInfoAt.isEncoder()) {
                String[] supportedTypes = codecInfoAt.getSupportedTypes();
                int i12 = 0;
                while (true) {
                    if (i12 >= supportedTypes.length) {
                        break;
                    }
                    if (supportedTypes[i12].equalsIgnoreCase(str2)) {
                        Log.v(str, "selectColorFormat>>>codec:" + codecInfoAt.getName() + "/" + str2);
                        try {
                            Thread.currentThread().setPriority(10);
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(str2);
                            Thread.currentThread().setPriority(5);
                            int i13 = 0;
                            while (true) {
                                int[] iArr = capabilitiesForType.colorFormats;
                                if (i13 >= iArr.length) {
                                    i10 = 0;
                                    break;
                                }
                                i10 = iArr[i13];
                                if (f28718W[0] == i10) {
                                    break;
                                } else {
                                    i13++;
                                }
                            }
                            Log.v(str, "selectColorFormat<<<colorFormat=" + Integer.toHexString(i10));
                            if (i10 > 0) {
                                mediaCodecInfo = codecInfoAt;
                                break;
                            }
                        } catch (Throwable th2) {
                            Thread.currentThread().setPriority(5);
                            throw th2;
                        }
                    }
                    i12++;
                }
            }
        }
        Log.v(str, "selectVideoCodec<<<");
        if (mediaCodecInfo == null) {
            Log.e(str, N2.g("no appropriate codec for ", str2), new Object[0]);
            return;
        }
        Log.d(str, "selected codec: " + mediaCodecInfo.getName(), new Object[0]);
        int i14 = this.f28721s;
        int i15 = this.f28722t;
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str2, i14, i15);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        int i16 = (int) (i14 * 6.25f * i15);
        Locale locale = Locale.ENGLISH;
        Log.d(str, C0644w3.i("bitrate=", i16), new Object[0]);
        mediaFormatCreateVideoFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, i16);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", 25);
        a.c cVar = Ge.a.b;
        if (this.f28726y == cVar) {
            a.C0042a c0042a = Ge.a.f3097a;
            Ge.a aVar = this.f28719V;
            if (aVar == c0042a) {
                mediaFormatCreateVideoFormat.setInteger("color-standard", 4);
            } else if (aVar == cVar) {
                mediaFormatCreateVideoFormat.setInteger("color-standard", 10);
                mediaFormatCreateVideoFormat.setInteger("color-transfer", 2);
                mediaFormatCreateVideoFormat.setInteger("color-range", 2);
            }
        }
        mediaFormatCreateVideoFormat.setFloat("i-frame-interval", 1.0f);
        Log.d(str, "format: " + mediaFormatCreateVideoFormat, new Object[0]);
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(str2);
        this.f28710n = mediaCodecCreateEncoderByType;
        mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        Surface surfaceCreateInputSurface = this.f28710n.createInputSurface();
        this.f28724w = surfaceCreateInputSurface;
        this.f28723u.f(this.f28725x, surfaceCreateInputSurface);
        this.f28710n.start();
        Log.v(str, "prepare<<<");
    }
}
