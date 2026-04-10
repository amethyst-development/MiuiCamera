package com.xiaomi.camera.mivi.mtk;

import com.xiaomi.camera.mivi.mtk.OfflineSessionManager;
import io.reactivex.functions.Function;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements Function {
    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        return OfflineSessionManager.OfflineSessionEvent.c((OfflineSessionManager.OfflineSessionEvent) obj);
    }
}
