package Nc;

import A.S;
import android.view.Surface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.TextureVideoView;
import com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements TextureVideoView.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentVlogProProcess f5780a;

    public l(FragmentVlogProProcess fragmentVlogProProcess) {
        this.f5780a = fragmentVlogProProcess;
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    public final void a(int i10, int i11) {
        Log.e("onInfo:", S.f(i10, " | ", i11), new Object[0]);
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    @JacocoForceIgnore
    public final void b() {
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    @JacocoForceIgnore
    public final void d(Surface surface) {
        FragmentVlogProProcess fragmentVlogProProcess = this.f5780a;
        if (fragmentVlogProProcess.f19096j0) {
            fragmentVlogProProcess.f19096j0 = false;
            fragmentVlogProProcess.f19098k0.h(1920, 1080);
            fragmentVlogProProcess.Ci();
        }
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    @JacocoForceIgnore
    public final void f(int i10) {
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    @JacocoForceIgnore
    public final void g() {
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
