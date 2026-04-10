package X1;

import V3.j1;
import android.view.View;
import com.android.camera.features.mode.cosmeticmirror.ui.FragmentCosmeticMirror;
import com.android.camera.fragment.dialog.TopMenuNewbieDialogFragment;
import com.android.camera.fragment.top.FragmentTopConfig;
import f0.C2291D;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10026a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k(Object obj, int i10) {
        this.f10026a = i10;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f10026a) {
            case 0:
                ((TopMenuNewbieDialogFragment) this.b).dismiss();
                break;
            case 1:
                ((FragmentTopConfig) this.b).onBackEvent(6);
                break;
            case 2:
                ((FragmentCosmeticMirror) this.b).Cf();
                break;
            default:
                j1.impl().ifPresent(new S0.d(3, (C2291D) this.b, view));
                break;
        }
    }
}
