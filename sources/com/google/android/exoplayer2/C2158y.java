package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.util.ListenerSet;

/* JADX INFO: renamed from: com.google.android.exoplayer2.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2158y implements ListenerSet.Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17799a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C2158y(Object obj, int i10) {
        this.f17799a = i10;
        this.b = obj;
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        int i10 = this.f17799a;
        Object obj2 = this.b;
        switch (i10) {
            case 0:
                ExoPlayerImpl.lambda$updatePlaybackInfo$25((PlaybackInfo) obj2, (Player.Listener) obj);
                break;
            default:
                ((Player.Listener) obj).onTrackSelectionParametersChanged((TrackSelectionParameters) obj2);
                break;
        }
    }
}
