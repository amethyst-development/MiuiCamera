package yb;

import A.W;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import com.android.camera.log.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import yb.AbstractC3715c;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends AbstractC3717e {
    @Override // yb.AbstractC3715c
    public final void d(MediaCodec mediaCodec, int i10) {
    }

    @Override // yb.AbstractC3715c
    public final void e(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(i10);
        AbstractC3715c.b bVar = this.f30376r;
        if (bVar != null) {
            bVar.f(outputBuffer, this, bufferInfo);
        }
        this.f30365g = bufferInfo.presentationTimeUs;
        if (this.f30367i) {
            return;
        }
        mediaCodec.releaseOutputBuffer(i10, false);
    }

    @Override // yb.AbstractC3715c
    public final Surface g() {
        Surface surface = this.e;
        String str = this.b;
        String str2 = this.f30362a;
        if (surface != null) {
            this.f30363c.setInputSurface(surface);
            Log.d(str2, str + " init setInputSurface " + this.e, new Object[0]);
        } else {
            this.e = this.f30363c.createInputSurface();
            Log.d(str2, str + " init createInputSurface " + this.e, new Object[0]);
        }
        return this.e;
    }

    @Override // yb.AbstractC3715c
    public final void l() {
        super.l();
        Bundle bundle = new Bundle();
        bundle.putInt("drop-input-frames", 0);
        this.f30363c.setParameters(bundle);
    }

    public final void o(MediaFormat mediaFormat) throws IOException, RuntimeException {
        f(mediaFormat, 1);
        if (this.f30363c.getSupportedVendorParameters().contains("vendor.mtk.venc.output.stream.info.is-single-nal")) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("vendor.mtk.venc.output.stream.info.is-single-nal");
            this.f30363c.subscribeToVendorParameters(arrayList);
            Log.d(this.f30362a, W.h(new StringBuilder(), this.b, " subscribeToVendorParameters vendor.mtk.venc.output.stream.info.is-single-nal"), new Object[0]);
        }
        this.f30363c.start();
    }
}
