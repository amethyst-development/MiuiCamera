package A3;

import P5.AbstractC0984a;
import P5.C0996g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import android.os.Handler;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.module.Camera2Module;
import com.xiaomi.camera.rx.CameraSchedulers;
import java.util.function.Consumer;
import o3.m;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class K implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f511a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f512c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ K(Object obj, boolean z4, int i10) {
        this.f511a = i10;
        this.f512c = obj;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = 1;
        boolean z4 = this.b;
        Object obj2 = this.f512c;
        switch (this.f511a) {
            case 0:
                int moduleIndex = ((com.android.camera.module.J) obj).getModuleIndex();
                if ((moduleIndex == 162 || moduleIndex == 164 || moduleIndex == 169) && z4) {
                    ((b0.F) obj2).setComponentValue(moduleIndex, "off");
                }
                break;
            case 1:
                AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
                P5.G g2 = (P5.G) obj2;
                g2.getClass();
                C0996g c0996gP = abstractC0984a.p();
                if (z4) {
                    P5.K.H(abstractC0984a.B(), g2.f6521a.f6713n0, c0996gP);
                }
                break;
            case 2:
                Rc.j jVar = (Rc.j) obj;
                Rc.e eVar = (Rc.e) obj2;
                eVar.getClass();
                if (jVar.isShowing() && eVar.f8273i != null) {
                    jVar.d3();
                    Oc.c cVar = eVar.f8273i;
                    cVar.getClass();
                    Bg.l.u(CameraSchedulers.sSDKScheduler, new Be.c(cVar, z4, i10));
                    break;
                }
                break;
            case 3:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                int i11 = FragmentBottomAction.f13776r0;
                ((FragmentBottomAction) obj2).getClass();
                o3.o oVar = new o3.o();
                m.a aVar = new m.a(1, z4 ? 6 : 5);
                aVar.f27096c = 241;
                aVar.d = 241;
                oVar.b(new o3.m(aVar));
                oVar.e = true;
                oVar.f27103c = new o3.x();
                interfaceC1065d0.Bd(oVar);
                break;
            case 4:
                ((Camera2Module) obj2).lambda$onTiltShiftSwitched$41(z4, (InterfaceC1087o0) obj);
                break;
            case 5:
                ((V3.e1) obj).enableTopBarItem(z4, (int[]) obj2);
                break;
            default:
                String str = GalleryContainerManager.f15485s;
                ((Handler) obj).post(new com.android.camera.fragment.B((com.android.camera.litegallery.a) obj2, z4, 2));
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ K(boolean z4, Object obj, int i10) {
        this.f511a = i10;
        this.b = z4;
        this.f512c = obj;
    }
}
