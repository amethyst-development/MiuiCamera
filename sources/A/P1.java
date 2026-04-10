package A;

import F1.C0863b;
import L0.C0923o;
import L0.C0929v;
import L0.InterfaceC0915g;
import M0.f;
import P5.AbstractC0984a;
import P5.AbstractC0985a0;
import V3.InterfaceC1072h;
import V3.InterfaceC1077j0;
import V3.InterfaceC1088p;
import Xb.C1116f;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.features.mode.cosmeticmirror.ui.FragmentCosmeticMirror;
import com.android.camera.fragment.dialog.AutoHibernationFragment;
import com.android.camera.fragment.dollyZoom.FragmentDollyZoomProcess;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.fragment.top.FragmentTopMenu;
import com.android.camera.fragment.watermark.wmSettingV2.WmGalleryPreference;
import com.android.camera.module.BaseModule;
import com.android.camera.module.FunModule;
import com.android.camera2.compat.theme.custom.mm.top.C1641w0;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.StartExtraTopBarFirstPartLayout;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.milive.data.MusicItem;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import f0.C2297J;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import n9.C3009B;
import s3.InterfaceC3313i;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f121a;
    public final /* synthetic */ Object b;

    public /* synthetic */ P1(Object obj, int i10) {
        this.f121a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.extratopbar.StartExtraTopBarFirstPartLayout.a(java.util.ArrayList, r2.g):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        InterfaceC3313i userEventMgr;
        int i10 = 1;
        Object obj2 = this.b;
        switch (this.f121a) {
            case 0:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                if (!C1116f.s(((Camera) obj2).Zb().f10117a) && !((Boolean) d3.m.impl().map(new C0607p0(i10)).orElse(Boolean.FALSE)).booleanValue() && (userEventMgr = j10.getUserEventMgr()) != null) {
                    userEventMgr.enableCameraControls(true);
                }
                j10.setFrameAvailable(true);
                break;
            case 1:
                ((C0863b) obj2).invoke(obj);
                break;
            case 2:
                C3009B c3009b = (C3009B) obj;
                WmGalleryPreference wmGalleryPreference = (WmGalleryPreference) obj2;
                wmGalleryPreference.getClass();
                c3009b.b.forEach(new H0(wmGalleryPreference, 4));
                for (com.xiaomi.cam.watermark.b bVar : c3009b.b) {
                    wmGalleryPreference.f15117n.put(bVar.z(), bVar.t(wmGalleryPreference.f15108c));
                }
                break;
            case 3:
                InterfaceC0915g interfaceC0915g = (InterfaceC0915g) obj;
                ((C0929v) obj2).getClass();
                interfaceC0915g.d((M0.h) com.android.camera.data.data.v.g().b.a().stream().filter(new C0923o(interfaceC0915g.o(), 0)).findAny().map(new C0561g(5)).orElse(M0.h.f5077a), false);
                break;
            case 4:
                ((V3.U) obj).callRemoteOnZoomRatioChanged(Ag.a.z(((M5.g) obj2).f5111j));
                break;
            case 5:
                ((C0863b) obj2).invoke(obj);
                break;
            case 6:
                ((X3.c) obj).notifySpecifyDataSetChange(((P.c) obj2).e.getDisplayTitleString());
                break;
            case 7:
                ((AbstractC0984a.i) obj).onPictureTakenFinished(false, AbstractC0985a0.this.B(), 0);
                break;
            case 8:
                ((Rc.h) obj).w5((MusicItem) obj2);
                break;
            case 9:
                AutoHibernationFragment autoHibernationFragment = (AutoHibernationFragment) obj2;
                autoHibernationFragment.getClass();
                ((InterfaceC1072h) obj).v3(autoHibernationFragment);
                break;
            case 10:
                FragmentDollyZoomProcess.wc((FragmentDollyZoomProcess) obj2, (InterfaceC1088p) obj);
                break;
            case 11:
                ((X2.g) obj2).invoke(obj);
                break;
            case 12:
                FragmentTopAlert.lambda$closeLiveMusic$44((InterfaceC1077j0) obj2, (Gc.b) obj);
                break;
            case 13:
                C2297J c2297j = (C2297J) obj;
                FragmentTopMenu fragmentTopMenu = (FragmentTopMenu) obj2;
                fragmentTopMenu.getClass();
                String str = c2297j.i(c2297j.g()).f12802n;
                if (str.contains("X")) {
                    str = str.split("X")[0];
                }
                int i11 = Integer.parseInt(str);
                fragmentTopMenu.f14814w.setContentDescription(fragmentTopMenu.getResources().getQuantityString(R.plurals.eoo, i11, Integer.valueOf(i11)));
                break;
            case 14:
                ((FunModule) obj2).lambda$initializeRecorder$0((FragmentActivity) obj);
                break;
            case 15:
                ((C0863b) obj2).invoke(obj);
                break;
            case 16:
                ((C1641w0) obj2).invoke(obj);
                break;
            case 17:
                ((com.android.camera2.compat.theme.custom.mm.top.D0) obj2).invoke(obj);
                break;
            case 18:
                ((com.android.camera2.compat.theme.custom.mm.top.b1) obj2).invoke(obj);
                break;
            case 19:
                ((C0863b) obj2).invoke(obj);
                break;
            case 20:
                StartExtraTopBarFirstPartLayout.lambda$updateData$0((ArrayList) obj2, (r2.g) obj);
                break;
            case 21:
                ((DualVideoModuleBase) obj2).lambda$initializeCapabilities$4((AbstractC0984a) obj);
                break;
            case 22:
                DualVideoModuleBase.lambda$applyZoomForDevices$47((AbstractC0984a) obj2, (f.a) obj);
                break;
            case 23:
                ((MiLiveMasterModule) obj2).lambda$resetToIdle$15((FragmentActivity) obj);
                break;
            case 24:
                ((C0863b) obj2).invoke(obj);
                break;
            case 25:
                FragmentCosmeticMirror.Zc((FragmentCosmeticMirror) obj2, (V3.B) obj);
                break;
            case 26:
                ((V3.O0) obj).le((BaseModule) obj2);
                break;
            default:
                ((X2.g) obj2).invoke(obj);
                break;
        }
    }
}
