package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.text.TextOutput;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements TextOutput {
    @Override // com.google.android.exoplayer2.text.TextOutput
    public final void onCues(CueGroup cueGroup) {
        DownloadHelper.lambda$getRendererCapabilities$0(cueGroup);
    }
}
