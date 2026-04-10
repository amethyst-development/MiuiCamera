package vb;

import A.M;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import com.android.camera.log.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;
import yb.AbstractC3715c;
import yb.AbstractC3717e;
import yb.C3718f;
import yb.i;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements AbstractC3715c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f29263a;

    public j(k kVar) {
        this.f29263a = kVar;
    }

    @Override // yb.AbstractC3715c.b
    public final void b() {
        k kVar = this.f29263a;
        kVar.getClass();
        try {
            kVar.t(null, 0L);
        } catch (Exception e) {
            Log.w(kVar.f29289f, "stopRecord err", e);
        }
        kVar.a(90005);
    }

    @Override // yb.AbstractC3715c.b
    public final void c(AbstractC3715c abstractC3715c) {
        Log.d(this.f29263a.f29289f, "onStop " + abstractC3715c.b, new Object[0]);
    }

    @Override // yb.AbstractC3715c.b
    public final void d(MediaFormat mediaFormat, AbstractC3715c abstractC3715c) {
        MediaMuxer mediaMuxer;
        k kVar = this.f29263a;
        if (abstractC3715c == kVar.f29294k) {
            q qVar = kVar.e;
            mediaFormat.setInteger("xiaomi-video-file-type", qVar.f29356t ? 4 : qVar.f29357u ? 5 : 0);
            k kVar2 = this.f29263a;
            if (kVar2.f29297n < 0) {
                kVar2.f29267D = w.e() - this.f29263a.f29267D;
            }
            Nf.j jVar = this.f29263a.f29306w;
            if (jVar != null && ((n) jVar.f5872a).f29332w) {
                mediaFormat.setInteger("xiaomi-video-cinematic-edit", 0);
                mediaFormat.setInteger("xiaomi-video-file-flag", 1);
            }
            this.f29263a.f29299p = mediaFormat;
        } else if (abstractC3715c == kVar.f29295l) {
            if (kVar.f29306w != null) {
                Log.d("CED_CinemaMp4Recorder", "onAudioFormatChanged " + mediaFormat, new Object[0]);
            }
            this.f29263a.f29300q = mediaFormat;
        }
        this.f29263a.d();
        k kVar3 = this.f29263a;
        Log.d(kVar3.f29289f, " startMuxer  mMediaMuxerStart = " + kVar3.f29292i, new Object[0]);
        synchronized (kVar3.f29272I) {
            while (!kVar3.h()) {
                try {
                    kVar3.f29272I.wait();
                } catch (InterruptedException e) {
                    Log.w(kVar3.f29289f, "waiting video track err", e);
                    Thread.currentThread().interrupt();
                }
            }
        }
        synchronized (kVar3.f29272I) {
            try {
                if (kVar3.h() && !kVar3.f29292i && (mediaMuxer = kVar3.f29291h) != null) {
                    mediaMuxer.start();
                    kVar3.f29292i = true;
                    kVar3.f29265B = true;
                    if (kVar3.f29282T != null && kVar3.f29281S) {
                        kVar3.f29283U = false;
                        kVar3.f29282T.start();
                    }
                    kVar3.f29272I.notifyAll();
                    Log.d(kVar3.f29289f, " startMuxer  mMediaMuxerStart = " + kVar3.f29292i + ",videoTrack = " + kVar3.f29297n + ",audioTrack = " + kVar3.f29298o, new Object[0]);
                }
            } catch (IllegalStateException e2) {
                Log.w(kVar3.f29289f, "MediaMuxer start failed", e2);
                kVar3.a(90002);
            } finally {
            }
        }
    }

    @Override // yb.AbstractC3715c.b
    public final void f(ByteBuffer byteBuffer, AbstractC3717e abstractC3717e, MediaCodec.BufferInfo bufferInfo) {
        k kVar = this.f29263a;
        if (abstractC3717e != kVar.f29294k || !kVar.f29292i || bufferInfo.presentationTimeUs <= 0) {
            k kVar2 = this.f29263a;
            if (abstractC3717e == kVar2.f29295l && kVar2.f29292i && bufferInfo.presentationTimeUs > 0) {
                k kVar3 = this.f29263a;
                if (!kVar3.f29288Z) {
                    kVar3.u(byteBuffer, bufferInfo);
                    return;
                }
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
                byteBufferAllocateDirect.put(byteBuffer);
                try {
                    this.f29263a.f29285W.put(new C3718f(byteBufferAllocateDirect, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo));
                } catch (InterruptedException e) {
                    Log.d(this.f29263a.f29289f, "onOutputBufferDequeue put mAudioOutputMediaBufferQueue err", e);
                    Thread.currentThread().interrupt();
                }
                this.f29263a.f29286X.obtainMessage(258).sendToTarget();
                return;
            }
            return;
        }
        final k kVar4 = this.f29263a;
        if (kVar4.f29280R) {
            boolean z4 = (bufferInfo.flags & 1) != 0;
            if (kVar4.f29279Q.f30384c == null) {
                i.a aVar = new i.a();
                kVar4.f29279Q = aVar;
                aVar.f30384c = ByteBuffer.allocate(byteBuffer.capacity());
                kVar4.f29279Q.f30384c.clear();
                kVar4.f29279Q.f30384c.put(byteBuffer);
                kVar4.f29279Q.f30384c.position(bufferInfo.offset);
                kVar4.f29279Q.f30384c.limit(bufferInfo.offset + bufferInfo.size);
                byteBuffer.rewind();
            }
            if (z4) {
                i.a aVar2 = kVar4.f29279Q;
                if (aVar2.f30383a == null) {
                    aVar2.f30383a = ByteBuffer.allocate(byteBuffer.capacity());
                    kVar4.f29279Q.f30383a.clear();
                    kVar4.f29279Q.f30383a.put(byteBuffer);
                    kVar4.f29279Q.f30383a.position(bufferInfo.offset);
                    kVar4.f29279Q.f30383a.limit(bufferInfo.offset + bufferInfo.size);
                    kVar4.f29279Q.b = bufferInfo;
                    byteBuffer.rewind();
                    kVar4.f29278P.submit(new Callable() { // from class: vb.e
                        @Override // java.util.concurrent.Callable
                        public final Object call() throws IOException {
                            k kVar5 = kVar4;
                            String strF = w.f(kVar5.e.f29343g);
                            int width = kVar5.e.f29347k.getWidth();
                            int height = kVar5.e.f29347k.getHeight();
                            if (height > 1080) {
                                width = (width * 1080) / height;
                                height = 1080;
                            }
                            StringBuilder sbH = M.h("initVideoThumbnail,videoMimeType: ", strF, ", width: ", width, ", height: ");
                            sbH.append(height);
                            Log.d(kVar5.f29289f, sbH.toString(), new Object[0]);
                            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(strF, width, height);
                            mediaFormatCreateVideoFormat.setInteger("color-format", 2135033992);
                            mediaFormatCreateVideoFormat.setByteBuffer("csd-0", kVar5.f29279Q.f30384c);
                            yb.i iVar = new yb.i("VideoThumbnail");
                            kVar5.f29296m = iVar;
                            iVar.f30379u = 0;
                            yb.i iVar2 = kVar5.f29296m;
                            iVar2.f30376r = kVar5.f29305v;
                            iVar2.f(mediaFormatCreateVideoFormat, 0);
                            iVar2.f30363c.start();
                            return Boolean.TRUE;
                        }
                    });
                }
            }
        }
        k kVar5 = this.f29263a;
        if (!kVar5.f29288Z) {
            k.c(kVar5, byteBuffer, bufferInfo);
            return;
        }
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(bufferInfo.size);
        byteBufferAllocateDirect2.put(byteBuffer);
        try {
            this.f29263a.f29284V.put(new C3718f(byteBufferAllocateDirect2, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo));
        } catch (InterruptedException e2) {
            Log.d(this.f29263a.f29289f, "onOutputBufferDequeue put mVideoOutputMediaBufferQueue err", e2);
            Thread.currentThread().interrupt();
        }
        this.f29263a.f29286X.obtainMessage(257).sendToTarget();
    }

    @Override // yb.AbstractC3715c.b
    public final void g(MediaFormat mediaFormat) {
        Log.d(this.f29263a.f29289f, " onConfigSuccess  outMediaFormat = " + mediaFormat, new Object[0]);
    }
}
