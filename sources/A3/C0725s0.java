package A3;

import V3.InterfaceC1086o;
import V3.InterfaceC1096t0;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0725s0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f809a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ C0725s0(boolean z4, int i10) {
        this.f809a = i10;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f809a) {
            case 0:
                ((V3.j1) obj).a5(this.b ? 1.0f : 0.5f);
                break;
            case 1:
                ((a4.d) obj).changeViewAccessibility(this.b);
                break;
            case 2:
                ((V3.c1) obj).alertFlashFrontAdjustSwitchLayout(true, this.b);
                break;
            case 3:
                ((V3.f1) obj).onExtraMenuVisibilityChange(this.b);
                break;
            case 4:
                ((InterfaceC1096t0) obj).changeViewAccessibility(this.b);
                break;
            case 5:
                boolean z4 = this.b;
                ((InterfaceC1086o) obj).getClass();
                break;
            default:
                ((V3.e1) obj).changeViewAccessibility(this.b);
                break;
        }
    }
}
