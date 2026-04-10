package A;

import V3.InterfaceC1065d0;
import V3.InterfaceC1092r0;
import V3.InterfaceC1108z0;
import android.view.View;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.ActivityBase;
import com.android.camera.fragment.manually.adapter.ManuallyConfigAdapter;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.module.Camera2Module;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import f0.C2300b;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [L0.X.d(M0.g, android.util.Size, io.reactivex.CompletableEmitter):android.view.Surface, Z3.a.b():boolean, Z3.a.e():boolean, b0.Q.c(com.android.camera.data.data.t):void, com.android.camera.ActivityBase.isRecording():boolean, com.android.camera.features.mode.capture.CaptureModule.prepareAIWatermark(long):void, com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing.onClick(android.view.View):void, com.android.camera.fragment.bottom.FragmentBottomPopupTips.updateLyingDirectHint(boolean, boolean):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.getDragCondition():int, com.android.camera.fragment.g.accept(java.lang.Object):void, com.android.camera.fragment.top.FragmentTopAlert.updateTopAlertLayoutForSimpleMode(android.view.View, int, int):void, com.android.camera.fragment.videoprompter.FragmentVideoPrompter.C0(int):void, com.android.camera.module.AmbilightModule.onBroadcastReceived(android.content.Context, android.content.Intent):void, com.android.camera.module.BaseModule.trackGeneralInfo(boolean, com.android.camera.fragment.beauty.p, boolean, int, java.lang.Boolean, java.lang.String, java.lang.Boolean, java.lang.Long, java.lang.Integer):void, com.android.camera.module.Camera2Module.isQueueFull():boolean, com.android.camera.module.Camera2Module.onBroadcastReceived(android.content.Context, android.content.Intent):void, com.android.camera.module.SuperMoonModule.onBroadcastReceived(android.content.Context, android.content.Intent):void, com.android.camera.module.pano.PanoramaModuleBase.onBroadcastReceived(android.content.Context, android.content.Intent):void, com.google.android.material.color.utilities.MaterialDynamicColors.onSecondaryFixed():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.primary():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.secondaryFixed():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.textPrimaryInverse():com.google.android.material.color.utilities.DynamicColor, com.xiaomi.mimoji.common.module.MimojiModule.onBroadcastReceived(android.content.Context, android.content.Intent):void, com.xiaomi.mimoji.common.module.MimojiVideoModule.onBroadcastReceived(android.content.Context, android.content.Intent):void, f0.B.g():java.util.concurrent.ConcurrentHashMap<M0.g, java.lang.Integer>, q2.a.s():boolean, s0.f.f(android.app.Activity):int] */
    public /* synthetic */ J(int i10) {
        this.f52a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f52a) {
            case 0:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                int i10 = ActivityBase.f11951V0;
                return Boolean.valueOf(j10.getModuleState().isCreated() && j10.isRecording());
            case 1:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 4093));
            case 2:
                return ((ActivityBase) obj).Si().f18266i;
            case 3:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 254));
            case 4:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 251));
            case 5:
                return ((Camera2Module) obj).getModuleCallback();
            case 6:
                return ((L0.Y) obj).b();
            case 7:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 251));
            case 8:
                T.a aVar = ((T.c) obj).d;
                if (aVar != null && !aVar.b) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 9:
                return Boolean.valueOf(((InterfaceC1092r0) obj).H5());
            case 10:
                return Integer.valueOf(((V3.R0) obj).getSnapCondition());
            case 11:
                return ((T3.a) obj).zb();
            case 12:
                return Integer.valueOf(((ManuallyConfigAdapter) ((RecyclerView.Adapter) obj)).d);
            case 13:
                return ((C2300b) obj).j();
            case 14:
                return FragmentTopAlert.lambda$updateTopAlertLayoutForSimpleMode$33((View) obj);
            case 15:
                return Boolean.valueOf(((InterfaceC1108z0) obj).S2());
            case 16:
                return Integer.valueOf(((com.android.camera.module.K) obj).tb());
            case 17:
                return MaterialDynamicColors.lambda$onSecondaryFixed$124((DynamicScheme) obj);
            case 18:
                return ((DynamicScheme) obj).neutralPalette;
            case 19:
                return ((DynamicScheme) obj).primaryPalette;
            case 20:
                return MaterialDynamicColors.lambda$secondaryFixed$118((DynamicScheme) obj);
            case 21:
                return ((M0.i) obj).f5079a;
            case 22:
                return Boolean.valueOf(((V3.R0) obj).isDoingAction());
            case 23:
                return ((WindowManager) obj).getDefaultDisplay();
            case 24:
                return Boolean.valueOf(((a4.b) obj).isInteractive());
            case 25:
                return Boolean.valueOf(((a4.b) obj).isInteractive());
            default:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (!interfaceC1065d0.Wb(7, 251) && !interfaceC1065d0.Wb(7, 4018)) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
