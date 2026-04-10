package A3;

import V3.InterfaceC1064d;
import com.android.camera.fragment.settings.common.OtherSettingFragments;
import com.android.camera.log.LogU;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.TimeFreezeModule;
import f0.C2288A;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class G implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f469a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.module.Camera2Module.handledSuperNightResult():void, com.android.camera.module.Camera2Module.lambda$startNormalCapture$6(androidx.fragment.app.FragmentActivity):void, com.android.camera.module.TimeFreezeModule.setFrameAvailable(boolean):void] */
    public /* synthetic */ G(int i10) {
        this.f469a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f469a) {
            case 0:
                LogU.i("ConfigChangeImpl", "onClick trackManuallyResetDialogCancel");
                G4.a.c(167, "reset_params_click", Boolean.FALSE);
                break;
            case 1:
                Camera2Module.lambda$startNormalCapture$5();
                break;
            case 2:
                TimeFreezeModule.lambda$setFrameAvailable$2();
                break;
            case 3:
                InterfaceC1064d.impl().ifPresent(new C2288A(9));
                break;
            default:
                ArrayList arrayList = OtherSettingFragments.f14599f0;
                G4.a.b(0, "attr_restore");
                LogU.i("OtherSettingFragments", "restorePreferences onClick negative");
                break;
        }
    }
}
