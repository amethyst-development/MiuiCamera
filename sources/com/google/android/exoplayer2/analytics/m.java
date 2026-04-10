package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements ListenerSet.Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17616a;
    public final /* synthetic */ AnalyticsListener.EventTime b;

    public /* synthetic */ m(AnalyticsListener.EventTime eventTime, int i10) {
        this.f17616a = i10;
        this.b = eventTime;
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        int i10 = this.f17616a;
        AnalyticsListener.EventTime eventTime = this.b;
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (i10) {
            case 0:
                analyticsListener.onPlayerReleased(eventTime);
                break;
            default:
                analyticsListener.onDrmKeysRemoved(eventTime);
                break;
        }
    }
}
