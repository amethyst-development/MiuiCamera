package A3;

import L0.InterfaceC0915g;
import M0.f;
import P5.AbstractC0984a;
import V3.InterfaceC1065d0;
import android.app.Activity;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import b0.C1300h;
import c5.C1427b;
import com.android.camera.b;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.module.BaseModule;
import com.android.camera.ui.AbstractC1571c;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.milive.ui.FragmentLiveSpeed;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;

/* JADX INFO: renamed from: A3.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0714o0 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f779a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.H0.accept(java.lang.Object):void, A3.Q0.Cb():void, A3.Q0.y7():boolean, M0.f.c(L0.A):L0.z, P9.n.c(v9.b$a):void, Z3.a.g():boolean, androidx.appcompat.widget.a.a(android.view.View):void, b0.Q.i():void, b0.Q.mapToCloudItems(int, java.util.Map<java.lang.Integer, java.util.List<com.xiaomi.camera.cloudfilter.entity.FilterData<com.xiaomi.camera.cloudfilter.entity.CloudFilterItem>>>):void, com.android.camera.features.mode.capture.CaptureModule.isCaptureWillCostHugeMemory():boolean, com.android.camera.features.mode.night.photo.NightModule.updateBeauty():void, com.android.camera.features.mode.portrait.PortraitModule.isCaptureWillCostHugeMemory():boolean, com.android.camera.fragment.dual.FragmentZoomPanel.notifyAfterFrameAvailable(int):void, com.android.camera.fragment.fastmotion.FragmentFastMotionPro.onCustomWheelScroll(com.android.camera.data.data.c, boolean, boolean, int, int):boolean, com.android.camera.fragment.top.FragmentTopAlert.changeTopAlertForAccessibility(boolean):void, com.android.camera.module.BaseModule.trackGeneralInfo(boolean, com.android.camera.fragment.beauty.p, boolean, int, java.lang.Boolean, java.lang.String, java.lang.Boolean, java.lang.Long, java.lang.Integer):void, com.android.camera.module.Camera2Module.getFixTimeForBackSAT(P5.g):long, com.android.camera.module.Camera2Module.shouldEnableMfHdrQuickShot():boolean, com.android.camera.module.Camera2Module.updateBeauty():void, com.android.camera.module.Camera2Module.updateFaceAgeAnalyze():void, com.android.camera.ui.c.a.drawLineLite(com.android.camera.ui.c$a$a, int, android.graphics.Canvas, boolean, float):void, com.google.android.material.color.utilities.MaterialDynamicColors.onSecondaryFixed():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onSurface():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.primaryContainer():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.secondaryFixed():com.google.android.material.color.utilities.DynamicColor, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.onSingleTapUp(int, int, boolean):void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.stopVideoRecording(boolean):boolean, com.xiaomi.milive.mode.MiLiveMasterModule.updateFaceAgeAnalyze():void, com.xiaomi.milive.ui.FragmentLiveSpeed.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void, s0.f.f(android.app.Activity):int, s3.d.a1(boolean):void] */
    public /* synthetic */ C0714o0(int i10) {
        this.f779a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f779a) {
            case 0:
                return Float.valueOf(((L5.a) obj).l0());
            case 1:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 195));
            case 2:
                V3.R0 r02 = (V3.R0) obj;
                if (!r02.isDoingAction() && !r02.isRecording()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                return Boolean.valueOf(interfaceC1065d0.Wb(7, 251) || interfaceC1065d0.Wb(7, 4018));
            case 4:
                return ((S3.j) obj).r5();
            case 5:
                return Boolean.valueOf(((b.C0201b) obj).i());
            case 6:
                return ((InterfaceC0915g) obj).q();
            case 7:
                return ((f.a) obj).a();
            case 8:
                return (v9.b) ((Map.Entry) obj).getValue();
            case 9:
                CopyOnWriteArrayList copyOnWriteArrayList = FragmentLiveSpeed.f19310g;
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 4093));
            case 10:
                return Boolean.valueOf(((s4.e) obj).b());
            case 11:
                return Boolean.valueOf(((V3.R0) obj).isRecorderStoped());
            case 12:
                return ((BaseModule) obj).getZoomManager().F();
            case 13:
                return ((T3.a) obj).r1(17);
            case 14:
                return ((RecyclerView) obj).getAdapter();
            case 15:
                return Boolean.valueOf(((C1497p) obj).e());
            case 16:
                return ((C1300h) obj).getItems();
            case 17:
                return FragmentTopAlert.lambda$changeTopAlertForAccessibility$58((InterfaceC1065d0) obj);
            case 18:
                return C1427b.a((k3.k) obj);
            case 19:
                return ((AbstractC1571c.a.C0217a) obj).e;
            case 20:
                return ((DynamicScheme) obj).secondaryPalette;
            case 21:
                return MaterialDynamicColors.lambda$primaryContainer$59((DynamicScheme) obj);
            case 22:
                return ((DynamicScheme) obj).secondaryPalette;
            case 23:
                return ((DynamicScheme) obj).neutralPalette;
            case 24:
                return DualVideoModuleBase.lambda$stopVideoRecording$39((L0.X) obj);
            case 25:
                return (Fragment) ((List) obj).get(1);
            case 26:
                return (WindowManager) ((Activity) obj).getSystemService(WindowManager.class);
            case 27:
                return ((AbstractC0984a) obj).o();
            default:
                return Boolean.valueOf(((a4.d) obj).lf());
        }
    }
}
