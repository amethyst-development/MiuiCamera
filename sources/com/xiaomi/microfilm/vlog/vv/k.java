package com.xiaomi.microfilm.vlog.vv;

import A.S;
import android.view.Surface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.TextureVideoView;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements TextureVideoView.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentVVProcess f18995a;

    public k(FragmentVVProcess fragmentVVProcess) {
        this.f18995a = fragmentVVProcess;
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    public final void a(int i10, int i11) {
        Log.e("onInfo:", S.f(i10, " | ", i11), new Object[0]);
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    public final void b() {
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    public final void d(Surface surface) {
        FragmentVVProcess fragmentVVProcess = this.f18995a;
        if (fragmentVVProcess.f18905a0) {
            fragmentVVProcess.f18905a0 = false;
            fragmentVVProcess.f18906b0.h(1920, 1080);
            if (fragmentVVProcess.Yf()) {
                return;
            }
            fragmentVVProcess.f18914g0.updateState(6);
            Y3.a aVarA = Y3.a.a();
            if (aVarA != null) {
                aVarA.Q2(surface);
            }
        }
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    public final void f(int i10) {
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    public final void g() {
        this.f18995a.ri(false);
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    public final void h() {
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    @JacocoForceIgnore
    public final void onError(int i10, int i11) {
        Log.e("onError:", S.f(i10, " | ", i11), new Object[0]);
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    public final void onPrepared() {
    }
}
