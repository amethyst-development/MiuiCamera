package com.google.android.exoplayer2.mediacodec;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements MediaCodecSelector {
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecSelector
    public final List getDecoderInfos(String str, boolean z4, boolean z7) {
        return MediaCodecUtil.getDecoderInfos(str, z4, z7);
    }
}
