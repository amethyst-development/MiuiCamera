package A3;

import P5.AbstractC0984a;
import b1.InterfaceC1337a;
import com.android.camera.log.LogU;
import com.xiaomi.mimoji.common.module.MimojiModule;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0720q0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f789a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f790c;

    public /* synthetic */ C0720q0(Object obj, int i10, int i11) {
        this.f789a = i11;
        this.f790c = obj;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f789a) {
            case 0:
                Q0 q02 = (Q0) this.f790c;
                q02.getClass();
                b0.V v2 = (b0.V) Z.a.a().v(b0.V.class);
                int iV9 = q02.v9();
                boolean zIsSwitchOn = v2.isSwitchOn(iV9);
                ((com.android.camera.module.J) obj).getCameraManager().getClass();
                StringBuilder sb2 = new StringBuilder("configRawSwitch: ");
                sb2.append(!zIsSwitchOn);
                LogU.i("ConfigChangeImpl", sb2.toString());
                if (this.b == 1) {
                    if (zIsSwitchOn) {
                        Q0.Ld(false);
                        v2.setComponentValue(iV9, "JPEG");
                        int[] iArr = Z.a.i().f21951r;
                        q02.b = iArr;
                        if (iArr == null) {
                            Q0.Ld(false);
                        } else {
                            q02.Ie("n");
                        }
                        G4.a.d("M_manual_", "attr_format", "off");
                    }
                    V3.e1.impl().ifPresent(new A.G0(9));
                    com.android.camera.data.data.v.j0();
                    q02.s(iV9, false);
                    q02.J0();
                    break;
                }
                break;
            case 1:
                AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
                P5.G g2 = (P5.G) this.f790c;
                P5.H h10 = g2.f6521a;
                int i10 = h10.v2;
                int i11 = this.b;
                if (i10 != i11) {
                    h10.v2 = i11;
                }
                P5.K.b0(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            default:
                ((MimojiModule) this.f790c).lambda$startScreenLight$8(this.b, (InterfaceC1337a) obj);
                break;
        }
    }
}
