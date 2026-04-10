package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.DefaultHttpDataSource;
import com.google.common.base.Predicate;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Predicate {
    @Override // com.google.common.base.Predicate
    public final boolean apply(Object obj) {
        return DefaultHttpDataSource.NullFilteringHeadersMap.lambda$keySet$0((String) obj);
    }
}
