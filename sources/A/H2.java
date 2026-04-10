package A;

import L0.InterfaceC0915g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1070g;
import V3.InterfaceC1088p;
import V3.InterfaceC1094s0;
import V3.InterfaceC1095t;
import a4.InterfaceC1160a;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import b0.C1321s;
import com.android.camera.CameraPreferenceActivity;
import com.android.camera.features.mode.street.StreetModule;
import com.android.camera.fragment.clone.FragmentCloneProcess;
import com.android.camera.module.LongExposureModule;
import com.android.camera.module.VideoModule;
import com.android.camera.module.video.SlowMotionModule;
import com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManuallyExtra;
import com.android.camera2.compat.theme.custom.mm.top.C1598b0;
import com.android.camera2.compat.theme.custom.mm.top.C1628p0;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughImageView;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.FragmentExtraTopConfig;
import f0.C2311m;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H2 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45a;
    public final /* synthetic */ Object b;

    public /* synthetic */ H2(Object obj, int i10) {
        this.f45a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object obj2 = this.b;
        switch (this.f45a) {
            case 0:
                int i10 = CameraPreferenceActivity.f12144i;
                CameraPreferenceActivity cameraPreferenceActivity = (CameraPreferenceActivity) obj2;
                cameraPreferenceActivity.getClass();
                ((V3.Z) obj).Og(cameraPreferenceActivity);
                break;
            case 1:
                ((InterfaceC1094s0) obj).importFileContent((Uri) obj2);
                break;
            case 2:
                M0.i iVar = (M0.i) obj;
                InterfaceC0915g interfaceC0915g = (InterfaceC0915g) obj2;
                if (iVar.f5079a == interfaceC0915g.o()) {
                    interfaceC0915g.d(iVar.f5080c, true);
                }
                break;
            case 3:
                ((K9.a) obj2).e.add((K9.b) obj);
                break;
            case 4:
                M5.g gVar = (M5.g) obj2;
                gVar.b.get().getActualCameraId();
                ((T3.a) obj).Q6(gVar.f5106c);
                break;
            case 5:
                ((F1.y) obj2).invoke(obj);
                break;
            case 6:
                ((R3.q) obj2).b.getClass();
                ((X3.c) obj).notifySpecifyDataSetChange(O9.f.pref_camera_whitebalance_title_abbr);
                break;
            case 7:
                ((InterfaceC1065d0) obj).Bd((o3.o) obj2);
                break;
            case 8:
                ((FragmentCloneProcess) obj2).Fh((InterfaceC1088p) obj);
                break;
            case 9:
                ((C1321s) obj2).invoke(obj);
                break;
            case 10:
                ((StreetModule) obj2).lambda$resetLaunchSource$4((FragmentActivity) obj);
                break;
            case 11:
                com.android.camera.data.data.w wVar = (com.android.camera.data.data.w) obj;
                List list = (List) obj2;
                if (list != null && list.contains(wVar.f12825c)) {
                    wVar.f12827g = true;
                } else {
                    wVar.f12827g = false;
                }
                break;
            case 12:
                ((com.android.camera.fragment.manually.adapter.a) obj2).f14345k = ((a4.d) obj).e0();
                break;
            case 13:
                ((V3.r) obj).B7((View) obj2);
                break;
            case 14:
                ((InterfaceC1070g) obj).E5(LongExposureModule.this.mRecordingTime, "");
                break;
            case 15:
                ((VideoModule) obj2).lambda$prepareRecordingUI$16((InterfaceC1160a) obj);
                break;
            case 16:
                ((SlowMotionModule) obj2).lambda$updateSuperSlowMotionMotionUi$4((V3.S0) obj);
                break;
            case 17:
                ((FragmentFriendDisplay) obj2).lambda$refreshRatioTargetStyle$7((V3.P0) obj);
                break;
            case 18:
                ((FragmentCineManually) obj2).lambda$initLandscapeCineManuallyLayout$4((FrameLayout.LayoutParams) obj);
                break;
            case 19:
                ((FragmentCineManuallyExtra) obj2).lambda$updateView$0((InterfaceC1095t) obj);
                break;
            case 20:
                TopBarUtils.lambda$getCarPanningItemBuilder$47((C2311m) obj2, (V3.c1) obj);
                break;
            case 21:
                ((C1598b0) obj2).invoke(obj);
                break;
            case 22:
                ((C1628p0) obj2).invoke(obj);
                break;
            case 23:
                ((C1598b0) obj2).invoke(obj);
                break;
            case 24:
                ((C1321s) obj2).invoke(obj);
                break;
            case 25:
                ((Eg.B) obj2).invoke(obj);
                break;
            case 26:
                ((F1.y) obj2).invoke(obj);
                break;
            case 27:
                ((Eg.B) obj2).invoke(obj);
                break;
            case 28:
                ((Eg.B) obj2).invoke(obj);
                break;
            default:
                FragmentExtraTopConfig.lambda$hideConfigItem$6((int[]) obj2, (StrikethroughImageView) obj);
                break;
        }
    }
}
