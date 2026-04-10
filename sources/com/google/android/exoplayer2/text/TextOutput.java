package com.google.android.exoplayer2.text;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface TextOutput {
    void onCues(CueGroup cueGroup);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    default void onCues(List<Cue> list) {
    }
}
