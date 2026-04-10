package A3;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class V1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f612a;
    public final /* synthetic */ String b;

    public /* synthetic */ V1(String str, int i10) {
        this.f612a = i10;
        this.b = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        V3.B b = (V3.B) obj;
        switch (this.f612a) {
            case 0:
                b.B1(210, this.b);
                break;
            default:
                b.va(this.b);
                break;
        }
    }
}
