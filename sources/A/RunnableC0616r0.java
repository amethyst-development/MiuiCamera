package A;

import L0.C0910b;
import P5.C0995f0;
import Te.a;
import android.media.MediaPlayer;
import android.os.HandlerThread;
import android.os.Trace;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import android.widget.EditText;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.ContentLoadingProgressBar;
import androidx.fragment.app.FragmentActivity;
import androidx.room.QueryInterceptorDatabase;
import androidx.view.ViewModelProvider;
import com.android.camera.BatteryDetector;
import com.android.camera.CameraAppImpl;
import com.android.camera.R;
import com.android.camera.features.mode.cinematic.CinematicModule;
import com.android.camera.fragment.FragmentBottomIntentDone;
import com.android.camera.fragment.beauty.MakeupSingleCheckAdapter;
import com.android.camera.fragment.dialog.AutoHibernationFragmentV2;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.typeface.ControlFocusInsetsAnimationCallback;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.video.x;
import com.android.camera.ui.TextureVideoView;
import com.android.camera2.compat.theme.custom.mm.top.editor.FragmentTopEditor;
import com.google.android.material.internal.ViewUtils;
import com.xiaomi.camera.base.viewmodels.CameraMainViewModel;
import com.xiaomi.microfilm.vlog.mode.LiveModuleSubVV;
import com.xiaomi.microfilm.vlog.vv.FragmentVVProcess;
import com.xiaomi.milab.videosdk.XmsAudioFilter;
import com.xiaomi.milab.videosdk.XmsAudioTrack;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTimeline;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;
import com.xiaomi.renderengine.log.LogRE;
import lf.InterfaceC2906a;
import miuix.internal.widget.AlertActionSheet;
import o5.C3090f;
import o5.C3093i;
import s0.C3294f;
import s3.C3305a;
import s3.InterfaceC3306b;

