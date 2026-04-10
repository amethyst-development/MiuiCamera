package com.android.camera.fragment;

import A.B2;
import com.android.camera.log.Log;
import com.android.camera.ui.TextureVideoView;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends TextureVideoView.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentBottomIntentDone f14675a;

    public t(FragmentBottomIntentDone fragmentBottomIntentDone) {
        this.f14675a = fragmentBottomIntentDone;
    }

    @Override // com.android.camera.ui.TextureVideoView.c, com.android.camera.ui.TextureVideoView.d
    public final void a(int i10, int i11) {
        Log.d(((BaseFragmentV2) this.f14675a).TAG, B2.e(i10, i11, "onInfo what = ", ",extra = "), new Object[0]);
    }

    @Override // com.android.camera.ui.TextureVideoView.c, com.android.camera.ui.TextureVideoView.d
    public final void g() {
        FragmentBottomIntentDone fragmentBottomIntentDone = this.f14675a;
        Log.d(((BaseFragmentV2) fragmentBottomIntentDone).TAG, "onCompletion", new Object[0]);
        fragmentBottomIntentDone.rf();
    }

    @Override // com.android.camera.ui.TextureVideoView.c, com.android.camera.ui.TextureVideoView.d
    public final void onError(int i10, int i11) {
        FragmentBottomIntentDone fragmentBottomIntentDone = this.f14675a;
        Log.e(((BaseFragmentV2) fragmentBottomIntentDone).TAG, B2.e(i10, i11, "onError what = ", ",extra = "), new Object[0]);
        fragmentBottomIntentDone.rf();
    }
}
