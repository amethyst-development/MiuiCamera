package A;

import L0.InterfaceC0915g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1066e;
import V3.InterfaceC1086o;
import android.app.Activity;
import android.content.Context;
import com.android.camera.BatteryDetector;
import com.android.camera.b;
import com.android.camera.module.BaseModule;
import com.android.camera.ui.DragLayout;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import g5.InterfaceC2632a;
import java.lang.ref.WeakReference;
import java.util.function.Function;

/* JADX INFO: renamed from: A.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0607p0 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f362a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.H0.accept(java.lang.Object):void, A.P1.accept(java.lang.Object):void, A.b4.c(android.content.Context, int, boolean):void, A3.Q0.w2():void, A3.x0.accept(java.lang.Object):void, C3.A.a():void, C3.q0.a():void, G3.f.d():int, L0.v.a(L0.A):L0.f, W.b.x6():long, com.android.camera.BatteryDetector.b(int):void, com.android.camera.ProximitySensorLock.b():void, com.android.camera.fragment.FragmentSwitchButtons.updateView(android.view.View, android.os.Bundle):void, com.android.camera.fragment.bottom.FragmentBottomPopupTips.ib(int, boolean, boolean, java.lang.Object[]):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.canMoveWhenProcessing():boolean, com.android.camera.fragment.dialog.AutoHibernationFragment.onResume():void, com.android.camera.fragment.dual.FragmentZoomPanel.showBlurCover():void, com.android.camera.fragment.fastmotion.FragmentFastMotionPro.onBackEvent(int):boolean, com.android.camera.fragment.watermark.wmSettingV2.preview.FragmentWatermarkPreview.Zb(com.android.camera.fragment.watermark.wmSettingV2.preview.FragmentWatermarkPreview, boolean, boolean):void, com.android.camera.ui.DragLayout.g(java.util.function.Consumer):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.isHdrActivated(int):boolean, com.google.android.material.color.utilities.MaterialDynamicColors.inverseOnSurface():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.neutralVariantPaletteKeyColor():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onSurfaceVariant():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.scrim():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.surfaceContainerHigh():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.surfaceContainerLow():com.google.android.material.color.utilities.DynamicColor, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.lambda$onInactive$52():void] */
    public /* synthetic */ C0607p0(int i10) {
        this.f362a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.material.color.utilities.MaterialDynamicColors.t0(com.google.android.material.color.utilities.DynamicScheme):java.lang.Double */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f362a) {
            case 0:
                return (BatteryDetector.b) ((WeakReference) obj).get();
            case 1:
                return Boolean.valueOf(((d3.m) obj).l9());
            case 2:
                return ((Activity) obj).getDisplay();
            case 3:
                return ((Context) obj).getResources();
            case 4:
                return ((com.android.camera.module.J) obj).getCameraManager().getCapabilities();
            case 5:
                return Boolean.valueOf(((V3.R0) obj).isDoingAction());
            case 6:
                V3.R0 r02 = (V3.R0) obj;
                if (!r02.isDoingAction() && !r02.isRecording()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 7:
                V3.R0 r03 = (V3.R0) obj;
                if (!r03.isDoingAction() && !r03.isRecording()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 8:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                return Boolean.valueOf(interfaceC1065d0.Wb(7, 251) || interfaceC1065d0.Wb(7, 4018));
            case 9:
                return Boolean.valueOf(((InterfaceC1086o) obj).N1(41));
            case 10:
                return Integer.valueOf(((b.C0201b) obj).d());
            case 11:
                return ((M0.i) obj).b;
            case 12:
                return ((InterfaceC0915g) obj).getSelectedIndex();
            case 13:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 251));
            case 14:
                return ((c1.l) obj).h();
            case 15:
                return Integer.valueOf(((InterfaceC1066e) obj).getDuration());
            case 16:
                return Boolean.valueOf(((V3.R0) obj).canMoveWhenProcessing());
            case 17:
                return Boolean.valueOf(((BaseModule) obj).isPurePreview());
            case 18:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 16777202));
            case 19:
                e0.q qVarF = Z.a.f();
                return ((b0.A0) obj).getComponentValue(qVarF.B(qVarF.f21573r));
            case 20:
                return Boolean.valueOf(!((InterfaceC1065d0) obj).u0(7).isEmpty());
            case 21:
                boolean z4 = DragLayout.f16062r;
                return (g5.d) ((InterfaceC2632a) obj);
            case 22:
                return Boolean.valueOf(((V3.f1) obj).getAutoHDRTargetState());
            case 23:
                return MaterialDynamicColors.lambda$inverseOnSurface$40((DynamicScheme) obj);
            case 24:
                return ((DynamicScheme) obj).neutralVariantPalette;
            case 25:
                return MaterialDynamicColors.lambda$scrim$49((DynamicScheme) obj);
            case 26:
                return MaterialDynamicColors.lambda$surfaceContainerLow$24((DynamicScheme) obj);
            case 27:
                return MaterialDynamicColors.lambda$surfaceContainerHigh$28((DynamicScheme) obj);
            case 28:
                return MaterialDynamicColors.lambda$neutralVariantPaletteKeyColor$9((DynamicScheme) obj);
            default:
                return ((V3.B0) obj).getParent();
        }
    }
}
