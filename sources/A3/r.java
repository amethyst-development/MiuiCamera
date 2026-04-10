package A3;

import V3.InterfaceC1094s0;
import android.util.Size;
import android.view.View;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.manually.FragmentManualWorkspace;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f794a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f795c;

    public /* synthetic */ r(int i10, Object obj, Object obj2) {
        this.f794a = i10;
        this.b = obj;
        this.f795c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f794a) {
            case 0:
                V3.c1 c1Var = (V3.c1) obj;
                ((Q0) this.b).getClass();
                V3.e1 e1Var = (V3.e1) this.f795c;
                if (e1Var != null && e1Var.getTipsState("200m_pixel_mode_capture_desc")) {
                    Q0.Aa("200m_pixel_mode_capture_desc", false);
                    if (com.android.camera.data.data.j.y()) {
                        c1Var.alertRecommendDescTip("200m_pixel_mode_capture_desc", 0, R.string.g49);
                    }
                    break;
                }
                break;
            case 1:
                L0.Y y10 = (L0.Y) obj;
                if (y10.a() == ((M0.g) this.b)) {
                    y10.c((Size) this.f795c);
                    y10.e();
                }
                break;
            case 2:
                Object objV = ((b0.W0) this.b).v((Class) obj);
                if (objV instanceof com.android.camera.data.data.k) {
                    ((com.android.camera.data.data.k) objV).c((com.android.camera.data.data.t) this.f795c);
                }
                break;
            case 3:
                FragmentManualWorkspace.lambda$onClick$3((b0.T) this.b, (String) this.f795c, (InterfaceC1094s0) obj);
                break;
            default:
                ((V3.j1) obj).xa((f0.l0) this.b, (View) this.f795c, 226);
                break;
        }
    }
}
