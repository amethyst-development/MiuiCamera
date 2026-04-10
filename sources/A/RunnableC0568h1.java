package A;

import P5.AbstractC0984a;
import Te.a;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.fragment.app.strictmode.Violation;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.fragment.bottom.FragmentBottomPopupTips;
import com.android.camera.log.Log;
import com.android.camera.ui.FaceView;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import com.faceunity.core.faceunity.FURenderKit;
import com.faceunity.core.support.FUSDKController;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.milab.videosdk.XmsTimeline;
import com.xiaomi.renderengine.log.LogRE;
import d5.C2198b;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import md.C2975a;
import o5.C3085a;
import o5.C3090f;
import o5.C3093i;
import s0.C3294f;
import s3.InterfaceC3314j;
import tc.C3380c;
import w7.C3594c;

/* JADX INFO: renamed from: A.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0568h1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f311a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f312c;

    public /* synthetic */ RunnableC0568h1(int i10, Object obj, Object obj2) {
        this.f311a = i10;
        this.b = obj;
        this.f312c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3093i c3093i;
        S2 s22;
        int i10;
        int i11;
        int i12;
        int i13 = 0;
        switch (this.f311a) {
            case 0:
                String str = ((Camera) this.b).f12097W0;
                Log.d(str, "resumePreview: E", new Object[0]);
                AbstractC0984a abstractC0984aR = ((InterfaceC3314j) this.f312c).r();
                if (abstractC0984aR != null) {
                    abstractC0984aR.q0();
                    Log.d(str, "resumePreview: X " + abstractC0984aR.f6950a, new Object[0]);
                }
                break;
            case 1:
                Be.k kVar = (Be.k) this.b;
                C3085a c3085a = (C3085a) this.f312c;
                long j10 = kVar.f1132J.get();
                if (j10 == 0 && kVar.f1135N == De.a.b) {
                    kVar.f1135N = De.a.f1929a;
                    LogRE.d("PreviewRenderEngine", "requestExtRender reset animation to none");
                }
                if (!kVar.L) {
                    WeakReference weakReference = (WeakReference) c3085a.f27113a;
                    if (j10 >= ((weakReference.get() == null || (s22 = ((com.android.camera.ui.e0) weakReference.get()).B().f83y) == null) ? 0 : s22.skipFrameDrawnNum()) && (c3093i = kVar.f1156r) != null) {
                        com.android.camera.ui.d0 d0VarQ = ((C3090f) c3093i.f27145c).q();
                        if (d0VarQ != null) {
                            d0VarQ.n();
                        }
                        Log.d("StateListenerV2", "onFrameDrawn", new Object[0]);
                        kVar.L = true;
                    }
                }
                kVar.i();
                kVar.j();
                if (j10 == 0) {
                    kVar.h(kVar.f1156r);
                }
                break;
            case 2:
                Activity activity = (Activity) this.f312c;
                Context applicationContext = activity.getApplicationContext();
                Object systemService = Global.getApplication().getSystemService(ConnectivityManager.class);
                kotlin.jvm.internal.l.e(systemService, "getSystemService(...)");
                ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                if (!(networkCapabilities != null ? networkCapabilities.hasCapability(12) : false)) {
                    Log.d("downloadWatermarkDialog", "check networkError", new Object[0]);
                    b4.c(applicationContext, J9.b.download_watermark_title, false);
                } else {
                    String string = applicationContext.getResources().getString(J9.b.download_watermark_title);
                    Resources resources = applicationContext.getResources();
                    Object systemService2 = Global.getApplication().getSystemService(ConnectivityManager.class);
                    kotlin.jvm.internal.l.e(systemService2, "getSystemService(...)");
                    ConnectivityManager connectivityManager2 = (ConnectivityManager) systemService2;
                    NetworkCapabilities networkCapabilities2 = connectivityManager2.getNetworkCapabilities(connectivityManager2.getActiveNetwork());
                    String str2 = (String) this.b;
                    if (networkCapabilities2 != null && networkCapabilities2.hasCapability(12) && networkCapabilities2.hasTransport(1)) {
                        Log.d("downloadWatermarkDialog", "check connected", new Object[0]);
                        boolean z4 = C3594c.f29867m;
                        String string2 = resources.getString(z4 ? J9.b.download_watermark_check_on_wifi : J9.b.download_watermark_check_on_wifi_cn, str2);
                        if (Z.a.f().g("pref_camera_download_hint_check_on_wifi_shown_key", true) && !z4) {
                            L9.q.f4847a = Xb.p.c(activity, string, string2, applicationContext.getString(J9.b.download_confirm), new L9.o(applicationContext, i13), null, null, applicationContext.getString(J9.b.snap_cancel), new RunnableC0553e1(4), applicationContext.getString(z4 ? J9.b.download_hint_check_on_wifi_remind : J9.b.download_hint_check_on_wifi_remind_cn), Z.a.f().g("pref_camera_download_hint_check_on_wifi_checked_key", true), new RunnableC0541c(3));
                        } else {
                            L9.i.e(applicationContext, 0);
                        }
                    } else {
                        L9.q.f4847a = Xb.p.b(activity, string, resources.getString(J9.b.download_watermark_hint_cn, str2), applicationContext.getString(J9.b.download_confirm), new RunnableC0650y(applicationContext, 8), null, null, applicationContext.getString(J9.b.snap_cancel), null);
                    }
                }
                break;
            case 3:
                Oc.h hVar = (Oc.h) this.b;
                hVar.i(2);
                hVar.m();
                XmsTimeline xmsTimeline = a.C0103a.f8632a.d;
                if (xmsTimeline != null) {
                    int i14 = hVar.f6241h;
                    int i15 = hVar.f6239g;
                    if (C3294f.f28108n) {
                        int iF = C3294f.f((ActivityBase) this.f312c);
                        i11 = hVar.f6239g;
                        i10 = iF;
                        i12 = hVar.f6241h;
                    } else {
                        i10 = 0;
                        i11 = i14;
                        i12 = i15;
                    }
                    xmsTimeline.startRecordPreview(hVar.f6231a0, i11, i12, hVar.f6243i, hVar.f6239g * hVar.f6241h * 10, 1, hVar.f6226V, hVar.f6227W, hVar.f6228Y, i10, TextUtils.isEmpty(hVar.f6246l) ? 1 : 2, 1, hVar.f6248n, 1);
                    Bg.l.u(CameraSchedulers.sMainThreadScheduler, new Z(hVar, 7));
                }
                break;
            case 4:
                if (((FragmentBottomPopupTips) this.b).isAdded()) {
                    ((ImageView) this.f312c).sendAccessibilityEvent(128);
                }
                break;
            case 5:
                float[] fArr = FaceView.f16133i0;
                final FaceView faceView = (FaceView) this.b;
                faceView.getClass();
                int iWidth = ((C2198b) this.f312c).f20666a.width();
                final i5.l lVar = faceView.f16162w;
                lVar.getClass();
                Log.v("CameraFocusEyeDrawable", "startShowAnim: ");
                AnimatorSet animatorSet = lVar.b;
                if (animatorSet != null && animatorSet.isRunning()) {
                    lVar.b.cancel();
                }
                lVar.b = new AnimatorSet();
                float f10 = iWidth;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat((50.0f + f10) / f10, 1.0f);
                valueAnimatorOfFloat.setDuration(200L);
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: i5.i
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        l lVar2 = lVar;
                        lVar2.getClass();
                        lVar2.f22627a.f22354m = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        faceView.postInvalidate();
                    }
                });
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat2.setDuration(100L).addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: i5.j
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        l lVar2 = lVar;
                        lVar2.getClass();
                        lVar2.f22627a.e((int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f));
                        faceView.postInvalidate();
                    }
                });
                valueAnimatorOfFloat2.addListener(new i5.k(lVar));
                i5.w wVar = lVar.f22627a;
                wVar.e = 0;
                wVar.e(255);
                break;
            case 6:
                ((MainTopBar) this.b).lambda$onSlowMotionVideoQualityClick$12((View) this.f312c);
                break;
            case 7:
                ((VideoRendererEventListener.EventDispatcher) this.b).lambda$disabled$8((DecoderCounters) this.f312c);
                break;
            case 8:
                FragmentStrictMode.handlePolicyViolation$lambda$1((String) this.b, (Violation) this.f312c);
                break;
            case 9:
                FUSDKController.INSTANCE.releaseEGLContext();
                if (((C2975a) this.b).b != null) {
                    FURenderKit.getInstance().release();
                }
                ((CountDownLatch) this.f312c).countDown();
                break;
            default:
                String str3 = (String) this.f312c;
                C3380c c3380c = (C3380c) this.b;
                try {
                    c3380c.b(str3);
                } catch (InterruptedException e) {
                    c3380c.a(e);
                }
                break;
        }
    }
}
