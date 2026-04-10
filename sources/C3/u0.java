package C3;

import V3.InterfaceC1087o0;
import android.graphics.Rect;
import com.android.camera.module.BaseModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.Consumer;
import o3.C3081d;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1604a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1605c;
    public final /* synthetic */ Object d;

    public /* synthetic */ u0(int i10, Object obj, Object obj2, Object obj3) {
        this.f1604a = i10;
        this.b = obj;
        this.f1605c = obj2;
        this.d = obj3;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f1604a) {
            case 0:
                InterfaceC1087o0 interfaceC1087o0 = (InterfaceC1087o0) obj;
                w0 w0Var = (w0) this.b;
                w0Var.getClass();
                boolean zNc = interfaceC1087o0.Nc();
                d5.m mVar = (d5.m) this.d;
                if (!zNc) {
                    interfaceC1087o0.e2(mVar);
                    break;
                } else {
                    int i10 = w0Var.f1627x;
                    BaseModule baseModule = (BaseModule) this.f1605c;
                    if (i10 >= baseModule.getCameraManager().I0().F0() && !baseModule.getCameraManager().I0().i0()) {
                        Rect rect = mVar.f20683a;
                        baseModule.getTrackInfo().a(mVar);
                        if (mVar.a() && (baseModule.getCameraManager().I0().Q0() || baseModule.getCameraManager().I0().g0())) {
                            baseModule.getCameraManager().I0().J0(rect, false);
                        } else if (mVar.f20684c != 1 && baseModule.getCameraManager().I0().g0() && w0Var.f1627x > baseModule.getCameraManager().I0().F0()) {
                            baseModule.getCameraManager().I0().J0(rect, true);
                        }
                        break;
                    }
                }
                break;
            default:
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                ArrayList arrayList = (ArrayList) this.b;
                Integer num2 = (Integer) this.f1605c;
                if (iIntValue == 240) {
                    C3081d c3081d = new C3081d(num2.intValue());
                    c3081d.b();
                    c3081d.f27063a = 4;
                    arrayList.add(c3081d);
                } else {
                    C3081d c3081d2 = new C3081d(num2.intValue());
                    int iIntValue2 = num.intValue();
                    c3081d2.b();
                    c3081d2.f27063a = 2;
                    c3081d2.f27064c = iIntValue2;
                    arrayList.add(c3081d2);
                }
                ((HashMap) this.d).put(num2, arrayList);
                break;
        }
    }
}
