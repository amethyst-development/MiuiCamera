package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.ListenerSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class F implements ListenerSet.Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17555a;
    public final /* synthetic */ Object b;

    public /* synthetic */ F(Object obj, int i10) {
        this.f17555a = i10;
        this.b = obj;
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        int i10 = this.f17555a;
        Object obj2 = this.b;
        switch (i10) {
            case 0:
                ((Player.Listener) obj).onMediaMetadataChanged((MediaMetadata) obj2);
                break;
            default:
                ((Player.Listener) obj).onCues((List<Cue>) obj2);
                break;
        }
    }
}
