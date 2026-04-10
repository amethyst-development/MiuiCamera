package G1;

import android.content.DialogInterface;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidEdit;
import com.android.camera.fragment.aiwatermark.FragmentAIWatermark;
import com.android.camera.ui.ConfirmBar;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.FragmentExtraTopConfig;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2979a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f2979a = i10;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.f2979a) {
            case 0:
                ((FragmentPolaroidEdit) this.b).f13178k = null;
                break;
            case 1:
                ((FragmentAIWatermark) this.b).f13500n = false;
                break;
            case 2:
                ((ConfirmBar) this.b).d = null;
                break;
            default:
                ((FragmentExtraTopConfig) this.b).lambda$showManualParameterResetDialog$3(dialogInterface);
                break;
        }
    }
}
