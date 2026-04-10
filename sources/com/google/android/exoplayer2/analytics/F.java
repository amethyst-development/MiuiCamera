package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.util.ListenerSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class F implements ListenerSet.Event, DefaultTrackSelector.TrackInfo.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f17592a;
    public final /* synthetic */ Object b;

    public /* synthetic */ F(Object obj, String str) {
        this.b = obj;
        this.f17592a = str;
    }

    @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.TrackInfo.Factory
    public List create(int i10, TrackGroup trackGroup, int[] iArr) {
        return DefaultTrackSelector.lambda$selectTextTrack$4((DefaultTrackSelector.Parameters) this.b, this.f17592a, i10, trackGroup, iArr);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((AnalyticsListener) obj).onVideoDecoderReleased((AnalyticsListener.EventTime) this.b, this.f17592a);
    }
}
