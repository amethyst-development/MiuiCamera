package A3;

import P5.AbstractC0984a;
import V3.InterfaceC1065d0;
import android.view.Display;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.Camera;
import com.android.camera.fragment.manually.adapter.ManuallyConfigAdapter;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.google.mlkit.common.MlKitException;
import java.util.Optional;
import java.util.function.Function;

/* JADX INFO: renamed from: A3.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0665b0 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f644a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.Q0.E8():boolean, A3.Q0.R3():void, C3.H.a():void, M5.e.accept(java.lang.Object):void, N0.g.b():java.util.Optional, Qc.e.a(int, android.view.View):void, Rc.e.h0(long, java.lang.String, boolean):void, Rc.e.onSurfaceTextureUpdated(Q0.b):void, U1.n.updateLayout():void, Z3.a.k():boolean, a2.y.f(int, a2.y$a):void, com.android.camera.fragment.FragmentGallery.E9(android.net.Uri):void, com.android.camera.fragment.fastmotion.FragmentFastMotionPro.showOrHideExtra(com.android.camera.data.data.c, int, boolean):void, com.android.camera.fragment.manually.FragmentManually.resetManually():void, com.android.camera.fragment.top.FragmentTopMenu.onExclusionCallback(boolean):void, com.android.camera.module.Camera2Module.prepareForKeyCamera(android.view.KeyEvent):boolean, com.android.camera.module.VideoModule.needDisableEISAndOIS():boolean, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.onRecordingPrepare():void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.updateEVState(int):void, com.android.camera2.compat.theme.custom.mm.top.MainTopBar.onClick(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getBackgroundResourceId(int):int, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.isIsNeedHideEspButton():boolean, com.google.android.material.color.utilities.MaterialDynamicColors.onError():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.secondary():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.surfaceBright():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.surfaceContainerHighest():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.tertiary():com.google.android.material.color.utilities.DynamicColor, com.xiaomi.milive.mode.MiLiveMasterModule.isSaving():boolean, com.xiaomi.milive.mode.MiLiveMasterModule.isSelectingCapturedResult():boolean, com.xiaomi.milive.mode.MiLiveMasterModule.onKeyDown(int, android.view.KeyEvent):boolean, com.xiaomi.milive.mode.MiLiveMasterModule.startPreview():void, com.xiaomi.milive.music.FragmentLiveMasterMusicCut.onClick(android.view.View):void, com.xiaomi.milive.music.FragmentMusicPopup.initView(android.view.View):void, com.xiaomi.milive.ui.FragmentLiveMasterProcess.b0(boolean):void, com.xiaomi.milive.ui.FragmentLiveMasterProcess.onStop():void, com.xiaomi.milive.ui.FragmentLiveMasterProcess.qg():void, k3.t.o(k3.i):void, s4.f.run():void] */
    public /* synthetic */ C0665b0(int i10) {
        this.f644a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f644a) {
            case 0:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR));
            case 1:
                return Boolean.valueOf(((Rc.j) obj).isShowing());
            case 2:
                return Boolean.valueOf(!((InterfaceC1065d0) obj).Wb(7, 185));
            case 3:
                V3.R0 r02 = (V3.R0) obj;
                return Boolean.valueOf((r02.isDoingAction() || r02.isRecording()) ? false : true);
            case 4:
                return Boolean.valueOf(((com.android.camera.module.J) obj).getModuleState().K());
            case 5:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                return Boolean.valueOf(interfaceC1065d0.Wb(7, 251) || interfaceC1065d0.Wb(7, 4018));
            case 6:
                return ((L0.X) obj).b;
            case 7:
                return Boolean.valueOf(((a4.d) obj).Kc());
            case 8:
                return Boolean.valueOf(((V3.R0) obj).isSaving());
            case 9:
                V3.R0 r03 = (V3.R0) obj;
                return Boolean.valueOf(r03.isMiLiveRecording() || r03.isRecordingPaused());
            case 10:
                return Integer.valueOf(((ManuallyConfigAdapter) ((RecyclerView.Adapter) obj)).d);
            case 11:
                return (Camera) ((FragmentActivity) obj);
            case 12:
                V3.a1 a1Var = (V3.a1) obj;
                return Boolean.valueOf(a1Var.isShooting() || a1Var.Ca());
            case 13:
                return ((View) obj).getKeyDispatcherState();
            case 14:
                return ((AbstractC0984a) obj).s();
            case 15:
                return FragmentCineManually.lambda$updateEVState$19((RecyclerView.Adapter) obj);
            case 16:
                return FragmentCineManually.lambda$onRecordingPrepare$10((RecyclerView.Adapter) obj);
            case 17:
                return TopBarUtils.lambda$getBackgroundResourceId$141((Boolean) obj);
            case 18:
                return MaterialDynamicColors.lambda$secondary$68((DynamicScheme) obj);
            case 19:
                return MaterialDynamicColors.lambda$tertiary$80((DynamicScheme) obj);
            case 20:
                return ((DynamicScheme) obj).neutralPalette;
            case 21:
                return MaterialDynamicColors.lambda$onError$95((DynamicScheme) obj);
            case 22:
                return MaterialDynamicColors.lambda$surfaceContainerHighest$30((DynamicScheme) obj);
            case 23:
                return Integer.valueOf(((ManuallyConfigAdapter) ((RecyclerView.Adapter) obj)).d);
            case 24:
                return Optional.ofNullable(((Display) obj).getCutout());
            case 25:
                return ((com.android.camera.module.K) obj).Fb();
            default:
                return Boolean.valueOf(((a4.b) obj).q4());
        }
    }
}
