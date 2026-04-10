package A3;

import V3.InterfaceC1065d0;
import V3.InterfaceC1097u;
import V3.InterfaceC1098u0;
import V3.InterfaceC1108z0;
import b0.C1336z0;
import com.android.camera.data.data.runing.ComponentRunningTiltValue;
import com.android.camera.features.mode.idcard.IdCardModule;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class J implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f504a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f505c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ J(int i10, ComponentRunningTiltValue componentRunningTiltValue) {
        this.f504a = 0;
        this.b = i10;
        this.f505c = componentRunningTiltValue;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f504a) {
            case 0:
                o3.o oVar = new o3.o();
                oVar.d(21, 249, this.b);
                oVar.f27103c = h2.h.d((ComponentRunningTiltValue) this.f505c);
                ((InterfaceC1065d0) obj).Bd(oVar);
                break;
            case 1:
                ((InterfaceC1098u0) obj).q6((C1336z0) this.f505c, this.b, true);
                break;
            case 2:
                ((InterfaceC1097u) obj).onRemoteMonitorStateChanged((String) this.f505c, this.b);
                break;
            default:
                ((IdCardModule) this.f505c).lambda$callGalleryIDCardPage$7(this.b, (InterfaceC1108z0) obj);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ J(Object obj, int i10, int i11) {
        this.f504a = i11;
        this.f505c = obj;
        this.b = i10;
    }
}
