package com.google.android.exoplayer2.source.hls;

import A.M;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class UnexpectedSampleTimestampException extends IOException {
    public final long lastAcceptedSampleTimeUs;
    public final MediaChunk mediaChunk;
    public final long rejectedSampleTimeUs;

    public UnexpectedSampleTimestampException(MediaChunk mediaChunk, long j10, long j11) {
        StringBuilder sb2 = new StringBuilder("Unexpected sample timestamp: ");
        sb2.append(Util.usToMs(j11));
        sb2.append(" in chunk [");
        sb2.append(mediaChunk.startTimeUs);
        sb2.append(", ");
        super(M.e(mediaChunk.endTimeUs, "]", sb2));
        this.mediaChunk = mediaChunk;
        this.lastAcceptedSampleTimeUs = j10;
        this.rejectedSampleTimeUs = j11;
    }
}
