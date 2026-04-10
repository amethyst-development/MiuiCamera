package A3;

import L0.InterfaceC0915g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1097u;
import android.view.Display;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.b;
import com.android.camera.features.mode.pro.rec.ProRecModule;
import com.android.camera.fragment.BaseFragmentPagerAdapter;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually;
import com.android.camera2.compat.theme.custom.mm.top.ITopBar;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import com.android.camera2.compat.theme.custom.mm.top.TopBarCompat;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.xiaomi.camera.base.viewmodels.CameraMainViewModel;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import java.util.Objects;
import java.util.function.Function;
import s3.InterfaceC3313i;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class H implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f487a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.Q0.n9():boolean, Z3.a.d():boolean, com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview.updateView(android.view.View, android.os.Bundle):void, com.android.camera.features.mode.pro.rec.ProRecModule.updateExposureTime():void, com.android.camera.features.mode.street.StreetModule.checkShutterCondition():boolean, com.android.camera.fragment.FragmentBottomIntentDone.updateView4Simple(android.view.View, android.os.Bundle, boolean):void, com.android.camera.fragment.modeselector.FragmentModeSelector.C(android.view.MotionEvent):boolean, com.android.camera.fragment.modeselector.FragmentModeSelector.onClick(android.view.View):void, com.android.camera.fragment.modeselector.FragmentModeSelector.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void, com.android.camera.fragment.modeselector.FragmentZoomView.wc():int, com.android.camera.fragment.top.FragmentTopMenu.onBackEvent(int):boolean, com.android.camera.fragment.videoprompter.FragmentVideoPrompter.onClick(android.view.View):void, com.android.camera.module.BaseModule.checkShutterCondition():boolean, com.android.camera.module.Camera2Module.getReprocessDataSize():int, com.android.camera.module.SuperMoonModule.checkShutterCondition():boolean, com.android.camera.ui.DragLayout.q(android.view.MotionEvent, boolean):boolean, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.resetManually():void, com.android.camera2.compat.theme.custom.mm.top.MainTopBar.onBackEvent(int):boolean, com.android.camera2.compat.theme.custom.mm.top.TopBarCompat.getTopBarOpt():java.util.Optional<V3.e1>, com.google.android.material.color.utilities.MaterialDynamicColors.background():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onPrimaryFixedVariant():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.secondaryPaletteKeyColor():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.surfaceContainer():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.surfaceVariant():com.google.android.material.color.utilities.DynamicColor, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.lambda$startPreviewSession$56(P5.a):void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.onSingleTapUp(int, int, boolean):void, com.xiaomi.milive.mode.MiLiveMasterModule.isBeautyPanelShow():boolean, com.xiaomi.milive.ui.FragmentLiveMasterReview.ie():boolean, f0.l.c(f0.w0$a):void, m3.a.b(com.android.camera.litegallery.a):boolean, s0.f.d(android.view.Display):android.graphics.Rect] */
    public /* synthetic */ H(int i10) {
        this.f487a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f487a) {
            case 0:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                return Boolean.valueOf(interfaceC1065d0.Wb(7, 251) || interfaceC1065d0.Wb(7, 4018));
            case 1:
                V3.R0 r02 = (V3.R0) obj;
                return Boolean.valueOf((r02.isDoingAction() || r02.isRecording()) ? false : true);
            case 2:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 254));
            case 3:
                return Boolean.valueOf(((S3.i) obj).oh());
            case 4:
                return ((FragmentActivity) obj).getDisplay();
            case 5:
                P9.r rVarC = ((b.C0201b) obj).c();
                int size = 0;
                if (rVarC != null) {
                    synchronized (rVarC.f7883n) {
                        Log.d("PostProcessor", "isIdle: processor = " + rVarC + ", reprocessDataNum = " + rVarC.f7881l.size(), new Object[0]);
                        size = rVarC.f7881l.size();
                        break;
                    }
                } else {
                    Log.w("LocalParallelService", "getReprocessDataSize: null processor", new Object[0]);
                }
                return Integer.valueOf(size);
            case 6:
                int iA = M0.f.f().a(((InterfaceC0915g) obj).o());
                com.android.camera.data.data.v.g().getClass();
                return Integer.valueOf(iA);
            case 7:
                return Boolean.valueOf(((Rc.h) obj).dismiss(2, 6));
            case 8:
                return ((CameraMainViewModel) obj).f18266i;
            case 9:
                return Boolean.valueOf(((V3.R0) obj).isMultiSnapStarted());
            case 10:
                return ProRecModule.lambda$updateExposureTime$3((b0.A0) obj);
            case 11:
                return Boolean.valueOf(((a4.b) obj).S0());
            case 12:
                return Boolean.valueOf(((InterfaceC1097u) obj).isGuideShown());
            case 13:
                return Boolean.valueOf(((g5.d) obj).na());
            case 14:
                return FragmentCineManually.lambda$resetManually$26((RecyclerView.Adapter) obj);
            case 15:
                return MainTopBar.lambda$onBackEvent$34((V3.c1) obj);
            case 16:
                return TopBarCompat.lambda$getTopBarOpt$0((ITopBar) obj);
            case 17:
                return ((DynamicScheme) obj).neutralPalette;
            case 18:
                return MaterialDynamicColors.lambda$secondaryPaletteKeyColor$3((DynamicScheme) obj);
            case 19:
                return MaterialDynamicColors.lambda$background$11((DynamicScheme) obj);
            case 20:
                return ((DynamicScheme) obj).primaryPalette;
            case 21:
                return MaterialDynamicColors.lambda$surfaceVariant$34((DynamicScheme) obj);
            case 22:
                return DualVideoModuleBase.lambda$startPreviewSession$55((L0.X) obj);
            case 23:
                return MiLiveMasterModule.lambda$isBeautyPanelShow$6((InterfaceC1065d0) obj);
            case 24:
                return Objects.toString((Integer) obj);
            case 25:
                return ((BaseFragmentPagerAdapter) obj).f13272a;
            case 26:
                return Boolean.valueOf(((InterfaceC3313i) obj).isIgnoreTouchEvent());
            case 27:
                return Boolean.valueOf(((V3.L) obj).o8());
            case 28:
                return Boolean.valueOf(((com.android.camera.litegallery.a) obj).b == 1);
            default:
                return ((Display) obj).getCutout();
        }
    }
}
