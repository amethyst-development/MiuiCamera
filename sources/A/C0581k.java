package A;

import F3.r;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import androidx.recyclerview.widget.RecyclerView;
import b0.C1293d0;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.lang.ref.WeakReference;
import java.util.function.Function;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: renamed from: A.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0581k implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f327a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.Q0.B1(int, java.lang.String):void, A3.Q0.Fd(boolean[]):void, A3.Q0.K8():boolean, A3.Q0.Kh():void, A3.Q0.U9():void, A3.Q0.y7():boolean, F3.r.cancelFocus(boolean):void, F3.r.getFocusMode():int, L0.d.accept(java.lang.Object):void, Ya.e.a():java.util.ArrayList, b0.D.c(com.android.camera.data.data.t):void, com.android.camera.ActivityBase.Zi():boolean, com.android.camera.Camera.Fj():boolean, com.android.camera.Camera.Lj():void, com.android.camera.Camera.Sj(boolean):void, com.android.camera.Camera.ac(com.android.camera.module.loader.base.StartControl):void, com.android.camera.Camera.yj(com.android.camera.Camera, java.lang.Throwable):void, com.android.camera.data.data.h.x0(int):boolean, com.android.camera.features.mode.doc.DocModule.setFrameAvailable(boolean):void, com.android.camera.fragment.FragmentBeauty.initView(android.view.View):void, com.android.camera.fragment.bottom.FragmentBottomPopupTips.Td(p2.a):boolean, com.android.camera.fragment.fastmotion.FragmentFastMotionPro.resetManually():void, com.android.camera.fragment.modeselector.FragmentModeSelector.p1():boolean, com.android.camera.fragment.watermark.wmSettingV2.preview.FragmentWatermarkPreview.Cb(com.android.camera.fragment.watermark.wmSettingV2.preview.FragmentWatermarkPreview, android.graphics.Bitmap):void, com.android.camera.ui.zoom.ZoomRatioToggleView.onClick(android.view.View):void, com.google.android.material.color.utilities.MaterialDynamicColors.controlHighlight():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.inversePrimary():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.outline():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.primaryFixedDim():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.primaryPaletteKeyColor():com.google.android.material.color.utilities.DynamicColor, com.xiaomi.milive.mode.MiLiveMasterModule.b.a(double):void, d2.j.<init>(android.content.Context, android.widget.LinearLayout, int):void, f0.o0.isSwitchOn(int):boolean, f0.q0.getDefaultValue(int):java.lang.String, s4.i.Z9(int):boolean] */
    public /* synthetic */ C0581k(int i10) {
        this.f327a = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00f1  */
    @Override // java.util.function.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        boolean z4;
        switch (this.f327a) {
            case 0:
                return ((com.android.camera.module.J) obj).getModuleState();
            case 1:
                return ((com.android.camera.module.J) obj).getCameraManager();
            case 2:
                if (((e0.p) obj).f21554a == 0) {
                    boolean z7 = C3593b.f29847h;
                    z4 = C3593b.C0436b.f29857a.e.n2() && !C3290b.Z();
                }
                return Boolean.valueOf(z4);
            case 3:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 16777206));
            case 4:
                return (r.b) ((WeakReference) obj).get();
            case 5:
                return Boolean.valueOf(((L0.Y) obj).i());
            case 6:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 251));
            case 7:
                return Boolean.valueOf(((V3.x1) obj).J7());
            case 8:
                return Boolean.valueOf(((T3.a) obj).Jb());
            case 9:
                return Boolean.valueOf(((V3.R0) obj).isSatCamera());
            case 10:
                ((T3.a) obj).pe();
                return Boolean.FALSE;
            case 11:
                return ((RecyclerView) obj).getAdapter();
            case 12:
                return Boolean.valueOf(((T3.a) obj).o7());
            case 13:
                return Integer.valueOf(((InterfaceC1065d0) obj).D4(7));
            case 14:
                return MaterialDynamicColors.lambda$outline$43((DynamicScheme) obj);
            case 15:
                return MaterialDynamicColors.lambda$primaryPaletteKeyColor$1((DynamicScheme) obj);
            case 16:
                return MaterialDynamicColors.lambda$controlHighlight$150((DynamicScheme) obj);
            case 17:
                return ((DynamicScheme) obj).primaryPalette;
            case 18:
                return MaterialDynamicColors.lambda$primaryFixedDim$107((DynamicScheme) obj);
            case 19:
                return Boolean.valueOf(((InterfaceC1087o0) obj).If(true));
            case 20:
                return Boolean.valueOf(((V3.L) obj).C3());
            case 21:
                return Float.valueOf(((float[]) obj)[0]);
            case 22:
                return ((com.android.camera.module.K) obj).zh();
            case 23:
                return Boolean.valueOf(((C1293d0) obj).A());
            default:
                return ((InterfaceC1064d) obj).de();
        }
    }
}
