package Oa;

import La.c;
import Oa.c;
import android.media.MediaCodec;
import android.media.MediaMuxer;
import com.android.camera.log.Log;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c.a<Long> f6176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile LinkedBlockingQueue f6177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6179i;

    public e(MediaMuxer mediaMuxer, c.d dVar, int i10, c.a<Long> aVar, c.a<Long> aVar2) {
        super(mediaMuxer, dVar, i10, aVar);
        this.f6177g = new LinkedBlockingQueue();
        this.f6178h = false;
        this.f6179i = false;
        this.f6176f = aVar2;
    }

    @Override // Oa.c
    public final boolean a(c.C0068c c0068c) {
        c.d dVar = this.b;
        if (dVar.f4896k < 0 || c0068c.f4887a.limit() == 0) {
            return false;
        }
        MediaCodec.BufferInfo bufferInfo = c0068c.b;
        if ((bufferInfo.flags & 4) != 0) {
            return false;
        }
        long j10 = bufferInfo.presentationTimeUs;
        long j11 = dVar.e;
        return j10 < j11 && j11 - j10 <= dVar.f4896k;
    }

    @Override // Oa.d
    public final void d() {
        super.d();
        c.a<Long> aVar = this.f6176f;
        if (aVar != null) {
            c.d dVar = this.b;
            aVar.b = Long.valueOf(dVar.e - dVar.f4896k);
            aVar.f6173a.countDown();
            Log.i("VideoSampleWriterV2", "onWriterEnd: mVideoTailFrameArrivedNotifier  " + dVar.f4896k, new Object[0]);
            this.f6176f = null;
        }
    }

    @Override // Oa.d
    public final c.C0068c e() throws InterruptedException {
        if (this.f6178h) {
            return (c.C0068c) this.f6177g.take();
        }
        c.C0068c c0068cE = super.e();
        MediaCodec.BufferInfo bufferInfo = c0068cE.b;
        if ((bufferInfo.flags & 1) != 0) {
            this.f6179i = true;
        }
        long j10 = bufferInfo.presentationTimeUs;
        if (j10 <= this.b.f4891f && j10 != 0) {
            return c0068cE;
        }
        this.f6177g.put(c0068cE);
        d.c(this.b + " takeSample: samplesTails put sample " + c0068cE.b.presentationTimeUs + ",size = " + c0068cE.b.size + ",flags = " + c0068cE.b.flags);
        if ((this.f6179i && (c0068cE.f4887a.limit() == 0 || (c0068cE.b.flags & 4) != 0)) || c0068cE.b.presentationTimeUs >= this.b.e) {
            this.f6178h = true;
            this.f6177g.put(c.C0068c.d);
            Log.i("VideoSampleWriterV2", this.b + "writeVideoSamples: BUFFER_FLAG_END_OF_STREAM   Tail Arrched pts= " + c0068cE.b.presentationTimeUs + ",size = " + c0068cE.b.size + ",flags = " + c0068cE.b.flags + " ," + this.b, new Object[0]);
        }
        throw new InterruptedException("waiting tailArrived ...");
    }
}
