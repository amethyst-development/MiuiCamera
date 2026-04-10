package P5;

import A.W3;
import V3.InterfaceC1089p0;
import V3.e1;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.log.Log;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class F implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6519a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6520c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ F(Object obj, boolean z4, int i10) {
        this.f6519a = i10;
        this.f6520c = obj;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object obj2 = this.f6520c;
        boolean z4 = this.b;
        switch (this.f6519a) {
            case 0:
                AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
                G g2 = (G) obj2;
                Log.v("CameraConfigManager", "applyHighQualityPreferred: " + z4);
                H h10 = g2.f6521a;
                if (z4 != h10.f6669d2) {
                    h10.f6669d2 = z4;
                    K.d0(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                }
                break;
            case 1:
                int i10 = FragmentBottomAction.f13776r0;
                ((InterfaceC1089p0) obj).uc((W3) obj2, !z4);
                break;
            default:
                ((e1) obj).disableTopBarItem(z4, (int[]) obj2);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ F(boolean z4, int[] iArr) {
        this.f6519a = 2;
        this.b = z4;
        this.f6520c = iArr;
    }
}
