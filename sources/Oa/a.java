package Oa;

import A.C0589l2;
import A.C0594m2;
import A.N;
import La.c;
import Oa.c;
import V1.A;
import android.media.MediaCodec;
import android.media.MediaMuxer;
import android.util.Log;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class a extends c {
    public static final boolean e = Log.isLoggable("AUDIO_SAMPLE_WRITER", 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaMuxer f6168a;
    public final c.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6169c;
    public final c.a<Long> d;

    public a(MediaMuxer mediaMuxer, c.d dVar, int i10, c.a<Long> aVar) {
        this.f6168a = mediaMuxer;
        this.b = dVar;
        this.f6169c = i10;
        this.d = aVar;
    }

    @Override // Oa.c
    public final long b() {
        boolean z4;
        long j10;
        long j11;
        c.C0068c c0068cC;
        ByteBuffer byteBuffer;
        int i10;
        long j12;
        int i11;
        long j13;
        a aVar = this;
        int i12 = 0;
        com.android.camera.log.Log.d("AudioSampleWriter", "writeAudioSamples: E", new Object[0]);
        c.a<Long> aVar2 = aVar.d;
        try {
            aVar2.f6173a.await();
        } catch (InterruptedException e2) {
            com.android.camera.log.Log.w("SampleWriter", e2);
        }
        long jLongValue = aVar2.b.longValue();
        c.d dVar = aVar.b;
        long j14 = dVar.d;
        if (jLongValue < 0) {
            jLongValue = 0;
        }
        long j15 = j14 + jLongValue;
        long j16 = dVar.e;
        StringBuilder sb2 = new StringBuilder("writeAudioSamples: head timestamp: ");
        sb2.append(dVar.d);
        StringBuilder sbJ = N.j("AudioSampleWriter", C0594m2.c(j15, ":", sb2), new Object[0], "writeAudioSamples: tail timestamp: ");
        sbJ.append(dVar.e);
        com.android.camera.log.Log.d("AudioSampleWriter", C0594m2.c(j16, ":", sbJ), new Object[0]);
        long j17 = -1;
        boolean z7 = false;
        boolean z10 = false;
        long j18 = 0;
        long j19 = 0;
        while (!z7) {
            boolean z11 = e;
            if (z11) {
                com.android.camera.log.Log.d("AudioSampleWriter", "writeAudioSamples: take: E", new Object[i12]);
            }
            try {
                c0068cC = c();
                if (z11) {
                    z4 = z7;
                    com.android.camera.log.Log.d("AudioSampleWriter", "writeAudioSamples: take: X", new Object[i12]);
                } else {
                    z4 = z7;
                }
            } catch (InterruptedException unused) {
                z4 = z7;
                j10 = j16;
                j11 = 0;
                if (z11) {
                    com.android.camera.log.Log.d("AudioSampleWriter", "writeAudioSamples: take: meet interrupted exception", new Object[0]);
                }
            }
            if (aVar.a(c0068cC)) {
                j10 = j16;
                j11 = 0;
                aVar = this;
                z7 = z4;
                j16 = j10;
                i12 = 0;
            } else {
                ByteBuffer byteBuffer2 = c0068cC.f4887a;
                MediaCodec.BufferInfo bufferInfo = c0068cC.b;
                long j20 = bufferInfo.presentationTimeUs;
                if (j20 < j15 || j17 >= j20 - j18) {
                    j10 = j16;
                    byteBuffer = byteBuffer2;
                    i10 = 4;
                    j12 = 0;
                } else {
                    if (!z10) {
                        dVar.f4893h = j20 - dVar.d;
                        if (z11) {
                            com.android.camera.log.Log.d("AudioSampleWriter", A.c(j20, "writeAudioSamples: first audio sample timestamp: "), new Object[0]);
                        }
                        j18 = j20;
                        z10 = true;
                    }
                    long j21 = bufferInfo.presentationTimeUs;
                    j10 = j16;
                    if (j21 < j16) {
                        long j22 = dVar.f4902q;
                        j12 = 0;
                        if (j22 <= 0 || j21 - j18 <= j22) {
                            bufferInfo.presentationTimeUs = j21 - j18;
                            byteBuffer = byteBuffer2;
                            aVar.f6168a.writeSampleData(aVar.f6169c, byteBuffer, bufferInfo);
                            long j23 = bufferInfo.presentationTimeUs;
                            if (z11) {
                                StringBuilder sb3 = new StringBuilder("writeAudioSamples: audio sample timestamp: ");
                                j13 = j21;
                                sb3.append(bufferInfo.presentationTimeUs + j18);
                                com.android.camera.log.Log.d("AudioSampleWriter", sb3.toString(), new Object[0]);
                            } else {
                                j13 = j21;
                            }
                            j17 = j23;
                            j19 = j13;
                            i10 = 4;
                        } else {
                            byteBuffer = byteBuffer2;
                            i11 = 0;
                        }
                    } else {
                        byteBuffer = byteBuffer2;
                        i11 = 0;
                        j12 = 0;
                    }
                    if (z11) {
                        com.android.camera.log.Log.d("AudioSampleWriter", "writeAudioSamples: stop writing as reaching the ending timestamp", new Object[i11]);
                    }
                    i10 = 4;
                    bufferInfo.flags = 4;
                }
                z7 = byteBuffer.limit() == 0 || (i10 & bufferInfo.flags) != 0;
                aVar = this;
                j16 = j10;
                i12 = 0;
            }
        }
        StringBuilder sbC = C0589l2.c(j17, "writeAudioSamples: X: duration: ", ",firstFramePTS = ");
        sbC.append(j18);
        com.android.camera.log.Log.i("AudioSampleWriter", C0594m2.c(j19, ",lastFramePTS = ", sbC), new Object[0]);
        com.android.camera.log.Log.i("AudioSampleWriter", "writeAudioSamples: X: offset: " + dVar.f4893h, new Object[0]);
        dVar.f4901p.clear();
        return j17;
    }

    public c.C0068c c() throws InterruptedException {
        return (c.C0068c) this.b.f4901p.take();
    }
}
