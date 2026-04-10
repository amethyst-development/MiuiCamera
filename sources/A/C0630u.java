package A;

import M0.f;
import V3.InterfaceC1065d0;
import V3.InterfaceC1066e;
import V3.InterfaceC1069f0;
import V3.InterfaceC1087o0;
import android.view.Display;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.fragment.BaseFragmentPagerAdapter;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import java.util.Objects;
import java.util.function.Function;
import s0.C3294f;
import za.C3767a;

/* JADX INFO: renamed from: A.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0630u implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f406a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.F.run():void, C3.H.b():void, C3.c0.g():boolean, C3.q0.a():void, L0.d0.a(float[], L0.A):void, N5.c.v2():void, Z3.a.a():boolean, com.android.camera.ActivityBase.cj():boolean, com.android.camera.Camera.Yj(boolean):void, com.android.camera.Camera.onKeyUp(int, android.view.KeyEvent):boolean, com.android.camera.Camera.onUserInteraction():void, com.android.camera.Camera.d.a():void, com.android.camera.ProximitySensorLock.b():void, com.android.camera.features.mode.capture.CaptureModule.appendPreviewDecoder(ba.d, ba.f, Xb.d):void, com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview.updateView(android.view.View, android.os.Bundle):void, com.android.camera.fragment.FragmentBottomIntentDone.updateView4Simple(android.view.View, android.os.Bundle, boolean):void, com.android.camera.fragment.aiwatermark.FragmentAIWatermark.Zc(H.m, J.e, android.widget.FrameLayout$LayoutParams):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.updateView(android.view.View, android.os.Bundle):void, com.android.camera.fragment.dialog.AutoHibernationFragment.onResume():void, com.android.camera.fragment.manually.FragmentProPanel.onPageScrollStateChanged(int):void, com.android.camera.fragment.modeselector.FragmentModeSelector.C(android.view.MotionEvent):boolean, com.android.camera.fragment.modeselector.FragmentModeSelector.onClick(android.view.View):void, com.android.camera.fragment.modeselector.FragmentZoomView.wc():int, com.android.camera.guide.FragmentNewBieGuide.yh():void, com.android.camera.ui.CameraSnapView.j(int, int, android.view.MotionEvent, int):boolean, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.onCustomWheelScroll(com.android.camera.data.data.c, boolean, boolean, int, int):boolean, com.google.android.material.color.utilities.MaterialDynamicColors.onBackground():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onSecondaryFixedVariant():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onSurfaceVariant():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.secondaryContainer():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.textHintInverse():com.google.android.material.color.utilities.DynamicColor, com.xiaomi.mimoji.common.module.MimojiVideoModule.a.a(double):void, e0.p.t(int, java.util.concurrent.CopyOnWriteArrayList, java.util.concurrent.CopyOnWriteArrayList):java.util.HashMap, f0.E.c(f0.w0$a):void] */
    public /* synthetic */ C0630u(int i10) {
        this.f406a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f406a) {
            case 0:
                return Boolean.valueOf(((InterfaceC1069f0) obj).isShowing());
            case 1:
                return ((com.android.camera.module.J) obj).getUserEventMgr();
            case 2:
                return C3294f.d((Display) obj);
            case 3:
                return Boolean.valueOf(((V3.V0) obj).Wa(null).a());
            case 4:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 16777206));
            case 5:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 251));
            case 6:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                return Boolean.valueOf(j10.isRepeatingRequestInProgress() || (j10.getModuleState().K() && j10.isWaitingDoubleTapResult()));
            case 7:
                return ((com.android.camera.module.K) obj).B();
            case 8:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                return Boolean.valueOf(interfaceC1065d0.Wb(7, 251) || interfaceC1065d0.Wb(7, 4018));
            case 9:
                ((f.a) obj).getClass();
                return Float.valueOf(1.0f);
            case 10:
                return Boolean.valueOf(((V3.j1) obj).R7() != 176);
            case 11:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 251));
            case 12:
                CloudFilterItem cloudFilterItem = (CloudFilterItem) obj;
                return new FilterData(cloudFilterItem, cloudFilterItem.getInitValue(), 20);
            case 13:
                return Integer.valueOf(((T3.a) obj).bc());
            case 14:
                return Boolean.valueOf(((V3.R0) obj).isBlockSnap());
            case 15:
                return Boolean.valueOf(((C3767a) obj).f30669a && ((Boolean) Y9.d.b().a(Boolean.TRUE, "pref_scan_qrcode_key")).booleanValue());
            case 16:
                return Boolean.valueOf(((InterfaceC1066e) obj).getPressAnimationEnabled());
            case 17:
                return ((RecyclerView) obj).getAdapter();
            case 18:
                return MaterialDynamicColors.lambda$onSurfaceVariant$36((DynamicScheme) obj);
            case 19:
                return ((DynamicScheme) obj).secondaryPalette;
            case 20:
                return ((DynamicScheme) obj).secondaryPalette;
            case 21:
                return ((DynamicScheme) obj).neutralPalette;
            case 22:
                return ((DynamicScheme) obj).neutralPalette;
            case 23:
                return Boolean.valueOf(((Rc.f) obj).S8());
            case 24:
                return Boolean.valueOf(((InterfaceC1087o0) obj).If(true));
            case 25:
                return ((a4.d) obj).Be();
            case 26:
                return ((T3.a) obj).n7();
            case 27:
                return Objects.toString((Float) obj);
            default:
                return ((BaseFragmentPagerAdapter) obj).f13272a;
        }
    }
}
