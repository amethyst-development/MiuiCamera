package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface MediaCodecSelector {
    public static final MediaCodecSelector DEFAULT = new e();

    List<MediaCodecInfo> getDecoderInfos(String str, boolean z4, boolean z7) throws MediaCodecUtil.DecoderQueryException;
}
