package A3;

import A.C0589l2;
import P5.AbstractC0984a;
import V3.InterfaceC1065d0;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompter;
import com.android.camera.ui.DragLayout;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0697j0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f703a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ C0697j0(boolean z4, int i10) {
        this.f703a = i10;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z4 = this.b;
        switch (this.f703a) {
            case 0:
                X3.e eVar = (X3.e) obj;
                if (z4) {
                    eVar.A6();
                }
                break;
            case 1:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                o3.o oVarD = C0589l2.d(22, 238, 3);
                int i10 = 1;
                while (true) {
                    int[] iArr = FragmentVideoPrompter.f14991k0;
                    if (i10 >= iArr.length) {
                        oVarD.f27103c = new o3.x();
                        interfaceC1065d0.Bd(oVarD);
                    } else {
                        if (!z4 || iArr[i10] != 6) {
                            oVarD.c(iArr[i10], 1, 20);
                        }
                        i10++;
                    }
                    break;
                }
                break;
            case 2:
                P5.K.f(((AbstractC0984a) obj).B(), z4);
                break;
            case 3:
                int i11 = FragmentBottomAction.f13776r0;
                ((V3.A0) obj).s0(!z4);
                break;
            case 4:
                InterfaceC1065d0 interfaceC1065d02 = (InterfaceC1065d0) obj;
                o3.o oVar = new o3.o();
                if (z4) {
                    oVar.c(1, interfaceC1065d02.y5(1) + interfaceC1065d02.y5(8), 24);
                } else {
                    oVar.c(1, 0, 24);
                }
                oVar.f27103c = new o3.x();
                interfaceC1065d02.Bd(oVar);
                break;
            default:
                DragLayout.c cVar = (DragLayout.c) obj;
                if (cVar != null) {
                    cVar.L6(z4);
                }
                break;
        }
    }
}
