package A3;

import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import com.android.camera.ui.DragLayout;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0704l implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f742a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ C0704l(boolean z4, int i10) {
        this.f742a = i10;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z4 = this.b;
        switch (this.f742a) {
            case 0:
                ((InterfaceC1087o0) obj).I3(!z4);
                break;
            case 1:
                boolean z7 = DragLayout.f16062r;
                ((g5.d) obj).h7(z4);
                break;
            case 2:
                InterfaceC1088p interfaceC1088p = (InterfaceC1088p) obj;
                if (!z4) {
                    interfaceC1088p.onReviewCancelClicked();
                } else {
                    interfaceC1088p.onReviewDoneClicked();
                }
                break;
            default:
                InterfaceC1087o0 interfaceC1087o0 = (InterfaceC1087o0) obj;
                if (!z4) {
                    interfaceC1087o0.I3(true);
                } else {
                    interfaceC1087o0.I3(false);
                }
                break;
        }
    }
}
