package A3;

import M0.f;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import android.view.Display;
import android.view.Window;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.features.mode.pro.photo.ProModule;
import com.android.camera.fragment.manually.adapter.ManuallyConfigAdapter;
import com.android.camera.module.BaseModule;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.Optional;
import java.util.function.Function;
import w9.C3596a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class V implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f585a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.Q0.F1(int):void, A3.Q0.f8(int):void, A3.Q0.mc(android.view.MotionEvent, float):boolean, C3.q0.b():void, P5.h.w2(P5.g):boolean, Z3.a.h():boolean, com.android.camera.features.mode.pro.photo.ProModule.updateSuperResolution():void, com.android.camera.fragment.bottom.FragmentBottomPopupTips.i4():void, com.android.camera.fragment.bottom.action.FragmentBottomAction.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.ve(q5.c, boolean):void, com.android.camera.fragment.dialog.AutoHibernationFragment.onResume():void, com.android.camera.fragment.dual.FragmentZoomPanel.isInteractive():boolean, com.android.camera.fragment.dual.FragmentZoomToggle.ea():void, com.android.camera.fragment.dual.FragmentZoomToggle.isInteractive():boolean, com.android.camera.fragment.fastmotion.FragmentFastMotionPro.initView(android.view.View):void, com.android.camera.fragment.manually.FragmentManually.updateEVState(int):void, com.android.camera.fragment.modeselector.FragmentZoomView.initView(android.view.View):void, com.android.camera.fragment.top.FragmentTopMenu.Eg(boolean):boolean, com.android.camera.module.Camera2Module.prepareForKeyCamera(android.view.KeyEvent):boolean, com.google.android.material.color.utilities.MaterialDynamicColors.controlNormal():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onErrorContainer():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onTertiaryFixed():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.outlineVariant():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.surfaceContainerHighest():com.google.android.material.color.utilities.DynamicColor, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.stopVideoRecording(boolean):boolean, com.xiaomi.microfilm.vlogpro.vp.VlogProSegmentAdapter.DurationSegmentItemHolder.onClick(android.view.View):void, f0.B.j():void, k3.s.<init>(k3.i):void, s4.f.run():void, v3.b.a(int):void] */
    public /* synthetic */ V(int i10) {
        this.f585a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f585a) {
            case 0:
                return ((com.android.camera.module.K) obj).Cf();
            case 1:
                return Boolean.valueOf(!((InterfaceC1065d0) obj).u0(7).isEmpty());
            case 2:
                return Boolean.valueOf(((InterfaceC1086o) obj).N1(7));
            case 3:
                return ProModule.lambda$updateSuperResolution$0((b0.A0) obj);
            case 4:
                return Boolean.valueOf(((C3596a) obj).f29884q);
            case 5:
                return Boolean.valueOf(((V3.D0) obj).kf());
            case 6:
                return Long.valueOf(((com.android.camera.module.J) obj).getCaptureStartTime());
            case 7:
                return Boolean.valueOf(((a4.c) obj).isReady());
            case 8:
                return ((RecyclerView) obj).getAdapter();
            case 9:
                return ((c1.l) obj).e();
            case 10:
                return ((Window) obj).getDecorView();
            case 11:
                return ((DynamicScheme) obj).errorPalette;
            case 12:
                return MaterialDynamicColors.lambda$controlNormal$148((DynamicScheme) obj);
            case 13:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 14:
                return ((DynamicScheme) obj).neutralVariantPalette;
            case 15:
                return ((DynamicScheme) obj).neutralPalette;
            case 16:
                return Boolean.valueOf(((L0.X) obj).f4533g);
            case 17:
                return ((f.a) obj).f5073a;
            case 18:
                return Integer.valueOf(((ManuallyConfigAdapter) ((RecyclerView.Adapter) obj)).d);
            case 19:
                return Optional.ofNullable(((Display) obj).getCutout());
            case 20:
                return Boolean.valueOf(((V3.R0) obj).isRecording());
            case 21:
                return ((BaseModule) obj).getModuleCallback();
            case 22:
                return Boolean.valueOf(((V3.D0) obj).isExpanded());
            default:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                return Boolean.valueOf(interfaceC1065d0.Wb(7, 251) || interfaceC1065d0.Wb(7, 4018));
        }
    }
}
