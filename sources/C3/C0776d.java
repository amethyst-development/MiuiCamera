package C3;

import V3.b1;
import V3.c1;
import java.util.function.Consumer;

/* JADX INFO: renamed from: C3.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0776d implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1444a;
    public final /* synthetic */ int b;

    public /* synthetic */ C0776d(int i10, int i11) {
        this.f1444a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f1444a) {
            case 0:
                ((c1) obj).alertTopBarOperationTip("ai_beauty_scence", 0, this.b);
                break;
            case 1:
                ((a4.c) obj).X(this.b);
                break;
            default:
                ((b1) obj).W4(this.b);
                break;
        }
    }
}
