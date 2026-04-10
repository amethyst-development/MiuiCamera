package Ha;

import A3.H2;
import Ha.d;
import Ha.i;
import android.media.MediaCodec;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends d {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final MediaCodecList f3379i0 = new MediaCodecList(0);

    public class a extends d.AbstractC0046d {
        public a() {
            super(f.this);
        }

        @Override // android.media.MediaCodec.Callback
        public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
            f fVar = f.this;
            if (mediaCodec != fVar.f3348f) {
                return;
            }
            if (!"image/vnd.android.heic".equals(mediaFormat.getString(IMediaFormat.KEY_MIME))) {
                mediaFormat.setString(IMediaFormat.KEY_MIME, "image/vnd.android.heic");
                mediaFormat.setInteger("width", fVar.f3356k);
                mediaFormat.setInteger("height", fVar.f3357l);
                if (fVar.f3363r) {
                    mediaFormat.setInteger("tile-width", fVar.f3358m);
                    mediaFormat.setInteger("tile-height", fVar.f3359n);
                    mediaFormat.setInteger("grid-rows", fVar.f3360o);
                    mediaFormat.setInteger("grid-cols", fVar.f3361p);
                }
            }
            i.c cVar = fVar.f3352h;
            if (cVar.f3409a) {
                return;
            }
            g gVar = cVar.b;
            if (gVar.f3401j != null) {
                cVar.a(new IllegalStateException("Output format changed after muxer started"));
                return;
            }
            try {
                gVar.f3396c = mediaFormat.getInteger("grid-rows") * mediaFormat.getInteger("grid-cols");
            } catch (ClassCastException | NullPointerException unused) {
                gVar.f3396c = 1;
            }
            gVar.f3401j = new int[gVar.e];
            int i10 = gVar.d;
            if (i10 > 0) {
                H2.m(i10, "setting rotation: ", "WriterBase");
                gVar.f3398g.setOrientationHint(i10);
            }
            int i11 = 0;
            while (i11 < gVar.f3401j.length) {
                mediaFormat.setInteger("is-default", i11 == 0 ? 1 : 0);
                gVar.f3401j[i11] = gVar.f3398g.addTrack(mediaFormat);
                i11++;
            }
            gVar.f3398g.start();
            gVar.f3400i.set(true);
            gVar.d();
        }
    }
}
