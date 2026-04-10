package com.android.camera2.compat.theme.custom.mm.top.extratopbar;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class EndTopBarGridLayoutManager extends TopBarGridLayoutManager {
    public EndTopBarGridLayoutManager(Context context, int i10) {
        super(context, i10);
        setReverseLayout(true);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public boolean isLayoutRTL() {
        return true;
    }
}
