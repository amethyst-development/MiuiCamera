package Nc;

import android.content.DialogInterface;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.ui.lut.FragmentLut;
import com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5778a;
    public final /* synthetic */ BaseFragment b;

    public /* synthetic */ i(BaseFragment baseFragment, int i10) {
        this.f5778a = i10;
        this.b = baseFragment;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        int i11 = this.f5778a;
        BaseFragment baseFragment = this.b;
        switch (i11) {
            case 0:
                FragmentVlogProProcess.ud((FragmentVlogProProcess) baseFragment);
                break;
            default:
                FragmentLut.Yf((FragmentLut) baseFragment);
                break;
        }
    }
}
