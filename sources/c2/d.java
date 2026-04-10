package c2;

import A.S;
import S3.g;
import V3.N;
import android.view.Surface;
import com.android.camera.fragment.film.FragmentFilmDreamProcess;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.TextureVideoView;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements TextureVideoView.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentFilmDreamProcess f11637a;

    public d(FragmentFilmDreamProcess fragmentFilmDreamProcess) {
        this.f11637a = fragmentFilmDreamProcess;
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    @JacocoForceIgnore
    public final void a(int i10, int i11) {
        Log.e("onInfo:", S.f(i10, " | ", i11), new Object[0]);
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    public final void b() {
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    public final void d(Surface surface) {
        N n5;
        FragmentFilmDreamProcess fragmentFilmDreamProcess = this.f11637a;
        if (fragmentFilmDreamProcess.f14179Y) {
            fragmentFilmDreamProcess.f14179Y = false;
            if (C3294f.f28108n) {
                fragmentFilmDreamProcess.f14180Z.setRotateDegrees(fragmentFilmDreamProcess.f14205t - 90);
                fragmentFilmDreamProcess.f14180Z.h(1920, 1080);
            }
            if (fragmentFilmDreamProcess.f14182a0.getCurrentState() == 5 || fragmentFilmDreamProcess.f14178W || (n5 = (N) g.a.f8386a.c(N.class)) == null) {
                return;
            }
            n5.Q2(surface);
        }
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    @JacocoForceIgnore
    public final void f(int i10) {
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    @JacocoForceIgnore
    public final void g() {
        FragmentFilmDreamProcess fragmentFilmDreamProcess = this.f11637a;
        fragmentFilmDreamProcess.f14180Z.j();
        fragmentFilmDreamProcess.f14180Z.setVisibility(4);
        fragmentFilmDreamProcess.f14184c.setVisibility(0);
        fragmentFilmDreamProcess.f14188f.setBackground(null);
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    @JacocoForceIgnore
    public final void h() {
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    @JacocoForceIgnore
    public final void onError(int i10, int i11) {
        Log.e("onError:", S.f(i10, " | ", i11), new Object[0]);
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    @JacocoForceIgnore
    public final void onPrepared() {
    }
}
