package A;

import V3.InterfaceC1065d0;
import com.android.camera.Camera;
import com.android.camera.fragment.bottom.FragmentBottomPopupTips;
import com.android.camera.log.LogU;
import com.android.camera.ui.C1592x;
import com.android.camera.ui.FocusView;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f54c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ J0(int i10, Object obj, int i11) {
        this.f53a = i11;
        this.b = i10;
        this.f54c = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f53a) {
            case 0:
                Camera camera = (Camera) this.f54c;
                int i10 = this.b;
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                ((V3.M0) obj).I9(i10, camera.Si().f18266i);
                break;
            case 1:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                ((FragmentBottomPopupTips) this.f54c).getClass();
                int i11 = this.b;
                if (i11 != -1) {
                    o3.o oVar = new o3.o();
                    oVar.c(6, 65529, i11);
                    oVar.f27103c = new o3.x();
                    interfaceC1065d0.Bd(oVar);
                }
                break;
            case 2:
                ((V3.B) obj).B1(this.b, (String) this.f54c);
                break;
            case 3:
                FocusView focusView = (FocusView) this.f54c;
                C1592x c1592x = focusView.f16250j0;
                int i12 = this.b;
                int iB = (int) (c1592x.b(i12) * focusView.f16226G0);
                LogU.i("FocusView", "onEvChanged: index=" + i12 + ", value=" + iB);
                ((V3.I) obj).onEvChanged(iB, 1);
                break;
            case 4:
                ((FragmentCineManually) this.f54c).lambda$resetManually$27(this.b, (V3.N0) obj);
                break;
            default:
                o3.o oVar2 = new o3.o();
                oVar2.d(this.b, 179, 1);
                oVar2.d = new W2((Camera.d) this.f54c, 24);
                oVar2.e = true;
                oVar2.f27103c = new o3.x();
                ((InterfaceC1065d0) obj).Bd(oVar2);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ J0(Object obj, int i10, int i11) {
        this.f53a = i11;
        this.f54c = obj;
        this.b = i10;
    }
}
