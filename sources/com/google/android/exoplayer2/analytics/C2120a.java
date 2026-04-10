package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

/* JADX INFO: renamed from: com.google.android.exoplayer2.analytics.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2120a implements ListenerSet.Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17596a;
    public final /* synthetic */ AnalyticsListener.EventTime b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f17597c;

    public /* synthetic */ C2120a(AnalyticsListener.EventTime eventTime, int i10, long j10) {
        this.f17596a = i10;
        this.b = eventTime;
        this.f17597c = j10;
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f17596a) {
            case 0:
                analyticsListener.onSeekForwardIncrementChanged(this.b, this.f17597c);
                break;
            default:
                analyticsListener.onAudioPositionAdvancing(this.b, this.f17597c);
                break;
        }
    }
}
