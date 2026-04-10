package A;

import L0.EnumC0933z;
import L0.InterfaceC0915g;
import P5.AbstractC0984a;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1091q0;
import android.view.Display;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.ActivityBase;
import com.android.camera.fragment.manually.adapter.ManuallyConfigAdapter;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import s3.InterfaceC3314j;
import w9.C3596a;

/* JADX INFO: renamed from: A.t1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0627t1 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f401a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [B3.j.i(android.hardware.camera2.CaptureResult):boolean, P5.g.p0():boolean, com.android.camera.Camera.Fj():boolean, com.android.camera.Camera.Lj():void, com.android.camera.Camera.Rj():void, com.android.camera.Camera.Sj(boolean):void, com.android.camera.Camera.Zc(boolean):void, com.android.camera.Camera.ac(com.android.camera.module.loader.base.StartControl):void, com.android.camera.Camera.yj(com.android.camera.Camera, java.lang.Throwable):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.yh(boolean):boolean, com.android.camera.fragment.modeselector.FragmentModeSelector.onClick(android.view.View):void, com.android.camera.fragment.modeselector.FragmentModeSelector.rg(boolean):void, com.android.camera.module.AmbilightModule.startAmbilightShooting():void, com.android.camera.module.BaseModule.getCameraCapabilities():P5.g, com.android.camera.module.DollyZoomModule.onShutterButtonClick(int):boolean, com.android.camera.module.VideoModule.applyAudio2micStatus():void, com.android.camera.module.VideoModule.needDisableEISAndOIS():boolean, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.getStreamingController():A.Q3, com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost.getStreamingController():A.Q3, com.android.camera2.compat.theme.custom.mm.top.w.updateResource(int):r2.h, com.google.android.material.color.utilities.MaterialDynamicColors.inverseSurface():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.neutralPaletteKeyColor():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onSecondary():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.shadow():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.tertiaryFixedDim():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.textSecondaryAndTertiaryInverseDisabled():com.google.android.material.color.utilities.DynamicColor, com.xiaomi.microfilm.vlogpro.mode.VlogProModule.startVideoRecording():void] */
    public /* synthetic */ C0627t1(int i10) {
        this.f401a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        z = true;
        z = true;
        boolean z4 = true;
        switch (this.f401a) {
            case 0:
                return ((InterfaceC3314j) obj).r();
            case 1:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(13, 255));
            case 2:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 16777206));
            case 3:
                return ((B3.i) obj).getCameraManager();
            case 4:
                return ((L0.Y) obj).d();
            case 5:
                return Integer.valueOf(((InterfaceC0915g) obj).c() != EnumC0933z.b ? 2 : 1);
            case 6:
                return ((C3596a) obj).f29875h;
            case 7:
                return ((R6.k) obj).i();
            case 8:
                return Boolean.valueOf(((InterfaceC1091q0) obj).g8());
            case 9:
                return ((P9.o) obj).f7788r;
            case 10:
                return Float.valueOf(((InterfaceC1064d) obj).W2());
            case 11:
                return Integer.valueOf(((ManuallyConfigAdapter) ((RecyclerView.Adapter) obj)).d);
            case 12:
                return ((RecyclerView) obj).getAdapter();
            case 13:
                return ((a4.c) obj).N3();
            case 14:
                return ((AbstractC0984a) obj).p();
            case 15:
                return ((ActivityBase) obj).f11990l0;
            case 16:
                return ((DynamicScheme) obj).secondaryPalette;
            case 17:
                return MaterialDynamicColors.lambda$neutralPaletteKeyColor$7((DynamicScheme) obj);
            case 18:
                return MaterialDynamicColors.lambda$inverseSurface$38((DynamicScheme) obj);
            case 19:
                return ((DynamicScheme) obj).neutralPalette;
            case 20:
                return MaterialDynamicColors.lambda$tertiaryFixedDim$135((DynamicScheme) obj);
            case 21:
                return ((DynamicScheme) obj).neutralPalette;
            case 22:
                return Integer.valueOf(((InterfaceC1065d0) obj).D4(7));
            case 23:
                return Boolean.valueOf(((V3.s1) obj).K4());
            case 24:
                return Boolean.valueOf(((Rc.f) obj).G4());
            case 25:
                return (Fragment) ((List) obj).get(1);
            case 26:
                return Optional.ofNullable(((Display) obj).getCutout());
            case 27:
                V3.R0 r02 = (V3.R0) obj;
                LinkedList<Integer> linkedList = FragmentModeSelector.f14432p;
                if (!r02.isDoingAction() && !r02.isRecording() && !r02.isRecordingPaused()) {
                    z4 = false;
                }
                return Boolean.valueOf(z4);
            case 28:
                return Boolean.valueOf(((a4.d) obj).I6());
            default:
                return Integer.valueOf(((InterfaceC1065d0) obj).D4(7));
        }
    }
}
