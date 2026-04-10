package vb;

import android.media.Image;
import android.media.MediaCodec;
import com.android.camera.log.Log;
import com.android.camera.module.video.x;
import java.nio.ByteBuffer;
import yb.AbstractC3715c;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements AbstractC3715c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f29261a;

    public h(k kVar) {
        this.f29261a = kVar;
    }

    @Override // yb.AbstractC3715c.b
    public final void a(MediaCodec mediaCodec, int i10) {
        synchronized (this.f29261a.f29279Q) {
            try {
                if (this.f29261a.f29279Q.f30383a != null) {
                    ByteBuffer inputBuffer = mediaCodec.getInputBuffer(i10);
                    inputBuffer.clear();
                    if (inputBuffer.remaining() < this.f29261a.f29279Q.f30383a.remaining()) {
                        Log.w(this.f29261a.f29289f, "May cause BufferOverflowException!, codecInputBuffer: limit=" + inputBuffer.limit() + ",capacity=" + inputBuffer.capacity() + ",position=" + inputBuffer.position() + ",remaining=" + inputBuffer.remaining() + ",videoThumbnailInputBuffer: limit=" + this.f29261a.f29279Q.f30383a.limit() + ",capacity=" + this.f29261a.f29279Q.f30383a.capacity() + ",position=" + this.f29261a.f29279Q.f30383a.position() + ",remaining=" + this.f29261a.f29279Q.f30383a.remaining(), new Object[0]);
                        this.f29261a.f29279Q.f30383a.clear();
                        this.f29261a.f29279Q.b = null;
                        return;
                    }
                    inputBuffer.put(this.f29261a.f29279Q.f30383a);
                    this.f29261a.f29279Q.f30383a.clear();
                }
                MediaCodec.BufferInfo bufferInfo = this.f29261a.f29279Q.b;
                if (bufferInfo != null) {
                    mediaCodec.queueInputBuffer(i10, 0, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
                    this.f29261a.f29279Q.b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // yb.AbstractC3715c.b
    public final void e(Image image, yb.i iVar) {
        Pd.a aVar = this.f29261a.d;
        if (aVar != null) {
            ((x) aVar.f7933a).f15817j.c(image);
        }
        iVar.m(0L);
    }
}
