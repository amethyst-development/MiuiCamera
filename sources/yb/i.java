package yb;

import android.media.Image;
import android.media.MediaCodec;
import android.view.Surface;
import java.nio.ByteBuffer;
import yb.AbstractC3715c;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends g {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ByteBuffer f30383a;
        public MediaCodec.BufferInfo b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ByteBuffer f30384c;
    }

    @Override // yb.AbstractC3715c
    public final void d(MediaCodec mediaCodec, int i10) {
        AbstractC3715c.b bVar = this.f30376r;
        if (bVar != null) {
            bVar.a(mediaCodec, i10);
        }
    }

    @Override // yb.AbstractC3715c
    public final void e(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        Image outputImage = mediaCodec.getOutputImage(i10);
        AbstractC3715c.b bVar = this.f30376r;
        if (bVar != null) {
            bVar.e(outputImage, this);
        }
        this.f30365g = bufferInfo.presentationTimeUs;
        if (this.f30367i) {
            return;
        }
        mediaCodec.releaseOutputBuffer(i10, false);
    }

    @Override // yb.AbstractC3715c
    public final Surface g() {
        return null;
    }
}
