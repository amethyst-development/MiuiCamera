package A;

import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import android.app.Activity;
import android.content.Context;
import b0.C1283A;
import com.android.camera.b;
import com.android.camera.module.VideoModule;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.google.mlkit.common.MlKitException;
import f6.AbstractC2337b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.function.Function;
import w9.C3596a;

/* JADX INFO: renamed from: A.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0597n0 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f342a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.q3.run():void, A3.Q0.va(java.lang.String):void, A3.Q0.y7():boolean, L0.F.c(java.lang.String):f6.b, L0.e0.a(L0.f, L0.F):android.graphics.Rect, O5.k.f():void, P5.h.o1(P5.g):boolean, P9.n.c.run():void, Sc.c.accept(java.lang.Object):void, V1.j.onClick(android.view.View):void, com.android.camera.Camera.Zj():void, com.android.camera.Camera.i.run():void, com.android.camera.ProximitySensorLock.b():void, com.android.camera.data.data.j.K():boolean, com.android.camera.effect.EffectController.Q(float, float):void, com.android.camera.features.mode.capture.A.b():void, com.android.camera.fragment.bottom.action.FragmentBottomAction.Gi(boolean):void, com.android.camera.fragment.top.FragmentTopConfig.notifyAfterFrameAvailable(int):void, com.android.camera.module.Camera2Module.isSnapshotInProgress():boolean, com.android.camera.module.CloneModule.unRegisterModulePersistProtocol():void, com.android.camera.module.DollyZoomModule.unRegisterModulePersistProtocol():void, com.android.camera.module.VideoModule.onStartRecordButtonClick(int):void, com.android.camera2.compat.theme.custom.mm.top.MainTopBar.notifyAfterFrameAvailable(int):void, com.google.android.material.color.utilities.MaterialDynamicColors.inverseOnSurface():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.neutralVariantPaletteKeyColor():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onPrimaryFixedVariant():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.scrim():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.surfaceContainer():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.surfaceContainerHigh():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.surfaceContainerLow():com.google.android.material.color.utilities.DynamicColor, com.xiaomi.milive.ui.FragmentKaleidoscope.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void, e0.p.g(java.util.concurrent.CopyOnWriteArrayList, java.util.ArrayList, int):int, l4.j.a(P9.o):Bb.c, l5.b.s(U1.b):void, o5.f.A(android.graphics.Rect):void, v3.z.accept(java.lang.Object):void] */
    public /* synthetic */ C0597n0(int i10) {
        this.f342a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        AbstractC2337b abstractC2337b;
        switch (this.f342a) {
            case 0:
                V3.R0 r02 = (V3.R0) obj;
                return Boolean.valueOf(r02.isDoingAction() || r02.isRecording());
            case 1:
                return (Activity) ((WeakReference) obj).get();
            case 2:
                return (Activity) ((Context) obj);
            case 3:
                return ((com.android.camera.module.J) obj).getCameraManager().getCapabilities();
            case 4:
                return ((com.android.camera.module.J) obj).getCameraManager().getCapabilities();
            case 5:
                return Boolean.valueOf(((V3.R0) obj).isDoingAction());
            case 6:
                return Boolean.valueOf(((InterfaceC1086o) obj).N1(39));
            case 7:
                return Boolean.valueOf(((b.C0201b) obj).g());
            case 8:
                L0.C c6 = (L0.C) obj;
                synchronized (c6) {
                    abstractC2337b = c6.f4498a;
                }
                return abstractC2337b;
            case 9:
                return Boolean.valueOf(((C3596a) obj).f29883p == 1);
            case 10:
                return (v9.b) ((Map.Entry) obj).getValue();
            case 11:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 195));
            case 12:
                return Boolean.valueOf(((V3.a1) obj).isShooting());
            case 13:
                return Boolean.valueOf(!((V3.R0) obj).isRecording());
            case 14:
                return Boolean.valueOf(((C1283A) obj).getComponentValue(169).equals(com.android.camera.data.data.c.VALUE_ON));
            case 15:
                return ((com.android.camera.module.K) obj).H4();
            case 16:
                return VideoModule.lambda$onStartRecordButtonClick$6((InterfaceC1065d0) obj);
            case 17:
                return ((DynamicScheme) obj).neutralPalette;
            case 18:
                return MaterialDynamicColors.lambda$surfaceContainer$26((DynamicScheme) obj);
            case 19:
                return ((DynamicScheme) obj).neutralPalette;
            case 20:
                return ((DynamicScheme) obj).neutralPalette;
            case 21:
                return ((DynamicScheme) obj).neutralPalette;
            case 22:
                return MaterialDynamicColors.lambda$onPrimaryFixedVariant$114((DynamicScheme) obj);
            case 23:
                return ((DynamicScheme) obj).neutralVariantPalette;
            case 24:
                return ((T3.a) obj).n7();
            case 25:
                return new ArrayList();
            case 26:
                return (Bb.c) obj;
            case 27:
                return Integer.valueOf(Math.toIntExact(((Rc.a) obj).d1()));
            default:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR));
        }
    }
}