/* JADX INFO: renamed from: A.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0616r0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f373a;
    public final /* synthetic */ Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ RunnableC0616r0(TextureVideoView textureVideoView, MediaPlayer mediaPlayer) {
        this.f373a = 23;
        this.b = textureVideoView;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.core.view.ViewKt.a(lf.a):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.editor.FragmentTopEditor.ie(com.android.camera2.compat.theme.custom.mm.top.editor.FragmentTopEditor):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.material.datepicker.DateSelector.a(android.widget.EditText):void */
    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC3306b appStateMgr;
        switch (this.f373a) {
            case 0:
                BatteryDetector batteryDetector = (BatteryDetector) this.b;
                if (batteryDetector.e) {
                    batteryDetector.b.unregisterReceiver(batteryDetector.f12067c);
                    batteryDetector.e = false;
                }
                break;
            case 1:
                int i10 = CameraAppImpl.f12143f;
                CameraAppImpl cameraAppImpl = (CameraAppImpl) this.b;
                cameraAppImpl.getClass();
                try {
                    cameraAppImpl.b();
                } catch (Exception e) {
                    Log.e("CameraAppImpl", S.h(e, new StringBuilder("initWmManager: error ")), new Object[0]);
                    return;
                }
                break;
            case 2:
                ((A3.G2) this.b).a1();
                break;
            case 3:
                Be.k kVar = (Be.k) this.b;
                kVar.getClass();
                Trace.beginSection("RenderEngine::onSurfaceCreated");
                LogRE.d("PreviewRenderEngine", "onSurfaceCreated start on gl thread");
                kVar.g();
                C3093i c3093i = kVar.f1156r;
                if (c3093i != null) {
                    C3090f c3090f = (C3090f) c3093i.f27145c;
                    if (c3090f.q() != null) {
                        c3090f.q().Td(4);
                    }
                    Log.d("StateListenerV2", "onSurfaceCreated", new Object[0]);
                }
                LogRE.d("PreviewRenderEngine", "onSurfaceCreated end on gl thread");
                Trace.endSection();
                break;
            case 4:
                Hc.d dVar = (Hc.d) this.b;
                dVar.getClass();
                XmsTimeline xmsTimeline = a.C0103a.f8632a.e;
                if (xmsTimeline != null) {
                    XmsContext.getInstance().stop(xmsTimeline);
                    dVar.f3459s = false;
                }
                dVar.p(1);
                break;
            case 5:
                C0910b c0910b = (C0910b) this.b;
                Surface surface = c0910b.d;
                if (surface != null) {
                    surface.release();
                    c0910b.d = null;
                }
                c0910b.f4563c.release();
                c0910b.f4563c = null;
                break;
            case 6:
                M3.b bVar = (M3.b) this.b;
                bVar.c();
                bVar.b = false;
                break;
            case 7:
                Oc.c cVar = (Oc.c) this.b;
                cVar.getClass();
                XmsTimeline xmsTimeline2 = a.C0103a.f8632a.e;
                xmsTimeline2.stop();
                xmsTimeline2.removeAudioTrack(cVar.f6212q);
                if (!TextUtils.isEmpty(cVar.f6205j)) {
                    XmsAudioTrack xmsAudioTrackAppendAudioTrack = xmsTimeline2.appendAudioTrack();
                    cVar.f6212q = xmsAudioTrackAppendAudioTrack;
                    XmsAudioFilter xmsAudioFilterAppendEffect = xmsAudioTrackAppendAudioTrack.appendAudioClip(cVar.f6205j, 0L, Math.min(cVar.f6206k, xmsTimeline2.getDuration())).appendEffect("audio.volume", "");
                    if (cVar.f6217v) {
                        xmsAudioFilterAppendEffect.setDoubleParam("volume.percent", 0.0d);
                    } else {
                        xmsAudioFilterAppendEffect.setDoubleParam("volume.percent", 1.0d);
                    }
                    xmsTimeline2.mixAudioTrack(cVar.f6213r.getTrackIndex(), cVar.f6212q.getTrackIndex());
                }
                XmsContext.getInstance().seekTimeline(xmsTimeline2, 0L, 0);
                xmsTimeline2.reconnect();
                break;
            case 8:
                ((C0995f0) this.b).f7051a.K();
                break;
            case 9:
                FragmentMimojiBottomList.Yf((FragmentMimojiBottomList) this.b);
                break;
            case 10:
                AutoHibernationFragmentV2 autoHibernationFragmentV2 = (AutoHibernationFragmentV2) this.b;
                if (!autoHibernationFragmentV2.isAdded()) {
                    Log.v("AutoHibernationFragmentV2", "onCreateView: is not added");
                } else {
                    FragmentActivity fragmentActivityRequireActivity = autoHibernationFragmentV2.requireActivity();
                    kotlin.jvm.internal.l.e(fragmentActivityRequireActivity, "requireActivity(...)");
                    Xb.G.a();
                    com.android.camera.module.J j10 = ((CameraMainViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(CameraMainViewModel.class)).f18266i;
                    autoHibernationFragmentV2.Db((j10 == null || (appStateMgr = j10.getAppStateMgr()) == null) ? 0 : ((C3305a) appStateMgr).f28147c, C3294f.f(autoHibernationFragmentV2.getActivity()), false, false);
                }
                break;
            case 11:
                View view = ((ControlFocusInsetsAnimationCallback) this.b).f15348a;
                WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(view);
                if (rootWindowInsets != null && rootWindowInsets.isVisible(WindowInsetsCompat.Type.ime()) && view.getRootView().findFocus() == null) {
                    view.requestFocus();
                    break;
                }
                break;
            case 12:
                ((InterfaceC2906a) this.b).invoke();
                break;
            case 13:
                ((ContentLoadingProgressBar) this.b).hideOnUiThread();
                break;
            case 14:
                QueryInterceptorDatabase.beginTransactionWithListener$lambda$2((QueryInterceptorDatabase) this.b);
                break;
            case 15:
                int i11 = AlertActionSheet.f25688n;
                AlertActionSheet alertActionSheet = (AlertActionSheet) this.b;
                alertActionSheet.e.b(alertActionSheet.d);
                break;
            case 16:
                ((CinematicModule) this.b).lambda$setOrientationParameter$8();
                break;
            case 17:
                FragmentBottomIntentDone.wc((FragmentBottomIntentDone) this.b);
                break;
            case 18:
                ((MakeupSingleCheckAdapter.SingleCheckViewHolder) this.b).lambda$setDataToView$0();
                break;
            case 19:
                ((BaseModule) this.b).lambda$exitAutoHibernation$25();
                break;
            case 20:
                ((Camera2Module) this.b).startPreview();
                break;
            case 21:
                ((com.android.camera.module.K) this.b).U7();
                break;
            case 22:
                ((x.a) this.b).showConfirmMessage(R.string.fds, R.string.fdr);
                break;
            case 23:
                TextureVideoView.d dVar2 = ((TextureVideoView) this.b).f16649k;
                if (dVar2 != null) {
                    dVar2.onPrepared();
                }
                break;
            case 24:
                ((com.android.camera.ui.B0) this.b).f15946n.sendAccessibilityEvent(32768);
                break;
            case 25:
                FragmentTopEditor.initConfirmBar$lambda$19$lambda$18((FragmentTopEditor) this.b);
                break;
            case 26:
                ((HandlerThread) this.b).quit();
                break;
            case 27:
                ViewUtils.requestFocusAndShowKeyboard((EditText) this.b, false);
                break;
            case 28:
                ((LiveModuleSubVV) this.b).lambda$notifyFirstFrameArrived$14();
                break;
            default:
                ((FragmentVVProcess) this.b).f18940t0 = false;
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ RunnableC0616r0(Object obj, int i10) {
        this.f373a = i10;
        this.b = obj;
    }
}
