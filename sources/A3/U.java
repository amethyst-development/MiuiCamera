package A3;

import P5.AbstractC0984a;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import b1.InterfaceC1337a;
import com.android.camera.features.mode.pro.photo.ProModule;
import com.android.camera.fragment.BaseFragmentPagerAdapter;
import com.android.camera.fragment.manually.adapter.ManuallyConfigAdapter;
import com.android.camera.module.VideoModule;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.ArrayList;
import java.util.function.Function;
import s3.InterfaceC3310f;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class U implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f582a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.K0.accept(java.lang.Object):void, A3.Q0.F1(int):void, A3.Q0.f8(int):void, B3.j.i(android.hardware.camera2.CaptureResult):boolean, K2.g.invoke(java.lang.Object):java.lang.Object, P5.g.p0():boolean, com.android.camera.Camera.zj(com.android.camera.Camera, E3.i):void, com.android.camera.features.mode.capture.CaptureModule.isCaptureWillCostHugeMemory():boolean, com.android.camera.features.mode.night.photo.NightModule.updateBeauty():void, com.android.camera.features.mode.portrait.PortraitModule.isCaptureWillCostHugeMemory():boolean, com.android.camera.features.mode.pro.photo.ProModule.updateMfnr(boolean):void, com.android.camera.fragment.bottom.FragmentBottomPopupTips.onShot(X.h):void, com.android.camera.fragment.dual.FragmentZoomPanel.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void, com.android.camera.fragment.dual.FragmentZoomToggle.notifyAfterFrameAvailable(int):void, com.android.camera.fragment.fastmotion.FragmentFastMotionPro.J3():void, com.android.camera.fragment.manually.adapter.n.<init>(android.content.Context, int, com.android.camera.features.mode.cinematic.FragmentCinematicDollyPanel):void, com.android.camera.fragment.top.FragmentTopAlert.alertAudioZoomIndicator(boolean):void, com.android.camera.module.BaseModule.getWindowOpt():java.util.Optional<android.view.Window>, com.android.camera.module.Camera2Module.getFixTimeForBackSAT(P5.g):long, com.android.camera.module.Camera2Module.updateBeauty():void, com.android.camera.module.Camera2Module.updateFaceAgeAnalyze():void, com.android.camera.module.VideoModule.captureIntentRelated():void, com.android.camera2.compat.theme.custom.mm.adapter.HorizontalManuallyDualLensSliderDrawAdapter.initValue(boolean):void, com.android.camera2.compat.theme.custom.mm.adapter.HorizontalNonSATSliderDrawAdapter.initValue(boolean):void, com.android.camera2.compat.theme.custom.mm.top.MainTopBar.onClick(android.view.View):void, com.google.android.material.color.utilities.MaterialDynamicColors.onSecondary():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onTertiary():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.shadow():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.surfaceDim():com.google.android.material.color.utilities.DynamicColor, com.xiaomi.milive.mode.MiLiveMasterModule.updateFaceAgeAnalyze():void, v3.z.accept(java.lang.Object):void] */
    public /* synthetic */ U(int i10) {
        this.f582a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f582a) {
            case 0:
                return ((com.android.camera.module.J) obj).getModuleCallback();
            case 1:
                return Boolean.valueOf(((AbstractC0984a) obj).O());
            case 2:
                return ProModule.lambda$updateMfnr$3((b0.A0) obj);
            case 3:
                return Integer.valueOf(((ArrayList) obj).size());
            case 4:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                return Boolean.valueOf(interfaceC1065d0.u0(6).stream().anyMatch(new L0.U(interfaceC1065d0, 1)));
            case 5:
                return ((InterfaceC1064d) obj).f9();
            case 6:
                return Integer.valueOf(((ManuallyConfigAdapter) ((RecyclerView.Adapter) obj)).d);
            case 7:
                return ((InterfaceC3310f) obj).G();
            case 8:
                return ((a4.c) obj).F();
            case 9:
                return ((FragmentActivity) obj).getWindow();
            case 10:
                return VideoModule.lambda$captureIntentRelated$40((FragmentActivity) obj);
            case 11:
                return Boolean.valueOf(((a4.d) obj).m5());
            case 12:
                return MaterialDynamicColors.lambda$onSecondary$71((DynamicScheme) obj);
            case 13:
                return MaterialDynamicColors.lambda$surfaceDim$18((DynamicScheme) obj);
            case 14:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 15:
                return MaterialDynamicColors.lambda$shadow$47((DynamicScheme) obj);
            case 16:
                return new ArrayList();
            case 17:
                return ((BaseFragmentPagerAdapter) obj).f13272a;
            default:
                return (InterfaceC1337a) ((Activity) obj);
        }
    }
}
