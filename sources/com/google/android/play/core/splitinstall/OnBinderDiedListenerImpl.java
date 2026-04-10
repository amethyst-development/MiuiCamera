package com.google.android.play.core.splitinstall;

import com.google.android.play.core.remote.OnBinderDiedListener;

/* JADX INFO: loaded from: classes3.dex */
final class OnBinderDiedListenerImpl implements OnBinderDiedListener {
    private final SplitInstallService mSplitInstallService;

    public OnBinderDiedListenerImpl(SplitInstallService splitInstallService) {
        this.mSplitInstallService = splitInstallService;
    }

    @Override // com.google.android.play.core.remote.OnBinderDiedListener
    public void onBinderDied() {
        this.mSplitInstallService.onBinderDied();
    }
}
