package g1;

import V3.B;
import V3.D0;
import V3.H;
import V3.InterfaceC1069f0;
import V3.InterfaceC1070g;
import V3.c1;
import V3.e1;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.ui.DragLayout;
import h1.InterfaceC2673a;
import java.util.LinkedList;
import java.util.function.Consumer;

/* JADX INFO: renamed from: g1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2621b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22196a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.A1.run():void, A3.C2.run():void, com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule.lambda$onInactive$8():void, com.android.camera.fragment.manually.FragmentManuallyExtra.onManuallyDataChanged(com.android.camera.data.data.c, java.lang.String, java.lang.String, boolean, int, int):void, com.android.camera.fragment.mode.FragmentMoreModeBase.Ac(com.android.camera.fragment.mode.FragmentMoreModeBase):void, com.android.camera.fragment.mode.more.FragmentMoreModePopup.Gd():void, com.android.camera.fragment.modeselector.FragmentModeSelector.J9():void, com.android.camera.module.VideoBase.hideAlert():void, com.android.camera.module.VideoBase.onReviewDoneClicked():void, g5.d.Z5():void, i1.a.onBegin(java.lang.Object, java.util.Collection<miuix.animation.listener.UpdateInfo>):void, s4.i.Qb():void] */
    public /* synthetic */ C2621b(int i10) {
        this.f22196a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f22196a) {
            case 0:
                ((InterfaceC1069f0) obj).hide();
                break;
            case 1:
                DragLayout.c cVar = (DragLayout.c) obj;
                if (cVar != null) {
                    cVar.Z5();
                }
                break;
            case 2:
                ((InterfaceC2673a) obj).ob(false);
                break;
            case 3:
                ((H) obj).k9();
                break;
            case 4:
                ((e1) obj).showTopBar(true, new int[0]);
                break;
            case 5:
                D0 d02 = (D0) obj;
                if (d02.isExpanded()) {
                    d02.U8();
                }
                break;
            case 6:
                LinkedList<Integer> linkedList = FragmentModeSelector.f14432p;
                ((c1) obj).reInitAlert(false);
                e1.impl().ifPresent(new i1.b(3));
                break;
            case 7:
                String str = GalleryContainerManager.f15485s;
                ((GalleryContainerManager.a) obj).v9();
                break;
            case 8:
                ((S3.d) obj).onSocketClose();
                break;
            case 9:
                ((c1) obj).setRecordingTimeState(1);
                break;
            case 10:
                ((InterfaceC1070g) obj).I2(8, Aa.c.spaceIsLow_content_timerburst_infinity_storage_priority_immediately);
                break;
            case 11:
                FragmentActivity fragmentActivity = (FragmentActivity) obj;
                fragmentActivity.setResult(0, new Intent());
                fragmentActivity.finish();
                break;
            default:
                ((B) obj).Ie("d");
                break;
        }
    }
}
