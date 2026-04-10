package Oa;

import La.c;
import Oa.c;
import android.media.MediaCodec;
import android.media.MediaMuxer;
import com.android.camera.log.Log;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c.a<Long> f6170f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile LinkedBlockingQueue f6171g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6172h;

    public b(MediaMuxer mediaMuxer, c.d dVar, int i10, c.a<Long> aVar, c.a<Long> aVar2) {
        super(mediaMuxer, dVar, i10, aVar);
        this.f6171g = new LinkedBlockingQueue();
        this.f6172h = false;
        this.f6170f = aVar2;
    }

    @Override // Oa.c
    public final boolean a(c.C0068c c0068c) {
        MediaCodec.BufferInfo bufferInfo = c0068c.b;
        long j10 = bufferInfo.presentationTimeUs;
        c.d dVar = this.b;
        if (j10 > dVar.d && this.f6170f != null) {
            Log.i("AudioSampleWriterV2", "writeAudioSamples:  waitting tailOffset  Arrived ....now is " + bufferInfo.presentationTimeUs, new Object[0]);
            c.a<Long> aVar = this.f6170f;
            aVar.getClass();
            try {
                aVar.f6173a.await();
            } catch (InterruptedException e) {
                Log.w("SampleWriter", e);
            }
            long jLongValue = aVar.b.longValue();
            if (jLongValue > 0) {
                dVar.f4896k = dVar.e - jLongValue;
            }
            this.f6170f = null;
            Log.i("AudioSampleWriterV2", "writeAudioSamples:  tailOffset  Arrived ....tailOffset = " + dVar.f4896k + ",tail = " + dVar.e, new Object[0]);
        }
        if (bufferInfo.presentationTimeUs > dVar.e - dVar.f4896k) {
            bufferInfo.flags = 4;
        }
        return false;
    }

    @Override // Oa.a
    public final c.C0068c c() throws InterruptedException {
        if (this.f6172h) {
            return (c.C0068c) this.f6171g.take();
        }
        c.C0068c c0068cC = super.c();
        MediaCodec.BufferInfo bufferInfo = c0068cC.b;
        if (bufferInfo.presentationTimeUs <= this.b.f4891f && (bufferInfo.flags & 4) == 0) {
            return c0068cC;
        }
        this.f6171g.put(c0068cC);
        if (c0068cC.b.presentationTimeUs > this.b.e || c0068cC.f4887a.limit() == 0 || (c0068cC.b.flags & 4) != 0) {
            this.f6172h = true;
            Log.i("AudioSampleWriterV2", "writeAudioSamples: BUFFER_FLAG_END_OF_STREAM   Tail Arrched " + this.f6171g.size(), new Object[0]);
        }
        throw new InterruptedException("waiting tailArrived ...");
    }
}
