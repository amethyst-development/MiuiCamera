package M5;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5100a;
    public final /* synthetic */ int b;

    public /* synthetic */ d(int i10, int i11) {
        this.f5100a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f5100a) {
            case 0:
                ((a4.d) obj).U6(this.b, true);
                break;
            default:
                s4.e eVar = (s4.e) obj;
                int i10 = this.b;
                eVar.f28225a.f28223a = i10 - 1;
                if (i10 > 1) {
                    eVar.d = true;
                }
                break;
        }
    }
}
