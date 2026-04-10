package s4;

import V3.b1;
import com.android.camera.module.BaseModule;
import java.util.function.Consumer;

/* JADX INFO: renamed from: s4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3315a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28220a;
    public final /* synthetic */ BaseModule b;

    public /* synthetic */ C3315a(BaseModule baseModule, int i10) {
        this.f28220a = i10;
        this.b = baseModule;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        b1 b1Var = (b1) obj;
        switch (this.f28220a) {
            case 0:
                b1Var.A3(!i.s(this.b.getModuleIndex()), false, false);
                break;
            default:
                b1Var.A3(!i.s(this.b.getModuleIndex()), false, true);
                break;
        }
    }
}
