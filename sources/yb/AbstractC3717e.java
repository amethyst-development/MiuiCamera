package yb;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.IOException;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: renamed from: yb.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3717e extends AbstractC3715c {
    @Override // yb.AbstractC3715c
    public MediaCodec c(MediaFormat mediaFormat) throws IllegalStateException, IOException {
        return MediaCodec.createEncoderByType(mediaFormat.getString(IMediaFormat.KEY_MIME));
    }
}
