package A;

import L0.C0929v;
import P5.AbstractC0984a;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.Camera;
import com.android.camera.features.mode.equipstreet.EquipStreetModule;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import com.xiaomi.mimoji.common.module.MimojiModule;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;

/* JADX INFO: renamed from: A.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0561g implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f302a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.P1.accept(java.lang.Object):void, F3.r.a.accept(com.android.camera.module.loader.camera2.FocusTask):void, P5.g.s():java.lang.Byte, com.android.camera.ActivityBase.Yi():boolean, com.android.camera.Camera.Wj():boolean, com.android.camera.data.data.v.f():android.graphics.Rect, com.android.camera.features.mode.equipstreet.EquipStreetModule.onKeyDown(int, android.view.KeyEvent):boolean, com.android.camera.fragment.dual.FragmentZoomToggle.onShot(X.h):void, com.android.camera.module.AmbilightModule.onFocusStateChanged(com.android.camera.module.loader.camera2.FocusTask):void, com.android.camera.module.BaseModule.onPreviewMetaDataUpdate(android.hardware.camera2.CaptureResult):void, com.android.camera.module.Camera2Module.getFocusRect():android.graphics.Rect, com.android.camera.module.DollyZoomModule.onShutterButtonClick(int):boolean, com.android.camera.module.VideoModule.needDisableEISAndOIS():boolean, com.android.camera2.compat.theme.custom.mm.top.TopBarCompat.onBackEvent(int):boolean, com.google.android.material.color.utilities.MaterialDynamicColors.primaryFixed():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.surfaceBright():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.textSecondaryAndTertiaryInverse():com.google.android.material.color.utilities.DynamicColor, com.xiaomi.mimoji.common.module.MimojiModule.startScreenLight(int, int):boolean, v3.f.H():boolean] */
    public /* synthetic */ C0561g(int i10) {
        this.f302a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f302a) {
            case 0:
                return Boolean.valueOf(((com.android.camera.module.J) obj).isTemporary());
            case 1:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                return Boolean.valueOf(j10.getModuleState().isCreated() && j10.shouldReleaseLater());
            case 2:
                return Boolean.valueOf(((InterfaceC1087o0) obj).i3());
            case 3:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (!interfaceC1065d0.Wb(7, 251) && !interfaceC1065d0.Wb(7, 4018)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 4:
                com.android.camera.module.J j11 = (com.android.camera.module.J) obj;
                return Boolean.valueOf(!j11.getModuleState().isDeparted() && j11.getModuleState().D());
            case 5:
                return ((M0.i) obj).f5080c;
            case 6:
                return ((C0929v) obj).d();
            case 7:
                return ((FilterData) obj).getData();
            case 8:
                return (w9.b) ((ArrayList) obj).get(0);
            case 9:
                return Boolean.valueOf(((V3.R0) obj).canDragOutSuspendButton());
            case 10:
                V3.a1 a1Var = (V3.a1) obj;
                if (!a1Var.isShooting() && !a1Var.Ca()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 11:
                return Boolean.valueOf(((a4.d) obj).X9());
            case 12:
                return Integer.valueOf(((f0.u0) obj).b());
            case 13:
                return EquipStreetModule.lambda$onKeyDown$1((InterfaceC1065d0) obj);
            case 14:
                return Boolean.valueOf(((AbstractC0984a) obj).P());
            case 15:
                return Boolean.valueOf(((P5.H) obj).f6660b2);
            case 16:
                return Boolean.valueOf(((V3.c1) obj).alertFlashFrontAdjustLayoutIsShow());
            case 17:
                return ((DynamicScheme) obj).neutralVariantPalette;
            case 18:
                return MaterialDynamicColors.lambda$surfaceBright$20((DynamicScheme) obj);
            case 19:
                return ((DynamicScheme) obj).primaryPalette;
            case 20:
                return MimojiModule.lambda$startScreenLight$7((FragmentActivity) obj);
            default:
                return Boolean.valueOf(((InterfaceC1065d0) obj).F3());
        }
    }
}
