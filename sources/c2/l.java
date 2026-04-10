package c2;

import A.S;
import com.android.camera.fragment.film.FragmentTimeBackflowProcess;
import com.android.camera.log.Log;
import com.android.camera.ui.TextureVideoView;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends TextureVideoView.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentTimeBackflowProcess f11646a;

    public l(FragmentTimeBackflowProcess fragmentTimeBackflowProcess) {
        this.f11646a = fragmentTimeBackflowProcess;
    }

    @Override // com.android.camera.ui.TextureVideoView.c, com.android.camera.ui.TextureVideoView.d
    public final void g() {
        FragmentTimeBackflowProcess fragmentTimeBackflowProcess = this.f11646a;
        fragmentTimeBackflowProcess.f14237W.j();
        fragmentTimeBackflowProcess.f14237W.setVisibility(4);
        fragmentTimeBackflowProcess.f14240a.setVisibility(0);
        fragmentTimeBackflowProcess.d.setBackground(null);
    }

    @Override // com.android.camera.ui.TextureVideoView.c, com.android.camera.ui.TextureVideoView.d
    public final void onError(int i10, int i11) {
        Log.e("onError:", S.f(i10, " | ", i11), new Object[0]);
    }
}
