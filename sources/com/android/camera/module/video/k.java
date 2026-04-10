package com.android.camera.module.video;

import A3.C0717p0;
import V3.InterfaceC1066e;
import b0.C1296f;
import com.android.camera.features.mode.cinemaster.CinemasterModule;
import com.android.camera.module.VideoBase;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;
import com.xiaomi.continuity.netbus.NetBusManager;
import com.xiaomi.continuity.netbus.d;
import d1.C2191a;
import java.util.List;
import lc.C2901c;
import p2.g;
import vb.AbstractC3502a;
import vb.p;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements VideoBase.e, SynchronizationGuard.CriticalSection, ListenerSet.Event, g.b, d.InterfaceC0269d, AbstractC3502a.InterfaceC0418a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15775a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15776c;

    public /* synthetic */ k(int i10, Object obj, Object obj2) {
        this.f15775a = i10;
        this.b = obj;
        this.f15776c = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.video.FastMotionModule.pj(com.android.camera.module.video.FastMotionModule, com.android.camera.module.VideoBase$e, java.util.List):void */
    @Override // com.android.camera.module.VideoBase.e
    public void a(List list) {
        switch (this.f15775a) {
            case 0:
                ((FastMotionModule) this.b).lambda$getTagsListener$5((VideoBase.e) this.f15776c, list);
                break;
            default:
                ((CinemasterModule) this.b).lambda$getTagsListener$6((VideoBase.e) this.f15776c, list);
                break;
        }
    }

    @Override // com.xiaomi.continuity.netbus.d.InterfaceC0269d
    public void b(Exception exc) {
        C2901c c2901c = (C2901c) this.f15776c;
        ((NetBusManager) this.b).getClass();
        NetBusManager.b(exc, c2901c);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        return ((Uploader) this.b).lambda$logAndUpdateState$3((TransportContext) this.f15776c);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((AnalyticsListener) obj).onMediaMetadataChanged((AnalyticsListener.EventTime) this.b, (MediaMetadata) this.f15776c);
    }

    @Override // vb.AbstractC3502a.InterfaceC0418a
    public void onError(int i10) {
        ((vb.r) this.b).getClass();
        p.a aVar = (p.a) this.f15776c;
        if (aVar != null) {
            aVar.onError(1, i10);
        }
    }

    @Override // p2.g.b
    public void onUpdate() {
        ((C2191a) this.b).getClass();
        C1296f c1296f = (C1296f) this.f15776c;
        if (c1296f == null) {
            return;
        }
        InterfaceC1066e.impl().ifPresent(new C0717p0(c1296f.i(187), 4));
    }
}
