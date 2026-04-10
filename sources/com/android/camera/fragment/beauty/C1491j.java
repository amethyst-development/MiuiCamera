package com.android.camera.fragment.beauty;

import com.android.camera.fragment.dialog.BaseDialogFragment;
import com.android.camera.fragment.dialog.RotatableDialogFragment;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.util.ListenerSet;

/* JADX INFO: renamed from: com.android.camera.fragment.beauty.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1491j implements BaseDialogFragment.a, SynchronizationGuard.CriticalSection, ListenerSet.Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13697a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13698c;

    public /* synthetic */ C1491j(int i10, Object obj, Object obj2) {
        this.f13697a = i10;
        this.b = obj;
        this.f13698c = obj2;
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        return ((Uploader) this.b).lambda$logAndUpdateState$2((TransportContext) this.f13698c);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f13697a) {
            case 2:
                DefaultAnalyticsCollector.lambda$onVideoEnabled$13((AnalyticsListener.EventTime) this.b, (DecoderCounters) this.f13698c, analyticsListener);
                break;
            default:
                analyticsListener.onDrmSessionManagerError((AnalyticsListener.EventTime) this.b, (Exception) this.f13698c);
                break;
        }
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment.a
    public void onDismiss() {
        BeautyJsonParamsFragment beautyJsonParamsFragment = (BeautyJsonParamsFragment) this.b;
        ((RotatableDialogFragment) this.f13698c).Ma(beautyJsonParamsFragment.getParentFragmentManager());
        beautyJsonParamsFragment.f13603a0 = false;
    }
}
