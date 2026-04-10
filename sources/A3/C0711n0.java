package A3;

import V3.InterfaceC1065d0;
import b0.C1291c0;
import java.util.function.Function;

/* JADX INFO: renamed from: A3.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0711n0 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f775a;
    public final /* synthetic */ int b;

    public /* synthetic */ C0711n0(int i10, int i11) {
        this.f775a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i10;
        switch (this.f775a) {
            case 0:
                return Boolean.valueOf(((C1291c0) obj).h(this.b));
            default:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(6, 202) && ((b0.T) Z.a.a().v(b0.T.class)).g() && ((i10 = this.b) == 167 || i10 == 180));
        }
    }
}
