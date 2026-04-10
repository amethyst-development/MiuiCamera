package A3;

import java.util.Objects;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class B0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f441a;
    public final /* synthetic */ String b;

    public /* synthetic */ B0(String str, int i10) {
        this.f441a = i10;
        this.b = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f441a) {
            case 0:
                ((V3.U) obj).callRemoteOnGradienterChanged(this.b);
                break;
            case 1:
                ((V3.B) obj).Vg(8, this.b);
                break;
            case 2:
                ((V3.c1) obj).alertFlashFrontAdjustSwitchLayout(Objects.equals(this.b, "107"), false);
                break;
            case 3:
                ((V3.L0) obj).tg(this.b, null);
                break;
            default:
                ((V3.B) obj).X1(this.b);
                break;
        }
    }
}
