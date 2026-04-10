package A3;

import P5.AbstractC0984a;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.p1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0718p1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f785a;
    public final /* synthetic */ int b;

    public /* synthetic */ C0718p1(int i10, int i11) {
        this.f785a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f785a) {
            case 0:
                b0.U u10 = (b0.U) obj;
                int i10 = this.b;
                String componentValue = u10.getComponentValue(i10);
                String strJ = u10.j(i10);
                if (!componentValue.equals(strJ)) {
                    u10.setComponentValue(i10, strJ);
                    V3.B.impl().ifPresent(new V1(strJ, 0));
                    break;
                }
                break;
            case 1:
                ((V3.c1) obj).alertTopBarOperationTip("ai_beauty_scence", 8, this.b);
                break;
            case 2:
                ((V3.L0) obj).Lh(this.b, false);
                break;
            default:
                ((AbstractC0984a) obj).a(this.b);
                break;
        }
    }
}
