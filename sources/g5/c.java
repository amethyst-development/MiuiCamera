package g5;

import V3.B;
import V3.D0;
import V3.E0;
import V3.InterfaceC1064d;
import V3.InterfaceC1086o;
import V3.InterfaceC1088p;
import V3.O0;
import V3.c1;
import bb.InterfaceC1367a;
import com.android.camera.ui.DragLayout;
import com.android.camera.ui.d0;
import com.xiaomi.camera.features.ocr.ui.fragments.FragmentOCR;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22216a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.D1.run():void, A3.B2.run():void, com.android.camera.ActivityBase.rj():void, com.android.camera.features.mode.doc.DocModule.beforeGotoGallery():void, com.android.camera.fragment.clone.FragmentCloneProcess.ri():void, com.android.camera.fragment.mode.more.FragmentMoreModePopup.V2():void, g5.d.h0():void, i1.a.onBegin(java.lang.Object, java.util.Collection<miuix.animation.listener.UpdateInfo>):void, s4.i.Qb():void, s4.i.Z9(int):boolean, v3.w.g(android.hardware.camera2.CaptureResult, P5.a1$a, boolean):void] */
    public /* synthetic */ c(int i10) {
        this.f22216a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f22216a) {
            case 0:
                DragLayout.c cVar = (DragLayout.c) obj;
                if (cVar != null) {
                    cVar.h0();
                }
                break;
            case 1:
                ((E0) obj).td("mimojifu2");
                break;
            case 2:
                ((InterfaceC1064d) obj).W0(false);
                break;
            case 3:
                ((InterfaceC1088p) obj).onReviewDoneClicked();
                break;
            case 4:
                ((InterfaceC1367a) obj).P2(false);
                break;
            case 5:
                ((D0) obj).Sf(false);
                break;
            case 6:
                ((d0) obj).Td(2);
                break;
            case 7:
                ((c1) obj).alertAutoHibernationDescTip("auto_hibernation_desc", 8, Aa.c.spaceIsLow_content_timerburst_infinity_storage_priority_immediately, -1L);
                break;
            case 8:
                ((c1) obj).setRecordingTimeState(1);
                break;
            case 9:
                float f10 = FragmentOCR.f18371h;
                ((InterfaceC1086o) obj).ib(35, true, false, new Object[0]);
                break;
            case 10:
                O0 o02 = (O0) obj;
                o02.ga();
                o02.vg();
                break;
            default:
                ((B) obj).i7(523);
                break;
        }
    }
}
