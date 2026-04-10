package A;

import V3.InterfaceC1065d0;
import V3.InterfaceC1076j;
import V3.InterfaceC1087o0;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.Camera;
import com.android.camera.fragment.manually.adapter.ManuallyConfigAdapter;
import com.android.camera2.compat.theme.custom.mm.cinemaster.CinemasterClient;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import java.util.List;
import java.util.function.Function;
import s3.InterfaceC3310f;

/* JADX INFO: renamed from: A.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0586l implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f331a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.r2.run():void, b0.F.q():boolean, b0.U.m(int, int, P5.g):void, com.android.camera.ActivityBase.Zi():boolean, com.android.camera.Camera.dispatchTouchEvent(android.view.MotionEvent):boolean, com.android.camera.Camera.n.surfaceDestroyed(android.view.SurfaceHolder):void, com.android.camera.fragment.FragmentBeauty.onExclusionCallback(boolean):void, com.android.camera.fragment.subtitle.FragmentSubtitle.b.a(java.lang.String):void, com.android.camera.fragment.top.FragmentTopConfig.showTips(V3.B, boolean):void, com.android.camera.module.WideSelfieModule.c.b():boolean, com.android.camera.ui.w0.b.b():boolean, com.android.camera.ui.w0.b.onDoubleTap(android.view.MotionEvent):boolean, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.isRemoteRecoding():boolean, com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment.isNeedMoveDownFilter():boolean, com.android.camera2.compat.theme.custom.mm.top.MainTopBar.notifyAfterFrameAvailable(int):void, com.android.camera2.compat.theme.custom.mm.top.MainTopBar.showTips(V3.B, boolean):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getBackgroundResourceId(int):int, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.lambda$getLiveShotItemBuilder$53(boolean, int):r2.h, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.lambda$getPortraitRepairItemBuilder$120(int):r2.h, com.google.android.material.color.utilities.MaterialDynamicColors.controlHighlight():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.error():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.inversePrimary():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.neutralPaletteKeyColor():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.surface():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.tertiaryFixed():com.google.android.material.color.utilities.DynamicColor, com.xiaomi.milive.mode.MiLiveMasterModule.startPreview():void, e0.p.t(int, java.util.concurrent.CopyOnWriteArrayList, java.util.concurrent.CopyOnWriteArrayList):java.util.HashMap, s3.d.c1(int):boolean] */
    public /* synthetic */ C0586l(int i10) {
        this.f331a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f331a) {
            case 0:
                return Boolean.valueOf(((InterfaceC3310f) obj).isCreated());
            case 1:
                return ((Camera) obj).f11988k0;
            case 2:
                return Boolean.valueOf(((V3.A0) obj).k3());
            case 3:
                return Boolean.valueOf(!((InterfaceC1065d0) obj).u0(7).isEmpty());
            case 4:
                return Boolean.valueOf(((V3.j1) obj).Mc());
            case 5:
                return ((com.android.camera.module.J) obj).getCameraManager().getCapabilities();
            case 6:
                return Boolean.valueOf(((V3.R0) obj).isRecorderStopping());
            case 7:
                return Boolean.valueOf(((T3.a) obj).F6());
            case 8:
                return Integer.valueOf(((ManuallyConfigAdapter) ((RecyclerView.Adapter) obj)).d);
            case 9:
                return Boolean.valueOf(((T3.a) obj).B6());
            case 10:
                V3.a1 a1Var = (V3.a1) obj;
                return Boolean.valueOf(a1Var.isShooting() || a1Var.Ca());
            case 11:
                return Boolean.valueOf(((V3.R0) obj).isStartCountCapture());
            case 12:
                return Boolean.valueOf(((com.android.camera.module.J) obj).isRecording());
            case 13:
                return Boolean.valueOf(((InterfaceC1087o0) obj).E7());
            case 14:
                return Boolean.valueOf(((CinemasterClient) obj).isRemoteRecoding());
            case 15:
                return Boolean.valueOf(((V3.c1) obj).isTopAlertShowing());
            case 16:
                return ((DynamicScheme) obj).neutralPalette;
            case 17:
                return ((DynamicScheme) obj).errorPalette;
            case 18:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 19:
                return MaterialDynamicColors.lambda$surface$16((DynamicScheme) obj);
            case 20:
                return MaterialDynamicColors.lambda$controlHighlight$151((DynamicScheme) obj);
            case 21:
                return MaterialDynamicColors.lambda$inversePrimary$65((DynamicScheme) obj);
            case 22:
                return MiLiveMasterModule.lambda$startPreview$1((InterfaceC1065d0) obj);
            case 23:
                int[] array = (int[]) obj;
                kotlin.jvm.internal.l.f(array, "array");
                return Xe.k.S(array);
            case 24:
                return (Fragment) ((List) obj).get(0);
            case 25:
                e0.q qVarF = Z.a.f();
                return ((b0.A0) obj).getComponentValue(qVarF.B(qVarF.f21573r));
            case 26:
                return Boolean.valueOf(((a4.d) obj).v6());
            default:
                return Boolean.valueOf(((InterfaceC1076j) obj).isNeedMoveDownFilter());
        }
    }
}
