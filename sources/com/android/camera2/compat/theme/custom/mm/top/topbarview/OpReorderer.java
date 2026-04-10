package com.android.camera2.compat.theme.custom.mm.top.topbarview;

import com.android.camera2.compat.theme.custom.mm.top.topbarview.AdapterHelper;

/* JADX INFO: loaded from: classes2.dex */
public class OpReorderer {
    final Callback mCallback;

    public interface Callback {
        AdapterHelper.UpdateOp obtainUpdateOp(int i10, int i11, int i12, Object obj);
    }

    public OpReorderer(Callback callback) {
        this.mCallback = callback;
    }
}
