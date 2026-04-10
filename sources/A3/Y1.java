package A3;

import V3.InterfaceC1087o0;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Y1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f629a;
    public final /* synthetic */ float b;

    public /* synthetic */ Y1(float f10, int i10) {
        this.f629a = i10;
        this.b = f10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f629a) {
            case 0:
                ((a4.b) obj).a0(this.b);
                break;
            case 1:
                a4.c cVar = (a4.c) obj;
                com.android.camera.data.data.j.E0(cVar.Ue(this.b));
                cVar.M();
                break;
            default:
                ((InterfaceC1087o0) obj).ha(this.b);
                break;
        }
    }
}
