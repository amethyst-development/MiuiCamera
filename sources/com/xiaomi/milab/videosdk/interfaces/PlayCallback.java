package com.xiaomi.milab.videosdk.interfaces;

/* JADX INFO: loaded from: classes6.dex */
public interface PlayCallback {
    void onPlayEOF();

    void onPlayTimelinePosition(long j10);

    void onTimelineSeekComplete(long j10);

    void onTimelineStateChanged(int i10);

    void onTimelineSurfaceChange(int i10);
}
