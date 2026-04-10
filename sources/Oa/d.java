package Oa;

import A.C0594m2;
import A.O;
import La.c;
import Oa.c;
import android.media.MediaCodec;
import android.media.MediaMuxer;
import android.util.Log;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class d extends c {
    public static final boolean e = Log.isLoggable("VIDEO_SAMPLE_WRITER", 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaMuxer f6174a;
    public final c.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6175c;
    public c.a<Long> d;

    public d(MediaMuxer mediaMuxer, c.d dVar, int i10, c.a<Long> aVar) {
        this.f6174a = mediaMuxer;
        this.b = dVar;
        this.f6175c = i10;
        this.d = aVar;
    }

    public static void c(String str) {
        if (e) {
            com.android.camera.log.Log.d("VideoSampleWriter", str, new Object[0]);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x008a, code lost:
    
        r23 = r11;
        r13 = r15;
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b0  */
    @Override // Oa.c
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long b() {
        long j10;
        long j11;
        boolean z4;
        boolean z7;
        long j12;
        c.C0068c c0068cE;
        MediaCodec.BufferInfo bufferInfo;
        ByteBuffer byteBuffer;
        long j13;
        boolean z10;
        long j14;
        int i10;
        d dVar = this;
        int i11 = 0;
        com.android.camera.log.Log.d("VideoSampleWriter", "writeVideoSamples: E", new Object[0]);
        c.d dVar2 = dVar.b;
        long j15 = dVar2.d;
        long j16 = dVar2.e;
        long j17 = dVar2.f4891f;
        int i12 = dVar2.f4899n;
        StringBuilder sb2 = new StringBuilder("writeVideoSamples: head timestamp: ");
        sb2.append(dVar2.d);
        com.android.camera.log.Log.i("VideoSampleWriter", C0594m2.c(j15, ":", sb2), new Object[0]);
        StringBuilder sb3 = new StringBuilder("writeVideoSamples: snap timestamp: ");
        sb3.append(dVar2.f4891f);
        com.android.camera.log.Log.i("VideoSampleWriter", C0594m2.c(j17, ":", sb3), new Object[0]);
        StringBuilder sb4 = new StringBuilder("writeVideoSamples: tail timestamp: ");
        sb4.append(dVar2.e);
        com.android.camera.log.Log.i("VideoSampleWriter", C0594m2.c(j16, ":", sb4), new Object[0]);
        com.android.camera.log.Log.i("VideoSampleWriter", O.c(new StringBuilder("writeVideoSamples: curr filterId: "), dVar2.f4899n, i12, ":"), new Object[0]);
        long j18 = -1;
        boolean z11 = false;
        boolean z12 = false;
        long j19 = 0;
        long j20 = 0;
        while (true) {
            if (z11) {
                break;
            }
            c("writeVideoSamples: take: E");
            try {
                c0068cE = e();
                c("writeVideoSamples: take: X");
            } catch (InterruptedException e2) {
                j10 = j15;
                j11 = j18;
                z4 = z11;
                z7 = z12;
                j12 = j19;
                if (e) {
                    com.android.camera.log.Log.e("VideoSampleWriter", "writeVideoSamples: take: meet interrupted exception", e2);
                }
            }
            if (c0068cE == null) {
                com.android.camera.log.Log.e("VideoSampleWriter", "sample null return", new Object[i11]);
                break;
            }
            c("writeVideoSamples: livePhotoResult " + c0068cE.f4888c);
            if (!dVar.a(c0068cE)) {
                bufferInfo = c0068cE.b;
                long j21 = bufferInfo.presentationTimeUs;
                if (j21 <= 0 || j21 >= j15) {
                    z4 = z11;
                    int i13 = bufferInfo.flags;
                    int i14 = i13 & 1;
                    byteBuffer = c0068cE.f4887a;
                    if (i14 == 0 && !z12 && j21 < j16 && ((i13 & 4) == 0 || byteBuffer.limit() != 0)) {
                        c("writeVideoSamples: drop non-key frame sample timestamp: " + bufferInfo.presentationTimeUs);
                        j10 = j15;
                        j11 = j18;
                        z7 = z12;
                        j12 = j19;
                        dVar = this;
                        j19 = j12;
                        z11 = z4;
                        j15 = j10;
                        i11 = 0;
                        z12 = z7;
                        j18 = j11;
                    } else {
                        if (byteBuffer.limit() == 0 || (bufferInfo.flags & 4) != 0) {
                            break;
                        }
                        long j22 = j18;
                        long j23 = bufferInfo.presentationTimeUs;
                        if (j23 >= j15) {
                            z10 = z12;
                            j14 = j19;
                            if (j22 < j23 - j14) {
                                if (z10) {
                                    j19 = j14;
                                    z12 = z10;
                                } else {
                                    long j24 = j23 - dVar2.d;
                                    dVar2.f4893h = j24;
                                    c.a<Long> aVar = dVar.d;
                                    if (aVar != null) {
                                        aVar.b = Long.valueOf(j24);
                                        aVar.f6173a.countDown();
                                        dVar.d = null;
                                    }
                                    c("writeVideoSamples: first video sample timestamp: " + j23);
                                    j19 = j23;
                                    z12 = true;
                                }
                                long j25 = bufferInfo.presentationTimeUs;
                                if (j25 < j16) {
                                    long j26 = dVar2.f4902q;
                                    if (j26 <= 0 || j25 - j19 <= j26) {
                                        bufferInfo.presentationTimeUs = j25 - j19;
                                        dVar.f6174a.writeSampleData(dVar.f6175c, byteBuffer, bufferInfo);
                                        long j27 = bufferInfo.presentationTimeUs;
                                        StringBuilder sb5 = new StringBuilder("writeVideoSamples: video sample timestamp: ");
                                        j13 = j15;
                                        sb5.append(bufferInfo.presentationTimeUs + j19);
                                        c(sb5.toString());
                                        j20 = j25;
                                        j18 = j27;
                                        i10 = 4;
                                        z11 = byteBuffer.limit() == 0 || (bufferInfo.flags & i10) != 0 || bufferInfo.presentationTimeUs >= dVar2.e;
                                        dVar = this;
                                        j15 = j13;
                                        i11 = 0;
                                    }
                                }
                                j13 = j15;
                                c("writeVideoSamples: stop writing as reaching the ending timestamp");
                                i10 = 4;
                                bufferInfo.flags = 4;
                                j18 = j22;
                                if (byteBuffer.limit() == 0) {
                                    dVar = this;
                                    j15 = j13;
                                    i11 = 0;
                                }
                            } else {
                                j13 = j15;
                            }
                        } else {
                            j13 = j15;
                            z10 = z12;
                            j14 = j19;
                        }
                        i10 = 4;
                        j19 = j14;
                        z12 = z10;
                        j18 = j22;
                        if (byteBuffer.limit() == 0) {
                        }
                    }
                }
            }
            j10 = j15;
            j11 = j18;
            z4 = z11;
            z7 = z12;
            j12 = j19;
            dVar = this;
            j19 = j12;
            z11 = z4;
            j15 = j10;
            i11 = 0;
            z12 = z7;
            j18 = j11;
        }
        long j28 = j18;
        long j29 = j19;
        com.android.camera.log.Log.i("VideoSampleWriter", dVar2 + " writeVideoSamples: EOF  ," + dVar2, new Object[0]);
        com.android.camera.log.Log.i("VideoSampleWriter", dVar2 + " writeVideoSamples: EOF  , PTS= " + bufferInfo.presentationTimeUs + ",flags = " + bufferInfo.flags + ",data = " + byteBuffer.limit(), new Object[0]);
        dVar2.f4892g = Math.max(0L, dVar2.f4891f - j29);
        long j30 = j20;
        dVar2.f4896k = j16 - j30;
        d();
        com.android.camera.log.Log.i("VideoSampleWriter", "writeVideoSamples: cover frame timestamp: " + dVar2.f4892g, new Object[0]);
        StringBuilder sb6 = new StringBuilder("writeVideoSamples: X: duration: ");
        long j31 = j28;
        sb6.append(j31);
        sb6.append(",firstFramePTS = ");
        sb6.append(j29);
        sb6.append(",lastFramePTS = ");
        sb6.append(j30);
        com.android.camera.log.Log.i("VideoSampleWriter", sb6.toString(), new Object[0]);
        com.android.camera.log.Log.i("VideoSampleWriter", "writeVideoSamples: X: offset: " + dVar2.f4893h, new Object[0]);
        return j31;
    }

    public void d() {
        com.android.camera.log.Log.i("VideoSampleWriter", "onWriterEnd", new Object[0]);
        c.a<Long> aVar = this.d;
        c.d dVar = this.b;
        if (aVar != null) {
            aVar.b = Long.valueOf(dVar.f4893h);
            aVar.f6173a.countDown();
            this.d = null;
        }
        dVar.f4901p.clear();
    }

    public c.C0068c e() throws InterruptedException {
        return (c.C0068c) this.b.f4901p.take();
    }
}
