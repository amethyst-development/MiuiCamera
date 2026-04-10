package com.google.android.exoplayer2.analytics;

import com.google.common.base.Supplier;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class I implements Supplier {
    @Override // com.google.common.base.Supplier
    public final Object get() {
        return DefaultPlaybackSessionManager.generateDefaultSessionId();
    }
}
