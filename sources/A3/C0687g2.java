package A3;

import h1.InterfaceC2673a;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.g2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0687g2 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f692a;
    public final /* synthetic */ float b;

    public /* synthetic */ C0687g2(float f10, int i10) {
        this.f692a = i10;
        this.b = f10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f692a) {
            case 0:
                ((a4.c) obj).f4(this.b);
                break;
            default:
                ((InterfaceC2673a) obj).qh(this.b);
                break;
        }
    }
}
