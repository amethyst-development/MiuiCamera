package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.util.ListenerSet;
import com.xiaomi.continuity.netbus.NetBusManager;
import com.xiaomi.continuity.netbus.d;
import lc.C2901c;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z implements ListenerSet.Event, d.InterfaceC0269d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f17638a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z(Object obj, Object obj2) {
        this.f17638a = obj;
        this.b = obj2;
    }

    @Override // com.xiaomi.continuity.netbus.d.InterfaceC0269d
    public void b(Exception exc) {
        C2901c c2901c = (C2901c) this.b;
        ((NetBusManager) this.f17638a).getClass();
        NetBusManager.b(exc, c2901c);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((AnalyticsListener) obj).onUpstreamDiscarded((AnalyticsListener.EventTime) this.f17638a, (MediaLoadData) this.b);
    }
}
