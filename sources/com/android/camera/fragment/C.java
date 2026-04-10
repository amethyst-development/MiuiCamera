package com.android.camera.fragment;

import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.fragment.BaseFilterItemAdapter;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C implements BaseFilterItemAdapter.b, ListenerSet.Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f13276a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C(Object obj, Object obj2) {
        this.f13276a = obj;
        this.b = obj2;
    }

    @Override // com.android.camera.fragment.BaseFilterItemAdapter.b
    public void c(String str) {
        ((FragmentMasterFilter) this.f13276a).f13393i.setCloudAccessible(((RecyclerView.ViewHolder) this.b).itemView, str, true);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((AnalyticsListener) obj).onVideoCodecError((AnalyticsListener.EventTime) this.f13276a, (Exception) this.b);
    }
}
