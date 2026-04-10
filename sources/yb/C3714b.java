package yb;

import android.media.MediaCodec;
import android.media.MediaFormat;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import yb.AbstractC3715c;

/* JADX INFO: renamed from: yb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3714b extends MediaCodec.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC3715c f30361a;

    public C3714b(AbstractC3715c abstractC3715c) {
        this.f30361a = abstractC3715c;
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(@NonNull MediaCodec mediaCodec, @NonNull MediaCodec.CodecException codecException) {
        AbstractC3715c.b bVar = this.f30361a.f30376r;
        if (bVar != null) {
            bVar.b();
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(@NonNull MediaCodec mediaCodec, int i10) {
        if (this.f30361a.f30367i) {
            return;
        }
        synchronized (this.f30361a.f30369k) {
            AbstractC3715c abstractC3715c = this.f30361a;
            if (abstractC3715c.f30363c != null && !abstractC3715c.f30367i) {
                try {
                    this.f30361a.d(mediaCodec, i10);
                } catch (IllegalStateException unused) {
                    AbstractC3715c.b bVar = this.f30361a.f30376r;
                    if (bVar != null) {
                        bVar.b();
                    }
                }
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(@NonNull MediaCodec mediaCodec, int i10, @NonNull MediaCodec.BufferInfo bufferInfo) {
        MediaFormat mediaFormat;
        synchronized (this.f30361a.f30369k) {
            try {
                AbstractC3715c abstractC3715c = this.f30361a;
                if (abstractC3715c.f30363c != null && !abstractC3715c.f30367i) {
                    AbstractC3715c.a(this.f30361a, mediaCodec, i10, bufferInfo);
                }
                AbstractC3715c abstractC3715c2 = this.f30361a;
                if (abstractC3715c2.f30370l != null && (mediaFormat = abstractC3715c2.d) != null) {
                    long integer = (abstractC3715c2.f30371m - abstractC3715c2.f30374p) - ((long) ((1000000 / mediaFormat.getInteger("frame-rate", 30)) * 2));
                    Log.d(this.f30361a.f30362a, " onOutputBufferAvailable pts = " + bufferInfo.presentationTimeUs + ", dyTimePause = " + (integer - bufferInfo.presentationTimeUs), new Object[0]);
                    if (bufferInfo.presentationTimeUs >= integer) {
                        AbstractC3715c abstractC3715c3 = this.f30361a;
                        abstractC3715c3.f30378t.removeCallbacksAndMessages(abstractC3715c3.f30370l);
                        this.f30361a.f30370l.apply(0);
                        AbstractC3715c abstractC3715c4 = this.f30361a;
                        abstractC3715c4.f30370l = null;
                        Log.d(abstractC3715c4.f30362a, " onOutputBufferAvailable notify mOnPauseCallback ", new Object[0]);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(@NonNull MediaCodec mediaCodec, @NonNull MediaFormat mediaFormat) {
        StringBuilder sb2 = new StringBuilder();
        AbstractC3715c abstractC3715c = this.f30361a;
        sb2.append(abstractC3715c.b);
        sb2.append(" onOutFormatChanged  ");
        sb2.append(mediaFormat);
        Log.d(abstractC3715c.f30362a, sb2.toString(), new Object[0]);
        AbstractC3715c.b bVar = abstractC3715c.f30376r;
        if (bVar != null) {
            bVar.d(mediaFormat, abstractC3715c);
        }
    }
}
