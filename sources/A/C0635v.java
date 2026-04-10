package A;

import L0.C0929v;
import M0.f;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1094s0;
import V3.InterfaceC1108z0;
import android.graphics.Rect;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.ActivityBase;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;

/* JADX INFO: renamed from: A.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0635v implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f411a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [M0.f.a(L0.A):int, V1.D.a(java.util.List<io.reactivex.Completable>, boolean, int, boolean, android.view.View$OnClickListener):void, com.android.camera.ActivityBase.Xi():boolean, com.android.camera.ProximitySensorLock.b():void, com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview.updateView(android.view.View, android.os.Bundle):void, com.android.camera.features.mode.portrait.PortraitModule.supportMTKMFNRAlgo():boolean, com.android.camera.fragment.FragmentBottomIntentDone.updateView4Simple(android.view.View, android.os.Bundle, boolean):void, com.android.camera.fragment.FragmentSwitchButtons.wc():void, com.android.camera.fragment.aiwatermark.FragmentAIWatermark.Zc(H.m, J.e, android.widget.FrameLayout$LayoutParams):void, com.android.camera.fragment.bottom.FragmentBottomPopupTips.updateLyingDirectHint(boolean, boolean):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.vi(boolean):void, com.android.camera.fragment.dual.FragmentZoomToggle.Sc(boolean):void, com.android.camera.fragment.dual.FragmentZoomToggle.notifyAfterFrameAvailable(int):void, com.android.camera.fragment.fastmotion.FragmentFastMotionPro.updateEVState(int):void, com.android.camera.fragment.film.FragmentFilmGallery.onClick(android.view.View):void, com.android.camera.fragment.modeselector.FragmentZoomView.wc():int, com.android.camera.fragment.top.FragmentTopAlert.changeViewAccessibility(boolean):void, com.android.camera.fragment.top.FragmentTopMenu.zh(android.view.View):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.onCustomWheelScroll(com.android.camera.data.data.c, boolean, boolean, int, int):boolean, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.getStreamingController():A.Q3, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.isHdrActivated(int):boolean, com.google.android.material.color.utilities.MaterialDynamicColors.inverseSurface():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onBackground():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onSecondaryFixedVariant():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onTertiaryContainer():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.secondaryContainer():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.surface():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.tertiaryFixedDim():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.textHintInverse():com.google.android.material.color.utilities.DynamicColor, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.isRenderAnimating():boolean, com.xiaomi.milive.ui.FragmentLiveMasterProcess.b0(boolean):void, com.xiaomi.mimoji.common.module.MimojiModule.b.a(double):void] */
    public /* synthetic */ C0635v(int i10) {
        this.f411a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f411a) {
            case 0:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                int i10 = ActivityBase.f11951V0;
                if (j10.getModuleState().isCreated() && !j10.getModuleState().isDeparted()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                return Integer.valueOf(((Rect) obj).width());
            case 2:
                return Boolean.valueOf(!((InterfaceC1108z0) obj).S2());
            case 3:
                return Boolean.valueOf(InterfaceC1065d0.mh(208, ((InterfaceC1065d0) obj).u0(7)));
            case 4:
                return Integer.valueOf(((f.a) obj).f5074c);
            case 5:
                return Boolean.valueOf((((Integer) obj).intValue() & 8) != 0);
            case 6:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 1048574));
            case 7:
                return Boolean.valueOf(((Rc.a) obj).s() == 0);
            case 8:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                return Boolean.valueOf(interfaceC1065d0.Wb(7, 251) || interfaceC1065d0.Wb(7, 4018));
            case 9:
                return Boolean.valueOf(((V3.Q0) obj).isStreaming());
            case 10:
                return Boolean.valueOf(((InterfaceC1094s0) obj).M0());
            case 11:
                return ((RecyclerView) obj).getAdapter();
            case 12:
                return Integer.valueOf(((InterfaceC1065d0) obj).D4(7));
            case 13:
                return Boolean.valueOf(((e0.f) obj).h(163));
            case 14:
                return ((c1.l) obj).j();
            case 15:
                return FragmentTopAlert.lambda$changeViewAccessibility$57((InterfaceC1065d0) obj);
            case 16:
                return Boolean.valueOf(((r2.h) obj).f27841l);
            case 17:
                return FragmentCineManually.lambda$onCustomWheelScroll$32((RecyclerView.Adapter) obj);
            case 18:
                return FragmentCinemasterProcess.lambda$getStreamingController$28((FragmentActivity) obj);
            case 19:
                return Boolean.valueOf(((V3.f1) obj).getNormalHDRTargetState());
            case 20:
                return ((DynamicScheme) obj).neutralPalette;
            case 21:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 22:
                return ((DynamicScheme) obj).neutralPalette;
            case 23:
                return MaterialDynamicColors.lambda$onSecondaryFixedVariant$128((DynamicScheme) obj);
            case 24:
                return MaterialDynamicColors.lambda$secondaryContainer$74((DynamicScheme) obj);
            case 25:
                return MaterialDynamicColors.lambda$onBackground$13((DynamicScheme) obj);
            case 26:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 27:
                return MaterialDynamicColors.lambda$textHintInverse$161((DynamicScheme) obj);
            case 28:
                C0929v c0929v = ((L0.X) obj).b;
                return Boolean.valueOf(c0929v != null ? c0929v.f() : false);
            default:
                return Boolean.valueOf(((InterfaceC1087o0) obj).If(true));
        }
    }
}
