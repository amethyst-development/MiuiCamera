package O1;

import V3.InterfaceC1087o0;
import V3.J;
import b0.C1283A;
import com.android.camera.fragment.dual.FragmentZoomToggle;
import com.android.camera.fragment.top.FragmentTopMenu;
import com.android.camera.module.Camera2Module;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5939a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f5939a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f5939a) {
            case 0:
                return (Boolean) ((K4.q) this.b).invoke(obj);
            case 1:
                return Boolean.valueOf(((J) obj).G1(((FragmentZoomToggle) this.b).e));
            case 2:
                return (Boolean) ((Eg.B) this.b).invoke(obj);
            case 3:
                return Boolean.valueOf(((C1283A) obj).getComponentValue(((FragmentTopMenu) this.b).mCurrentMode).equals(com.android.camera.data.data.c.VALUE_ON));
            case 4:
                return ((Camera2Module) this.b).lambda$getDebugInfo$50((InterfaceC1087o0) obj);
            default:
                return (Boolean) ((K4.q) this.b).invoke(obj);
        }
    }
}
