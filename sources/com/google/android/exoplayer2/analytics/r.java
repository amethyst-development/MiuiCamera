package com.google.android.exoplayer2.analytics;

import android.os.Parcelable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.util.ListenerSet;
import com.xiaomi.continuity.netbus.DeviceInfo;
import com.xiaomi.continuity.netbus.IpLinkAddress;
import com.xiaomi.continuity.netbus.LinkAddress;
import lc.C2901c;
import pb.C3154a;
import rb.b;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements ListenerSet.Event, C2901c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f17625a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17626c;

    public /* synthetic */ r(Object obj, Object obj2, Object obj3) {
        this.f17625a = obj;
        this.b = obj2;
        this.f17626c = obj3;
    }

    @Override // lc.C2901c.b
    public void e(Parcelable parcelable) {
        LinkAddress linkAddress = (LinkAddress) parcelable;
        b.f fVar = (b.f) this.f17625a;
        fVar.getClass();
        if (linkAddress instanceof IpLinkAddress) {
            rb.b.this.f27928l.onEndpointLost(new C3154a((String) this.b, ((IpLinkAddress) linkAddress).getIp().getIp(), ((DeviceInfo) this.f17626c).getDeviceName()));
        }
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        DefaultAnalyticsCollector.lambda$onVideoInputFormatChanged$15((AnalyticsListener.EventTime) this.f17625a, (Format) this.b, (DecoderReuseEvaluation) this.f17626c, (AnalyticsListener) obj);
    }
}
