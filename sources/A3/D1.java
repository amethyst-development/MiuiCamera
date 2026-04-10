package A3;

import V3.InterfaceC1065d0;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class D1 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f453a;
    public final /* synthetic */ int b;

    public /* synthetic */ D1(int i10, int i11) {
        this.f453a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f453a) {
            case 0:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (this.b == 164) {
                    return Boolean.valueOf(!interfaceC1065d0.Wb(2, -7));
                }
                return Boolean.valueOf((interfaceC1065d0.Wb(7, 254) || interfaceC1065d0.Wb(7, 185)) ? false : true);
            case 1:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 16777206) && this.b == 169);
            default:
                return Boolean.valueOf(((e0.f) obj).g(this.b));
        }
    }
}
