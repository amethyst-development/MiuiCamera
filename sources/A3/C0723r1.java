package A3;

import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.r1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0723r1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f797a;
    public final /* synthetic */ String b;

    public /* synthetic */ C0723r1(String str, int i10) {
        this.f797a = i10;
        this.b = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f797a) {
            case 0:
                ((V3.c1) obj).alertTopBarOperationTip("handle_camera_function", 0, this.b);
                break;
            default:
                ((V3.B) obj).B1(210, this.b);
                break;
        }
    }
}
