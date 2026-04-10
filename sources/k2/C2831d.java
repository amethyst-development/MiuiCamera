package k2;

import V3.A0;
import V3.B;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.e1;
import Xb.p;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import java.util.LinkedList;
import java.util.function.Consumer;
import org.apache.poi.hssf.record.UnknownRecord;

/* JADX INFO: renamed from: k2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2831d implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23150a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.fragment.g.accept(java.lang.Object):void, com.android.camera.fragment.mode.more.FragmentMoreModeTab.ah():void, com.android.camera.fragment.modeselector.FragmentModeSelector.onResume():void, com.android.camera.module.Camera2Module.multiCapture():boolean, com.xiaomi.camera.features.ocr.ui.fragments.FragmentOCRContent.Zc(boolean):void, s4.i.xd(int, int):void, v3.w.k(android.hardware.camera2.CaptureResult, P5.a1$a, int):void] */
    public /* synthetic */ C2831d(int i10) {
        this.f23150a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f23150a) {
            case 0:
                A0 a02 = (A0) obj;
                a02.Oh(0, true);
                a02.eh();
                break;
            case 1:
                LinkedList<Integer> linkedList = FragmentModeSelector.f14432p;
                ((e1) obj).showTopBar(true, new int[0]);
                break;
            case 2:
                FragmentActivity fragmentActivity = (FragmentActivity) obj;
                p.b(fragmentActivity, null, fragmentActivity.getResources().getText(Aa.c.spaceIsLow_content_timerburst_infinity_storage_priority), fragmentActivity.getText(Aa.c.dialog_ok), null, null, null, null, null);
                break;
            case 3:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (!interfaceC1065d0.M8(7, 16)) {
                    interfaceC1065d0.H2(7, 1, 21);
                }
                if (!interfaceC1065d0.M8(6, 16)) {
                    interfaceC1065d0.H2(6, 1, 21);
                }
                if (!interfaceC1065d0.M8(4, 16)) {
                    interfaceC1065d0.H2(4, 1, 21);
                }
                break;
            case 4:
                ((B) obj).fc("d", 193, 196, UnknownRecord.PHONETICPR_00EF, 201, 206, 267);
                break;
            case 5:
                ((InterfaceC1064d) obj).h9(false);
                break;
            default:
                ((B) obj).v1(4, true);
                break;
        }
    }
}
