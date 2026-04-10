package A;

import F3.r;
import V3.InterfaceC1065d0;
import V3.InterfaceC1072h;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.ActivityBase;
import com.android.camera.fragment.BaseFragmentPagerAdapter;
import com.android.camera.fragment.manually.adapter.ManuallyConfigAdapter;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera2.compat.theme.custom.cv.FilterSelectViewCV;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import java.util.ArrayList;
import java.util.function.Function;

/* JADX INFO: renamed from: A.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0576j implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f321a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.Q0.Fd(boolean[]):void, C3.n.c():boolean, F3.r.cancelFocus(boolean):void, F3.r.getFocusMode():int, N1.b.a():java.util.ArrayList, P5.h.p3(P5.g):boolean, com.android.camera.Camera.Rj():void, com.android.camera.CameraPreferenceActivity.Ki():void, com.android.camera.CameraPreferenceActivity.Oi(boolean, boolean):void, com.android.camera.CameraPreferenceActivity.onResume():void, com.android.camera.display.manager.CamLayoutManagerImpl.g(k3.l):boolean, com.android.camera.fragment.FragmentPanelBackground.nd(int, boolean):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.canMultiCaptureByRunningCondition():boolean, com.android.camera.fragment.bottom.action.FragmentBottomAction.onClick(android.view.View):void, com.android.camera.fragment.lighting.FragmentLightView.updateView(android.view.View, android.os.Bundle):void, com.android.camera.fragment.manually.FragmentManually.onCustomWheelScroll(com.android.camera.data.data.c, int, boolean, int, int):boolean, com.android.camera.fragment.manually.FragmentProPanel.onPageScrolled(int, float, int):void, com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase.updateView4Simple(android.view.View, android.os.Bundle, boolean):void, com.android.camera.fragment.settings.CameraHandleFragment.wc():void, com.android.camera.litegallery.GalleryContainerManager.f():boolean, com.android.camera.litegallery.GalleryContainerManager.onStart():void, com.android.camera.module.Camera2Module.doShutterLongPressAction(int, android.view.KeyEvent, boolean):boolean, com.android.camera.module.FriendModule.onBackPressed():boolean, com.android.camera2.compat.theme.custom.cv.FilterSelectViewCV.onScrolled(int, int):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.onBackEvent(int):boolean, com.google.android.material.color.utilities.MaterialDynamicColors.controlHighlight():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.errorContainer():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onPrimaryContainer():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.outline():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.primaryFixedDim():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.primaryPaletteKeyColor():com.google.android.material.color.utilities.DynamicColor, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.onSingleTapUp(int, int, boolean):void, y2.e.s():boolean] */
    public /* synthetic */ C0576j(int i10) {
        this.f321a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.cv.FilterSelectViewCV.a(V3.R0):java.lang.Boolean */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f321a) {
            case 0:
                return Boolean.valueOf(((V3.D0) obj).Dg());
            case 1:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                int i10 = ActivityBase.f11951V0;
                return Boolean.valueOf(j10.getModuleState().isCreated() && j10.isPostProcessing());
            case 2:
                return Boolean.valueOf(((V3.Z) obj).hf());
            case 3:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 16777201));
            case 4:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 4091));
            case 5:
                return Integer.valueOf(((r.b) obj).getFocusMode());
            case 6:
                return Boolean.valueOf(((b0.D) obj).G());
            case 7:
                return Integer.valueOf(((ArrayList) obj).size());
            case 8:
                return Boolean.valueOf(((V3.j1) obj).Wh());
            case 9:
                return Boolean.valueOf(((V3.R0) obj).supportMultiCaptureByRunningCondition());
            case 10:
                return Boolean.valueOf(((a4.b) obj).e0());
            case 11:
                return Boolean.valueOf(((S3.d) obj).exitFriendMode());
            case 12:
                return FilterSelectViewCV.lambda$onScrolled$0((V3.R0) obj);
            case 13:
                return FragmentCineManually.lambda$onBackEvent$8((RecyclerView.Adapter) obj);
            case 14:
                return ((DynamicScheme) obj).neutralVariantPalette;
            case 15:
                return MaterialDynamicColors.lambda$errorContainer$98((DynamicScheme) obj);
            case 16:
                return ((DynamicScheme) obj).primaryPalette;
            case 17:
                return ((DynamicScheme) obj).neutralPalette;
            case 18:
                return ((DynamicScheme) obj).primaryPalette;
            case 19:
                return ((DynamicScheme) obj).primaryPalette;
            case 20:
                return DualVideoModuleBase.lambda$onSingleTapUp$19((InterfaceC1072h) obj);
            case 21:
                return Boolean.valueOf(((BaseModule) obj).getCameraManager().D() == 1);
            case 22:
                return Integer.valueOf(((ManuallyConfigAdapter) ((RecyclerView.Adapter) obj)).d);
            case 23:
                return ((BaseFragmentPagerAdapter) obj).f13272a;
            case 24:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 251));
            case 25:
                return ((com.android.camera.litegallery.a) obj).f15542i;
            case 26:
                Log.d(com.android.camera.litegallery.b.f15543a, X.j((Throwable) obj, new StringBuilder("getAllMatchIdAsync Exception occurred: ")), new Object[0]);
                return null;
            default:
                return Boolean.valueOf(((V3.Z) obj).V5());
        }
    }
}
