package hd;

import V3.B;
import V3.E0;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1088p;
import V3.InterfaceC1094s0;
import V3.U;
import V3.c1;
import V3.e1;
import com.android.camera.R;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import j2.C2788b;
import java.util.LinkedList;
import java.util.function.Consumer;

/* JADX INFO: renamed from: hd.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class C2701c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22431a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.a0.run():void, A3.C2.run():void, com.android.camera.fragment.g.accept(java.lang.Object):void, com.android.camera.fragment.manually.FragmentManually.onManuallyDataChanged(com.android.camera.data.data.c, java.lang.String, java.lang.String, boolean, int, int):void, com.android.camera.fragment.manually.FragmentManuallyExtra.onManuallyDataChanged(com.android.camera.data.data.c, java.lang.String, java.lang.String, boolean, int, int):void, com.android.camera.fragment.mode.more.FragmentMoreModePopup.a.onComplete(java.lang.Object):void, com.android.camera.fragment.modeselector.FragmentModeSelector.m4():void, com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void, s4.i.Qb():void, v3.w.a(boolean):void, w3.a.b(boolean):void] */
    public /* synthetic */ C2701c(int i10) {
        this.f22431a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = 1;
        switch (this.f22431a) {
            case 0:
                ((E0) obj).td("mimojifu2");
                break;
            case 1:
                ((InterfaceC1088p) obj).onShutterButtonClick(10);
                break;
            case 2:
                ((B) obj).a6();
                break;
            case 3:
                ((InterfaceC1094s0) obj).refreshFragment(SessionDescription.SUPPORTED_SDP_VERSION, R.string.gl9);
                break;
            case 4:
                ((U) obj).showOrHideFriendHostSign(true);
                break;
            case 5:
                LinkedList<Integer> linkedList = FragmentModeSelector.f14432p;
                ((c1) obj).reInitAlert(false);
                e1.impl().ifPresent(new C2788b(i10));
                break;
            case 6:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (!InterfaceC1065d0.mh(242, interfaceC1065d0.u0(2))) {
                    interfaceC1065d0.U3(2, 242, 1);
                }
                break;
            case 7:
                ((S3.d) obj).callHostStopTimer();
                break;
            case 8:
                ((S3.b) obj).Qa(true);
                break;
            case 9:
                ((InterfaceC1064d) obj).h9(false);
                break;
            case 10:
                ((B) obj).v1(4, false);
                break;
            case 11:
                ((e1) obj).updateConfigItem(193);
                break;
            default:
                ((B) obj).i7(524);
                break;
        }
    }
}
