package A3;

import V3.InterfaceC1061b0;
import V3.InterfaceC1073h0;
import V3.InterfaceC1087o0;
import androidx.fragment.app.Fragment;
import com.android.camera.ui.FocusView;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class D0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f452a;
    public final /* synthetic */ int b;

    public /* synthetic */ D0(int i10, int i11) {
        this.f452a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.b;
        switch (this.f452a) {
            case 0:
                ((V3.H) obj).Y5(i10);
                break;
            case 1:
                V3.x1 x1Var = (V3.x1) obj;
                if (i10 == 168) {
                    x1Var.hi(true);
                    break;
                } else if (i10 == 169) {
                    x1Var.hi(false);
                    break;
                }
                break;
            case 2:
                ((V3.e1) obj).updateConfigItem(i10);
                break;
            case 3:
                int i11 = FocusView.f16219M0;
                ((InterfaceC1073h0) obj).onFocusPositionChange(i10 - 40, 1);
                break;
            case 4:
                ((InterfaceC1061b0) ((Fragment) obj)).onContainerVisibilityChange(i10, 20, true);
                break;
            default:
                ((InterfaceC1087o0) obj).Vf(i10);
                break;
        }
    }
}
