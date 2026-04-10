package com.android.camera.module;

import A.C0534a2;
import A.C0624s3;
import A.C0629t3;
import A.C0644w3;
import A.C0655z;
import A.D1;
import A.DialogInterfaceOnDismissListenerC0601o;
import A.N2;
import A.RunnableC0567h0;
import A.T0;
import A.W3;
import A3.B2;
import A3.C0680f;
import A3.H0;
import C3.C0795x;
import Ge.a;
import Hb.a;
import Ib.i;
import L0.C0917i;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import P5.RunnableC1011n0;
import S3.g;
import V3.I0;
import V3.InterfaceC1064d;
import V3.InterfaceC1069f0;
import V3.InterfaceC1070g;
import V3.InterfaceC1072h;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1107z;
import V3.O0;
import V3.c1;
import Xb.C1113c;
import Xb.C1115e;
import Xb.C1116f;
import Xb.C1119i;
import android.content.ActivityNotFoundException;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.hardware.SensorEvent;
import android.hardware.camera2.CameraCaptureSession;
import android.media.AudioSystem;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Size;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import b0.C1292d;
import b0.D0;
import b1.InterfaceC1337a;
import c5.C1426a;
import com.android.camera.BatteryDetector;
import com.android.camera.R;
import com.android.camera.SensorStateManager;
import com.android.camera.ThermalDetector;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.guide.DualScreenManager;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.jcodec.MHdrBox;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.loader.base.StartControl;
import com.android.camera.module.loader.camera2.FocusTask;
import com.android.camera.saliencychecker.SaliencyChecker;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import f0.C2302d;
import g1.C2621b;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import j3.C2791b;
import j4.C2792a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import miuix.appcompat.app.AlertDialog;
import p4.C3134a;
import s0.C3290b;
import s0.C3294f;
import s3.C3305a;
import s3.InterfaceC3306b;
import s3.InterfaceC3314j;
import w7.C3593b;
import w7.C3594c;
import x3.C3619e;

/* JADX INFO: loaded from: classes2.dex */
public abstract class VideoBase extends BaseModule implements AbstractC0984a.f, InterfaceC1088p, I0 {
    public static final int DEFAULT_VIDEO_DURATION = 0;
    public static final String VIDEO_MODE_FILM_EXPOSUREDELAY = "film_exposuredelay";
    public boolean m3ALocked;
    private C1119i mCameraTimer;
    protected CameraCaptureSession mCurrentSession;
    protected Uri mIntentVideoUri;
    private boolean mIsSessionReady;
    protected AlertDialog mOnLowBatteryRecordDialog;
    protected long mOnResumeTime;
    protected boolean mOnlyAfLocked;
    protected boolean mPrepareRecording;
    protected boolean mPreviewing;
    protected boolean mRecordFlag;
    protected boolean mSavePowerMode;
    protected long mTouchFocusStartingTime;
    protected volatile boolean mUltraWideAELocked;
    protected int mVideoFocusMode;
    protected boolean mWaitingShutterSoundFinish;
    protected final String TAG = getTag();
    public com.android.camera.module.video.u mRecordRuntimeInfo = new com.android.camera.module.video.u();
    public com.android.camera.module.video.B mUserRecordSetting = new com.android.camera.module.video.B();
    protected int snapShotCnt = 0;
    private int mTripodState = 0;
    private int mLastScreenBrightness = -1;
    protected C0629t3.a mutexCallBack = new a();
    protected SensorStateManager.p mSensorStateListener = new d();

    public class a implements C0629t3.a {
        public a() {
        }

        @Override // A.C0629t3.a
        @JacocoForceIgnore
        public final void a(int i10) {
            VideoBase.this.restorePreferences();
        }

        @Override // A.C0629t3.a
        @JacocoForceIgnore
        public final void b(int i10) {
            VideoBase.this.onSharedPreferenceChanged();
        }
    }

