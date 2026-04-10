package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

/* JADX INFO: renamed from: com.google.android.exoplayer2.analytics.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2124e implements ListenerSet.Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17602a;
    public final /* synthetic */ AnalyticsListener.EventTime b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f17603c;

    public /* synthetic */ C2124e(AnalyticsListener.EventTime eventTime, int i10, boolean z4) {
        this.f17602a = i10;
        this.b = eventTime;
        this.f17603c = z4;
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f17602a) {
            case 0:
                analyticsListener.onIsPlayingChanged(this.b, this.f17603c);
                break;
            default:
                DefaultAnalyticsCollector.lambda$onIsLoadingChanged$32(this.b, this.f17603c, analyticsListener);
                break;
        }
    }
}
