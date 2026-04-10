package c2;

import android.view.View;
import com.android.camera.fragment.film.FragmentFilmDreamProcess;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentFilmDreamProcess f11638a;

    public e(FragmentFilmDreamProcess fragmentFilmDreamProcess) {
        this.f11638a = fragmentFilmDreamProcess;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FragmentFilmDreamProcess fragmentFilmDreamProcess = this.f11638a;
        if (fragmentFilmDreamProcess.f14193h0) {
            return;
        }
        fragmentFilmDreamProcess.ke(false);
    }
}
