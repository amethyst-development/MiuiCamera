package L0;

import A.C0534a2;
import A.C0592m0;
import A.C0593m1;
import A.D0;
import A.G0;
import A3.C0668c;
import C3.v0;
import android.view.KeyEvent;
import com.android.camera.fragment.dual.FragmentZoomToggle;
import com.android.camera.log.LogU;
import com.android.camera.module.BaseModule;
import com.android.camera.module.Camera2Module;
import com.android.camera2.compat.theme.custom.mm.top.editor.TopEditorHelperKt;
import com.android.camera2.compat.theme.custom.mm.top.j1;
import java.util.ArrayList;
import java.util.function.Function;
import o3.C3080c;
import o3.C3081d;

/* JADX INFO: renamed from: L0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0919k implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4605a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0919k(Object obj, int i10) {
        this.f4605a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f4605a) {
            case 0:
                InterfaceC0915g interfaceC0915g = (InterfaceC0915g) obj;
                C0929v c0929v = (C0929v) this.b;
                c0929v.getClass();
                boolean z4 = interfaceC0915g.c() == EnumC0933z.f4625a;
                boolean zAnyMatch = M0.f.f().f5072a.stream().anyMatch(new He.b(2));
                float fFloatValue = ((Float) M0.f.f().f5072a.stream().filter(new v0(interfaceC0915g.o(), 1)).findFirst().map(new C0593m1(7)).orElse(Float.valueOf(1.0f))).floatValue();
                EnumC0933z enumC0933zC = interfaceC0915g.c();
                EnumC0933z enumC0933z = EnumC0933z.f4626c;
                ArrayList<InterfaceC0915g> arrayList = c0929v.f4617a;
                if (enumC0933zC == enumC0933z) {
                    arrayList.forEach(new C0534a2(19));
                } else {
                    M0.h selectedIndex = interfaceC0915g.getSelectedIndex();
                    M0.h hVar = M0.h.b;
                    M0.h hVar2 = M0.h.f5078c;
                    String str = "front";
                    if (selectedIndex == hVar) {
                        arrayList.stream().filter(new D0(1)).forEach(new A.F(24));
                        interfaceC0915g.d(hVar2, true);
                        StringBuilder sb2 = new StringBuilder();
                        if (!z4) {
                            str = fFloatValue + "X";
                        }
                        sb2.append(str);
                        sb2.append(", index from 1 to 2");
                        LogU.i("CameraItemManager", sb2.toString());
                    } else if (interfaceC0915g.getSelectedIndex() == M0.h.f5077a) {
                        if (zAnyMatch) {
                            arrayList.forEach(new A.G(24));
                            interfaceC0915g.d(hVar2, true);
                        } else {
                            if (arrayList.stream().anyMatch(new C0924p(M0.f.f().a(interfaceC0915g.q()), 0))) {
                                arrayList.forEach(new C0668c(22));
                            } else {
                                arrayList.forEach(new G0(17));
                            }
                            interfaceC0915g.d(hVar2, true);
                            StringBuilder sb3 = new StringBuilder();
                            if (!z4) {
                                str = fFloatValue + "X";
                            }
                            sb3.append(str);
                            sb3.append(", index from 0 to 2");
                            LogU.i("CameraItemManager", sb3.toString());
                        }
                    }
                }
                arrayList.forEach(new C0592m0(c0929v, 2));
                return Boolean.TRUE;
            case 1:
                return FragmentZoomToggle.wc((FragmentZoomToggle) this.b, (BaseModule) obj);
            case 2:
                return Camera2Module.lambda$performMiHandlePressed$49((KeyEvent) this.b, (V3.J) obj);
            case 3:
                return TopEditorHelperKt.initConfigItem$lambda$7((j1) this.b, obj);
            case 4:
                n9.l tmp0 = (n9.l) this.b;
                kotlin.jvm.internal.l.f(tmp0, "$tmp0");
                return (String) tmp0.invoke(obj);
            default:
                C3081d c3081d = (C3081d) obj;
                C3080c c3080c = (C3080c) this.b;
                c3080c.getClass();
                c3081d.f27067h = o3.p.f27105c;
                p3.g gVarH = Ae.b.h(c3081d, c3080c.f27055c);
                gVarH.d = c3080c.f27058h;
                gVarH.e = c3080c.f27059i;
                return gVarH;
        }
    }
}
