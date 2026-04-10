package X1;

import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import com.android.camera.fragment.dialog.RotatableDialogFragment;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10023a;
    public final /* synthetic */ Fragment b;

    public /* synthetic */ h(Fragment fragment, int i10) {
        this.f10023a = i10;
        this.b = fragment;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f10023a) {
            case 0:
                RotatableDialogFragment rotatableDialogFragment = (RotatableDialogFragment) this.b;
                if (i10 == -2) {
                    Runnable runnable = rotatableDialogFragment.e;
                    if (runnable != null) {
                        runnable.run();
                    }
                    dialogInterface.dismiss();
                } else if (i10 == -1) {
                    Runnable runnable2 = rotatableDialogFragment.d;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    dialogInterface.dismiss();
                } else {
                    rotatableDialogFragment.getClass();
                }
                break;
            default:
                ((BaseWorkspaceFragment) this.b).lambda$showImportTipDialog$4(dialogInterface, i10);
                break;
        }
    }
}
