package L9;

import V3.InterfaceC1098u0;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4830a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ e(int i10, ArrayList arrayList) {
        this.f4830a = i10;
        this.b = arrayList;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f4830a) {
            case 0:
                this.b.add(((K9.b) obj).f4261a);
                break;
            default:
                ((InterfaceC1098u0) obj).d9(this.b);
                break;
        }
    }
}
