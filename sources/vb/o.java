package vb;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.android.camera.log.Log;
import java.nio.ByteBuffer;
import yb.AbstractC3715c;
import yb.AbstractC3717e;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements AbstractC3715c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f29337a;

    public o(n nVar) {
        this.f29337a = nVar;
    }

    @Override // yb.AbstractC3715c.b
    public final void b() {
        this.f29337a.a(90005);
    }

    @Override // yb.AbstractC3715c.b
    public final void c(AbstractC3715c abstractC3715c) {
        Log.d("CED_CinemaMp4Recorder", "onStop " + abstractC3715c.b, new Object[0]);
    }

    @Override // yb.AbstractC3715c.b
    public final void d(MediaFormat mediaFormat, AbstractC3715c abstractC3715c) {
        n nVar = this.f29337a;
        if (abstractC3715c == nVar.f29318i) {
            q qVar = nVar.e;
            boolean z4 = qVar.f29356t;
            boolean z7 = nVar.f29332w;
            mediaFormat.setInteger("xiaomi-video-file-type", (z4 && z7) ? 2 : z7 ? 1 : z4 ? 4 : qVar.f29357u ? 5 : 0);
            mediaFormat.setInteger("xiaomi-video-cinematic-edit", 1);
            mediaFormat.setInteger("xiaomi-video-file-flag", 2);
            mediaFormat.setInteger("vendor.xiaomi-ext-track-type-mode.value", 1);
            mediaFormat.setInteger("vendor.qti-ext-encoding-mode.value", 2);
            n nVar2 = this.f29337a;
            nVar2.f29320k = nVar2.f29316g.addTrack(mediaFormat);
            Log.d("CED_CinemaMp4Recorder", " mediaMuxer.addTrack   videoTackIDDepth = " + this.f29337a.f29320k, new Object[0]);
        } else if (abstractC3715c == nVar.f29319j) {
            mediaFormat.setInteger("vendor.xiaomi-ext-track-type-mode.value", 0);
            n nVar3 = this.f29337a;
            nVar3.f29321l = nVar3.f29316g.addTrack(mediaFormat);
            Log.d("CED_CinemaMp4Recorder", " mediaMuxer.addTrack   videoTackIDSharp = " + this.f29337a.f29321l, new Object[0]);
        }
        n nVar4 = this.f29337a;
        if (abstractC3715c == nVar4.f29318i || abstractC3715c == nVar4.f29319j) {
            synchronized (nVar4.f29335z) {
                try {
                    if (!nVar4.c() || nVar4.f29317h) {
                        while (!nVar4.f29317h) {
                            try {
                                Log.d("CED_CinemaMp4Recorder", " depthMediaMuxer  waiting other track  to ready", new Object[0]);
                                nVar4.f29335z.wait();
                                Log.d("CED_CinemaMp4Recorder", " depthMediaMuxer  has started", new Object[0]);
                            } catch (InterruptedException e) {
                                Log.w("CED_CinemaMp4Recorder", "depth waiting TrackReady failed", e);
                                Thread.currentThread().interrupt();
                            }
                        }
                    } else {
                        try {
                            nVar4.f29316g.start();
                            nVar4.f29317h = true;
                            Log.d("CED_CinemaMp4Recorder", " depthMediaMuxer  start", new Object[0]);
                        } catch (IllegalStateException e2) {
                            Log.w("CED_CinemaMp4Recorder", " depthMediaMuxer started error", e2);
                            nVar4.a(90002);
                        }
                        nVar4.f29335z.notifyAll();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // yb.AbstractC3715c.b
    public final void f(ByteBuffer byteBuffer, AbstractC3717e abstractC3717e, MediaCodec.BufferInfo bufferInfo) {
        n nVar = this.f29337a;
        if (abstractC3717e != nVar.f29318i || !nVar.c()) {
            if (abstractC3717e == nVar.f29319j && nVar.c()) {
                nVar.f(nVar.f29316g, nVar.f29321l, byteBuffer, bufferInfo);
                return;
            }
            return;
        }
        nVar.f(nVar.f29316g, nVar.f29320k, byteBuffer, bufferInfo);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
        byteBufferAllocate.putFloat(1.0f);
        byteBufferAllocate.putFloat(2.0f);
        byteBufferAllocate.putFloat(3.0f);
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        bufferInfo2.set(0, byteBufferAllocate.limit(), bufferInfo.presentationTimeUs, 1);
        nVar.f(nVar.f29316g, nVar.f29322m, byteBufferAllocate, bufferInfo2);
    }

    @Override // yb.AbstractC3715c.b
    public final void g(MediaFormat mediaFormat) {
        Log.d("CED_CinemaMp4Recorder", " onConfigSuccess  outMediaFormat = " + mediaFormat, new Object[0]);
    }
}
