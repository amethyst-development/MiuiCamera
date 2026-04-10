package A;

import V3.InterfaceC1072h;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V3.InterfaceC1094s0;
import V3.InterfaceC1097u;
import android.view.View;
import b0.C1289b0;
import b0.C1310m;
import com.android.camera.Camera;
import com.android.camera.b;
import com.android.camera.features.mode.street.StreetModule;
import com.android.camera.fragment.FragmentMainContent;
import com.android.camera.fragment.beauty.TemplateMakeups2Fragment;
import com.android.camera.fragment.dialog.AutoHibernationFragment;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.fragment.top.FragmentTopConfig;
import com.android.camera.module.BaseModule;
import com.android.camera2.compat.theme.custom.mm.top.C1618k0;
import com.android.camera2.compat.theme.custom.mm.top.C1631r0;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import v3.C3474r;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24a;
    public final /* synthetic */ Object b;

    public /* synthetic */ E0(Object obj, int i10) {
        this.f24a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.beauty.TemplateMakeups2Fragment.Ii(com.android.camera.fragment.beauty.TemplateMakeups2Fragment, com.android.camera.data.data.w):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f24a) {
            case 0:
                Camera camera = (Camera) this.b;
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                camera.Si().f18266i.notifyFirstFrameArrived(1);
                break;
            case 1:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                ((b0.K) this.b).k(j10.getModuleIndex());
                j10.getUserEventMgr().updatePreferenceInWorkThread(29);
                break;
            case 2:
                ((InterfaceC1086o) obj).ib(39, ((C3.A) this.b).f1310g, com.android.camera.data.data.h.l0(), new Object[0]);
                break;
            case 3:
                ((InterfaceC1087o0) obj).u1(((F3.r) this.b).f2726W);
                break;
            case 4:
                b.C0201b c0201b = (b.C0201b) obj;
                C3474r c3474r = ((G3.f) this.b).f3015f;
                c0201b.getClass();
                com.android.camera.b.this.b = new WeakReference<>(c3474r);
                break;
            case 5:
                AutoHibernationFragment autoHibernationFragment = (AutoHibernationFragment) this.b;
                autoHibernationFragment.getClass();
                ((InterfaceC1072h) obj).U5(autoHibernationFragment);
                break;
            case 6:
                ((C1310m) this.b).invoke(obj);
                break;
            case 7:
                StreetModule.lambda$onSATMasterIdChanged$7((C1289b0) this.b, (V3.W0) obj);
                break;
            case 8:
                ((FragmentMainContent) this.b).f13370h.setCameraTrackInfo(((BaseModule) obj).getTrackInfo());
                break;
            case 9:
                TemplateMakeups2Fragment.Ii((TemplateMakeups2Fragment) this.b, (com.android.camera.data.data.w) obj);
                break;
            case 10:
                ((FragmentTopAlert) this.b).lambda$addViewToToastLayout$14((S3.j) obj);
                break;
            case 11:
                ((V3.S0) obj).ug(com.android.camera.data.data.j.C(((FragmentTopConfig) this.b).mCurrentMode) ? 0 : 8);
                break;
            case 12:
                ((MainTopBar) this.b).lambda$updateTopBarData$39((InterfaceC1097u) obj);
                break;
            case 13:
                ((V3.e1) obj).onUltraPixelClick((View) this.b);
                break;
            case 14:
                ((C1631r0) this.b).invoke(obj);
                break;
            case 15:
                ((Bg.n) this.b).invoke(obj);
                break;
            case 16:
                ((C1618k0) this.b).invoke(obj);
                break;
            case 17:
                ((com.android.camera2.compat.theme.custom.mm.top.h1) this.b).invoke(obj);
                break;
            case 18:
                ((com.android.camera2.compat.theme.custom.mm.top.j1) this.b).invoke(obj);
                break;
            case 19:
                ((DualVideoRecordModule) this.b).lambda$onRecorderStarted$10((L0.X) obj);
                break;
            case 20:
                ((InterfaceC1094s0) obj).refreshFragment(SessionDescription.SUPPORTED_SDP_VERSION, ((com.android.camera.data.data.c) this.b).getDisplayTitleString());
                break;
            default:
                V3.X x2 = (V3.X) obj;
                if (x2.L9()) {
                    x2.O2(true);
                    ((com.android.camera.module.J) this.b).getCameraManager().N().d(!C3594c.f29866l);
                }
                break;
        }
    }
}
