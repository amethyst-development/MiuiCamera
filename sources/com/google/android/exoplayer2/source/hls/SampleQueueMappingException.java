package com.google.android.exoplayer2.source.hls;

import A.Q;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class SampleQueueMappingException extends IOException {
    public SampleQueueMappingException(@Nullable String str) {
        super(Q.e("Unable to bind a sample queue to TrackGroup with mime type ", str, "."));
    }
}
