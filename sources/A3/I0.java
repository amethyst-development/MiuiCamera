package A3;

import V3.InterfaceC1065d0;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class I0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f493a;
    public final /* synthetic */ int b;

    public /* synthetic */ I0(int i10, int i11) {
        this.f493a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f493a) {
            case 0:
                ((InterfaceC1065d0) obj).U3(7, 65520, this.b == 0 ? 3 : 2);
                break;
            case 1:
                V3.A0 a02 = (V3.A0) obj;
                int i10 = this.b;
                if (i10 != 219 && i10 != 208 && i10 != 207 && i10 != 164 && i10 != 226 && i10 != 212) {
                    a02.s0(true);
                    break;
                }
                break;
            default:
                ((X3.c) obj).notifySpecifyDataSetChange(this.b);
                break;
        }
    }
}
