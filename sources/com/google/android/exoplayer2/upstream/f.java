package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.DataSource;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements DataSource.Factory {
    @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
    public final DataSource createDataSource() {
        return PlaceholderDataSource.b();
    }
}
