package R3;

import P5.AbstractC0984a;
import V3.InterfaceC1065d0;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8158a;
    public final /* synthetic */ int b;

    public /* synthetic */ n(int i10, int i11) {
        this.f8158a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f8158a) {
            case 0:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 16777206) && this.b == 169);
            default:
                return DualVideoModuleBase.lambda$getFocusManager$22(this.b, (AbstractC0984a) obj);
        }
    }
}
