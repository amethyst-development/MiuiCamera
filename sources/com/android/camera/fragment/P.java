package com.android.camera.fragment;

import android.view.View;
import android.view.ViewGroup;
import com.android.camera.fragment.Q;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;
import q8.C3187a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class P implements C3187a.d, ListenerSet.Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f13492a;
    public final /* synthetic */ Object b;

    public /* synthetic */ P(Object obj, Object obj2) {
        this.f13492a = obj;
        this.b = obj2;
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((AnalyticsListener) obj).onAvailableCommandsChanged((AnalyticsListener.EventTime) this.f13492a, (Player.Commands) this.b);
    }

    @Override // q8.C3187a.d
    public void onInflateFinished(View view, int i10, ViewGroup viewGroup) {
        Q q10 = (Q) this.f13492a;
        q10.getClass();
        boolean z4 = view instanceof ViewGroup;
        Q.a aVar = (Q.a) this.b;
        if (z4) {
            Q.a.EnumC0209a enumC0209a = aVar.f13494a;
            Q.a.EnumC0209a enumC0209a2 = Q.a.EnumC0209a.f13496c;
            if (enumC0209a != enumC0209a2) {
                Log.d("LayoutParamsSwitcher", A.O.b("switch success? ", Q.a(viewGroup, (ViewGroup) view)), new Object[0]);
                if (aVar.f13494a == enumC0209a2) {
                    Log.d("LayoutParamsSwitcher", "switcherDoneListener has canceled.", new Object[0]);
                } else {
                    E9.a aVar2 = aVar.b;
                    if (aVar2 != null) {
                        aVar2.run();
                    }
                }
            }
        }
        q10.b.remove(aVar);
    }
}
