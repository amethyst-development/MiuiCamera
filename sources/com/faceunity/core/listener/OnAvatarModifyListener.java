package com.faceunity.core.listener;

import com.faceunity.core.entity.FUAvatarComponentModifyResult;
import com.xiaomi.onetrack.api.al;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/faceunity/core/listener/OnAvatarModifyListener;", "", "Lcom/faceunity/core/entity/FUAvatarComponentModifyResult;", al.f19774N, "LWe/s;", "onCompleted", "(Lcom/faceunity/core/entity/FUAvatarComponentModifyResult;)V", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public interface OnAvatarModifyListener {
    void onCompleted(FUAvatarComponentModifyResult result);
}
