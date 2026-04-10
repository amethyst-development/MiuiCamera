package yb;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;
import xb.C3630a;
import yb.AbstractC3715c;

/* JADX INFO: renamed from: yb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3713a extends AbstractC3717e {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public C3630a f30359v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f30360w;

    @Override // yb.AbstractC3717e, yb.AbstractC3715c
    public final MediaCodec c(MediaFormat mediaFormat) throws IllegalStateException, IOException {
        return MediaCodec.createEncoderByType(mediaFormat.getString(IMediaFormat.KEY_MIME));
    }

    @Override // yb.AbstractC3715c
    public final void d(MediaCodec mediaCodec, int i10) throws IllegalStateException {
        do {
            C3718f c3718fB = this.f30359v.b();
            if (c3718fB == null || this.f30364f || this.f30367i || c3718fB.f30382c < this.f30372n || this.f30363c == null) {
                if (c3718fB != null) {
                    c3718fB.f30381a.clear();
                }
            } else if (i10 >= 0) {
                mediaCodec.getInputBuffer(i10).put(c3718fB.f30381a);
                mediaCodec.queueInputBuffer(i10, 0, c3718fB.b, c3718fB.f30382c, 0);
                return;
            }
            if (this.f30367i) {
                return;
            }
        } while (!this.f30360w);
    }

    @Override // yb.AbstractC3715c
    public final void e(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) throws IllegalStateException {
        ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(i10);
        long j10 = bufferInfo.presentationTimeUs;
        if (j10 >= this.f30372n) {
            bufferInfo.presentationTimeUs = j10 - this.f30374p;
        } else {
            bufferInfo.presentationTimeUs = (j10 - this.f30374p) + this.f30375q;
        }
        long integer = bufferInfo.presentationTimeUs - (((long) ((int) (((1000.0f / mediaCodec.getInputFormat().getInteger("sample-rate")) * 1024.0f) * 2.0f))) * 1000);
        bufferInfo.presentationTimeUs = integer;
        if (integer > this.f30365g) {
            AbstractC3715c.b bVar = this.f30376r;
            if (bVar != null) {
                bVar.f(outputBuffer, this, bufferInfo);
            }
            this.f30365g = bufferInfo.presentationTimeUs;
        }
        if (!this.f30367i) {
            mediaCodec.releaseOutputBuffer(i10, false);
        }
        long j11 = this.f30373o;
        if (j11 < 0 || bufferInfo.presentationTimeUs < j11) {
            return;
        }
        n();
    }

    @Override // yb.AbstractC3715c
    public final Surface g() {
        return null;
    }

    @Override // yb.AbstractC3715c
    public final void j() {
        super.j();
        this.f30359v.a();
    }

    @Override // yb.AbstractC3715c
    public final void k(long j10) {
        this.f30359v.a();
        super.k(j10);
    }

    @Override // yb.AbstractC3715c
    public final void l() {
        super.l();
        this.f30360w = false;
        this.f30363c.start();
    }

    @Override // yb.AbstractC3715c
    public final void m(long j10) {
        this.f30360w = true;
        super.m(j10);
    }
}
