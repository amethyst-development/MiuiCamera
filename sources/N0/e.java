package N0;

import A3.X1;
import V3.InterfaceC1065d0;
import b0.T;
import java.util.ArrayList;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5585a;
    public final /* synthetic */ int b;

    public /* synthetic */ e(int i10, int i11) {
        this.f5585a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i10;
        switch (this.f5585a) {
            case 0:
                return ((ArrayList) obj).stream().filter(new X1(this.b, 2)).findFirst();
            case 1:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(6, 202) && ((T) Z.a.a().v(T.class)).g() && ((i10 = this.b) == 167 || i10 == 180));
            case 2:
                return ((T3.a) obj).r1(this.b);
            default:
                return Integer.valueOf(((InterfaceC1065d0) obj).D4(this.b));
        }
    }
}
