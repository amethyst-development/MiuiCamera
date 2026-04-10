package A;

import P5.AbstractC0984a;
import P5.C0996g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import com.android.camera.ActivityBase;
import com.android.camera2.compat.MiCameraCompat;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0620s implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f377a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ C0620s(boolean z4, int i10) {
        this.f377a = i10;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z4 = this.b;
        switch (this.f377a) {
            case 0:
                int i10 = ActivityBase.f11951V0;
                ((V3.Z0) obj).E0(z4);
                break;
            case 1:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                int i11 = z4 ? 21 : 20;
                int[] iArr = {6, 7, 4};
                o3.o oVar = new o3.o();
                for (int i12 = 0; i12 < 3; i12++) {
                    oVar.c(iArr[i12], 1, i11).c(0);
                }
                oVar.f27103c = new o3.x();
                interfaceC1065d0.Bd(oVar);
                break;
            case 2:
                AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
                CaptureRequest.Builder builderB = abstractC0984a.B();
                C0996g c0996gP = abstractC0984a.p();
                MeteringRectangle[] meteringRectangleArr = P5.K.f6799a;
                if (builderB != null && c0996gP != null && c0996gP.B0(d6.s.f21369i1.b())) {
                    MiCameraCompat.instance().applySATUltraWideLDC(builderB, z4);
                }
                break;
            case 3:
                ((InterfaceC1086o) obj).changeViewAccessibility(z4);
                break;
            default:
                ((InterfaceC1087o0) obj).changeViewAccessibility(z4);
                break;
        }
    }
}
