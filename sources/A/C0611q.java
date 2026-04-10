package A;

import L0.C0929v;
import L0.InterfaceC0915g;
import M0.f;
import V3.InterfaceC1065d0;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.ViewModelProvider;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.module.VideoModule;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.xiaomi.camera.base.viewmodels.CameraMainViewModel;
import com.xiaomi.mimoji.common.module.MimojiModule;
import java.util.ArrayList;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: A.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0611q implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f366a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.z.accept(java.lang.Object):void, A3.Q0.B1(int, java.lang.String):void, A3.Q0.C7():void, A3.Q0.F1(int):void, A3.Q0.Kh():void, A3.Q0.Pc():void, A3.Q0.U9():void, A3.Q0.mc(android.view.MotionEvent, float):boolean, A3.Q0.ni(boolean):void, A3.Q0.v9():int, C3.A.a():void, C3.A.t():boolean, C3.k0.a():void, C3.q0.a():void, M5.g.x0(int):byte, N5.x.h7(float, float, int):boolean, N5.y.h7(float, float, int):boolean, P9.n.b.run():void, Z3.a.j():boolean, com.android.camera.ActivityBase.Zh():int, com.android.camera.features.mode.street.StreetModule.checkShutterCondition():boolean, com.android.camera.fragment.beauty.LevelBeautyAdapter.b.onClick(android.view.View):void, com.android.camera.fragment.bottom.FragmentBottomPopupTips.updateLyingDirectHint(boolean, boolean):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.blockSnap():boolean, com.android.camera.fragment.dialog.AutoHibernationFragment.Ma():void, com.android.camera.fragment.dialog.AutoHibernationFragment.onResume():void, com.android.camera.fragment.dual.FragmentDualMenu.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void, com.android.camera.fragment.g.accept(java.lang.Object):void, com.android.camera.fragment.subtitle.FragmentSubtitle.mb():void, com.android.camera.fragment.watermark.wmSettingV2.preview.FragmentWatermarkPreview.Z6():void, com.android.camera.guide.FragmentNewBieGuide.sf():void, com.android.camera.module.BaseModule.checkShutterCondition():boolean, com.android.camera.module.BaseModule.onScaleEnd():void, com.android.camera.module.BaseModule.trackGeneralInfo(boolean, com.android.camera.fragment.beauty.p, boolean, int, java.lang.Boolean, java.lang.String, java.lang.Boolean, java.lang.Long, java.lang.Integer):void, com.android.camera.module.Camera2Module.isQueueFull():boolean, com.android.camera.module.Camera2Module.isRecording():boolean, com.android.camera.module.SuperMoonModule.checkShutterCondition():boolean, com.android.camera.module.VideoModule.trackProVideoInfo():void, com.android.camera.module.pano.PanoramaModule.createEngine(double):boolean, com.android.camera.ui.w0.b.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.resetManually():void, com.google.android.material.color.utilities.MaterialDynamicColors.background():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.primary():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.secondaryPaletteKeyColor():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.surfaceVariant():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.textPrimaryInverse():com.google.android.material.color.utilities.DynamicColor, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.isZoomEnabled():boolean, com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess.ah():boolean, com.xiaomi.mimoji.common.module.MimojiModule.lambda$stopScreenLight$13():void, f0.B.g():java.util.concurrent.ConcurrentHashMap<M0.g, java.lang.Integer>, f0.B.j():void] */
    public /* synthetic */ C0611q(int i10) {
        this.f366a = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b6  */
    @Override // java.util.function.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        boolean z4 = true;
        i = 1;
        i = 1;
        int i10 = 1;
        z = true;
        boolean z7 = true;
        z = true;
        boolean z10 = true;
        z = true;
        boolean z11 = true;
        z4 = true;
        boolean zNoneMatch = false;
        zNoneMatch = false;
        switch (this.f366a) {
            case 0:
                return Integer.valueOf(((com.android.camera.module.J) obj).getModuleIndex());
            case 1:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 4093));
            case 2:
                V3.R0 r02 = (V3.R0) obj;
                if (!r02.isDoingAction() && !r02.isRecording()) {
                    z4 = false;
                }
                return Boolean.valueOf(z4);
            case 3:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 16777206));
            case 4:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(13, 255));
            case 5:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (!interfaceC1065d0.Wb(7, 251) && !interfaceC1065d0.Wb(7, 4018)) {
                    z11 = false;
                }
                return Boolean.valueOf(z11);
            case 6:
                return Boolean.valueOf(((com.android.camera.module.K) obj).Yf());
            case 7:
                return ((f.a) obj).f5073a;
            case 8:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 251));
            case 9:
                InterfaceC1065d0 interfaceC1065d02 = (InterfaceC1065d0) obj;
                if (!interfaceC1065d02.Wb(7, 251) && !interfaceC1065d02.Wb(7, 4018)) {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 10:
                return (v9.b) ((Map.Entry) obj).getValue();
            case 11:
                int i11 = FragmentBottomAction.f13776r0;
                return Boolean.valueOf(((V3.R0) obj).isBlockSnap());
            case 12:
                FragmentActivity activity = (FragmentActivity) obj;
                kotlin.jvm.internal.l.f(activity, "activity");
                Xb.G.a();
                return (CameraMainViewModel) new ViewModelProvider(activity).get(CameraMainViewModel.class);
            case 13:
                return Boolean.valueOf(((V3.R0) obj).isRecordingPaused());
            case 14:
                return Boolean.valueOf(((a4.b) obj).e5());
            case 15:
                V3.R0 r03 = (V3.R0) obj;
                if (!r03.isDoingAction() && !r03.isRecording()) {
                    z7 = false;
                }
                return Boolean.valueOf(z7);
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                int iA = Q1.e.c().a();
                int iB = Q1.a.b();
                switch (iA) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                        i10 = iA;
                        break;
                    case 4:
                        if (iB != 2) {
                            i10 = iB == 3 ? 3 : 0;
                        }
                        break;
                    case 5:
                        if (iB == 2) {
                            i10 = 2;
                            break;
                        }
                        break;
                    case 6:
                        if (iIntValue != 1 && iIntValue != 2) {
                        }
                        break;
                    default:
                        if (iB != 2) {
                            if (iB != 3) {
                            }
                        }
                        i10 = 2;
                        break;
                }
                return Integer.valueOf(i10);
            case 17:
                return Boolean.valueOf(((V3.b1) obj).x7());
            case 18:
                return VideoModule.lambda$trackProVideoInfo$39((b0.A0) obj);
            case 19:
                return Integer.valueOf(((V3.H0) obj).Yb());
            case 20:
                return Boolean.valueOf(!((V3.D0) obj).kf());
            case 21:
                return ((RecyclerView) obj).getAdapter();
            case 22:
                return MaterialDynamicColors.lambda$textPrimaryInverse$153((DynamicScheme) obj);
            case 23:
                return MaterialDynamicColors.lambda$primary$53((DynamicScheme) obj);
            case 24:
                return ((DynamicScheme) obj).secondaryPalette;
            case 25:
                return ((DynamicScheme) obj).neutralPalette;
            case 26:
                return ((DynamicScheme) obj).neutralVariantPalette;
            case 27:
                C0929v c0929v = ((L0.X) obj).b;
                if (c0929v != null) {
                    ArrayList<InterfaceC0915g> arrayListB = c0929v.b(false);
                    if (!arrayListB.isEmpty()) {
                        zNoneMatch = arrayListB.stream().noneMatch(new L0.L(zNoneMatch ? 1 : 0));
                    }
                }
                return Boolean.valueOf(zNoneMatch);
            case 28:
                return MimojiModule.lambda$stopScreenLight$10((FragmentActivity) obj);
            default:
                return Integer.valueOf(M0.f.f().a((L0.A) obj));
        }
    }
}
