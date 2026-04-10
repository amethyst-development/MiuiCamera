package A3;

import P5.AbstractC0984a;
import android.view.View;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.xiaomi.microfilm.ui.FragmentMicroFilm;
import f0.C2291D;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0726s1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f810a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f811c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0726s1(int i10, View view) {
        this.f810a = 4;
        this.b = i10;
        this.f811c = view;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f810a) {
            case 0:
                C2291D c2291d = (C2291D) obj;
                C0663a2 c0663a2 = (C0663a2) this.f811c;
                c0663a2.getClass();
                int i10 = this.b;
                V3.B.impl().ifPresent(new C0716p(c2291d.g(i10), 1));
                ActivityBase activityBase = c0663a2.f638a;
                V3.c1.impl().ifPresent(new L1(activityBase.getResources().getString(c2291d.isSwitchOn(i10) ? R.string.gt0 : R.string.gsz, activityBase.getResources().getString(c2291d.j(i10) ? R.string.g6x : R.string.g6v)), 0));
                break;
            case 1:
                V3.r1 r1Var = (V3.r1) obj;
                FragmentMicroFilm fragmentMicroFilm = (FragmentMicroFilm) this.f811c;
                Nc.p pVar = fragmentMicroFilm.d;
                if (pVar != null) {
                    int size = pVar.b.size();
                    int i11 = this.b;
                    if (i11 < size) {
                        r1Var.w7(fragmentMicroFilm.d.b(i11));
                        if (!r1Var.Vb()) {
                            r1Var.B9();
                        } else {
                            r1Var.Xd();
                        }
                        break;
                    }
                }
                break;
            case 2:
                AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
                P5.G g2 = (P5.G) this.f811c;
                P5.H h10 = g2.f6521a;
                int i12 = h10.f6618Q2;
                int i13 = this.b;
                if (i12 != i13) {
                    h10.f6618Q2 = i13;
                    P5.K.u(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                }
                break;
            case 3:
                ((FragmentCineManually) this.f811c).lambda$notifyDataChanged$24(this.b, (V3.N0) obj);
                break;
            default:
                TopBarUtils.lambda$getVideoQualityBuilder$71(this.b, (View) this.f811c, (V3.e1) obj);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0726s1(Object obj, int i10, int i11) {
        this.f810a = i11;
        this.f811c = obj;
        this.b = i10;
    }
}
