package com.android.camera2.compat.theme.custom.mm.top;

/* JADX INFO: loaded from: classes2.dex */
public class TopConfigManager implements ITopConfigManager {
    private ITopBar mTopBarCompat;
    private ITopConfigDataProcessing mTopConfigDataProcessing = new TopConfigDataProcessing();
    private TopBarLayoutCompat mTopBarLayoutManager = new TopBarLayoutCompat();

    public TopConfigManager(BaseFragmentTopBar baseFragmentTopBar) {
        this.mTopBarCompat = new TopBarCompat(baseFragmentTopBar);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopConfigManager
    public ITopBar getTopBar() {
        return this.mTopBarCompat;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopConfigManager
    public TopBarLayoutCompat getTopBarLayoutCompat() {
        return this.mTopBarLayoutManager;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopConfigManager
    public ITopConfigDataProcessing getTopConfigDataProcessing() {
        return this.mTopConfigDataProcessing;
    }
}
