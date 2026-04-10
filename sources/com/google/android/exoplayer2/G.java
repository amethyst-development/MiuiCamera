package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.util.ListenerSet;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class G implements ListenerSet.Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17558a;
    public final /* synthetic */ Object b;

    public /* synthetic */ G(Object obj, int i10) {
        this.f17558a = i10;
        this.b = obj;
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        int i10 = this.f17558a;
        Object obj2 = this.b;
        switch (i10) {
            case 0:
                ExoPlayerImpl.lambda$updatePlaybackInfo$19((PlaybackInfo) obj2, (Player.Listener) obj);
                break;
            default:
                ((Player.Listener) obj).onCues((CueGroup) obj2);
                break;
        }
    }
}
