package gd;

import V3.InterfaceC1065d0;
import V3.O0;
import V3.W0;
import V3.c1;
import V3.e1;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.litegallery.a;
import com.android.camera.module.BaseModule;
import com.android.camera2.compat.theme.custom.mm.top.C1615j;
import java.util.LinkedList;
import java.util.function.Consumer;
import yb.C3718f;

/* JADX INFO: renamed from: gd.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class C2643b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22234a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.fragment.modeselector.FragmentModeSelector.U8():void, com.android.camera.litegallery.GalleryContainerManager.i(com.android.camera.litegallery.a):void, d3.e.accept(java.lang.Object):void, xb.a.a():void] */
    public /* synthetic */ C2643b(int i10) {
        this.f22234a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f22234a) {
            case 0:
                ((InterfaceC1065d0) obj).U3(22, 0, 3);
                break;
            case 1:
                ((BaseModule) obj).updateSATZooming(-2);
                break;
            case 2:
                LinkedList<Integer> linkedList = FragmentModeSelector.f14432p;
                ((c1) obj).hideAlert();
                e1.impl().ifPresent(new C1615j(13));
                break;
            case 3:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (interfaceC1065d0.Wb(6, 202)) {
                    interfaceC1065d0.H2(6, 202, 20);
                }
                break;
            case 4:
                String str = GalleryContainerManager.f15485s;
                ((a.InterfaceC0215a) obj).a();
                break;
            case 5:
                ((W0) obj).Ng(true);
                break;
            case 6:
                ((c1) obj).setRecordingTimeState(1);
                break;
            case 7:
                O0 o02 = (O0) obj;
                o02.ga();
                o02.vg();
                break;
            default:
                ((C3718f) obj).f30381a.clear();
                break;
        }
    }
}
