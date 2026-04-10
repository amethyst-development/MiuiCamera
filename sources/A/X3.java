package A;

import A3.C0673d0;
import Gc.e;
import Rc.g;
import android.content.ContentResolver;
import android.os.HandlerThread;
import androidx.room.QueryInterceptorDatabase;
import androidx.view.Lifecycle;
import com.android.camera.description.DescriptionDialogFragment;
import com.android.camera.features.mode.pro.rec.ProRecModule;
import com.android.camera.fragment.FragmentWideSelfie;
import com.android.camera.fragment.dollyZoom.FragmentDollyZoomProcess;
import com.android.camera.fragment.film.FragmentFilmDreamProcess;
import com.android.camera.fragment.film.FragmentTimeBackflowProcess;
import com.android.camera.log.Log;
import com.android.camera.module.CloneModule;
import com.android.camera.module.video.FilmTimeBackflowModule;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.StreamTextureView;
import com.google.android.material.motion.MaterialBackOrchestrator;
import com.xiaomi.Video2GifEditer.EffectMediaPlayer;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.common.LifecycleAsyncTask;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.qcom.ImageReceiverExecutor;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.idm.api.IDMBase;
import com.xiaomi.idm.api.IDMBase$mConnection$1;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.microfilm.vlog.vv.FragmentVVProcess;
import com.xiaomi.microfilm.vlogpro.mode.VlogProModule;
import com.xiaomi.milive.data.MusicItem;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import com.xiaomi.milive.music.LiveMusicOperation;
import com.xiaomi.milive.ui.FragmentLiveMasterReview;
import com.xiaomi.mimoji.common.fragment.other.FragmentMimojiFullScreen;
import io.reactivex.Completable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.Reference;
import java.util.Iterator;
import m3.C2949a;
import miuix.animation.ViewTarget;
import qb.c;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f213a;
    public final /* synthetic */ Object b;

    public /* synthetic */ X3(Object obj, int i10) {
        this.f213a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.FragmentWideSelfie.ud(com.android.camera.fragment.FragmentWideSelfie):java.lang.String */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.mimoji.common.fragment.other.FragmentMimojiFullScreen.Ac(com.xiaomi.mimoji.common.fragment.other.FragmentMimojiFullScreen):void */
    /* JADX DEBUG: Class process forced to load method for inline: miuix.animation.ViewTarget.a(miuix.animation.ViewTarget):void */
    @Override // java.lang.Runnable
    public final void run() {
        EffectMediaPlayer effectMediaPlayer;
        switch (this.f213a) {
            case 0:
                Z3 z32 = (Z3) this.b;
                ContentResolver contentResolver = z32.d;
                if (contentResolver != null) {
                    contentResolver.unregisterContentObserver(z32.f227g);
                    z32.d.unregisterContentObserver(z32.f228h);
                }
                z32.f230j = null;
                HandlerThread handlerThread = z32.f229i;
                if (handlerThread != null) {
                    handlerThread.quitSafely();
                    z32.f229i = null;
                    return;
                }
                return;
            case 1:
                A3.Y0 y02 = ((A3.X0) this.b).b;
                y02.f622c = false;
                com.android.camera.module.J j10 = y02.f624g.Si().f18266i;
                if (j10.getModuleIndex() == 217) {
                    ((FilmTimeBackflowModule) j10).stopVideoRecording(false);
                    return;
                }
                return;
            case 2:
                e.a aVar = ((Hc.c) this.b).f3438i;
                return;
            case 3:
                LifecycleAsyncTask lifecycleAsyncTask = (LifecycleAsyncTask) this.b;
                Iterator it = lifecycleAsyncTask.f18347f.iterator();
                while (it.hasNext()) {
                    Lifecycle lifecycle = (Lifecycle) ((Reference) it.next()).get();
                    if (lifecycle != null) {
                        lifecycle.removeObserver(lifecycleAsyncTask);
                    }
                }
                return;
            case 4:
                Rc.h.impl().ifPresent(new C0673d0((String) this.b, 3));
                return;
            case 5:
                ((LiveMusicOperation) this.b).getClass();
                Log.d("LiveMusicOperation", "stopTimer ", new Object[0]);
                return;
            case 6:
                Rc.e eVar = (Rc.e) this.b;
                g.a aVar2 = eVar.f8271g;
                if (aVar2 == null || eVar.d == null) {
                    return;
                }
                MiLiveMasterModule miLiveMasterModule = MiLiveMasterModule.this;
                Log.d(miLiveMasterModule.TAG, "onRecorderError", new Object[0]);
                miLiveMasterModule.resetToIdle();
                miLiveMasterModule.listenPhoneState(false);
                return;
            case 7:
                FragmentLiveMasterReview fragmentLiveMasterReview = (FragmentLiveMasterReview) this.b;
                fragmentLiveMasterReview.f19279c.setBackgroundColor(0);
                fragmentLiveMasterReview.b.setVisibility(8);
                fragmentLiveMasterReview.b.removeCallbacks(fragmentLiveMasterReview.f19276a);
                fragmentLiveMasterReview.f19278b0.setAlpha(1.0f);
                MusicItem musicItem = Qc.w.f8083c;
                if (musicItem != null) {
                    Bg.l.u(Schedulers.io(), new RunnableC0648x2(musicItem.getCutMusicPath(), 10));
                }
                Qc.w.d = true;
                Qc.w.f8083c = null;
                MusicItem musicItemA = Qc.w.a();
                if (musicItemA != null) {
                    String name = musicItemA.getName();
                    int iA = Oc.a.a(musicItemA.getCodeName());
                    if (iA != 0) {
                        name = fragmentLiveMasterReview.getResources().getString(iA);
                    }
                    com.android.camera.data.data.s.e(musicItemA.getDuration(), musicItemA.getMusicPath(), name);
                    return;
                }
                return;
            case 8:
                FragmentMimojiFullScreen.Ac((FragmentMimojiFullScreen) this.b);
                return;
            case 9:
                ((FragmentDollyZoomProcess) this.b).f14071h0 = false;
                return;
            case 10:
                QueryInterceptorDatabase.beginTransaction$lambda$0((QueryInterceptorDatabase) this.b);
                return;
            case 11:
                FragmentFilmDreamProcess.wc((FragmentFilmDreamProcess) this.b);
                return;
            case 12:
                FragmentTimeBackflowProcess fragmentTimeBackflowProcess = (FragmentTimeBackflowProcess) this.b;
                fragmentTimeBackflowProcess.getClass();
                FragmentTimeBackflowProcess.sf("value_film_timebackflow_exit_confirm_timebackflow");
                Completable.create(new C0580j3(fragmentTimeBackflowProcess, 4)).subscribeOn(CameraSchedulers.sCameraWorkScheduler).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new c2.i(fragmentTimeBackflowProcess, 0));
                return;
            case 13:
                ((ProRecModule) this.b).lambda$setOrientationParameter$14();
                return;
            case 14:
                Log.d(((BaseFragmentV2) FragmentWideSelfie.this).TAG, "onDrawFrame first frame", new Object[0]);
                return;
            case 15:
                ((CloneModule) this.b).lambda$setOrientationParameter$13();
                return;
            case 16:
                ((StreamTextureView) this.b).lambda$new$1();
                return;
            case 17:
                ((MaterialBackOrchestrator) this.b).startListeningForBackCallbacksWithPriorityOverlay();
                return;
            case 18:
                ((ImageReceiverExecutor) this.b).lambda$startReprocessLoop$1();
                return;
            case 19:
                IDMBase$mConnection$1.m44onServiceDisconnected$lambda4((IDMBase) this.b);
                return;
            case 20:
                ((DualVideoModuleBase) this.b).lambda$onInactive$52();
                return;
            case 21:
                ((FragmentVVProcess) this.b).f18940t0 = false;
                return;
            case 22:
                ((VlogProModule) this.b).lambda$notifyFirstFrameArrived$10();
                return;
            case 23:
                gd.g gVar = (gd.g) this.b;
                if (!Tc.t.a(gVar.f22262w) || (effectMediaPlayer = gVar.f22251k) == null) {
                    gVar.h();
                    return;
                } else {
                    effectMediaPlayer.ResumePreView();
                    gVar.k(false);
                    return;
                }
            case 24:
                ((l4.D) this.b).a(MIVICaptureManager.SMALL_REASON_APP_PROCESS_KILLED, false, false);
                return;
            case 25:
                C2949a c2949a = (C2949a) this.b;
                Log.d(C2949a.f24022k, "handleTime task", new Object[0]);
                c2949a.f24026g.post(new gd.i(c2949a, 3));
                return;
            case 26:
                ((ViewTarget) this.b).lambda$clean$0();
                return;
            case 27:
                c.i iVar = (c.i) this.b;
                synchronized (qb.c.this.f27684l) {
                    try {
                        for (qb.b bVar : qb.c.this.f27684l) {
                            if (bVar != null) {
                                bVar.onServiceUnbind();
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            default:
                ((DescriptionDialogFragment) this.b).d.n(0, false);
                return;
        }
    }
}
