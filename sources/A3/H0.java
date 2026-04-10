package A3;

import P5.C0996g;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import a4.InterfaceC1160a;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.features.mode.cinemaster.CinemasterModule;
import com.android.camera.features.mode.pro.photo.ProModule;
import com.android.camera.module.BaseModule;
import com.android.camera.module.VideoBase;
import com.android.camera.ui.DragLayout;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import d6.C2215h;
import g5.InterfaceC2632a;
import java.util.ArrayList;
import java.util.function.Function;
import lb.InterfaceC2898a;
import s3.InterfaceC3314j;
import w9.C3596a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class H0 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f488a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [P5.h.p3(P5.g):boolean, U1.b.a():void, com.android.camera.features.mode.cinemaster.CinemasterModule.updateExposureTime():void, com.android.camera.features.mode.portrait.PortraitModule.isZoomEnabled():boolean, com.android.camera.features.mode.pro.photo.ProModule.isZslPreferred():boolean, com.android.camera.fragment.dual.FragmentZoomToggle.si():boolean, com.android.camera.fragment.g.accept(java.lang.Object):void, com.android.camera.fragment.manually.FragmentManually.onCustomWheelScroll(com.android.camera.data.data.c, int, boolean, int, int):boolean, com.android.camera.fragment.modeselector.FragmentModeSelector.p1():boolean, com.android.camera.fragment.top.FragmentTopAlert.alertZoom(boolean):void, com.android.camera.module.BaseModule.handleVolumeKeyEvent(boolean, boolean, android.view.KeyEvent, boolean):boolean, com.android.camera.module.BaseModule.ignoreKeyEvent():boolean, com.android.camera.module.BaseModule.onCameraOpenedFail():void, com.android.camera.module.Camera2Module.onBroadcastReceived(android.content.Context, android.content.Intent):void, com.android.camera.module.VideoBase.lambda$exitSavePowerMode$6():void, com.android.camera.module.VideoModule.applyAudio2micStatus():void, com.android.camera.module.VideoModule.needDisableEISAndOIS():boolean, com.android.camera.ui.DragLayout.p(android.view.MotionEvent, boolean):boolean, com.android.camera.ui.DragLayout.q(android.view.MotionEvent, boolean):boolean, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.onBackEvent(int):boolean, com.google.android.material.color.utilities.MaterialDynamicColors.controlActivated():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.errorContainer():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onPrimary():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onPrimaryFixed():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.surfaceContainerLowest():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.tertiaryPaletteKeyColor():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.textPrimaryInverseDisableOnly():com.google.android.material.color.utilities.DynamicColor, f0.d0.G():boolean] */
    public /* synthetic */ H0(int i10) {
        this.f488a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f488a) {
            case 0:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 65520));
            case 1:
                V3.R0 r02 = (V3.R0) obj;
                return Boolean.valueOf((r02.isDoingAction() || r02.isRecording()) ? false : true);
            case 2:
                return new ArrayList();
            case 3:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 254));
            case 4:
                return ((InterfaceC3314j) obj).getCapabilities();
            case 5:
                return ProModule.lambda$isZslPreferred$2((b0.A0) obj);
            case 6:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 251));
            case 7:
                return ((C3596a) obj).f29875h;
            case 8:
                return Boolean.valueOf(((V3.R0) obj).isPendingMultiCapture());
            case 9:
                return Boolean.valueOf(((InterfaceC2898a) obj).Ib());
            case 10:
                InterfaceC1064d interfaceC1064d = (InterfaceC1064d) obj;
                return Boolean.valueOf(interfaceC1064d.kg(true) && interfaceC1064d.zg());
            case 11:
                return BaseModule.lambda$onCameraOpenedFail$14((com.android.camera.module.K) obj);
            case 12:
                return VideoBase.lambda$exitSavePowerMode$4((FragmentActivity) obj);
            case 13:
                C0996g c0996g = (C0996g) obj;
                return Boolean.valueOf(c0996g != null && c0996g.B0(C2215h.f21108s4.b()));
            case 14:
                boolean z4 = DragLayout.f16062r;
                return (g5.d) ((InterfaceC2632a) obj);
            case 15:
                return ((RecyclerView) obj).getAdapter();
            case 16:
                return MaterialDynamicColors.lambda$surfaceContainerLowest$22((DynamicScheme) obj);
            case 17:
                return MaterialDynamicColors.lambda$onPrimaryFixed$110((DynamicScheme) obj);
            case 18:
                return ((DynamicScheme) obj).errorPalette;
            case 19:
                return MaterialDynamicColors.lambda$controlActivated$146((DynamicScheme) obj);
            case 20:
                return MaterialDynamicColors.lambda$tertiaryPaletteKeyColor$5((DynamicScheme) obj);
            case 21:
                return MaterialDynamicColors.lambda$onPrimary$56((DynamicScheme) obj);
            case 22:
                return MaterialDynamicColors.lambda$textPrimaryInverseDisableOnly$157((DynamicScheme) obj);
            case 23:
                return CinemasterModule.lambda$updateExposureTime$0((b0.A0) obj);
            case 24:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (!interfaceC1065d0.Wb(7, 251) && !interfaceC1065d0.Wb(7, 4018)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 25:
                return ((RecyclerView) obj).getAdapter();
            default:
                return Boolean.valueOf(((InterfaceC1160a) obj).K6());
        }
    }
}
