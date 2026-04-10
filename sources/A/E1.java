package A;

import Gc.e;
import P5.C0989c0;
import Te.a;
import We.k;
import android.content.Context;
import android.provider.MediaStore;
import androidx.appcompat.widget.Toolbar;
import androidx.core.widget.ContentLoadingProgressBar;
import androidx.profileinstaller.ProfileInstallerInitializer;
import androidx.room.QueryInterceptorDatabase;
import com.android.camera.Camera;
import com.android.camera.fragment.FragmentMainContent;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.fragment.film.FragmentTimeBackflowProcess;
import com.android.camera.fragment.watermark.wmSettingV1.WatermarkTopAdapter;
import com.android.camera.log.Log;
import com.android.camera.module.AmbilightModule;
import com.android.camera.module.BaseModule;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.TimeFreezeModule;
import com.android.camera.module.VideoModule;
import com.android.camera.module.pano.PanoramaModule;
import com.android.camera2.compat.theme.custom.mm.top.MenuExpendBaseAnimationComponent;
import com.google.android.material.search.SearchBar;
import com.xiaomi.camera.common.LifecycleAsyncTask;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.microfilm.vlog.mode.LiveModuleSubVV;
import com.xiaomi.microfilm.vlog.vv.FragmentVVProcess;
import com.xiaomi.microfilm.vlogpro.mode.VlogProModule;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTimeline;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import lf.InterfaceC2906a;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25a;
    public final /* synthetic */ Object b;

    public /* synthetic */ E1(Object obj, int i10) {
        this.f25a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.room.QueryInterceptorDatabase.f(androidx.room.QueryInterceptorDatabase):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.AmbilightModule.hb(com.android.camera.module.AmbilightModule):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.TimeFreezeModule.Zc(com.android.camera.module.TimeFreezeModule):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.MenuExpendBaseAnimationComponent.a(com.android.camera2.compat.theme.custom.mm.top.MenuExpendBaseAnimationComponent):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.material.search.SearchBar.b(com.google.android.material.search.SearchBar):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.microfilm.vlog.mode.LiveModuleSubVV.E9(com.xiaomi.microfilm.vlog.mode.LiveModuleSubVV):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.microfilm.vlogpro.mode.VlogProModule.E9(com.xiaomi.microfilm.vlogpro.mode.VlogProModule):void */
    @Override // java.lang.Runnable
    public final void run() {
        Object objA;
        Object obj = this.b;
        switch (this.f25a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                Camera camera = (Camera) obj;
                camera.Tj(camera.f12002r0, 0);
                break;
            case 1:
                Z3 z32 = (Z3) obj;
                z32.d.registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, z32.f227g);
                z32.d.registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, z32.f228h);
                break;
            case 2:
                WatermarkTopAdapter watermarkTopAdapter = (WatermarkTopAdapter) obj;
                watermarkTopAdapter.notifyItemChanged(watermarkTopAdapter.b.size() - 1);
                break;
            case 3:
                Hc.c cVar = (Hc.c) obj;
                e.a aVar = cVar.f3438i;
                if (aVar != null && cVar.f3435f != null) {
                    MiLiveModule miLiveModule = MiLiveModule.this;
                    Log.d(miLiveModule.TAG, "onRecorderError", new Object[0]);
                    miLiveModule.resetToIdle();
                    miLiveModule.listenPhoneState(false);
                    break;
                }
                break;
            case 4:
                LifecycleAsyncTask.a((LifecycleAsyncTask) obj, null);
                break;
            case 5:
                Oc.c cVar2 = (Oc.c) obj;
                cVar2.getClass();
                XmsTimeline xmsTimeline = a.C0103a.f8632a.e;
                if (xmsTimeline != null && xmsTimeline.getStatus() == 1) {
                    Log.d(cVar2.f6199a, "pausePlayer: ", new Object[0]);
                    XmsContext.getInstance().cancelExport(xmsTimeline);
                    XmsContext.getInstance().pause(xmsTimeline);
                    cVar2.b.updateState(7);
                    break;
                }
                break;
            case 6:
                ((C0989c0) obj).C();
                break;
            case 7:
                T7.b this$0 = (T7.b) obj;
                kotlin.jvm.internal.l.f(this$0, "this$0");
                CopyOnWriteArraySet<InterfaceC2906a<We.s>> copyOnWriteArraySet = this$0.b;
                try {
                    objA = Xe.u.t0(copyOnWriteArraySet);
                    copyOnWriteArraySet.clear();
                } catch (Throwable th2) {
                    objA = We.l.a(th2);
                }
                List list = (List) (objA instanceof k.a ? null : objA);
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC2906a) it.next()).invoke();
                    }
                }
                break;
            case 8:
                FragmentBottomAction.We((FragmentBottomAction) obj);
                break;
            case 9:
                ((Toolbar) obj).invalidateMenu();
                break;
            case 10:
                ((ContentLoadingProgressBar) obj).lambda$new$0();
                break;
            case 11:
                ProfileInstallerInitializer.writeInBackground((Context) obj);
                break;
            case 12:
                QueryInterceptorDatabase.beginTransactionNonExclusive$lambda$1((QueryInterceptorDatabase) obj);
                break;
            case 13:
                ((AlertDialog) obj).dismiss();
                break;
            case 14:
                ((FragmentTimeBackflowProcess) obj).f14246e0 = false;
                break;
            case 15:
                ((FragmentMainContent) obj).Ac();
                break;
            case 16:
                ((AmbilightModule) obj).stopAmbilightShooting();
                break;
            case 17:
                ((BaseModule) obj).lambda$setFrameAvailable$1();
                break;
            case 18:
                ((Camera2Module) obj).lambda$handleZslSoundAndAnim$7();
                break;
            case 19:
                ((TimeFreezeModule) obj).lambda$onFragmentResume$5();
                break;
            case 20:
                ((VideoModule) obj).lambda$releaseResources$52();
                break;
            case 21:
                ((PanoramaModule) obj).lambda$requestStopShooting$7();
                break;
            case 22:
                ((MenuExpendBaseAnimationComponent) obj).lambda$reverse$0();
                break;
            case 23:
                ((SearchBar) obj).lambda$startOnLoadAnimation$1();
                break;
            case 24:
                ((DualVideoModuleBase) obj).lambda$onCameraAbnormal$37();
                break;
            case 25:
                ((LiveModuleSubVV) obj).lambda$setOrientationParameter$9();
                break;
            case 26:
                ((FragmentVVProcess) obj).Fh(true);
                break;
            case 27:
                ((VlogProModule) obj).lambda$setFrameAvailable$1();
                break;
            case 28:
                ((MiLiveMasterModule) obj).lambda$notifyFirstFrameArrived$8();
                break;
            default:
                FragmentFu2Edit fragmentFu2Edit = (FragmentFu2Edit) obj;
                if (fragmentFu2Edit.isAdded()) {
                    fragmentFu2Edit.f19542n.sendAccessibilityEvent(8);
                }
                break;
        }
    }
}
