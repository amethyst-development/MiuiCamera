package c2;

import android.view.View;
import com.android.camera.fragment.film.FragmentTimeBackflowProcess;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentTimeBackflowProcess f11647a;

    public m(FragmentTimeBackflowProcess fragmentTimeBackflowProcess) {
        this.f11647a = fragmentTimeBackflowProcess;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FragmentTimeBackflowProcess fragmentTimeBackflowProcess = this.f11647a;
        if (fragmentTimeBackflowProcess.f14246e0) {
            return;
        }
        fragmentTimeBackflowProcess.ie();
    }
}
