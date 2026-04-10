package f0;

import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.N0;
import V3.O0;
import V3.c1;
import V3.e1;
import V3.j1;
import bb.InterfaceC1367a;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import com.android.camera.fragment.settings.ValueListPreferenceFragment;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.fragment.top.C1528o;
import j2.C2788b;
import java.util.LinkedList;
import java.util.function.Consumer;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: f0.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2288A implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21747a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.features.mode.doc.DocModule.onTransitionDone():void, com.android.camera.fragment.manually.FragmentManually.showOrHideExtra(com.android.camera.data.data.c, int, boolean):void, com.android.camera.fragment.modeselector.FragmentModeSelector.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void, com.android.camera2.compat.theme.custom.mm.top.g1.accept(java.lang.Object):void, com.xiaomi.camera.features.ocr.ui.fragments.FragmentOCRContent.sc():void, f0.B.k(int):void] */
    public /* synthetic */ C2288A(int i10) {
        this.f21747a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = 5;
        switch (this.f21747a) {
            case 0:
                M0.i iVar = (M0.i) obj;
                M0.h hVar = iVar.f5080c;
                if (hVar == M0.h.b) {
                    iVar.b = L0.A.UP;
                } else if (hVar == M0.h.f5078c) {
                    iVar.b = L0.A.DOWN;
                }
                break;
            case 1:
                ((c1) obj).reInitAlert(true);
                break;
            case 2:
                if (((InterfaceC1065d0) obj).Wb(7, 254)) {
                    N0.impl().ifPresent(new C1528o(15));
                }
                break;
            case 3:
                ((InterfaceC1367a) obj).P2(true);
                break;
            case 4:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                LinkedList<Integer> linkedList = FragmentModeSelector.f14432p;
                if (!InterfaceC1065d0.mh(242, interfaceC1065d0.u0(2))) {
                    interfaceC1065d0.U3(2, 242, 1);
                }
                break;
            case 5:
                ((j1) obj).dismiss(2, 7);
                break;
            case 6:
                e1.impl().ifPresent(new C1527n(26));
                ((c1) obj).alertFlashFrontAdjustSwitchLayout(false, false);
                break;
            case 7:
                InterfaceC1065d0 interfaceC1065d02 = (InterfaceC1065d0) obj;
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                interfaceC1065d02.U3(C3594c.d() ? 8 : 22, 268435448, 3);
                break;
            case 8:
                int i11 = ValueListPreferenceFragment.f14584d0;
                ((V3.Z) obj).Og(null);
                break;
            case 9:
                ((InterfaceC1064d) obj).h9(false);
                break;
            case 10:
                ((O0) obj).B2(5);
                break;
            case 11:
                ((y2.g) obj).wg();
                break;
            default:
                if (InterfaceC1065d0.mh(245, ((InterfaceC1065d0) obj).u0(2))) {
                    InterfaceC1065d0.impl().ifPresent(new C2788b(i10));
                }
                break;
        }
    }
}
