package com.android.camera2.compat.theme.common;

import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.fragment.manually.FragmentManually;

/* JADX INFO: loaded from: classes2.dex */
public class MiThemeOperationManual implements MiThemeOperationManualInterface {
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationManualInterface
    public BaseViewPagerFragment getManuallyFragment() {
        return new FragmentManually();
    }
}
