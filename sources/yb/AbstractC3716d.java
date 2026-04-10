package yb;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.IOException;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: renamed from: yb.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3716d extends AbstractC3715c {
    @Override // yb.AbstractC3715c
    public final MediaCodec c(MediaFormat mediaFormat) throws IOException {
        return MediaCodec.createDecoderByType(mediaFormat.getString(IMediaFormat.KEY_MIME));
    }
}
