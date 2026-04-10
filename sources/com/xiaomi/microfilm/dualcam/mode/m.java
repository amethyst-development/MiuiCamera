package com.xiaomi.microfilm.dualcam.mode;

import L0.X;
import V3.InterfaceC1065d0;
import V3.e1;
import com.android.camera.R;
import com.android.camera.module.BaseModule;
import com.xiaomi.microfilm.vlog.vv.FragmentVVPreview;
import com.xiaomi.mimoji.common.module.MimojiModule;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class m implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18757a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [H1.e.onClick(android.view.View):void, com.android.camera.features.mode.capture.i.accept(java.lang.Object):void, com.android.camera.fragment.manually.FragmentManuallyExtra.onDestroyView():void, com.android.camera.fragment.smartComposition.FragmentSmartComposition.Zc():void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.onConnectivityStateChanged(I0.c):void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.setFlashMode(java.lang.String):void, com.xiaomi.mimoji.common.module.MimojiModule.setAutoFlashTargetState(boolean):void, s4.e.G6(com.android.camera.ui.seekbar.TimerBurstSeekBar, float, int, int):void] */
    public /* synthetic */ m(int i10) {
        this.f18757a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18757a) {
            case 0:
                ((J0.a) obj).c(R.string.gkv);
                break;
            case 1:
                ((X) obj).f4549x = 0;
                break;
            case 2:
                ((InterfaceC1065d0) obj).h5(65532);
                break;
            case 3:
                ((Rc.f) obj).Zf();
                break;
            case 4:
                MimojiModule.lambda$setAutoFlashTargetState$1((e1) obj);
                break;
            case 5:
                ((BaseModule) obj).enableCameraControls(false);
                break;
            case 6:
                ((InterfaceC1065d0) obj).U3(7, 254, 1);
                break;
            case 7:
                ((S3.j) obj).C0(4);
                break;
            case 8:
                ((e1) obj).updateConfigItem(170);
                break;
            default:
                ((y2.f) obj).rh(true);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.xiaomi.microfilm.vlog.vv.FragmentVVGallery.onClick(android.view.View):void] */
    public /* synthetic */ m(FragmentVVPreview fragmentVVPreview) {
        this.f18757a = 2;
    }
}
