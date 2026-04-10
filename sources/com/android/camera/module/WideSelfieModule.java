package com.android.camera.module;

import A.C0586l;
import A.C0589l2;
import A.C0624s3;
import A.C0642w1;
import A.C0644w3;
import A.C0649x3;
import A.N2;
import A.RunnableC0650y;
import A.W3;
import A.b4;
import E4.a;
import Ge.a;
import Ib.i;
import J5.d;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import S3.g;
import V3.F0;
import V3.InterfaceC1072h;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.O0;
import V3.R0;
import V3.e1;
import V3.w1;
import Xb.C1115e;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.TotalCaptureResult;
import android.location.Location;
import android.media.Image;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.Size;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.android.camera.AutoLockManager;
import com.android.camera.R;
import com.android.camera.beautyshot.BeautyShot;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.log.LogU;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.arcsoft.camera.wideselfie.AwsInitParameter;
import com.arcsoft.camera.wideselfie.WideSelfieEngine;
import com.faceunity.core.camera.FUCameraConstants;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.gl.texture.Jpeg;
import h6.C2688a;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Locale;
import l4.C2877d;
import s0.C3290b;
import s3.C3305a;
import s3.InterfaceC3314j;
import v3.C3470n;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class WideSelfieModule extends BaseModule implements InterfaceC1088p, d.InterfaceC0053d {
    private static final int MIN_SHOOTING_TIME = 600;
    public static final int STOP_ROTATION_THRESHOLD = 60;
    private static final String TAG = "WideSelfieModule";
    private int MOVE_DISTANCE;
    private int MOVE_DISTANCE_VERTICAL;
    public int OFFSET_VERTICAL_X_STOP_CAPTURE_THRESHOLD;
    public int OFFSET_X_HINT_THRESHOLD;
    public int OFFSET_X_STOP_CAPTURE_THRESHOLD;
    public int OFFSET_Y_HINT_THRESHOLD;
    public int OFFSET_Y_STOP_CAPTURE_THRESHOLD;
    private int mActivityRotation;
    private C1497p mBeautyValues;
    private String mFileNameTemplate;
    private byte[] mFirstFrameNv21Data;
    private int mJpegRotation;
    private int mLastVibratorProgress;
    private int mMaxMoveWidth;
    private b mSaveOutputImageTask;
    private int mSensorOrientation;
    private long mShootingStartTime;
    private boolean mShowWarningToast;
    private int mStillPreviewWidth;
    private String mStopCaptureMode;
    private int mToastOffsetY;
    private J5.d mWideSelfEngine;
    private volatile boolean mIsShooting = false;
    private volatile boolean mIsBurstSequenceEnd = true;
    private volatile boolean mIsPrepareSaveTask = false;
    private volatile boolean mRequestStop = false;
    private int mTargetFocusMode = 4;
    private int mCaptureOrientation = -1;
    private boolean mIsContinuousVibratoring = false;
    private int mLastMoveDirection = -1;

    public class a implements AbstractC0984a.i {
        public a() {
        }

        @Override // P5.AbstractC0984a.i
        public final void onPictureTakenFinished(boolean z4, long j10, int i10) {
            LogK.v(WideSelfieModule.TAG, "onPictureBurstFinished success = " + z4);
            WideSelfieModule.this.mIsBurstSequenceEnd = true;
        }

        @Override // P5.AbstractC0984a.i
        public final boolean onPictureTakenImageConsumed(Image image, TotalCaptureResult totalCaptureResult) {
            LogK.v(WideSelfieModule.TAG, "onPictureTaken>>image=" + image);
            if (image != null) {
                WideSelfieModule wideSelfieModule = WideSelfieModule.this;
                if (wideSelfieModule.mFirstFrameNv21Data == null) {
                    wideSelfieModule.mFirstFrameNv21Data = C2688a.a(image);
                }
                J5.d dVar = wideSelfieModule.mWideSelfEngine;
                if (dVar.f3881f.get() == 8193) {
                    Log.d("WideSelfieEngine", "onBurstCapture ignore when STITCHING", new Object[0]);
                } else {
                    dVar.f3898w.obtainMessage(1, C2688a.a(image)).sendToTarget();
                }
                image.close();
            }
            return true;
        }
    }

    public static class b extends AsyncTask<Void, Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0642w1 f15621a;
        public final byte[] b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f15622c;
        public final int d;
        public final boolean e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f15623f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f15624g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f15625h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final C1497p f15626i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final String f15627j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final WeakReference<K> f15628k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final String f15629l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f15630m;

        public b(@Nullable K k10, String str, byte[] bArr, int i10, int i11, int i12, boolean z4, int i13, int i14, int i15, C1497p c1497p, String str2, C0642w1 c0642w1) {
            this.f15629l = str;
            this.b = bArr;
            this.f15622c = i10;
            this.d = i11;
            this.f15630m = i12;
            this.e = z4;
            this.f15624g = i14;
            this.f15623f = i13;
            this.f15625h = i15;
            this.f15626i = c1497p;
            this.f15627j = str2;
            this.f15621a = c0642w1;
            this.f15628k = new WeakReference<>(k10);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object[]] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.AsyncTask
        public final Integer doInBackground(Void[] voidArr) {
            int iK;
            int iU;
            int i10;
            BeautyShot beautyShot;
            f0.d0 d0Var = (f0.d0) Z.a.i().v(f0.d0.class);
            if (d0Var.f21813m) {
                iK = com.android.camera.data.data.h.k();
                iU = 0;
            } else if (d0Var.f21811l) {
                iU = com.android.camera.data.data.h.u("pref_beautify_skin_smooth_ratio_key");
                iK = 0;
            } else {
                iK = 0;
                iU = 0;
            }
            int i11 = this.d;
            int i12 = this.f15622c;
            if (iK > 0 || iU > 0) {
                String str = C3594c.f29858a;
                if (Wb.f.b("ro.miui.region", "CN").endsWith("IN")) {
                    i10 = 2;
                } else if (C3594c.f29867m) {
                    i10 = 0;
                } else {
                    boolean z4 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.w();
                    i10 = 1;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                BeautyShot beautyShot2 = new BeautyShot();
                beautyShot2.init(Global.getApplication());
                Log.d(WideSelfieModule.TAG, "beautyShot start  mWidth " + i12 + ", mHeight = " + i11, new Object[0]);
                if (iK > 0) {
                    int i13 = iK - 1;
                    Log.d(WideSelfieModule.TAG, C0644w3.i("beautyLevel ", i13), new Object[0]);
                    beautyShot2.processByBeautyLevel(this.b, this.f15622c, this.d, FUCameraConstants.FRONT_CAMERA_ORIENTATION, i10, i13);
                } else {
                    if (iU > 0) {
                        Log.d(WideSelfieModule.TAG, C0644w3.i("beautyLevel smooth ", iU), new Object[0]);
                        beautyShot = beautyShot2;
                        beautyShot2.processBySmoothLevel(this.b, this.f15622c, this.d, FUCameraConstants.FRONT_CAMERA_ORIENTATION, i10, iU);
                    }
                    beautyShot.uninit();
                    Log.d(WideSelfieModule.TAG, "beautyShot end, time = " + (SystemClock.elapsedRealtime() - jElapsedRealtime), new Object[0]);
                }
                beautyShot = beautyShot2;
                beautyShot.uninit();
                Log.d(WideSelfieModule.TAG, "beautyShot end, time = " + (SystemClock.elapsedRealtime() - jElapsedRealtime), new Object[0]);
            }
            boolean z7 = this.e;
            byte[] bArr = this.b;
            if (z7) {
                if (this.f15623f % 180 == 90) {
                    BeautyShot.flipYuvVertical(bArr, i12, i11);
                } else {
                    BeautyShot.flipYuvHorizontal(bArr, i12, i11);
                }
            }
            byte[] bArrF = r9.e.f(bArr, i12, i11, com.android.camera.data.data.h.r().f146a);
            if (bArrF == null) {
                Log.w(WideSelfieModule.TAG, "jpegData is null, can't save", new Object[0]);
            } else {
                String strD = l4.C.d(this.f15629l, FUMediaConstants.IMAGE_FORMAT_JPG);
                long jCurrentTimeMillis = System.currentTimeMillis();
                Location locationC = q3.b.j().f27599a.c();
                int iB = r9.d.b();
                C2877d.a aVarI = C2877d.i(bArrF);
                int i14 = this.f15623f;
                int i15 = this.f15622c;
                int i16 = this.d;
                aVarI.b(i14, i15, i16);
                aVarI.f23530c = jCurrentTimeMillis;
                v9.f fVar = new v9.f();
                fVar.f29228y = this.f15630m;
                aVarI.f23531f = fVar;
                aVarI.f23535j = locationC;
                boolean z10 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                aVarI.f23537l = c3593b.W0() ? Jg.i.k() : null;
                aVarI.f23538m = Z.a.f().z();
                byte[] bArrE = aVarI.e();
                Application application = Global.getApplication();
                boolean zD = r9.d.d();
                String str2 = this.f15629l;
                Uri uriA = l4.C.a(application, str2, jCurrentTimeMillis, locationC, i14, bArrE, false, i15, i16, false, false, 0L, iB, zD);
                if (uriA == null) {
                    Log.w(WideSelfieModule.TAG, N2.g("insert MediaProvider failed, attempt to find uri by path, ", strD), new Object[0]);
                    uriA = l4.k.a(Global.getApplication(), strD);
                }
                Log.d(WideSelfieModule.TAG, "addImageAsApplication uri = " + uriA + ", path = " + strD, new Object[0]);
                WeakReference<K> weakReference = this.f15628k;
                if (weakReference.get() != null) {
                    weakReference.get().U7();
                    if (uriA != null) {
                        weakReference.get().Aa(uriA, false, str2, false);
                        W3 w3E = W3.e(Global.getContext(), uriA);
                        Log.d(WideSelfieModule.TAG, "addImageAsApplication Thumbnail = " + w3E, new Object[0]);
                        Global.getContext().sendBroadcast(new Intent("android.hardware.action.NEW_PICTURE", uriA));
                        weakReference.get().ie(w3E, true, false);
                        c3593b.t0();
                    }
                }
                a.C0028a c0028a = new a.C0028a();
                c0028a.f2157a = false;
                c0028a.b = false;
                c0028a.f2158c = 176;
                c0028a.d = this.f15625h;
                c0028a.e = true;
                c0028a.f2159f = this.f15624g;
                C1497p c1497p = this.f15626i;
                c0028a.f2160g = c1497p;
                c0028a.f2162i = "auto-off";
                c0028a.f2163j = EffectController.q().l();
                E4.a aVarA = c0028a.a();
                Ib.i iVarA = i.a.a("key_capture");
                iVarA.a(aVarA);
                iVarA.d();
                Ib.i iVarA2 = i.a.a("M_panorama_");
                iVarA2.c(this.f15627j, "attr_stop_capture_mode");
                iVarA2.c(c1497p == null ? null : Integer.valueOf(c1497p.d), "attr_beauty_level");
                iVarA2.c("photo", "attr_mode");
                iVarA2.d();
            }
            return null;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // android.os.AsyncTask
        public final void onPostExecute(Integer num) {
            super.onPostExecute(num);
            C0642w1 c0642w1 = this.f15621a;
            if (c0642w1 != null) {
                ((WideSelfieModule) c0642w1.f417a).lambda$startSaveTask$3();
            }
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            super.onPreExecute();
            Log.w(WideSelfieModule.TAG, "onPreExecute", new Object[0]);
            O0 o0A = O0.a();
            if (o0A == null) {
                Log.w(WideSelfieModule.TAG, "onPreExecute recordState is null", new Object[0]);
            } else {
                o0A.B2(2);
            }
        }
    }

    public static class c extends C3.G {
        @Override // C3.G, P5.AbstractC0984a.e
        public final boolean b() {
            return super.b() && !((Boolean) c().map(new C0586l(12)).orElse(Boolean.FALSE)).booleanValue();
        }
    }

    private boolean checkData(byte[] bArr, int i10, int i11) {
        if (bArr == null) {
            Log.d(TAG, "checkData: data is null", new Object[0]);
            return false;
        }
        if (bArr.length * 2 == i10 * i11 * 3) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder("checkData: data invalid dataLen: ");
        androidx.concurrent.futures.a.h(sb2, bArr.length, " expected size: ", i10, " x ");
        sb2.append(i11);
        Log.d(TAG, sb2.toString(), new Object[0]);
        return false;
    }

    private void doLaterReleaseIfNeed() {
        K k10 = this.mCallback;
        if (k10 == null || !k10.isActivityPaused()) {
            return;
        }
        this.mCallback.a1();
        this.mCallback.sf(this, true);
    }

    private void initPreviewLayout() {
        if (this.mModuleStateMgr.w()) {
            this.mCallback.B().g(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
            w1 w1VarA = w1.a();
            if (w1VarA != null) {
                w1VarA.initPreviewLayout();
                w1VarA.m0();
            }
        }
    }

    private boolean isProcessingSaveTask() {
        b bVar = this.mSaveOutputImageTask;
        return (bVar == null || bVar.getStatus() == AsyncTask.Status.FINISHED) ? false : true;
    }

    private boolean isShootingTooShort() {
        return SystemClock.elapsedRealtime() - this.mShootingStartTime < 600;
    }

    private boolean isStitching() {
        J5.d dVar = this.mWideSelfEngine;
        return dVar != null && 8195 == dVar.f3881f.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyFirstFrameArrived$5() {
        updatePreferenceTrampoline(X.j.f10003w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onPreviewUpdate$0(Bitmap bitmap, Rect rect, Rect rect2) {
        w1 w1VarA = w1.a();
        if (w1VarA != null) {
            w1VarA.Bh(bitmap, rect, rect2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startSaveTask$3() {
        LogK.i(TAG, "onSaveCompleted");
        if (this.mShowWarningToast) {
            b4.b(Global.getContext(), this.mToastOffsetY, Global.getApplication().getResources().getString(R.string.gxa));
        }
        onSaveFinish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startSaveTask$4(e1 e1Var) {
        e1Var.showTopBar(true, new int[0]);
    }

    private void onSaveFinish() {
        Log.d(TAG, "onSaveFinish E", new Object[0]);
        if (!this.mModuleStateMgr.w() || this.mCameraManager.r() == null) {
            return;
        }
        enableCameraControls(true);
        if (this.mCameraManager.n()) {
            this.mCameraManager.N().d(false);
        }
        if (this.mCameraManager.O()) {
            this.mCameraManager.N().i(false);
        }
        this.mCameraManager.N().I(this.mTargetFocusMode);
        startPreview();
        O0 o0A = O0.a();
        if (o0A != null) {
            o0A.xg();
        }
        Log.d(TAG, "onSaveFinish X", new Object[0]);
    }

    private void setupCaptureParams() {
        if (this.mCameraManager.r() == null) {
            LogK.e(TAG, "camera device is not ready");
            return;
        }
        this.mCameraManager.N().I(this.mTargetFocusMode);
        this.mCameraManager.N().e0(1.0f);
        this.mCameraManager.r().C0(0);
        String strB = com.android.camera.data.data.o.b();
        this.mCameraManager.N().n(Integer.valueOf(strB).intValue());
        Log.d(TAG, "antiBanding=" + strB, new Object[0]);
        this.mCameraManager.N().D(isZslPreferred());
        this.mCameraManager.N().C(false);
    }

    private void startPreviewSession() {
        if (this.mCameraManager.r() == null) {
            Log.e(TAG, "startPreview: camera has been closed", new Object[0]);
            return;
        }
        this.mCameraManager.N().R(this.mCameraManager.L());
        this.mCameraManager.r().v0(this.mCameraManager.L());
        this.mCameraManager.r().O0(this.mCameraManager.o0());
        this.mCameraManager.r().N0(3);
        this.mCameraManager.r().M0(35);
        this.mModuleStateMgr.n(this.mCallback.h0());
        this.mCameraManager.r().d1(this.mCallback.getSurfaceTexture().a(), !C3594c.f29863i ? 1 : 0, null, this.mOperatingMode, false, this);
    }

    @UiThread
    private void startSaveTask(byte[] bArr, int i10, int i11, int i12) {
        byte[] bArr2;
        int width;
        int height;
        boolean z4;
        Log.v(TAG, "startSaveTask stitchResult " + i12);
        keepScreenOnAwhile();
        synchronized (this.mCameraManager.N0()) {
            try {
                if (this.mCameraManager.r() != null) {
                    this.mCameraManager.r().e();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.mShowWarningToast) {
            bArr2 = this.mFirstFrameNv21Data;
            width = this.mCameraManager.o0().getWidth();
            height = this.mCameraManager.o0().getHeight();
            z4 = true;
        } else {
            bArr2 = bArr;
            width = i10;
            height = i11;
            z4 = false;
        }
        b bVar = new b(this.mCallback, DateFormat.format(this.mFileNameTemplate, System.currentTimeMillis()).toString(), bArr2, width, height, this.mModuleIndex, z4, this.mJpegRotation, this.mCameraManager.getActualCameraId(), this.mModuleStateMgr.t(), this.mBeautyValues, this.mStopCaptureMode, new C0642w1(this));
        this.mSaveOutputImageTask = bVar;
        bVar.execute(new Void[0]);
        this.mIsPrepareSaveTask = false;
        e1.impl().ifPresent(new a2.i(15));
    }

    private void startWideSelfieShooting() {
        int i10;
        this.mShowWarningToast = false;
        this.mFirstFrameNv21Data = null;
        this.mCaptureOrientation = ((C3305a) this.mAppStateMgr).f28147c;
        this.mActivityRotation = getDisplayRotation();
        if (C3290b.U() || C3290b.N() || C3290b.P()) {
            this.mJpegRotation = Ag.c.u(this.mCameraManager.G0(), (360 - this.mActivityRotation) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY, 90);
        } else {
            this.mJpegRotation = Ag.c.u(this.mCameraManager.G0(), this.mCaptureOrientation, 90);
        }
        LogK.v(TAG, "startWideSelfieShooting mJpegRotation = " + this.mJpegRotation);
        this.mIsShooting = true;
        this.mIsBurstSequenceEnd = false;
        this.mLastVibratorProgress = -1;
        this.mLastMoveDirection = -1;
        this.mMaxMoveWidth = 0;
        lockScreenOrientation(true);
        O0 o0A = O0.a();
        o0A.le(this);
        J5.d dVar = this.mWideSelfEngine;
        dVar.f3880c = this.mJpegRotation;
        Log.d("WideSelfieEngine", "startCapture orientation = " + dVar.f3880c, new Object[0]);
        AwsInitParameter defaultInitParams = AwsInitParameter.getDefaultInitParams(dVar.f3882g, dVar.f3883h, ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_NV21, dVar.f3880c);
        dVar.f3899x = C3290b.U() || C3290b.N() || C3290b.P();
        J5.b bVarA = J5.b.a(dVar.f3879a);
        if (dVar.f3880c % 180 == 90) {
            int i11 = dVar.f3883h;
            int i12 = dVar.f3889n;
            i10 = (i11 * i12) / bVarA.f3867a;
            int i13 = (i12 - dVar.f3888m) / 2;
            dVar.f3890o = new Rect(0, i13, dVar.f3887l, dVar.f3888m + i13);
        } else {
            int i14 = dVar.f3882g;
            int i15 = bVarA.f3870g;
            i10 = ((i15 - 2) * i14) / bVarA.b;
            if (dVar.f3899x) {
                int i16 = (i15 - dVar.f3887l) / 2;
                dVar.f3890o = new Rect(i16, 0, dVar.f3887l + i16, dVar.f3888m);
            } else {
                int i17 = (dVar.f3889n - dVar.f3888m) / 2;
                dVar.f3890o = new Rect(0, i17, dVar.f3887l, dVar.f3888m + i17);
            }
        }
        defaultInitParams.maxResultWidth = i10;
        defaultInitParams.progressBarThumbHeight = dVar.f3880c % 180 == 90 ? dVar.f3887l : dVar.f3888m;
        defaultInitParams.thumbnailWidth = 480;
        defaultInitParams.thumbnailHeight = CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        defaultInitParams.guideStopBarThumbHeight = 0;
        defaultInitParams.cameraViewAngleForWidth = dVar.f3886k.getWidth();
        defaultInitParams.cameraViewAngleForHeight = dVar.f3886k.getHeight();
        Locale locale = Locale.US;
        int i18 = defaultInitParams.progressBarThumbHeight;
        int i19 = defaultInitParams.thumbnailWidth;
        int i20 = defaultInitParams.thumbnailHeight;
        int i21 = defaultInitParams.guideStopBarThumbHeight;
        StringBuilder sbB = C0589l2.b(i10, i18, "startCapture maxResultWidth = ", ", progressBarThumbHeight = ", ", thumbnailWidth = ");
        androidx.concurrent.futures.a.h(sbB, i19, ", thumbnailHeight = ", i20, ",  guideStopBarThumbHeight = ");
        sbB.append(i21);
        Log.d("WideSelfieEngine", sbB.toString(), new Object[0]);
        int iInit = WideSelfieEngine.getSingleInstance().init(defaultInitParams);
        dVar.f3894s = true;
        Log.d("WideSelfieEngine", C0644w3.i("WideSelfieEngine init, result = ", iInit), new Object[0]);
        WideSelfieEngine.getSingleInstance().setOnCallback(dVar.f3900y);
        dVar.f3881f.set(8194);
        synchronized (this.mCameraManager.N0()) {
            try {
                if (this.mCameraManager.n()) {
                    this.mCameraManager.N().d(true);
                }
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.G1() && this.mCameraManager.O()) {
                    this.mCameraManager.N().i(true);
                }
                this.mCameraManager.N().f6521a.f6653a = q3.b.j().f27599a.c();
                this.mCameraManager.N().I(1);
                this.mCameraManager.N().D(isZslPreferred());
                P5.H h10 = this.mCameraManager.N().f6521a;
                if (h10.f6719o1) {
                    h10.f6719o1 = false;
                }
                this.mCameraManager.N().W(3);
                this.mCameraManager.r().f(-1, new a(), null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        o0A.onStart();
        keepScreenOn();
        AutoLockManager.a().c();
    }

    private void stopWideSelfieShooting(boolean z4, boolean z7, String str) {
        if (!this.mIsShooting) {
            Log.w(TAG, "stopWideSelfieShooting return, is not shooting", new Object[0]);
            return;
        }
        LogK.i(TAG, "stopWideSelfieShooting");
        J5.d dVar = this.mWideSelfEngine;
        dVar.getClass();
        Log.d("WideSelfieEngine", "stopCapture E", new Object[0]);
        if (!dVar.f3895t) {
            Log.w("WideSelfieEngine", "stopCapture failed, can't stop", new Object[0]);
        } else {
            if (dVar.f3881f.compareAndSet(8194, 8195)) {
                Log.d("WideSelfieEngine", "stopCapture X", new Object[0]);
                this.mIsPrepareSaveTask = true;
                this.mIsShooting = false;
                this.mRequestStop = false;
                this.mShowWarningToast = z7;
                this.mStopCaptureMode = str;
                if (z4) {
                    J5.a aVarA = J5.a.a(Global.getApplication());
                    aVarA.f3865a.vibrate(aVarA.b);
                }
                playCameraSound(3);
                lockScreenOrientation(false);
                return;
            }
            Log.w("WideSelfieEngine", "stopCapture failed, error state", new Object[0]);
        }
        this.mRequestStop = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:5:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void updateHorizontalHintText(w1 w1Var, int i10) {
        int i11 = this.mActivityRotation;
        int i12 = R.string.gxe;
        if (i11 == 270) {
            if (i10 == 1) {
                i12 = R.string.gxf;
            } else if (i10 != 0) {
                i12 = 0;
            }
        } else if (i10 != 1) {
            if (i10 == 0) {
            }
        }
        if (i12 != 0) {
            w1Var.od(i12);
        }
    }

    private void updatePictureAndPreviewSize() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        List<Size> listB0 = capabilities.b0(35, capabilities.b);
        boolean z4 = C3593b.f29847h;
        C0649x3.g(listB0, 0, C3593b.C0436b.f29857a.e.m1(), 176, this.mCameraManager.G0(), this.mCameraManager.getCapabilities());
        Size sizeC = C0649x3.c(this.mModuleIndex, C0649x3.f426a);
        C0996g capabilities2 = this.mCameraManager.getCapabilities();
        List listC0 = capabilities2.c0(capabilities2.b, SurfaceTexture.class);
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        interfaceC3314j.p0(C3470n.d(this.mModuleIndex, interfaceC3314j.G0(), listC0, com.android.camera.data.data.h.I(sizeC.getWidth(), sizeC.getHeight(), this.mCameraManager.getCapabilities()), null, false));
        this.mCameraManager.Y(sizeC);
        LogK.i(TAG, "pictureSize= " + sizeC.getWidth() + "X" + sizeC.getHeight() + " previewSize=" + this.mCameraManager.L().getWidth() + "X" + this.mCameraManager.L().getHeight());
        updateCameraScreenNailSize(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
    }

    private void updateThumbBackgroudLayout(w1 w1Var, boolean z4, int i10, int i11, Point point) {
        if (this.mJpegRotation % 180 == 90 || z4) {
            int iMax = Math.max(this.mMaxMoveWidth, Math.abs(point.y));
            this.mMaxMoveWidth = iMax;
            boolean z7 = i11 == 50 || i11 == 100;
            if (!z7 && this.mLastMoveDirection == 1 && i10 == 0) {
                w1Var.S5(this.MOVE_DISTANCE - iMax, false, true);
                return;
            } else {
                if (!z7 && this.mLastMoveDirection == 0 && i10 == 1) {
                    w1Var.S5(this.MOVE_DISTANCE - iMax, false, false);
                    return;
                }
                return;
            }
        }
        int iMax2 = Math.max(this.mMaxMoveWidth, Math.abs(point.x));
        this.mMaxMoveWidth = iMax2;
        boolean z10 = i11 == 50 || i11 == 100;
        if (!z10 && this.mLastMoveDirection == 1 && i10 == 0) {
            w1Var.S5(this.MOVE_DISTANCE_VERTICAL - iMax2, true, true);
        } else if (!z10 && this.mLastMoveDirection == 0 && i10 == 1) {
            w1Var.S5(this.MOVE_DISTANCE_VERTICAL - iMax2, true, false);
        }
    }

    private void updateVerticalHintText(w1 w1Var, int i10) {
        int i11 = i10 < 0 ? R.string.gxd : R.string.gxc;
        if (i11 != 0) {
            if (!this.mIsContinuousVibratoring) {
                J5.a aVarA = J5.a.a(Global.getContext());
                aVarA.f3865a.vibrate(aVarA.b);
                this.mIsContinuousVibratoring = true;
            }
            w1Var.od(i11);
        }
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean canDragOutSuspendButton() {
        return false;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkDragBurstEnable(float f10, float f11, boolean z4) {
        return false;
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkSnapClickValid() {
        return true;
    }

    @Override // com.android.camera.module.BaseModule
    public void closeCamera() {
        Log.d(TAG, "closeCamera: start", new Object[0]);
        synchronized (this.mCameraManager.N0()) {
            try {
                this.mCameraManager.j(0);
                if (this.mCameraManager.r() != null) {
                    this.mCameraManager.r().b = null;
                    this.mCameraManager.r().l1(true);
                    this.mCameraManager.R0(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.d(TAG, "closeCamera: end", new Object[0]);
    }

    @Override // com.android.camera.module.BaseModule
    public boolean consumePreference(int i10) {
        if (i10 == 1) {
            updatePictureAndPreviewSize();
        } else if (i10 == 32) {
            setupCaptureParams();
        } else if (i10 == 55) {
            updateModuleRelated();
        } else if (i10 == 66) {
            updateThermalLevel();
        } else if (i10 == 95) {
            initializeMetaDataCallback(this);
        } else if (i10 == 139) {
            updateOpMode();
        } else {
            if (i10 != 51966) {
                return super.consumePreference(i10);
            }
            updateSessionParams();
        }
        return true;
    }

    @Override // com.android.camera.module.BaseModule
    public AbstractC0984a.e genFaceDetectionCallback() {
        return new c(this);
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getCaptureStartTime() {
        return -1L;
    }

    @Override // com.android.camera.module.BaseModule
    @NonNull
    public a.j getColorSpaceDescriptionInner() {
        return getTexP3DpyP3ColorSpaceDescription();
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getDismissPureBlurDelayTime() {
        return 0L;
    }

    @Override // com.android.camera.module.J
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ c1.o getModuleDeviceParam() {
        return null;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean handleMessage(int i10, @NonNull Message message) {
        if (i10 == 3) {
            getWindowOpt().ifPresent(new Qc.c(27));
            return true;
        }
        if (i10 == 17) {
            this.mHandler.removeMessages(17);
            this.mHandler.removeMessages(3);
            getWindowOpt().ifPresent(new V1.v(25));
            this.mHandler.sendEmptyMessageDelayed(3, getScreenDelay());
            return true;
        }
        if (i10 == 51) {
            onCameraOpenedFail();
            return true;
        }
        if (i10 != 9) {
            if (i10 != 10) {
                return super.handleMessage(i10, message);
            }
            this.mCameraManager.E0();
            onCameraException();
            return true;
        }
        initPreviewLayout();
        this.mCallback.B().g(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
        J5.d dVar = this.mWideSelfEngine;
        int width = this.mCameraManager.L().getWidth();
        int height = this.mCameraManager.L().getHeight();
        int width2 = this.mCameraManager.o0().getWidth();
        int height2 = this.mCameraManager.o0().getHeight();
        dVar.getClass();
        if (TextUtils.isEmpty(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            return true;
        }
        dVar.f3884i = width;
        dVar.f3885j = height;
        dVar.f3882g = width2;
        dVar.f3883h = height2;
        Context context = dVar.f3879a;
        float dimensionPixelSize = width / context.getResources().getDimensionPixelSize(R.dimen.e0f);
        dVar.f3887l = (int) (dVar.f3884i / dimensionPixelSize);
        dVar.f3888m = (int) (dVar.f3885j / dimensionPixelSize);
        Log.d("WideSelfieEngine", "mFullImageWidth = " + dVar.f3882g + ", mFullImageHeight = " + dVar.f3883h, new Object[0]);
        try {
            dVar.f3886k = J5.d.a(((CameraManager) context.getSystemService("camera")).getCameraCharacteristics(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE));
            return true;
        } catch (CameraAccessException e) {
            Log.w("WideSelfieEngine", e);
            return true;
        }
    }

    @Override // V3.R0, com.android.camera.module.J
    public boolean isDoingAction() {
        return !(this.mIsShooting || this.mIsBurstSequenceEnd) || this.mIsPrepareSaveTask || isProcessingSaveTask() || isStitching();
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isDolbyVisionPreview() {
        return false;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isDownCapturing() {
        return false;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isPrepareRecording() {
        return false;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isPurePreview() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, V3.R0, com.android.camera.module.J, fb.InterfaceC2586a
    public boolean isRecording() {
        return this.mIsShooting || this.mIsPrepareSaveTask;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isRecordingPaused() {
        return false;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public boolean isZoomEnabled() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean isZslPreferred() {
        return !C3594c.f29863i;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void keepScreenOn() {
        this.mHandler.removeMessages(17);
        this.mHandler.removeMessages(3);
        getWindowOpt().ifPresent(new com.android.camera.features.mode.capture.j(16));
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void keepScreenOnAwhile() {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(17, 1000L);
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @SuppressLint({"WrongConstant"})
    public void notifyFirstFrameArrived(int i10) {
        super.notifyFirstFrameArrived(i10);
        Bg.l.u(CameraSchedulers.sASDScheduler, new RunnableC0650y(this, 20));
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onActionStop() {
        if (this.mIsShooting) {
            O0 o0A = O0.a();
            if (o0A != null) {
                o0A.onFinish();
            }
            playCameraSound(3);
            stopWideSelfieShooting(false, false, "stop_capture_on_home_or_back");
        }
        doLaterReleaseIfNeed();
    }

    @Override // com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        int i10 = J5.b.a(Global.getContext()).f3867a;
        this.mStillPreviewWidth = i10;
        this.OFFSET_X_HINT_THRESHOLD = 0;
        this.OFFSET_Y_HINT_THRESHOLD = i10 / 4;
        this.OFFSET_X_STOP_CAPTURE_THRESHOLD = i10 / 3;
        this.OFFSET_VERTICAL_X_STOP_CAPTURE_THRESHOLD = Math.max(i10 / 5, 36);
        this.OFFSET_Y_STOP_CAPTURE_THRESHOLD = this.mStillPreviewWidth / 2;
        this.mToastOffsetY = Global.getContext().getResources().getDimensionPixelOffset(R.dimen.e0p);
        this.MOVE_DISTANCE = (J5.b.a(Global.getContext()).f3868c - J5.b.a(Global.getContext()).f3867a) / 2;
        this.MOVE_DISTANCE_VERTICAL = (J5.b.a(Global.getContext()).f3870g - J5.b.a(Global.getContext()).b) / 2;
        Log.d(TAG, "MOVE_DISTANCE " + this.MOVE_DISTANCE + ", MOVE_DISTANCE_VERTICAL =  " + this.MOVE_DISTANCE_VERTICAL, new Object[0]);
        this.mSensorOrientation = C0998h.U(this.mCameraManager.getCapabilities());
        this.mWideSelfEngine = new J5.d(Global.getContext(), this.mSensorOrientation, this);
        EffectController.q().L(P0.d.f6479w);
        onCameraOpened();
        this.mFileNameTemplate = Global.getContext().getString(R.string.g2q);
        keepScreenOnAwhile();
        J5.d dVar = this.mWideSelfEngine;
        if (dVar.f3896u) {
            return;
        }
        dVar.f3891p.registerListener(dVar.f3878A, dVar.f3892q, 10000, dVar.f3898w);
        dVar.f3896u = true;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onBackPressed() {
        if (!this.mIsShooting) {
            return super.onBackPressed();
        }
        if (!isProcessingSaveTask()) {
            playCameraSound(3);
            stopWideSelfieShooting(true, false, "stop_capture_on_home_or_back");
        }
        return true;
    }

    public void onCameraOpened() {
        checkDisplayOrientation();
        updatePreferenceTrampoline(X.j.f10001u);
        startPreviewSession();
        this.mHandler.sendEmptyMessage(9);
        Log.v(TAG, "SetupCameraThread done");
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onCameraPickerClicked(View view) {
        return false;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ void onFocusSnapCanceled() {
    }

    @Override // com.android.camera.module.BaseModule
    public void onInactive() {
        super.onInactive();
        this.mHandler.removeCallbacksAndMessages(null);
        closeCamera();
        resetScreenOn();
        J5.d dVar = this.mWideSelfEngine;
        if (dVar.f3896u) {
            dVar.f3891p.unregisterListener(dVar.f3878A);
            dVar.f3896u = false;
        }
        abandonModuleCallback();
        J5.d dVar2 = this.mWideSelfEngine;
        dVar2.getClass();
        Log.d("WideSelfieEngine", "onDestroy", new Object[0]);
        d.a aVar = dVar2.f3901z;
        aVar.removeMessages(1);
        aVar.removeMessages(0);
        HandlerThread handlerThread = dVar2.f3897v;
        if (handlerThread != null) {
            handlerThread.quit();
            dVar2.f3897v = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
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
        if (i10 != 27 && i10 != 66) {
            if (i10 != 87 && i10 != 88) {
                switch (i10) {
                    case 23:
                        if (keyEvent.getRepeatCount() == 0) {
                            onShutterButtonClick(50);
                            return true;
                        }
                        break;
                }
            } else {
                if (handleVolumeKeyEvent(i10 == 24 || i10 == 88, true, keyEvent, keyEvent.getDevice() != null ? keyEvent.getDevice().isExternal() : false)) {
                    return true;
                }
            }
        } else if (keyEvent.getRepeatCount() == 0) {
            performKeyClicked(parseKeyCameraTriggerMode(keyEvent), Global.getContext().getString(R.string.gc9), keyEvent, true);
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.mModuleStateMgr.isPaused()) {
            return true;
        }
        if (i10 != 4) {
            if (i10 == 27 || i10 == 66) {
                return true;
            }
        } else if (InterfaceC1072h.a().s1()) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onLayoutModeChanged(k3.g gVar, k3.g gVar2) {
        super.onLayoutModeChanged(gVar, gVar2);
        if (isRecording()) {
            stopWideSelfieShooting(false, true, "stop_capture_out_of_range");
        }
    }

    @Override // J5.d.InterfaceC0053d
    @UiThread
    public void onMove(boolean z4, int i10, int i11, Point point, Point point2, boolean z7) {
        w1 w1VarA = w1.a();
        if (w1VarA == null) {
            J5.a.a(Global.getApplication()).f3865a.cancel();
            return;
        }
        int i12 = point.x;
        int i13 = point.y;
        int i14 = this.mJpegRotation % 180 == 90 ? this.OFFSET_X_STOP_CAPTURE_THRESHOLD : this.OFFSET_VERTICAL_X_STOP_CAPTURE_THRESHOLD;
        boolean z10 = Math.abs(i13) >= this.OFFSET_Y_STOP_CAPTURE_THRESHOLD;
        boolean z11 = Math.abs(i12) >= i14;
        if (z7 || z11 || z10) {
            String str = z11 ? "stop_capture_horizontal_out" : z10 ? "stop_capture_vertical_out" : "stop_capture_fill_preview";
            Log.w(TAG, A.O.b("stop shooting completed = ", z7), new Object[0]);
            stopWideSelfieShooting(true, false, str);
            return;
        }
        if (Math.abs(i13) >= this.OFFSET_Y_HINT_THRESHOLD) {
            updateVerticalHintText(w1VarA, i13);
            return;
        }
        if (this.mIsContinuousVibratoring) {
            J5.a.a(Global.getContext()).f3865a.cancel();
            this.mIsContinuousVibratoring = false;
        }
        if (i10 == -1) {
            w1VarA.od(R.string.gxb);
            return;
        }
        if ((i11 == 50 || i11 == 100) && this.mLastVibratorProgress != i11) {
            J5.a aVarA = J5.a.a(Global.getContext());
            aVarA.f3865a.vibrate(aVarA.b);
            this.mLastVibratorProgress = i11;
        }
        updateThumbBackgroudLayout(w1VarA, z4, i10, i11, point2);
        this.mLastMoveDirection = i10;
        updateHorizontalHintText(w1VarA, i10);
    }

    @Override // J5.d.InterfaceC0053d
    public void onNv21Available(byte[] bArr, int i10, int i11, int i12) {
        Log.d(TAG, "onNv21Available", new Object[0]);
        startSaveTask(bArr, i10, i11, i12);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onOrientationChanged(int i10, int i11, int i12) {
        super.onOrientationChanged(i10, i11, i12);
        if (this.mIsShooting) {
            if (!this.mRequestStop) {
                int iAbs = Math.abs(this.mCaptureOrientation - i12);
                if (iAbs > 180) {
                    iAbs = 360 - iAbs;
                }
                if (iAbs < 60) {
                    return;
                }
                StringBuilder sb2 = new StringBuilder("onOrientationChanged stop shooting mCaptureOrientation ");
                androidx.concurrent.futures.a.h(sb2, this.mCaptureOrientation, ", orientation = ", i10, ", realTimeOrientation = ");
                sb2.append(i12);
                Log.w(TAG, sb2.toString(), new Object[0]);
            }
            stopWideSelfieShooting(false, true, "stop_capture_rotate_out");
        }
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onPreviewLayoutChanged(Rect rect, int i10) {
        this.mCallback.v9(i10, rect);
    }

    @Override // P5.AbstractC0984a.d
    @JacocoForceIgnore
    public void onPreviewSessionClosed(CameraCaptureSession cameraCaptureSession) {
    }

    @Override // P5.AbstractC0984a.d
    @JacocoForceIgnore
    public void onPreviewSessionFailed(CameraCaptureSession cameraCaptureSession) {
        if (isTextureExpired() && this.mCallback.na()) {
            Log.d(TAG, "sessionFailed due to surfaceTexture expired, retry", new Object[0]);
        } else {
            this.mHandler.sendEmptyMessage(51);
        }
    }

    @Override // P5.AbstractC0984a.d
    public void onPreviewSessionSuccess(CameraCaptureSession cameraCaptureSession) {
        if (cameraCaptureSession == null || !this.mModuleStateMgr.w()) {
            return;
        }
        this.mCameraManager.j(1);
        updatePreferenceInWorkThread(X.j.f10002v);
    }

    @Override // J5.d.InterfaceC0053d
    public void onPreviewUpdate(boolean z4, byte[] bArr, int i10, int i11, Rect rect, Rect rect2) {
        if (checkData(bArr, i10, i11)) {
            byte[] bArrA = Jpeg.a(bArr, i10, i11, 90);
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrA, 0, bArrA.length);
            int iAbs = z4 ? Math.abs(90 - this.mActivityRotation) : (360 - this.mSensorOrientation) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
            Log.d(TAG, C0644w3.i("onPreviewUpdate: rotateDegree=", iAbs), new Object[0]);
            this.mHandler.post(new h0(C1115e.h(iAbs, bitmapDecodeByteArray), rect, rect2, 0));
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onRenderRequested() {
        w1 w1VarA = w1.a();
        if (w1VarA != null) {
            w1VarA.requestRender();
        }
    }

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public void onReviewCancelClicked() {
    }

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public void onReviewDoneClicked() {
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public void onShineChanged(int i10) {
        if (i10 == 239) {
            updatePreferenceInWorkThread(13);
        } else if (i10 != 246) {
            Log.w(TAG, C0644w3.i("onShineChanged configItem error ", i10), new Object[0]);
        }
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // V3.InterfaceC1088p
    public boolean onShutterButtonClick(int i10) {
        if (this.mModuleStateMgr.isPaused() || this.mCameraManager.D() == 0 || isIgnoreTouchEvent()) {
            return false;
        }
        if (isDoingAction()) {
            Log.w(TAG, "onShutterButtonClick return, isDoingAction", new Object[0]);
            return false;
        }
        LogU.i(TAG, "onShutterButtonClick");
        Locale locale = Locale.ENGLISH;
        LogK.i(TAG, "onShutterButtonClick mode = " + i10);
        this.mModuleStateMgr.q(i10);
        if (!this.mIsShooting) {
            this.mCallback.U7();
            if (l4.C.q()) {
                O0.a().Ye();
                Log.w(TAG, "onShutterButtonClick return, isLowStorageAtLastPoint", new Object[0]);
                return false;
            }
            playCameraSound(2);
            LogU.i(TAG, "onShutterButtonClick startWideSelfieShooting");
            startWideSelfieShooting();
            this.mShootingStartTime = SystemClock.elapsedRealtime();
        } else {
            if (isShootingTooShort()) {
                Log.w(TAG, "shooting is too short, ignore this click", new Object[0]);
                return false;
            }
            LogU.i(TAG, "onShutterButtonClick stopWideSelfieShooting");
            stopWideSelfieShooting(true, false, "stop_capture_on_shutter_button");
        }
        return true;
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonFocus(boolean z4, int i10) {
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onShutterButtonLongClick() {
        return false;
    }

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public void onShutterButtonLongClickCancel(boolean z4) {
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onShutterDragging() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onSingleTapUp(int i10, int i11, boolean z4) {
        if (this.mModuleStateMgr.isPaused() || this.mCameraManager.r() == null || hasCameraException() || !this.mCameraManager.r().Z() || !this.mCameraManager.i0() || handleBackStackFromTapDown(i10, i11)) {
            return;
        }
        InterfaceC1087o0.impl().ifPresent(new V1.x(22));
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void onThermalConstrained() {
        super.onThermalConstrained();
        if (this.mIsShooting) {
            if (isShootingTooShort()) {
                Log.w(TAG, "shooting is too short, ignore this click", new Object[0]);
            } else {
                stopWideSelfieShooting(true, false, "stop_capture_on_shutter_button");
            }
        }
    }

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public void onThumbnailClicked(View view) {
        if (this.mModuleStateMgr.isPaused() || isProcessingSaveTask()) {
            return;
        }
        gotoGallery(false);
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onUserInteraction() {
        super.onUserInteraction();
        if (this.mModuleStateMgr.isPaused() || this.mIsShooting) {
            return;
        }
        keepScreenOnAwhile();
    }

    @Override // F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // J5.d.InterfaceC0053d
    public void onWideSelfCompleted() {
        Log.d(TAG, "onWideSelfCompleted", new Object[0]);
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void pausePreview() {
        Log.v(TAG, "pausePreview");
        this.mCameraManager.r().j0();
        this.mCameraManager.j(0);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void performKeyClicked(int i10, String str, KeyEvent keyEvent, boolean z4) {
        if (!isModeEditing() && keyEvent.getRepeatCount() == 0 && z4) {
            trackKeyShutterEvent(keyEvent, false, i10);
            onShutterButtonClick(i10);
        }
    }

    public /* bridge */ /* synthetic */ void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void registerProtocol() {
        super.registerProtocol();
        S3.g gVar = g.a.f8386a;
        gVar.a(InterfaceC1088p.class, this);
        gVar.a(R0.class, this);
        getModuleCallback().H4().d(V3.B.class, F0.class, O0.class);
    }

    @Override // com.android.camera.module.BaseModule
    public void resetScreenOn() {
        this.mHandler.removeMessages(17);
        this.mHandler.removeMessages(3);
    }

    @Override // com.android.camera.module.BaseModule
    public void resumePreview() {
        Log.v(TAG, "resumePreview");
        this.mCameraManager.r().q0();
        this.mCameraManager.j(1);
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
            C0624s3.a().d(2, 3);
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean shouldReleaseLater() {
        return isRecording();
    }

    public void startPreview() {
        synchronized (this.mCameraManager.N0()) {
            try {
                checkDisplayOrientation();
                if (this.mCameraManager.n()) {
                    this.mCameraManager.N().d(false);
                }
                if (this.mCameraManager.O()) {
                    this.mCameraManager.N().i(false);
                }
                this.mCameraManager.N().I(this.mTargetFocusMode);
                resumePreview();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.android.camera.module.J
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

    @Override // com.android.camera.module.BaseModule, S3.a
    public void unRegisterProtocol() {
        super.unRegisterProtocol();
        S3.g gVar = g.a.f8386a;
        gVar.b(InterfaceC1088p.class, this);
        gVar.b(R0.class, this);
        K k10 = this.mCallback;
        if (k10 != null) {
            k10.H4().c();
        }
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateSATZooming(int i10) {
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }
}
