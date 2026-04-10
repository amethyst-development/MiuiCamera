package A;

import A3.C0724s;
import P5.AbstractC0984a;
import P5.C0996g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import b0.C1293d0;
import com.android.camera.ThermalDetector;
import com.android.camera.log.Log;
import com.android.camera.ui.ColorImageView;
import com.android.camera2.compat.MiCameraCompat;
import com.android.camera2.compat.theme.custom.mm.top.editor.TopEditorHelperKt;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T3 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f168a;
    public final /* synthetic */ int b;

    public /* synthetic */ T3(int i10, int i11) {
        this.f168a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.b;
        switch (this.f168a) {
            case 0:
                ((ThermalDetector.c) obj).f0(i10);
                break;
            case 1:
                C1293d0 c1293d0 = (C1293d0) obj;
                if (i10 == 175 && c1293d0.p() && c1293d0.z()) {
                    V3.B.impl().ifPresent(new H(11));
                } else if (TopEditorHelperKt.supportedConfigItem(i10, 209)) {
                    String componentValue = c1293d0.getComponentValue(i10);
                    String strL = c1293d0.l(i10);
                    Z.a.i().F("REARx7".equals(strL));
                    V3.B.impl().ifPresent(new C0724s(componentValue, strL));
                    V3.c1.impl().ifPresent(new A3.F1(c1293d0, i10));
                }
                break;
            case 2:
                a4.d dVar = (a4.d) obj;
                if (dVar.Vh() || i10 == 1) {
                    dVar.U6(i10, false);
                }
                break;
            case 3:
                AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
                CaptureRequest.Builder builderB = abstractC0984a.B();
                C0996g c0996gP = abstractC0984a.p();
                MeteringRectangle[] meteringRectangleArr = P5.K.f6799a;
                if (builderB != null && c0996gP != null && c0996gP.B0(d6.s.f21450x3.b())) {
                    Log.d("CaptureRequestBuilder", "applyFoldState " + i10, new Object[0]);
                    MiCameraCompat.instance().applyFoldState(builderB, i10);
                }
                break;
            case 4:
                o3.o oVar = new o3.o();
                oVar.d(7, 245, i10).g(234);
                oVar.f27103c = new o3.x();
                ((InterfaceC1065d0) obj).Bd(oVar);
                break;
            case 5:
                ((ColorImageView) obj).setImageResource(i10);
                break;
            default:
                ((InterfaceC1087o0) obj).Vf(i10);
                break;
        }
    }
}
