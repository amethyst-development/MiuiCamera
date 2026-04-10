package Za;

import V3.B;
import V3.InterfaceC1108z0;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10551a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f10552c;

    public /* synthetic */ d(int i10, String str, int i11) {
        this.f10551a = i11;
        this.b = i10;
        this.f10552c = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f10551a) {
            case 0:
                ((InterfaceC1108z0) obj).ub(this.b, this.f10552c);
                break;
            default:
                ((B) obj).B1(this.b, this.f10552c);
                break;
        }
    }
}
