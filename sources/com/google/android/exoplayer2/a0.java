package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.common.base.Supplier;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a0 implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17583a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a0(Object obj, int i10) {
        this.f17583a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.ExoPlayer.Builder.n(com.google.android.exoplayer2.trackselection.TrackSelector):com.google.android.exoplayer2.trackselection.TrackSelector */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.ExoPlayerImplInternal.a(com.google.android.exoplayer2.ExoPlayerImplInternal):java.lang.Boolean */
    @Override // com.google.common.base.Supplier
    public final Object get() {
        int i10 = this.f17583a;
        Object obj = this.b;
        switch (i10) {
            case 0:
                return ((ExoPlayerImplInternal) obj).lambda$release$0();
            case 1:
                return ExoPlayer.Builder.lambda$new$12((BandwidthMeter) obj);
            default:
                return ExoPlayer.Builder.lambda$new$10((TrackSelector) obj);
        }
    }
}
