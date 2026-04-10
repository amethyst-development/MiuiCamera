package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.ListenerSet;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class S implements ListenerSet.Event, Bundleable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17573a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.google.android.exoplayer2.ExoPlayerImpl.release():void, com.google.android.exoplayer2.Format.<clinit>():void, com.google.android.exoplayer2.Tracks.<clinit>():void] */
    public /* synthetic */ S(int i10) {
        this.f17573a = i10;
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        switch (this.f17573a) {
            case 1:
                return Format.fromBundle(bundle);
            default:
                return Tracks.lambda$static$0(bundle);
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.ExoPlayerImpl.s(com.google.android.exoplayer2.Player$Listener):void */
    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        ExoPlayerImpl.lambda$release$5((Player.Listener) obj);
    }
}
