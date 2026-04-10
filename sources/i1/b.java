package i1;

import V3.B;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import V3.T0;
import V3.c1;
import V3.e1;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import d3.m;
import h1.InterfaceC2673a;
import java.util.LinkedList;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22561a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.C2.run():void, com.android.camera.fragment.manually.FragmentManuallyExtra.onManuallyDataChanged(com.android.camera.data.data.c, java.lang.String, java.lang.String, boolean, int, int):void, com.android.camera.fragment.mode.more.FragmentMoreModePopup.h7(boolean):void, com.android.camera.module.Camera2Module.onSingleTapUp(int, int, boolean):void, g1.b.accept(java.lang.Object):void, s4.i.Qb():void] */
    public /* synthetic */ b(int i10) {
        this.f22561a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f22561a) {
            case 0:
                ((InterfaceC2673a) obj).ob(true);
                break;
            case 1:
                ((B) obj).a6();
                break;
            case 2:
                ((m) obj).z4(false);
                break;
            case 3:
                LinkedList<Integer> linkedList = FragmentModeSelector.f14432p;
                ((e1) obj).showTopBar(true, new int[0]);
                break;
            case 4:
                ((InterfaceC1065d0) obj).U3(8, -4, 1);
                break;
            case 5:
                ((c1) obj).reInitAlert(true);
                break;
            case 6:
                ((c1) obj).reInitAlert(true);
                break;
            case 7:
                ((T0) obj).g6(false, true);
                break;
            case 8:
                ((InterfaceC1087o0) obj).ha(0.0f);
                break;
            default:
                ((B) obj).i7(523);
                break;
        }
    }
}
