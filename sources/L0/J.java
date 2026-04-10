package L0;

import V3.InterfaceC1087o0;
import androidx.fragment.app.Fragment;
import b0.C1336z0;
import com.android.camera.fragment.manually.FragmentProPanel;
import com.android.camera.log.LogU;
import com.android.camera.module.Camera2Module;
import com.android.camera2.compat.theme.custom.mm.top.editor.FragmentTopEditor;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4516a;
    public final /* synthetic */ Object b;

    public /* synthetic */ J(Object obj, int i10) {
        this.f4516a = i10;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010c  */
    @Override // java.util.function.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        switch (this.f4516a) {
            case 0:
                X x2 = (X) this.b;
                x2.getClass();
                int iOrdinal = ((InterfaceC0915g) obj).q().ordinal();
                A a10 = A.FULL;
                A a11 = A.MINI;
                if (iOrdinal == 2) {
                    C0929v c0929v = x2.b;
                    c0929v.getClass();
                    LogU.i("CameraItemManager", "expandBottom: ");
                    if (!c0929v.f()) {
                        for (InterfaceC0915g interfaceC0915g : c0929v.f4617a) {
                            if (interfaceC0915g.isVisible()) {
                                int iOrdinal2 = interfaceC0915g.q().ordinal();
                                H h10 = c0929v.b;
                                if (iOrdinal2 != 2) {
                                    if (iOrdinal2 == 3 || iOrdinal2 == 4) {
                                        interfaceC0915g.e(a11, h10, true);
                                    } else if (iOrdinal2 != 5) {
                                    }
                                }
                                interfaceC0915g.e(a10, h10, true);
                            }
                        }
                    }
                } else if (iOrdinal == 3 || iOrdinal == 4) {
                    C0929v c0929v2 = x2.b;
                    c0929v2.getClass();
                    LogU.i("CameraItemManager", "expandOrShrinkTop: ");
                    if (!c0929v2.f()) {
                        ArrayList<InterfaceC0915g> arrayList = c0929v2.f4617a;
                        if (!arrayList.isEmpty()) {
                            boolean z4 = com.android.camera.data.data.v.g().f21748a == 1;
                            for (InterfaceC0915g interfaceC0915g2 : arrayList) {
                                if (interfaceC0915g2.isVisible()) {
                                    A aK = interfaceC0915g2.k();
                                    int iOrdinal3 = interfaceC0915g2.q().ordinal();
                                    H h11 = c0929v2.b;
                                    switch (iOrdinal3) {
                                        case 1:
                                            if (aK != a11 && aK != a10 && !aK.a()) {
                                                interfaceC0915g2.e(aK, h11, true);
                                            } else if (z4) {
                                                interfaceC0915g2.e(A.UP, h11, true);
                                            } else {
                                                interfaceC0915g2.e(A.UP_FULL, h11, true);
                                            }
                                            break;
                                        case 2:
                                        case 5:
                                            interfaceC0915g2.e(a11, h11, true);
                                            break;
                                        case 3:
                                        case 4:
                                            interfaceC0915g2.e(a10, h11, true);
                                            break;
                                        case 6:
                                            if (aK != a11 && aK != a10 && !aK.a()) {
                                                interfaceC0915g2.e(aK, h11, true);
                                            } else if (z4) {
                                                interfaceC0915g2.e(A.DOWN, h11, true);
                                            } else {
                                                interfaceC0915g2.e(A.DOWN_FULL, h11, true);
                                            }
                                            break;
                                    }
                                }
                            }
                        }
                    }
                } else if (iOrdinal != 5) {
                    if (iOrdinal == 6) {
                    }
                }
                return Boolean.TRUE;
            case 1:
                C1336z0.a aVar = (C1336z0.a) obj;
                ((C1336z0) this.b).getClass();
                String str = aVar.f11330a;
                com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                dVar.f12793c = -1;
                dVar.d = -1;
                dVar.e = -1;
                dVar.f12794f = -1;
                dVar.f12797i = -1;
                dVar.f12798j = -1;
                dVar.f12814z = 0;
                dVar.f12804p = str;
                dVar.f12799k = aVar.b;
                return dVar;
            case 2:
                return ((Camera2Module) this.b).lambda$prepareNormalCapture$3((InterfaceC1087o0) obj);
            case 3:
                return FragmentTopEditor.provideAnimateElement$lambda$1((C3.a0) this.b, obj);
            default:
                return (Fragment) ((List) obj).get(((FragmentProPanel) this.b).e.getCurrentItem());
        }
    }
}
