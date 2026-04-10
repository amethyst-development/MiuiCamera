package A3;

import V3.InterfaceC1064d;
import V3.InterfaceC1084n;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import com.android.camera.fragment.top.FragmentTopAlert;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0728t0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f814a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ C0728t0(boolean z4, int i10) {
        this.f814a = i10;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f814a) {
            case 0:
                ((V3.n1) obj).a4(!this.b, true);
                break;
            case 1:
                ((InterfaceC1084n) obj).Cd(this.b ? "16" : "7");
                break;
            case 2:
                ((InterfaceC1087o0) obj).I3(!this.b);
                break;
            case 3:
                InterfaceC1088p interfaceC1088p = (InterfaceC1088p) obj;
                if (!this.b) {
                    interfaceC1088p.onReviewCancelClicked();
                } else {
                    interfaceC1088p.onReviewDoneClicked();
                }
                break;
            default:
                FragmentTopAlert.lambda$handleProVideoRecordingSimple$47(this.b, (InterfaceC1064d) obj);
                break;
        }
    }
}
