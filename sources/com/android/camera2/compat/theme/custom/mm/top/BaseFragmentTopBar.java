package com.android.camera2.compat.theme.custom.mm.top;

import com.android.camera.fragment.BaseFragment;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseFragmentTopBar extends BaseFragment {
    private ITopConfigManager mTopConfigManager = new TopConfigManager(this);

    public Optional<c1.l> getModeUIOpt() {
        return getCameraMainViewModel().b();
    }

    public ITopBar getTopBar() {
        return this.mTopConfigManager.getTopBar();
    }

    public TopBarLayoutCompat getTopBarLayoutCompat() {
        return this.mTopConfigManager.getTopBarLayoutCompat();
    }

    public ITopConfigDataProcessing getTopConfigDataProcessing() {
        return this.mTopConfigManager.getTopConfigDataProcessing();
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerVisibilityChange(int i10, int i11, boolean z4) {
    }
}
