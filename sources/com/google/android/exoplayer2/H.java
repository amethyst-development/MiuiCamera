package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayerImpl;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.util.ListenerSet;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class H implements ListenerSet.Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17559a;
    public final /* synthetic */ Object b;

    public /* synthetic */ H(Object obj, int i10) {
        this.f17559a = i10;
        this.b = obj;
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        int i10 = this.f17559a;
        Object obj2 = this.b;
        switch (i10) {
            case 0:
                ((Player.Listener) obj).onAudioAttributesChanged((AudioAttributes) obj2);
                break;
            default:
                ((ExoPlayerImpl.ComponentListener) obj2).lambda$onMetadata$4((Player.Listener) obj);
                break;
        }
    }
}
