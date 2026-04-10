package A;

import Me.C0951s;
import P5.AbstractC0985a0;
import Te.a;
import V3.InterfaceC1064d;
import V3.InterfaceC1072h;
import V3.InterfaceC1088p;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ListView;
import androidx.appcompat.widget.Toolbar;
import androidx.room.QueryInterceptorDatabase;
import androidx.work.CoroutineWorker;
import com.android.camera.Camera;
import com.android.camera.fragment.FragmentPanorama;
import com.android.camera.fragment.film.FragmentFilmDreamProcess;
import com.android.camera.fragment.film.FragmentTimeBackflowProcess;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.BaseModule;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.CloneModule;
import com.android.camera.module.DollyZoomModule;
import com.android.camera.module.FilmDreamModule;
import com.android.camera.module.SuperMoonModule;
import com.android.camera.module.VideoBase;
import com.android.camera.module.VideoModule;
import com.android.camera.module.video.FilmTimeBackflowModule;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.StreamTextureView;
import com.google.android.exoplayer2.ui.StyledPlayerControlView;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.mivi.AidlBGServiceClient;
import com.xiaomi.camera.mivi.qcom.ImageReceiverExecutor;
import com.xiaomi.camera.mivi.util.LogPrefixUtil;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTimeline;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;
import com.xiaomi.mimoji.common.fragment.other.FragmentMimojiFullScreen;
import com.xiaomi.mimoji.common.module.MimojiModule;
import com.xiaomi.renderengine.log.LogRE;
import ed.C2268b;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20a;
    public final /* synthetic */ Object b;

    public /* synthetic */ D1(Object obj, int i10) {
        this.f20a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.work.CoroutineWorker.a(androidx.work.CoroutineWorker):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.FragmentPanorama.Gd(com.android.camera.fragment.FragmentPanorama):java.lang.String */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.ui.StyledPlayerControlView.a(com.google.android.exoplayer2.ui.StyledPlayerControlView):void */
    @Override // java.lang.Runnable
    public final void run() {
        int height;
        switch (this.f20a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                Camera camera = (Camera) this.b;
                camera.getClass();
                com.android.camera.data.data.o.t0(false);
                com.android.camera.data.data.o.u0(false);
                camera.Yj(false);
                break;
            case 1:
                A3.Y0 y02 = A3.Y0.this;
                y02.f622c = false;
                com.android.camera.module.J j10 = y02.f624g.Si().f18266i;
                if (j10.getModuleIndex() == 217) {
                    ((FilmTimeBackflowModule) j10).stopVideoRecording(false);
                }
                break;
            case 2:
                C0951s c0951s = ((Be.k) this.b).f1129G;
                c0951s.getClass();
                LogRE.d("PreviewRenderer", "setFrameCountThreshold:0");
                c0951s.f5545l = 0;
                break;
            case 3:
                HashMap<String, Long> map = L3.j.f4727a;
                Context context = Global.getContext();
                if (context != null && L3.l.k()) {
                    String str = (String) this.b;
                    if (!TextUtils.isEmpty(str)) {
                        Intent intent = new Intent("com.miui.daemon.camera.app.error");
                        intent.setPackage("com.miui.daemon");
                        intent.putExtra("title", str + "\n");
                        intent.putExtra("packageName", context.getPackageName());
                        context.sendBroadcast(intent);
                    }
                    break;
                }
                break;
            case 4:
                Oc.c cVar = (Oc.c) this.b;
                cVar.getClass();
                XmsTimeline xmsTimeline = a.C0103a.f8632a.e;
                if (xmsTimeline != null && xmsTimeline.getStatus() != 0) {
                    Log.d(cVar.f6199a, "stopPlayer: ", new Object[0]);
                    XmsContext.getInstance().stop(xmsTimeline);
                    cVar.b.updateState(12);
                }
                cVar.f6214s = false;
                break;
            case 5:
                AbstractC0985a0 abstractC0985a0 = AbstractC0985a0.this;
                Log.i(abstractC0985a0.f7441a, LogPrefixUtil.getPrefix("CAPTURE", 0, abstractC0985a0.f6979N) + "buttonStatus cancel,ignore this image", new Object[0]);
                abstractC0985a0.w(AbstractC0985a0.f6966X);
                break;
            case 6:
                FragmentMimojiBottomList.this.f19385i.notifyDataSetChanged();
                break;
            case 7:
                ((FragmentMimojiFullScreen) this.b).Gd();
                C2268b.c().a(1, 0);
                InterfaceC1088p.impl().ifPresent(new g5.c(3));
                break;
            case 8:
                ((Zc.d) this.b).getClass();
                InterfaceC1072h interfaceC1072hA = InterfaceC1072h.a();
                if (interfaceC1072hA != null) {
                    interfaceC1072hA.Ua();
                }
                V3.B bA = V3.B.a();
                if (bA != null) {
                    bA.x5(0);
                }
                V3.X xA = V3.X.a();
                if (xA != null) {
                    xA.Ea(false);
                }
                InterfaceC1064d.a().d();
                V3.A0 a0A = V3.A0.a();
                if (a0A != null) {
                    a0A.s0(false);
                }
                V3.D0 d0A = V3.D0.a();
                if (d0A != null) {
                    d0A.lc();
                }
                V3.c1.impl().ifPresent(new C0622s1(28));
                break;
            case 9:
                ((Toolbar) this.b).collapseActionView();
                break;
            case 10:
                QueryInterceptorDatabase.setTransactionSuccessful$lambda$5((QueryInterceptorDatabase) this.b);
                break;
            case 11:
                CoroutineWorker._init_$lambda$0((CoroutineWorker) this.b);
                break;
            case 12:
                miuix.internal.widget.a aVar = (miuix.internal.widget.a) this.b;
                int lastVisiblePosition = (aVar.f25745j.getLastVisiblePosition() - aVar.f25745j.getFirstVisiblePosition()) + 1;
                ListView listView = aVar.f25745j;
                if (listView == null || lastVisiblePosition <= 0) {
                    height = 0;
                } else {
                    height = 0;
                    for (int i10 = 0; i10 < Math.min(listView.getChildCount(), lastVisiblePosition); i10++) {
                        View childAt = listView.getChildAt(i10);
                        if (childAt != null) {
                            height += childAt.getHeight();
                        }
                    }
                }
                aVar.f25731O.setSpringBackEnable(true ^ (height == aVar.f25745j.getHeight()));
                break;
            case 13:
                ((FragmentFilmDreamProcess) this.b).f14193h0 = false;
                break;
            case 14:
                LogU.i(((FragmentTimeBackflowProcess) this.b).TAG, "showExitConfirm onClick negative");
                break;
            case 15:
                FragmentPanorama fragmentPanorama = FragmentPanorama.this;
                Log.d(((BaseFragmentV2) fragmentPanorama).TAG, "onDrawFrame first frame", new Object[0]);
                fragmentPanorama.f13427o.setVisibility(0);
                fragmentPanorama.f13424l.setVisibility(0);
                break;
            case 16:
                ((View) this.b).sendAccessibilityEvent(128);
                break;
            case 17:
                ((BaseModule) this.b).onThermalConstrained();
                break;
            case 18:
                ((Camera2Module) this.b).lambda$onShutter$28();
                break;
            case 19:
                ((CloneModule) this.b).lambda$notifyFirstFrameArrived$14();
                break;
            case 20:
                DollyZoomModule.lambda$onNewUriArrived$6((Uri) this.b);
                break;
            case 21:
                ((FilmDreamModule) this.b).lambda$setOrientationParameter$5();
                break;
            case 22:
                ((SuperMoonModule) this.b).tryRemoveCountDownMessage();
                break;
            case 23:
                ((VideoBase) this.b).lambda$setOrientationParameter$23();
                break;
            case 24:
                ((VideoModule) this.b).lambda$directRecordingWhenModeChanged$12();
                break;
            case 25:
                ((StreamTextureView) this.b).onStreamingInterrupted();
                break;
            case 26:
                ((StyledPlayerControlView) this.b).updateProgress();
                break;
            case 27:
                ((AidlBGServiceClient) this.b).lambda$new$1();
                break;
            case 28:
                ((ImageReceiverExecutor) this.b).lambda$release$2();
                break;
            default:
                ((MimojiModule) this.b).lambda$stopScreenLight$13();
                break;
        }
    }
}
