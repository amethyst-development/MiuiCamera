package A;

import V3.InterfaceC1065d0;
import V3.InterfaceC1076j;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V3.InterfaceC1097u;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.features.mode.pro.rec.ProRecModule;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.module.VideoModule;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually;
import com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;

/* JADX INFO: renamed from: A.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0598n1 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f343a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.Q0.m(int, int):void, A3.Q0.mc(android.view.MotionEvent, float):boolean, A3.Q0.y7():boolean, C3.k0.a():void, W.b.bc():int, Ya.c.updateResource(int):r2.h, Z3.a.i():boolean, com.android.camera.Camera.dispatchTouchEvent(android.view.MotionEvent):boolean, com.android.camera.data.data.h.y0(int):boolean, com.android.camera.features.mode.pro.rec.ProRecModule.onBackPressed():boolean, com.android.camera.features.mode.street.ui.FragmentStreet.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void, com.android.camera.features.mode.street.ui.FragmentStreet.updateView(android.view.View, android.os.Bundle):void, com.android.camera.fragment.aiwatermark.FragmentAIWatermark.Zc(H.m, J.e, android.widget.FrameLayout$LayoutParams):void, com.android.camera.fragment.bottom.FragmentBottomPopupTips.Bc():boolean, com.android.camera.fragment.bottom.FragmentBottomPopupTips.Td(p2.a):boolean, com.android.camera.fragment.bottom.FragmentBottomPopupTips.onShot(X.h):void, com.android.camera.fragment.bottom.FragmentBottomPopupTips.updateLyingDirectHint(boolean, boolean):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.canMultiCaptureByStableCondition():java.lang.Boolean, com.android.camera.fragment.manually.FragmentManually.updateEVState(int):void, com.android.camera.fragment.top.FragmentTopAlert.isLiveRecording():boolean, com.android.camera.fragment.top.FragmentTopAlert.updateTopAlertLayoutForSimpleMode(android.view.View, int, int):void, com.android.camera.fragment.watermark.wmSettingV2.preview.FragmentWatermarkPreview.Qa(boolean):void, com.android.camera.module.BaseModule.trackGeneralInfo(boolean, com.android.camera.fragment.beauty.p, boolean, int, java.lang.Boolean, java.lang.String, java.lang.Boolean, java.lang.Long, java.lang.Integer):void, com.android.camera.module.Camera2Module.doShutterLongPressAction(int, android.view.KeyEvent, boolean):boolean, com.android.camera.module.SuperMoonModule.a.a(double):void, com.android.camera.module.VideoModule.updateExposureTime():void, com.android.camera.ui.w0.b.c(android.view.MotionEvent):boolean, com.android.camera.ui.w0.b.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.isBeautyPanelShow():boolean, com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost.getStreamingController():A.Q3, com.android.camera2.compat.theme.custom.mm.top.FragmentMiShotTopAlert.handleProVideoRecordingSimple(boolean):void, com.google.android.material.color.utilities.MaterialDynamicColors.controlNormal():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.error():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onTertiary():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onTertiaryFixedVariant():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.primaryContainer():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.secondaryFixedDim():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.surfaceTint():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.tertiaryContainer():com.google.android.material.color.utilities.DynamicColor] */
    public /* synthetic */ C0598n1(int i10) {
        this.f343a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f343a) {
            case 0:
                return Boolean.valueOf(((V3.j1) obj).isShowing());
            case 1:
                return Boolean.valueOf(!((InterfaceC1065d0) obj).u0(7).isEmpty());
            case 2:
                return ((com.android.camera.module.J) obj).getZoomManager();
            case 3:
                return Boolean.valueOf(((InterfaceC1086o) obj).N1(7));
            case 4:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 251));
            case 5:
                return Integer.valueOf(((InterfaceC1076j) obj).getHeight());
            case 6:
                return ((c1.l) obj).i();
            case 7:
                return Boolean.valueOf(((V3.R0) obj).supportMultiCaptureByStableCondition());
            case 8:
                return FragmentFriendHost.lambda$getStreamingController$21((FragmentActivity) obj);
            case 9:
                return Integer.valueOf(((s4.e) obj).a());
            case 10:
                return 0;
            case 11:
                V3.R0 r02 = (V3.R0) obj;
                return Boolean.valueOf(r02.isRecording() || r02.isRecordingPaused());
            case 12:
                return Boolean.valueOf(!((T3.a) obj).o7());
            case 13:
                return ProRecModule.lambda$onBackPressed$10((InterfaceC1097u) obj);
            case 14:
                return FragmentTopAlert.lambda$updateTopAlertLayoutForSimpleMode$32((View) obj);
            case 15:
                return FragmentTopAlert.lambda$isLiveRecording$36((V3.R0) obj);
            case 16:
                return ((com.android.camera.module.K) obj).s();
            case 17:
                return Boolean.valueOf(((InterfaceC1087o0) obj).If(true));
            case 18:
                return VideoModule.lambda$updateExposureTime$48((b0.A0) obj);
            case 19:
                return Boolean.valueOf(!((V3.D0) obj).kf());
            case 20:
                return FragmentCineManually.lambda$isBeautyPanelShow$20((InterfaceC1065d0) obj);
            case 21:
                return MaterialDynamicColors.lambda$surfaceTint$51((DynamicScheme) obj);
            case 22:
                return MaterialDynamicColors.lambda$error$92((DynamicScheme) obj);
            case 23:
                return ((DynamicScheme) obj).neutralVariantPalette;
            case 24:
                return MaterialDynamicColors.lambda$onTertiaryFixedVariant$142((DynamicScheme) obj);
            case 25:
                return ((DynamicScheme) obj).primaryPalette;
            case 26:
                return MaterialDynamicColors.lambda$onTertiary$83((DynamicScheme) obj);
            case 27:
                return MaterialDynamicColors.lambda$secondaryFixedDim$121((DynamicScheme) obj);
            case 28:
                return MaterialDynamicColors.lambda$tertiaryContainer$86((DynamicScheme) obj);
            default:
                return ((RecyclerView) obj).getAdapter();
        }
    }
}
