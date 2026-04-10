package A3;

import A.Z2;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import android.graphics.Rect;
import com.android.camera.Camera;
import com.xiaomi.microfilm.milive.FragmentLiveReview;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class K0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f513a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f514c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ K0(FragmentLiveReview fragmentLiveReview, boolean z4) {
        this.f513a = 2;
        this.f514c = fragmentLiveReview;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f513a) {
            case 0:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                o3.o oVar = new o3.o();
                oVar.d(20, 268435449, this.b ? 3 : 1);
                oVar.f27103c = h2.h.d((f0.l0) this.f514c);
                interfaceC1065d0.Bd(oVar);
                break;
            case 1:
                InterfaceC1087o0 interfaceC1087o0 = (InterfaceC1087o0) obj;
                if (!this.b) {
                    interfaceC1087o0.V9((Rect) this.f514c);
                    interfaceC1087o0.Yc(2, 4, -1);
                }
                break;
            case 2:
                InterfaceC1088p interfaceC1088p = (InterfaceC1088p) obj;
                FragmentLiveReview fragmentLiveReview = (FragmentLiveReview) this.f514c;
                fragmentLiveReview.getClass();
                if (this.b) {
                    interfaceC1088p.onReviewDoneClicked();
                } else {
                    interfaceC1088p.onReviewCancelClicked();
                }
                Camera camera = (Camera) fragmentLiveReview.getActivity();
                if (camera != null && camera.getVolumeControlStream() != 1) {
                    camera.setVolumeControlStream(1);
                }
                Z2.a(fragmentLiveReview.getActivity());
                break;
            default:
                ((V3.e1) obj).showTopBar(this.b, (int[]) this.f514c);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ K0(boolean z4, Object obj, int i10) {
        this.f513a = i10;
        this.b = z4;
        this.f514c = obj;
    }
}
