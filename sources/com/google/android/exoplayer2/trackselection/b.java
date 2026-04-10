package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.upstream.cache.CacheSpan;
import com.google.android.exoplayer2.upstream.cache.LeastRecentlyUsedCacheEvictor;
import com.xiaomi.milive.data.LiveWorkspace;
import com.xiaomi.milive.data.LiveWorkspaceItem;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17748a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.google.android.exoplayer2.trackselection.DefaultTrackSelector.<clinit>():void, com.google.android.exoplayer2.upstream.cache.LeastRecentlyUsedCacheEvictor.<init>(long):void, com.xiaomi.milive.data.LiveWorkspace.restoreWorkspace(int):boolean] */
    public /* synthetic */ b(int i10) {
        this.f17748a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f17748a) {
            case 0:
                return DefaultTrackSelector.lambda$static$1((Integer) obj, (Integer) obj2);
            case 1:
                return LeastRecentlyUsedCacheEvictor.compare((CacheSpan) obj, (CacheSpan) obj2);
            default:
                return LiveWorkspace.lambda$restoreWorkspace$0((LiveWorkspaceItem) obj, (LiveWorkspaceItem) obj2);
        }
    }
}
