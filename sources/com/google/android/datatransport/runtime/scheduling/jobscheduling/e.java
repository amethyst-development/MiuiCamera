package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.util.ListenerSet;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import vb.AbstractC3502a;
import vb.p;
import vb.s;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements SynchronizationGuard.CriticalSection, ListenerSet.Event, CompletableOnSubscribe, AbstractC3502a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17523a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17524c;

    public /* synthetic */ e(int i10, Object obj, Object obj2) {
        this.f17523a = i10;
        this.b = obj;
        this.f17524c = obj2;
    }

    @Override // vb.AbstractC3502a.b
    public void a(int i10) {
        ((s) this.b).getClass();
        p.b bVar = (p.b) this.f17524c;
        if (bVar != null) {
            bVar.a(i10);
        }
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        return ((Uploader) this.b).lambda$logAndUpdateState$5((Iterable) this.f17524c);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f17523a) {
            case 1:
                analyticsListener.onPlaybackParametersChanged((AnalyticsListener.EventTime) this.b, (PlaybackParameters) this.f17524c);
                break;
            default:
                DefaultAnalyticsCollector.lambda$onAudioEnabled$3((AnalyticsListener.EventTime) this.b, (DecoderCounters) this.f17524c, analyticsListener);
                break;
        }
    }

    @Override // io.reactivex.CompletableOnSubscribe
    public void subscribe(CompletableEmitter completableEmitter) throws Exception {
        ((DualVideoModuleBase) this.b).lambda$switchRemoteCamera$57((String) this.f17524c, completableEmitter);
    }
}
