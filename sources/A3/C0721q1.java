package A3;

import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.q1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0721q1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f791a;
    public final /* synthetic */ int b;

    public /* synthetic */ C0721q1(int i10, int i11) {
        this.f791a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f791a) {
            case 0:
                b0.V v2 = (b0.V) obj;
                int i10 = this.b;
                V3.B.impl().ifPresent(new C0705l0(v2.getComponentValue(i10), v2.i(i10)));
                V3.e1.impl().ifPresent(new A.G(15));
                break;
            case 1:
                ((V3.U) obj).callRemoteOnShutterButtonClick(this.b);
                break;
            default:
                ((V3.L0) obj).Lh(this.b, true);
                break;
        }
    }
}
