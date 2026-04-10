package com.android.camera.module.pano;

import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.fragment.BaseFilterItemAdapter;
import com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.util.ListenerSet;
import com.xiaomi.continuity.netbus.NetBusManager;
import com.xiaomi.continuity.netbus.d;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import java.util.concurrent.atomic.AtomicReference;
import lc.C2901c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements FlowableOnSubscribe, BaseFilterItemAdapter.b, ListenerSet.Event, d.InterfaceC0269d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15683a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15684c;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f15683a = i10;
        this.b = obj;
        this.f15684c = obj2;
    }

    @Override // com.xiaomi.continuity.netbus.d.InterfaceC0269d
    public void b(Exception exc) {
        C2901c c2901c = (C2901c) this.f15684c;
        ((NetBusManager) this.b).getClass();
        NetBusManager.b(exc, c2901c);
    }

    @Override // com.android.camera.fragment.BaseFilterItemAdapter.b
    public void c(String str) {
        ((BaseFilterFragment) this.b).lambda$notifyItemChanged$3((RecyclerView.ViewHolder) this.f15684c, str);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f15683a) {
            case 2:
                analyticsListener.onCues((AnalyticsListener.EventTime) this.b, (CueGroup) this.f15684c);
                break;
            default:
                analyticsListener.onAudioSinkError((AnalyticsListener.EventTime) this.b, (Exception) this.f15684c);
                break;
        }
    }

    @Override // io.reactivex.FlowableOnSubscribe
    public void subscribe(FlowableEmitter flowableEmitter) throws Exception {
        ((PanoramaModule) this.b).lambda$launchShootingTask$1((AtomicReference) this.f15684c, flowableEmitter);
    }
}
