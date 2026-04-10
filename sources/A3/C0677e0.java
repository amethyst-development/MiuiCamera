package A3;

import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import V3.InterfaceC1061b0;
import V3.InterfaceC1065d0;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import android.util.SparseArray;
import androidx.fragment.app.Fragment;
import com.android.camera.ui.lut.FragmentLut;
import com.android.camera2.compat.MiCameraCompat;
import f0.C2304f;
import g3.C2628d;
import java.util.function.Consumer;
import p3.s;
import y7.C3698a;

/* JADX INFO: renamed from: A3.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0677e0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f677a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f678c;

    public /* synthetic */ C0677e0(Object obj, int i10, int i11) {
        this.f677a = i11;
        this.f678c = obj;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.b;
        Object obj2 = this.f678c;
        switch (this.f677a) {
            case 0:
                if (C0998h.r1(((com.android.camera.module.J) obj).getCameraManager().getCapabilities()) && !"off".equals((String) obj2) && ((C2304f) Z.a.i().v(C2304f.class)).getComponentValue(i10) != "pref_ambient_lighting_none") {
                    V3.B.impl().ifPresent(new A.G(11));
                    break;
                }
                break;
            case 1:
                AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
                P5.G g2 = (P5.G) obj2;
                g2.getClass();
                if (abstractC0984a.R() && C0998h.w1(abstractC0984a.p())) {
                    P5.H h10 = g2.f6521a;
                    if (h10.f6601M1 != i10) {
                        h10.f6601M1 = i10;
                    }
                } else {
                    P5.H h11 = g2.f6521a;
                    if (h11.f6597L1 != i10) {
                        h11.f6597L1 = i10;
                    }
                    CaptureRequest.Builder builderB = abstractC0984a.B();
                    C0996g c0996gP = abstractC0984a.p();
                    P5.H h12 = g2.f6521a;
                    MeteringRectangle[] meteringRectangleArr = P5.K.f6799a;
                    if (builderB != null && c0996gP != null && c0996gP.l() > 0) {
                        MiCameraCompat.instance().applyBeautyLens(builderB, (byte) h12.f6597L1);
                    }
                }
                break;
            case 2:
                C2628d c2628d = (C2628d) obj2;
                c2628d.getClass();
                SparseArray<C3698a> sparseArrayUc = ((V3.x1) obj).Uc(i10);
                if (sparseArrayUc != null) {
                    for (int i11 = 0; i11 < sparseArrayUc.size(); i11++) {
                        c2628d.f22208a.add(Float.valueOf(sparseArrayUc.keyAt(i11)));
                    }
                }
                break;
            case 3:
                ((FragmentLut) obj2).getClass();
                o3.o oVar = new o3.o();
                oVar.d(7, 245, i10).g(226);
                oVar.f27103c = new o3.x();
                ((InterfaceC1065d0) obj).Bd(oVar);
                break;
            default:
                s.a aVar = (s.a) obj2;
                aVar.getClass();
                ((InterfaceC1061b0) ((Fragment) obj)).onContainerAnimationEnd(i10, 20, true, aVar.f27437a.getAndSet(false));
                break;
        }
    }
}
