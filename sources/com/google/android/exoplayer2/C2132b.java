package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.common.base.Supplier;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.google.android.exoplayer2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2132b implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17644a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C2132b(Object obj, int i10) {
        this.f17644a = i10;
        this.b = obj;
    }

    @Override // com.google.common.base.Supplier
    public final Object get() {
        int i10 = this.f17644a;
        Object obj = this.b;
        switch (i10) {
            case 0:
                return ExoPlayer.Builder.lambda$setLoadControl$19((LoadControl) obj);
            case 1:
                return ExoPlayer.Builder.lambda$new$9((MediaSource.Factory) obj);
            default:
                return Boolean.valueOf(((AtomicBoolean) obj).get());
        }
    }
}
