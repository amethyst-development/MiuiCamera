package A3;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class L1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f546a;
    public final /* synthetic */ String b;

    public /* synthetic */ L1(String str, int i10) {
        this.f546a = i10;
        this.b = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f546a) {
            case 0:
                ((V3.c1) obj).alertTopBarOperationTip("handle_camera_function", 0, this.b);
                break;
            case 1:
                ((V3.B) obj).J8(Integer.parseInt(this.b));
                break;
            case 2:
                ((V3.B) obj).va(this.b);
                break;
            case 3:
                ((V3.B) obj).Ta(this.b);
                break;
            default:
                ((V3.B) obj).A4(this.b);
                break;
        }
    }
}