    public class b implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            boolean z4 = BatteryDetector.f12065j;
            BatteryDetector.a.f12072a.c();
        }
    }

    public class c implements Observer<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f15611a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public c(String str) {
            this.f15611a = str;
        }

        @Override // io.reactivex.Observer
        @JacocoForceIgnore
        public final void onComplete() {
            VideoBase videoBase = VideoBase.this;
            videoBase.stopVideoRecording(false);
            videoBase.dismissLowBatteryDialog();
        }

        @Override // io.reactivex.Observer
        @JacocoForceIgnore
        public final void onError(Throwable th2) {
            Log.e(VideoBase.this.TAG, "onNext() called with: throwable = [" + th2 + "]", new Object[0]);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // io.reactivex.Observer
        public final void onNext(Long l8) {
            VideoBase.this.updateLowBatteryDialog(this.f15611a, l8.longValue());
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
        }
    }

    public class d implements SensorStateManager.p {
        public d() {
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void a(double d) {
            if (!InterfaceC1087o0.impl().isPresent() || InterfaceC1087o0.impl().get().If(true)) {
                return;
            }
            VideoBase videoBase = VideoBase.this;
            if (videoBase.mModuleStateMgr.isPaused() || !Jg.i.t(System.currentTimeMillis(), videoBase.mTouchFocusStartingTime, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) || videoBase.is3ALocked() || videoBase.mOnlyAfLocked) {
                return;
            }
            videoBase.resetFocusState(d);
        }

        @Override // com.android.camera.SensorStateManager.p
        public final boolean c() {
            VideoBase videoBase = VideoBase.this;
            return videoBase.mModuleStateMgr.w() && videoBase.mPreviewing;
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void d(float f10, boolean z4) {
            VideoBase videoBase = VideoBase.this;
            Log.d(videoBase.TAG, A.S.e(f10, "onDeviceOrientationChanged: "), new Object[0]);
            if (z4) {
                f10 = ((C3305a) videoBase.mAppStateMgr).f28147c;
            }
            ((C3305a) videoBase.mAppStateMgr).d = f10;
            if (videoBase.mModuleStateMgr.g()) {
                EffectController.q().K(videoBase.getShootRotation(((C3305a) videoBase.mAppStateMgr).d));
            }
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void e(float f10, float f11) {
            if (VideoBase.this.mModuleStateMgr.isPaused() || !com.android.camera.data.data.o.K()) {
                return;
            }
            EffectController.q().Q(f10, f11);
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void f(int i10) {
            if (C3290b.S()) {
                boolean z4 = i10 == -1;
                VideoBase videoBase = VideoBase.this;
                if (z4 && !Z.a.f().g("accelerometer_state_error", false)) {
                    Log.w(videoBase.TAG, "Acc Sensor Data Error", new Object[0]);
                    L3.l.g().a(L3.a.f4662S0, 2000L, new String[0]);
                }
                Z.a.f().m("accelerometer_state_error", z4);
                videoBase.mCallback.zh().q(false);
            }
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void onSensorChanged(SensorEvent sensorEvent) {
        }
    }

    public interface e {
        void a(List<C2791b.a> list);
    }

    public static class f extends C3.G {
        @Override // C3.G, P5.AbstractC0984a.e
        public final void a(P5.J[] jArr, C3619e c3619e, Rect rect) {
            super.a(jArr, c3619e, rect);
            VideoBase videoBase = (VideoBase) c().orElse(null);
            if (videoBase == null) {
                return;
            }
            InterfaceC1087o0.impl().ifPresent(new C0655z(videoBase, 20));
        }
    }

    @JacocoForceIgnore
    private void deleteCurrentVideo(String str) {
        if (str != null) {
            com.android.camera.module.video.D.d(str);
            this.mUserRecordSetting.f15714r = null;
            Uri uri = this.mIntentVideoUri;
            if (uri != null) {
                Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new F1.i(uri, 1));
                this.mIntentVideoUri = null;
            }
        }
        this.mCallback.U7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissLowBatteryDialog() {
        AlertDialog alertDialog = this.mOnLowBatteryRecordDialog;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.mOnLowBatteryRecordDialog.dismiss();
    }

    private Bitmap getReviewBitmap() {
        Bitmap bitmapF;
        if (this.mIntentVideoUri != null) {
            bitmapF = W3.f(null, null, null, Global.getApplication(), this.mIntentVideoUri, this.mModuleStateMgr.h().width(), this.mModuleStateMgr.h().height());
        } else {
            String str = this.mUserRecordSetting.f15714r;
            bitmapF = str != null ? W3.f(null, str, null, null, null, this.mModuleStateMgr.h().width(), this.mModuleStateMgr.h().height()) : null;
        }
        return bitmapF != null ? C1115e.h(-this.mRecordRuntimeInfo.f15805l, bitmapF) : bitmapF;
    }

    @JacocoForceIgnore
    private void hideAlert() {
        if (this.mCameraManager.r().Z()) {
            resumePreview();
        } else {
            startPreview();
        }
        enableCameraControls(true);
        InterfaceC1069f0.impl().ifPresent(new C2621b(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$deleteCurrentVideo$15(Uri uri) {
        q4.d.b(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$doReturnToCaller$14(int i10, Intent intent, FragmentActivity fragmentActivity) {
        fragmentActivity.setResult(i10, intent);
        fragmentActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$enterSavePowerMode$0(FragmentActivity fragmentActivity) {
        return fragmentActivity instanceof InterfaceC1337a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: androidx.fragment.app.FragmentActivity */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void lambda$enterSavePowerMode$1(FragmentActivity fragmentActivity) {
        float f10 = fragmentActivity.getWindow().getAttributes().screenBrightness;
        Log.d(this.TAG, A.S.e(f10, "currentBrightness: "), new Object[0]);
        if (f10 == 1.0f) {
            Log.d(this.TAG, "enterSavePowerMode", new Object[0]);
            InterfaceC1337a interfaceC1337a = (InterfaceC1337a) fragmentActivity;
            if (!((C3305a) this.mAppStateMgr).e) {
                this.mLastScreenBrightness = interfaceC1337a.Q5();
                interfaceC1337a.Ac(81);
            }
            this.mSavePowerMode = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$enterSavePowerMode$2() {
        getActivityOpt().filter(new C3.B(2)).ifPresent(new O(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$exitSavePowerMode$3(FragmentActivity fragmentActivity) {
        return fragmentActivity instanceof InterfaceC1337a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.fragment.app.FragmentActivity */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InterfaceC1337a lambda$exitSavePowerMode$4(FragmentActivity fragmentActivity) {
        return (InterfaceC1337a) fragmentActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$exitSavePowerMode$5(InterfaceC1337a interfaceC1337a) {
        if (!((C3305a) this.mAppStateMgr).e) {
            interfaceC1337a.fa(this.mLastScreenBrightness);
        }
        this.mSavePowerMode = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$exitSavePowerMode$6() {
        getActivityOpt().filter(new C0917i(4)).map(new H0(12)).ifPresent(new T0(this, 12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setOrientationParameter$22() {
        this.mCameraManager.N().y(((C3305a) this.mAppStateMgr).f28147c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setOrientationParameter$23() {
        AudioSystem.setParameters("video_rotation=" + ((C3305a) this.mAppStateMgr).f28147c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showAlert$11(InterfaceC1069f0 interfaceC1069f0, Bitmap bitmap) {
        interfaceC1069f0.show();
        interfaceC1069f0.i0(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAlert$12(InterfaceC1069f0 interfaceC1069f0) {
        Bitmap reviewBitmap = getReviewBitmap();
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.post(new J0.b(6, interfaceC1069f0, reviewBitmap));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAlert$13(InterfaceC1069f0 interfaceC1069f0) {
        Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC1011n0(3, this, interfaceC1069f0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showRecordDialogOnLowBattery$16(DialogInterface dialogInterface, int i10) {
        stopVideoRecording(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showRecordDialogOnLowBattery$17(DialogInterface dialogInterface) {
        onLowBatteryDialogDismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showRecordDialogOnLowBattery$18(String str, FragmentActivity fragmentActivity) {
        AlertDialog.a aVar = new AlertDialog.a(fragmentActivity);
        aVar.H(R.string.frh);
        aVar.n(R.string.fri);
        aVar.C(str, new W2.g(this, 1));
        aVar.s(R.string.ffo, null);
        aVar.c();
        aVar.x(new DialogInterfaceOnDismissListenerC0601o(this, 3));
        AlertDialog alertDialogA = aVar.a();
        this.mOnLowBatteryRecordDialog = alertDialogA;
        alertDialogA.show();
        Button button = this.mOnLowBatteryRecordDialog.getButton(-1);
        if (button != null) {
            button.setTypeface(Typeface.DEFAULT);
            button.setFontFeatureSettings("tnum");
        }
    }

    private void notifyIntentAware() {
        String str = this.TAG;
        Locale locale = Locale.ENGLISH;
        com.android.camera.module.video.B b4 = this.mUserRecordSetting;
        Log.d(str, "notifyIntentAware quality=" + b4.f15701c + "; fps=" + b4.f15722z, new Object[0]);
        Integer numValueOf = Integer.valueOf(this.mModuleIndex);
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        com.android.camera.module.video.B b10 = this.mUserRecordSetting;
        N9.f.i(21, numValueOf, lValueOf, b10.f15701c, Integer.valueOf(b10.f15722z));
    }

    private void onLowBatteryDialogDismiss() {
        C1119i c1119i = this.mCameraTimer;
        if (c1119i != null) {
            c1119i.a();
            this.mCameraTimer = null;
        }
        this.mOnLowBatteryRecordDialog = null;
    }

    @JacocoForceIgnore
    private void resetFocusMode() {
        int focusMode = getFocusMode();
        Log.d(this.TAG, C0644w3.i("unlockAEAF: focusMode = ", focusMode), new Object[0]);
        this.mCameraManager.a0(focusMode);
        this.mUltraWideAELocked = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restorePreferences() {
        if (com.android.camera.data.data.h.i1(getModuleIndex())) {
            getZoomManager().setZoomRatio(1.0f);
        }
        onSharedPreferenceChanged();
    }

    @JacocoForceIgnore
    private void setAfModeOff(C0996g c0996g) {
        Log.d(this.TAG, "onFocusStateChanged: isUltraFocusAreaSupported = " + C0998h.w0(c0996g), new Object[0]);
        if (C0998h.w0(c0996g)) {
            return;
        }
        this.mCameraManager.N().I(0);
        this.mCameraManager.N().H(0.0f);
        this.mUltraWideAELocked = true;
    }

    @JacocoForceIgnore
    private void startPlayVideoActivity() {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(this.mIntentVideoUri, com.android.camera.module.video.D.b(this.mUserRecordSetting.f15712p));
        intent.setFlags(1);
        try {
            getActivityOpt().ifPresent(new A.H0(intent, 14));
        } catch (ActivityNotFoundException e2) {
            Log.e(this.TAG, "failed to view video " + this.mIntentVideoUri, e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateLowBatteryDialog(String str, long j10) {
        Button button;
        AlertDialog alertDialog = this.mOnLowBatteryRecordDialog;
        if (alertDialog == null || (button = alertDialog.getButton(-1)) == null) {
            return;
        }
        button.setClickable(j10 != 10);
        button.setText(String.format(str, Global.getApplication().getString(R.string.gnk, new Object[]{Long.valueOf(j10)})));
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void abandonModuleCallback() {
    }

    public void addVideoTrackParams(a.C0047a c0047a) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportFunModule", type = 0)
    public void animateHold() {
    }

    @Override // com.android.camera.module.BaseModule
    public void appendModuleExternalASD(B3.b bVar) {
        super.appendModuleExternalASD(bVar);
        bVar.a(new C3.T());
        bVar.a(new C0795x());
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void applyTags(e eVar) {
        ArrayList arrayList;
        byte[] byteArray;
        ArrayList arrayList2 = new ArrayList();
        if (com.android.camera.data.data.o.X(this.mModuleIndex)) {
            arrayList2.add(new C2791b.a("com.xiaomi.record_log", null, null));
        }
        if (com.android.camera.data.data.v.x(this.mModuleIndex)) {
            arrayList2.add(new C2791b.a("com.xiaomi.record_mimovie", null, null));
        }
        if (this.mModuleIndex == 162) {
            arrayList2.add(new C2791b.a("com.xiaomi.normal_video", null, C2791b.b(this.mUserRecordSetting.f15722z)));
        }
        int i10 = this.mModuleIndex;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if ((D.a.b() || C2792a.e()) && ((i10 == 162 || i10 == 180 || i10 == 164 || i10 == 227) && !com.android.camera.data.data.h.z0(i10))) {
            if (D.a.b()) {
                C1292d c1292d = (C1292d) Z.a.a().v(C1292d.class);
                C2302d c2302d = (C2302d) Z.a.i().v(C2302d.class);
                e0.q qVarF = Z.a.f();
                int iB = qVarF.B(qVarF.f21573r);
                boolean z7 = c1292d.f11263a != 1;
                boolean z10 = c1292d.d;
                boolean zIsSwitchOn = c2302d.isSwitchOn(iB);
                if (!z7 && !zIsSwitchOn && !z10) {
                    Log.d("ComponentUtil", "SupportAiAudioNew.isAiAudioOn = false", new Object[0]);
                } else if (C2792a.e()) {
                    C1292d c1292d2 = (C1292d) Z.a.a().v(C1292d.class);
                    if (c1292d2.f11263a != 1 || c1292d2.d) {
                        Log.d("ComponentUtil", "isAiAudioOn = true", new Object[0]);
                        arrayList2.add(new C2791b.a("com.xiaomi.ai_audio", null, null));
                    }
                }
            }
        }
        if (com.android.camera.data.data.j.f0(this.mModuleIndex) && C0998h.i1()) {
            arrayList2.add(new C2791b.a("com.xiaomi.real_8k", null, null));
        }
        ContentValues contentValues = this.mUserRecordSetting.f15710n;
        if (contentValues != null && contentValues.getAsByteArray("custom_video_cover") != null) {
            arrayList2.add(new C2791b.a("com.xiaomi.preview_video_cover", null, null));
        }
        C3134a c3134a = this.mUserRecordSetting.f15705i;
        if (c3134a != null) {
            synchronized (c3134a) {
                arrayList = new ArrayList(c3134a.f27445j.size());
                arrayList.addAll(c3134a.f27445j);
            }
            arrayList2.addAll(arrayList);
            long j10 = this.mUserRecordSetting.f15705i.f27447l;
            if (j10 > 0) {
                arrayList2.add(new C2791b.a("com.xiaomi.camera.videoDebugInfo.firstFrameTimestamp", null, ByteBuffer.allocate(8).putLong(j10).array()));
            }
            if (!this.mUserRecordSetting.f15705i.f27446k.isEmpty()) {
                String str = C2791b.b;
                C3134a c3134a2 = this.mUserRecordSetting.f15705i;
                synchronized (c3134a2) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    Iterator<byte[]> it = c3134a2.f27446k.iterator();
                    while (it.hasNext()) {
                        try {
                            byteArrayOutputStream.write(it.next());
                        } catch (IOException e2) {
                            Log.d("VideoFile", "getVideoExifInfo error : e = " + e2.getMessage(), new Object[0]);
                        }
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e4) {
                        Log.d("VideoFile", "getVideoExifInfo error : e = " + e4.getMessage(), new Object[0]);
                    }
                    c3134a2.f27446k = new LinkedList<>();
                }
                arrayList2.add(new C2791b.a(str, null, byteArray));
            }
        }
        if (C3593b.C0436b.f29857a.e.h5() && com.android.camera.data.data.h.b1()) {
            arrayList2.add(new C2791b.a("com.xiaomi.hdr10", MHdrBox.fourcc(), "dovi".getBytes(StandardCharsets.UTF_8)));
        } else if (C0998h.G3(this.mCameraManager.getCapabilities()) && com.android.camera.data.data.h.u0()) {
            arrayList2.add(new C2791b.a("com.xiaomi.hdr10", MHdrBox.fourcc(), "hlg".getBytes(StandardCharsets.UTF_8)));
        } else if (C0998h.D3(this.mCameraManager.getCapabilities()) && com.android.camera.data.data.h.v0()) {
            arrayList2.add(new C2791b.a("com.xiaomi.hdr10", MHdrBox.fourcc(), "hdr10".getBytes(StandardCharsets.UTF_8)));
        } else if (C0998h.F3(this.mCameraManager.getCapabilities()) && com.android.camera.data.data.h.t0()) {
            arrayList2.add(new C2791b.a("com.xiaomi.hdr10", MHdrBox.fourcc(), "hdr10plus".getBytes(StandardCharsets.UTF_8)));
        }
        if (com.android.camera.data.data.j.H()) {
            arrayList2.add(new C2791b.a("com.xiaomi.cclock", null, C2791b.b(this.mUserRecordSetting.f15722z)));
        }
        if (eVar != null) {
            eVar.a(arrayList2);
        }
    }

    public /* bridge */ /* synthetic */ boolean canDragOutSuspendButton() {
        return false;
    }

    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, F3.r.b
    public void cancelFocus(boolean z4) {
        if (!isDeviceAndModuleAlive() || !this.mCameraManager.i0()) {
            Log.e(this.TAG, "cancelFocus: isDeviceAndModuleAlive or frame not available", new Object[0]);
            return;
        }
        Log.v(this.TAG, "cancelFocus: " + z4);
        if (z4) {
            if (is3ALocked() || this.mOnlyAfLocked) {
                unlockAEAF();
            }
            setVideoFocusMode(3, true);
        }
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.r().d(this.mModuleIndex);
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void checkDisplayOrientation() {
        if (isCreated()) {
            super.checkDisplayOrientation();
            if (this.mCameraManager.I0() != null) {
                this.mCameraManager.I0().f0(this.mCameraManager.l());
            }
        }
    }

    public /* bridge */ /* synthetic */ boolean checkDragBurstEnable(float f10, float f11, boolean z4) {
        return false;
    }

    public void checkSceneToEnterHibernation() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.u1()) {
            if (com.android.camera.data.data.h.g0(this.mModuleIndex) && C0998h.S2(getCameraCapabilities()) && this.mTripodState == 1 && !C3290b.Y()) {
                ((C3305a) this.mAppStateMgr).e = true;
                return;
            }
            return;
        }
        if (!com.android.camera.data.data.h.f0(this.mModuleIndex) || (com.android.camera.data.data.v.w() && this.mModuleIndex == 164)) {
            if (!(Z.a.i().g("pref_cinemaster_hibernation_state", true) && com.android.camera.data.data.v.w() && this.mModuleIndex == 164) && this.mTripodState == 1) {
                if (this.mUserRecordSetting.g(getActualCameraId())) {
                    ((C3305a) this.mAppStateMgr).e = true;
                    return;
                }
                com.android.camera.module.video.B b4 = this.mUserRecordSetting;
                if (c3593b.K1(b4.b, b4.f15722z) && C0998h.S2(getCameraCapabilities())) {
                    ((C3305a) this.mAppStateMgr).e = true;
                }
            }
        }
    }

    public void checkSceneToExitHibernation() {
        if (!com.android.camera.data.data.h.f0(this.mModuleIndex) || (com.android.camera.data.data.v.w() && this.mModuleIndex == 164)) {
            if (Z.a.i().g("pref_cinemaster_hibernation_state", true) && com.android.camera.data.data.v.w() && this.mModuleIndex == 164) {
                return;
            }
            if (this.mUserRecordSetting.g(getActualCameraId())) {
                updateAutoHibernation();
                InterfaceC1070g.impl().ifPresent(new C0534a2(0));
                exitAutoHibernation();
                return;
            }
            C3593b c3593b = C3593b.C0436b.f29857a;
            com.android.camera.module.video.B b4 = this.mUserRecordSetting;
            if (c3593b.K1(b4.b, b4.f15722z) && C0998h.S2(getCameraCapabilities())) {
                updateAutoHibernation();
                InterfaceC1070g.impl().ifPresent(new C0534a2(0));
                exitAutoHibernation();
            }
        }
    }

    public /* bridge */ /* synthetic */ boolean checkSnapClickValid() {
        return true;
    }

    public void closeBeauty() {
        if (com.android.camera.data.data.j.N()) {
            return;
        }
        com.android.camera.data.data.j.n0(true);
        ((b0.N) Z.a.a().v(b0.N.class)).h(this.mModuleIndex, true);
    }

    @Override // com.android.camera.module.BaseModule
    public void closeCamera() {
        Log.v(this.TAG, "closeCamera: E");
        this.mPreviewing = false;
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.r().J0(null);
            this.mCameraManager.r().D0(null);
            this.mCameraManager.r().b = null;
            unlockAEAF();
            synchronized (this.mCameraManager.N0()) {
                this.mCameraManager.R0(null);
            }
        }
        if (this.mCameraManager.I0() != null) {
            this.mCameraManager.I0().destroy();
        }
        Log.v(this.TAG, "closeCamera: X");
    }

    public void delayTriggerShooting(long j10) {
        Handler handler = this.mHandler;
        if (handler == null || handler.hasMessages(71)) {
            return;
        }
        Log.d(this.TAG, "delayTriggerShooting: pending delay task", new Object[0]);
        this.mWaitingShutterSoundFinish = true;
        this.mHandler.sendEmptyMessageDelayed(71, j10);
    }

    public void doLaterReleaseIfNeed() {
        K k10 = this.mCallback;
        if (k10 == null || !k10.isActivityPaused()) {
            return;
        }
        Log.d(this.TAG, "doLaterRelease", new Object[0]);
        this.mCallback.a1();
        this.mCallback.sf(this, true);
    }

    public void doReturnToCaller(boolean z4) {
        int i10;
        Intent intent = new Intent();
        if (z4) {
            intent.setData(this.mIntentVideoUri);
            intent.setFlags(1);
            i10 = -1;
        } else {
            i10 = 0;
        }
        getActivityOpt().ifPresent(new b2.f(i10, intent));
    }

    @JacocoForceIgnore
    public void enterSavePowerMode() {
        this.mHandler.post(new B2(this, 18));
    }

    @JacocoForceIgnore
    public void exitSavePowerMode() {
        this.mHandler.removeMessages(52);
        if (this.mSavePowerMode) {
            Log.d(this.TAG, "exitSavePowerMode", new Object[0]);
            this.mHandler.post(new A3.F(this, 21));
        }
    }

    @Override // com.android.camera.module.BaseModule
    public AbstractC0984a.e genFaceDetectionCallback() {
        return new f(this);
    }

    @Override // com.android.camera.module.BaseModule
    public int getCameraDisplayOrientation() {
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        if (interfaceC3314j != null) {
            return interfaceC3314j.l();
        }
        Log.d(this.TAG, "mCameraManager is null", new Object[0]);
        return 0;
    }

    @Override // com.android.camera.module.BaseModule
    public int getCameraRotation() {
        InterfaceC3306b interfaceC3306b = this.mAppStateMgr;
        return ((((C3305a) interfaceC3306b).b - ((C3305a) interfaceC3306b).f28150h) + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
    }

    public /* bridge */ /* synthetic */ long getCaptureStartTime() {
        return -1L;
    }

    public /* bridge */ /* synthetic */ long getDismissPureBlurDelayTime() {
        return 0L;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J, F3.r.b
    public int getFocusMode() {
        return 3;
    }

    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ c1.o getModuleDeviceParam() {
        return null;
    }

    @Override // com.android.camera.module.BaseModule
    public C0629t3.a getMutexCallback() {
        return this.mutexCallBack;
    }

    @JacocoIgnore(ignore = false, key = "isLowbatteryCutoff", type = 0)
    public boolean getRecordingFlag() {
        return this.mRecordFlag;
    }

    public int getSensorSwitch() {
        return this.mUserRecordSetting.f15699C;
    }

    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    public abstract String getTag();

    public Size getVideoSize() {
        return this.mUserRecordSetting.f15701c;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean handleMessage(int i10, @NonNull Message message) {
        if (i10 == 3) {
            getWindowOpt().ifPresent(new Wc.a(18));
        } else if (i10 == 4) {
            if (getDisplayRotation() != ((C3305a) this.mAppStateMgr).f28150h && !this.mRecordRuntimeInfo.f15799f && !C3294f.z()) {
                startPreview();
            }
            if (SystemClock.uptimeMillis() - this.mOnResumeTime < 5000) {
                this.mHandler.sendEmptyMessageDelayed(4, 100L);
            }
        } else if (i10 == 9) {
            onPreviewStart();
            FragmentActivity activity = getActivity();
            if (isVolumeControlStream() && activity != null && activity.getVolumeControlStream() != 3) {
                activity.setVolumeControlStream(3);
            }
        } else if (i10 != 10) {
            DualScreenManager.b bVar = DualScreenManager.e;
            if (i10 == 17) {
                this.mHandler.removeMessages(17);
                this.mHandler.removeMessages(3);
                this.mHandler.removeMessages(111);
                bVar.a();
                DualScreenManager.a(this.mHandler);
                getWindowOpt().ifPresent(new P.a(25));
                this.mHandler.sendEmptyMessageDelayed(3, getScreenDelay());
            } else if (i10 == 42) {
                updateRecordingTime();
            } else if (i10 == 55) {
                Log.e(this.TAG, "autoFocus timeout!", new Object[0]);
                this.mCameraManager.I0().y0();
                onWaitingFocusFinished();
            } else if (i10 == 60) {
                Log.d(this.TAG, "fallback timeout", new Object[0]);
                this.mCameraManager.T0(0);
                this.mCameraManager.C(false);
                this.mCameraManager.c(-1);
            } else if (i10 != 63) {
                if (i10 == 73) {
                    Y.a aVar = Y.a.f10219f;
                    int i11 = message.arg1;
                    boolean z4 = message.arg2 == 1;
                    aVar.getClass();
                    Y.a.n(i11, true, z4, true, false);
                } else if (i10 == 111) {
                    bVar.a();
                    DualScreenManager.b();
                } else if (i10 == 51) {
                    stopVideoRecording(false);
                    onCameraOpenedFail();
                } else if (i10 == 52) {
                    enterSavePowerMode();
                } else if (i10 == 65) {
                    this.mHandler.sendEmptyMessageDelayed(66, 5000L);
                    showAutoHibernationTip();
                } else if (i10 == 66) {
                    enterAutoHibernation();
                } else if (i10 == 70) {
                    Bundle data = message.getData();
                    if (data != null) {
                        onVideoCoverCreated(data.getByteArray("video_cover_data"), data.getString("video_path"));
                    } else {
                        Log.w(this.TAG, "bundle data is NULL!!!!", new Object[0]);
                    }
                } else if (i10 == 71) {
                    this.mWaitingShutterSoundFinish = false;
                    startVideoRecording();
                } else if (i10 == 76) {
                    Log.d(this.TAG, "handleMessage: not deal MSG_DELAY_CINE_HANDLE_CAST_MSG", new Object[0]);
                } else {
                    if (i10 != 77) {
                        return super.handleMessage(i10, message);
                    }
                    videoFileDurationInvalid();
                }
            } else if (this.mCallback.isActivityPaused()) {
                C1540c.a();
            } else {
                U.a.a(getModuleIndex());
            }
        } else {
            stopVideoRecording(false);
            this.mCameraManager.E0();
            onCameraException();
        }
        return true;
    }

    public boolean is3ALocked() {
        return this.m3ALocked;
    }

    @JacocoForceIgnore
    public boolean isAEAFLockSupported() {
        return true;
    }

    public boolean isCameraEnabled() {
        return this.mPreviewing;
    }

    public boolean isCameraSessionReady() {
        return this.mCameraManager.r() != null && this.mCameraManager.r().Z();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isCaptureIntent() {
        K k10 = this.mCallback;
        if (k10 == null) {
            return false;
        }
        return C1116f.t(k10.Zb().f10117a);
    }

    @Override // V3.R0, com.android.camera.module.J
    public boolean isDoingAction() {
        return false;
    }

    public /* bridge */ /* synthetic */ boolean isDolbyVisionPreview() {
        return false;
    }

    public /* bridge */ /* synthetic */ boolean isDownCapturing() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.ui.InterfaceC1588t
    public boolean isMeteringAreaOnly() {
        return (this.mCameraManager.a() || !this.mCameraManager.e0() || this.mCameraManager.W()) ? false : true;
    }

    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    @Override // V3.R0
    public boolean isPrepareRecording() {
        Handler handler = this.mHandler;
        if (handler == null || !handler.hasMessages(71)) {
            return this.mPrepareRecording;
        }
        return true;
    }

    public /* bridge */ /* synthetic */ boolean isPurePreview() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, V3.R0
    public boolean isRecorderStoped() {
        com.android.camera.module.video.u uVar = this.mRecordRuntimeInfo;
        return uVar == null || uVar.f15801h;
    }

    @Override // com.android.camera.module.BaseModule, V3.R0
    public boolean isRecorderStopping() {
        com.android.camera.module.video.u uVar = this.mRecordRuntimeInfo;
        return uVar == null || uVar.f15802i;
    }

    @Override // com.android.camera.module.BaseModule, V3.R0, com.android.camera.module.J, fb.InterfaceC2586a
    public boolean isRecording() {
        Handler handler = this.mHandler;
        if (handler == null || !handler.hasMessages(71)) {
            return this.mRecordRuntimeInfo.f15799f;
        }
        return true;
    }

    public /* bridge */ /* synthetic */ boolean isRecordingPaused() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isSelectingCapturedResult() {
        if (!isCaptureIntent()) {
            return false;
        }
        Optional<InterfaceC1069f0> optionalImpl = InterfaceC1069f0.impl();
        return optionalImpl.isPresent() && optionalImpl.get().isShowing();
    }

    @JacocoForceIgnore
    public boolean isSessionReady() {
        return this.mIsSessionReady;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.ui.InterfaceC1588t
    public boolean isShowAeAfLockIndicator() {
        return this.m3ALocked || this.mOnlyAfLocked;
    }

    public abstract boolean isSupportResetTouchAFWhileRecording();

    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    public boolean isThermalThreshold() {
        if (!this.mRecordRuntimeInfo.f15799f) {
            return false;
        }
        long jUptimeMillis = (SystemClock.uptimeMillis() - this.mRecordRuntimeInfo.f15798c) / 60000;
        return this.mCameraManager.x0() ? jUptimeMillis >= 10 : jUptimeMillis >= 20;
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehAdjust", type = 2)
    public boolean isVideoBokehEnabled() {
        return (((f0.d0) Z.a.i().v(f0.d0.class)).I(this.mModuleIndex, this.mCameraManager.x0()) || com.android.camera.data.data.v.I(this.mModuleIndex) || com.android.camera.data.data.h.e1()) && C0998h.a3(this.mCameraManager.getCapabilities());
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    public boolean isVideoCastIntent() {
        return C1116f.u(this.mCallback.Zb().f10117a);
    }

    @JacocoForceIgnore
    public boolean isVolumeControlStream() {
        return true;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isZoomEnabled() {
        return com.android.camera.data.data.h.i1(getModuleIndex()) && isCameraEnabled() && this.mCameraManager.i0();
    }

    public void keepPowerSave() {
        Log.d(this.TAG, "keepPowerSave", new Object[0]);
        exitSavePowerMode();
        this.mHandler.sendEmptyMessageDelayed(52, 1500000L);
    }

    public void lockAEAF() {
        Log.d(this.TAG, "lockAEAF", new Object[0]);
        if (this.mCameraManager.n() && this.mCameraManager.r() != null) {
            this.mCameraManager.N().d(true);
        }
        this.mCameraManager.I0().l0(true);
        this.m3ALocked = true;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean needDrawFace() {
        return Z.a.f().g("pref_camera_video_show_faceview", false) || (this.mCameraManager != null && com.android.camera.data.data.v.Y()) || getModuleState().K();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void notifyFirstFrameArrived(int i10) {
        super.notifyFirstFrameArrived(i10);
        Log.d(this.TAG, "notifyAfterFirstFrameArrived.m3ALocked: " + this.m3ALocked, new Object[0]);
        if (this.m3ALocked) {
            unlockAEAF();
            if (this.mCameraManager.I0() != null) {
                this.mCameraManager.I0().B0();
            }
        }
    }

    public void notifyRecordingStateChanged(int i10) {
        K k10 = this.mCallback;
        if (k10 == null) {
            return;
        }
        k10.n3(i10);
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public void onActionStop() {
        boolean z4 = this.mInStartingFocusRecording;
        if (z4) {
            this.mHandler.removeMessages(55);
            this.mInStartingFocusRecording = false;
            O0.impl().ifPresent(new C0680f(27));
        }
        if (!((isRecording() && isCameraSessionReady()) || this.mPrepareRecording || z4) || stopVideoRecording(true)) {
            return;
        }
        doLaterReleaseIfNeed();
    }

    @Override // com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        if (isRecording() || this.mCameraManager.D0() || !N3.d.b()) {
            return;
        }
        if (!this.mPreviewing) {
            startPreview();
        }
        this.mHandler.sendEmptyMessage(9);
        keepScreenOnAwhile();
        if (this.mPreviewing) {
            this.mOnResumeTime = SystemClock.uptimeMillis();
            this.mHandler.sendEmptyMessageDelayed(4, 100L);
        }
        notifyIntentAware();
    }

    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public boolean onBackPressed() {
        if (!this.mCameraManager.i0()) {
            return false;
        }
        if (!this.mRecordRuntimeInfo.f15799f) {
            return super.onBackPressed();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC3306b interfaceC3306b = this.mAppStateMgr;
        if (jCurrentTimeMillis - ((C3305a) interfaceC3306b).f28146a <= com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
            stopVideoRecording(false);
            return true;
        }
        ((C3305a) interfaceC3306b).f28146a = jCurrentTimeMillis;
        LogU.i(this.TAG, "onBackPressed, press again to stop recording");
        c1.impl().ifPresent(new Uc.b(21));
        return true;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public void onBroadcastReceived(Context context, Intent intent) {
        super.onBroadcastReceived(context, intent);
        String action = intent.getAction();
        if (!"android.intent.action.MEDIA_EJECT".equals(action)) {
            if ("android.intent.action.ACTION_SHUTDOWN".equals(action) || "android.intent.action.REBOOT".equals(action)) {
                Log.i(this.TAG, "onBroadcastReceived: device shutdown or reboot", new Object[0]);
                stopVideoRecording(false);
                return;
            }
            return;
        }
        String str = l4.C.b;
        if (str == null || !str.equals(l4.C.e)) {
            return;
        }
        String str2 = l4.C.f23450a;
        l4.C.d = str2;
        if (!str2.equals(l4.C.e)) {
            Log.v("Storage", "switchToPhoneStorage");
            l4.C.e = str2;
            l4.C.A();
            l4.m mVar = l4.j.j().f23567c;
            if (mVar != null) {
                mVar.a();
            }
        }
        stopVideoRecording(false);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public void onCameraError(int i10) {
        if (Xb.G.c() && isRecording() && !isPostProcessing()) {
            stopVideoRecording(false);
        }
        super.onCameraError(i10);
    }

    @Override // V3.InterfaceC1088p
    public boolean onCameraPickerClicked(View view) {
        return false;
    }

    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public void onFlatSelfieOnFolded() {
        if (this.mCallback != null) {
            if (isRecording() && isCameraSessionReady()) {
                stopVideoRecording(false);
            }
            com.android.camera.data.data.v.j0();
            this.mCallback.ac(StartControl.create(getModuleIndex()).setViewConfigType(2).setResetType(2).setNeedBlurAnimation(true));
        }
    }

    @Override // com.android.camera.module.BaseModule, V3.I
    public void onFocusAreaChanged(int i10, int i11) {
        if (this.mCallback == null || !isSupportAFSaliency() || !SaliencyChecker.getInstance().hasInit()) {
            updateFocusAreaForAF(i10, i11);
        } else {
            Log.d(this.TAG, "onFocusAreaChanged isAFSaliencyCheckSeparation requestReadPixels", new Object[0]);
            this.mCallback.Cf().w(De.c.d, Boolean.TRUE);
        }
    }

    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ void onFocusSnapCanceled() {
    }

    @Override // P5.AbstractC0984a.f
    public void onFocusStateChanged(FocusTask focusTask) {
        if (!isCreated() || isDeparted()) {
            return;
        }
        int i10 = focusTask.f15663a;
        if (i10 != 1) {
            if (i10 != 2 || focusTask.f15666g || this.mRecordRuntimeInfo.f15799f || this.m3ALocked) {
                return;
            }
            this.mCameraManager.I0().p0(focusTask);
            return;
        }
        Log.v(this.TAG, "focusTime=" + focusTask.c() + "ms focused=" + focusTask.d + " waitForRecording=" + this.mCameraManager.I0().G0());
        InterfaceC1087o0.impl().ifPresent(new C1527n(6));
        this.mCameraManager.I0().p0(focusTask);
        this.mCallback.zh().h();
        if (focusTask.d && this.m3ALocked) {
            C0996g c0996gW = F3.f.T().W();
            if (this.mCameraManager.b() && c0996gW != null) {
                setAfModeOff(c0996gW);
            }
            this.mCameraManager.L0().ifPresent(new Zc.c(10));
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void onInactive() {
        super.onInactive();
        dismissLowBatteryDialog();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006b  */
    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.mModuleStateMgr.isPaused()) {
            return true;
        }
        if (!this.mCameraManager.i0()) {
            return false;
        }
        if (i10 == 24 || i10 == 25) {
            if (isIgnoreTouchEvent() || !isCameraEnabled()) {
                Log.w(this.TAG, "preview stop or need ignore this touch event.", new Object[0]);
                return true;
            }
            S3.g gVar = g.a.f8386a;
            Y3.e eVar = (Y3.e) gVar.c(Y3.e.class);
            if (eVar != null && eVar.isShow()) {
                return false;
            }
            InterfaceC1107z interfaceC1107z = (InterfaceC1107z) gVar.c(InterfaceC1107z.class);
            if (interfaceC1107z != null && interfaceC1107z.isShow()) {
                return false;
            }
            if (handleVolumeKeyEvent(i10 == 24 || i10 == 88, true, keyEvent, keyEvent.getDevice() != null ? keyEvent.getDevice().isExternal() : false)) {
                return true;
            }
        } else if (i10 == 27 || i10 == 66) {
            if (keyEvent.getRepeatCount() == 0) {
                if (isIgnoreTouchEvent()) {
                    return true;
                }
                if (isRecordingPaused()) {
                    Log.d(this.TAG, "recordingPaused, resume", new Object[0]);
                    InterfaceC1064d interfaceC1064dA = InterfaceC1064d.a();
                    if (interfaceC1064dA != null) {
                        interfaceC1064dA.j();
                    }
                } else {
                    performKeyClicked(parseKeyCameraTriggerMode(keyEvent), Global.getContext().getString(R.string.gc9), keyEvent, true);
                }
                return true;
            }
        } else if (i10 == 193 || i10 == 87 || i10 == 88) {
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            if (i10 == 27 || i10 == 66) {
                return true;
            }
        } else if (InterfaceC1072h.a().s1()) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onLongPress(float f10, float f11) {
        int i10 = (int) f10;
        int i11 = (int) f11;
        if (isInTapableRect(i10, i11)) {
            onSingleTapUp(i10, i11, true);
            if (isAEAFLockSupported() && com.android.camera.data.data.h.d0()) {
                lockAEAF();
            }
        }
    }

    @Override // com.android.camera.module.BaseModule, V3.I
    @JacocoIgnore(ignore = false, key = "supportProVideo", type = 0)
    public void onMeteringAreaChanged(int i10, int i11) {
        K k10 = this.mCallback;
        if (k10 == null || k10.isActivityPaused() || !this.mModuleStateMgr.w()) {
            return;
        }
        Rect rectT0 = getCameraManager().t0();
        Rect rectD = C0998h.d(this.mCameraManager.getCapabilities());
        this.mCallback.zh().i(this.mCameraManager.I0().n0(rectT0, rectD) != null);
        this.mCameraManager.N().e(this.mCameraManager.I0().b0(i10, rectT0, rectD, i11));
        this.mCameraManager.r().q0();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onOrientationChanged(int i10, int i11, int i12) {
        if (i10 == -1) {
            return;
        }
        ((C3305a) this.mAppStateMgr).f28147c = i10;
        EffectController effectControllerQ = EffectController.q();
        getShootOrientation(((C3305a) this.mAppStateMgr).f28147c);
        effectControllerQ.getClass();
        checkActivityOrientation();
        InterfaceC3306b interfaceC3306b = this.mAppStateMgr;
        if (((C3305a) interfaceC3306b).b != i11) {
            ((C3305a) interfaceC3306b).b = i11;
            setOrientationParameter();
        }
    }

    @Override // P5.AbstractC0984a.d
    public void onPreviewSessionClosed(CameraCaptureSession cameraCaptureSession) {
        Log.d(this.TAG, "onPreviewSessionClosed: " + cameraCaptureSession, new Object[0]);
        CameraCaptureSession cameraCaptureSession2 = this.mCurrentSession;
        if (cameraCaptureSession2 == null || !cameraCaptureSession2.equals(cameraCaptureSession)) {
            return;
        }
        this.mCurrentSession = null;
        setSessionReady(false);
    }

    @Override // P5.AbstractC0984a.d
    @JacocoForceIgnore
    public void onPreviewSessionFailed(CameraCaptureSession cameraCaptureSession) {
        if (this.mCallback == null || (isTextureExpired() && this.mCallback.na())) {
            Log.d(this.TAG, "sessionFailed due to surfaceTexture expired, retry", new Object[0]);
            return;
        }
        Log.d(this.TAG, "onPreviewSessionFailed: " + cameraCaptureSession, new Object[0]);
        CameraCaptureSession cameraCaptureSession2 = this.mCurrentSession;
        if (cameraCaptureSession2 != null && cameraCaptureSession2.equals(cameraCaptureSession)) {
            this.mCurrentSession = null;
            setSessionReady(false);
        }
        this.mHandler.sendEmptyMessage(51);
    }

    public void onPreviewSessionSuccess(CameraCaptureSession cameraCaptureSession) {
        Log.d(this.TAG, "onPreviewSessionSuccess: " + cameraCaptureSession, new Object[0]);
        if (cameraCaptureSession == null || !this.mModuleStateMgr.w()) {
            return;
        }
        this.mCurrentSession = cameraCaptureSession;
        setSessionReady(true);
    }

    @JacocoForceIgnore
    public void onPreviewStart() {
    }

    @Override // V3.InterfaceC1088p
    public void onReviewCancelClicked() {
        C3134a c3134a = this.mUserRecordSetting.f15705i;
        if (!isSelectingCapturedResult() || c3134a == null) {
            stopVideoRecording(false);
            doReturnToCaller(false);
        } else {
            deleteCurrentVideo(c3134a.d());
            hideAlert();
        }
    }

    @Override // V3.InterfaceC1088p
    public void onReviewDoneClicked() {
        InterfaceC1069f0.impl().ifPresent(new C2621b(0));
        doReturnToCaller(true);
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onShineChanged(int i10) {
        if (i10 == 196) {
            updatePreferenceInWorkThread(68, 69);
            return;
        }
        if (i10 == 231) {
            updatePreferenceInWorkThread(118);
            return;
        }
        if (i10 == 239) {
            updatePreferenceInWorkThread(13);
            return;
        }
        if (i10 != 246) {
            if (i10 == 243) {
                updatePreferenceInWorkThread(67);
            } else {
                if (i10 != 244) {
                    throw new RuntimeException("unknown configItem changed");
                }
                updatePreferenceInWorkThread(81);
            }
        }
    }

    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @JacocoForceIgnore
    public boolean onShutterButtonClick(int i10) {
        return false;
    }

    public /* bridge */ /* synthetic */ void onShutterButtonFocus(boolean z4, int i10) {
    }

    @Override // V3.InterfaceC1088p
    public boolean onShutterButtonLongClick() {
        return onShutterButtonClick(10);
    }

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public void onShutterButtonLongClickCancel(boolean z4) {
        onShutterButtonFocus(false, 2);
    }

    public /* bridge */ /* synthetic */ boolean onShutterDragging() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void onThermalConstrained() {
        super.onThermalConstrained();
        if (this.mRecordRuntimeInfo.f15799f) {
            stopVideoRecording(false);
        }
    }

    public void onThumbnailClicked(View view) {
        if (this.mRecordRuntimeInfo.f15799f) {
            return;
        }
        gotoGallery(false);
    }

    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onUserInteraction() {
        super.onUserInteraction();
        if (this.mRecordRuntimeInfo.f15799f) {
            return;
        }
        keepScreenOnAwhile();
    }

    @JacocoForceIgnore
    public void onVideoCoverCreated(byte[] bArr, String str) {
    }

    @Override // com.android.camera.module.BaseModule, F3.r.b
    @JacocoForceIgnore
    public boolean onWaitingFocusFinished() {
        if (!this.mCameraManager.i0()) {
            return false;
        }
        Log.v(this.TAG, "capture");
        this.mHandler.removeMessages(55);
        if (!this.mInStartingFocusRecording) {
            return false;
        }
        this.mInStartingFocusRecording = false;
        if (this.mCameraManager.k() == 0 || !shouldCheckSatFallbackState()) {
            startVideoRecording();
            return true;
        }
        Log.w(this.TAG, "video record check: sat fallback", new Object[0]);
        return false;
    }

    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onWindowFocusChanged(boolean z4) {
        super.onWindowFocusChanged(z4);
        Log.d(this.TAG, A.O.b("onWindowFocusChanged: ", z4), new Object[0]);
        if (this.mRecordRuntimeInfo.f15799f) {
            if (z4) {
                keepPowerSave();
                keepAutoHibernation();
            } else {
                exitSavePowerMode();
                if (((C3305a) this.mAppStateMgr).e) {
                    exitAutoHibernation();
                }
            }
        }
    }

    public void parseIntent(Intent intent) {
        Bundle extras;
        Bundle extras2;
        if (intent.getExtras() != null) {
            com.android.camera.module.video.B b4 = this.mUserRecordSetting;
            Intent intent2 = this.mCallback.Zb().f10117a;
            long j10 = 0;
            if (intent2 != null && (extras2 = intent2.getExtras()) != null) {
                j10 = extras2.getLong("android.intent.extra.sizeLimit");
            }
            b4.f15715s = j10;
            Intent intent3 = this.mCallback.Zb().f10117a;
            Uri uri = null;
            if (intent3 != null && (extras = intent3.getExtras()) != null) {
                uri = (Uri) extras.getParcelable("output");
            }
            if (uri != null) {
                this.mIntentVideoUri = uri;
                Log.d(this.TAG, N2.d(uri, "parseIntent: outputUri="), new Object[0]);
            }
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public void performKeyClicked(int i10, String str, KeyEvent keyEvent, boolean z4) {
        if (keyEvent.getRepeatCount() == 0 && z4) {
            if (isIgnoreTouchEvent()) {
                Log.w(this.TAG, "ignore volume key", new Object[0]);
                return;
            }
            if (isModeEditing()) {
                return;
            }
            Y3.e eVar = (Y3.e) g.a.f8386a.c(Y3.e.class);
            if (eVar != null && eVar.isShow()) {
                eVar.l();
                return;
            }
            if (this.mModuleIndex == 227) {
                com.android.camera.data.data.v.y();
            }
            restoreBottom();
            trackKeyShutterEvent(keyEvent, false, i10);
            onShutterButtonClick(i10);
        }
    }

    public /* bridge */ /* synthetic */ void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
    }

    @Override // V3.I0
    public void playVideo() {
        startPlayVideoActivity();
    }

    @Override // com.android.camera.module.BaseModule
    public void preTransferOrientation(int i10, int i11) {
        super.preTransferOrientation(i10, i11);
        setOrientationParameter();
    }

    public void resetFocusState(double d10) {
        if (this.mCameraManager.I0() == null || !this.mCameraManager.I0().L0()) {
            return;
        }
        if ((!isRecording() || isSupportResetTouchAFWhileRecording()) && this.mCameraManager.I0().r0()) {
            InterfaceC1087o0.impl().ifPresent(new V1.v(24));
        }
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void sendOpenFailMessage() {
        this.mHandler.sendEmptyMessage(10);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void setFrameAvailable(boolean z4) {
        super.setFrameAvailable(z4);
        if (z4 && C0624s3.c()) {
            C0624s3.a().d(1, 0, 2, 3);
        }
    }

    public void setOrientationParameter() {
        if (isDeparted() || this.mCameraManager.r() == null || ((C3305a) this.mAppStateMgr).f28147c == -1) {
            return;
        }
        if (isVideoBokehEnabled() || com.android.camera.data.data.v.I(this.mModuleIndex)) {
            if (this.mPreviewing) {
                updatePreferenceInWorkThread(35);
            } else {
                Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new RunnableC0567h0(this, 22));
            }
        }
        Bg.l.u(Schedulers.io(), new D1(this, 23));
    }

    public void setSessionReady(boolean z4) {
        this.mIsSessionReady = z4;
    }

    public void setVideoFocusMode(int i10, boolean z4) {
        this.mVideoFocusMode = i10;
        if (z4) {
            updateVideoFocusMode();
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean shouldReleaseLater() {
        return this.mInStartingFocusRecording || isRecording();
    }

    public void showAlert() {
        pausePreview();
        enableCameraControls(false);
        InterfaceC1069f0.impl().ifPresent(new O(this, 0));
        V3.X.impl().ifPresent(new com.android.camera.fragment.s(6, (byte) 0));
    }

    public void showRecordDialogOnLowBattery() {
        if (!isRecording() && !this.mRecordFlag) {
            Log.v(this.TAG, "showRecordDialogOnLowBattery isRecording = " + isRecording());
            return;
        }
        String string = Global.getApplication().getString(R.string.gnk, new Object[]{10});
        AlertDialog alertDialog = this.mOnLowBatteryRecordDialog;
        if (alertDialog == null || !alertDialog.isShowing()) {
            getActivityOpt().ifPresent(new P(0, this, string));
            this.mCallback.i8();
        }
        String str = "%" + string.length() + "s";
        C1119i c1119i = new C1119i();
        this.mCameraTimer = c1119i;
        c1119i.f10121c = 10;
        c1119i.f10124h = 100;
        c1119i.e = 1;
        c1119i.b(new c(str));
    }

    public abstract void startPreview();

    @JacocoForceIgnore
    public void startVideoRecording() {
        this.mRecordFlag = true;
        this.snapShotCnt = 0;
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.postDelayed(new b(), 100L);
        }
    }

    @JacocoForceIgnore
    @CallSuper
    public boolean stopVideoRecording(boolean z4) {
        this.mRecordFlag = false;
        return true;
    }

    public /* bridge */ /* synthetic */ boolean supportEvOverlap() {
        return false;
    }

    @Override // V3.R0
    @JacocoForceIgnore
    public boolean supportMultiCaptureByRunningCondition() {
        return false;
    }

    @Override // V3.R0
    public boolean supportMultiCaptureByStableCondition() {
        return false;
    }

    public void trackVideoInfo(a.C0047a c0047a) {
        c0047a.f3430a.f3411c = this.mModuleIndex;
        boolean zX0 = this.mCameraManager.x0();
        Hb.a aVar = c0047a.f3430a;
        aVar.f3410a = zX0;
        aVar.b = this.mCameraManager.getActualCameraId();
        aVar.f3414h = this.mUserRecordSetting.f15722z;
        aVar.d = com.android.camera.data.data.v.P(this.mModuleIndex);
        com.android.camera.module.video.B b4 = this.mUserRecordSetting;
        int i10 = L.f15593a;
        String str = b4.e;
        String str2 = b4.f15704h;
        if (Xe.u.O(com.android.camera.module.video.y.b, str2) || Xe.u.O(com.android.camera.module.video.y.f15822a, str2)) {
            str = "video_slow";
        } else if (i10 == 214) {
            str = "video_super_night";
        }
        aVar.e = str;
        int i11 = com.android.camera.module.video.D.b;
        aVar.f3421o = C2792a.b();
        aVar.f3412f = this.mUserRecordSetting.b;
        aVar.f3413g = this.mCameraManager.N().f6521a.f6684h0;
        com.android.camera.module.video.B b10 = this.mUserRecordSetting;
        aVar.f3415i = b10.f15707k;
        aVar.f3416j = b10.f15719w;
        aVar.f3419m = com.android.camera.data.data.v.h0(this.mModuleIndex);
        C3305a c3305a = (C3305a) this.mAppStateMgr;
        aVar.f3422p = c3305a.e;
        aVar.f3423q = c3305a.f28149g;
        aVar.f3424r = com.android.camera.data.data.j.d0(this.mModuleIndex, this.mCameraManager.getCapabilities());
        aVar.f3427u = Hg.g.q();
        aVar.f3425s = String.valueOf(this.mCameraManager.S());
        aVar.f3426t = C1426a.f(this.mModuleIndex);
        c0047a.f3430a.f3429w.put("attr_video_snapshot_count", Integer.valueOf(this.snapShotCnt));
        D0 d02 = (D0) Z.a.a().v(D0.class);
        if (d02 != null && d02.f11192h) {
            e0.q qVarF = Z.a.f();
            d02.h(qVarF.B(qVarF.f21573r));
            c0047a.f3430a.getClass();
        }
        addVideoTrackParams(c0047a);
        trackVideoRecorded(aVar);
    }

    public void trackVideoRecorded(Hb.a aVar) {
        Ib.i iVarA = i.a.a("key_video");
        iVarA.a(aVar);
        iVarA.d();
        if (aVar.f3415i > 0 && "fast".equals(aVar.e)) {
            Ib.i iVarA2 = i.a.a("key_video_quick");
            iVarA2.a(aVar);
            iVarA2.d();
        }
        if (aVar.f3411c == 162) {
            Ib.i iVarA3 = i.a.a("key_common");
            iVarA3.b(new H4.j());
            iVarA3.b(new A4.a(1));
            iVarA3.d();
        }
    }

    public void triggerSnapShotInVideo() {
        this.snapShotCnt++;
    }

    public void unlockAEAF() {
        Log.d(this.TAG, "unlockAEAF", new Object[0]);
        this.m3ALocked = false;
        if (this.mCameraManager.n()) {
            this.mCameraManager.N().d(false);
            if (this.mUltraWideAELocked) {
                resetFocusMode();
            }
        }
        if (this.mCameraManager.I0() != null) {
            this.mCameraManager.I0().l0(false);
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public void updateAutoHibernation() {
        super.updateAutoHibernation();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.u1()) {
            boolean zG0 = com.android.camera.data.data.h.g0(this.mModuleIndex);
            if (C0998h.S2(getCameraCapabilities())) {
                zG0 &= this.mTripodState == 1;
            }
            ((C3305a) this.mAppStateMgr).e = C3290b.Y() ? false : zG0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateBeauty() {
        f0.d0 d0Var = (f0.d0) Z.a.i().v(f0.d0.class);
        if (!com.android.camera.data.data.j.F(this.mModuleIndex, false) && !d0Var.f21817p) {
            ((b0.N) Z.a.a().v(b0.N.class)).h(this.mModuleIndex, true);
        }
        if (com.android.camera.data.data.j.N()) {
            return;
        }
        P5.G gN = this.mCameraManager.N();
        com.android.camera.module.video.B b4 = this.mUserRecordSetting;
        C0996g capabilities = this.mCameraManager.getCapabilities();
        int i10 = this.mModuleIndex;
        C1497p c1497p = null;
        if (capabilities != null) {
            b4.getClass();
            if (!C0998h.X2(capabilities)) {
                b4.f15719w = null;
            } else if (i10 == 162 || i10 == 161) {
                if (b4.f15719w == null) {
                    b4.f15719w = new C1497p();
                }
                com.android.camera.data.data.h.X(b4.f15719w, capabilities, i10);
                c1497p = b4.f15719w;
            } else {
                b4.f15719w = null;
            }
        }
        gN.q(c1497p);
    }

    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    public void updateDeviceOrientation() {
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.N().y(((C3305a) this.mAppStateMgr).f28147c);
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void updateFlashPreference() {
        C0629t3 c0629t3 = this.mMutexModePicker;
        if (c0629t3 != null && c0629t3.b != 0 && this.mMutexModePicker.b != 0 && !this.mMutexModePicker.c()) {
            this.mMutexModePicker.d();
        }
        b0.D d10 = (b0.D) Z.a.a().v(b0.D.class);
        String componentValue = d10.getComponentValue(this.mModuleIndex);
        if (d10.e) {
            componentValue = SessionDescription.SUPPORTED_SDP_VERSION;
        }
        setFlashMode(componentValue);
        if (Ch.j.i(0, componentValue) == 0) {
            this.mHandler.removeMessages(73);
            this.mHandler.obtainMessage(73, this.mModuleIndex, 0).sendToTarget();
        }
    }

    @JacocoForceIgnore
    public void updateFocusCallback() {
        if (this.mCameraManager.r() == null) {
            Log.e(this.TAG, "updateFocusCallback: null camera device", new Object[0]);
            return;
        }
        if (this.mCameraManager.g()) {
            if (3 == this.mVideoFocusMode) {
                this.mCameraManager.r().D0(this);
            }
        } else if (this.mCameraManager.k0()) {
            this.mCameraManager.r().D0(this);
        }
    }

    public void updateMotionFocusManager() {
        int i10;
        boolean z4 = 1 == this.mVideoFocusMode;
        if (!z4 && ((i10 = this.mModuleIndex) == 180 || i10 == 164)) {
            z4 = this.mCameraManager.N().f6521a.b != null;
        }
        this.mCallback.zh().i(z4);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public void updatePreviewSurface() {
        super.updatePreviewSurface();
        if (!C3294f.z() || this.mCameraManager.L() == null) {
            return;
        }
        updateCameraScreenNailSize(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
    }

    public void updateRecordingTime() {
        String strH = com.android.camera.data.data.j.h(this.mModuleIndex);
        if (!isThermalThreshold() || SessionDescription.SUPPORTED_SDP_VERSION.equals(strH) || "104".equals(strH)) {
            return;
        }
        ThermalDetector thermalDetector = ThermalDetector.b.f12739a;
        thermalDetector.b(thermalDetector.f12734c);
    }

    public /* bridge */ /* synthetic */ void updateSATZooming(int i10) {
    }

    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public void updateThermalLevel(int i10) {
        if ((Z.a.i().g("pref_cinemaster_hibernation_state", true) && com.android.camera.data.data.v.w() && this.mModuleIndex == 164) || C3290b.Y()) {
            return;
        }
        if (!isRecording() || i10 < 2) {
            ((C3305a) this.mAppStateMgr).e = false;
            InterfaceC1070g.impl().ifPresent(new C0534a2(0));
            exitAutoHibernation();
        } else {
            Log.d(this.TAG, C0644w3.i("autoHibernation by thermalLevel ", i10), new Object[0]);
            ((C3305a) this.mAppStateMgr).e = true;
            quickEnterAutoHibernation();
        }
    }

    public void updateTripodState(int i10) {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.u1()) {
            if (!com.android.camera.data.data.h.g0(this.mModuleIndex)) {
                return;
            }
        } else if (Z.a.i().g("pref_cinemaster_hibernation_state", true) && com.android.camera.data.data.v.w() && this.mModuleIndex == 164) {
            return;
        }
        this.mTripodState = i10;
        Log.d(this.TAG, "updateTripodState mTripodState: " + this.mTripodState, new Object[0]);
        if (!isRecording() || i10 != 1) {
            checkSceneToExitHibernation();
        } else {
            checkSceneToEnterHibernation();
            keepAutoHibernation();
        }
    }

    public void updateVideoFocusMode() {
        float f10;
        int[] iArrY = this.mCameraManager.getCapabilities().Y();
        int i10 = this.mVideoFocusMode;
        if (C1113c.d(iArrY, i10)) {
            this.mCameraManager.N().I(i10);
            this.mCameraManager.I0().a0(this.mVideoFocusMode);
            if (C3594c.f29866l) {
                this.mCameraManager.N().H(0.0f);
            }
            updateMotionFocusManager();
            updateFocusCallback();
        }
        int focusMode = getFocusMode();
        int i11 = this.mModuleIndex;
        if ((i11 == 180 || i11 == 164 || i11 == 169) && focusMode == 0) {
            this.mCameraManager.I0().a0(focusMode);
            this.mCameraManager.a0(focusMode);
            int iK = com.android.camera.data.data.j.k();
            float fA = C0998h.A(this.mCameraManager.getCapabilities());
            if (C3594c.f29863i) {
                float fV = C0998h.v(this.mCameraManager.getCapabilities());
                f10 = (((fA - fV) * iK) / 1000.0f) + fV;
            } else {
                f10 = (fA * iK) / 1000.0f;
            }
            this.mCameraManager.N().H(f10);
        }
    }

    public void videoFileDurationInvalid() {
    }
}
