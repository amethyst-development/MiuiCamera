package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.DefaultHttpDataSource;
import com.google.common.base.Predicate;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Predicate {
    @Override // com.google.common.base.Predicate
    public final boolean apply(Object obj) {
        return DefaultHttpDataSource.NullFilteringHeadersMap.lambda$entrySet$1((Map.Entry) obj);
    }
}
