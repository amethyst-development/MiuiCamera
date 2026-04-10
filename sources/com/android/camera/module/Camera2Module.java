package com.android.camera.module;

import A.A1;
import A.B2;
import A.C0;
import A.C0542c0;
import A.C0548d1;
import A.C0550d3;
import A.C0561g;
import A.C0564g2;
import A.C0576j;
import A.C0589l2;
import A.C0593m1;
import A.C0594m2;
import A.C0597n0;
import A.C0598n1;
import A.C0611q;
import A.C0624s3;
import A.C0629t3;
import A.C0644w3;
import A.C0649x3;
import A.D1;
import A.E1;
import A.M2;
import A.N2;
import A.R2;
import A.RunnableC0567h0;
import A.RunnableC0571i;
import A.RunnableC0578j1;
import A.RunnableC0615q3;
import A.RunnableC0616r0;
import A.RunnableC0640w;
import A.RunnableC0648x2;
import A.S3;
import A.W2;
import A.W3;
import A3.C0665b0;
import A3.C0713o;
import A3.C0714o0;
import A3.C0745z;
import A3.C2;
import A3.H0;
import A3.Y1;
import C3.C0773a;
import C3.C0780h;
import C3.C0781i;
import C3.C0793v;
import C3.n0;
import C3.o0;
import C3.r0;
import C3.w0;
import C3.z0;
import Ge.a;
import L0.C0919k;
import L3.f;
import O0.a;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import P5.C1006l;
import P5.C1008m;
import P5.C1010n;
import P5.C1012o;
import P5.C1021t;
import P5.C1023u;
import P5.C1027w;
import P5.C1031y;
import P5.W0;
import P5.X0;
import P5.a1;
import P9.n;
import S3.g;
import V3.D0;
import V3.F0;
import V3.InterfaceC1060b;
import V3.InterfaceC1064d;
import V3.InterfaceC1069f0;
import V3.InterfaceC1072h;
import V3.InterfaceC1073h0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1098u0;
import V3.InterfaceC1108z0;
import V3.O0;
import V3.P0;
import V3.R0;
import V3.b1;
import V3.c1;
import V3.f1;
import V3.i1;
import V9.a;
import X6.o;
import Xb.C1113c;
import Xb.C1114d;
import Xb.C1115e;
import Xb.C1116f;
import a6.C1164c;
import aa.C1172c;
import ab.C1176d;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.SensorEvent;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.location.Location;
import android.media.Image;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Range;
import android.util.Size;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import b0.A0;
import b0.B0;
import b0.C1284B;
import b0.C1285C;
import b0.C1289b0;
import b0.C1293d0;
import b3.C1345e;
import ba.AbstractC1364a;
import ba.d;
import cc.C1439d;
import com.android.camera.AutoLockManager;
import com.android.camera.BatteryDetector;
import com.android.camera.R;
import com.android.camera.SensorStateManager;
import com.android.camera.ThermalDetector;
import com.android.camera.b;
import com.android.camera.data.data.runing.ComponentRunningTiltValue;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.fragment.top.C1528o;
import com.android.camera.guide.DualScreenManager;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogK;
import com.android.camera.log.LogP;
import com.android.camera.module.Camera2Module;
import com.android.camera.saliencychecker.SaliencyChecker;
import com.android.camera.ui.suspendshutter.V9SuspendShutterButton;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.bean.CloudWmAttribute;
import com.xiaomi.camera.cloudfilter.constant.CameraType;
import com.xiaomi.camera.mivi.ImagePoolAdapter;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.module.PhotoBase;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.engine.BufferFormat;
import com.xiaomi.engine.GraphDescriptorBean;
import com.xiaomi.idm.api.IDMServer;
import com.xiaomi.onetrack.util.ab;
import d6.C2215h;
import dalvik.system.VMRuntime;
import defpackage.C0491;
import e6.C2260d;
import e6.C2261e;
import e6.i;
import e6.l;
import f0.C2290C;
import f0.C2300b;
import f0.j0;
import f0.l0;
import f0.q0;
import f0.t0;
import f0.u0;
import f8.C2346a;
import f8.C2347b;
import fb.InterfaceC2586a;
import g0.C2619b;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import j0.C2784a;
import j6.C2796a;
import j6.C2801f;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import k2.C2831d;
import kotlin.jvm.internal.l;
import l2.C2863a;
import l4.C2877d;
import l4.h;
import l5.C2883c;
import lb.InterfaceC2898a;
import lf.InterfaceC2906a;
import ma.C2972a;
import n9.C3012E;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q3.b;
import q5.InterfaceC3182c;
import r9.C3231b;
import s0.C3290b;
import s0.C3294f;
import s3.C3305a;
import s3.C3308d;
import s3.InterfaceC3306b;
import s3.InterfaceC3310f;
import s3.InterfaceC3311g;
import s3.InterfaceC3314j;
import v3.C3449A;
import v3.C3451C;
import v3.C3452D;
import v3.C3458b;
import v3.C3459c;
import v3.C3460d;
import v3.C3461e;
import v3.C3462f;
import v3.C3464h;
import v3.C3470n;
import v3.C3471o;
import v3.C3472p;
import v3.C3473q;
import v3.C3477u;
import v3.C3477u.a;
import v3.C3477u.b;
import v3.C3479w;
import v3.C3480x;
import v3.RunnableC3478v;
import v4.C3483a;
import v9.C3497a;
import w3.C3581a;
import w7.C3593b;
import w7.C3594c;
import x3.C3618d;
import y3.C3655a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Camera2Module extends PhotoBase implements InterfaceC2586a {
    private static final boolean DEBUG_LUT = Wb.f.c("camera.preview.debug.lut", false);
    private static final int MOTOR_SOUND_PLAY_DELAY_TIME = 400;
    public static final int PSI_STRESS_B2Y = 10;
    private static final String TAG = "Camera2Module";
    private boolean isRemoteCapture;
    private String mAiCompositionInfo;
    protected C3458b mAiSceneMgr;
    public String mAlgorithmName;
    private final AbstractC0984a.InterfaceC0086a mAnchorPreviewCb;
    private float[] mApertures;
    private G3.e mCacheImageDecoder;
    public C3461e mCameraAction = genCameraAction();
    public C3497a mCaptureButtonStatus;
    private String mDebugFaceInfos;
    private boolean mDelayTimeMessageSent;
    public boolean mDelayTimeReturned;
    public boolean mEnableShot2Gallery;
    public C3618d mFaceAnim;
    private int mFixedShot2ShotTime;
    private float[] mFocalLengths;
    private boolean mHHTDisabled;
    private C1172c mHandGestureDecoderFactory;
    protected C3460d mHdrColorReproduction;
    public C3655a mHdrManager;
    private volatile boolean mIsAiShutterOn;
    protected boolean mIsBeautyBodySlimOn;
    protected volatile boolean mIsCaptureDownScene;
    private boolean mIsHdrDegradeMFNREnabled;
    private boolean mIsHighQualityQuickShotBurstShot;
    public boolean mIsHighQualityQuickShotEnabled;
    private boolean mIsISORight4HWMFNR;
    private boolean mIsISORight4MFNRReplaceSR;
    private boolean mIsMfHdrQuickShotEnabled;
    private boolean mIsNeedWaitMtkQuickShotReturned;
    private boolean mIsQuickShotEnabled;
    protected int mIsShowLyingDirectHintStatus;
    public boolean mIsShutterLongClickRecording;
    public boolean mKeepCoverView;
    private long mLastCaptureStartTime;
    public long mLastCaptureTime;
    protected String mLastFlashMode;
    public int mLightFilterId;
    public C3470n mLoadStreamSizeBase;
    private final b.a mLocationReceivedListener;
    private boolean mMFNRReplaceSRWhenMotion;
    public final Object mMateDataParserLock;
    public C3477u mMultiCap;
    private boolean mNeedDelaySoundForCapture;
    protected C3479w mNightManager;
    private int mNumberOfFace;
    public long mOnResumeTime;
    public G3.f mParalManager;
    private boolean mQuickShotAnimateEnable;
    private int mRawCallbackType;
    protected float[] mRotationMatrix;
    protected final AbstractC0984a.k mScreenHaloBrightnessCb;
    private final AbstractC0984a.l mScreenLightCb;
    private final SensorStateManager.p mSensorStateListener;
    private boolean mShouldDoMFNR;
    public boolean mShutterReturned;
    protected C3451C mSmartSceneMgr;
    private Integer mSpecShotMode;
    protected C3452D mSuperNightCbImageImpl;
    public boolean mSupportAnchorFrame;
    public boolean mSupportAnchorFrameAsThumbnail;
    private final f1 mTopConfigImpl;
    public boolean mUpscaleImageWithSR;
    private boolean mVolumeKeyDownWhenSnapButtonDowned;
    public O5.k mZoomMapController;
    public final ob.m socketController;

    public class a implements b.a {
        public a() {
        }

        @Override // q3.b.a
        public final void a() {
            Location locationC = q3.b.j().f27599a.c();
            if (locationC != null) {
                Camera2Module.this.setSunriseSunsetTimestampByCurrentLocation(locationC, true);
            }
        }

        @Override // q3.b.a
        public final void b(Location location) {
            Camera2Module.this.setSunriseSunsetTimestampByCurrentLocation(location, true);
        }
    }

    public class b implements SensorStateManager.p {
        public b() {
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void a(double d) {
            Camera2Module camera2Module = Camera2Module.this;
            if (camera2Module.mModuleStateMgr.isPaused() || camera2Module.mCameraManager.I0() == null || camera2Module.mMultiCap.d || camera2Module.mCameraManager.u0()) {
                return;
            }
            Optional<InterfaceC1087o0> optionalImpl = InterfaceC1087o0.impl();
            if (!optionalImpl.isPresent() || optionalImpl.get().If(true)) {
                return;
            }
            Camera2Module.super.onDeviceKeepMoving(d);
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void b(float[] fArr) {
            Camera2Module.this.mRotationMatrix = fArr;
        }

        @Override // com.android.camera.SensorStateManager.p
        public final boolean c() {
            Camera2Module camera2Module = Camera2Module.this;
            return camera2Module.mModuleStateMgr.w() && camera2Module.mCameraManager.D() != 0;
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void d(float f10, boolean z4) {
            Camera2Module camera2Module = Camera2Module.this;
            if (z4) {
                f10 = ((C3305a) camera2Module.mAppStateMgr).f28147c;
            }
            ((C3305a) camera2Module.mAppStateMgr).d = f10;
            if (camera2Module.mCameraManager.D() != 3 || camera2Module.mModuleStateMgr.g()) {
                EffectController.q().K(camera2Module.getShootRotation(((C3305a) camera2Module.mAppStateMgr).d));
            }
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void e(float f10, float f11) {
            if (Camera2Module.this.mModuleStateMgr.isPaused() || !com.android.camera.data.data.o.K()) {
                return;
            }
            EffectController.q().Q(f10, f11);
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void f(int i10) {
            if (C3290b.S()) {
                boolean z4 = i10 == -1;
                if (z4 && !Z.a.f().g("accelerometer_state_error", false)) {
                    Log.w(Camera2Module.TAG, "Acc Sensor Data Error", new Object[0]);
                    L3.l.g().a(L3.a.f4662S0, 2000L, new String[0]);
                }
                Z.a.f().m("accelerometer_state_error", z4);
                Camera2Module.this.mCallback.zh().q(false);
            }
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void g(boolean z4) {
            Camera2Module camera2Module = Camera2Module.this;
            if (camera2Module.mModuleStateMgr.isPaused()) {
                return;
            }
            int i10 = camera2Module.mIsShowLyingDirectHintStatus;
            int i11 = ((C3305a) camera2Module.mAppStateMgr).b;
            if (i10 != (z4 ? 1 : 0) + i11) {
                camera2Module.mIsShowLyingDirectHintStatus = i11 + (z4 ? 1 : 0);
                camera2Module.mHandler.removeMessages(58);
                if (!z4) {
                    Handler handler = camera2Module.mHandler;
                    handler.sendMessageDelayed(handler.obtainMessage(58, 0, ((C3305a) camera2Module.mAppStateMgr).b), 500L);
                } else {
                    Handler handler2 = camera2Module.mHandler;
                    handler2.sendMessageDelayed(handler2.obtainMessage(58, 1, ((C3305a) camera2Module.mAppStateMgr).b), 400L);
                    Handler handler3 = camera2Module.mHandler;
                    handler3.sendMessageDelayed(handler3.obtainMessage(58, 0, ((C3305a) camera2Module.mAppStateMgr).b), 5000L);
                }
            }
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void onSensorChanged(SensorEvent sensorEvent) {
            Camera2Module.this.sensorChanged(sensorEvent);
        }
    }

    public class c implements C0629t3.a {
        public c() {
        }

        @Override // A.C0629t3.a
        public final void a(int i10) {
            Camera2Module camera2Module = Camera2Module.this;
            if (i10 == 1) {
                boolean z4 = C3593b.f29847h;
                int i11 = (C3593b.C0436b.f29857a.r1() && camera2Module.isSuperResolutionHDR()) ? 5 : 1;
                if (camera2Module.mHdrManager.f30234f) {
                    i11 |= 2;
                }
                if (1 == i11 && camera2Module.isMultipleRawHdrSupported()) {
                    i11 |= 8;
                }
                Log.d(Camera2Module.TAG, V1.A.b(i11, new StringBuilder("enterMutexMode: hdrType = ")), new Object[0]);
                camera2Module.mCameraManager.N().K(new R5.a(i11));
            } else if (i10 == 2) {
                camera2Module.mCameraManager.N().Y(true);
            }
            camera2Module.updateMfnr(Z.a.f().g("pref_camera_mfnr_sat_enable_key", true));
            camera2Module.updateSwMfnr();
        }

        @Override // A.C0629t3.a
        public final void b(int i10) {
            Camera2Module camera2Module = Camera2Module.this;
            if (i10 == 1) {
                camera2Module.mCameraManager.N().K(new R5.a(0));
                camera2Module.updateSuperResolution();
            } else if (i10 == 2) {
                camera2Module.mCameraManager.N().Y(false);
            }
            camera2Module.updateMfnr(Z.a.f().g("pref_camera_mfnr_sat_enable_key", true));
            camera2Module.updateSwMfnr();
        }
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<Camera2Module> f15573a;

        public d(Camera2Module camera2Module) {
            this.f15573a = new WeakReference<>(camera2Module);
        }

        public final void a() {
            Camera2Module camera2Module = this.f15573a.get();
            if (camera2Module == null) {
                Log.w("Camera2ProcessorListener", "OnParallelTaskDataAddToProcessor: module is null, returning.", new Object[0]);
                return;
            }
            if (!camera2Module.mIsHighQualityQuickShotBurstShot && !camera2Module.mShutterReturned) {
                camera2Module.mShutterReturned = true;
            }
            AbstractC0984a abstractC0984aR = camera2Module.mCameraManager.r();
            StringBuilder sb2 = new StringBuilder("isKeptBitmapTexture:");
            sb2.append(camera2Module.needKeepCoverView());
            sb2.append(",mMultiSnapStatus:");
            sb2.append(camera2Module.mMultiCap.d);
            sb2.append(",mBlockQuickShot:");
            sb2.append(camera2Module.getNeedBlockQuickShot());
            sb2.append(",getSuperNight:");
            sb2.append(abstractC0984aR != null ? Boolean.valueOf(abstractC0984aR.s().f6734r1) : null);
            sb2.append(",mFixedShot2ShotTime:");
            sb2.append(camera2Module.mFixedShot2ShotTime);
            sb2.append(",isHdr:");
            sb2.append(camera2Module.mMutexModePicker.a());
            sb2.append(",isSR:");
            sb2.append(camera2Module.mMutexModePicker.b());
            sb2.append(",isHQQuickShot:");
            sb2.append(camera2Module.mIsHighQualityQuickShotEnabled);
            sb2.append(",mDelayTimeReturned:");
            sb2.append(camera2Module.mDelayTimeReturned);
            sb2.append(",mIsQuickShotEnabled:");
            sb2.append(camera2Module.mIsQuickShotEnabled);
            sb2.append(",mIsHighQualityQuickShotBurstShot:");
            sb2.append(camera2Module.mIsHighQualityQuickShotBurstShot);
            sb2.append(",mIsMfHdrQuickShotEnabled:");
            sb2.append(camera2Module.mIsMfHdrQuickShotEnabled);
            Log.d("Camera2ProcessorListener", sb2.toString(), new Object[0]);
            if (camera2Module.needKeepCoverView() || camera2Module.mMultiCap.d || !camera2Module.getNeedBlockQuickShot() || abstractC0984aR == null || abstractC0984aR.s().f6734r1) {
                return;
            }
            if ((camera2Module.mFixedShot2ShotTime == 0 && (camera2Module.mIsQuickShotEnabled || camera2Module.mIsMfHdrQuickShotEnabled)) || (camera2Module.mDelayTimeReturned && camera2Module.mIsHighQualityQuickShotEnabled && !camera2Module.mIsHighQualityQuickShotBurstShot)) {
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.J3()) {
                    return;
                }
                camera2Module.resetStatusToIdle();
            }
        }
    }

    public class e implements f1 {
        public e() {
        }

        @Override // V3.f1
        public final boolean getAutoHDRTargetState() {
            return Camera2Module.this.mHdrManager.f30236h;
        }

        @Override // V3.f1
        public final void onExtraMenuVisibilityChange(boolean z4) {
            if (z4) {
                return;
            }
            Camera2Module camera2Module = Camera2Module.this;
            camera2Module.mAiSceneMgr.b = 0;
            C3581a c3581a = (C3581a) camera2Module.mFlashAsdManager;
            c3581a.getClass();
            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new com.xiaomi.microfilm.vlog.vv.s(c3581a, 12));
        }

        @Override // S3.a
        public final void registerProtocol() {
            g.a.f8386a.a(f1.class, this);
        }

        @Override // S3.a
        public final void unRegisterProtocol() {
            g.a.f8386a.b(f1.class, this);
        }
    }

    public Camera2Module() {
        C3459c c3459c = new C3459c();
        c3459c.f28946a = new WeakReference<>(this);
        this.mAnchorPreviewCb = c3459c;
        this.mTopConfigImpl = new e();
        this.mScreenLightCb = new C3449A(this);
        this.mScreenHaloBrightnessCb = new C3480x(this);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        this.mLoadStreamSizeBase = c3593b.e.J3() ? new C3472p() : c3593b.y0() ? new C3471o() : new C3473q();
        this.mDelayTimeMessageSent = false;
        this.mShutterReturned = false;
        this.mDelayTimeReturned = false;
        this.mNumberOfFace = 0;
        this.mQuickShotAnimateEnable = false;
        this.mLightFilterId = P0.d.f6479w;
        this.mIsShowLyingDirectHintStatus = -1;
        this.mFixedShot2ShotTime = -1;
        this.mIsHighQualityQuickShotEnabled = false;
        this.mIsHighQualityQuickShotBurstShot = false;
        this.mIsQuickShotEnabled = false;
        this.mIsHdrDegradeMFNREnabled = false;
        this.mIsMfHdrQuickShotEnabled = false;
        this.mIsISORight4HWMFNR = false;
        this.mIsISORight4MFNRReplaceSR = false;
        this.mIsAiShutterOn = false;
        this.mMateDataParserLock = new Object();
        this.mMFNRReplaceSRWhenMotion = false;
        this.mMultiCap = new C3477u(this);
        this.mNightManager = new C3479w(this);
        this.mHdrManager = new C3655a(this);
        this.mAiSceneMgr = new C3458b(this);
        this.mSmartSceneMgr = new C3451C(this);
        this.mParalManager = new G3.f(this);
        this.socketController = new ob.m(this);
        C3460d c3460d = new C3460d();
        c3460d.b = -1;
        String strValueOf = String.valueOf(com.android.camera.data.data.h.n());
        c3460d.f28949a = strValueOf;
        Log.d("HdrColorReproduction", N2.g("HdrColorReproduction.new mCvType: ", strValueOf), new Object[0]);
        this.mHdrColorReproduction = c3460d;
        this.mIsCaptureDownScene = false;
        this.mLocationReceivedListener = new a();
        this.mSensorStateListener = new b();
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    private void appendCacheImageDecoder(C1114d c1114d) {
        if (this.mSupportAnchorFrameAsThumbnail) {
            c1114d.a(16);
            P5.H h10 = this.mCameraManager.N().f6521a;
            if (21 > h10.f6642X) {
                h10.f6642X = 21;
            }
            Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC1554q(this, 0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    @JacocoIgnore(ignore = false, key = "isNeedIncreaseBrightnessWithHalo", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int calcScreenFiredDelayTime() {
        int iB;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        int iH = c3593b.h();
        if (!c3593b.e.k2()) {
            return iH;
        }
        t0 t0Var = (t0) Z.a.i().v(t0.class);
        int moduleIndex = getModuleIndex();
        if (moduleIndex == 163 || moduleIndex == 171) {
            iB = (t0Var == null || !t0Var.f21966i) ? 0 : t0Var.b();
        } else if (moduleIndex == 173) {
            iB = (t0Var == null || !t0Var.c()) ? Z.a.i().E() ? Z.a.i().f21931A : 2000 : t0Var.b();
        }
        return Math.max(iH, iB);
    }

    @JacocoIgnore(ignore = false, key = "isMfAutoMfnrSupported", type = 0)
    private void changeDefaultAlgo(a1 a1Var, boolean z4, int i10) {
        a1.a.C0087a c0087a = new a1.a.C0087a();
        c0087a.b = z4;
        c0087a.f7040a = i10;
        a1Var.f6990c = isZslPreferred();
        a1Var.f6989a = 0;
        a1Var.f6991f = 1;
        a1Var.e = 0;
        a1.a aVar = a1Var.f6992g;
        aVar.f7018c = 1;
        aVar.d = 1;
        aVar.f7012T = c0087a;
    }

    @JacocoIgnore(ignore = false, key = "isMfAutoMfnrSupported", type = 0)
    private void changeDefaultAlgoIfNeeded(a1 a1Var) {
        if (a1Var == null || a1Var.f6993h != 2) {
            return;
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.e2()) {
            if (getZoomManager().l0() > 5.1d) {
                Log.d(TAG, "ignore reset snapParam for zoom ratio: " + getZoomManager().l0(), new Object[0]);
                return;
            }
            boolean z7 = (c3593b.y0() || this.mCameraManager.r().D() == null) ? false : true;
            int i10 = a1Var.f6989a;
            C0491 c0491 = c3593b.e;
            if (i10 == 21) {
                if (a1Var.f6992g.f7015W > 10) {
                    Log.d(TAG, "reset snapParam algo for PSI to b2y, original algo is 21", new Object[0]);
                    changeDefaultAlgo(a1Var, false, 21);
                    return;
                }
                boolean zIsHalPoolImageQueueFull = ImagePoolAdapter.isHalPoolImageQueueFull((z7 && F3.f.T().M()) ? this.mLoadStreamSizeBase.h() : this.mLoadStreamSizeBase.f28979B, 32, 8);
                boolean z10 = needMixQuickShot() && c0491.V4();
                if (Wb.f.c("camera.debug.mf.autoMfnr", true)) {
                    if (!z10) {
                        if (zIsHalPoolImageQueueFull) {
                            Log.i(TAG, "reset snapParam algoType for buffer to mfnr, original algo is 21", new Object[0]);
                            changeDefaultAlgo(a1Var, true, 21);
                            return;
                        }
                        return;
                    }
                    if (zIsHalPoolImageQueueFull) {
                        Log.i(TAG, "reset snapParam algoType for buffer|quick to b2y, original algo is 21", new Object[0]);
                        changeDefaultAlgo(a1Var, false, 21);
                    } else {
                        Log.i(TAG, "reset snapParam algoType for quick to mfnr, original algo is 21", new Object[0]);
                        changeDefaultAlgo(a1Var, true, 21);
                    }
                    this.mFixedShot2ShotTime = 0;
                    this.mIsQuickShotEnabled = true;
                    setNeedBlockQuickShot(true);
                    return;
                }
                return;
            }
            a1.a aVar = a1Var.f6992g;
            if (aVar.f7028o) {
                if (aVar.f7015W > 10) {
                    Log.d(TAG, "reset snapParam algo for PSI to b2y, original algo is HdrSr", new Object[0]);
                    changeDefaultAlgo(a1Var, false, 3);
                    a1Var.f6992g.f7028o = false;
                    return;
                }
                if (ImagePoolAdapter.isHalPoolImageQueueFull((z7 && F3.f.T().M()) ? this.mLoadStreamSizeBase.h() : this.mLoadStreamSizeBase.f28979B, 35, 10)) {
                    Log.i(TAG, "reset snapParam algoType for buffer to mfnr, original algo is HdrSr", new Object[0]);
                    changeDefaultAlgo(a1Var, true, 3);
                    a1Var.f6992g.f7028o = false;
                    return;
                } else {
                    if (needMixQuickShot() && c0491.V4()) {
                        Log.i(TAG, "reset snapParam algoType for quick to mfnr, original algo is HdrSr", new Object[0]);
                        changeDefaultAlgo(a1Var, true, 3);
                        a1Var.f6992g.f7028o = false;
                        this.mFixedShot2ShotTime = 0;
                        this.mIsQuickShotEnabled = true;
                        setNeedBlockQuickShot(true);
                        return;
                    }
                    return;
                }
            }
            if (i10 == 3) {
                if (aVar.f7015W > 10) {
                    Log.d(TAG, "reset snapParam algo for PSI to b2y, original algo is 3", new Object[0]);
                    changeDefaultAlgo(a1Var, false, 3);
                    return;
                }
                if (ImagePoolAdapter.isHalPoolImageQueueFull((z7 && F3.f.T().M()) ? this.mLoadStreamSizeBase.h() : this.mLoadStreamSizeBase.f28979B, 35, 8)) {
                    Log.i(TAG, "reset snapParam algoType for buffer to mfnr, original algo is " + a1Var.f6989a, new Object[0]);
                    changeDefaultAlgo(a1Var, true, 3);
                    return;
                }
                return;
            }
            if (i10 == 1) {
                if (aVar.f7015W > 10) {
                    Log.d(TAG, "reset snapParam algo for PSI to b2y, original algo is 1", new Object[0]);
                    changeDefaultAlgo(a1Var, false, 1);
                    return;
                }
                boolean zIsHalPoolImageQueueFull2 = ImagePoolAdapter.isHalPoolImageQueueFull((z7 && F3.f.T().M()) ? this.mLoadStreamSizeBase.h() : this.mLoadStreamSizeBase.f28979B, 35, 18);
                if (!needMixQuickShot() || !c0491.V4()) {
                    if (zIsHalPoolImageQueueFull2) {
                        Log.i(TAG, "reset snapParam algoType for buffer to mfnr, original algo is 1", new Object[0]);
                        changeDefaultAlgo(a1Var, true, 1);
                        return;
                    }
                    return;
                }
                if (zIsHalPoolImageQueueFull2) {
                    Log.i(TAG, "reset snapParam algoType for buffer&quick to b2y, original algo is 1", new Object[0]);
                    changeDefaultAlgo(a1Var, false, 1);
                } else {
                    Log.i(TAG, "reset snapParam algoType for quick to mfnr, original algo is 1", new Object[0]);
                    changeDefaultAlgo(a1Var, true, 1);
                }
                this.mFixedShot2ShotTime = 0;
                this.mIsQuickShotEnabled = true;
                setNeedBlockQuickShot(true);
            }
        }
    }

    @JacocoForceIgnore
    private boolean checkCaptureStartDeparted(P9.o oVar) {
        if (!isDeparted() || C3593b.P()) {
            return true;
        }
        Log.w(TAG, "onCaptureStart: departed", new Object[0]);
        if (C3593b.C0436b.f29857a.B1()) {
            oVar.f7741J = true;
        }
        oVar.f7738G = true;
        return false;
    }

    private boolean checkFlatSelfieFrontMirror() {
        return com.android.camera.data.data.h.o0() ? isFrontMirror() : Q1.e.c().d() != isFrontMirror();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoIgnore(ignore = false, key = "supportMoreFrameCaptureLockAFAE", type = 0)
    private void checkMoreFrameCaptureLockAFAE(boolean z4) {
        if (checkMoreFrameCaptureLockAFAE()) {
            this.mCameraManager.N().f6521a.f6725p2 = z4;
        }
    }

    @JacocoForceIgnore
    private boolean checkPreviewPixelsRead(Bitmap bitmap) {
        int i10;
        if (!this.mModuleStateMgr.w() || !isDeviceAndModuleAlive()) {
            Log.d(TAG, "onPreviewPixelsRead: module is dead", new Object[0]);
            return false;
        }
        if ((this.mParalManager.e || this.mEnableShot2Gallery || this.mSupportAnchorFrame) && !((C3305a) getAppStateMgr()).f28151i) {
            return true;
        }
        if (C3294f.z()) {
            i10 = 0;
        } else {
            C3305a c3305a = (C3305a) this.mAppStateMgr;
            i10 = c3305a.f28159q - c3305a.f28150h;
        }
        W3 w3C = W3.c(null, bitmap, i10, this.mCameraManager.x0() && !isFrontMirror());
        w3C.d = true;
        this.mCallback.ie(w3C, true, true);
        this.mCameraManager.r().i0(w3C.hashCode());
        return false;
    }

    private void doKeyShutterLongPress(int i10, KeyEvent keyEvent, boolean z4) {
        if (isInCountDown() || getModuleState().A()) {
            return;
        }
        getModuleState().j(doShutterLongPressAction(i10, keyEvent, z4));
        getModuleState().q(i10);
        if (getModuleState().A() || !this.mCameraAction.e) {
            return;
        }
        getModuleState().j(true);
    }

    private void doKeyShutterSnap(int i10, KeyEvent keyEvent) {
        if (Z.a.i().f21957x) {
            V3.a1.impl().ifPresent(new a2.e(5));
            return;
        }
        s4.e eVar = (s4.e) Z.a.g().v(s4.e.class);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.a6()) {
            if (Z3.a.c()) {
                Log.w(TAG, "onSnapClick: down capturing", new Object[0]);
            } else if (Z3.a.a() && !eVar.b()) {
                Log.w(TAG, "onSnapClick: down block snap", new Object[0]);
                return;
            }
        } else if (Z3.a.a() && !eVar.b()) {
            Log.w(TAG, "onSnapClick: block snap", new Object[0]);
            return;
        }
        this.mCameraAction.onShutterButtonClick(i10);
        trackKeyShutterEvent(keyEvent, false, i10);
    }

    @JacocoForceIgnore
    private void doLaterReleaseCheckTexture() {
        if (isTextureExpired()) {
            Log.d(TAG, "doLaterReleaseIfNeed: surfaceTexture expired, restartModule", new Object[0]);
            this.mHandler.post(new RunnableC0571i(this, 16));
        }
    }

    @JacocoForceIgnore
    private void doLogSystemCheck() {
        boolean z4 = ((C3305a) getAppStateMgr()).f28157o;
        if (z4) {
            L3.l.g().n(L3.a.f4696p0);
        }
        showPostCaptureAlert();
        if (z4) {
            L3.l.g().p(L3.a.f4696p0);
        }
    }

    private boolean doShutterLongPressAction(int i10, KeyEvent keyEvent, boolean z4) {
        if (z4) {
            Optional<U> map = R0.impl().map(new C0598n1(7));
            Boolean bool = Boolean.FALSE;
            if (((Boolean) map.orElse(bool)).booleanValue() && ((Boolean) R0.impl().map(new C0576j(9)).orElse(bool)).booleanValue()) {
                boolean zOnShutterDragging = this.mCameraAction.onShutterDragging();
                if (zOnShutterDragging && keyEvent != null) {
                    trackKeyShutterEvent(keyEvent, true, i10);
                }
                return zOnShutterDragging;
            }
            if (keyEvent.getRepeatCount() == 0) {
                c1.impl().ifPresent(new Vc.a(14));
                doKeyShutterSnap(i10, keyEvent);
            }
        } else {
            String strY = com.android.camera.data.data.o.y(false);
            String string = Global.getContext().getString(R.string.gcd);
            String string2 = Global.getContext().getString(R.string.gcb);
            if (i10 == 20 && string2.equals(strY) && ((C3305a) getAppStateMgr()).f28151i) {
                this.mTimerBurst.xd(2, 160);
                return true;
            }
            if (i10 != 20 || !strY.equals(string)) {
                return this.mCameraAction.onShutterButtonLongClick();
            }
        }
        return false;
    }

    private boolean enableFrontMFNR() {
        int i10;
        if (C3594c.f29863i) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            return c3593b.e.r3() && c3593b.e.Q1();
        }
        boolean z7 = C3593b.f29847h;
        C3593b c3593b2 = C3593b.C0436b.f29857a;
        if (!c3593b2.e.r3()) {
            return false;
        }
        if (this.mOperatingMode == 32773) {
            return true;
        }
        C0491 c0491 = c3593b2.e;
        if (c0491.u3() && ((i10 = this.mOperatingMode) == 32770 || i10 == 36864)) {
            return true;
        }
        if (c0491.Q1()) {
            int i11 = this.mOperatingMode;
            if (i11 == 36865) {
                return true;
            }
            if (i11 == 36867) {
                return c0491.D5();
            }
            if (this.mCameraManager.x0() && this.mOperatingMode == 36869) {
                return true;
            }
        }
        return false;
    }

    private Surface genPreviewSurface() {
        if (this.mCallback == null) {
            return null;
        }
        LogK.i(TAG, "startPreview: surfaceTexture = " + this.mCallback.getSurfaceTexture());
        if (this.mCallback.getSurfaceTexture().c()) {
            this.mModuleStateMgr.n(this.mCallback.h0());
        } else {
            Log.e(TAG, "startPreview: surfaceTexture unavailable!!!!", new Object[0]);
        }
        return this.mCallback.getSurfaceTexture().a();
    }

    private ba.f generateDecoderParams() {
        C0996g c0996gO = F3.f.T().O(this.mCameraManager.G0());
        return new ba.f(new C1557u(this, 0), c0996gO != null ? C0998h.U(c0996gO) : 90, com.android.camera.data.data.v.x(getModuleIndex()), com.android.camera.data.data.v.f());
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    private String getCalibrationDataFileName(int i10) {
        return this.mCameraManager.x0() ? "front_dual_camera_caldata.bin" : i10 == F3.f.T().w() ? "back_dual_camera_caldata_wu.bin" : "back_dual_camera_caldata.bin";
    }

    private Rect getFocusRect() {
        int iIntValue = ((Integer) Z.a.i().t(u0.class).map(new C0561g(12)).orElse(0)).intValue();
        return (iIntValue == 2 || iIntValue == 4) ? C3290b.p(iIntValue) : C3290b.p(0);
    }

    private C1172c getHandGestureDecoderFactory() {
        if (this.mHandGestureDecoderFactory == null) {
            this.mHandGestureDecoderFactory = new C1172c(new C1552o(0));
        }
        return this.mHandGestureDecoderFactory;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private P9.p getParallelTaskDataParameter(int i10, int i11, Size size, Size size2, int i12) {
        Size size3;
        H.m mVar;
        boolean z4;
        CloudWmAttribute cloudWmAttribute;
        String str;
        Size sizeL = this.mCameraManager.L();
        P9.p pVar = new P9.p();
        pVar.f7806C = "";
        R2 r22 = R2.NORMAL;
        pVar.f7819Q = 87;
        pVar.f7828Z = false;
        pVar.f7830a0 = (byte) 0;
        pVar.f7831b0 = false;
        pVar.f7842i = sizeL;
        pVar.f7844j = size;
        pVar.f7812I = size2;
        pVar.f7813J = i11;
        if ((i10 == 1 || i10 == 14 || i10 == 20 || i10 == 101) && (size3 = this.mLoadStreamSizeBase.f29007y) != null && this.mRawCallbackType == 1 && this.mModuleIndex == 167) {
            pVar.f7846k = new Size(size3.getWidth(), this.mLoadStreamSizeBase.f29007y.getHeight());
        } else if (com.android.camera.data.data.j.b0(this.mModuleIndex, this.mCameraManager.getCapabilities()) || (C0998h.D2(this.mCameraManager.getCapabilities()) && com.android.camera.data.data.j.Q(this.mModuleIndex))) {
            pVar.f7846k = new Size(this.mLoadStreamSizeBase.f29007y.getWidth(), this.mLoadStreamSizeBase.f29007y.getHeight());
        }
        pVar.f7804A = C0998h.n3(this.mCameraManager.getCapabilities()) && !(C2796a.c(i11) && com.android.camera.data.data.j.X() && C0998h.G0(this.mCameraManager.getCapabilities()));
        pVar.f7828Z = C0998h.Z1(this.mCameraManager.getCapabilities());
        int iU = EffectController.q().u();
        int iF = EffectController.q().f();
        int iE = EffectController.q().e();
        int i13 = ((C3305a) this.mAppStateMgr).f28147c;
        if (-1 == i13) {
            i13 = 0;
        }
        int iM0 = this.mCameraManager.m0();
        C2300b c2300b = (C2300b) Z.a.i().v(C2300b.class);
        if (c2300b != null) {
            boolean zO = Ti.b.o();
            e0.q qVarF = Z.a.f();
            mVar = (163 == qVarF.B(qVarF.f21573r) && zO) ? c2300b.f21781f : null;
        }
        boolean z7 = com.android.camera.data.data.h.U0() && Ti.b.o();
        j0 j0Var = (j0) Z.a.i().v(j0.class);
        boolean z10 = j0Var != null && j0Var.f21890a && com.android.camera.data.data.h.M0();
        boolean zE = C1345e.e(Global.getApplication());
        String strD = C2972a.d(((C3305a) getAppStateMgr()).f28160r);
        String strB = C1345e.b(Global.getApplication(), ((C3305a) getAppStateMgr()).f28160r);
        C1345e.f(strD, strB, zE);
        com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
        if (bVarA != null) {
            z4 = z10;
            cloudWmAttribute = new CloudWmAttribute(bVarA.z(), bVarA.w());
        } else {
            z4 = z10;
            cloudWmAttribute = null;
        }
        if (cloudWmAttribute == null) {
            str = "";
            Log.d(TAG, "item is null", new Object[0]);
        } else {
            str = "";
        }
        n9.I i14 = bVarA != null ? bVarA.f18248f : null;
        String strM = i14 != null ? i14.m() : null;
        boolean z11 = (i14 == null || i14.q() == null || !i14.q().booleanValue()) ? false : true;
        pVar.f7832c = com.android.camera.data.data.h.n0();
        pVar.d = z7;
        pVar.f7824V = mVar;
        pVar.e = com.android.camera.data.data.o.s0();
        pVar.f7836f = Z.a.f().i("pref_westcoast_watermark_figure", 1);
        D5.b.a().getClass();
        pVar.f7829a = D5.b.b() && isSupportCloudWm();
        pVar.b = L9.r.a();
        pVar.f7851m0 = cloudWmAttribute;
        int i15 = this.mCameraManager.N().f6521a.f6723p0;
        pVar.f7811H = this.mCameraManager.N().f6521a.f6738s0;
        pVar.f7838g = checkFlatSelfieFrontMirror();
        pVar.f7840h = C3294f.z();
        pVar.f7852n = EffectController.q().h();
        pVar.f7854o = iU;
        pVar.f7855p = iF;
        pVar.f7856q = iE;
        pVar.f7857r = EffectController.q().j(iU);
        pVar.f7858s = EffectController.q().v(iF);
        pVar.f7859t = EffectController.q().r(iE);
        pVar.f7848l = EffectController.q().l();
        pVar.f7850m = EffectController.q().n();
        EffectController.z(EffectController.q().d);
        pVar.f7861v = i13;
        pVar.f7862w = iM0;
        pVar.f7863x = !Xb.I.b(Global.getContext());
        C3305a c3305a = (C3305a) this.mAppStateMgr;
        float f10 = c3305a.f28158p;
        pVar.f7865z = c3305a.f28159q;
        pVar.f7806C = C3012E.d();
        pVar.f7805B = ((C3305a) getAppStateMgr()).f28160r;
        pVar.f7807D = strB;
        pVar.f7808E = zE;
        pVar.f7809F = com.android.camera.data.data.h.Y0() ? E2.x.j() : null;
        pVar.f7810G = this.mCameraManager.x0();
        pVar.f7814K = getImageCameraMgr().e1();
        pVar.L = this.mAlgorithmName;
        pVar.f7815M = getPictureInfo(false);
        pVar.f7816N = str;
        pVar.f7817O = getTiltShiftMode();
        pVar.f7818P = this.mParalManager.c();
        pVar.f7819Q = i12;
        pVar.f7820R = z4;
        pVar.f7822T = getWatermarkItem();
        pVar.f7847k0 = C3290b.p(z7 ? ((u0) Z.a.i().v(u0.class)).b() : 0);
        pVar.f7825W = (!com.android.camera.data.data.o.N() || com.android.camera.data.data.o.g0(this.mModuleIndex)) ? 1 : 0;
        pVar.f7827Y = EffectController.q().c();
        pVar.f7831b0 = ((C3305a) getAppStateMgr()).f28151i;
        pVar.f7833c0 = strM != null && ("location_latlng_switch".equals(strM) || "location_latlng".equals(strM));
        pVar.f7834d0 = z11;
        pVar.f7835e0 = Integer.parseInt(com.android.camera.data.data.v.e());
        pVar.f7843i0 = getImageModuleState().f28959y;
        pVar.f7853n0 = r9.d.b();
        if (!C3593b.C0436b.f29857a.x1()) {
            a6.e eVar = new a6.e(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight(), i13, iM0);
            pVar.f7845j0 = eVar.f10707c;
            pVar.f7849l0 = eVar.d;
        }
        return pVar;
    }

    @Nullable
    private a1.a getPreviewSnapParam() {
        AbstractC0984a abstractC0984aR;
        a1 a1VarJ;
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        if (interfaceC3314j == null || (abstractC0984aR = interfaceC3314j.r()) == null || (a1VarJ = abstractC0984aR.J()) == null) {
            return null;
        }
        return a1VarJ.b();
    }

    private String getRequestFlashMode() {
        b0.D d10 = (b0.D) Z.a.a().v(b0.D.class);
        String componentValue = d10.getComponentValue(this.mModuleIndex);
        boolean z4 = !C0998h.R0(this.mCameraManager.getCapabilities()) || C0998h.Q1(this.mCameraManager.getCapabilities());
        if (d10.e) {
            return SessionDescription.SUPPORTED_SDP_VERSION;
        }
        if (!(this.mMutexModePicker.b == 0) && !this.mMutexModePicker.c()) {
            C0629t3 c0629t3 = this.mMutexModePicker;
            if (!z4) {
                c0629t3.getClass();
            } else if (c0629t3.b != 1) {
            }
            if (!componentValue.equals("105")) {
                return SessionDescription.SUPPORTED_SDP_VERSION;
            }
        }
        if (((C3581a) this.mFlashAsdManager).f29823a == 9) {
            componentValue.getClass();
            switch (componentValue) {
            }
            return SessionDescription.SUPPORTED_SDP_VERSION;
        }
        if (componentValue.equals("105")) {
            int i10 = ((C3581a) this.mFlashAsdManager).f29823a;
            if (i10 == 10) {
                return "104";
            }
            if (i10 == 11) {
                return "106";
            }
            if (i10 == -1) {
                return SessionDescription.SUPPORTED_SDP_VERSION;
            }
        }
        return componentValue;
    }

    public static String getTiltShiftMode() {
        if (com.android.camera.data.data.v.e0()) {
            return ((ComponentRunningTiltValue) Z.a.i().v(ComponentRunningTiltValue.class)).getComponentValue(160);
        }
        return null;
    }

    private Surface getZoomMapSurface() {
        O5.k kVar = this.mZoomMapController;
        if (kVar != null) {
            return kVar.a();
        }
        return null;
    }

    private boolean handleHaloFlash(String str, int i10) {
        if (!TextUtils.isEmpty(this.mLastFlashMode)) {
            if (Ch.j.i(0, this.mLastFlashMode) == 0 || Ch.j.i(0, str) != 0) {
                if (Ch.j.i(0, this.mLastFlashMode) == 105 && Ch.j.i(0, str) == 2) {
                    boolean z4 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.s0();
                } else if (Ch.j.i(0, str) == 105) {
                    if (i10 == 104 || i10 == 106) {
                        this.mHandler.removeMessages(73);
                        this.mHandler.obtainMessage(73, this.mModuleIndex, 1).sendToTarget();
                    } else if (i10 != 105 && i10 != 1) {
                        this.mHandler.removeMessages(73);
                        this.mHandler.obtainMessage(73, this.mModuleIndex, 0).sendToTarget();
                    }
                }
            }
            this.mHandler.removeMessages(73);
            this.mHandler.obtainMessage(73, this.mModuleIndex, 0).sendToTarget();
            return true;
        }
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.s0();
        return false;
    }

    private void initFlashAutoStateForTrack(boolean z4) {
        this.mModuleStateMgr.v(null);
        String componentValue = ((b0.D) Z.a.a().v(b0.D.class)).getComponentValue(this.mModuleIndex);
        if (componentValue.equals(ExifInterface.GPS_MEASUREMENT_3D) || componentValue.equals("103")) {
            int i10 = ((C3581a) this.mFlashAsdManager).f29823a;
            if (i10 == 9 || i10 == 10 || z4) {
                this.mModuleStateMgr.v("auto-on");
                return;
            } else {
                this.mModuleStateMgr.v("auto-off");
                return;
            }
        }
        if (componentValue.equals("105")) {
            int i11 = ((C3581a) this.mFlashAsdManager).f29823a;
            if (i11 == 10) {
                this.mModuleStateMgr.v("auto_halo");
            } else if (i11 == 11) {
                this.mModuleStateMgr.v("auto_halo_flash");
            } else {
                this.mModuleStateMgr.v("auto-off");
            }
        }
    }

    private int initPreviewDecoders() {
        C1114d c1114d = new C1114d(0);
        ba.d dVarFb = getModuleCallback().Fb();
        ba.f fVarGenerateDecoderParams = generateDecoderParams();
        Log.v(TAG, "initPreviewDecoders: appendPreviewDecoder E");
        appendPreviewDecoder(dVarFb, fVarGenerateDecoderParams, c1114d);
        Log.v(TAG, "initPreviewDecoders: appendPreviewDecoder X");
        appendCacheImageDecoder(c1114d);
        if (c1114d.f10116a == 0 && com.android.camera.data.data.o.C0()) {
            c1114d.a(4);
        }
        return c1114d.f10116a;
    }

    private boolean isCannotGotoGallery() {
        boolean z4 = ((A0) Z.a.a().v(A0.class)).m(getModuleIndex()) || C3479w.e(getModuleIndex());
        boolean z7 = getImageCameraMgr().f28184m == 3;
        InterfaceC3310f interfaceC3310f = this.mModuleStateMgr;
        boolean z10 = interfaceC3310f != null && (interfaceC3310f.t() == 100 || this.mModuleStateMgr.t() == 160);
        boolean z11 = z7 && z4;
        boolean z12 = !this.mParalManager.e && getModuleCallback().Yf();
        if (getModuleState().isPaused() || getModuleState().M() || needKeepCoverView() || this.mMultiCap.d || getCameraManager().D() == 0 || z12 || isInCountDown() || z11) {
            return true;
        }
        return z10 && z7;
    }

    private boolean isCaptureAlertShown() {
        return this.mCameraManager.D() == 0;
    }

    private boolean isCloudWatermarkProcessing(AbstractC0984a abstractC0984a, int i10) {
        K k10;
        if (abstractC0984a == null) {
            return false;
        }
        boolean z4 = com.android.camera.data.data.j.X() || com.android.camera.data.data.j.y() || com.android.camera.data.data.j.x();
        boolean zIsHeicPreferred = isHeicPreferred();
        if (z4 || zIsHeicPreferred) {
            i10 = 0;
        }
        C1293d0 c1293d0 = (C1293d0) Z.a.a().v(C1293d0.class);
        if (c1293d0.isEmpty() ? false : c1293d0.w()) {
            i10 = 2;
        }
        boolean z7 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.x1()) {
            boolean z10 = L9.r.f4848a;
            C3012E c3012e = C3012E.f26691a;
            if (C3012E.f() && L9.r.c() && (abstractC0984a.w() > i10 || (((k10 = this.mCallback) != null && k10.L2().f23570h.get() > i10) || (zIsHeicPreferred && MIVICaptureManager.getListenerMapSize() > i10)))) {
                Log.i(TAG, "isBlockSnap: watermark capture, need capture slowdown", new Object[0]);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
    @JacocoIgnore(ignore = false, key = "isFrontCUPLens", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean isCupCaptureRequired() {
        if (!isCupCaptureEnabled()) {
            return false;
        }
        if (this.mCameraManager.r() == null || this.mCameraManager.r().s().f6680g0 != 0) {
            Log.d(TAG, "isCupCaptureRequired : disable cup capture when ev is not 0 !", new Object[0]);
            return false;
        }
        if (this.mCameraManager.r() != null) {
            C0996g capabilities = this.mCameraManager.getCapabilities();
            CaptureResult captureResultA = this.mCameraManager.r().A();
            boolean z4 = P5.L.f6802a;
            if (capabilities != null) {
                d6.J<CaptureResult.Key<Integer>> j10 = d6.I.f20776a1;
                if (capabilities.B0(j10.b())) {
                    Integer num = (Integer) d6.K.j(captureResultA, j10, d6.K.f20871a);
                    Log.v("CaptureResultParser", "getThermalAlgoDisableMask : " + num);
                    int iIntValue = num != null ? num.intValue() : -1;
                    if (iIntValue != -1 && (iIntValue & 8) != 0) {
                        Log.w(TAG, "isCupCaptureRequired : cup algo disabled by HAL!", new Object[0]);
                        return false;
                    }
                }
            }
        }
        boolean z7 = BatteryDetector.f12065j;
        return !BatteryDetector.a.f12072a.a(5);
    }

    private boolean isFlashFired(int i10, Integer num, Integer num2) {
        Log.d(TAG, "isFlashFired : flashMode = " + i10 + ", aeState = " + num + ", flashState = " + num2, new Object[0]);
        if (1 == i10 || 2 == i10 || 101 == i10) {
            return true;
        }
        return 3 == i10 && num2 != null && num2.intValue() == 3;
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    private boolean isHighQualityQuickShotSupport() {
        if (((C3305a) getAppStateMgr()).f28151i) {
            return false;
        }
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if ((C0998h.c1(capabilities) && com.android.camera.data.data.v.S()) || this.mNightManager.f29081m) {
            return false;
        }
        return (capabilities == null || capabilities.U() == 0) ? judgeHighQualityQuickShotSupportByFeature() : judgeHighQualityQuickShotSupportByTag();
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    private boolean isHighQualityQuickShotSupportedBurstShot() {
        boolean z4 = false;
        if (this.mCameraManager.N().f6521a.f6593K0.b()) {
            return false;
        }
        C0996g capabilities = this.mCameraManager.getCapabilities();
        boolean z7 = this.mModuleIndex == 171 && this.mMutexModePicker.a() && isHighQualityQuickShotSupport() && capabilities != null && (capabilities.U() & 512) != 0;
        if ((!isIn3OrMoreSatMode() && !this.mCameraManager.s()) || !isHighQualityQuickShotSupport()) {
            return z7;
        }
        if ((this.mMutexModePicker.a() && capabilities != null && (capabilities.U() & 2) != 0) || ((this.mMutexModePicker.b() && capabilities != null && (capabilities.U() & 4) != 0) || (isSatMultipleRawUseCase(null) && capabilities != null && (capabilities.U() & 8) != 0))) {
            z4 = true;
        }
        return z4;
    }

    @JacocoForceIgnore
    private boolean isNeedBurst(int i10, KeyEvent keyEvent) {
        InputDevice device;
        String name;
        boolean z4 = com.android.camera.data.data.o.y(false).equals(Global.getContext().getString(R.string.gc9)) && Z.a.f().l("pref_camera_volume_function_shutter_category_long_press_key", Global.getApplication().getString(R.string.gca)).equals(Global.getContext().getString(R.string.gc_));
        if (i10 != 170) {
            if (!((keyEvent == null || (device = keyEvent.getDevice()) == null || (name = device.getName()) == null) ? false : Cg.m.P(name, "OM", false)) && !z4) {
                return false;
            }
        }
        return true;
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    private boolean isNeedFixedShotTime(@Nullable a1.a aVar) {
        if (this.mIsAiShutterOn && C3594c.f29863i) {
            Log.d(TAG, "(mtk)isNeedFixedShotTime mIsAiShutterOn: true", new Object[0]);
            return false;
        }
        if (com.android.camera.data.data.v.S()) {
            setNeedBlockQuickShot(true);
            Log.d(TAG, "isSuperNightOn, isNeedFixedShotTime false", new Object[0]);
            return false;
        }
        if (aVar != null && aVar.f7038y == 1) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.k2() && Y.a.f10219f.b) {
            return false;
        }
        this.mIsHighQualityQuickShotEnabled = isHighQualityQuickShotSupport();
        this.mIsHighQualityQuickShotBurstShot = isHighQualityQuickShotSupportedBurstShot();
        this.mIsQuickShotEnabled = isQuickShotSupport();
        this.mIsMfHdrQuickShotEnabled = shouldEnableMfHdrQuickShot();
        if (this.mMutexModePicker.a() && this.mIsHdrDegradeMFNREnabled) {
            return false;
        }
        if (!this.mIsMfHdrQuickShotEnabled && this.mMutexModePicker.a() && c3593b.e.x6()) {
            return false;
        }
        boolean z7 = isParallelSessionEnable() && (this.mIsQuickShotEnabled || this.mIsHighQualityQuickShotEnabled || this.mIsMfHdrQuickShotEnabled) && !isInCountDown() && ((this.mCameraManager.r() == null || !(this.mCameraManager.r().W() || this.mCameraManager.N().f6521a.f6734r1)) && !((C3305a) getAppStateMgr()).f28151i && !com.android.camera.data.data.j.L() && ((!this.mIsISORight4HWMFNR || this.mIsHighQualityQuickShotEnabled) && !com.android.camera.data.data.v.e0()));
        StringBuilder sbH = A.P.h("isNeedFixedShotTime nfst:", ", mIsISORight4HWMFNR:", z7);
        sbH.append(this.mIsISORight4HWMFNR);
        sbH.append(", isHQQuickShot:");
        sbH.append(this.mIsHighQualityQuickShotEnabled);
        Log.d(TAG, sbH.toString(), new Object[0]);
        return z7;
    }

    private boolean isParallel() {
        Log.d(TAG, "is Parallel path, shot2Galley: " + this.mEnableShot2Gallery + ",anchorFrame: " + this.mSupportAnchorFrame, new Object[0]);
        if (this.mMultiCap.d) {
            return false;
        }
        return this.mParalManager.e || this.mEnableShot2Gallery || this.mSupportAnchorFrame || s4.i.s(getModuleIndex()) || C3593b.P();
    }

    private boolean isRefuseOffer() {
        if (this.mModuleIndex == 186) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.m0()) {
                return false;
            }
        }
        if (this.mSupportAnchorFrame) {
            return false;
        }
        boolean z7 = C3593b.f29847h;
        return ((C3593b.C0436b.f29857a.e.h7() && !isPreviewThumbnailWhenFlash()) || com.android.camera.data.data.v.e0()) && com.android.camera.data.data.h.w0() && C3594c.f29863i;
    }

    private boolean isSnapshotInProgress() {
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        boolean z4 = false;
        if (abstractC0984aR != null && isHighQualityQuickShotSupport()) {
            boolean z7 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.y0()) {
                boolean z10 = !abstractC0984aR.W() ? !(this.mCameraManager.D() == 3 || abstractC0984aR.T()) : this.mCameraManager.D() != 3;
                if (!this.mDelayTimeMessageSent || this.mDelayTimeReturned) {
                    return z10;
                }
                Log.d(TAG, "isBlockSnap HQQuickShot is in progress!", new Object[0]);
                return true;
            }
        }
        if (abstractC0984aR != null && this.mIsISORight4HWMFNR && !this.mCameraManager.y0(getPreviewSnapParam())) {
            InterfaceC3314j interfaceC3314j = this.mCameraManager;
            getPreviewSnapParam();
            if (!interfaceC3314j.j0()) {
                boolean z11 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                if (!c3593b.y0()) {
                    if (!abstractC0984aR.W() ? !(c3593b.e.J3() ? this.mCameraManager.D() != 3 : !abstractC0984aR.N(true) && this.mCameraManager.D() != 3) : this.mCameraManager.D() == 3) {
                        z4 = true;
                    }
                    return z4;
                }
            }
        }
        boolean z12 = this.mCameraManager.D() == 3;
        if (z12 || C3593b.P()) {
            return z12;
        }
        this.mParalManager.getClass();
        boolean zBooleanValue = ((Boolean) Optional.ofNullable(b.c.f12763a.a()).map(new C0597n0(7)).orElse(Boolean.FALSE)).booleanValue();
        Log.d(TAG, "isBlockSnap snapshotInProgress: getCameraState() : " + this.mCameraManager.D(), new Object[0]);
        return zBooleanValue;
    }

    private boolean isSupportCloudWm() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        return L9.r.c();
    }

    private boolean isTransitQueueFull() {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        V3.U.impl().ifPresent(new C0713o(atomicBoolean, 13));
        return atomicBoolean.get();
    }

    @JacocoIgnore(ignore = false, key = "isSupportEnableHighQualityQuickShotByTag", type = 2)
    private boolean judgeHighQualityQuickShotSupportByTag() {
        return this.mCameraManager.x0() ? getTagSupportModeFrontCamera() : getTagSupportModeBackCamera();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$appendCacheImageDecoder$17(long j10, int i10, int i11, int[] iArr, String str, C3497a c3497a) {
        this.mCacheImageDecoder.a(j10, i10, i11, c3497a);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: P5.a */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.android.camera.module.t] */
    public void lambda$appendCacheImageDecoder$18() {
        Log.v(TAG, "[WTP]CacheImageDecoder#init: E");
        G3.e eVar = new G3.e();
        this.mCacheImageDecoder = eVar;
        Log.d("CacheImageDecoder", "init", new Object[0]);
        if (eVar.e.get()) {
            Log.e("CacheImageDecoder", "Cache Image already init", new Object[0]);
        }
        G3.e eVar2 = this.mCacheImageDecoder;
        AbstractC0984a.InterfaceC0086a interfaceC0086a = this.mAnchorPreviewCb;
        eVar2.getClass();
        eVar2.f3006h = new WeakReference<>(interfaceC0086a);
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR != 0) {
            abstractC0984aR.y0(new AbstractC0984a.b() { // from class: com.android.camera.module.t
                @Override // P5.AbstractC0984a.b
                public final void a(long j10, int i10, int i11, String str, C3497a c3497a) {
                    this.f15691a.lambda$appendCacheImageDecoder$17(j10, i10, i11, null, str, c3497a);
                }
            });
        }
        Log.v(TAG, "[WTP]CacheImageDecoder#init: X");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$doAttach$35(P9.o oVar) {
        if (TextUtils.isEmpty(oVar.e()) || !Xb.t.i(oVar.e())) {
            return;
        }
        Xb.t.b(oVar.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doLaterReleaseCheckTexture$16() {
        this.mCallback.jc(this.mModuleIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Integer lambda$generateDecoderParams$19() {
        return Integer.valueOf(((C3305a) this.mAppStateMgr).f28147c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ RectF[] lambda$getDebugInfo$50(InterfaceC1087o0 interfaceC1087o0) {
        return interfaceC1087o0.v8(this.mCameraManager.o0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$getHandGestureDecoderFactory$0() {
        return Boolean.valueOf(C3294f.t() || C3294f.w());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$handleMessage$56(Message message, V3.B b4) {
        InterfaceC3306b interfaceC3306b = this.mAppStateMgr;
        int i10 = ((C3305a) interfaceC3306b).b;
        C3305a c3305a = (C3305a) interfaceC3306b;
        b4.O1(message.arg1, (360 - (i10 >= 0 ? c3305a.b % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY : (c3305a.b % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY)) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleZslSoundAndAnim$7() {
        Log.i(TAG, "takePicture play sound when up", new Object[0]);
        playCameraSound(0);
        animateCapture();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$hidePostCaptureAlert$52(InterfaceC1087o0 interfaceC1087o0) {
        interfaceC1087o0.Rc(true);
        interfaceC1087o0.ig(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$hidePostCaptureAlert$53(P0 p02) {
        p02.F5();
        p02.s3();
        p02.d4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$isTransitQueueFull$12(AtomicBoolean atomicBoolean, V3.U u10) {
        atomicBoolean.set(u10.isTransitQueueFull());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyFirstFrameArrived$36() {
        updatePreferenceTrampoline(X.j.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onButtonStatusFocused$8(C3497a c3497a) {
        int i10;
        int i11;
        Log.v(TAG, "onButtonStatusFocused: capture down time: " + getImageModuleState().f28960z);
        if (c3497a == null || getImageModuleState().f28960z <= 0) {
            return;
        }
        synchronized (c3497a) {
            i10 = c3497a.b;
        }
        if (i10 != 1) {
            synchronized (c3497a) {
                i11 = c3497a.b;
            }
            if (i11 != 2) {
                Log.v(TAG, "onButtonStatusFocused: button status focusing");
                return;
            }
        }
        Log.d(TAG, "onButtonStatusFocused: reset button status", new Object[0]);
        this.mCameraManager.r().x0(null);
        getImageModuleState().f28960z = 0L;
        this.mCaptureButtonStatus = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onCaptureCompleted$23(O0 o02) {
        Log.d(TAG, "onLongExposeCaptureCompleted", new Object[0]);
        o02.Gh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onCaptureCompleted$24() {
        O0.impl().ifPresent(new i1(16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onCaptureCompleted$25() {
        InterfaceC1064d.impl().ifPresent(new com.android.camera.features.mode.capture.f(8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onFlashReady$9() {
        if (C0998h.j2(this.mCameraManager.getCapabilities())) {
            t0 t0Var = (t0) Z.a.i().v(t0.class);
            if (t0Var != null) {
                InterfaceC3314j interfaceC3314j = this.mCameraManager;
                if (interfaceC3314j != null && interfaceC3314j.r() != null) {
                    CaptureResult captureResultA = this.mCameraManager.r().A();
                    C0996g capabilities = this.mCameraManager.getCapabilities();
                    C2261e c2261e = t0Var.f21962c;
                    if (captureResultA != null && capabilities != null) {
                        byte[] bArr = C0998h.D0(capabilities) ? (byte[]) d6.K.j(captureResultA, d6.I.t1, 47806) : (byte[]) d6.K.j(captureResultA, d6.I.f20842s1, 47806);
                        int iA = P5.L.a(captureResultA);
                        t0Var.f21965h = iA;
                        c2261e.getClass();
                        if (bArr != null && bArr.length != 0) {
                            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
                            int i10 = byteBufferOrder.getInt();
                            c2261e.f21611a = i10;
                            if (i10 > 0) {
                                c2261e.b = new C2261e.a[i10];
                                for (int i11 = 0; i11 < c2261e.f21611a; i11++) {
                                    C2261e.a[] aVarArr = c2261e.b;
                                    C2261e.a aVar = new C2261e.a();
                                    aVarArr[i11] = aVar;
                                    aVar.f21613a = byteBufferOrder.getInt();
                                    c2261e.b[i11].b = byteBufferOrder.getInt();
                                }
                            }
                            Log.d("CaptureExpTimes", "updateForFlashCapture : triggerMode = " + iA + ", " + c2261e, new Object[0]);
                            c2261e.f21612c = iA;
                        }
                    }
                    if (c2261e.f21612c == 0) {
                        this.mNeedDelaySoundForCapture = false;
                        getSuperNightCbImpl().c(0, false);
                        Z.a.i().s(t0.class);
                    } else {
                        this.mNeedDelaySoundForCapture = t0Var.c();
                        getSuperNightCbImpl().c(t0Var.b(), true);
                        this.mNightManager.g(captureResultA, getPreviewSnapParam(), true);
                    }
                }
                if (this.mNeedDelaySoundForCapture) {
                    playCameraSound(9);
                }
            }
            if (com.android.camera.data.data.j.L()) {
                String strA = this.mCameraManager.N().f6521a.a();
                this.mCameraManager.N().f6521a.b();
                String str = l4.C.f23450a;
                String strSubstring = strA != null ? strA.substring(strA.lastIndexOf("/") + 1) : "";
                if (!TextUtils.isEmpty(strSubstring) && (TextUtils.isEmpty(strSubstring) || !strSubstring.startsWith("MV"))) {
                    String strG = N2.g("MV", strSubstring);
                    LogK.i(TAG, "Update image name for night live shot. title = " + strG);
                    N9.f.i(20, strG, Long.valueOf(System.currentTimeMillis()));
                    strA = l4.C.d(strG, FUMediaConstants.IMAGE_FORMAT_JPG);
                }
                if (strA != null) {
                    this.mCameraManager.N().V(strA, isParallel(), isRefuseOffer(), false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onPreviewPixelsRead$20(Bitmap bitmap, int i10, int i11) {
        synchronized (this) {
            AbstractC0984a.InterfaceC0086a interfaceC0086a = this.mAnchorPreviewCb;
            boolean z4 = C3593b.f29847h;
            interfaceC0086a.c(bitmap, i10, i11, C3593b.C0436b.f29857a.e.t2());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onShutter$27(W0 w02) {
        this.mCallback.Cf().w(De.c.f1938a, Boolean.valueOf(!w02.f6857f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onShutter$28() {
        this.mCameraManager.N().f6521a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onShutter$29(W0 w02) {
        playSoundOrReadPixel(w02.f6856c, w02.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onShutter$30() {
        this.mCameraManager.N().f6521a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onShutter$31(W0 w02) {
        playSoundNoPreviewThumbnail(w02.f6857f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onTiltShiftSwitched$41(boolean z4, InterfaceC1087o0 interfaceC1087o0) {
        interfaceC1087o0.L8();
        updatePreferenceTrampoline(2, 5);
        interfaceC1087o0.E3();
        C2290C c2290c = (C2290C) Z.a.i().v(C2290C.class);
        if (c2290c.f21750f) {
            interfaceC1087o0.I3(!z4);
        } else {
            C0996g capabilities = this.mCameraManager.getCapabilities();
            if (capabilities != null) {
                boolean zM = C2290C.m(getModuleIndex(), getActualCameraId(), capabilities);
                c2290c.f21750f = zM;
                if (zM) {
                    interfaceC1087o0.I3(!z4);
                }
            }
        }
        interfaceC1087o0.Kb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$performKeyClicked$45(KeyEvent keyEvent, V3.J j10) {
        return Boolean.valueOf(j10.V1(keyEvent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$performKeyClicked$47(KeyEvent keyEvent, V3.J j10) {
        return Boolean.valueOf(j10.V1(keyEvent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$performMiHandlePressed$49(KeyEvent keyEvent, V3.J j10) {
        return Boolean.valueOf(!j10.k4(keyEvent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playCameraSound$11(V3.a1 a1Var) {
        int iT = this.mModuleStateMgr.t();
        if (a1Var.Ug(140) != 0 || iT == 120 || iT == 160 || iT == 100) {
            return;
        }
        V3.U.impl().ifPresent(new P.a(20));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$prepareForKeyCamera$42(KeyEvent keyEvent, KeyEvent.DispatcherState dispatcherState) {
        return Boolean.valueOf(dispatcherState.isTracking(keyEvent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$prepareNormalCapture$2(V3.U u10) {
        InterfaceC3306b interfaceC3306b = this.mAppStateMgr;
        u10.callRemoteOnPrepareNormalCapture(String.valueOf(-1 == ((C3305a) interfaceC3306b).f28147c ? 0 : ((C3305a) interfaceC3306b).f28147c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ RectF[] lambda$prepareNormalCapture$3(InterfaceC1087o0 interfaceC1087o0) {
        return interfaceC1087o0.v8(this.mCameraManager.o0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareNormalCapture$4() {
        playCameraSound(6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$setFrameAvailable$13() {
        BufferFormat bufferFormat;
        b.C0201b c0201bA;
        G3.f fVar = this.mParalManager;
        fVar.getClass();
        Log.d("ParallelManager", "initParallelSession: E", new Object[0]);
        Camera2Module camera2Module = fVar.f3013a.get();
        if (camera2Module != null) {
            Camera2Module camera2Module2 = fVar.f3013a.get();
            if (camera2Module2 != null) {
                int moduleIndex = camera2Module2.getModuleIndex();
                int rawCallbackType = camera2Module2.getRawCallbackType();
                GraphDescriptorBean graphDescriptorBean = camera2Module2.getGraphDescriptorBean();
                StringBuilder sbJ = A.N.j("ParallelManager", "configParallelSession: algorithmOutputSize = " + camera2Module2.mLoadStreamSizeBase.f28978A, new Object[0], "configParallelSession:         pictureSize = ");
                sbJ.append(camera2Module2.getCameraManager().o0());
                StringBuilder sbJ2 = A.N.j("ParallelManager", sbJ.toString(), new Object[0], "configParallelSession:          outputSize = ");
                sbJ2.append(camera2Module2.mLoadStreamSizeBase.f28979B);
                StringBuilder sbJ3 = A.N.j("ParallelManager", sbJ2.toString(), new Object[0], "configParallelSession:        outputFormat = ");
                sbJ3.append(camera2Module2.mLoadStreamSizeBase.f28981D);
                Log.d("ParallelManager", sbJ3.toString(), new Object[0]);
                C3470n c3470n = camera2Module2.mLoadStreamSizeBase;
                Size sizeO0 = camera2Module2.getCameraManager().o0();
                Size size = c3470n.f28978A;
                if (size != null) {
                    sizeO0 = size;
                }
                boolean z4 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                if (c3593b.F1()) {
                    if (moduleIndex == 163 && sizeO0 != null) {
                        bufferFormat = new BufferFormat(sizeO0.getWidth(), sizeO0.getHeight(), 35, graphDescriptorBean);
                    }
                    if (camera2Module2.mLoadStreamSizeBase.f29008z != null && !com.android.camera.data.data.v.D()) {
                        bufferFormat.setDepthBufferSize(camera2Module2.mLoadStreamSizeBase.f29008z);
                    }
                    Log.d("ParallelManager", "configParallelSession: bufferFormat is " + bufferFormat, new Object[0]);
                    c0201bA = b.c.f12763a.a();
                    if (c0201bA != null) {
                        c0201bA.b(bufferFormat);
                        synchronized (fVar.f3014c) {
                            fVar.b = true;
                        }
                    }
                } else {
                    c3593b.q1();
                }
                if (((rawCallbackType & 40) != 0) && c3470n.f29007y != null) {
                    bufferFormat = moduleIndex == 173 ? new BufferFormat(c3470n.f29007y.getWidth(), c3470n.f29007y.getHeight(), 32, graphDescriptorBean) : new BufferFormat(sizeO0.getWidth(), sizeO0.getHeight(), 35, graphDescriptorBean);
                } else if ((rawCallbackType & 16) == 0 || c3470n.f29007y == null) {
                    bufferFormat = new BufferFormat(sizeO0.getWidth(), sizeO0.getHeight(), 35, graphDescriptorBean);
                } else {
                    bufferFormat = new BufferFormat(sizeO0.getWidth(), sizeO0.getHeight(), 32, graphDescriptorBean);
                    bufferFormat.setBufferFormat(35);
                    Log.d("LoadStreamSizeBase", "configParallelSession: override output format to YUV_420_888", new Object[0]);
                    if (!sizeO0.equals(c3470n.f29007y)) {
                        Locale locale = Locale.ENGLISH;
                        Log.d("LoadStreamSizeBase", A.N.g("configParallelSession: input size: ", c3470n.f29007y.toString(), ", output size: ", sizeO0.toString()), new Object[0]);
                    }
                    if (com.android.camera.data.data.m.d()) {
                        bufferFormat = new BufferFormat(c3470n.f29007y.getWidth(), c3470n.f29007y.getHeight(), 37, graphDescriptorBean);
                    }
                }
                if (camera2Module2.mLoadStreamSizeBase.f29008z != null) {
                    bufferFormat.setDepthBufferSize(camera2Module2.mLoadStreamSizeBase.f29008z);
                }
                Log.d("ParallelManager", "configParallelSession: bufferFormat is " + bufferFormat, new Object[0]);
                c0201bA = b.c.f12763a.a();
                if (c0201bA != null) {
                }
            }
            b.C0201b c0201bA2 = b.c.f12763a.a();
            if (c0201bA2 == null) {
                Log.w("ParallelManager", "initParallelSession: X. Null binder!", new Object[0]);
            } else {
                if (!fVar.f3016g) {
                    fVar.b();
                }
                K moduleCallback = camera2Module.getModuleCallback();
                if (moduleCallback != null) {
                    l4.j jVarL2 = moduleCallback.L2();
                    P9.r rVarC = c0201bA2.c();
                    if (rVarC != null) {
                        rVarC.f7878i = jVarL2;
                    } else {
                        Log.w("LocalParallelService", "setImageSaver: null processor", new Object[0]);
                    }
                }
                com.android.camera.b.b().setOutputPictureSpec(camera2Module.mLoadStreamSizeBase.f28979B.getWidth(), camera2Module.mLoadStreamSizeBase.f28979B.getHeight(), camera2Module.mLoadStreamSizeBase.f28981D);
                boolean z7 = C3593b.f29847h;
                C3593b.C0436b.f29857a.e.getClass();
                com.android.camera.b.this.d = false;
                P9.r rVarC2 = c0201bA2.c();
                if (rVarC2 != null) {
                    rVarC2.f7887r = false;
                } else {
                    Log.w("LocalParallelService", "setSRRequireReprocess: null processor", new Object[0]);
                }
                Log.d("ParallelManager", "initParallelSession: X", new Object[0]);
            }
        }
        checkIntentAndCapture();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$setOrientationParameter$39(Reference reference) {
        Camera2Module camera2Module = (Camera2Module) reference.get();
        if (camera2Module != null) {
            camera2Module.mCameraManager.N().y(((C3305a) camera2Module.mAppStateMgr).f28147c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showPostCaptureAlert$32(InterfaceC1087o0 interfaceC1087o0) {
        interfaceC1087o0.Rc(false);
        interfaceC1087o0.Ze(7);
        interfaceC1087o0.ig(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPostCaptureAlert$33(P0 p02) {
        Handler handler = this.mHandler;
        Objects.requireNonNull(p02);
        handler.post(new RunnableC0571i(p02, 15));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showPostCaptureAlert$34(Optional optional) {
        K k10 = this.mCallback;
        InterfaceC3182c interfaceC3182cZ5 = k10 != null ? k10.Z5() : null;
        if (interfaceC3182cZ5 != null && ((V9SuspendShutterButton) interfaceC3182cZ5).f17055n) {
            interfaceC3182cZ5.setSuspendShutterVisibility(2);
        }
        ((InterfaceC1069f0) optional.get()).show();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startNormalCapture$5() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startNormalCapture$6(FragmentActivity fragmentActivity) {
        Xb.p.b(fragmentActivity, null, Global.getApplication().getResources().getText(R.string.gnf), Global.getApplication().getText(R.string.fg5), new A3.G(1), null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006b A[Catch: all -> 0x0040, IllegalStateException -> 0x0108, TryCatch #0 {all -> 0x0040, blocks: (B:3:0x0001, B:5:0x0007, B:9:0x0012, B:11:0x0020, B:13:0x0024, B:15:0x002d, B:17:0x0035, B:21:0x0044, B:23:0x0048, B:24:0x0065, B:26:0x006b, B:28:0x0078, B:29:0x007c, B:30:0x008a, B:32:0x0090, B:34:0x009d, B:35:0x00a1, B:36:0x00a5, B:37:0x00a9, B:39:0x00af, B:40:0x00b9, B:42:0x00bf, B:44:0x00c7, B:46:0x00cd, B:47:0x00d5, B:48:0x00d9, B:50:0x00df, B:52:0x00eb, B:54:0x00f3, B:56:0x0103), top: B:62:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0090 A[Catch: all -> 0x0040, IllegalStateException -> 0x0108, TryCatch #0 {all -> 0x0040, blocks: (B:3:0x0001, B:5:0x0007, B:9:0x0012, B:11:0x0020, B:13:0x0024, B:15:0x002d, B:17:0x0035, B:21:0x0044, B:23:0x0048, B:24:0x0065, B:26:0x006b, B:28:0x0078, B:29:0x007c, B:30:0x008a, B:32:0x0090, B:34:0x009d, B:35:0x00a1, B:36:0x00a5, B:37:0x00a9, B:39:0x00af, B:40:0x00b9, B:42:0x00bf, B:44:0x00c7, B:46:0x00cd, B:47:0x00d5, B:48:0x00d9, B:50:0x00df, B:52:0x00eb, B:54:0x00f3, B:56:0x0103), top: B:62:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00af A[Catch: all -> 0x0040, IllegalStateException -> 0x0108, LOOP:2: B:37:0x00a9->B:39:0x00af, LOOP_END, TryCatch #0 {all -> 0x0040, blocks: (B:3:0x0001, B:5:0x0007, B:9:0x0012, B:11:0x0020, B:13:0x0024, B:15:0x002d, B:17:0x0035, B:21:0x0044, B:23:0x0048, B:24:0x0065, B:26:0x006b, B:28:0x0078, B:29:0x007c, B:30:0x008a, B:32:0x0090, B:34:0x009d, B:35:0x00a1, B:36:0x00a5, B:37:0x00a9, B:39:0x00af, B:40:0x00b9, B:42:0x00bf, B:44:0x00c7, B:46:0x00cd, B:47:0x00d5, B:48:0x00d9, B:50:0x00df, B:52:0x00eb, B:54:0x00f3, B:56:0x0103), top: B:62:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bf A[Catch: all -> 0x0040, IllegalStateException -> 0x0108, TryCatch #0 {all -> 0x0040, blocks: (B:3:0x0001, B:5:0x0007, B:9:0x0012, B:11:0x0020, B:13:0x0024, B:15:0x002d, B:17:0x0035, B:21:0x0044, B:23:0x0048, B:24:0x0065, B:26:0x006b, B:28:0x0078, B:29:0x007c, B:30:0x008a, B:32:0x0090, B:34:0x009d, B:35:0x00a1, B:36:0x00a5, B:37:0x00a9, B:39:0x00af, B:40:0x00b9, B:42:0x00bf, B:44:0x00c7, B:46:0x00cd, B:47:0x00d5, B:48:0x00d9, B:50:0x00df, B:52:0x00eb, B:54:0x00f3, B:56:0x0103), top: B:62:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean lambda$updateDecodePreview$37(final ba.d dVar, final Image image, AbstractC0984a abstractC0984a, int i10) {
        boolean z4;
        ArrayList arrayList;
        Iterator it;
        ba.h hVar;
        synchronized (dVar) {
            try {
                kotlin.jvm.internal.l.f(image, "image");
                if (!dVar.f11470a.isEmpty()) {
                    We.n nVarW = Ag.a.w(new InterfaceC2906a() { // from class: ba.c
                        @Override // lf.InterfaceC2906a
                        public final Object invoke() {
                            d dVar2 = dVar;
                            Image image2 = image;
                            i iVar = dVar2.b;
                            synchronized (iVar) {
                                try {
                                    l.f(image2, "image");
                                    h hVarPoll = iVar.f11480c.poll();
                                    if (hVarPoll != null) {
                                        if (hVarPoll.b(image2, iVar.b)) {
                                            return hVarPoll;
                                        }
                                        iVar.e--;
                                    }
                                    if (iVar.e >= iVar.f11479a) {
                                        return null;
                                    }
                                    boolean z7 = iVar.b;
                                    o imageBuffer = iVar.d;
                                    l.f(imageBuffer, "imageBuffer");
                                    h hVar2 = new h(image2, z7);
                                    hVar2.f11478g = imageBuffer;
                                    hVar2.e = iVar;
                                    iVar.e++;
                                    return hVar2;
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    });
                    if (!ba.d.e || dVar.f11471c == null) {
                        z4 = false;
                        List listN0 = Xe.u.n0(dVar.f11470a.values(), new ba.e(0));
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : listN0) {
                            if (((AbstractC1364a) obj).h()) {
                                arrayList2.add(obj);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        arrayList = new ArrayList();
                        for (Object obj2 : arrayList2) {
                            if (((AbstractC1364a) obj2).f()) {
                                arrayList3.add(obj2);
                            } else {
                                arrayList.add(obj2);
                            }
                        }
                        it = arrayList3.iterator();
                        while (it.hasNext()) {
                            ((AbstractC1364a) it.next()).i(image);
                        }
                        if (arrayList.isEmpty()) {
                            ba.h hVar2 = (ba.h) nVarW.getValue();
                            if (hVar2 != null) {
                                int size = arrayList.size();
                                for (int i11 = 0; i11 < size; i11++) {
                                    hVar2.f11477f.incrementAndGet();
                                }
                                Iterator it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    ((AbstractC1364a) it2.next()).j(hVar2);
                                }
                            }
                        } else if (z4 && (hVar = (ba.h) nVarW.getValue()) != null) {
                            ba.i iVar = dVar.b;
                            iVar.getClass();
                            if (iVar.f11480c.size() + 1 <= iVar.e) {
                                iVar.f11480c.offer(hVar);
                            }
                        }
                    } else {
                        int i12 = dVar.d + 1;
                        dVar.d = i12;
                        if (i12 == ba.d.f11469f) {
                            ba.h hVar3 = (ba.h) nVarW.getValue();
                            if (hVar3 != null) {
                                d.a.a(hVar3, dVar.f11471c, "preview_decode", "", "");
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            dVar.d = 0;
                        }
                        List listN02 = Xe.u.n0(dVar.f11470a.values(), new ba.e(0));
                        ArrayList arrayList22 = new ArrayList();
                        while (r2.hasNext()) {
                        }
                        ArrayList arrayList32 = new ArrayList();
                        arrayList = new ArrayList();
                        while (r3.hasNext()) {
                        }
                        it = arrayList32.iterator();
                        while (it.hasNext()) {
                        }
                        if (arrayList.isEmpty()) {
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$updateDecodePreview$38(AbstractC0984a abstractC0984a) {
        Log.v(TAG, "[WTP] mCacheImageDecoder#startDecode E");
        if (this.mCacheImageDecoder != null) {
            Log.v(TAG, "[WTP] mCacheImageDecoder#startDecode startDecode");
            if (abstractC0984a != null) {
                abstractC0984a.b1(null, this.mCacheImageDecoder.f3009k);
            }
            G3.e eVar = this.mCacheImageDecoder;
            eVar.getClass();
            Log.d("CacheImageDecoder", "start decode", new Object[0]);
            if (eVar.e.compareAndSet(false, true)) {
                Log.d("CacheImageDecoder", "cache image start decode success", new Object[0]);
            }
        }
        Log.v(TAG, "[WTP] mCacheImageDecoder#startDecode X");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateEnablePreviewThumbnail$26(K k10) {
        k10.Eg(getEnabledPreviewThumbnail());
    }

    private boolean needZslSound(a1 a1Var) {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.y0()) {
            return a1Var.f6990c;
        }
        boolean z7 = (a1Var == null || a1Var.f6993h != 2 || a1Var.f6991f == 0 || a1Var.f6989a == -1 || !a1Var.f6990c || this.mNeedDelaySoundForCapture) ? false : true;
        if (z7 && C3479w.e(this.mModuleIndex)) {
            return false;
        }
        return z7;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void onCameraOpened() {
        String strI;
        e6.o[] oVarArr;
        int i10;
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if (!this.mCameraManager.x0() && ((i10 = this.mModuleIndex) == 163 || i10 == 205)) {
            EffectController.q().H(capabilities == null ? 0 : capabilities.g(false));
        } else if (this.mModuleIndex == 171) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
            EffectController.q().H(capabilities == null ? 0 : capabilities.g(true));
        } else {
            EffectController.q().H(0);
        }
        initializeFocusManager();
        initZoomMapControllerIfNeeded();
        updatePreferenceTrampoline(X.j.f9984a);
        if (this.mParalManager.e) {
            if (this.mModuleIndex == 171) {
                if (capabilities.f7318k0 == null) {
                    d6.J<CameraCharacteristics.Key<byte[]>> j10 = C2215h.f20904F;
                    if (capabilities.B0(j10.b())) {
                        capabilities.f7318k0 = (byte[]) d6.K.g(capabilities.d, j10, d6.K.f20871a);
                    } else {
                        capabilities.f7318k0 = new byte[0];
                    }
                }
                byte[] bArr = capabilities.f7318k0;
                String calibrationDataFileName = getCalibrationDataFileName(this.mCameraManager.r().f6950a);
                if (bArr != null && bArr.length != 0) {
                    Wb.b.a(bArr.length, calibrationDataFileName, bArr);
                }
            }
            this.mParalManager.b();
        }
        if (C0998h.j1(capabilities) && C0998h.i(capabilities) == F3.f.T().F()) {
            if (capabilities.f7090E2 == null) {
                d6.J<CameraCharacteristics.Key<byte[]>> j11 = C2215h.f21000Z0;
                if (capabilities.B0(j11.b())) {
                    byte[] bArr2 = (byte[]) d6.K.g(capabilities.d, j11, 57005);
                    if (bArr2 == null || bArr2.length < 8) {
                        Locale locale = Locale.ENGLISH;
                        Log.d("SatFusionCalibrationData", C0644w3.i("Expected size should be 8, but got: ", bArr2 == null ? 0 : bArr2.length), new Object[0]);
                        oVarArr = null;
                    } else {
                        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr2).order(ByteOrder.nativeOrder());
                        ArrayList arrayList = new ArrayList();
                        while (byteBufferOrder.hasRemaining()) {
                            int i11 = byteBufferOrder.getInt();
                            int i12 = byteBufferOrder.getInt();
                            byte[] bArr3 = new byte[i12];
                            byteBufferOrder.get(bArr3);
                            arrayList.add(new e6.o(i11, i12, bArr3));
                        }
                        oVarArr = new e6.o[arrayList.size()];
                        for (int i13 = 0; i13 < arrayList.size(); i13++) {
                            oVarArr[i13] = (e6.o) arrayList.get(i13);
                        }
                    }
                    capabilities.f7090E2 = oVarArr;
                    Log.d("CameraCapabilities", "getSatFusionCalibrationDataArray: " + Arrays.deepToString(capabilities.f7090E2), new Object[0]);
                } else {
                    Log.d("CameraCapabilities", "getSatFusionCalibrationInfoArray: tag undefined", new Object[0]);
                    capabilities.f7090E2 = new e6.o[0];
                }
            }
            e6.o[] oVarArr2 = capabilities.f7090E2;
            if (oVarArr2 != null && oVarArr2.length != 0) {
                for (e6.o oVar : oVarArr2) {
                    int i14 = oVar.f21635a;
                    if (i14 == 20) {
                        strI = "back_dual_camera_caldata.bin";
                    } else if (i14 == 21) {
                        strI = "back_dual_camera_caldata_wu.bin";
                    } else if (i14 != 1310720) {
                        if (i14 == 1310743) {
                            strI = "back_dual_camera_caldata_tut.bin";
                        } else if (i14 != 1376256) {
                            if (i14 != 1507348) {
                                strI = C0644w3.i("back_dual_camera_caldata_", i14);
                            }
                        }
                    }
                    byte[] bArr4 = oVar.f21636c;
                    int i15 = oVar.b;
                    if (Wb.b.a(i15, strI, bArr4)) {
                        Log.d("CalibrationUtil", "Sat fusion calibration data successfully saved: %d@%s@%d", Integer.valueOf(i14), strI, Integer.valueOf(i15));
                    } else {
                        Log.d("CalibrationUtil", "Sat fusion calibration data not saved: %d@%s@%d", Integer.valueOf(i14), strI, Integer.valueOf(i15));
                    }
                }
            }
        }
        if (!needKeepCoverView()) {
            startPreviewOnCameraOpened();
        }
        updateAutoHibernation();
        this.mOnResumeTime = SystemClock.uptimeMillis();
        this.mHandler.sendEmptyMessage(4);
        this.mHandler.sendEmptyMessage(31);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    private void performMiHandlePressed(int i10, KeyEvent keyEvent) {
        if (((Boolean) V3.J.impl().map(new C0919k(keyEvent, 2)).orElse(Boolean.FALSE)).booleanValue()) {
            doKeyShutterLongPress(i10, keyEvent, true);
        } else if (keyEvent.getRepeatCount() == 0) {
            doKeyShutterSnap(i10, keyEvent);
        }
    }

    private boolean prepareForKeyCamera(KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return ((Boolean) getWindowOpt().map(new A3.V(10)).map(new C0665b0(13)).map(new M5.b(keyEvent, 1)).orElse(Boolean.FALSE)).booleanValue();
        }
        keyEvent.startTracking();
        return true;
    }

    private void prepareNoParallelQuickShotStatus(@Nullable a1.a aVar) {
        boolean z4 = this.mCameraManager.y0(aVar) || this.mCameraManager.j0();
        if (!this.mParalManager.e && z4) {
            if (this.mCameraManager.x0()) {
                this.mFixedShot2ShotTime = (int) getFixTimeFrontCamera();
            } else {
                this.mFixedShot2ShotTime = (int) getFixTimeBackCamera();
            }
            if (this.mFixedShot2ShotTime <= 0) {
                boolean z7 = C3593b.f29847h;
                this.mFixedShot2ShotTime = C3593b.C0436b.f29857a.e.O();
            }
        }
        if (this.mFixedShot2ShotTime <= 0) {
            this.mDelayTimeReturned = true;
            return;
        }
        this.mHandler.removeMessages(75);
        this.mHandler.sendEmptyMessageDelayed(75, this.mFixedShot2ShotTime);
        Log.d(TAG, "prepareNoParallelQuickShotStatus: send MSG_FIXED_SNAP_SHOT_DELAY_TIME " + this.mFixedShot2ShotTime, new Object[0]);
        this.mDelayTimeReturned = false;
    }

    private void prepareQuickShotStatus(@Nullable a1.a aVar) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.y0() || !isNeedFixedShotTime(aVar) || this.mMultiCap.d) {
            this.mFixedShot2ShotTime = -1;
            this.mIsHighQualityQuickShotEnabled = false;
            this.mIsQuickShotEnabled = false;
            this.mIsHighQualityQuickShotBurstShot = false;
            this.mIsMfHdrQuickShotEnabled = false;
        } else {
            if (this.mCameraManager.x0()) {
                this.mFixedShot2ShotTime = (int) getFixTimeFrontCamera();
            } else {
                this.mFixedShot2ShotTime = (int) getFixTimeBackCamera();
            }
            if (this.mFixedShot2ShotTime <= 0) {
                this.mFixedShot2ShotTime = c3593b.e.O();
            }
        }
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if (abstractC0984aR == null || capabilities == null) {
            return;
        }
        abstractC0984aR.s().f6666c3 = this.mIsHighQualityQuickShotEnabled;
        abstractC0984aR.s().f6670d3 = this.mIsQuickShotEnabled;
        abstractC0984aR.s().f6686h2 = this.mIsMfHdrQuickShotEnabled;
        if ((capabilities.U() & 2097152) == 0 || abstractC0984aR.w() <= 0) {
            P5.H h10 = this.mCameraManager.N().f6521a;
            if (h10.f6624S0) {
                h10.f6624S0 = false;
            }
        } else {
            P5.H h11 = this.mCameraManager.N().f6521a;
            if (!h11.f6624S0) {
                h11.f6624S0 = true;
            }
        }
        Log.d(TAG, "fixShotTime: " + this.mFixedShot2ShotTime, new Object[0]);
        if (this.mFixedShot2ShotTime != -1) {
            abstractC0984aR.f6959m = true;
            if (this.mFixedShot2ShotTime > 0) {
                this.mHandler.removeMessages(59);
                this.mHandler.sendEmptyMessageDelayed(59, this.mFixedShot2ShotTime);
                Log.d(TAG, ":send MSG_FIXED_SHOT2SHOT_TIME_OUT " + this.mFixedShot2ShotTime, new Object[0]);
            }
        } else {
            abstractC0984aR.f6959m = false;
        }
        abstractC0984aR.s().f6706l3 = isQuickShotMultiFrameToZsl();
    }

    private void processQuickViewParam(P9.o oVar, P5.N n5) {
        W0 w02 = n5.f6805a;
        boolean z4 = w02 != null && w02.f6855a;
        boolean z7 = w02 != null && w02.b;
        boolean z10 = w02 != null && w02.f6856c;
        boolean z11 = w02 != null && w02.d;
        oVar.f7734C = isNeedThumbnail(z4, z7);
        Log.d(TAG, "onCaptureStart: quickShotAnimation: " + z4 + ", anchorFrame: " + z7 + ", doAnchor: " + z10 + ", doAnchorPixel: " + z11, new Object[0]);
        if (z4) {
            return;
        }
        if (com.android.camera.data.data.j.X() && getEnabledPreviewThumbnail()) {
            boolean z12 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.y0()) {
                com.android.camera.data.data.j.v0(false);
                return;
            }
        }
        if (getEnabledPreviewThumbnail()) {
            return;
        }
        boolean z13 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.J3()) {
            return;
        }
        if (!Z.a.i().E() || oVar.f7733B <= 1) {
            Log.d(TAG, "single capture shutter", new Object[0]);
            onShutter(w02, 0);
            com.android.camera.data.data.j.v0(true);
        }
    }

    private void recordCurrentCameraInfo() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        CameraCharacteristics cameraCharacteristics = capabilities == null ? null : capabilities.d;
        this.mFocalLengths = (float[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
        this.mApertures = (float[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_APERTURES);
    }

    private void resetHandGesture() {
        if (!com.android.camera.data.data.o.L() || getModuleCallback() == null) {
            return;
        }
        getModuleCallback().Fb().d(C1172c.class);
        Log.d(TAG, "resetHandGesture: done", new Object[0]);
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    private void sendDelayTimeMessage() {
        long fixTimeFrontCamera = this.mCameraManager.x0() ? getFixTimeFrontCamera() : getFixTimeBackCamera();
        if (fixTimeFrontCamera <= 0) {
            this.mDelayTimeReturned = true;
            return;
        }
        this.mHandler.removeMessages(75);
        this.mHandler.sendEmptyMessageDelayed(75, fixTimeFrontCamera);
        this.mDelayTimeMessageSent = true;
        this.mDelayTimeReturned = false;
        Log.d(TAG, V1.A.c(fixTimeFrontCamera, "HQQuickShot : send MSG_FIXED_SNAP_SHOT_DELAY_TIME "), new Object[0]);
    }

    private void setPictureOrientation() {
        if (this.mCallback != null) {
            C3305a c3305a = (C3305a) getAppStateMgr();
            c3305a.f28158p = this.mCallback.zh().d ? c3305a.f28147c : c3305a.d;
            int i10 = c3305a.f28147c;
            if (i10 == -1) {
                i10 = 0;
            }
            c3305a.f28159q = i10;
        }
    }

    private void setupPhotoSaveInterceptors(P9.o oVar) {
        Bb.a aVar = new Bb.a();
        appendPhotoSaveInterceptors(aVar);
        oVar.f7795u0 = aVar;
        Log.d(TAG, "setupPhotoSaveInterceptors: img=" + oVar.f7786q + ", chainHash=" + aVar.hashCode() + ", parallelTaskDataHash=" + oVar.hashCode(), new Object[0]);
    }

    private boolean shouldApplyEdgeWideLDC() {
        if (Z.a.f().g("pref_camera_edge_wide_ldc_key", false)) {
            return supportEdgeWideLDC();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean shouldDoMultiFrameCapture(@Nullable CaptureResult captureResult, @Nullable a1.a aVar) {
        boolean z4;
        boolean z7;
        int i10;
        boolean z10;
        C0996g capabilities = this.mCameraManager.getCapabilities();
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        P5.H hS = abstractC0984aR != null ? abstractC0984aR.s() : null;
        boolean z11 = true;
        boolean z12 = (hS == null || hS.f6680g0 == 0) ? false : true;
        boolean z13 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean z14 = !(c3593b.e.g() && z12) && this.mMutexModePicker.a();
        if (z14 && aVar != null && captureResult != null) {
            Byte b4 = (Byte) d6.K.j(captureResult, d6.I.f20744Q, 47806);
            Log.i(TAG, "preview trigger hdr " + b4, new Object[0]);
            if (b4 == null || b4.byteValue() == 0) {
                z14 = false;
            } else {
                aVar.f7017a = true;
                aVar.b = P5.c1.d(this.mCameraManager, aVar, captureResult, hS);
            }
        }
        this.mCameraManager.r().s().f6645X2 = 0;
        this.mCameraManager.r().s().Y2 = 0;
        AbstractC0984a abstractC0984aR2 = this.mCameraManager.r();
        C0491 c0491 = c3593b.e;
        if (abstractC0984aR2 != null && c0491.h7() && this.mCameraManager.r().W() && C0998h.R0(capabilities)) {
            Log.d(TAG, "shouldDoMultiFrameCapture: return false in case of flash", new Object[0]);
            return false;
        }
        if (this.mModuleIndex == 167) {
            c0491.getClass();
        }
        if (this.mUpscaleImageWithSR) {
            Log.d(TAG, "shouldDoMultiFrameCapture: SR is enabled for upscaling image", new Object[0]);
            return true;
        }
        if (!c0491.j6() || this.mCameraManager.N().f6521a.f6734r1) {
            z4 = false;
        } else {
            z4 = !this.mHHTDisabled && (this.mCameraManager.x0() || (this.mModuleIndex != 171 || c0491.U5()));
            StringBuilder sbH = A.P.h("shouldDoMultiFrameCapture: isShouldDoHHT=", ", isHHTDisabled=", z4);
            sbH.append(this.mHHTDisabled);
            Log.d(TAG, sbH.toString(), new Object[0]);
        }
        boolean z15 = this.mCameraManager.r() != null && this.mCameraManager.N().f6521a.f6734r1;
        boolean z16 = this.mMutexModePicker.b() && !z15;
        boolean zCheckMotionStatus = checkMotionStatus(this.mCameraManager.r(), capabilities);
        Log.d(TAG, "shouldDoMultiFrameCapture: shouldDoSR: " + z16 + ", isMotionExisted: " + zCheckMotionStatus + ", isSuperNightSePriority: " + z15, new Object[0]);
        if (zCheckMotionStatus) {
            if (z16) {
                boolean zW = com.android.camera.data.data.h.W(this.mModuleIndex);
                this.mMFNRReplaceSRWhenMotion = zW;
                z16 = !zW;
                updateMfnr(true);
                Log.d(TAG, "shouldDoMultiFrameCapture: shouldDoSR：" + z16, new Object[0]);
            }
            int i11 = this.mModuleIndex;
            boolean z17 = C3594c.f29863i;
            if (!z17 || Z.a.f().O()) {
                C0996g c0996gP = F3.f.T().P();
                if (c0996gP != null) {
                    int iH = c0996gP.h();
                    boolean z18 = ((iH & 2) == 0 || (iH & 1) == 0 || i11 != 163) ? false : true;
                    if (c0996gP != null) {
                        int iH2 = c0996gP.h();
                        boolean z19 = ((iH2 & 512) == 0 || (iH2 & 256) == 0 || i11 != 171) ? false : true;
                        z7 = z18 || z19;
                        this.mCameraManager.r().s().getClass();
                        Log.d(TAG, "shouldDoMultiFrameCapture: isMotionCapture：" + z7 + " shouldDoSR: " + z16, new Object[0]);
                        if (z17 && !z16) {
                            if (z7) {
                                if (needMixQuickShot() && c0491.V4()) {
                                    Log.d(TAG, "shouldDoMultiFrameCapture：use mfnr replace AIS", new Object[0]);
                                    return false;
                                }
                                if (z14 && com.android.camera.data.data.h.k0(this.mModuleIndex)) {
                                    this.mCameraManager.r().s().f6645X2 = 4;
                                    Log.d(TAG, "shouldDoMultiFrameCapture：select AIS2 in HDR & motion scenario", new Object[0]);
                                    return false;
                                }
                                this.mCameraManager.r().s().f6645X2 = 3;
                                Log.d(TAG, "shouldDoMultiFrameCapture：select AIS1 in motion scenario", new Object[0]);
                                return false;
                            }
                            if (com.android.camera.data.data.h.E0(this.mCameraManager.getCapabilities())) {
                                this.mCameraManager.r().s().f6645X2 = 4;
                                Log.d(TAG, "shouldDoMultiFrameCapture: select AIS2 in device that supports AIS2", new Object[0]);
                                return false;
                            }
                            if (com.android.camera.data.data.h.D0(this.mCameraManager.getCapabilities())) {
                                this.mCameraManager.r().s().f6645X2 = 3;
                                Log.d(TAG, "shouldDoMultiFrameCapture: select AIS1 in device that supports AIS1", new Object[0]);
                                return false;
                            }
                        }
                    }
                }
            }
        } else {
            if (this.mMFNRReplaceSRWhenMotion) {
                this.mMFNRReplaceSRWhenMotion = false;
                updateMfnr(true);
            }
            z7 = false;
        }
        int i12 = this.mModuleIndex;
        if (i12 == 173) {
            boolean zX0 = this.mCameraManager.x0();
            z10 = (zX0 && c0491.h6()) || (!zX0 && c0491.V5());
        } else {
            if (z15) {
                i10 = 163;
                if (i12 == 163 && aVar != null) {
                    boolean zM3 = C0998h.m3(capabilities);
                    aVar.f7009Q = zM3;
                    z10 = zM3;
                }
            } else {
                i10 = 163;
            }
            if (i12 == i10 && aVar != null) {
                if (C3594c.f29863i) {
                    c0491.getClass();
                }
                this.mShouldDoMFNR = false;
            }
        }
        if (!z14 && !z4 && !this.mShouldDoMFNR && !z16 && !z10 && !z7) {
            z11 = false;
        }
        StringBuilder sbH2 = A.P.h("shouldDoMultiFrameCapture: ", " | ", z11);
        sbH2.append(this.mShouldDoMFNR);
        Log.d(TAG, sbH2.toString(), new Object[0]);
        return z11;
    }

    @JacocoIgnore(ignore = false, key = "supportMfHdrQuickShot", type = 0)
    private boolean shouldEnableMfHdrQuickShot() {
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.x6()) {
            Log.d(TAG, "shouldEnableMfHdrQuickShot: no supportMfHdrQuickShot", new Object[0]);
            return false;
        }
        if (!this.mMutexModePicker.a()) {
            Log.d(TAG, "shouldEnableMfHdrQuickShot: no HDR", new Object[0]);
            return false;
        }
        if (36869 == this.mOperatingMode || isIn3OrMoreSatMode() || this.mCameraManager.s()) {
            this.mParalManager.getClass();
            if (!((Boolean) Optional.ofNullable(b.c.f12763a.a()).map(new C0714o0(5)).orElse(Boolean.TRUE)).booleanValue()) {
                return true;
            }
            Log.d(TAG, "shouldEnableMfHdrQuickShot: LocalBinder is null or parallel task idle", new Object[0]);
            return false;
        }
        Log.d(TAG, "shouldEnableMfHdrQuickShot: mOperatingMode: " + this.mOperatingMode + ",isIn3OrMoreSatMode: " + isIn3OrMoreSatMode() + ",isInMultiSurfaceSatMode: " + this.mCameraManager.s(), new Object[0]);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean shouldResetStatusToIdle(long j10, boolean z4) {
        boolean z7;
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        boolean z10 = abstractC0984aR != null && abstractC0984aR.S(j10);
        boolean z11 = abstractC0984aR != null && abstractC0984aR.Y(j10);
        Log.d(TAG, "mMultiSnapStatus: " + this.mMultiCap.d + ", mBlockQuickShot: " + getNeedBlockQuickShot() + ", isQuickShot: " + z11 + ", isHighQualityQuickShot: " + z10 + ", isParallel = " + this.mParalManager.e, new Object[0]);
        if (C3593b.P() && !z4 && !this.mMultiCap.d) {
            return true;
        }
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.T1()) {
            InterfaceC3314j interfaceC3314j = this.mCameraManager;
            getPreviewSnapParam();
            z7 = !interfaceC3314j.j0();
        }
        if (needKeepCoverView() || this.mMultiCap.d || !getNeedBlockQuickShot() || this.mFixedShot2ShotTime != -1 || z11 || z10) {
            return false;
        }
        if (this.mCameraManager.y0(getPreviewSnapParam()) && !z7 && this.mIsNeedWaitMtkQuickShotReturned) {
            return false;
        }
        if (this.mCameraManager.U()) {
            C0491 c0491 = c3593b.e;
            if (!c0491.P5() && !c0491.g3()) {
                return false;
            }
        }
        return true;
    }

    private static boolean shouldShotOneByOne(AbstractC0984a abstractC0984a) {
        return Z.a.f().Q() && s3.k.a(abstractC0984a);
    }

    private void showPostCaptureAlert() {
        if (isCaptureAlertShown()) {
            return;
        }
        enableCameraControls(false);
        this.mCameraManager.I0().M0();
        stopFaceDetection(true);
        if (!Z.a.f().L()) {
            pausePreview();
        }
        InterfaceC1087o0.impl().ifPresent(new com.android.camera.features.mode.capture.j(12));
        g.a.f8386a.d(P0.class).ifPresent(new A3.B(this, 15));
        V3.X.impl().ifPresent(new com.android.camera.fragment.s(6, (byte) 0));
        Optional<InterfaceC1069f0> optionalImpl = InterfaceC1069f0.impl();
        if (optionalImpl.isPresent()) {
            this.mHandler.post(new RunnableC0578j1(7, this, optionalImpl));
        } else {
            Log.w(TAG, "showPostCaptureAlert: lost BaseDelegate", new Object[0]);
        }
    }

    @JacocoForceIgnore
    private void startPreviewOnCameraOpened() {
        try {
            startPreview();
        } catch (RuntimeException e2) {
            Log.e(TAG, "Failed to start preview", e2);
            throw new IllegalStateException(e2);
        }
    }

    private void unregisterSensor() {
        if (this.mCallback != null) {
            if (this.mModuleStateMgr.g()) {
                this.mCallback.zh().j(false);
            }
            this.mCallback.zh().l(false);
        }
        this.mIsShowLyingDirectHintStatus = -1;
        this.mHandler.removeMessages(58);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiShutter", type = 2)
    private void updateAiShutter() {
        if (com.android.camera.data.data.h.O0(this.mCameraManager.getCapabilities())) {
            this.mIsAiShutterOn = com.android.camera.data.data.h.e0(this.mModuleIndex);
            byte bF = com.android.camera.data.data.o.F(this.mModuleIndex) ? com.android.camera.data.data.h.f(this.mIsAiShutterOn) : (byte) 0;
            P5.H h10 = this.mCameraManager.N().f6521a;
            if (bF != h10.f6665c2) {
                h10.f6665c2 = bF;
            }
        }
    }

    private void updateAlgorithmName() {
        String strL;
        int iM = (this.mModuleIndex == 171 && C0998h.w1(this.mCameraManager.getCapabilities())) ? ((f0.b0) Z.a.i().v(f0.b0.class)).f21786a.f29876i : C0998h.m(this.mCameraManager.getCapabilities());
        if (this.mCameraManager.N().f6521a.f6668d1) {
            boolean zK = Z.a.f().K();
            if (iM != 255 && (!zK ? iM < 0 || iM >= 128 : iM < 128 || iM >= 255)) {
                strL = Bg.l.l(iM, Z.a.f().K());
            } else {
                boolean z4 = C3593b.f29847h;
                strL = C3593b.C0436b.f29857a.e.J() > 0 ? "soft-portrait-enc" : "soft-portrait";
            }
        } else {
            strL = this.mModuleIndex == 171 ? this.mCameraManager.getCapabilities() != null ? Bg.l.l(iM, Z.a.f().K()) : "portrait" : this.mMutexModePicker.b != 1 ? "" : "HDR";
        }
        Log.d(TAG, "updateAlgorithmName:".concat(strL), new Object[0]);
        this.mAlgorithmName = strL;
    }

    private boolean updateAnchorFramePreview() {
        boolean zSupportAnchorFrameAsThumbnail = supportAnchorFrameAsThumbnail();
        this.mSupportAnchorFrame = zSupportAnchorFrameAsThumbnail;
        return zSupportAnchorFrameAsThumbnail;
    }

    private void updateCameraConfig() {
        Size size;
        P5.G gN = this.mCameraManager.N();
        Size size2 = com.android.camera.data.data.v.D() ? null : this.mLoadStreamSizeBase.f29008z;
        if (!Objects.equals(gN.f6521a.f6698k, size2)) {
            P5.H h10 = gN.f6521a;
            if (!Objects.equals(h10.f6698k, size2)) {
                h10.f6698k = size2;
            }
        }
        int rawCallbackType = getRawCallbackType();
        this.mRawCallbackType = rawCallbackType;
        if (rawCallbackType != 0) {
            if (this.mLoadStreamSizeBase.f29007y == null) {
                Locale locale = Locale.ENGLISH;
                Log.w(TAG, K2.j.g(rawCallbackType, "startPreview: force reset raw callback type from ", " to 0"), new Object[0]);
                this.mRawCallbackType = 0;
            } else {
                Log.d(TAG, "startPreview: set SensorRawImageSize with " + this.mLoadStreamSizeBase.f29007y, new Object[0]);
                P5.G gN2 = this.mCameraManager.N();
                Size size3 = this.mLoadStreamSizeBase.f29007y;
                if (!Objects.equals(gN2.f6521a.f6712n, size3)) {
                    P5.H h11 = gN2.f6521a;
                    if (!Objects.equals(h11.f6712n, size3)) {
                        h11.f6712n = size3;
                    }
                }
            }
        }
        if (this.mParalManager.e && this.mModuleIndex == 171) {
            Log.d(TAG, "startPreview: set SubPictureSize with " + this.mLoadStreamSizeBase.f29004v, new Object[0]);
            P5.G gN3 = this.mCameraManager.N();
            Size size4 = this.mLoadStreamSizeBase.f29004v;
            if (!Objects.equals(gN3.f6521a.f6717o, size4)) {
                P5.H h12 = gN3.f6521a;
                if (!Objects.equals(h12.f6717o, size4)) {
                    h12.f6717o = size4;
                }
            }
            Size size5 = this.mLoadStreamSizeBase.f29005w;
            if (size5 != null && !Hg.g.s(size5) && (size = this.mLoadStreamSizeBase.f29006x) != null && !Hg.g.s(size)) {
                this.mCameraManager.N().f6521a.f6769z = this.mLoadStreamSizeBase.f29005w;
                this.mCameraManager.N().f6521a.f6547A = this.mLoadStreamSizeBase.f29006x;
            }
        }
        updateConfigQcfa();
    }

    @JacocoIgnore(ignore = false, key = "isSupportPixelModeCustomSize", type = 2)
    private void updateCaptureHint() {
        if (com.android.camera.data.data.j.X() && Z.a.i().B()) {
            this.mCameraManager.N().f6521a.f6692i3 = d6.s.f21257L3;
        }
    }

    private void updateConfigQcfa() {
        boolean zA = C3464h.a(this.mCameraManager.getCapabilities(), this.mParalManager.e, this.mCameraManager.V());
        Log.d(TAG, A.O.b("[QCFA]startPreview: set qcfa enable ", zA), new Object[0]);
        this.mCameraManager.N().f6521a.f6729q1 = zA;
        if (zA) {
            Log.d(TAG, "startPreview: set binning picture size with " + this.mLoadStreamSizeBase.f28991i, new Object[0]);
            P5.G gN = this.mCameraManager.N();
            Size size = this.mLoadStreamSizeBase.f28991i;
            if (!Objects.equals(gN.f6521a.f6703l, size)) {
                P5.H h10 = gN.f6521a;
                if (!Objects.equals(h10.f6703l, size)) {
                    h10.f6703l = size;
                }
            }
            Log.d(TAG, "startPreview: set binning picture size(1/16) with " + this.mLoadStreamSizeBase.f28982E, new Object[0]);
            P5.G gN2 = this.mCameraManager.N();
            Size size2 = this.mLoadStreamSizeBase.f28982E;
            if (Objects.equals(gN2.f6521a.f6707m, size2)) {
                return;
            }
            P5.H h11 = gN2.f6521a;
            if (Objects.equals(h11.f6707m, size2)) {
                return;
            }
            h11.f6707m = size2;
        }
    }

    private void updateDecodePreview() {
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR != null && abstractC0984aR.z() > 0) {
            Log.d(TAG, "updateDecodePreview: PreviewDecodeManager AlgorithmPreviewSize = " + this.mCameraManager.N().f6521a.f6683h, new Object[0]);
            abstractC0984aR.b1(new androidx.constraintlayout.core.state.a(getModuleCallback().Fb()), null);
        }
        if (this.mSupportAnchorFrameAsThumbnail) {
            Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new A1(7, this, abstractC0984aR));
        }
    }

    private void updateEdgeWideLDC() {
        P5.G gN = this.mCameraManager.N();
        boolean zShouldApplyEdgeWideLDC = shouldApplyEdgeWideLDC();
        gN.getClass();
        Log.v("CameraConfigManager", "setEdgeWideLDC: " + zShouldApplyEdgeWideLDC);
        P5.H h10 = gN.f6521a;
        if (h10.f6558C0 != zShouldApplyEdgeWideLDC) {
            h10.f6558C0 = zShouldApplyEdgeWideLDC;
            gN.c().ifPresent(new C1023u(gN, 0));
        }
    }

    private void updateEvValue() {
        String componentValue;
        B0 b02 = (B0) Z.a.a().v(B0.class);
        if (supportEvOverlap()) {
            componentValue = b02.getComponentValue(this.mModuleIndex);
        } else {
            C2290C c2290c = (C2290C) Z.a.i().v(C2290C.class);
            componentValue = c2290c.f21750f ? c2290c.getComponentValue(this.mModuleIndex) : b02.getComponentValue(this.mModuleIndex);
        }
        this.mCameraManager.h0((int) (Float.parseFloat(componentValue) / C0998h.q(this.mCameraManager.getCapabilities())));
        this.mCameraManager.w0(3);
        setEvValue();
    }

    private void updateFocusMode() {
        float f10;
        C0996g capabilities = this.mCameraManager.getCapabilities();
        int iA0 = this.mCameraManager.I0().a0(getFocusMode());
        this.mCameraManager.a0(iA0);
        if (iA0 == 0) {
            int iK = com.android.camera.data.data.j.k();
            float fA = C0998h.A(capabilities);
            if (L.m(this.mModuleIndex)) {
                f10 = 1.0f / Float.parseFloat(((C1289b0) Z.a.a().v(C1289b0.class)).getComponentValue(L.f15593a));
            } else if (C3594c.f29863i) {
                float fV = C0998h.v(capabilities);
                f10 = (((fA - fV) * iK) / 1000.0f) + fV;
            } else {
                f10 = (fA * iK) / 1000.0f;
            }
            this.mCameraManager.N().H(f10);
        }
    }

    @JacocoForceIgnore
    private void updateHdrDegradeMFNR() {
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR != null) {
            boolean z4 = C3593b.f29847h;
            int iP1 = C3593b.C0436b.f29857a.e.p1();
            boolean z7 = false;
            if (iP1 > 0) {
                if (getZoomManager().l0() == 1.0f) {
                    this.mParalManager.getClass();
                    if (G3.f.d() >= iP1) {
                        z7 = true;
                    }
                }
                this.mIsHdrDegradeMFNREnabled = z7;
            } else {
                this.mIsHdrDegradeMFNREnabled = false;
            }
            abstractC0984aR.f6960n = this.mIsHdrDegradeMFNREnabled;
        }
    }

    private void updateJpegQuality() {
        this.mCameraManager.N().M(getPhotoQuality(false));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    @JacocoIgnore(ignore = false, key = "isSupportMotionCaptureTip", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void updateMotionCapture() {
        byte b4;
        int i10 = 3;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.W0() == 0 || !com.android.camera.data.data.o.F(this.mModuleIndex)) {
            b4 = -1;
        } else {
            b0.L l8 = (b0.L) Z.a.a().v(b0.L.class);
            boolean zIsSwitchOn = l8.isSwitchOn(this.mModuleIndex);
            boolean zA = D9.a.a();
            if (this.mModuleIndex == 171 && l8.b) {
                b4 = zA ? (byte) 0 : (byte) 2;
                P5.G gN = this.mCameraManager.N();
                P5.H h10 = gN.f6521a;
                if (b4 != h10.t1) {
                    h10.t1 = b4;
                    gN.c().ifPresent(new C1023u(gN, i10));
                    return;
                }
                return;
            }
            C0491 c0491 = c3593b.e;
            if (zIsSwitchOn) {
                if (c0491.W0() == 4) {
                    Range<Float> rangeY = C0998h.Y(this.mCameraManager.getCapabilities());
                    b4 = (rangeY == null || rangeY.contains(Float.valueOf(com.android.camera.data.data.h.J(this.mModuleIndex)))) ? (byte) 4 : (byte) 2;
                }
            } else if (!zA) {
                if (c0491.W0() != 4) {
                    b4 = 1;
                }
            }
        }
        P5.G gN2 = this.mCameraManager.N();
        P5.H h11 = gN2.f6521a;
        if (b4 != h11.t1) {
            h11.t1 = b4;
            gN2.c().ifPresent(new C1023u(gN2, i10));
        }
    }

    private Size updateOutputSize(P5.N n5, boolean z4, Size size) {
        Size size2;
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.getClass();
        if (!c3593b.y0() && ((isIn3OrMoreSatMode() || this.mCameraManager.s()) && ((!size.equals(this.mCameraManager.o0()) || C3594c.f29863i) && ((size2 = this.mLoadStreamSizeBase.f28978A) == null || !size2.equals(size))))) {
            this.mCameraManager.Y(size);
            this.mLoadStreamSizeBase.n(size, n5.f6806c, this.mCameraManager, this.mModuleIndex);
        }
        Size size3 = this.mLoadStreamSizeBase.f28979B;
        if (size3 != null) {
            size = size3;
        }
        LogK.i(TAG, "onCaptureStart: outputSize = " + size);
        if (!z4 || !C0998h.n3(this.mCameraManager.getCapabilities())) {
            return size;
        }
        if (com.android.camera.data.data.j.X() && C0998h.G0(this.mCameraManager.getCapabilities())) {
            return size;
        }
        if (this.mCameraManager.m0() != 90 && this.mCameraManager.m0() != 270) {
            return size;
        }
        Size size4 = new Size(size.getHeight(), size.getWidth());
        Log.d(TAG, C0644w3.j("onCaptureStart: switched outputSize: ", size4), new Object[0]);
        return size4;
    }

    private void updateParallelTaskData(P9.o oVar, P5.N n5) {
        W0 w02 = n5.f6805a;
        boolean z4 = w02 != null && w02.f6855a;
        int i10 = oVar.f7760c;
        int pictureFormatSuitableForShot = n5.d;
        if (pictureFormatSuitableForShot <= 0) {
            pictureFormatSuitableForShot = getPictureFormatSuitableForShot(i10);
        }
        int i11 = pictureFormatSuitableForShot;
        boolean zC = C2796a.c(i11);
        LogK.i(TAG, "updateParallelTaskData: outputFormat = ".concat(zC ? "HEIC" : "JPEG"));
        Size size = n5.b;
        Size sizeUpdateOutputSize = updateOutputSize(n5, zC, size);
        int photoQuality = getPhotoQuality(zC);
        LogK.i(TAG, "updateParallelTaskData: outputQuality = " + photoQuality);
        if (!z4) {
            oVar.f7801x0 = new d(this);
        }
        oVar.f7769h0 = C0998h.a2(this.mCameraManager.getCapabilities());
        oVar.f7800x = this.mParalManager.f3015f;
        oVar.f7788r = getParallelTaskDataParameter(i10, i11, size, sizeUpdateOutputSize, photoQuality);
        oVar.f7755Y = com.android.camera.data.data.j.T();
        oVar.f7792t = this.mModuleIndex;
        oVar.f7796v = isWCGOn();
        oVar.f7798w = isWCGOn() ? Jg.i.k() : null;
        oVar.f7737F = this.mCameraManager.getCapabilities() != null && C0998h.y0(this.mCameraManager.getCapabilities()) && C0998h.i(this.mCameraManager.getCapabilities()) == F3.f.T().F();
        oVar.f7735D = false;
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.B1()) {
            oVar.f7741J = true;
        }
        oVar.f7751U = getZoomManager().l0();
        setupPhotoSaveInterceptors(oVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01f4  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void updatePictureAndPreviewSize() {
        int i10;
        Size size;
        if (this.mModuleIndex == 171) {
            updatePortraitBokehRole();
        }
        C3470n.a aVar = new C3470n.a();
        int rawCallbackType = getRawCallbackType();
        aVar.f29009a = rawCallbackType;
        aVar.b = requireRaw(rawCallbackType);
        aVar.f29010c = this.mParalManager.e;
        aVar.d = this.mModuleIndex;
        aVar.e = this.mOperatingMode;
        aVar.f29011f = isHeicPreferred();
        aVar.f29012g = isCupCaptureEnabled();
        aVar.f29014i = this.mCameraManager.V();
        if (!this.mParalManager.e) {
            boolean z4 = C3593b.f29847h;
            i10 = C3593b.C0436b.f29857a.y0() ? 35 : 256;
        }
        aVar.f29013h = i10;
        aVar.f29015j = ((C3305a) getAppStateMgr()).f28151i;
        aVar.f29016k = this.mCameraManager.r().D();
        aVar.f29021p = this.mCameraManager.getCapabilities();
        aVar.f29017l = this.mCameraManager.G0();
        this.mCameraManager.getClass();
        aVar.f29018m = 2;
        aVar.f29019n = this.mCameraManager.r().R();
        aVar.f29020o = this.mCameraManager.x0();
        aVar.f29022q = this.mCameraManager.r();
        aVar.f29023r = this.mCameraManager.N().f6521a.c();
        aVar.f29024s = this.mCameraManager.l0();
        aVar.f29025t = this.mCameraManager.r().k();
        C3470n c3470n = this.mLoadStreamSizeBase;
        c3470n.f28984G = aVar;
        c3470n.f28985H = new HashMap();
        C3470n c3470n2 = this.mLoadStreamSizeBase;
        int i11 = aVar.f29011f ? 1212500294 : 256;
        c3470n2.f28981D = i11;
        Locale locale = Locale.ENGLISH;
        boolean zC = C2796a.c(i11);
        String str = "JPEG";
        Log.d(TAG, A.Q.e("updateSize: use ", zC ? "HEIC" : "JPEG", " as preferred output image format"), new Object[0]);
        this.mLoadStreamSizeBase.g();
        C3470n c3470n3 = this.mLoadStreamSizeBase;
        C0996g c0996g = c3470n3.f28984G.f29021p;
        HashMap map = c3470n3.f28985H;
        C3470n.b bVar = C3470n.b.f29030a;
        Size size2 = (Size) map.get(bVar);
        List listC0 = c0996g.c0(c0996g.b, SurfaceTexture.class);
        float fI = com.android.camera.data.data.h.I(size2.getWidth(), size2.getHeight(), c0996g);
        Size sizeC = null;
        Size sizeM = C0998h.F2(c0996g) ? C0998h.M(c0996g, fI, c3470n3.f28984G.d) : null;
        C3470n.a aVar2 = c3470n3.f28984G;
        C0996g c0996g2 = aVar2.f29021p;
        int i12 = aVar2.d;
        if (i12 == 163) {
            if (sizeM == null) {
                sizeM = C3470n.d(i12, aVar2.f29017l, listC0, fI, null, false);
            }
        } else if (i12 != 171) {
            if (i12 != 173) {
                sizeM = C3470n.d(i12, aVar2.f29017l, listC0, fI, null, false);
            }
        } else if (C0998h.w1(c0996g2)) {
            Size sizeG = ((f0.b0) Z.a.i().v(f0.b0.class)).g(com.android.camera.data.data.j.s(171), com.android.camera.data.data.h.J(171), com.android.camera.data.data.h.Q0(c3470n3.f28984G.d) && !C0998h.z1());
            if (sizeG == null) {
                C3470n.a aVar3 = c3470n3.f28984G;
                sizeG = C3470n.d(aVar3.d, aVar3.f29017l, listC0, fI, null, false);
            }
            sizeM = sizeG;
        } else {
            if (sizeM == null && c0996g2 != null) {
                if (c0996g2.f7282f3 == null) {
                    int[] iArrP = c0996g2.p();
                    c0996g2.f7282f3 = Boolean.valueOf(iArrP != null && iArrP.length > 0);
                }
                if (c0996g2.f7282f3.booleanValue()) {
                    sizeM = C0998h.g(fI, c0996g2);
                }
            }
            if (sizeM == null) {
                C3470n.a aVar4 = c3470n3.f28984G;
                sizeM = !aVar4.f29020o ? C3470n.d(aVar4.d, aVar4.f29017l, listC0, fI, null, false) : C3470n.d(aVar4.d, aVar4.f29017l, listC0, fI, null, false);
            }
        }
        c3470n3.f28985H.put(C3470n.b.b, sizeM);
        C3470n.a aVar5 = c3470n3.f28984G;
        if (aVar5.d != 163 || aVar5.f29020o || C0998h.F2(aVar5.f29021p)) {
            c3470n3.k(listC0, sizeM, fI);
        } else {
            Size sizeD = C3470n.d(163, c3470n3.f28984G.f29017l, listC0, fI, null, true);
            if (sizeD != null) {
                sizeM = sizeD;
            }
            c3470n3.k(listC0, sizeM, fI);
        }
        aVar.f29010c = this.mParalManager.e || C3593b.P();
        C3470n c3470n4 = this.mLoadStreamSizeBase;
        c3470n4.o();
        C0996g c0996g3 = c3470n4.f28984G.f29021p;
        Size size3 = (Size) c3470n4.f28985H.get(bVar);
        if (c3470n4.f28984G.f29015j && size3.getWidth() > 4100) {
            List<Size> listB0 = c0996g3.b0(c3470n4.f28984G.f29013h, c0996g3.b);
            try {
                C3470n.a aVar6 = c3470n4.f28984G;
                C0649x3.g(listB0, 1, FragmentTransaction.TRANSIT_FRAGMENT_MATCH_ACTIVITY_OPEN, aVar6.d, aVar6.f29017l, aVar6.f29021p);
                sizeC = C0649x3.c(c3470n4.f28984G.d, C0649x3.f426a);
            } catch (Exception unused) {
                Log.e("LoadStreamSizeBase", "updateSize: No find tempSize for tripartite used", new Object[0]);
            }
            Size size4 = sizeC;
            if (size4 != null && size4.getWidth() >= 3000) {
                if (c3470n4.f28984G.f29010c) {
                    List<Size> listB02 = c0996g3.b0(256, c0996g3.b);
                    if (com.android.camera.data.data.j.T()) {
                        int iMin = Math.min(size4.getWidth(), size4.getHeight());
                        size = new Size(iMin, iMin);
                    } else {
                        size = size4;
                    }
                    if (listB02.contains(size)) {
                        c3470n4.f28985H.put(bVar, size4);
                        c3470n4.f28979B = size;
                        Locale locale2 = Locale.ENGLISH;
                        Log.d("LoadStreamSizeBase", C0644w3.j("updateSize: algoUp picture size for tripartite (JPEG): ", size), new Object[0]);
                    }
                } else {
                    c3470n4.f28985H.put(bVar, size4);
                }
            }
        }
        updateSizeResult(this.mLoadStreamSizeBase.f28985H);
        Locale locale3 = Locale.ENGLISH;
        if (this.mParalManager.e) {
            str = "YUV";
        } else if (C2796a.c(this.mLoadStreamSizeBase.f28981D)) {
            str = "HEIC";
        }
        Log.d(TAG, "updateSize: picture size (" + str + "): " + this.mCameraManager.o0() + ", preview size: " + this.mCameraManager.L() + ", sensor raw image size: " + this.mLoadStreamSizeBase.f29007y, new Object[0]);
        updateCameraScreenNailSize(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
        checkDisplayOrientation();
    }

    private void updateSRAndMFNR() {
        if (!this.mMutexModePicker.a()) {
            updateSuperResolution();
            return;
        }
        R5.a aVar = this.mCameraManager.N().f6521a.f6593K0;
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.r1() && !aVar.b() && isSuperResolutionHDR()) {
            this.mCameraManager.N().K(new R5.a(4));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    private void updateShotDetermine() {
        updateShotDetermine(null, null);
    }

    private void updateSizeResult(Map<C3470n.b, Object> map) {
        for (Map.Entry<C3470n.b, Object> entry : map.entrySet()) {
            switch (entry.getKey().ordinal()) {
                case 0:
                    this.mCameraManager.Y((Size) entry.getValue());
                    break;
                case 1:
                    this.mCameraManager.p0((Size) entry.getValue());
                    this.mCameraManager.N().R((Size) entry.getValue());
                    break;
                case 2:
                    P5.G gN = this.mCameraManager.N();
                    Size size = (Size) entry.getValue();
                    if (!Objects.equals(gN.f6521a.f6722p, size)) {
                        P5.H h10 = gN.f6521a;
                        if (!Objects.equals(h10.f6722p, size)) {
                            h10.f6722p = size;
                        }
                    }
                    break;
                case 3:
                    P5.G gN2 = this.mCameraManager.N();
                    Size size2 = (Size) entry.getValue();
                    P5.H h11 = gN2.f6521a;
                    if (!Objects.equals(h11.L, size2)) {
                        h11.L = size2;
                    }
                    break;
                case 4:
                    P5.G gN3 = this.mCameraManager.N();
                    Size size3 = (Size) entry.getValue();
                    if (!Objects.equals(gN3.f6521a.f6552B, size3)) {
                        P5.H h12 = gN3.f6521a;
                        if (!Objects.equals(h12.f6552B, size3)) {
                            h12.f6552B = size3;
                        }
                    }
                    break;
                case 5:
                    P5.G gN4 = this.mCameraManager.N();
                    Size size4 = (Size) entry.getValue();
                    if (!Objects.equals(gN4.f6521a.f6557C, size4)) {
                        P5.H h13 = gN4.f6521a;
                        if (!Objects.equals(h13.f6557C, size4)) {
                            h13.f6557C = size4;
                        }
                    }
                    break;
                case 6:
                    P5.G gN5 = this.mCameraManager.N();
                    Size size5 = (Size) entry.getValue();
                    if (!Objects.equals(gN5.f6521a.f6727q, size5)) {
                        P5.H h14 = gN5.f6521a;
                        if (!Objects.equals(h14.f6727q, size5)) {
                            h14.f6727q = size5;
                        }
                    }
                    break;
                case 7:
                    P5.G gN6 = this.mCameraManager.N();
                    Size size6 = (Size) entry.getValue();
                    P5.H h15 = gN6.f6521a;
                    if (!Objects.equals(h15.f6599M, size6)) {
                        h15.f6599M = size6;
                    }
                    break;
                case 8:
                    this.mCameraManager.N().G((Size) entry.getValue());
                    break;
                case 9:
                    this.mCameraManager.N().F((Size) entry.getValue());
                    break;
                case 10:
                    P5.G gN7 = this.mCameraManager.N();
                    C2260d c2260d = (C2260d) entry.getValue();
                    if (!Objects.equals(gN7.f6521a.f6760x, c2260d)) {
                        P5.H h16 = gN7.f6521a;
                        if (!Objects.equals(h16.f6760x, c2260d)) {
                            h16.f6760x = c2260d;
                        }
                    }
                    break;
                case 11:
                    P5.G gN8 = this.mCameraManager.N();
                    Size size7 = (Size) entry.getValue();
                    if (!Objects.equals(gN8.f6521a.f6732r, size7)) {
                        P5.H h17 = gN8.f6521a;
                        if (!Objects.equals(h17.f6732r, size7)) {
                            h17.f6732r = size7;
                        }
                    }
                    break;
                case 12:
                    P5.G gN9 = this.mCameraManager.N();
                    Size size8 = (Size) entry.getValue();
                    P5.H h18 = gN9.f6521a;
                    if (!Objects.equals(h18.f6603N, size8)) {
                        h18.f6603N = size8;
                    }
                    break;
                case 13:
                    P5.G gN10 = this.mCameraManager.N();
                    Size size9 = (Size) entry.getValue();
                    if (!Objects.equals(gN10.f6521a.f6572F, size9)) {
                        P5.H h19 = gN10.f6521a;
                        if (!Objects.equals(h19.f6572F, size9)) {
                            h19.f6572F = size9;
                        }
                    }
                    break;
                case 14:
                    P5.G gN11 = this.mCameraManager.N();
                    Size size10 = (Size) entry.getValue();
                    if (!Objects.equals(gN11.f6521a.f6577G, size10)) {
                        P5.H h20 = gN11.f6521a;
                        if (!Objects.equals(h20.f6577G, size10)) {
                            h20.f6577G = size10;
                        }
                    }
                    break;
                case 15:
                    P5.G gN12 = this.mCameraManager.N();
                    Size size11 = (Size) entry.getValue();
                    if (!Objects.equals(gN12.f6521a.f6737s, size11)) {
                        P5.H h21 = gN12.f6521a;
                        if (!Objects.equals(h21.f6737s, size11)) {
                            h21.f6737s = size11;
                        }
                    }
                    break;
                case 16:
                    P5.G gN13 = this.mCameraManager.N();
                    Size size12 = (Size) entry.getValue();
                    P5.H h22 = gN13.f6521a;
                    if (!Objects.equals(h22.f6607O, size12)) {
                        h22.f6607O = size12;
                    }
                    break;
                case 17:
                    P5.G gN14 = this.mCameraManager.N();
                    Size size13 = (Size) entry.getValue();
                    if (!Objects.equals(gN14.f6521a.f6581H, size13)) {
                        P5.H h23 = gN14.f6521a;
                        if (!Objects.equals(h23.f6581H, size13)) {
                            h23.f6581H = size13;
                        }
                    }
                    break;
                case 18:
                    P5.G gN15 = this.mCameraManager.N();
                    Size size14 = (Size) entry.getValue();
                    if (!Objects.equals(gN15.f6521a.f6585I, size14)) {
                        P5.H h24 = gN15.f6521a;
                        if (!Objects.equals(h24.f6585I, size14)) {
                            h24.f6585I = size14;
                        }
                    }
                    break;
                case 19:
                    P5.G gN16 = this.mCameraManager.N();
                    Size size15 = (Size) entry.getValue();
                    if (!Objects.equals(gN16.f6521a.f6742t, size15)) {
                        P5.H h25 = gN16.f6521a;
                        if (!Objects.equals(h25.f6742t, size15)) {
                            h25.f6742t = size15;
                        }
                    }
                    break;
                case 20:
                    P5.G gN17 = this.mCameraManager.N();
                    Size size16 = (Size) entry.getValue();
                    P5.H h26 = gN17.f6521a;
                    if (!Objects.equals(h26.f6611P, size16)) {
                        h26.f6611P = size16;
                    }
                    break;
                case 21:
                    P5.G gN18 = this.mCameraManager.N();
                    Size size17 = (Size) entry.getValue();
                    if (!Objects.equals(gN18.f6521a.f6746u, size17)) {
                        P5.H h27 = gN18.f6521a;
                        if (!Objects.equals(h27.f6746u, size17)) {
                            h27.f6746u = size17;
                        }
                    }
                    break;
                case 22:
                    P5.G gN19 = this.mCameraManager.N();
                    Size size18 = (Size) entry.getValue();
                    if (!Objects.equals(gN19.f6521a.f6751v, size18)) {
                        P5.H h28 = gN19.f6521a;
                        if (!Objects.equals(h28.f6751v, size18)) {
                            h28.f6751v = size18;
                        }
                    }
                    break;
                case 23:
                    P5.G gN20 = this.mCameraManager.N();
                    Size size19 = (Size) entry.getValue();
                    if (!Objects.equals(gN20.f6521a.f6592K, size19)) {
                        P5.H h29 = gN20.f6521a;
                        if (!Objects.equals(h29.f6592K, size19)) {
                            h29.f6592K = size19;
                        }
                    }
                    break;
                case 24:
                    P5.G gN21 = this.mCameraManager.N();
                    Size size20 = (Size) entry.getValue();
                    P5.H h30 = gN21.f6521a;
                    if (!Objects.equals(h30.f6615Q, size20)) {
                        h30.f6615Q = size20;
                    }
                    break;
                case 25:
                    P5.G gN22 = this.mCameraManager.N();
                    Size size21 = (Size) entry.getValue();
                    if (!Objects.equals(gN22.f6521a.f6712n, size21)) {
                        P5.H h31 = gN22.f6521a;
                        if (!Objects.equals(h31.f6712n, size21)) {
                            h31.f6712n = size21;
                        }
                    }
                    break;
                case 26:
                    this.mCameraManager.r().v0((Size) entry.getValue());
                    break;
                case 27:
                    this.mCameraManager.r().u0(((Integer) entry.getValue()).intValue());
                    break;
                case 28:
                    P5.G gN23 = this.mCameraManager.N();
                    Size size22 = (Size) entry.getValue();
                    if (!Objects.equals(gN23.f6521a.f6755w, size22)) {
                        gN23.f6521a.f6755w = size22;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSwMfnr() {
        boolean zIsUseSwMfnr = isUseSwMfnr();
        Log.d(TAG, A.O.b("setSwMfnr to ", zIsUseSwMfnr), new Object[0]);
        if (this.mCameraManager.N() != null) {
            P5.G gN = this.mCameraManager.N();
            P5.H h10 = gN.f6521a;
            if (h10.f6664c1 != zIsUseSwMfnr) {
                h10.f6664c1 = zIsUseSwMfnr;
                gN.c().ifPresent(new C1010n(gN, 0));
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    private void updateThumbSettingWhenShutter(W0 w02, int i10) {
        if (1 == i10 || w02 == null) {
            return;
        }
        updateEnablePreviewThumbnail(w02.f6855a);
        if (w02.b || !this.mSupportAnchorFrame || getEnabledPreviewThumbnail()) {
            return;
        }
        Log.d(TAG, "onShutter remove thumbnail path for not anchorframe and previewthumbnail", new Object[0]);
        this.mCameraManager.N().f6521a.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void updateVideoSize() {
        Size size;
        Size sizeL = this.mCameraManager.L();
        if (sizeL == null) {
            return;
        }
        if (C3294f.z()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            size = C3593b.T() ? new Size(sizeL.getHeight(), sizeL.getWidth()) : this.mCameraManager.l() % 180 == 0 ? new Size(sizeL.getWidth(), sizeL.getHeight()) : new Size(sizeL.getHeight(), sizeL.getWidth());
        }
        C3470n c3470n = this.mLoadStreamSizeBase;
        c3470n.getClass();
        Log.d("LoadStreamSizeBase", "setVideoSize " + size, new Object[0]);
        c3470n.f28980C = size;
    }

    @Override // com.android.camera.module.BaseModule
    public void appendModuleExternalASD(B3.b bVar) {
        super.appendModuleExternalASD(bVar);
        bVar.a(new C3.V());
        K k10 = this.mCallback;
        bVar.a(new w0(false, k10 == null ? null : k10.B()));
        if (this.mZoomMapController != null) {
            bVar.a(new z0());
        }
        bVar.a(new C3.L());
        bVar.a(new n0());
        bVar.a(new C3.P());
        bVar.a(new C0781i());
        bVar.a(new C3.M());
        C0780h c0780h = new C0780h();
        c0780h.f1488o = 0L;
        bVar.a(c0780h);
        bVar.a(new C0773a());
        bVar.a(new C3.K(this.mHdrManager));
        bVar.a(new r0(getSuperNightCbImpl()));
        bVar.a(new C3.T());
        C3581a c3581a = (C3581a) this.mFlashAsdManager;
        c3581a.getClass();
        bVar.a(new C3.I(c3581a));
        bVar.a(new C3.W());
        bVar.a(new C0793v(ThermalDetector.b.f12739a));
        bVar.a(new C3.O());
        bVar.a(new C3.N());
        bVar.a(new o0());
    }

    public void appendPhotoSaveInterceptors(Bb.a aVar) {
    }

    public void appendPreviewDecoder(ba.d dVar, ba.f fVar, C1114d c1114d) {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.C3() && com.android.camera.data.data.o.L()) {
            dVar.b(getHandGestureDecoderFactory(), fVar);
            c1114d.a(4);
        }
    }

    @Override // com.xiaomi.camera.module.PhotoBase
    public synchronized void beforeCameraClosed(@NonNull AbstractC0984a abstractC0984a) {
        try {
            super.beforeCameraClosed(abstractC0984a);
            if (this.mMultiCap.d) {
                abstractC0984a.e();
                C3477u c3477u = this.mMultiCap;
                c3477u.d = false;
                c3477u.e();
            }
            this.mNightManager.h();
            EffectController.q().I(P0.d.f6479w, false);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public long calculateTimeout() {
        if (com.android.camera.data.data.v.S()) {
            return 24000L;
        }
        return BaseModule.CAPTURE_DURATION_THRESHOLD;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, V3.R0
    @JacocoForceIgnore
    public boolean canDragOutSuspendButton() {
        return checkDragCondition();
    }

    @Override // com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public void checkDisplayOrientation() {
        if (isCreated()) {
            super.checkDisplayOrientation();
            if (this.mCameraManager.I0() != null) {
                this.mCameraManager.I0().f0(this.mCameraManager.l());
            }
            updateVideoSize();
        }
    }

    public boolean checkDragCondition() {
        return (isLongExpCaptureInCaptureMode() || (this.mCameraManager.N().f6521a.f6689i0 && 3 == this.mCameraManager.D()) || ((C3305a) getAppStateMgr()).f28151i || this.mTimerBurst.isShooting() || this.mTimerBurst.isInCountDown()) ? false : true;
    }

    public void checkIntentAndCapture() {
        K k10 = this.mCallback;
        if (k10 == null || !k10.Zb().c() || k10.Zb().o()) {
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null || !(activity.hasWindowFocus() || C3594c.f29867m)) {
            Log.d(TAG, "checkIntentAndCapture: reject by dialog. pause:%b , focus:%b", Boolean.valueOf(k10.isActivityPaused()), activity == null ? "current = null" : Boolean.valueOf(activity.hasWindowFocus()));
            return;
        }
        activity.getIntent().removeExtra("android.intent.extra.CAMERA_OPEN_ONLY");
        if (k10.d1()) {
            return;
        }
        Log.d(TAG, "checkIntentAndCapture: MSG_STILL_CAPTURE, mHandler: " + this.mHandler, new Object[0]);
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(53, 1000L);
        }
        k10.v2();
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionCaptureType", type = 2)
    public boolean checkMotionStatus(AbstractC0984a abstractC0984a, C0996g c0996g) {
        CaptureResult captureResultA;
        int[] iArr;
        if (abstractC0984a == null || (captureResultA = abstractC0984a.A()) == null) {
            return false;
        }
        List<String> list = P5.M.f6804a;
        Integer num = (Integer) d6.K.j(captureResultA, d6.I.f20729K1, 47806);
        int iIntValue = num == null ? 0 : num.intValue() & 15;
        Log.d(TAG, A.W.e("tag of motion capture type is: ", Integer.valueOf(iIntValue)), new Object[0]);
        int i10 = iIntValue & 255;
        boolean z4 = i10 == 1 || i10 == 2 || i10 == 4;
        this.mCameraManager.r().s().Y2 = i10;
        return z4 || !((iArr = (int[]) d6.K.j(captureResultA, d6.I.f20768Y, 47806)) == null || iArr[0] != 1 || this.mCameraManager.r().s().f6665c2 == 0);
    }

    @JacocoForceIgnore
    public boolean checkSuperResolutionValid() {
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR == null) {
            Log.w(TAG, "updateSuperResolution: null camera device", new Object[0]);
            return true;
        }
        if (this.mCameraManager.x0()) {
            return true;
        }
        int i10 = abstractC0984aR.f6950a;
        if (F3.f.f0(i10)) {
            Log.d(TAG, "SR force off for ultra wide camera", new Object[0]);
            return true;
        }
        if (F3.f.d0(i10) && !C3593b.C0436b.f29857a.e.w6()) {
            Log.d(TAG, "HAL doesn't support SR in macro mode.", new Object[0]);
            return true;
        }
        if (F3.f.d0(i10) && C0998h.W0(this.mCameraManager.getCapabilities())) {
            Log.d(TAG, "macro camera prefers MFNR to SR", new Object[0]);
            return true;
        }
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.J1() && com.android.camera.data.data.h.A0(this.mModuleIndex)) {
            Log.d(TAG, "macro camera prefers MFNR to SR", new Object[0]);
            return true;
        }
        C0491 c0491 = c3593b.e;
        if (c0491.D4()) {
            boolean z4 = C3593b.f29847h;
            if (c0491.D4() && Z.a.f().g("pref_camera_sr_enable_key", true)) {
                return false;
            }
        }
        Log.d(TAG, "SR is disabled", new Object[0]);
        return true;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, com.android.camera.module.BaseModule
    public void closeCamera() {
        G3.e eVar;
        super.closeCamera();
        if (this.mSupportAnchorFrameAsThumbnail && (eVar = this.mCacheImageDecoder) != null) {
            Log.d("CacheImageDecoder", "quit", new Object[0]);
            Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new S3(eVar, 5));
        }
        if (C3594c.f29863i) {
            P9.c.b().i(bc.f.b);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v10, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r3v11, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r3v25, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x026e  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.android.camera.module.BaseModule
    @CallSuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean consumePreference(int i10) {
        Camera2Module camera2Module;
        z = false;
        boolean z4 = false;
        int i11 = 2;
        if (i10 == 1) {
            updatePictureAndPreviewSize();
        } else if (i10 == 2) {
            updateFilter();
        } else if (i10 == 3) {
            getCameraManager().F(false);
        } else if (i10 != 4) {
            if (i10 == 55) {
                updateModuleRelated();
            } else if (i10 == 56) {
                this.mNightManager.k(null, null, 0);
            } else if (i10 == 59) {
                updateOnTripMode();
            } else if (i10 == 60) {
                updateCinematicPhoto();
            } else if (i10 == 94) {
                C3462f imageCameraMgr = getImageCameraMgr();
                boolean zG0 = com.android.camera.data.data.o.g0(this.mModuleIndex);
                C0996g c0996g = imageCameraMgr.f28173M;
                AbstractC0984a abstractC0984a = imageCameraMgr.f28175a;
                if (imageCameraMgr.b.getModuleIndex() == 163 || (imageCameraMgr.b.getModuleIndex() == 171 && C0998h.X0(c0996g))) {
                    if (C0998h.W1(c0996g)) {
                        P5.G g2 = imageCameraMgr.f28170I;
                        if (C0998h.c1(imageCameraMgr.f28173M) && !com.android.camera.data.data.o.N()) {
                            z4 = true;
                        }
                        g2.N(z4);
                    } else if (C0998h.b1(imageCameraMgr.f28173M)) {
                        boolean zC = com.android.camera.data.data.o.C();
                        Log.d("ImageModuleCameraManager", A.O.b("updateAsdNightPreferred isAsdNightOn =", zC), new Object[0]);
                        if (abstractC0984a != null) {
                            imageCameraMgr.f28170I.N(!zC);
                            if (!com.android.camera.data.data.v.f0()) {
                                boolean z7 = C3593b.f29847h;
                                Object[] objArr = !(C3593b.C0436b.f29857a.w0() || C3593b.x0() || !com.android.camera.data.data.j.L()) || com.android.camera.data.data.h.A0(imageCameraMgr.b.getModuleIndex()) || imageCameraMgr.f28170I.f6521a.f6684h0 == 1;
                                P5.G g10 = imageCameraMgr.f28170I;
                                boolean z10 = zG0 || objArr == true;
                                g10.getClass();
                                Log.d("CameraConfigManager", "setMiviNightIconDisabled: " + z10, new Object[0]);
                                P5.H h10 = g10.f6521a;
                                if (h10.f6604N0 != z10) {
                                    h10.f6604N0 = z10;
                                }
                                g10.c().ifPresent(new C1027w(g10, i));
                                if (C0998h.c1(imageCameraMgr.f28173M)) {
                                    imageCameraMgr.f28170I.P(zC ? 0 : 10);
                                } else if (zC) {
                                    imageCameraMgr.f28170I.p(1);
                                } else {
                                    imageCameraMgr.f28170I.o(286331152);
                                }
                            }
                        }
                    }
                }
            } else if (i10 == 95) {
                initializeMetaDataCallback(this);
            } else if (i10 == 101) {
                updateCaptureHint();
            } else if (i10 == 102) {
                updatePortraitRepairEnable();
            } else if (i10 == 113) {
                setFaceAEStrategy();
            } else if (i10 == 114) {
                getExposureModeManager().m();
            } else if (i10 == 134) {
                updateCloseFocus();
            } else if (i10 != 135) {
                switch (i10) {
                    case 7:
                        updateJpegQuality();
                        break;
                    case 30:
                        updateSuperResolution();
                        break;
                    case 42:
                        updateSwMfnr();
                        break;
                    case 44:
                        updateShotDetermine();
                        break;
                    case 47:
                        updateUltraWideLDC();
                        break;
                    case 63:
                        updateEvValue();
                        break;
                    case 66:
                        updateThermalLevel();
                        break;
                    case 70:
                        updateASD();
                        break;
                    case 82:
                        updateAiShutter();
                        break;
                    case 84:
                        updateHighQualityPreferred();
                        break;
                    case 86:
                        updateTrackFocus();
                        updateTrackEye();
                        break;
                    case 104:
                        getApertureManager().s();
                        break;
                    case 146:
                        updateFoldState();
                        break;
                    case 150:
                        C3655a c3655a = this.mHdrManager;
                        c3655a.getClass();
                        b0.F f10 = (b0.F) Z.a.a().v(b0.F.class);
                        if (f10 != null && !f10.isEmpty() && (camera2Module = (Camera2Module) c3655a.f30232a.get()) != null) {
                            InterfaceC3314j cameraManager = camera2Module.getCameraManager();
                            if (C0998h.l2(cameraManager.getCapabilities())) {
                                String componentValue = f10.getComponentValue(camera2Module.getModuleIndex());
                                P5.G gN = cameraManager.N();
                                int iK = b0.F.k(componentValue);
                                P5.H h11 = gN.f6521a;
                                if (h11.f6612P0 != iK) {
                                    h11.f6612P0 = iK;
                                    gN.c().ifPresent(new P5.B(gN, i11));
                                }
                            }
                        }
                        break;
                    case 51966:
                        updateSessionParams();
                        break;
                    default:
                        switch (i10) {
                            case 22:
                                this.mCameraManager.N().D(isZslPreferred());
                                break;
                            case 23:
                                updateDecodePreview();
                                break;
                            case 24:
                                getZoomManager().v2();
                                break;
                            case 25:
                                focusCenter();
                                break;
                            case 26:
                                updateContrast();
                                break;
                            case 27:
                                updateSaturation();
                                break;
                            case 28:
                                updateSharpness();
                                break;
                            default:
                                switch (i10) {
                                    case 137:
                                        updateSoftLightRing();
                                        break;
                                    case 138:
                                        updateESPDisplay();
                                        break;
                                    case 139:
                                        updateOpMode();
                                        break;
                                    case 140:
                                        updateSunriseSunsetTimestamp();
                                        break;
                                    default:
                                        switch (i10) {
                                            case 9:
                                                updateAntiBanding(com.android.camera.data.data.o.b());
                                                break;
                                            case 10:
                                                updateFlashPreference();
                                                break;
                                            case 11:
                                                this.mHdrManager.h();
                                                break;
                                            case 12:
                                                setEvValue();
                                                break;
                                            case 13:
                                                updateBeauty();
                                                this.mCameraManager.p();
                                                break;
                                            case 14:
                                                updateFocusMode();
                                                break;
                                            default:
                                                switch (i10) {
                                                    case 34:
                                                        updateMfnr(Z.a.f().g("pref_camera_mfnr_sat_enable_key", true));
                                                        break;
                                                    case 35:
                                                        this.mCameraManager.N().y(((C3305a) this.mAppStateMgr).f28147c);
                                                        break;
                                                    case 36:
                                                        updateAiScene();
                                                        break;
                                                    default:
                                                        switch (i10) {
                                                            case 128:
                                                                updateMotionCapture();
                                                                break;
                                                            case 129:
                                                                setFocusDistanceByGear();
                                                                break;
                                                            case 130:
                                                                updateFocusDistance();
                                                                break;
                                                            case 131:
                                                                idleManuallyFocus();
                                                                break;
                                                            default:
                                                                return super.consumePreference(i10) || this.mCameraManager.c1(i10);
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                updateEdgeWideLDC();
            }
        }
        return true;
    }

    @JacocoForceIgnore
    public void consumeWatermarkCoordinate(long j10) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportFacePossEnable", type = 2)
    public void createFaceBeautyAnimatorManager() {
        C0996g capabilities;
        C0996g capabilities2 = this.mCameraManager.getCapabilities();
        if (!C0998h.O0(capabilities2) || C0998h.N3(capabilities2) || (capabilities = this.mCameraManager.getCapabilities()) == null || !capabilities.B0(d6.s.f21460z3.b()) || Z.a.f().J() || !this.mCameraManager.x0()) {
            return;
        }
        C3618d c3618d = new C3618d(this, false);
        this.mFaceAnim = c3618d;
        c3618d.init();
    }

    @JacocoForceIgnore
    public void doAttach() throws Throwable {
        int i10;
        File fileStreamPath;
        FileOutputStream fileOutputStreamOpenFileOutput;
        K k10 = this.mCallback;
        FragmentActivity activity = getActivity();
        if (this.mModuleStateMgr.isPaused() || k10 == null || activity == null) {
            Log.d(TAG, "doAttach, isPaused: " + this.mModuleStateMgr.isPaused() + ", callback: " + k10, new Object[0]);
            return;
        }
        byte[] bmpBytes = k10.L2().f23573k.f7772j;
        FileOutputStream fileOutputStream = null;
        bitmapDecodeByteArray = null;
        bitmapDecodeByteArray = null;
        bitmapDecodeByteArray = null;
        Bitmap bitmapDecodeByteArray = null;
        outputStreamOpenOutputStream = null;
        OutputStream outputStreamOpenOutputStream = null;
        fileOutputStream = null;
        fileOutputStream = null;
        if (((C3305a) getAppStateMgr()).f28155m) {
            P9.o oVar = k10.L2().f23573k;
            P9.p pVar = oVar.f7788r;
            String strA = C0550d3.a(System.currentTimeMillis());
            C2347b c2347bA = oVar.f7789r0.a(oVar.f7772j);
            int width = pVar.f7812I.getWidth();
            int height = pVar.f7812I.getHeight();
            Long l8 = C2877d.b;
            int iR = c2347bA.r();
            if ((pVar.f7862w + iR) % 180 != 0) {
                height = width;
                width = height;
            }
            h.a aVar = new h.a();
            aVar.f23510c = oVar.f7772j;
            aVar.d = oVar.f7734C;
            aVar.f23488r = strA;
            aVar.f23519n = System.currentTimeMillis();
            aVar.f23509a = null;
            aVar.f23517l = pVar.f7805B;
            aVar.f23512g = width;
            aVar.f23513h = height;
            aVar.f23514i = iR;
            aVar.f23489s = true;
            aVar.f23520o = pVar.L;
            aVar.f23518m = pVar.f7815M;
            aVar.f23490t = -1;
            k10.L2().c(new l4.h(aVar));
            Bg.l.u(Schedulers.io(), new RunnableC0648x2(oVar, 17));
        }
        if (((C3305a) getAppStateMgr()).f28154l != null) {
            try {
                try {
                    fileStreamPath = Global.getContext().getFileStreamPath("crop-temp");
                    fileStreamPath.delete();
                    try {
                        fileOutputStreamOpenFileOutput = Global.getContext().openFileOutput("crop-temp", 0);
                    } catch (IOException unused) {
                        i10 = 0;
                        activity.setResult(i10);
                        activity.finish();
                        C1113c.b(fileOutputStream);
                        return;
                    }
                } catch (IOException unused2) {
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                fileOutputStreamOpenFileOutput.write(bmpBytes);
                fileOutputStreamOpenFileOutput.close();
                Uri uriFromFile = Uri.fromFile(fileStreamPath);
                Bundle bundle = new Bundle();
                if ("circle".equals(((C3305a) getAppStateMgr()).f28154l)) {
                    bundle.putString("circleCrop", com.xiaomi.onetrack.util.a.f20365i);
                }
                if (((C3305a) getAppStateMgr()).f28153k != null) {
                    bundle.putParcelable("output", ((C3305a) getAppStateMgr()).f28153k);
                } else {
                    bundle.putBoolean("return-data", true);
                }
                Intent intent = new Intent("com.android.camera.action.CROP");
                intent.setData(uriFromFile);
                intent.putExtras(bundle);
                activity.startActivityForResult(intent, 1000);
            } catch (IOException unused3) {
                fileOutputStream = fileOutputStreamOpenFileOutput;
                i10 = 0;
                activity.setResult(i10);
                activity.finish();
                C1113c.b(fileOutputStream);
                return;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = fileOutputStreamOpenFileOutput;
                C1113c.b(fileOutputStream);
                throw th;
            }
        } else if (((C3305a) getAppStateMgr()).f28153k != null) {
            try {
                try {
                    outputStreamOpenOutputStream = Global.getApplication().getContentResolver().openOutputStream(((C3305a) getAppStateMgr()).f28153k);
                    outputStreamOpenOutputStream.write(bmpBytes);
                    outputStreamOpenOutputStream.close();
                    activity.setResult(-1);
                } catch (Exception e2) {
                    Log.e(TAG, "Exception when doAttach: ", e2);
                }
            } finally {
                activity.finish();
                C1113c.b(outputStreamOpenOutputStream);
            }
        } else {
            kotlin.jvm.internal.l.f(bmpBytes, "bmpBytes");
            try {
                Size sizeE = C1115e.e(bmpBytes);
                if (sizeE.getWidth() > 0 && sizeE.getHeight() > 0) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = C1115e.a(sizeE, 51200);
                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bmpBytes, 0, bmpBytes.length, options);
                }
            } catch (Exception e4) {
                Log.e("BitmapUtils", "decodeBytes: " + e4.getMessage(), e4);
            } catch (OutOfMemoryError e7) {
                Log.e("BitmapUtils", "decodeBytes: OutOfMemoryError", e7);
            }
            C2347b c2347bC = C2346a.c(bmpBytes);
            Long l10 = C2877d.b;
            activity.setResult(-1, new Intent("inline-data").putExtra("data", C1115e.h(c2347bC.r(), bitmapDecodeByteArray)));
            activity.finish();
        }
        P9.o oVar2 = k10.L2().f23573k;
        if (oVar2 != null) {
            oVar2.k();
        }
    }

    public void doLaterReleaseIfNeed() {
        K k10 = this.mCallback;
        if (k10 == null) {
            Log.w(TAG, "doLaterReleaseIfNeed: mActivity is null...", new Object[0]);
            return;
        }
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR == null || !abstractC0984aR.Z() || !this.mParalManager.e || abstractC0984aR.w() <= 0) {
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.removeMessages(50);
            }
            if (k10.isActivityPaused()) {
                boolean z4 = abstractC0984aR != null && abstractC0984aR.Z();
                if (z4) {
                    Log.d(TAG, "doLaterRelease", new Object[0]);
                } else {
                    Log.d(TAG, "doLaterRelease but session is closed", new Object[0]);
                }
                k10.sf(this, z4);
                return;
            }
            if (isDeparted()) {
                Log.w(TAG, "doLaterReleaseIfNeed: isDeparted...", new Object[0]);
            } else if (this.mHandler != null) {
                doLaterReleaseCheckTexture();
            }
        }
    }

    @JacocoForceIgnore
    public boolean enablePreviewAsThumbnail() {
        if (!this.mModuleStateMgr.w()) {
            return false;
        }
        if (this.mParalManager.e || this.mSupportAnchorFrame) {
            return true;
        }
        getModuleState().getClass();
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.k1() && !s4.i.s(getModuleIndex())) {
            EffectController effectControllerQ = EffectController.q();
            int i10 = this.mModuleIndex;
            effectControllerQ.getClass();
            if (effectControllerQ.x(true, com.android.camera.data.data.v.x(i10))) {
                return false;
            }
        }
        if (com.android.camera.data.data.j.L() || Z.a.i().g("pref_camera_portrait_mode_key", false)) {
            return true;
        }
        if (this.mModuleIndex == 173 || com.android.camera.data.data.v.S() || com.android.camera.data.data.v.e0() || c3593b.y0()) {
            return false;
        }
        int i11 = this.mModuleIndex;
        C0491 c0491 = c3593b.e;
        if (i11 == 171 && this.mCameraManager.x0()) {
            c0491.getClass();
            return false;
        }
        P5.G gN = this.mCameraManager.N();
        if (this.mModuleIndex == 163 && gN.f6521a.f6593K0.a()) {
            return c0491.n();
        }
        if (gN.f6521a.f6593K0.a()) {
            return false;
        }
        P5.H h10 = gN.f6521a;
        return h10.f6655a1 || h10.f6664c1 || h10.f6616Q0;
    }

    public C3461e genCameraAction() {
        return new C3461e(this);
    }

    @Override // com.xiaomi.camera.module.PhotoBase
    @NonNull
    public String generatePhotoTitle() {
        return s4.i.s(getModuleIndex()) ? this.mTimerBurst.M2() : super.generatePhotoTitle();
    }

    public boolean getAiSceneEnabled() {
        this.mAiSceneMgr.f28944c = com.android.camera.data.data.h.g(this.mModuleIndex);
        return this.mAiSceneMgr.f28944c;
    }

    public C3458b getAiSceneManager() {
        return this.mAiSceneMgr;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public P.f getApertureManager() {
        if (this.mApertureManager == null) {
            this.mApertureManager = new H(this);
        }
        return this.mApertureManager;
    }

    public C3497a getCaptureButtonStatus() {
        return this.mCaptureButtonStatus;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public long getCaptureStartTime() {
        return getImageModuleState().f28959y;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public String getDebugInfo() {
        P5.H hS;
        MeteringRectangle[] meteringRectangleArr;
        String strK;
        CameraCharacteristics cameraCharacteristics;
        StringBuilder sb2 = new StringBuilder();
        int moduleIndex = getModuleIndex();
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if (capabilities != null && (cameraCharacteristics = capabilities.d) != null) {
            float[] fArr = (float[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
            float[] fArr2 = (float[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_APERTURES);
            if (fArr != null && fArr.length > 0) {
                sb2.append("lensFocal:");
                sb2.append(fArr[0]);
                sb2.append(" ");
            }
            if (fArr2 != null && fArr2.length > 0) {
                sb2.append("lensApertues:");
                sb2.append(fArr2[0]);
                sb2.append(" ");
            }
        }
        if (moduleIndex == 167) {
            sb2.append("sceneProfession:true");
        }
        sb2.append("zoomMultiple:");
        sb2.append(getZoomManager().l0());
        sb2.append(" ");
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR != null && (hS = abstractC0984aR.s()) != null && (meteringRectangleArr = hS.f6662c) != null && meteringRectangleArr.length > 0) {
            MeteringRectangle meteringRectangle = meteringRectangleArr[0];
            if (meteringRectangle == null) {
                strK = SessionDescription.SUPPORTED_SDP_VERSION;
            } else {
                int x2 = meteringRectangle.getX();
                int y10 = meteringRectangle.getY();
                strK = C0644w3.k(C0589l2.b(x2, y10, "[", ab.b, ab.b), meteringRectangle.getWidth() + x2, ab.b, meteringRectangle.getHeight() + y10, "]");
            }
            A.X.n(sb2, "afRoi:", strK, " ");
        }
        String strL = Ae.b.l((RectF[]) InterfaceC1087o0.impl().map(new O1.g(this, 4)).orElse(null));
        if (!TextUtils.isEmpty(strL)) {
            A.X.n(sb2, "faceRoi:", strL, " ");
        }
        sb2.append("filterId:");
        sb2.append(com.android.camera.data.data.h.K());
        sb2.append(" AIScene:");
        return C0542c0.k(sb2, " ", this.mAiSceneMgr.b);
    }

    @Override // com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getDismissPureBlurDelayTime() {
        return 0L;
    }

    @Override // com.xiaomi.camera.module.PhotoBase
    @NonNull
    public R2 getEncodingQuality() {
        R2 encodingQuality = super.getEncodingQuality();
        return (!this.mMultiCap.d || encodingQuality.ordinal() <= 1) ? encodingQuality : R2.NORMAL;
    }

    @Override // com.android.camera.module.BaseModule
    public P.g getExposureModeManager() {
        if (this.mExposureModeManager == null) {
            this.mExposureModeManager = new I(this);
        }
        return this.mExposureModeManager;
    }

    @JacocoForceIgnore
    public long getFixTimeBackCamera() {
        return 0L;
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public long getFixTimeForBackSAT(C0996g c0996g) {
        if (isIn3OrMoreSatMode() || this.mCameraManager.s()) {
            if (this.mMutexModePicker.b()) {
                return C0998h.O(c0996g);
            }
            if (this.mMutexModePicker.a()) {
                return C0998h.N(c0996g);
            }
            if (((Boolean) Optional.ofNullable(getModuleState()).map(new A3.U(7)).map(new C0714o0(15)).orElse(Boolean.FALSE)).booleanValue()) {
                return C0998h.P(c0996g);
            }
            if (this.mCameraManager.r() == null || !this.mCameraManager.N().f6521a.f6734r1) {
                if ((c0996g.M() & 3840) != 0) {
                    return ((c0996g.M() & 3840) >> 8) * ((long) c0996g.L());
                }
                return 0L;
            }
            if ((c0996g.M() & 15728640) != 0) {
                return ((c0996g.M() & 15728640) >> 20) * ((long) c0996g.L());
            }
            return 0L;
        }
        if (this.mMutexModePicker.a()) {
            return C0998h.N(c0996g);
        }
        if (this.mMutexModePicker.b()) {
            return C0998h.O(c0996g);
        }
        if (((Boolean) Optional.ofNullable(getModuleState()).map(new A3.U(7)).map(new C0714o0(15)).orElse(Boolean.FALSE)).booleanValue()) {
            return C0998h.P(c0996g);
        }
        if (F3.f.f0(C0998h.i(c0996g))) {
            if ((c0996g.M() & 263882790666240L) != 0) {
                return ((c0996g.M() & 263882790666240L) >> 44) * ((long) c0996g.L());
            }
            return 0L;
        }
        if (!F3.f.c0(C0998h.i(c0996g)) || (c0996g.M() & 4222124650659840L) == 0) {
            return 0L;
        }
        return ((c0996g.M() & 4222124650659840L) >> 48) * ((long) c0996g.L());
    }

    @JacocoForceIgnore
    public long getFixTimeFrontCamera() {
        return 0L;
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public GraphDescriptorBean getGraphDescriptorBean() {
        int iA = C3231b.a(this.mCameraManager.getActualCameraId());
        if (iA == 0) {
            iA = 513;
        }
        return new GraphDescriptorBean(0, 1, true, iA);
    }

    public C3460d getHdrColorReproduction() {
        return this.mHdrColorReproduction;
    }

    public C3462f getImageCameraMgr() {
        return (C3462f) this.mCameraManager;
    }

    public boolean getIsCaptureDownScene() {
        return this.mIsCaptureDownScene;
    }

    public int getJpegRotation() {
        return Ag.c.u(this.mCameraManager.G0(), ((C3305a) this.mAppStateMgr).f28147c, 90);
    }

    public Surface getLivephotoEisSurface() {
        return null;
    }

    @Override // fb.InterfaceC2586a
    @NonNull
    public Object getMateDataParserLock() {
        return this.mMateDataParserLock;
    }

    public boolean getMixedQuickShotSupportOfBackCamera() {
        return false;
    }

    public boolean getMixedQuickShotSupportOfFrontCamera() {
        return false;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public c1.o getModuleDeviceParam() {
        boolean zIsParallelSessionEnable = isParallelSessionEnable();
        int i10 = this.mModuleIndex;
        int iG0 = this.mCameraManager.G0();
        int actualCameraId = this.mCameraManager.getActualCameraId();
        C0996g capabilities = this.mCameraManager.getCapabilities();
        boolean z4 = ((C3305a) getAppStateMgr()).f28151i;
        boolean z7 = zIsParallelSessionEnable || C3593b.P();
        c1.e eVar = new c1.e();
        eVar.f11615f = z7;
        eVar.b = iG0;
        eVar.e = z4;
        eVar.d = capabilities;
        eVar.f11627c = actualCameraId;
        eVar.f11626a = i10;
        return eVar;
    }

    @Override // com.android.camera.module.BaseModule
    public C0629t3.a getMutexCallback() {
        return new c();
    }

    @Override // fb.InterfaceC2586a
    @NonNull
    public C3479w getNightManager() {
        return this.mNightManager;
    }

    public int getPictureFormatSuitableForShot(int i10) {
        if (!com.android.camera.data.data.j.L() || !C3464h.b(i10)) {
            return this.mLoadStreamSizeBase.f28981D;
        }
        Log.d(TAG, "getPictureFormatSuitableForShot, live photo is on", new Object[0]);
        return 256;
    }

    public v9.f getPictureInfo(boolean z4) {
        C0996g capabilities;
        v9.f fVar = new v9.f();
        fVar.b(getImageCameraMgr().f1() != isFrontMirror());
        fVar.f(this.mCameraManager.x0());
        fVar.f29209f = getImageCameraMgr().e1();
        fVar.c(((b0.F) Z.a.a().v(b0.F.class)).getComponentValue(this.mModuleIndex));
        fVar.e(this.mOperatingMode);
        fVar.f29228y = this.mModuleIndex;
        try {
            fVar.b.put("smallPicture", z4);
        } catch (JSONException e2) {
            Log.e("PictureInfo", "setThumbnail JSONException occurs ", e2);
        }
        Locale locale = Locale.ENGLISH;
        fVar.f29196C = L3.b.c() + "_" + L3.b.d;
        C3458b c3458b = this.mAiSceneMgr;
        fVar.e = c3458b.f28944c;
        int i10 = c3458b.b;
        fVar.d = i10;
        try {
            fVar.b.put("AIScene", i10);
        } catch (JSONException e4) {
            Log.e("PictureInfo", "setAIScene JSONException occurs ", e4);
        }
        if (this.mModuleIndex == 167) {
            fVar.f29213j = true;
        }
        fVar.f29212i = this.mMultiCap.d;
        int iK = com.android.camera.data.data.h.K();
        fVar.f29211h = iK;
        try {
            fVar.b.put("filterId", iK);
        } catch (JSONException e7) {
            Log.e("PictureInfo", "setFilter JSONException occurs ", e7);
        }
        com.android.camera.data.data.j.f(this.mModuleIndex);
        if (this.mCameraManager.x0()) {
            fVar.f29221r = "front";
        } else {
            int actualCameraId = getActualCameraId();
            if (actualCameraId == F3.f.T().A()) {
                fVar.f29221r = androidx.concurrent.futures.a.e(actualCameraId, "_RearUltra");
            } else if (actualCameraId == F3.f.T().h() && C3593b.C0436b.f29857a.e.R6()) {
                fVar.f29221r = androidx.concurrent.futures.a.e(actualCameraId, "_RearMacro");
            } else if (actualCameraId == F3.f.T().j()) {
                fVar.f29221r = androidx.concurrent.futures.a.e(actualCameraId, "_RearTele");
            } else if (actualCameraId == F3.f.T().s()) {
                fVar.f29221r = androidx.concurrent.futures.a.e(actualCameraId, "_RearTele4x");
            } else if (actualCameraId == F3.f.T().x()) {
                fVar.f29221r = androidx.concurrent.futures.a.e(actualCameraId, "_RearWide");
            } else if (actualCameraId == F3.f.T().F()) {
                fVar.f29221r = androidx.concurrent.futures.a.e(actualCameraId, "_rear");
            }
        }
        float[] fArr = this.mFocalLengths;
        if (fArr != null && fArr.length > 0) {
            fVar.f29222s = fArr[0];
        }
        l.a aVar = this.mNightManager.f29075g;
        if (aVar != null) {
            String str = aVar.f21628h;
            if (str != null) {
                fVar.f29201H = str;
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("superNightExif:{luxIndex: " + aVar.f21624a);
                sb2.append(" light: " + aVar.b);
                sb2.append(" darkRatio: " + aVar.f21625c);
                sb2.append(" middleRatio: " + aVar.d);
                sb2.append(" brightRatio: " + aVar.e);
                sb2.append(" result: " + aVar.f21626f + "}");
                String string = sb2.toString();
                if (!TextUtils.isEmpty(string)) {
                    fVar.f29200G = string;
                }
            }
        }
        float[] fArr2 = this.mApertures;
        if (fArr2 != null && fArr2.length > 0) {
            fVar.f29223t = fArr2[0];
        }
        if (!TextUtils.isEmpty(this.mDebugFaceInfos)) {
            fVar.f29220q = this.mDebugFaceInfos;
        }
        if (!TextUtils.isEmpty(this.mAiCompositionInfo)) {
            fVar.f29229z = this.mAiCompositionInfo;
        }
        fVar.f29202I = this.mOperatingMode;
        float fL0 = getZoomManager().l0();
        fVar.f29215l = fL0;
        try {
            fVar.b.put("zoomMultiple", fL0);
        } catch (JSONException e10) {
            Log.e("PictureInfo", "setZoomMulti JSONException occurs ", e10);
        }
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR != null) {
            P5.H hS = abstractC0984aR.s();
            if (hS != null) {
                fVar.f29206N = hS.f6704l0;
                fVar.f29214k = hS.f6680g0;
                MeteringRectangle[] meteringRectangleArr = hS.f6662c;
                if (meteringRectangleArr != null && meteringRectangleArr.length > 0) {
                    MeteringRectangle meteringRectangle = meteringRectangleArr[0];
                    if (meteringRectangle == null) {
                        fVar.f29216m = SessionDescription.SUPPORTED_SDP_VERSION;
                    } else {
                        fVar.f29219p = meteringRectangle;
                        fVar.f29217n = meteringRectangle.getX();
                        fVar.f29218o = meteringRectangle.getY();
                    }
                }
            }
            a1 a1VarJ = abstractC0984aR.J();
            if (a1VarJ != null && a1VarJ.b() != null) {
                fVar.f29226w = a1VarJ.b().f7007O;
                fVar.f29227x = a1VarJ.b().f7008P;
            }
        }
        if (getModuleState().G() != null && !"i:0".equals(com.android.camera.data.data.h.t()) && (capabilities = this.mCameraManager.getCapabilities()) != null && capabilities.m() == 2) {
            try {
                fVar.b.put("BeautyLevel", getModuleState().G().f13720a);
            } catch (JSONException e11) {
                Log.e("PictureInfo", "setBeautyLevel JSONException occurs ", e11);
            }
        }
        if (this.mModuleIndex == 173) {
            try {
                fVar.b.put("NightScene", 1);
            } catch (JSONException e12) {
                Log.e("PictureInfo", "setNightScene JSONException occurs ", e12);
            }
        }
        fVar.a();
        return fVar;
    }

    public int getRawCallbackType() {
        return 0;
    }

    public int getReprocessDataSize() {
        this.mParalManager.getClass();
        return ((Integer) Optional.ofNullable(b.c.f12763a.a()).map(new A3.H(5)).orElse(0)).intValue();
    }

    public C3451C getSmartSceneManager() {
        return this.mSmartSceneMgr;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    public C3452D getSuperNightCbImpl() {
        if (this.mSuperNightCbImageImpl == null) {
            this.mSuperNightCbImageImpl = new C3452D(this);
        }
        return this.mSuperNightCbImageImpl;
    }

    @JacocoIgnore(ignore = false, key = "isSupportEnableHighQualityQuickShotByTag", type = 2)
    public boolean getTagSupportModeBackCamera() {
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportEnableHighQualityQuickShotByTag", type = 2)
    public boolean getTagSupportModeFrontCamera() {
        return false;
    }

    public H.m getWatermarkItem() {
        return null;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new N5.p(this);
        }
        return this.mZoomManager;
    }

    public boolean handleCoverViewForNormalCapture() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0151  */
    @Override // com.android.camera.module.BaseModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handleMessage(int i10, @NonNull Message message) throws Throwable {
        if (i10 == 3) {
            Log.d(TAG, "receive CLEAR_SCREEN_DELAY", new Object[0]);
            getWindowOpt().ifPresent(new com.android.camera.features.mode.capture.j(10));
        } else if (i10 == 4) {
            checkActivityOrientation();
            if (SystemClock.uptimeMillis() - this.mOnResumeTime < 5000) {
                this.mHandler.sendEmptyMessageDelayed(4, 100L);
            }
        } else if (i10 != 9) {
            if (i10 != 10) {
                DualScreenManager.b bVar = DualScreenManager.e;
                if (i10 == 17) {
                    Log.d(TAG, "receive MSG_KEEP_SCREEN_ON", new Object[0]);
                    this.mHandler.removeMessages(17);
                    this.mHandler.removeMessages(3);
                    this.mHandler.removeMessages(111);
                    bVar.a();
                    DualScreenManager.a(this.mHandler);
                    getWindowOpt().ifPresent(new Qc.c(21));
                    this.mHandler.sendEmptyMessageDelayed(3, getScreenDelay());
                } else if (i10 == 31) {
                    setOrientationParameter();
                } else if (i10 == 53) {
                    this.mModuleStateMgr.q(70);
                    this.mCameraAction.onShutterButtonClick(this.mModuleStateMgr.t());
                } else if (i10 == 73) {
                    Y.a aVar = Y.a.f10219f;
                    int i11 = message.arg1;
                    boolean z4 = message.arg2 == 1;
                    aVar.getClass();
                    Y.a.n(i11, true, z4, true, false);
                } else if (i10 == 75) {
                    this.mDelayTimeReturned = true;
                    Log.d(TAG, "receive MSG_FIXED_SNAP_SHOT_DELAY_TIME", new Object[0]);
                    if (this.mShutterReturned) {
                        resetStatusToIdle();
                    }
                } else if (i10 == 111) {
                    Log.d(TAG, "receive CLEAR_SECOND_SCREEN_DELAY", new Object[0]);
                    bVar.a();
                    DualScreenManager.b();
                } else if (i10 == 50) {
                    Log.w(TAG, "Oops, capture timeout later release timeout!", new Object[0]);
                    onPictureTakenFinished(false, 0L, 0);
                } else if (i10 != 51) {
                    switch (i10) {
                        case 58:
                            V3.B.impl().ifPresent(new O5.e(1, this, message));
                            break;
                        case 59:
                            Log.d(TAG, "receive MSG_FIXED_SHOT2SHOT_TIME_OUT", new Object[0]);
                            resetStatusToIdle();
                            break;
                        case 60:
                            Log.d(TAG, "fallback timeout", new Object[0]);
                            this.mCameraManager.T0(0);
                            this.mCameraManager.C(false);
                            this.mCameraManager.c(-1);
                            if (this.mCameraManager.w() && this.mCameraManager.D() == 1) {
                                this.mCameraManager.X0(false);
                                this.mHandler.sendEmptyMessage(64);
                            }
                            break;
                        case 61:
                            Log.d(TAG, "wait save finish timeout", new Object[0]);
                            setNeedWaitSaveFinish(false);
                            InterfaceC1064d.impl().ifPresent(new i1(15));
                            break;
                        default:
                            switch (i10) {
                                case 64:
                                    onWaitingFocusFinished();
                                    break;
                                case 65:
                                    this.mHandler.sendEmptyMessageDelayed(66, 5000L);
                                    showAutoHibernationTip();
                                    break;
                                case 66:
                                    enterAutoHibernation();
                                    break;
                                default:
                                    return super.handleMessage(i10, message);
                            }
                            break;
                    }
                } else {
                    onCameraOpenedFail();
                }
            }
        }
        return true;
    }

    public void handleZslSoundAndAnim(a1 a1Var) {
        if (needZslSound(a1Var)) {
            C3497a c3497a = this.mCaptureButtonStatus;
            if (c3497a != null) {
                c3497a.a(new E1(this, 18), null, ca.d.d);
                return;
            }
            Log.i(TAG, "takePicture play sound", new Object[0]);
            playCameraSound(0);
            animateCapture();
        }
    }

    @Override // com.xiaomi.camera.module.PhotoBase
    public void handledSuperNightResult() {
        this.mNightManager.c();
        C3479w c3479w = this.mNightManager;
        c3479w.getClass();
        if (Z.a.i().f21932B) {
            return;
        }
        if (c3479w.e) {
            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC3478v(c3479w, 0));
        }
        if (c3479w.f()) {
            c3479w.f29080l = 0;
            return;
        }
        InterfaceC2586a interfaceC2586a = c3479w.f29072a.get();
        if (interfaceC2586a == null) {
            return;
        }
        InterfaceC3314j cameraManager = interfaceC2586a.getCameraManager();
        t0 t0Var = (t0) Z.a.i().v(t0.class);
        if (interfaceC2586a.isMultiCaptureWorking() || t0Var == null || !t0Var.a()) {
            return;
        }
        if (C0998h.c1(cameraManager.getCapabilities())) {
            if (com.android.camera.data.data.o.f0()) {
                Log.d("NightManager", "prepareLongExpCaptureIfNeeded: mivi super night is canceled", new Object[0]);
                return;
            }
            cameraManager.N().P(0);
        }
        if (Z.a.i().f21932B) {
            return;
        }
        if (C3593b.P()) {
            if (!t0Var.f21968k) {
                Log.i("NightManager", "mivi2 playCameraSound", new Object[0]);
                t0Var.f21968k = true;
                interfaceC2586a.stopCameraSound();
                interfaceC2586a.playCameraSound(0);
                if (C3593b.C0436b.f29857a.R0(t0Var.f21961a) ? t0Var.g() : true) {
                    interfaceC2586a.animateCapture();
                }
                C1439d.f().r();
            }
        } else if (!t0Var.f21967j) {
            t0Var.f21967j = true;
            Log.d("NightManager", "mivi night readpixel", new Object[0]);
            interfaceC2586a.getModuleCallback().Cf().w(De.c.f1938a, Boolean.TRUE);
            C1439d.f().r();
        }
        if (t0Var.f21966i) {
            Log.d("NightManager", "handleLongExpCaptureIfNeeded", new Object[0]);
            Disposable disposable = c3479w.b;
            if (disposable != null && !disposable.isDisposed()) {
                c3479w.b.dispose();
                c3479w.b = null;
            }
            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new miuix.appcompat.internal.app.widget.a(t0Var, 2));
        } else if (t0Var.g()) {
            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new A3.G(3));
        }
        interfaceC2586a.lockScreenOrientation(false);
    }

    public void hidePostCaptureAlert() {
        if (getCameraManager().D() != 0) {
            return;
        }
        getUserEventMgr().enableCameraControls(true);
        restartPreview();
        InterfaceC1087o0.impl().ifPresent(new com.android.camera.fragment.s(7, (byte) 0));
        g.a.f8386a.d(P0.class).ifPresent(new a2.e(14));
        Optional<InterfaceC1069f0> optionalImpl = InterfaceC1069f0.impl();
        if (!optionalImpl.isPresent()) {
            Log.w(TAG, "showPostCaptureAlert: lost BaseDelegate", new Object[0]);
            return;
        }
        K k10 = this.mCallback;
        InterfaceC3182c interfaceC3182cZ5 = k10 != null ? k10.Z5() : null;
        if (interfaceC3182cZ5 != null && ((V9SuspendShutterButton) interfaceC3182cZ5).f17055n) {
            interfaceC3182cZ5.setSuspendShutterVisibility(0);
        }
        optionalImpl.get().hide();
    }

    public boolean ignoreCameraKeyEvent() {
        return ignoreKeyEvent() || this.mCameraManager.D() == 0 || ((Boolean) InterfaceC1064d.impl().map(new e0.o(2)).orElse(Boolean.FALSE)).booleanValue();
    }

    @JacocoIgnore(ignore = false, key = "isSatPipSupported", type = 2)
    public void initZoomMapControllerIfNeeded() {
    }

    @Override // com.android.camera.module.BaseModule, V3.R0
    @JacocoForceIgnore
    public boolean isBlockSnap() {
        boolean z4;
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if ((abstractC0984aR != null && !abstractC0984aR.Z()) || isCloudWatermarkProcessing(abstractC0984aR, 3)) {
            return true;
        }
        if (isSnapshotInProgress()) {
            Log.i(TAG, "isBlockSnap: snapshot is in progress", new Object[0]);
            return true;
        }
        if (this.mModuleStateMgr.isPaused()) {
            Log.i(TAG, "isBlockSnap: paused", new Object[0]);
            return true;
        }
        if (this.mCameraManager.K0()) {
            Log.i(TAG, "isBlockSnap: isTargetZooming", new Object[0]);
            return true;
        }
        if (this.mModuleStateMgr.M()) {
            Log.i(TAG, "isBlockSnap: zooming", new Object[0]);
            return true;
        }
        if (needKeepCoverView()) {
            Log.i(TAG, "isBlockSnap: isKeptBitmapTexture", new Object[0]);
            return true;
        }
        if (this.mMultiCap.d) {
            Log.i(TAG, "isBlockSnap: multiSnap", new Object[0]);
            return true;
        }
        if (this.mCameraManager.D() == 0) {
            Log.i(TAG, "isBlockSnap: getCameraState() = CameraStateConstant.PREVIEW_STOPPED", new Object[0]);
            return true;
        }
        boolean zShouldShotOneByOne = shouldShotOneByOne(this.mCameraManager.r()) | isCaptureWillCostHugeMemory();
        if (isParallelSessionEnable() && zShouldShotOneByOne) {
            this.mParalManager.getClass();
            if (((Boolean) Optional.ofNullable(b.c.f12763a.a()).map(new C0593m1(5)).orElse(Boolean.FALSE)).booleanValue()) {
                Log.i(TAG, "isBlockSnap: shooting super night or shooting with huge memory, then discard snap", new Object[0]);
                return true;
            }
        }
        if (isQueueFull()) {
            Log.i(TAG, "isBlockSnap: queue is full", new Object[0]);
            return true;
        }
        if (isTransitQueueFull()) {
            Log.i(TAG, "isBlockSnap:friend mode transitQueue is full", new Object[0]);
            return true;
        }
        if (this.mCameraManager.r() != null) {
            AbstractC0984a abstractC0984aR2 = this.mCameraManager.r();
            boolean z7 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (abstractC0984aR2.N((c3593b.x1() || !this.mMutexModePicker.a() || isHighQualityQuickShotSupport() || shouldEnableMfHdrQuickShot()) ? false : true) && !this.mCameraManager.y0(getPreviewSnapParam())) {
                InterfaceC3314j interfaceC3314j = this.mCameraManager;
                getPreviewSnapParam();
                if (!interfaceC3314j.j0() && !c3593b.e.J3()) {
                    Log.i(TAG, "isBlockSnap: mCamera2Device's boolean is true", new Object[0]);
                    return true;
                }
            }
        }
        if (C3593b.P() && !MIVICaptureManager.isSnapshotAvailable()) {
            Log.i(TAG, "isBlockSnap: mivi queue is full", new Object[0]);
            return true;
        }
        if (isInCountDown()) {
            Log.i(TAG, "isBlockSnap: counting down", new Object[0]);
            return true;
        }
        if (getNeedWaitSaveFinish()) {
            Log.i(TAG, "isBlockSnap: waiting save finish", new Object[0]);
            return true;
        }
        G3.f fVar = this.mParalManager;
        if (fVar.e) {
            synchronized (fVar.f3014c) {
                z4 = fVar.b;
            }
        } else {
            z4 = true;
        }
        if (!z4) {
            Log.i(TAG, "isBlockSnap: parallel session hasn't been configured", new Object[0]);
            return true;
        }
        if (this.mHandler.hasMessages(64)) {
            Log.i(TAG, "isBlockSnap: has message MSG_RESUME_CAPTURE", new Object[0]);
            return true;
        }
        Log.i(TAG, "isBlockSnap: return false", new Object[0]);
        return false;
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public final boolean isBokehUltraWideBackCamera() {
        return this.mCameraManager.getActualCameraId() == F3.f.T().w();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isCameraSwitchingDuringZoomingAllowed() {
        if (this.mCameraManager.x0()) {
            f0.e0 e0Var = (f0.e0) Z.a.i().v(f0.e0.class);
            return e0Var.b && e0Var.f21833j;
        }
        if (com.android.camera.data.data.m.m()) {
            return super.isCameraSwitchingDuringZoomingAllowed();
        }
        C3593b.C0436b.f29857a.getClass();
        return (!C3593b.u() || com.android.camera.data.data.h.A0(this.mModuleIndex) || L.j() || this.mCameraManager.x0()) ? false : true;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isCaptureIntent() {
        return ((C3305a) getAppStateMgr()).f28151i;
    }

    public boolean isCaptureWillCostHugeMemory() {
        return isHugeMemCaptureScene();
    }

    @JacocoIgnore(ignore = false, key = "isFrontCUPLens", type = 0)
    public boolean isCupCaptureEnabled() {
        return false;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, V3.R0, com.android.camera.module.J
    public boolean isDoingAction() {
        return super.isDoingAction() || this.mMultiCap.d;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isDolbyVisionPreview() {
        return false;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, V3.R0
    public boolean isDownCapturing() {
        return getImageModuleState().f28960z > 0;
    }

    @JacocoIgnore(ignore = false, key = "isMTKPlatform", type = 1)
    public boolean isFallbackToWide() {
        HashMap<Integer, Float> mapE0 = C0998h.e0(this.mCameraManager.getCapabilities());
        boolean z4 = this.mCameraManager.r() != null && this.mCameraManager.r().G() == 1;
        if (mapE0 == null || getZoomManager().l0() <= mapE0.getOrDefault(0, Float.valueOf(0.0f)).floatValue() || !z4) {
            return getZoomManager().l0() > 1.0f && z4;
        }
        return true;
    }

    public boolean isFrontMirror() {
        if (com.android.camera.data.data.h.o0()) {
            return !com.android.camera.data.data.o.J();
        }
        if (Q1.e.c().d()) {
            return C3294f.u() || com.android.camera.data.data.o.J();
        }
        if (this.mCameraManager.x0()) {
            return com.android.camera.data.data.o.J();
        }
        return false;
    }

    public boolean isHighQualityQuickShotAndQuickShotMixedUseSupport() {
        return this.mCameraManager.x0() ? getMixedQuickShotSupportOfFrontCamera() : getMixedQuickShotSupportOfBackCamera();
    }

    public boolean isHugeMemCaptureScene() {
        AbstractC0984a abstractC0984aR;
        int i10;
        Integer num;
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.l1() || (abstractC0984aR = this.mCameraManager.r()) == null || (((i10 = abstractC0984aR.s().f6635V0) != 5 && i10 != 7 && i10 != 6 && i10 != 15 && i10 != 19) || (num = this.mSpecShotMode) == null || (num.intValue() != 1 && this.mSpecShotMode.intValue() != 2))) {
            return false;
        }
        Log.d(TAG, "isCaptureWillCostHugeMemory: true >>> capture will trigger AINR ", new Object[0]);
        return true;
    }

    @JacocoIgnore(ignore = false, key = "isSupportQuickshotIsoThresholds", type = 2)
    public boolean isISORight4HWMFNR() {
        return this.mIsISORight4HWMFNR;
    }

    @Override // fb.InterfaceC2586a
    public boolean isInStartingFocusRecording() {
        return this.mInStartingFocusRecording;
    }

    @JacocoIgnore(ignore = false, key = "isMTKPlatform", type = 1)
    public boolean isIsAiShutterOn() {
        return this.mIsAiShutterOn;
    }

    public boolean isLongExpCaptureInCaptureMode() {
        t0 t0Var = (t0) Z.a.i().v(t0.class);
        return t0Var != null && t0Var.f21966i;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.ui.InterfaceC1588t
    public boolean isMeteringAreaOnly() {
        int i10 = this.mCameraManager.N().f6521a.f6694j0;
        return !(this.mCameraManager.a() || !this.mCameraManager.e0() || this.mCameraManager.W()) || 5 == i10 || i10 == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c0  */
    @JacocoIgnore(ignore = false, key = "isSupportSuperResolution", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean isMfnrNeeded() {
        HashMap<Integer, Float> mapE0 = C0998h.e0(this.mCameraManager.getCapabilities());
        float fL0 = getZoomManager().l0();
        boolean z4 = true;
        if (mapE0 == null) {
            if (C3594c.f29863i && needMixQuickShot()) {
                boolean z7 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.V4() && this.mIsISORight4MFNRReplaceSR && fL0 < 3.0f && fL0 > 1.0f) {
                    Log.d(TAG, "mtk mfnrNeeded true", new Object[0]);
                    return true;
                }
            }
            if (fL0 > 1.0f) {
                double d10 = fL0;
                if (d10 >= 2.0d || d10 <= 1.0d) {
                    z4 = false;
                } else {
                    boolean z10 = C3593b.f29847h;
                    if (!androidx.concurrent.futures.a.j(C3593b.C0436b.f29857a.y1(), Locale.ENGLISH, ":", "TELE") || this.mUpscaleImageWithSR) {
                    }
                }
            }
            Log.d(TAG, A.O.b("isMfnrNeeded -> getThresholdZoom is null, and mfnrNeeded: ", z4), new Object[0]);
            return z4;
        }
        if (Wb.g.k(this.mCameraManager.r(), mapE0, fL0) || this.mUpscaleImageWithSR) {
            if (C3593b.C0436b.f29857a.e.V4() && needMixQuickShot()) {
                C0996g capabilities = this.mCameraManager.getCapabilities();
                if (fL0 > 0.0f) {
                    if (capabilities.f7407v6 == null) {
                        ArrayList arrayList = new ArrayList();
                        Boolean bool = capabilities.f7400u6;
                        CameraCharacteristics cameraCharacteristics = capabilities.d;
                        if (bool == null) {
                            d6.J<CameraCharacteristics.Key<byte[]>> j10 = C2215h.f20969S2;
                            if (capabilities.B0(j10.b())) {
                                capabilities.f7400u6 = Boolean.valueOf(((byte[]) d6.K.g(cameraCharacteristics, j10, 57005)) != null);
                            } else {
                                capabilities.f7400u6 = Boolean.FALSE;
                            }
                        }
                        if (capabilities.f7400u6.booleanValue()) {
                            byte[] bArr = (byte[]) d6.K.g(cameraCharacteristics, C2215h.f20969S2, 57005);
                            ArrayList arrayList2 = new ArrayList();
                            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                            byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                            while (byteBufferWrap.position() < byteBufferWrap.limit()) {
                                try {
                                    byteBufferWrap.getInt();
                                    X0 x02 = new X0();
                                    x02.f6859a = new ArrayList();
                                    int i10 = byteBufferWrap.getInt();
                                    Log.i("CameraCapabilities", "getQuickshotNoSRZoomRange: zoom count: " + i10, new Object[0]);
                                    boolean z11 = i10 % 2 != 0;
                                    for (int i11 = 0; i11 < i10 / 2; i11++) {
                                        x02.f6859a.add(new Range(Float.valueOf(byteBufferWrap.getFloat()), Float.valueOf(byteBufferWrap.getFloat())));
                                    }
                                    arrayList2.add(x02);
                                    if (z11) {
                                        byteBufferWrap.getFloat();
                                    }
                                } catch (IndexOutOfBoundsException e2) {
                                    Log.e("CameraCapabilities", "getQuickshotNoSRZoomRange: " + e2.getMessage(), new Object[0]);
                                }
                            }
                            arrayList = arrayList2;
                        }
                        capabilities.f7407v6 = arrayList;
                    }
                    Iterator it = capabilities.f7407v6.iterator();
                    loop2: while (it.hasNext()) {
                        for (Range range : ((X0) it.next()).f6859a) {
                            if (fL0 >= ((Float) range.getLower()).floatValue() && fL0 <= ((Float) range.getUpper()).floatValue()) {
                                break loop2;
                            }
                        }
                    }
                    z4 = false;
                }
            } else {
                z4 = false;
            }
        }
        Log.d(TAG, A.O.b("mfnrNeeded: ", z4), new Object[0]);
        return z4;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // fb.InterfaceC2586a
    public boolean isMultiCaptureWorking() {
        return this.mMultiCap.d;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public boolean isMultipleRawHdrSupported() {
        return false;
    }

    public boolean isNeedBottomTip() {
        C3477u c3477u = this.mMultiCap;
        return (c3477u.f29058c || c3477u.d) ? false : true;
    }

    @JacocoForceIgnore
    public boolean isNeedDelaySound() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean isNeedMute() {
        return Z.a.i().f21938H;
    }

    @JacocoIgnore(ignore = false, key = "supportNearRangeMode", type = 2)
    public boolean isNeedNearRangeTip() {
        return !this.mTimerBurst.isShooting();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean isNeedThumbnail(boolean z4, boolean z7) {
        boolean z10;
        if (z4 || getEnabledPreviewThumbnail() || z7) {
            z10 = false;
        } else if (this.mModuleIndex == 186) {
            boolean z11 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.m0()) {
                if (this.mModuleIndex != 182 || !C3593b.P()) {
                    z10 = true;
                }
            }
        }
        Log.d(TAG, A.O.b("parallel need thumbnail ", z10), new Object[0]);
        return z10;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public boolean isParallelSessionEnable() {
        if (C3593b.P() || !com.android.camera.data.data.h.h0()) {
            return false;
        }
        if (F3.f.d0(this.mCameraManager.getActualCameraId()) && !C3593b.C0436b.f29857a.V()) {
            return false;
        }
        if (!F3.f.f0(this.mCameraManager.getActualCameraId()) || C3593b.C0436b.f29857a.g1()) {
            return !((C3305a) getAppStateMgr()).f28151i || androidx.concurrent.futures.a.j(C3593b.C0436b.f29857a.e.Q5(), Locale.ENGLISH, ":", "CAPTURE_INTENT");
        }
        return false;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPrepareRecording() {
        return false;
    }

    @JacocoIgnore(ignore = false, key = "useLegacyFlashMode", type = 0)
    public boolean isPreviewThumbnailWhenFlash() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.h7()) {
            return (ExifInterface.GPS_MEASUREMENT_3D.equals(this.mLastFlashMode) || IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(this.mLastFlashMode)) ? false : true;
        }
        return true;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isPurePreview() {
        return false;
    }

    @Override // com.xiaomi.camera.module.PhotoBase
    public boolean isQueueFull() {
        boolean zK;
        G3.f fVar = this.mParalManager;
        boolean z4 = fVar.e;
        if (!z4) {
            return super.isQueueFull();
        }
        if (!z4) {
            return false;
        }
        if (((Boolean) Optional.ofNullable(fVar.f3013a.get()).map(new A.J(5)).map(new C0611q(6)).orElse(Boolean.FALSE)).booleanValue()) {
            return true;
        }
        b.C0201b c0201bA = b.c.f12763a.a();
        if (c0201bA != null) {
            zK = c0201bA.k();
        } else {
            Log.w("ParallelManager", "isParallelQueueFull: NOTICE: CHECK WHY BINDER IS NULL!", new Object[0]);
            zK = false;
        }
        if (zK) {
            Log.w("ParallelManager", "isParallelQueueFull: isNeedWaitProcess", new Object[0]);
        }
        return zK;
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public boolean isQuickShotMultiFrameToZsl() {
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        if (interfaceC3314j == null) {
            return false;
        }
        AbstractC0984a abstractC0984aR = interfaceC3314j.r();
        P5.H hS = abstractC0984aR.s();
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.f2()) {
            Log.d(TAG, "isQuickShotMultiFrameToZsl: isMfnrAlogUpQuickShotEnabled false", new Object[0]);
            return false;
        }
        if (!abstractC0984aR.f6959m) {
            Log.d(TAG, "isQuickShotMultiFrameToZsl: isFixShotTime false", new Object[0]);
            return false;
        }
        if (!b.c.f12763a.a().h()) {
            Log.d(TAG, "isQuickShotMultiFrameToZsl: isAnyRequestIsHWMFNRProcessing false", new Object[0]);
            return false;
        }
        if (hS.e2) {
            Log.d(TAG, "isQuickShotMultiFrameToZsl: isAiShutterExistMotion true", new Object[0]);
            return false;
        }
        boolean z7 = hS.f6666c3;
        boolean z10 = hS.f6670d3;
        boolean z11 = hS.f6673e3;
        int iX = abstractC0984aR.x();
        boolean z12 = abstractC0984aR.s().f6596L0;
        int iV = abstractC0984aR.v();
        if (z10 && !z7) {
            return true;
        }
        if (!z12 && z11 && z7 && iX > iV) {
            return true;
        }
        Log.d(TAG, "isQuickShotMultiFrameToZsl: isQuickShot... false", new Object[0]);
        return false;
    }

    @JacocoForceIgnore
    public boolean isQuickShotSupport() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, V3.R0, com.android.camera.module.J, fb.InterfaceC2586a
    public boolean isRecording() {
        return (this.mTimerBurst.isShooting() && !this.mTimerBurst.Yd()) || (Z.a.i().f21957x && !((Boolean) b1.impl().map(new C0611q(17)).orElse(Boolean.FALSE)).booleanValue());
    }

    @Override // com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isRecordingPaused() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isRepeatingRequestInProgress() {
        return this.mMultiCap.d && 3 == this.mCameraManager.D();
    }

    public boolean isSatMultipleRawUseCase(@Nullable a1.a aVar) {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isSelectingCapturedResult() {
        return ((C3305a) getAppStateMgr()).a();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public boolean isShot2GalleryOrEnableParallel() {
        return this.mEnableShot2Gallery || this.mParalManager.e || this.mSupportAnchorFrameAsThumbnail;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.ui.InterfaceC1588t
    public boolean isShowAeAfLockIndicator() {
        return this.mCameraManager.u0();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.ui.InterfaceC1588t
    public boolean isShowCaptureButton() {
        return isSupportTapShoot();
    }

    @Override // fb.InterfaceC2586a
    public boolean isShutterLongClickRecording() {
        return this.mIsShutterLongClickRecording;
    }

    @JacocoIgnore(ignore = false, key = "supportHdrAndSuperResolution", type = 0)
    public boolean isSuperResolutionHDR() {
        HashMap<Integer, Float> mapE0 = C0998h.e0(this.mCameraManager.getCapabilities());
        if (mapE0 != null) {
            return Wb.g.k(this.mCameraManager.r(), mapE0, getZoomManager().l0());
        }
        return getZoomManager().l0() > 1.0f && TtmlNode.TEXT_EMPHASIS_AUTO.equals(((b0.F) Z.a.a().v(b0.F.class)).getComponentValue(this.mModuleIndex));
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.ui.InterfaceC1588t
    public boolean isSupportTapShoot() {
        int i10 = this.mModuleIndex;
        return (i10 == 171 || i10 == 163 || i10 == 173 || i10 == 175 || i10 == 205 || i10 == 188 || i10 == 186 || L.m(i10) || i10 == 228 || i10 == 184) && com.android.camera.data.data.o.j0();
    }

    @Override // com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @JacocoForceIgnore
    public boolean isTestImageCaptureWithoutLocation() {
        if (((C3305a) getAppStateMgr()).f28153k == null || !((C3305a) getAppStateMgr()).f28153k.toString().contains("android.providerui.cts.fileprovider")) {
            return false;
        }
        Log.d(TAG, "isTestImageCaptureWithoutLocation", new Object[0]);
        return true;
    }

    @JacocoIgnore(ignore = false, key = "supportSwMfnr", type = 0)
    public boolean isUseSwMfnr() {
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.e.S1() && ((abstractC0984aR != null && F3.f.f0(abstractC0984aR.f6950a)) || this.mCameraManager.b())) {
            Log.d(TAG, "SwMfnr force off for ultra wide camera", new Object[0]);
            return false;
        }
        if (!Z.a.f().g("pref_camera_mfnr_sat_enable_key", true)) {
            Log.d(TAG, "Mfnr not enabled", new Object[0]);
            return false;
        }
        c3593b.e.getClass();
        Log.d(TAG, "SwMfnr is not supported", new Object[0]);
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isZoomEnabled() {
        if (com.android.camera.data.data.j.X()) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.e4()) {
                float fL0 = getZoomManager().l0();
                if (!C0998h.p2()) {
                    return false;
                }
                float[] fArrB = C0998h.B(F3.f.T().P());
                return fL0 >= fArrB[0] && fL0 <= fArrB[1];
            }
        }
        if (this.mCameraManager.x0()) {
            boolean z7 = C3593b.f29847h;
            return C3593b.C0436b.f29857a.e.z3();
        }
        if (getImageCameraMgr().g0() && !isInCountDown()) {
            return !((b0.V) Z.a.a().v(b0.V.class)).isSwitchOn(this.mModuleIndex);
        }
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean isZslPreferred() {
        return !C3594c.f29863i;
    }

    @JacocoIgnore(ignore = false, key = "!isSupportEnableHighQualityQuickShotByTag", type = 2)
    public boolean judgeHighQualityQuickShotSupportByFeature() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01dd  */
    @Override // com.android.camera.module.BaseModule, F3.r.b
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean multiCapture() {
        boolean z4;
        int i10 = 4;
        int i11 = 1;
        int i12 = 8;
        int i13 = 3;
        K k10 = this.mCallback;
        if (k10 == null || k10.isActivityPaused()) {
            Log.w(TAG, "multiCapture : Activity already paused, ignore!", new Object[0]);
            this.mMultiCap.e = Boolean.FALSE;
            return false;
        }
        if (this.mCameraAction.d || getImageModuleState().f28960z > 0) {
            Log.d(TAG, "multiCapture: ignore down capture", new Object[0]);
        } else if (isDoingAction()) {
            Log.d(TAG, "multiCapture: doing action", new Object[0]);
            this.mMultiCap.e = Boolean.FALSE;
            InterfaceC1064d.impl().ifPresent(new Zc.c(i12));
            return false;
        }
        final C3477u c3477u = this.mMultiCap;
        WeakReference<Camera2Module> weakReference = c3477u.f29063j;
        Camera2Module camera2Module = weakReference.get();
        if (camera2Module == null || !c3477u.f29058c) {
            z4 = false;
        } else {
            c3477u.f29058c = false;
            camera2Module.getModuleCallback().U7();
            if (l4.C.q()) {
                Log.i("MultiCaptureManager", "Not enough space or storage not ready. remaining=" + l4.C.h(), new Object[0]);
            } else {
                l4.j jVarL2 = camera2Module.getModuleCallback().L2();
                if (jVarL2.f23568f) {
                    Log.w("ImageSaver", "ImageSaver is full", new Object[0]);
                }
                if (jVarL2.f23568f || camera2Module.getModuleCallback().L2().f23570h.get() > 88) {
                    Log.d("MultiCaptureManager", "ImageSaver is busy, wait for a moment!", new Object[0]);
                    camera2Module.getActivityOpt().ifPresent(new C1527n(28));
                } else if (camera2Module.getCameraManager().r() == null) {
                    Log.e("MultiCaptureManager", "multiCapture exception: cameraDevice is null!", new Object[0]);
                } else {
                    if (camera2Module.getCameraManager().r() != null) {
                        camera2Module.getCameraManager().r().c(true);
                    }
                    if (C0998h.l2(camera2Module.getCameraManager().getCapabilities())) {
                        V3.B.impl().ifPresent(new C2831d(i10));
                    } else {
                        V3.B.impl().ifPresent(new com.xiaomi.microfilm.dualcam.mode.d(15));
                    }
                    Log.d("MultiCaptureManager", "prepareMultiCapture", new Object[0]);
                    Camera2Module camera2Module2 = weakReference.get();
                    camera2Module2.getCameraManager().I0().M0();
                    c3477u.d = true;
                    c3477u.f29059f = false;
                    camera2Module2.setDisEnableAsdChain(true);
                    if (camera2Module2.getCameraManager().r() != null) {
                        camera2Module2.getCameraManager().N().f6521a.f6648Y1 = false;
                    }
                    if (!Xb.w.b) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        VMRuntime.getRuntime().clearGrowthLimit();
                        Xb.w.b = true;
                        Log.v("MemoryUtil", A.Q.d(System.currentTimeMillis(), jCurrentTimeMillis, new StringBuilder("clearMemoryLimit() consume:")));
                    }
                    camera2Module2.prepareNormalCapture();
                    S3.b.impl().ifPresent(new C2863a(i13));
                    InterfaceC1087o0.impl().ifPresent(new C2883c(i10));
                    if (com.android.camera.data.data.o.m0(camera2Module2.getModuleIndex())) {
                        Bg.l.v(CameraSchedulers.sMainThreadScheduler, new F1.j(i13), 100L);
                    }
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    if (c3593b.G0() && com.android.camera.data.data.o.S()) {
                        a.c.f9014k.a();
                    }
                    boolean z7 = C3593b.f29847h;
                    int iD = c3593b.e.D();
                    int iMin = iD & 255;
                    int iMax = Math.max((iD >> 8) & 255, 30);
                    AbstractC0984a abstractC0984aR = camera2Module2.getCameraManager().r();
                    if (abstractC0984aR != null) {
                        int iF = F3.f.T().F();
                        int i14 = abstractC0984aR.f6950a;
                        boolean zF0 = iF == i14 ? abstractC0984aR.G() == 1 : F3.f.f0(i14);
                        if (zF0 || camera2Module2.getCameraManager().b() || camera2Module2.getModuleState().J()) {
                            iMin = Math.min(iMin, iMax);
                        }
                        if (camera2Module2.isHeicPreferred() && !c3593b.e.b()) {
                            int i15 = (iD >> 16) & 255;
                            iMin = i15 == 0 ? Math.min(iMin, 50) : i15;
                        }
                        int i16 = C3477u.f29056m;
                        if (i16 != 0) {
                            iMin = i16;
                        }
                        c3477u.f29057a = iMin;
                        Log.d("MultiCaptureManager", "For best user experience, burst capture count is limited to " + c3477u.f29057a, new Object[0]);
                        c3477u.b().removeMessages(49);
                        Observable observableCreate = Observable.create(new C0564g2(c3477u, 10));
                        Scheduler scheduler = CameraSchedulers.sMainThreadScheduler;
                        observableCreate.observeOn(scheduler).map(new C1176d(c3477u, i11)).doFinally(new Action() { // from class: v3.t
                            @Override // io.reactivex.functions.Action
                            public final void run() {
                                C3477u c3477u2 = c3477u;
                                C3477u.f(c3477u2.b);
                                Camera2Module camera2Module3 = c3477u2.f29063j.get();
                                if (camera2Module3 != null) {
                                    camera2Module3.playCameraSound(5);
                                }
                                Bg.l.v(CameraSchedulers.sMainThreadScheduler, new C2(c3477u2, 21), 16L);
                            }
                        }).unsubscribeOn(scheduler).subscribe();
                        AbstractC0984a abstractC0984aR2 = camera2Module.getCameraManager().r();
                        if (c3593b.y0()) {
                            camera2Module.getCameraManager().N().W(17);
                            abstractC0984aR2.g(c3477u.f29057a, camera2Module.getIsCaptureDownScene(), c3477u.new b(camera2Module), camera2Module.getModuleCallback().L2());
                        } else if (c3593b.e.J3()) {
                            camera2Module.getCameraManager().N().W(103);
                            abstractC0984aR2.g(c3477u.f29057a, camera2Module.getIsCaptureDownScene(), c3477u.new b(camera2Module), camera2Module.getModuleCallback().L2());
                        } else if (camera2Module.isParallelSessionEnable()) {
                            camera2Module.getCameraManager().N().W(9);
                            abstractC0984aR2.f(c3477u.f29057a, c3477u.new b(camera2Module), camera2Module.getModuleCallback().L2());
                        } else {
                            camera2Module.getCameraManager().N().W(3);
                            abstractC0984aR2.f(c3477u.f29057a, c3477u.new a(q3.b.j().f27599a.c()), camera2Module.getModuleCallback().L2());
                        }
                        z4 = true;
                    }
                }
            }
            z4 = false;
        }
        c3477u.e = Boolean.valueOf(z4);
        Boolean bool = this.mMultiCap.e;
        return bool != null && bool.booleanValue();
    }

    @Override // com.android.camera.module.BaseModule
    public boolean needDrawFace() {
        return super.needDrawFace() && (this.mFaceAnim == null || Z.a.f().J());
    }

    @Override // com.android.camera.module.BaseModule
    public boolean needFaceDetection() {
        return super.needFaceDetection() && !this.mMultiCap.d;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean needKeepCoverView() {
        return this.mKeepCoverView;
    }

    @JacocoForceIgnore
    public boolean needMixQuickShot() {
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isFastShutterCallbackSupported", type = 0)
    public boolean needQuickShot() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @SuppressLint({"WrongConstant"})
    public void notifyFirstFrameArrived(int i10) {
        super.notifyFirstFrameArrived(i10);
        Log.d(TAG, "notifyAfterFirstFrameArrived.m3ALocked: " + this.mCameraManager.u0(), new Object[0]);
        K k10 = this.mCallback;
        if (k10 != null) {
            k10.Zb().b();
        }
        if (this.mCameraManager.u0()) {
            this.mCameraManager.q0();
            if (this.mCameraManager.I0() != null) {
                this.mCameraManager.I0().B0();
            }
        }
        Bg.l.u(CameraSchedulers.sASDScheduler, new RunnableC1555s(this, 0));
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onActionPause() throws Throwable {
        if (this.mNeedDelaySoundForCapture) {
            stopCameraSound();
        }
        if (this.mTimerBurst.isShooting() || Z.a.i().f21957x) {
            this.mTimerBurst.Qb();
        }
        if (isInCountDown()) {
            tryRemoveCountDownMessage();
        }
        if (this.mMultiCap.d) {
            onBurstPictureTakenFinished(true, 0L);
        }
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public void onActionStop() throws Throwable {
        boolean zIsShooting = this.mTimerBurst.isShooting();
        if (zIsShooting) {
            this.mTimerBurst.Qb();
        }
        if (this.mMultiCap.d) {
            onBurstPictureTakenFinished(true, 0L);
        }
        if (zIsShooting || (!C0998h.S0(this.mCameraManager.getCapabilities()) && this.mNightManager.c())) {
            doLaterReleaseIfNeed();
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void onActive() {
        Bundle extras;
        Boolean boolValueOf;
        Bundle extras2;
        Bundle extras3;
        super.onActive();
        InterfaceC3306b appStateMgr = getAppStateMgr();
        K k10 = this.mCallback;
        C3305a c3305a = (C3305a) appStateMgr;
        c3305a.getClass();
        C1116f c1116fZb = k10.Zb();
        c3305a.f28151i = C1116f.j(c1116fZb.f10117a);
        c3305a.f28152j = C1116f.n(c1116fZb.f10117a);
        if (c3305a.f28151i) {
            Intent intent = c1116fZb.f10117a;
            String string = null;
            c3305a.f28153k = (intent == null || (extras = intent.getExtras()) == null) ? null : (Uri) extras.getParcelable("output");
            Intent intent2 = c1116fZb.f10117a;
            if (intent2 != null && (extras3 = intent2.getExtras()) != null) {
                string = extras3.getString("crop");
            }
            c3305a.f28154l = string;
            Intent intent3 = c1116fZb.f10117a;
            boolean z4 = false;
            if (intent3 == null) {
                boolValueOf = Boolean.FALSE;
            } else {
                Bundle extras4 = intent3.getExtras();
                boolValueOf = Boolean.valueOf(extras4 != null && extras4.getBoolean("save-image", false));
            }
            c3305a.f28155m = boolValueOf.booleanValue();
            Intent intent4 = c1116fZb.f10117a;
            c3305a.f28156n = intent4 != null && intent4.getBooleanExtra("android.intent.extra.quickCapture", false);
            Intent intent5 = c1116fZb.f10117a;
            if (intent5 != null && (extras2 = intent5.getExtras()) != null) {
                z4 = extras2.getBoolean("log_system_check", false);
            }
            c3305a.f28157o = z4;
        }
        this.mCallback.zh().n(this.mSensorStateListener);
        this.mSupportAnchorFrameAsThumbnail = supportAnchorFrameAsThumbnail();
        onCameraOpened();
        getImageCameraMgr().f28953P = true;
        this.mHandler.removeMessages(50);
        keepScreenOnAwhile();
    }

    @Override // com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public void onAllHalFrameReceived() {
        K k10 = this.mCallback;
        boolean z4 = k10 != null && k10.isActivityPaused();
        if (!this.mModuleStateMgr.isCreated() && z4) {
            Log.e(TAG, "onAllHalFrameReceived : module has been destroy !! " + this, new Object[0]);
            return;
        }
        boolean z7 = this.mTimerBurst.Ug(this.mModuleStateMgr.t()) > 0;
        Log.d(TAG, A.O.b("onAllHalFrameReceived: isMenuTimer > ", z7), new Object[0]);
        if (!((A0) Z.a.a().v(A0.class)).m(this.mModuleIndex) && !C3479w.e(this.mModuleIndex) && !this.mTimerBurst.isShooting() && !z7 && (this.mModuleStateMgr.t() != 160 || !Objects.equals(this.mModuleStateMgr.o(), Global.getContext().getString(R.string.gcb)))) {
            C1439d.f().r();
        }
        if (!this.mShutterReturned && this.mIsHighQualityQuickShotBurstShot) {
            this.mShutterReturned = true;
        }
        Log.d(TAG, "isHQQuickShot: All shutter is received isHdr:" + this.mMutexModePicker.a() + ",mDelayTimeReturned:" + this.mDelayTimeReturned + ",mIsHighQualityQuickShotBurstShot:" + this.mIsHighQualityQuickShotBurstShot, new Object[0]);
        if (this.mDelayTimeReturned && this.mIsHighQualityQuickShotBurstShot) {
            resetStatusToIdle();
        }
    }

    @Override // com.android.camera.module.BaseModule, B3.i
    public void onAsdChanged(@NonNull B3.e eVar) {
        O5.k kVar;
        super.onAsdChanged(eVar);
        if (!(eVar instanceof D3.a) || (kVar = this.mZoomMapController) == null) {
            return;
        }
        kVar.g((D3.a) eVar, ((s4.e) Z.a.g().v(s4.e.class)).b());
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onBackPressed() {
        if (!this.mCameraManager.i0()) {
            return false;
        }
        if (this.mMultiCap.d) {
            this.mCameraAction.onShutterButtonLongClickCancel(false);
            return true;
        }
        if (this.mTimerBurst.R1(this.mLastCaptureTime)) {
            return true;
        }
        return super.onBackPressed();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onBroadcastReceived(Context context, Intent intent) {
        if (intent == null || !this.mModuleStateMgr.w()) {
            return;
        }
        if ("android.media.action.VOICE_COMMAND".equals(intent.getAction())) {
            Log.d(TAG, "on Receive voice control broadcast action intent", new Object[0]);
            String strG = C1116f.g(intent);
            this.mBroadcastIntent = intent;
            if (strG.equals("CAPTURE")) {
                if (isBlockSnap()) {
                    Log.w(TAG, "on voice control: block snap", new Object[0]);
                    this.mBroadcastIntent = null;
                    return;
                }
                Ib.i iVar = new Ib.i();
                iVar.f3746a = "key_action";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.a(new B4.a(this.mModuleIndex));
                iVar.d();
                this.mModuleStateMgr.q(70);
                this.mCameraAction.onShutterButtonClick(this.mModuleStateMgr.t());
                this.mBroadcastIntent = null;
            }
        } else if ("com.android.camera.action.SPEECH_SHUTTER".equals(intent.getAction())) {
            Log.d(TAG, "on Receive speech shutter broadcast action intent", new Object[0]);
            if (isBlockSnap() || isCaptureIntent()) {
                Log.w(TAG, "on Speech shutter: block snap", new Object[0]);
                return;
            }
            Optional<U> map = InterfaceC1108z0.impl().map(new A.J(15));
            Boolean bool = Boolean.FALSE;
            if (((Boolean) map.orElse(bool)).booleanValue()) {
                Log.w(TAG, "on Speech shutter: ingore caz mode changing", new Object[0]);
                return;
            } else {
                if (((Boolean) InterfaceC2898a.impl().map(new H0(9)).orElse(bool)).booleanValue()) {
                    Log.d(TAG, "onBroadcastReceived: OCR content displaying, ignore speech shutter", new Object[0]);
                    return;
                }
                this.mCameraAction.onShutterButtonClick(110);
            }
        }
        super.onBroadcastReceived(context, intent);
    }

    public void onBurstPictureTakenFinished(boolean z4, long j10) throws Throwable {
        this.mMultiCap.e();
        onPictureTakenFinished(z4, j10, 0);
        C3479w c3479w = this.mNightManager;
        if (c3479w.f29078j) {
            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new ob.e(c3479w, 2));
        }
    }

    @Override // com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public void onButtonStatusFocused(C3497a c3497a) {
        this.mHandler.post(new RunnableC0640w(5, this, c3497a));
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onCapabilityChanged(C0996g c0996g) {
        super.onCapabilityChanged(c0996g);
        this.mCameraManager.z0();
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.r().f0(c0996g);
        }
        if (this.mCameraManager.I0() != null) {
            boolean zA = this.mCameraManager.I0().a();
            this.mCameraManager.I0().O0(c0996g);
            if (this.mCameraManager.I0().a() != zA) {
                int focusMode = this.mCameraManager.I0().getFocusMode();
                updateFocusMode();
                int focusMode2 = this.mCameraManager.I0().getFocusMode();
                Log.d(TAG, B2.e(focusMode, focusMode2, "focusAreaSupported diff, focus mode: ", " -> "), new Object[0]);
                if (4 == focusMode || 3 == focusMode) {
                    return;
                }
                if (4 == focusMode2 || 3 == focusMode2) {
                    updatePreferenceInWorkThread(25);
                }
            }
        }
    }

    @Override // com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public void onCaptureCompleted(boolean z4) {
        PublishSubject<Integer> publishSubject;
        A0 a02 = (A0) Z.a.a().v(A0.class);
        if (a02.m(this.mModuleIndex)) {
            Log.d(TAG, "onCaptureCompleted: playCameraSound", new Object[0]);
            if (this.mNeedDelaySoundForCapture) {
                stopCameraSound();
            }
            animateCapture();
            playCameraSound(0);
            this.mHandler.post(new C0(3));
            C1439d.f().r();
        }
        if (isHighQualityQuickShotSupport() && this.mMutexModePicker.a()) {
            Log.d(TAG, "hdr support high quality quick shot, do not unlock AFAE", new Object[0]);
        } else {
            checkMoreFrameCaptureLockAFAE(false);
        }
        C3479w c3479w = this.mNightManager;
        if (c3479w.f29078j) {
            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new ob.e(c3479w, 2));
        }
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR != null && C0998h.p1(this.mCameraManager.getCapabilities()) && this.mAiSceneMgr.f28944c && !abstractC0984aR.s().l1) {
            this.mCameraManager.N().g(true);
            resumePreviewInWorkThread();
        }
        if (a02.m(this.mModuleIndex) && !this.mTimerBurst.isShooting()) {
            this.mHandler.post(new H1.i(2));
            return;
        }
        if (Z.a.i().E()) {
            t0 t0Var = (t0) Z.a.i().v(t0.class);
            if ((t0Var == null || !t0Var.f21966i) && (publishSubject = this.mNightManager.d) != null) {
                publishSubject.onNext(2);
            }
        }
    }

    @Override // com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void onCaptureProgress(W0 w02, CaptureResult captureResult) {
        if (!isDeviceAndModuleAlive()) {
            Log.d(TAG, "onCaptureProgress: departed", new Object[0]);
            return;
        }
        Locale locale = Locale.ENGLISH;
        StringBuilder sbH = A.P.h("onCaptureProgress: quick = ", ", anchorFrame = ", w02.f6855a);
        sbH.append(w02.b);
        sbH.append(", doAnchor = ");
        sbH.append(w02.f6856c);
        sbH.append(", anchorPixel = ");
        sbH.append(w02.d);
        Log.d(TAG, sbH.toString(), new Object[0]);
        onShutter(w02, 1);
    }

    @Override // com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public P9.o onCaptureStart(P9.o oVar, P5.N n5) {
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.r().t1();
        }
        if (!checkCaptureStartDeparted(oVar)) {
            return oVar;
        }
        recordCurrentCameraInfo();
        processQuickViewParam(oVar, n5);
        updateParallelTaskData(oVar, n5);
        G3.f fVar = this.mParalManager;
        if (fVar.e) {
            fVar.a(oVar);
        }
        resetHandGesture();
        LogK.i(TAG, "onCaptureStart: isParallel = " + this.mParalManager.e + ", shotType = " + oVar.f7760c);
        return oVar;
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onDoubleTap(MotionEvent motionEvent) {
        Log.d(TAG, "onDoubleTap", new Object[0]);
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (this.mModuleStateMgr.isPaused() || abstractC0984aR == null || hasCameraException() || !abstractC0984aR.Z() || !abstractC0984aR.X() || this.mCameraManager.D() == 3 || this.mCameraManager.D() == 0 || isInCountDown() || this.mMultiCap.d || !isInTapableRect((int) motionEvent.getX(), (int) motionEvent.getY())) {
            Log.w(TAG, "ignore onDoubleTap", new Object[0]);
            return false;
        }
        if (!this.mModuleStateMgr.K()) {
            Log.w(TAG, "ignore onDoubleTap trackFocus off", new Object[0]);
            return false;
        }
        if (this.mTimerBurst.isShooting()) {
            Log.w(TAG, "ignore onDoubleTap isInTimerBurstShotting", new Object[0]);
            return false;
        }
        onDoubleTapStartTrackFocus(motionEvent);
        return true;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public void onFlashReady() {
        Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC1554q(this, 1));
    }

    @Override // com.android.camera.module.BaseModule, V3.I
    public void onFocusAreaChanged(int i10, int i11) {
        if (this.mCallback == null || !isSupportAFSaliency() || !SaliencyChecker.getInstance().hasInit()) {
            updateFocusAreaForAF(i10, i11);
        } else {
            Log.d(TAG, "onFocusAreaChanged isAFSaliencyCheckSeparation requestReadPixels", new Object[0]);
            this.mCallback.Cf().w(De.c.d, Boolean.TRUE);
        }
    }

    @Override // com.xiaomi.camera.module.PhotoBase, F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // com.xiaomi.camera.module.PhotoBase, F3.r.b
    @JacocoForceIgnore
    public void onFocusSnapCanceled() {
        Log.i(TAG, "onFocusSnapCanceled: ", new Object[0]);
        if (getImageModuleState().f28960z > 0) {
            Log.i(TAG, "onFocusSnapCanceled: reset", new Object[0]);
            this.mCaptureButtonStatus.c(getImageModuleState().f28960z);
            getImageModuleState().f28960z = 0L;
            this.mCaptureButtonStatus = null;
            enableCameraControls(true);
        }
    }

    public void onHandGestureSwitched(boolean z4) {
        if (com.android.camera.data.data.o.C0()) {
            if (z4) {
                getModuleCallback().Fb().b(getHandGestureDecoderFactory(), generateDecoderParams());
                return;
            }
            ba.d dVarFb = getModuleCallback().Fb();
            synchronized (dVarFb) {
                AbstractC1364a abstractC1364a = (AbstractC1364a) dVarFb.f11470a.remove(C1172c.class);
                if (abstractC1364a != null) {
                    abstractC1364a.l();
                }
            }
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onHdrSceneChanged(boolean z4) {
        C3655a c3655a = this.mHdrManager;
        if (c3655a != null) {
            c3655a.onHdrSceneChanged(z4);
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void onInactive() {
        K k10;
        super.onInactive();
        q3.b.j().g(this.mLocationReceivedListener);
        if (((C3305a) getAppStateMgr()).f28151i && (k10 = this.mCallback) != null && k10.L2() != null) {
            Log.d(TAG, "onInactive: dropBitmapTexture", new Object[0]);
            this.mCallback.L2().x(true);
        }
        if (this.mCameraManager.I0() != null) {
            this.mCameraManager.I0().M0();
        }
        C3618d c3618d = this.mFaceAnim;
        if (c3618d != null) {
            e0.q qVarF = Z.a.f();
            qVarF.f();
            qVarF.m("face_beauty_anim_played", true);
            qVarF.b();
            c3618d.unRegisterProtocol();
            if (c3618d.m()) {
                c3618d.f29998a.get().mFaceAnim = null;
            }
        }
        unregisterSensor();
        this.mCallback.zh().h();
        resetScreenOn();
        closeCamera();
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        InterfaceC1064d.impl().ifPresent(new com.android.camera.features.mode.capture.p(5));
        this.mHdrManager.f30234f = false;
        Log.e(TAG, "onInactive: mIsNeedNightHDR is false", new Object[0]);
        O5.k kVar = this.mZoomMapController;
        if (kVar != null) {
            kVar.d();
        }
        G3.f fVar = this.mParalManager;
        Camera2Module camera2Module = fVar.f3013a.get();
        if (camera2Module != null) {
            if (fVar.d) {
                n.e.f7730a.b.post(new RunnableC0648x2(camera2Module, 4));
            }
            synchronized (fVar.f3014c) {
                fVar.b = false;
            }
        }
        if (fVar.f3015f != null) {
            fVar.f3015f = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0054  */
    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    @SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        boolean z4 = false;
        if (!this.mCameraManager.i0()) {
            return false;
        }
        if (i10 == 24 || i10 == 25) {
            boolean z7 = i10 == 24 || i10 == 88;
            if (keyEvent.getDevice() != null && keyEvent.getDevice().isExternal()) {
                z4 = true;
            }
            if (handleVolumeKeyEvent(z7, true, keyEvent, z4)) {
                return true;
            }
        } else {
            if (i10 == 27) {
                if (prepareForKeyCamera(keyEvent)) {
                    performKeyClicked(parseKeyCameraTriggerMode(keyEvent), Global.getContext().getString(R.string.gc9), keyEvent, true);
                }
                return true;
            }
            if (i10 == 66) {
                return true;
            }
            if (i10 != 80) {
                if (i10 == 87 || i10 == 88) {
                }
            } else if (keyEvent.getRepeatCount() == 0 && !ignoreFocusKeyEvent(true)) {
                this.mCameraAction.onShutterButtonFocus(true, 1);
            }
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (!this.mCameraManager.i0()) {
            return false;
        }
        if (i10 == 4) {
            Optional<InterfaceC1072h> optionalImpl = InterfaceC1072h.impl();
            if (optionalImpl.isPresent() && optionalImpl.get().s1()) {
                return true;
            }
        } else if (i10 == 27 && !keyEvent.isTracking()) {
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
            if (!this.mCameraManager.G() || this.mCameraManager.N().f6521a.f6694j0 == 0) {
                return;
            }
            this.mCameraManager.R();
        }
    }

    @Override // com.android.camera.module.BaseModule, V3.I
    public void onMeteringAreaChanged(int i10, int i11) {
        K k10 = this.mCallback;
        if (k10 == null || k10.isActivityPaused() || !this.mModuleStateMgr.w()) {
            return;
        }
        Rect rectT0 = getCameraManager().t0();
        Rect rectD = C0998h.d(this.mCameraManager.getCapabilities());
        k10.zh().i(this.mCameraManager.I0().n0(rectT0, rectD) != null);
        this.mCameraManager.N().e(this.mCameraManager.I0().b0(i10, rectT0, rectD, i11));
        this.mCameraManager.r().q0();
    }

    @Override // com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    @JacocoIgnore(ignore = false, key = "isSupportP2done", type = 2)
    public void onMtkNotifyNextCaptureReady() {
        Log.d(TAG, "onMtkNotifyNextCaptureReady: mDelayTimeReturned = " + this.mDelayTimeReturned, new Object[0]);
        this.mShutterReturned = true;
        if (this.mDelayTimeReturned) {
            resetStatusToIdle();
        }
        this.mIsNeedWaitMtkQuickShotReturned = true;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onOrientationChanged(int i10, int i11, int i12) {
        setOrientation(i10, i11);
    }

    @Override // com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
    }

    @Override // com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public void onPictureTakenFinished(boolean z4, long j10, int i10) throws Throwable {
        long j11;
        LogK.i(TAG, "onPictureTakenFinished: succeed = " + z4);
        long jCurrentTimeMillis = System.currentTimeMillis();
        L3.l.g().p(L3.a.f4702s0);
        L3.l.g().p(L3.m.f4751a);
        if (z4) {
            InterfaceC1064d.impl().ifPresent(new V1.p(13));
            trackGeneralInfo(false, getModuleState().G(), ((C3305a) getAppStateMgr()).f28160r != null, this.mAiSceneMgr.b, Boolean.valueOf(this.mCameraManager.u0()), null, Boolean.valueOf(Z.a.g().f20609l && getModuleIndex() == 163), Long.valueOf(j10), Integer.valueOf(this.mNumberOfFace));
            v9.g gVar = new v9.g();
            gVar.f29235i = j10;
            gVar.f29230a = 1;
            gVar.b = false;
            Location location = ((C3305a) getAppStateMgr()).f28160r;
            gVar.f29231c = this.mAiSceneMgr.b;
            gVar.e = this.mNightManager.f29077i;
            gVar.f29232f = com.android.camera.data.data.o.g0(this.mModuleIndex);
            gVar.d = this.mNightManager.f();
            gVar.f29233g = getModuleState().G();
            gVar.f29234h = getModuleState().J();
            gVar.f29236j = getWatermarkItem();
            gVar.f29237k = getJpegRotation();
            gVar.f29238l = getModuleIndex();
            getCameraManager().x0();
            getCameraManager().h();
            gVar.f29239m = EffectController.q().l();
            trackPictureTaken(gVar);
            j11 = jCurrentTimeMillis;
            long j12 = j11 - getImageModuleState().f28959y;
            String captureType = L3.m.f4751a.toString();
            LinkedHashMap linkedHashMap = D4.i.f1850a;
            kotlin.jvm.internal.l.f(captureType, "captureType");
            D4.i.a(new D4.g(captureType, j12));
            LogP.i(TAG, "mCaptureStartTime(from onShutterButtonClick start to jpegCallback finished) = " + j12 + "ms");
            if (((C3305a) getAppStateMgr()).f28151i) {
                if (((C3305a) getAppStateMgr()).f28156n) {
                    doAttach();
                } else if (this.mModuleStateMgr.w()) {
                    this.mKeepCoverView = true;
                    Log.d(TAG, "onPictureTakenFinished: showPostCaptureAlert", new Object[0]);
                    doLogSystemCheck();
                }
            } else if (!handleCoverViewForNormalCapture()) {
                C3461e c3461e = this.mCameraAction;
                if (c3461e.e && i10 == 0) {
                    c3461e.e = false;
                    this.mCameraManager.I0().P0();
                }
            }
        } else {
            j11 = jCurrentTimeMillis;
            consumeWatermarkCoordinate(j10);
            this.mFixedShot2ShotTime = -1;
        }
        handledSuperNightResult();
        if (shouldResetStatusToIdle(j10, z4)) {
            C3477u c3477u = this.mMultiCap;
            if (c3477u.b() != null && c3477u.b().hasMessages(48)) {
                c3477u.b().removeMessages(48);
            }
            resetStatusToIdle();
        }
        this.mIsNeedWaitMtkQuickShotReturned = false;
        Optional.ofNullable(this.mHandler).ifPresent(new com.android.camera.features.mode.capture.p(4));
        doLaterReleaseIfNeed();
        if (this.mLastCaptureStartTime != j10) {
            this.mLastCaptureStartTime = j10;
            this.mTimerBurst.p2(j11);
        }
        setRemoteCapture(false);
        Z.a.i().f21959z = 0;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ boolean onPictureTakenImageConsumed(Image image, TotalCaptureResult totalCaptureResult) {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3312h
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void onPreviewPixelsRead(byte[] bArr, final int i10, final int i11, De.c cVar, boolean z4) {
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        if (C3593b.f29848i && (cVar == De.c.f1939c || cVar == De.c.d)) {
            super.onPreviewPixelsRead(bArr, i10, i11, cVar, z4);
            return;
        }
        Log.d(TAG, "onPreviewPixelsRead E", new Object[0]);
        if (z4 && !((A0) Z.a.a().v(A0.class)).m(this.mModuleIndex)) {
            boolean z10 = this.mCameraManager.x0() && this.mCameraManager.r() != null && this.mCameraManager.r().W();
            t0 t0Var = (t0) Z.a.i().v(t0.class);
            boolean z11 = t0Var != null && t0Var.e();
            if (!z10 && !z11) {
                if (t0Var != null) {
                    t0Var.f21969l = true;
                }
                animateCapture();
            }
            if (t0Var == null || !t0Var.f21968k) {
                Log.i(TAG, "onPreviewPixelsRead playCameraSound", new Object[0]);
                if (t0Var != null) {
                    t0Var.f21968k = true;
                }
                playCameraSound(0);
            }
        }
        final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
        synchronized (this) {
            try {
                if (checkPreviewPixelsRead(bitmapCreateBitmap)) {
                    Bg.l.u(Schedulers.io(), new Runnable() { // from class: com.android.camera.module.v
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f15693a.lambda$onPreviewPixelsRead$20(bitmapCreateBitmap, i10, i11);
                        }
                    });
                    Log.d(TAG, "onPreviewPixelsRead X", new Object[0]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onShineChanged(int i10) {
        if (i10 == 196) {
            updatePreferenceInWorkThread(2);
            InterfaceC1087o0.impl().ifPresent(new a2.i(9));
            return;
        }
        if (i10 == 212 || i10 == 239) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.r3()) {
                updatePreferenceInWorkThread(13, 34, 42);
                return;
            } else {
                updatePreferenceInWorkThread(13);
                return;
            }
        }
        if (i10 != 246) {
            if (i10 != 247) {
                throw new IllegalArgumentException("unknown configItem changed");
            }
            updatePreferenceInWorkThread(136);
        } else {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.r3()) {
                updatePreferenceInWorkThread(13, 34, 42, 10);
            } else {
                updatePreferenceInWorkThread(13, 10);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.xiaomi.camera.module.PhotoBase
    public void onShutter(@NonNull W0 w02, int i10) {
        super.onShutter(w02, i10);
        updateThumbSettingWhenShutter(w02, i10);
        onShutter(w02);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x019e  */
    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onSingleTapUp(int i10, int i11, boolean z4) {
        Integer num;
        float f10;
        int iD;
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        Log.v(TAG, "onSingleTapUp mPaused: " + this.mModuleStateMgr.isPaused() + ", loc = " + i10 + "x" + i11 + "; mCamera2Device: " + abstractC0984aR + "; isInCountDown: " + isInCountDown() + "; getCameraState: " + this.mCameraManager.D() + "; mMultiSnapStatus: " + this.mMultiCap.d + "; Camera2Module: " + this);
        if (this.mModuleStateMgr.isPaused() || abstractC0984aR == null || hasCameraException() || !abstractC0984aR.Z() || !abstractC0984aR.X() || this.mCameraManager.D() == 3 || this.mCameraManager.D() == 0 || isInCountDown() || this.mMultiCap.d) {
            return;
        }
        if (this.mTimerBurst.isShooting()) {
            Log.w(TAG, "ignore onSingleTapUp isInTimerBurstShotting", new Object[0]);
            return;
        }
        if (this.mCameraManager.i0() && !handleBackStackFromTapDown(i10, i11)) {
            tryRemoveCountDownMessage();
            if (this.mCameraManager.a() || this.mCameraManager.e0()) {
                if (!C3290b.S() || getFocusRect().contains(i10, i11)) {
                    InterfaceC1087o0.impl().ifPresent(new Uc.b(16));
                    Point point = new Point(i10, i11);
                    mapTapCoordinate(point);
                    this.mCameraManager.q0();
                    this.mCameraManager.j(2);
                    handlePreviewTouchEvent(z4, point);
                    C3479w c3479w = this.mNightManager;
                    C0996g capabilities = this.mCameraManager.getCapabilities();
                    CaptureResult captureResultA = abstractC0984aR.A();
                    InterfaceC2586a interfaceC2586a = c3479w.f29072a.get();
                    if (interfaceC2586a != null) {
                        InterfaceC3314j cameraManager = interfaceC2586a.getCameraManager();
                        if (C0998h.i(capabilities) == F3.f.T().F() && (iD = P5.L.d(captureResultA)) != -1) {
                            capabilities = F3.f.T().O(C3231b.c(iD, cameraManager.x0()));
                        }
                        int iV = com.android.camera.data.data.o.v(interfaceC2586a.getModuleIndex(), capabilities);
                        if (C0998h.n1(iV, capabilities)) {
                            int iA = P5.L.a(captureResultA);
                            Float f11 = (Float) d6.K.j(captureResultA, d6.I.L, 47806);
                            if (iA != 0 && f11 != null) {
                                if (iA == 2) {
                                    f10 = 0.0f;
                                } else {
                                    if (iA == 1) {
                                        float fFloatValue = f11.floatValue();
                                        boolean z7 = c3479w.f29074f;
                                        capabilities.getClass();
                                        if ((iV & 15) != 0) {
                                            int i12 = (iV & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                                            int i13 = (16776960 & iV) >> 8;
                                            if (z7) {
                                                i13 -= i12;
                                            }
                                            float f12 = fFloatValue >= ((float) i13) ? (((-16777216) & iV) >> 24) / 4.0f : 1.0f;
                                            c3479w.f29074f = f12 != 1.0f;
                                            f10 = f12;
                                        }
                                    } else {
                                        f10 = 1.0f;
                                    }
                                }
                                Log.d("NightManager", "handleSuperNightEvMapValue: " + iA + ", evMapValue: " + f10, new Object[0]);
                                InterfaceC1087o0.impl().ifPresent(new Y1(f10, 2));
                            } else if (interfaceC2586a.getModuleIndex() == 173 && (num = (Integer) d6.K.j(captureResultA, d6.I.f20733M0, 57005)) != null && num.intValue() == 2) {
                                InterfaceC1087o0.impl().ifPresent(new i1.b(8));
                            }
                        }
                    }
                    K k10 = this.mCallback;
                    if (this.mCameraManager.a() || !this.mCameraManager.e0() || k10 == null) {
                        return;
                    }
                    k10.zh().h();
                }
            }
        }
    }

    @Override // com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    @JacocoIgnore(ignore = false, key = "isSupportSprdShotToShot", type = 2)
    public void onSprdNotifyNextCaptureReady() {
        Log.d(TAG, "onSprdNotifyNextCaptureReady: mDelayTimeReturned = " + this.mDelayTimeReturned, new Object[0]);
        this.mShutterReturned = true;
        if (this.mDelayTimeReturned) {
            resetStatusToIdle();
        }
        this.mIsNeedWaitMtkQuickShotReturned = true;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void onSurfaceTextureReleased() {
        LogK.i(TAG, "onSurfaceTextureReleased: no further preview frame will be available");
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3312h
    public void onSurfaceTextureUpdated(Q0.b bVar) {
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR != null) {
            abstractC0984aR.h0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onThumbnailClicked() {
        if (getNeedWaitSaveFinish()) {
            Log.d(TAG, "onThumbnailClicked: CannotGotoGallery...mWaitSaveFinish", new Object[0]);
            return;
        }
        if (!this.mParalManager.e && !this.mEnableShot2Gallery && !this.mSupportAnchorFrameAsThumbnail) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.y0()) {
                if (Z3.a.b()) {
                    Log.d(TAG, "onThumbnailClicked: DoingAction..", new Object[0]);
                    return;
                }
            }
        } else if (isCannotGotoGallery()) {
            Log.d(TAG, "onThumbnailClicked: CannotGotoGallery...", new Object[0]);
            return;
        }
        gotoGallery(false);
    }

    public void onTiltShiftSwitched(boolean z4) {
        if (com.android.camera.data.data.o.h0()) {
            updatePreferenceInWorkThread(86);
        }
        if (z4) {
            resetEvValue(false);
        }
        InterfaceC1087o0.impl().ifPresent(new A3.K(this, z4, 4));
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onUserInteraction() {
        super.onUserInteraction();
        InterfaceC1087o0.impl().ifPresent(new C1528o(3));
        if (!isDoingAction()) {
            keepScreenOnAwhile();
        } else if (this.mTimerBurst.isShooting()) {
            keepAutoHibernation();
        }
    }

    @Override // com.android.camera.module.BaseModule, F3.r.b
    @JacocoForceIgnore
    public boolean onWaitingFocusFinished() {
        enableCameraControls(true);
        K k10 = this.mCallback;
        if (k10 == null || k10.isActivityPaused()) {
            Log.w(TAG, "onWaitingFocusFinished : Activity already paused, ignore!", new Object[0]);
            return false;
        }
        if (isBlockSnap() || !this.mModuleStateMgr.w()) {
            return false;
        }
        if (this.mCameraManager.k() != 0 && shouldCheckSatFallbackState()) {
            this.mCameraManager.X0(true);
            Log.w(TAG, "capture check: sat fallback", new Object[0]);
            return false;
        }
        this.mCameraManager.X0(false);
        if (startNormalCapture(this.mModuleStateMgr.t())) {
            return true;
        }
        Log.i(TAG, "startNormalCapture failed", new Object[0]);
        return false;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, F3.r.b
    @JacocoForceIgnore
    public boolean onWaitingFocusFinishedFailed() {
        Log.i(TAG, "onWaitingFocusFinishedFailed: ", new Object[0]);
        if (getImageModuleState().f28960z > 0) {
            Log.i(TAG, "onWaitingFocusFinishedFailed: reset", new Object[0]);
            this.mCaptureButtonStatus.d(getImageModuleState().f28960z);
            getImageModuleState().f28960z = 0L;
            this.mCaptureButtonStatus = null;
        }
        enableCameraControls(true);
        return true;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onWindowFocusChanged(boolean z4) {
        super.onWindowFocusChanged(z4);
        Log.d(TAG, A.O.b("onWindowFocusChanged: ", z4), new Object[0]);
        if (z4 && this.mTimerBurst.isShooting()) {
            keepAutoHibernation();
        }
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void openForShotWithWinFocus() {
        boolean z4;
        super.openForShotWithWinFocus();
        G3.f fVar = this.mParalManager;
        if (fVar.e) {
            synchronized (fVar.f3014c) {
                z4 = fVar.b;
            }
        } else {
            z4 = true;
        }
        if (z4) {
            checkIntentAndCapture();
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void performKeyClicked(int i10, String str, KeyEvent keyEvent, boolean z4) {
        boolean z7;
        if (i10 == 20) {
            if (keyEvent.getAction() == 0) {
                if (((Boolean) InterfaceC1064d.impl().map(new e0.o(2)).orElse(Boolean.FALSE)).booleanValue()) {
                    this.mVolumeKeyDownWhenSnapButtonDowned = true;
                }
                z7 = this.mVolumeKeyDownWhenSnapButtonDowned;
            } else {
                Log.d(TAG, "volume key event: " + keyEvent.getAction() + ", is it down when snap button downed: " + this.mVolumeKeyDownWhenSnapButtonDowned, new Object[0]);
                if (this.mVolumeKeyDownWhenSnapButtonDowned) {
                    this.mVolumeKeyDownWhenSnapButtonDowned = false;
                    z7 = true;
                } else {
                    z7 = false;
                }
            }
            if (z7) {
                Log.d(TAG, "Ignore volume key events when snap button downed: " + this.mVolumeKeyDownWhenSnapButtonDowned, new Object[0]);
                return;
            }
        }
        if (ignoreCameraKeyEvent() && !getModuleState().A()) {
            Log.d(TAG, "Ignore camera events", new Object[0]);
            return;
        }
        InterfaceC1064d.impl().ifPresent(new r(z4, 0));
        Log.d(TAG, "performKeyClicked: " + i10 + " | function " + str + " | pressed " + z4 + " | repeatCount " + keyEvent.getRepeatCount(), new Object[0]);
        if (!isDoingAction() && i10 == 20) {
            D0.impl().ifPresent(new Qc.c(22));
        }
        if (z4) {
            if (((Boolean) V3.J.impl().map(new A3.A1(1, keyEvent)).orElse(Boolean.FALSE)).booleanValue()) {
                performMiHandlePressed(i10, keyEvent);
                return;
            }
            if (i10 == 170 && keyEvent.getRepeatCount() == 0) {
                this.mCameraAction.onShutterButtonFocus(true, 5);
            }
            if (keyEvent.getRepeatCount() > 3) {
                doKeyShutterLongPress(i10, keyEvent, isNeedBurst(i10, keyEvent));
                return;
            }
            return;
        }
        if (getModuleState().A()) {
            this.mCameraAction.onShutterButtonFocus(false, 0);
            if (getModuleState().A()) {
                getModuleState().j(false);
                this.mCameraAction.onShutterButtonLongClickCancel(false);
                return;
            }
            return;
        }
        this.mCameraAction.onShutterButtonFocus(true, 1);
        if (!str.equals(Global.getContext().getString(R.string.gcb))) {
            if (((Boolean) V3.J.impl().map(new C1546i(1, keyEvent)).orElse(Boolean.FALSE)).booleanValue()) {
                return;
            }
            doKeyShutterSnap(i10, keyEvent);
        } else {
            if (((A0) Z.a.a().v(A0.class)).m(this.mModuleIndex) && !isBlockSnap()) {
                O0.impl().ifPresent(new Qc.c(23));
            }
            V3.U.impl().ifPresent(new V1.v(20));
            this.mTimerBurst.xd(2, 160);
        }
    }

    @Override // com.xiaomi.camera.module.PhotoBase
    public void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
        if (keyEvent == null && ignoreCameraKeyEvent()) {
            return;
        }
        if (z4) {
            doKeyShutterLongPress(i10, keyEvent, z7);
            return;
        }
        this.mCameraAction.onShutterButtonFocus(false, 0);
        if (getModuleState().A()) {
            getModuleState().j(false);
            this.mCameraAction.onShutterButtonLongClickCancel(false);
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public void playCameraSound(int i10) {
        V3.a1.impl().ifPresent(new C0745z(this, 14));
        super.playCameraSound(i10);
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void playSoundOrReadPixel(boolean z4, boolean z7) {
        Log.d(TAG, A.M.f("onShutter: anchor playSound ", " readPixel ", z4, z7), new Object[0]);
        De.c cVar = De.c.f1938a;
        if (!z4) {
            if (z7) {
                this.mCallback.Cf().w(cVar, Boolean.FALSE);
                return;
            }
            return;
        }
        if (!z7 && !((A0) Z.a.a().v(A0.class)).m(this.mModuleIndex)) {
            playCameraSound(0);
            animateCapture();
        }
        if (z7) {
            this.mCallback.Cf().w(cVar, Boolean.TRUE);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void prepareNormalCapture() {
        prepareNormalCapture(null, null);
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void registerProtocol() {
        super.registerProtocol();
        this.mCameraAction.registerProtocol();
        this.mTimerBurst.registerProtocol();
        S3.g gVar = g.a.f8386a;
        gVar.a(R0.class, this);
        gVar.a(V3.I.class, this);
        gVar.a(InterfaceC1073h0.class, this);
        this.mTopConfigImpl.registerProtocol();
        getModuleCallback().H4().d(V3.B.class, InterfaceC1098u0.class, F0.class, O0.class, InterfaceC1060b.class);
    }

    public boolean requireRaw(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        return (c3593b.B1() && supportMTKMFNRAlgo() && (c3593b.F1() || c3593b.L())) || supportMTKHDRReprocess() || com.android.camera.data.data.m.d() || (i10 & 40) != 0 || 16 == i10 || 64 == i10;
    }

    @Override // com.android.camera.module.BaseModule
    public void resetScreenOn() {
        this.mHandler.removeMessages(17);
        this.mHandler.removeMessages(3);
        this.mHandler.removeMessages(111);
    }

    public void resetStatusToIdle() {
        boolean zContainsKey;
        setNeedBlockQuickShot(false);
        this.mFixedShot2ShotTime = -1;
        this.mDelayTimeMessageSent = false;
        this.mShutterReturned = false;
        this.mCameraManager.j(1);
        enableCameraControls(true);
        L3.l lVarG = L3.l.g();
        synchronized (lVarG.e) {
            zContainsKey = lVarG.f4737c.containsKey("shot_2_shot");
        }
        if (zContainsKey) {
            long jC = L3.l.g().c("shot_2_shot");
            getImageModuleState().f28957B = jC;
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_camera_performance";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c(Long.valueOf(jC), "attr_cost_time");
            iVar.b(new Jb.c());
            iVar.d();
        }
        LogK.d(TAG, "reset Status to Idle, caller(time-consuming):" + DumpTrace.getCallers(4));
    }

    public void restartPreview() {
        if (getCameraManager().r().Z()) {
            resumePreview();
        } else {
            Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new RunnableC0616r0(this, 20));
        }
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void sendOpenFailMessage() {
        this.mHandler.sendEmptyMessage(10);
    }

    public void sensorChanged(SensorEvent sensorEvent) {
    }

    public void setAsdScenes(i.a[] aVarArr) {
        ((C3581a) this.mFlashAsdManager).f29824c = aVarArr;
    }

    @JacocoIgnore(ignore = false, key = "isSupportFaceAEStrategy", type = 2)
    public void setFaceAEStrategy() {
        if (this.mCameraManager.x0()) {
            return;
        }
        int i10 = Integer.parseInt(Z.a.a().l("pref_metering_weight", Global.getApplication().getResources().getStringArray(O9.a.pref_camera_metering_weight_entry_values)[0]));
        P5.G gN = this.mCameraManager.N();
        gN.getClass();
        Log.v("CameraConfigManager", "setFaceAEStrategy(): " + i10);
        gN.f6521a.f6687h3 = i10;
        gN.c().ifPresent(new C1031y(gN, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setFrameAvailable(boolean z4) {
        super.setFrameAvailable(z4);
        if (z4 && C0624s3.c()) {
            C0624s3.a().d(1, 0, 2, 3, 4, 5, 7, 9, 10, 11, 6);
        }
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (!z4) {
            Log.e(TAG, "setFrameAvailable: invalid", new Object[0]);
            return;
        }
        G3.f fVar = this.mParalManager;
        boolean z7 = fVar.e;
        fVar.d = z7;
        n.a aVar = n.e.f7730a.b;
        if (z7) {
            boolean z10 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.y0() || aVar == null) {
                checkIntentAndCapture();
            } else {
                aVar.post(new RunnableC0567h0(this, 21));
            }
        }
        if (abstractC0984aR == null) {
            Log.w(TAG, "camera2Device is null", new Object[0]);
        } else {
            abstractC0984aR.m0();
        }
    }

    @JacocoIgnore(ignore = false, key = "supportHHTAlgo", type = 0)
    public void setHHTDisabled(boolean z4) {
        this.mHHTDisabled = z4;
    }

    public void setOrientation(int i10, int i11) {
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

    public void setOrientationParameter() {
        if (isDeparted() || ((C3305a) this.mAppStateMgr).f28147c == -1) {
            return;
        }
        if (this.mCameraManager.i0() && this.mCameraManager.D() == 1) {
            updatePreferenceInWorkThread(35);
        } else {
            Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new W2(new WeakReference(this), 16));
        }
    }

    public void setRemoteCapture(boolean z4) {
        if (this.isRemoteCapture != z4) {
            this.isRemoteCapture = z4;
            if (z4) {
                InterfaceC2898a.impl().ifPresent(new V1.x(18));
            } else {
                V3.a1.impl().ifPresent(new a2.i(10));
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isMTKPlatform", type = 1)
    public void setSpecShotMode(Integer num) {
        this.mSpecShotMode = num;
    }

    @Override // com.android.camera.module.BaseModule
    public void setupCameraConfigForSessionIfNeed(InterfaceC3314j interfaceC3314j) {
        super.setupCameraConfigForSessionIfNeed(interfaceC3314j);
        P5.H h10 = interfaceC3314j.N().f6521a;
        h10.f6759w3 = com.android.camera.data.data.h.n();
        h10.f6763x3 = com.android.camera.data.data.h.J(getModuleIndex());
    }

    public void setupCameraDeviceForPreview(AbstractC0984a abstractC0984a) {
        abstractC0984a.D0(getImageCameraMgr().f28952O);
        abstractC0984a.f6962p = new WeakReference<>(getImageCameraMgr());
        abstractC0984a.J0(this);
        abstractC0984a.P0(this.mScreenLightCb);
        boolean z4 = C3593b.f29847h;
        AbstractC0984a.k kVar = C3593b.C0436b.f29857a.e.k2() ? this.mScreenHaloBrightnessCb : null;
        synchronized (abstractC0984a.d) {
            abstractC0984a.f6955i = new WeakReference<>(kVar);
        }
        LogK.i(TAG, "startPreview: set PictureSize with " + this.mCameraManager.o0());
        abstractC0984a.O0(this.mCameraManager.o0());
        if (!C3593b.P()) {
            abstractC0984a.M0(this.mLoadStreamSizeBase.f28981D);
            Log.d(TAG, "startPreview: set PictureFormat to ".concat(C2796a.c(this.mLoadStreamSizeBase.f28981D) ? "HEIC" : "JPEG"), new Object[0]);
            return;
        }
        int i10 = C0998h.a2(this.mCameraManager.getCapabilities()) ? 256 : 35;
        abstractC0984a.M0(i10);
        Log.d(TAG, "startPreview: set PictureFormat to " + i10, new Object[0]);
    }

    @Override // com.android.camera.module.BaseModule
    public boolean shouldCheckSatFallbackState() {
        if (isIn3OrMoreSatMode()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.E5()) {
                return true;
            }
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportedQcfa", type = 2)
    public boolean shouldDoQCFA(CaptureResult captureResult) {
        C0996g capabilities;
        int iIntValue;
        if (!C3464h.a(this.mCameraManager.getCapabilities(), this.mParalManager.e, this.mCameraManager.V()) || Z.a.f().K()) {
            return false;
        }
        if (com.android.camera.data.data.m.d() && (capabilities = this.mCameraManager.getCapabilities()) != null && capabilities.w0()) {
            this.mParalManager.getClass();
            int iD = G3.f.d();
            int iG0 = C0998h.g0(this.mCameraManager.getCapabilities());
            C0996g capabilities2 = this.mCameraManager.getCapabilities();
            if (capabilities2 != null) {
                if (capabilities2.f7376r5 == null) {
                    capabilities2.f7376r5 = 0;
                    if (capabilities2.w0()) {
                        ArrayList<e6.y> arrayListA = e6.y.a((int[]) d6.K.g(capabilities2.d, C2215h.f20955P3, d6.K.f20871a));
                        if (!arrayListA.isEmpty()) {
                            Log.d("CameraCapabilities", " good luck app initUltraPixelCaptureDurations: " + Arrays.toString(arrayListA.toArray()), new Object[0]);
                            for (e6.y yVar : arrayListA) {
                                if ((C2801f.a() && yVar.f21651a == 1) || (!C2801f.a() && yVar.f21651a == 0)) {
                                    capabilities2.f7376r5 = Integer.valueOf(yVar.e);
                                    break;
                                }
                            }
                        }
                    }
                }
                iIntValue = capabilities2.f7376r5.intValue();
            } else {
                iIntValue = 0;
            }
            if (iD > iG0 + iIntValue) {
                return false;
            }
        }
        C0996g capabilities3 = this.mCameraManager.getCapabilities();
        if (capabilities3 != null && capabilities3.B0(d6.I.f20841s0.b())) {
            return P5.M.l(captureResult);
        }
        Integer num = (Integer) captureResult.get(CaptureResult.SENSOR_SENSITIVITY);
        Log.d(TAG, A.W.e("shouldDoQCFA: iso = ", num), new Object[0]);
        return num != null && num.intValue() <= 200;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean shouldReleaseLater() {
        if (C3593b.P()) {
            return false;
        }
        this.mTimerBurst.F7();
        boolean z4 = this.mCameraManager.D() == 3 || (this.mCameraManager.r() != null && this.mCameraManager.r().N(true));
        boolean zM = ((A0) Z.a.a().v(A0.class)).m(this.mModuleIndex);
        if (this.mInStartingFocusRecording || (this.mTimerBurst.isShooting() && !zM)) {
            return true;
        }
        if (((C3305a) getAppStateMgr()).f28151i) {
            return false;
        }
        if (!z4 && (!this.mEnableShot2Gallery || !this.mHandler.hasMessages(50))) {
            return false;
        }
        C3477u c3477u = this.mMultiCap;
        return ((c3477u.b() != null && (c3477u.b().hasMessages(48) || c3477u.b().hasMessages(49))) || this.mCameraManager.I0() == null || this.mCameraManager.I0().G0() || zM) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0645  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean startNormalCapture(int i10) {
        a1 a1VarA;
        int i11;
        int iD;
        int i12;
        C1497p c1497p;
        boolean z4;
        byte b4;
        byte b10;
        int i13;
        int i14 = 19;
        LogK.i(TAG, "startNormalCapture mode -> " + i10);
        this.mCallback.U7();
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.e.H3() || C2801f.f23014a >= 6) {
            if (l4.C.q()) {
                if (this.mTimerBurst.isShooting() || Z.a.i().f21957x) {
                    if (this.mTimerBurst.C1()) {
                        getActivityOpt().ifPresent(new V1.x(i14));
                    }
                    this.mTimerBurst.Qb();
                }
                LogK.i(TAG, "Not enough space or storage not ready. remaining=" + l4.C.h());
                return false;
            }
        } else if (!getImageCameraMgr().f28953P) {
            int i15 = Xb.w.f10138a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (Xb.w.f10139c == null) {
                Xb.w.f10139c = (ActivityManager) Global.getContext().getSystemService(IDMServer.PERSIST_TYPE_ACTIVITY);
            }
            ActivityManager activityManager = Xb.w.f10139c;
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = Xb.w.d;
                activityManager.getMemoryInfo(memoryInfo);
                i13 = (int) (memoryInfo.availMem >> 10);
            } else {
                i13 = 0;
            }
            int iE = Wb.f.e("camera.debug.low_memory_threshold_mb", Xb.w.f10138a) << 10;
            Locale locale = Locale.ENGLISH;
            LogC.v("MemoryUtil", A.X.g(i13, iE, "isLowMemory: available = ", "Kb, threshold = ", "Kb"), new Object[0]);
            LogC.v("MemoryUtil", C0594m2.d(jCurrentTimeMillis, new StringBuilder("isLowMemory: cost=")), new Object[0]);
            if (i13 < iE) {
                LogK.i(TAG, "startNormalCapture: skip capture due to low memory");
                return false;
            }
        }
        if (((C3305a) getAppStateMgr()).f28151i && this.mCallback.L2() != null) {
            this.mCallback.L2().x(false);
        }
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR == null) {
            Log.e(TAG, "startNormalCapture exception: cameraDevice is null!", new Object[0]);
            return false;
        }
        if (abstractC0984aR.Q()) {
            Log.e(TAG, "startNormalCapture: cameraDevice disconnected!", new Object[0]);
            return false;
        }
        a1.a aVar = new a1.a();
        aVar.f7019f = abstractC0984aR.E();
        aVar.f7025l = com.android.camera.data.data.j.L();
        CaptureResult captureResultA = abstractC0984aR.A();
        prepareNormalCapture(captureResultA, aVar);
        this.mHandler.sendEmptyMessageDelayed(50, calculateTimeout());
        this.mCameraManager.N().f6521a.g2 = this.mQuickShotAnimateEnable;
        if (abstractC0984aR.s().f6593K0.a() && C0998h.p1(this.mCameraManager.getCapabilities()) && this.mAiSceneMgr.f28944c && this.mCameraManager.N().f6521a.l1) {
            this.mCameraManager.N().g(false);
            resumePreviewInWorkThread();
        }
        if (this.mIsHighQualityQuickShotEnabled && !this.mDelayTimeMessageSent) {
            sendDelayTimeMessage();
        }
        Log.d(TAG, "startNormalCapture ButtonStatus: " + this.mCaptureButtonStatus, new Object[0]);
        int iUg = this.mTimerBurst.Ug(i10);
        boolean z10 = iUg > 0 || i10 == 40 || i10 == 20 || i10 == 100 || i10 == 120;
        Log.i(TAG, B2.e(iUg, i10, "countdown ", ", mode "), new Object[0]);
        boolean z11 = ((C3305a) getAppStateMgr()).f28151i;
        int i16 = this.mOperatingMode;
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        boolean zIsZslPreferred = isZslPreferred();
        if (!c3593b.o1() || z11 || getModuleIndex() == 186 || getModuleIndex() == 182 || captureResultA == null) {
            a1VarA = null;
        } else {
            P5.H hS = interfaceC3314j.r().s();
            a1VarA = new a1(aVar);
            a1VarA.f6993h = 2;
            boolean zW = interfaceC3314j.r().W();
            Log.i("SnapParamCreater", A.O.b("createSnapParam: needFlash: ", zW), new Object[0]);
            a1VarA.b = zW;
            Log.i("SnapParamCreater", "createSnapParam: FusionType: " + a1VarA.f6992g.f7019f, new Object[0]);
            a1VarA.f6992g.e = ((P5.Z) interfaceC3314j.r()).n2(captureResultA);
            Log.i("SnapParamCreater", "createSnapParam: FakeSatEnabled: " + a1VarA.f6992g.e, new Object[0]);
            a1VarA.f6992g.f7021h = ((P5.Z) interfaceC3314j.r()).f6871F.f6521a.f6729q1;
            Log.i("SnapParamCreater", "createSnapParam: QcfaEnabled: " + a1VarA.f6992g.f7021h, new Object[0]);
            int i17 = hS.f6637V2;
            a1VarA.e = i17;
            Log.i("SnapParamCreater", C0644w3.i("createSnapParam: rawCallbackType: ", i17), new Object[0]);
            a1VarA.d = i16;
            Log.i("SnapParamCreater", C0644w3.i("createSnapParam: opMode: ", i16), new Object[0]);
            a1.a aVar2 = a1VarA.f6992g;
            List<String> list = P5.M.f6804a;
            Integer num = (Integer) d6.K.j(captureResultA, d6.I.f20784c2, 47806);
            aVar2.f7015W = num == null ? 0 : num.intValue();
            int i18 = hS.f6635V0;
            Log.i("SnapParamCreater", C0644w3.i("shotType is ", i18), new Object[0]);
            int i19 = (i18 == 5 || i18 == 6 || i18 == 7) ? 1 : (i18 == 8 || i18 == 11 || i18 == 13) ? 2 : i18 != 15 ? i18 != 19 ? 0 : 3 : 4;
            Log.i("SnapParamCreater", C0644w3.i("captureType is ", i19), new Object[0]);
            a1VarA.f6991f = i19;
            C0491 c0491 = c3593b.e;
            if (i19 == 1) {
                boolean z12 = hS.f6622R2;
                if (z12 && (hS.f6593K0.a() || ((P5.Z) interfaceC3314j.r()).l2())) {
                    z12 = false;
                }
                Log.i("SnapParamCreater", A.O.b("getSingleAlgoType: doRemosaic: ", z12), new Object[0]);
                a1.a aVar3 = a1VarA.f6992g;
                aVar3.f7022i = z12;
                aVar3.f7018c = 1;
                aVar3.d = 1;
                int i20 = hS.f6596L0 ? 8 : (interfaceC3314j.r().s().f6729q1 && z12) ? 6 : 0;
                if (z12 && com.android.camera.data.data.m.d()) {
                    int i21 = hS.f6626S2;
                    if (i21 == 0) {
                        i20 = 24;
                    }
                    a1VarA.f6992g.f7023j = i21;
                }
                i11 = i20;
            } else if (i19 == 2) {
                int i22 = 15;
                boolean z13 = hS.f6616Q0;
                if (Z.a.f().K() && 16 == a1VarA.e) {
                    Log.i("SnapParamCreater", "fillSnapParamForCup", new Object[0]);
                    c0491.getClass();
                    a1.a aVar4 = a1VarA.f6992g;
                    aVar4.f7018c = 1;
                    aVar4.d = 1;
                    aVar4.f7030q = new int[]{0};
                    iD = 17;
                } else if (32778 == a1VarA.d || 8 == (i12 = a1VarA.e) || 32 == i12 || 16 == i12 || a1VarA.b().f7009Q) {
                    int i23 = a1VarA.e;
                    if (8 == i23) {
                        i22 = 12;
                    } else if (32 != i23) {
                        i22 = 10;
                    }
                    t0 t0Var = (t0) Z.a.i().v(t0.class);
                    if (t0Var != null) {
                        a1VarA.f6992g.f7004K = t0Var.d;
                    } else {
                        a1VarA.f6992g.f7004K = P5.c1.e(a1VarA, captureResultA);
                    }
                    Log.d("SnapParamCreater", "fillSnapParamForSN: " + a1VarA.f6992g.f7004K.toString(), new Object[0]);
                    a1.a aVar5 = a1VarA.f6992g;
                    int i24 = aVar5.f7004K.f21646a;
                    aVar5.f7018c = i24;
                    aVar5.d = i24;
                    aVar5.L = (int[]) d6.K.j(captureResultA, d6.I.f20789e1, 47806);
                    Log.d("SnapParamCreater", V1.A.g(new StringBuilder("fillSnapParamForSN, mSuperNightAepLineValue: "), a1VarA.f6992g.L), new Object[0]);
                    iD = i22;
                } else {
                    a1.a aVar6 = a1VarA.f6992g;
                    if (aVar6.f7017a) {
                        iD = aVar6.b;
                        if (iD == -1) {
                            iD = P5.c1.d(interfaceC3314j, aVar6, captureResultA, hS);
                        }
                    } else if (z13) {
                        C0996g c0996gP = interfaceC3314j.r().p();
                        a1.a aVar7 = a1VarA.f6992g;
                        if (c0996gP == null) {
                            z4 = false;
                            aVar7.f7020g = z4;
                            P5.c1.b(a1VarA.f6992g);
                            iD = 3;
                        } else {
                            if (c0996gP.f7236Y3 == null) {
                                d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20931K2;
                                if (c0996gP.B0(j10.b())) {
                                    Integer num2 = (Integer) d6.K.g(c0996gP.d, j10, d6.K.f20871a);
                                    c0996gP.f7236Y3 = Boolean.valueOf((num2 == null || (num2.intValue() & 2) == 0) ? false : true);
                                } else {
                                    Log.d("CameraCapabilities", "isFusionSRZSLSupported : IS_FUSIONSR_ZSL_SUPPORT not defined", new Object[0]);
                                    c0996gP.f7236Y3 = Boolean.FALSE;
                                }
                            }
                            if (c0996gP.f7236Y3.booleanValue()) {
                                z4 = true;
                            }
                            aVar7.f7020g = z4;
                            P5.c1.b(a1VarA.f6992g);
                            iD = 3;
                        }
                    } else {
                        Integer num3 = (Integer) captureResultA.get(CaptureResult.SENSOR_SENSITIVITY);
                        boolean z14 = hS.f6655a1;
                        a1VarA.f6992g.f7039z = num3 == null ? 0 : num3.intValue();
                        Log.d("SnapParamCreater", "getBurstAlgoType: iso = " + a1VarA.f6992g.f7039z + " isHwMFNREnabled = " + z14, new Object[0]);
                        if (c0491.j6()) {
                            a1VarA.f6992g.f7024k = true;
                        } else {
                            a1.a aVar8 = a1VarA.f6992g;
                            aVar8.f7024k = aVar8.f7039z >= 800;
                        }
                        if (!a1VarA.f6992g.f7024k || (L.f15593a == 188 && z14)) {
                            iD = 0;
                            if (iD == 0) {
                                a1.a aVar9 = a1VarA.f6992g;
                                aVar9.f7018c = 1;
                                aVar9.d = 1;
                            }
                        } else {
                            if (c0491.j6()) {
                                int i25 = a1VarA.f6992g.f7039z;
                                b.C0201b c0201bA = b.c.f12763a.a();
                                boolean z15 = hS.f6681g1;
                                if (c0201bA == null || z15 || i25 >= c0491.n6()) {
                                    if (c0201bA == null || z15 || (c1497p = hS.f6579G1) == null || c1497p.f() || c0201bA.i()) {
                                        int iC = P5.L.c(interfaceC3314j.r().p(), captureResultA);
                                        if (iC > 0) {
                                            a1.a aVar10 = a1VarA.f6992g;
                                            aVar10.f7018c = iC;
                                            aVar10.d = iC;
                                            Log.i("SnapParamCreater", K2.j.g(iC, "getHHTFrameNumber hht(", " -> 1)"), new Object[0]);
                                        } else {
                                            a1.a aVar11 = a1VarA.f6992g;
                                            aVar11.f7018c = 5;
                                            aVar11.d = 5;
                                            Log.i("SnapParamCreater", "default hht(5 -> 1)", new Object[0]);
                                        }
                                    } else {
                                        a1.a aVar12 = a1VarA.f6992g;
                                        aVar12.f7018c = 3;
                                        aVar12.d = 3;
                                        Log.i("SnapParamCreater", "switch to quick shot hht(3 -> 1)", new Object[0]);
                                    }
                                    iD = 7;
                                } else {
                                    int iD2 = c0201bA.d();
                                    c0491.getClass();
                                    if (iD2 >= 1) {
                                        a1.a aVar13 = a1VarA.f6992g;
                                        aVar13.f7018c = 1;
                                        aVar13.d = 1;
                                        Log.i("SnapParamCreater", "switch to quick shot hht(1 -> 1)", new Object[0]);
                                    }
                                    iD = 7;
                                }
                            } else if (!c0491.Q1() && Z.a.f().K()) {
                                a1.a aVar14 = a1VarA.f6992g;
                                aVar14.f7018c = 5;
                                aVar14.d = 5;
                                iD = 2;
                            }
                            if (iD == 0) {
                            }
                        }
                    }
                }
                Locale locale2 = Locale.ENGLISH;
                a1.a aVar15 = a1VarA.f6992g;
                int i26 = aVar15.f7018c;
                boolean z16 = aVar15.f7024k;
                StringBuilder sbB = C0589l2.b(iD, i26, "prepare: algo=", " captureNum=", " doMFNR=");
                sbB.append(z16);
                sbB.append(" doSR=");
                sbB.append(z13);
                Log.d("SnapParamCreater", sbB.toString(), new Object[0]);
                i11 = iD;
            } else if (i19 == 3) {
                a1VarA.f6992g.f7033t = P5.M.o(captureResultA);
                Log.i("SnapParamCreater", "getRawHDRAlgoType: isZslHDR: " + a1VarA.f6992g.f7033t, new Object[0]);
                byte[] bArr = (byte[]) d6.K.j(captureResultA, d6.I.f20785d0, 47806);
                if (bArr != null) {
                    b10 = 1;
                    if (bArr.length >= 1) {
                        b4 = 0;
                        if (bArr[0] == 0) {
                        }
                        e6.h hVar = new e6.h(bArr, P5.c1.c());
                        int i27 = hVar.b;
                        int[] iArr = hVar.f21619c;
                        a1.a aVar16 = a1VarA.f6992g;
                        aVar16.f7018c = i27;
                        aVar16.d = i27;
                        aVar16.f7030q = iArr;
                        aVar16.f7031r = P5.M.f(captureResultA);
                        a1VarA.f6992g.f7032s = P5.M.e(captureResultA);
                        StringBuilder sb2 = new StringBuilder("getRawHDRAlgoType: scene = ");
                        sb2.append(a1VarA.f6992g.f7031r);
                        sb2.append(",adrc = ");
                        sb2.append(a1VarA.f6992g.f7032s);
                        sb2.append(",EvValue = ");
                        int[] iArr2 = a1VarA.f6992g.f7030q;
                        sb2.append(iArr2 != null ? Arrays.toString(iArr2) : null);
                        Log.i("SnapParamCreater", sb2.toString(), new Object[0]);
                        if (C0998h.N2(interfaceC3314j.r().p())) {
                            a1VarA.f6992g.f6994A = P5.L.e(interfaceC3314j.r().p(), captureResultA);
                        }
                        i11 = 21;
                    } else {
                        b4 = 0;
                    }
                } else {
                    b4 = 0;
                    b10 = 1;
                }
                bArr = new byte[28];
                bArr[b4] = 6;
                bArr[b10] = b4;
                bArr[2] = b4;
                bArr[3] = b4;
                bArr[4] = b10;
                bArr[5] = b4;
                bArr[6] = b4;
                bArr[7] = b4;
                bArr[8] = -12;
                bArr[9] = -1;
                bArr[10] = -1;
                bArr[11] = -1;
                bArr[12] = -24;
                bArr[13] = -1;
                bArr[14] = -1;
                bArr[15] = -1;
                bArr[16] = 1;
                bArr[17] = 0;
                bArr[18] = 0;
                bArr[19] = 0;
                bArr[20] = 1;
                bArr[21] = 0;
                bArr[22] = 0;
                bArr[23] = 0;
                bArr[24] = 1;
                bArr[25] = 0;
                bArr[26] = 0;
                bArr[27] = 0;
                e6.h hVar2 = new e6.h(bArr, P5.c1.c());
                int i272 = hVar2.b;
                int[] iArr3 = hVar2.f21619c;
                a1.a aVar162 = a1VarA.f6992g;
                aVar162.f7018c = i272;
                aVar162.d = i272;
                aVar162.f7030q = iArr3;
                aVar162.f7031r = P5.M.f(captureResultA);
                a1VarA.f6992g.f7032s = P5.M.e(captureResultA);
                StringBuilder sb22 = new StringBuilder("getRawHDRAlgoType: scene = ");
                sb22.append(a1VarA.f6992g.f7031r);
                sb22.append(",adrc = ");
                sb22.append(a1VarA.f6992g.f7032s);
                sb22.append(",EvValue = ");
                int[] iArr22 = a1VarA.f6992g.f7030q;
                sb22.append(iArr22 != null ? Arrays.toString(iArr22) : null);
                Log.i("SnapParamCreater", sb22.toString(), new Object[0]);
                if (C0998h.N2(interfaceC3314j.r().p())) {
                }
                i11 = 21;
            } else if (i19 != 4) {
                i11 = 0;
            } else {
                t0 t0Var2 = (t0) Z.a.i().v(t0.class);
                if (t0Var2 != null) {
                    a1VarA.f6992g.f7004K = t0Var2.d;
                } else {
                    a1VarA.f6992g.f7004K = P5.c1.e(a1VarA, captureResultA);
                }
                Log.d("SnapParamCreater", "getRawBokehAlgoType: evValue = " + a1VarA.f6992g.f7004K.toString(), new Object[0]);
                a1.a aVar17 = a1VarA.f6992g;
                int i28 = aVar17.f7004K.f21646a;
                aVar17.f7018c = i28;
                aVar17.d = i28;
                i11 = 19;
            }
            Log.i("SnapParamCreater", C0644w3.i("createSnapParam: algoType: ", i11), new Object[0]);
            a1VarA.f6989a = i11;
            if (z10) {
                Log.i("SnapParamCreater", A.O.b("createSnapParam: forbidden zsl ", z10), new Object[0]);
                a1VarA.f6990c = false;
            } else {
                if (a1VarA.b) {
                    zIsZslPreferred = false;
                } else {
                    Log.i("SnapParamCreater", A.O.b("isZslCapture: preferredZsl is ", zIsZslPreferred), new Object[0]);
                    int i29 = a1VarA.f6991f;
                    if (i29 != 1) {
                        if (i29 == 3) {
                            Log.i("SnapParamCreater", A.O.b("raw hdr zsl ", zIsZslPreferred), new Object[0]);
                        } else if (i29 == 4) {
                            Log.i("SnapParamCreater", A.O.b("raw bokeh zsl ", zIsZslPreferred), new Object[0]);
                        } else if (L.f15593a == 188) {
                            zIsZslPreferred = i11 != 3 || c0491.l5();
                            Log.d("SnapParamCreater", (zIsZslPreferred ? "enable" : "disable").concat(" ZSL for SuperMoonMode"), new Object[0]);
                        } else if (i11 == 1) {
                            zIsZslPreferred = false;
                        } else if (i11 == 3) {
                            if (!a1VarA.f6992g.e && (!a1VarA.a() || a1VarA.f6992g.f7020g)) {
                                a1.a aVar18 = a1VarA.f6992g;
                                if ((!aVar18.f7028o || aVar18.f7029p) && !L.k() && c0491.l5()) {
                                    zIsZslPreferred = true;
                                }
                            }
                            zIsZslPreferred = false;
                        } else if (i11 != 7) {
                            if (i11 != 18) {
                                if (i11 != 20) {
                                    Log.i("SnapParamCreater", C0644w3.i("default burst zsl false. algoType = ", i11), new Object[0]);
                                }
                                zIsZslPreferred = false;
                            }
                            zIsZslPreferred = true;
                        } else {
                            zIsZslPreferred = c0491.R4();
                        }
                    }
                }
                Log.i("SnapParamCreater", A.O.b("createSnapParam: zsl ", zIsZslPreferred), new Object[0]);
                a1VarA.f6990c = zIsZslPreferred;
            }
        }
        Log.i(TAG, "create snapParamV2: " + a1VarA, new Object[0]);
        changeDefaultAlgoIfNeeded(a1VarA);
        if (a1VarA == null) {
            a1VarA = P5.c1.a(getModuleIndex(), aVar, captureResultA, z10);
            Log.i(TAG, "create snapParamV1: " + a1VarA, new Object[0]);
        }
        this.mCameraManager.r().Q0(a1VarA);
        handleZslSoundAndAnim(a1VarA);
        if (com.android.camera.data.data.v.S()) {
            setNeedBlockQuickShot(true);
            this.mFixedShot2ShotTime = -1;
            Log.d(TAG, "isSuperNightOn, and block quick shot", new Object[0]);
        } else if (needQuickShot() && i10 != 90 && this.mFixedShot2ShotTime == -1) {
            Log.d(TAG, "startNormalCapture force set CameraStateConstant.IDLE", new Object[0]);
            this.mCameraManager.j(1);
            enableCameraControls(true);
        } else {
            setNeedBlockQuickShot(true);
            Log.d(TAG, "isParallelSessionEnable:" + isParallelSessionEnable() + ", and block quick shot", new Object[0]);
        }
        this.mCameraManager.r().o1(this, this.mCallback.L2(), this.mCaptureButtonStatus);
        return true;
    }

    public void startPreview() {
        b.C0201b c0201bA;
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR != null) {
            setupCameraDeviceForPreview(abstractC0984aR);
            updateCameraConfig();
            abstractC0984aR.c1(genPreviewSurface(), initPreviewDecoders(), this.mRawCallbackType, getZoomMapSurface(), getLivephotoEisSurface(), this.mOperatingMode, this.mParalManager.e, this);
        }
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if (capabilities != null) {
            int i10 = O0.a.f5927a;
            if ((O0.b.f5931a & 4) != 0) {
                O0.a.c(a.EnumC0079a.f5930c, "startPreview: preview for camera", capabilities.d);
            }
        }
        Camera2Module camera2Module = this.mParalManager.f3013a.get();
        if (camera2Module == null || (c0201bA = b.c.f12763a.a()) == null || !camera2Module.mSupportAnchorFrameAsThumbnail) {
            return;
        }
        P9.j jVarB0 = camera2Module.getCameraManager().B0();
        P9.r rVarC = c0201bA.c();
        if (rVarC != null) {
            rVarC.f7892w = new WeakReference<>(jVarB0);
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void startTimerCapture(int i10) {
        K k10 = this.mCallback;
        if (k10 == null || k10.isActivityPaused()) {
            Log.w(TAG, "startNormalCapture : Activity already paused, ignore!", new Object[0]);
        } else {
            startNormalCapture(i10);
        }
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public boolean supportAnchorFrameAsThumbnail() {
        return false;
    }

    public boolean supportEdgeWideLDC() {
        return false;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean supportEvOverlap() {
        return false;
    }

    public boolean supportMTKHDRReprocess() {
        return false;
    }

    @JacocoIgnore(ignore = false, key = "supportMtkIspHidl", type = 0)
    public boolean supportMTKMFNRAlgo() {
        return false;
    }

    public void trackBeautyInfo(int i10, boolean z4, C1497p c1497p, long j10) {
        C3483a.b(i10, z4, c1497p, j10, this.mModuleIndex);
    }

    public void trackMultiCapture() {
        int i10 = this.mMultiCap.b;
        trackGeneralInfo(true, getModuleState().G(), ((C3305a) getAppStateMgr()).f28160r != null, this.mAiSceneMgr.b, Boolean.valueOf(getCameraManager().u0()));
        v9.g gVar = new v9.g();
        gVar.f29230a = i10;
        gVar.b = true;
        Location location = ((C3305a) getAppStateMgr()).f28160r;
        gVar.f29231c = this.mAiSceneMgr.b;
        gVar.e = this.mNightManager.f29077i;
        gVar.f29232f = com.android.camera.data.data.o.f0();
        gVar.f29233g = getModuleState().G();
        gVar.f29234h = getModuleState().J();
        gVar.f29236j = getWatermarkItem();
        gVar.f29237k = getJpegRotation();
        gVar.f29238l = getModuleIndex();
        getCameraManager().x0();
        getCameraManager().h();
        gVar.f29239m = EffectController.q().l();
        trackPictureTaken(gVar);
    }

    @Override // com.android.camera.module.BaseModule
    public void tryRemoveCountDownMessage() {
        this.mTimerBurst.F7();
        this.mTimerBurst.tryRemoveCountDownMessage();
        if (((l0) Z.a.i().v(l0.class)).i() || 163 == this.mModuleIndex) {
            c1.impl().ifPresent(new P.a(21));
        }
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void unRegisterProtocol() {
        super.unRegisterProtocol();
        this.mCameraAction.unRegisterProtocol();
        this.mTimerBurst.unRegisterProtocol();
        S3.g gVar = g.a.f8386a;
        gVar.b(R0.class, this);
        gVar.b(V3.I.class, this);
        gVar.b(InterfaceC1073h0.class, this);
        this.mTopConfigImpl.unRegisterProtocol();
        this.mCallback.H4().c();
    }

    public void updateASD() {
        if (needASD()) {
            this.mCameraManager.F0(true);
        }
    }

    public void updateAiScene() {
        int i10 = 3;
        int i11 = 2;
        C3458b c3458b = this.mAiSceneMgr;
        Camera2Module camera2Module = (Camera2Module) c3458b.f28943a.get();
        if (camera2Module == null) {
            return;
        }
        InterfaceC3314j cameraManager = camera2Module.getCameraManager();
        P5.G gN = cameraManager.N();
        boolean zG = com.android.camera.data.data.h.g(camera2Module.getModuleIndex());
        P5.H h10 = gN.f6521a;
        if (h10.f6690i1 != zG) {
            h10.f6690i1 = zG;
            gN.c().ifPresent(new C1006l(gN, i11));
        }
        c3458b.f28944c = camera2Module.getAiSceneEnabled();
        c3458b.b = 0;
        cameraManager.N().k(camera2Module.getAiSceneEnabled());
        if (c3458b.f28944c && C0998h.p1(cameraManager.getCapabilities())) {
            cameraManager.N().g(true);
        } else {
            cameraManager.N().g(false);
        }
        if ((cameraManager.x0() && L.d()) || !c3458b.f28944c) {
            P5.G gN2 = cameraManager.N();
            boolean z4 = c3458b.f28944c;
            P5.H h11 = gN2.f6521a;
            if (h11.f6709m1 != z4) {
                h11.f6709m1 = z4;
                gN2.c().ifPresent(new C1012o(gN2, i10));
            }
        }
        c3458b.j(c3458b.b);
        int i12 = c3458b.b;
        Log.d("AiSceneManager", C0644w3.i("updateAiScene: aiScene ", i12), new Object[0]);
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.b3() && String.valueOf(com.android.camera.data.data.h.n()).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            C0491 c0491 = c3593b.e;
            int iF = c0491.F() == 1 ? C3458b.f(i12) : c0491.F() == 2 ? C3458b.e(i12) : c0491.F() == 3 ? C3458b.c(i12) : C3458b.d(i12);
            EffectController.q().J(iF);
            if (c3593b.x1()) {
                C1164c.a(iF);
            }
        } else {
            EffectController.q().J(P0.d.f6481y);
        }
        cameraManager.N().h(c3458b.b);
        if (!c3458b.f28944c) {
            camera2Module.getUserEventMgr().updatePreferenceTrampoline(11, 10, 13, 149);
            return;
        }
        P5.G gN3 = cameraManager.N();
        P5.H h12 = gN3.f6521a;
        if (h12.f6714n1 != 300) {
            h12.f6714n1 = 300;
            gN3.c().ifPresent(new C1012o(gN3, i11));
        }
    }

    public void updateBeauty() {
        int i10 = this.mModuleIndex;
        if (i10 == 163 || i10 == 205) {
            if (getModuleState().G() == null) {
                getModuleState().p(new C1497p());
            }
            com.android.camera.data.data.h.X(getModuleState().G(), this.mCameraManager.getCapabilities(), this.mModuleIndex);
            if (!((b0.N) Z.a.a().v(b0.N.class)).g(this.mModuleIndex) && this.mAiSceneMgr.b == 25 && !((Boolean) Optional.ofNullable(getModuleState()).map(new A3.U(7)).map(new C0714o0(15)).orElse(Boolean.FALSE)).booleanValue()) {
                if (((f0.d0) Z.a.i().v(f0.d0.class)).f21813m) {
                    getModuleState().G().f13720a = "i:1";
                }
                Locale locale = Locale.ENGLISH;
                Log.d(TAG, N2.g("Human scene mode detected, auto set beauty level from i:0 to ", getModuleState().G().f13720a), new Object[0]);
            }
            Log.d(TAG, "updateBeauty(): " + getModuleState().G(), new Object[0]);
            this.mCameraManager.N().q(getModuleState().G());
            this.mIsBeautyBodySlimOn = getModuleState().G().b();
            updateFaceAgeAnalyze();
            C3618d c3618d = this.mFaceAnim;
            if (c3618d != null) {
                c3618d.n(getModuleState().G());
            }
        }
    }

    public void updateCinematicPhoto() {
        this.mCameraManager.N().f6521a.f6753v1 = com.android.camera.data.data.v.x(this.mModuleIndex);
    }

    @Override // com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportContrast", type = 2)
    public void updateContrast() {
        this.mCameraManager.N().t(Integer.parseInt(C3594c.f29864j ? "5" : "-1"));
    }

    @JacocoIgnore(ignore = false, key = "isSupportDepthExpand", type = 2)
    public void updateDepthExpand(CaptureResult captureResult, a1.a aVar) {
    }

    public void updateEnablePreviewThumbnail(boolean z4) {
        if (C3593b.P()) {
            setEnabledPreviewThumbnail(false);
        } else if (C3593b.C0436b.f29857a.e.h7() && !isPreviewThumbnailWhenFlash()) {
            setEnabledPreviewThumbnail(false);
        } else if (this.mParalManager.e || this.mEnableShot2Gallery || z4 || (this.mMultiCap.b == 0 && enablePreviewAsThumbnail())) {
            setEnabledPreviewThumbnail(true);
        }
        Optional.ofNullable(this.mCallback).ifPresent(new C1553p(this, 0));
    }

    @JacocoIgnore(ignore = false, key = "isSupportFaceAgeAnalyze", type = 2)
    public void updateFaceAgeAnalyze() {
        boolean zBooleanValue = ((Boolean) Optional.ofNullable(getModuleState()).map(new A3.U(7)).map(new C0714o0(15)).orElse(Boolean.FALSE)).booleanValue();
        P5.G gN = this.mCameraManager.N();
        P5.H h10 = gN.f6521a;
        if (h10.f6676f1 != zBooleanValue) {
            h10.f6676f1 = zBooleanValue;
            gN.c().ifPresent(new C1008m(gN, 1));
        }
    }

    public void updateFilter() {
        int i10;
        int iK = com.android.camera.data.data.h.K();
        Log.d(TAG, C0644w3.i("setEffectFilter: ", iK), new Object[0]);
        if (TextUtils.equals(((b0.P) Z.a.a().v(b0.P.class)).getComponentValue(getModuleIndex()), SessionDescription.SUPPORTED_SDP_VERSION)) {
            List<Integer> list = C1284B.e;
            i10 = Integer.parseInt(((C1285C) ((C2784a.C0314a) Z.a.h()).b(com.android.camera.data.data.h.o0() ? CameraType.CAMERA_FRONT_ID.getValue() : this.mCameraManager.G0()).v(C1285C.class)).g(this.mModuleIndex, iK));
        } else {
            C2619b c2619bJ = Z.a.j();
            List<Integer> list2 = C1284B.e;
            int i11 = Integer.parseInt(c2619bJ.l(((f0.L) Z.a.a().v(C1284B.class)).getKey(this.mModuleIndex) + "_" + Z.a.i().f21939I, String.valueOf(P0.d.f6479w)));
            f0.M m4 = (f0.M) Z.a.i().v(f0.M.class);
            int i12 = Integer.parseInt(c2619bJ.l(m4.getKey(this.mModuleIndex) + "_" + Z.a.i().f21939I, m4.getDefaultValue(this.mModuleIndex)));
            Log.d(TAG, B2.e(i11, i12, "setEffectFilter portrait star: ", " | "), new Object[0]);
            i10 = i12;
            iK = i11;
        }
        P5.G gN = this.mCameraManager.N();
        boolean z4 = P0.d.f6479w != iK;
        gN.getClass();
        Log.v("CameraConfigManager", "setCaptureFilterEnable: " + z4);
        gN.c().ifPresent(new C0548d1(z4, 4));
        EffectController.q().S(this.mCallback.Cf());
        if (DEBUG_LUT) {
            EffectController effectControllerQ = EffectController.q();
            W0.y yVar = W0.y.d;
            effectControllerQ.L(P0.d.b(1, 237));
        } else {
            EffectController.q().M(iK, i10);
        }
        C3458b c3458b = this.mAiSceneMgr;
        c3458b.j(c3458b.b);
        getModuleState().x(iK);
    }

    @Override // com.android.camera.module.BaseModule
    public void updateFlashPreference() {
        String componentValue = ((b0.D) Z.a.a().v(b0.D.class)).getComponentValue(this.mModuleIndex);
        String requestFlashMode = getRequestFlashMode();
        int i10 = Ch.j.i(0, requestFlashMode);
        if (Ch.j.i(0, requestFlashMode) != 0) {
            this.mAiSceneMgr.i();
        }
        setFlashMode(requestFlashMode);
        if (handleHaloFlash(componentValue, i10)) {
            this.mLastFlashMode = componentValue;
            return;
        }
        if (!TextUtils.equals(componentValue, this.mLastFlashMode) && (Ch.j.i(0, componentValue) == 103 || Ch.j.i(0, componentValue) == 0)) {
            InterfaceC3311g interfaceC3311g = this.mFlashAsdManager;
            boolean zX0 = this.mCameraManager.x0();
            Handler handler = this.mHandler;
            C3581a c3581a = (C3581a) interfaceC3311g;
            if (zX0) {
                int i11 = c3581a.f29823a;
                if (i11 != -1 && (i11 == 9 || i11 == 10)) {
                    handler.post(new com.google.android.material.search.k(c3581a, 20));
                }
            } else {
                c3581a.getClass();
            }
        }
        if (!Objects.equals(this.mLastFlashMode, componentValue) && this.mCameraManager.r() != null) {
            this.mCameraManager.r().p0();
        }
        if (!TextUtils.equals(componentValue, this.mLastFlashMode) && (ExifInterface.GPS_MEASUREMENT_3D.equals(requestFlashMode) || "105".equals(componentValue))) {
            C3581a c3581a2 = (C3581a) this.mFlashAsdManager;
            c3581a2.b = c3581a2.f29823a;
        }
        this.mLastFlashMode = componentValue;
    }

    public void updateHighQualityPreferred() {
        P5.G gN = this.mCameraManager.N();
        gN.c().ifPresent(new P5.F(gN, com.android.camera.data.data.o.N(), 0));
    }

    public void updateLiteGalleryStatus() {
        boolean z4 = GalleryContainerManager.d().f15496m;
        Log.d(TAG, C0644w3.i("updateLiteGalleryStatus: status = ", z4 ? 1 : 0), new Object[0]);
        P5.G gN = this.mCameraManager.N();
        gN.f6521a.f6766y1 = z4 ? 1 : 0;
        gN.c().ifPresent(new C1008m(gN, 0));
    }

    public Location updateLocation() {
        if (isTestImageCaptureWithoutLocation()) {
            return null;
        }
        return q3.b.j().f27599a.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0007  */
    @JacocoIgnore(ignore = false, key = "isSupportMfnr", type = 2)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateMfnr(boolean z4) {
        boolean z7;
        AbstractC0984a abstractC0984aR;
        if (!isUseSwMfnr() && z4) {
            z7 = true;
            if (this.mModuleIndex == 175) {
                boolean z10 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.e.e4() || !((C1293d0) Z.a.a().v(C1293d0.class)).x()) {
                    if (!this.mMFNRReplaceSRWhenMotion && (this.mMutexModePicker.b != 0 || ((this.mCameraManager.x0() && !enableFrontMFNR()) || ((!F3.f.d0(this.mCameraManager.getActualCameraId()) || !C0998h.W0(this.mCameraManager.getCapabilities())) && !C3593b.C0436b.f29857a.e.g7() && getZoomManager().l0() != 1.0f && !this.mCameraManager.x0() && !F3.f.f0(this.mCameraManager.getActualCameraId()) && !this.mCameraManager.b())))) {
                        z7 = false;
                    }
                }
            }
        }
        if (this.mCameraManager.r() == null || (abstractC0984aR = this.mCameraManager.r()) == null || abstractC0984aR.Q()) {
            return;
        }
        Log.d(TAG, A.O.b("setMfnr to ", z7), new Object[0]);
        this.mCameraManager.N().O((!z7 || com.android.camera.data.data.o.N()) ? -1 : C3593b.C0436b.f29857a.e.k0(), z7);
    }

    public void updateOnTripMode() {
        if (((C3581a) this.mFlashAsdManager).f29824c != null) {
            P5.G gN = this.mCameraManager.N();
            gN.f6521a.f6705l2 = ((C3581a) this.mFlashAsdManager).f29824c;
            gN.c().ifPresent(new C1021t(gN, 0));
        }
    }

    public void updatePortraitBokehRole() {
        Integer num;
        boolean zK = Z.a.f().K();
        int iIntValue = 0;
        boolean z4 = true;
        boolean z7 = (Z.a.a().g("pref_ultra_wide_bokeh_enabled", false) && !com.android.camera.data.data.v.D()) || ((q0) Z.a.i().v(q0.class)).k() || Z.a.i().f21955v > 0;
        if (z7 || F3.f.T().f2680a.B() || ((zK || !F3.f.T().f2680a.e()) && (!zK || F3.f.T().f() <= 0))) {
            z4 = z7;
        }
        int i10 = z4 ? 63 : 61;
        if (!com.android.camera.data.data.v.D() && P5.O.d(zK, com.android.camera.data.data.h.o0())) {
            float fP = ((f0.b0) Z.a.i().v(f0.b0.class)).p(getZoomManager().l0(), zK);
            int iC = P5.O.c(fP, zK);
            HashMap map = (HashMap) (zK ? P5.O.f6820o : P5.O.f6822q).d();
            if (map.size() > 0 && (num = (Integer) map.get(Float.valueOf(fP))) != null) {
                iIntValue = num.intValue();
            }
            this.mCameraManager.N().f6521a.f6740s2 = iIntValue;
            i10 = iC;
        }
        this.mCameraManager.i(i10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportPortraitRepair", type = 2)
    public void updatePortraitRepairEnable() {
        this.mCameraManager.N().f6521a.f6563D0 = com.android.camera.data.data.h.H0();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void updatePreviewSurface() {
        super.updatePreviewSurface();
        InterfaceC1087o0.impl().ifPresent(new com.android.camera.features.mode.capture.j(11));
        K k10 = this.mCallback;
        if (k10 == null) {
            Log.w(TAG, "updatePreviewSurface failed because activity is null", new Object[0]);
            return;
        }
        if (this.mCameraManager.L() != null) {
            updateCameraScreenNailSize(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
        }
        Log.d(TAG, "updatePreviewSurface: surfaceTexture = " + k10.getSurfaceTexture(), new Object[0]);
        if (k10.getSurfaceTexture().c()) {
            this.mModuleStateMgr.n(k10.h0());
        }
        synchronized (this.mCameraManager.N0()) {
            try {
                if (this.mCameraManager.r() != null) {
                    this.mCameraManager.r().s1(k10.getSurfaceTexture().a());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportQuickshotIsoThresholds", type = 2)
    public void updateQuickshotISORight4HWMFNR(boolean z4, boolean z7, boolean z10) {
        this.mIsISORight4HWMFNR = z4;
        this.mIsISORight4MFNRReplaceSR = z7;
        this.mShouldDoMFNR = z10;
    }

    public void updateRawCapture() {
    }

    @Override // com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public void updateSATZooming(int i10) {
        this.mCameraManager.A(getZoomManager().x0(i10));
        updatePreferenceInWorkThread(93);
    }

    public void updateSaturation() {
        this.mCameraManager.N().T(Integer.parseInt(Global.getContext().getString(R.string.gb1)));
    }

    public void updateSharpness() {
        this.mCameraManager.N().U(C0998h.V(this.mCameraManager.getCapabilities()));
    }

    public void updateSoftLightRing() {
        if (com.android.camera.data.data.m.q()) {
            EffectController.q().T(Y.a.f10219f.f10223a, this.mCallback.Cf());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    @JacocoIgnore(ignore = false, key = "isSupportSuperResolution", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateSuperResolution() {
        if (checkSuperResolutionValid()) {
            return;
        }
        if (com.android.camera.data.data.j.X() && ((C1293d0) Z.a.a().v(C1293d0.class)).x()) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.e4()) {
                Log.d(TAG, "UltraPixel: digital zoom, disable SR", new Object[0]);
                return;
            } else if (c3593b.e.d4()) {
                Log.d(TAG, "UltraPixel: optical zoom, disable SR", new Object[0]);
                return;
            }
        }
        float fL0 = getZoomManager().l0();
        if (isMfnrNeeded()) {
            if (this.mMutexModePicker.b()) {
                this.mMutexModePicker.d();
                return;
            } else {
                this.mCameraManager.N().Y(false);
                return;
            }
        }
        if (C3594c.f29863i) {
            if (this.mCameraManager.r() != null) {
                boolean z7 = this.mCameraManager.r().G() == 1;
                if (isFallbackToWide()) {
                    Log.w(TAG, "currentZoomRatio: " + fL0 + "  isUW: " + z7, new Object[0]);
                    if (this.mMutexModePicker.b()) {
                        this.mMutexModePicker.d();
                        return;
                    } else {
                        this.mCameraManager.N().Y(false);
                        return;
                    }
                }
            }
        }
        if (com.android.camera.data.data.v.S()) {
            if (this.mMutexModePicker.b()) {
                this.mMutexModePicker.d();
            }
        } else if (this.mMutexModePicker.b == 0) {
            this.mMutexModePicker.e(2);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportTrackEye", type = 2)
    public void updateTrackEye() {
        boolean z4 = com.android.camera.data.data.h.Z0() && this.mCameraManager.a();
        this.mModuleStateMgr.getClass();
        P5.G gN = this.mCameraManager.N();
        gN.getClass();
        Log.d("CameraConfigManager", "setTrackEyeEnable " + z4, new Object[0]);
        P5.H h10 = gN.f6521a;
        if (h10.f6614P2 != z4) {
            h10.f6614P2 = z4;
            gN.c().ifPresent(new C1008m(gN, 4));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void updateShotDetermine(@Nullable CaptureResult captureResult, @Nullable a1.a aVar) {
        boolean z4;
        boolean zIsSatMultipleRawUseCase;
        int iIntValue;
        boolean zS;
        t0 t0Var;
        int i10;
        boolean zF6;
        int moduleIndex = getModuleIndex();
        if (moduleIndex == 171) {
            if (this.mCameraManager.x0()) {
                boolean z7 = C3593b.f29847h;
                zF6 = C3593b.C0436b.f29857a.e.f6();
            } else {
                boolean z10 = C3593b.f29847h;
                zF6 = C3593b.C0436b.f29857a.e.T5();
            }
            z4 = zF6;
        } else {
            z4 = false;
        }
        this.mParalManager.e = isParallelSessionEnable();
        if (!((C3305a) getAppStateMgr()).f28151i) {
            if (!this.mParalManager.e) {
                boolean z11 = C3593b.f29847h;
                boolean z12 = C3593b.C0436b.f29857a.e.P6() && enablePreviewAsThumbnail() && !com.android.camera.data.data.j.L();
                this.mEnableShot2Gallery = z12;
            }
        }
        if (moduleIndex != 171) {
            zIsSatMultipleRawUseCase = isSatMultipleRawUseCase(aVar);
        } else if (!C0998h.X0(this.mCameraManager.getCapabilities()) || (t0Var = (t0) Z.a.i().v(t0.class)) == null) {
            zIsSatMultipleRawUseCase = false;
        } else {
            StringBuilder sb2 = new StringBuilder("isMiviSuperNightBokehUseCase: mode = ");
            C2261e c2261e = t0Var.f21962c;
            sb2.append(c2261e == null ? "null" : Integer.valueOf(c2261e.f21612c));
            Log.d("ImageModuleUtil", sb2.toString(), new Object[0]);
            if (c2261e != null && ((i10 = c2261e.f21612c) == 1 || i10 == 2)) {
                zIsSatMultipleRawUseCase = true;
            }
        }
        boolean z13 = zIsSatMultipleRawUseCase;
        boolean z14 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        int i11 = c3593b.y0() ? 3 : this.mParalManager.e ? 2 : 1;
        P5.H hS = this.mCameraManager.r().s();
        boolean z15 = ((C3305a) getAppStateMgr()).f28151i;
        int iG0 = this.mCameraManager.G0();
        int i12 = this.mCameraManager.r().f6950a;
        boolean z16 = this.mParalManager.e;
        H3.h hVar = new H3.h(hS, z15, moduleIndex, iG0, i12, i11, shouldDoMultiFrameCapture(captureResult, aVar), z13, this.mMultiCap.d, z4);
        hVar.f3298l = isCupCaptureRequired();
        hVar.f3297k = getRawCallbackType();
        hVar.f3300n = aVar != null && aVar.f7017a;
        if (this.mModuleIndex == 167) {
            hVar.f3299m = C0998h.K0(this.mCameraManager.getCapabilities());
        }
        C0491 c0491 = c3593b.e;
        if (c0491.J3()) {
            H3.d dVar = new H3.d(hVar);
            dVar.b = new H3.e(hVar);
            Integer numB = dVar.b();
            iIntValue = numB == null ? 101 : numB.intValue();
        } else {
            H3.d dVar2 = new H3.d(hVar);
            H3.a aVar2 = new H3.a(hVar);
            H3.f fVar = new H3.f(hVar);
            H3.i iVar = new H3.i(hVar);
            H3.c cVar = new H3.c(hVar);
            dVar2.b = aVar2;
            aVar2.b = fVar;
            fVar.b = iVar;
            iVar.b = cVar;
            Integer numB2 = dVar2.b();
            iIntValue = numB2 == null ? 0 : numB2.intValue();
        }
        Log.d(TAG, "enableParallel=" + this.mParalManager.e + " enableShot2Gallery=" + this.mEnableShot2Gallery + " shotType=" + iIntValue, new Object[0]);
        this.mCameraManager.N().W(iIntValue);
        P5.G gN = this.mCameraManager.N();
        boolean z17 = this.mEnableShot2Gallery;
        gN.getClass();
        Log.d("CameraConfigManager", "setShot2Gallery: isShot2Gallery=" + z17, new Object[0]);
        gN.f6521a.f6632U0 = z17;
        boolean zIsHighQualityQuickShotAndQuickShotMixedUseSupport = isHighQualityQuickShotAndQuickShotMixedUseSupport();
        if (C3593b.P()) {
            zS = this.mCameraAction.s();
        } else if (c0491.V4()) {
            zS = needMixQuickShot() && zIsHighQualityQuickShotAndQuickShotMixedUseSupport;
        } else {
            zS = zIsHighQualityQuickShotAndQuickShotMixedUseSupport;
        }
        Log.d(TAG, A.M.f("HQQuickShot | needMixQuickShot:", ", isMixQuickShotSupport:", zS, zIsHighQualityQuickShotAndQuickShotMixedUseSupport), new Object[0]);
        this.mCameraManager.N().f6521a.f6673e3 = zS;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createCameraManager()Ls3/j; */
    @Override // com.android.camera.module.BaseModule
    public C3308d createCameraManager() {
        return new C3462f(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0319  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void prepareNormalCapture(@Nullable CaptureResult captureResult, @Nullable a1.a aVar) {
        boolean zShouldDoQCFA;
        int iIntValue;
        C0996g capabilities;
        int i10 = 2;
        int i11 = 1;
        Log.d(TAG, "prepareNormalCapture", new Object[0]);
        initFlashAutoStateForTrack(this.mCameraManager.r().W());
        setEnabledPreviewThumbnail(false);
        C3477u c3477u = this.mMultiCap;
        c3477u.f29057a = 1;
        c3477u.b = 0;
        getImageModuleState().f28959y = System.currentTimeMillis();
        P5.G gN = this.mCameraManager.N();
        long j10 = getImageModuleState().f28959y;
        gN.getClass();
        Log.d("CameraConfigManager", "setCaptureTime: " + j10, new Object[0]);
        gN.f6521a.f6650Z0 = j10;
        if (!this.mMultiCap.d) {
            L3.l lVarG = L3.l.g();
            f.a aVar2 = new f.a();
            aVar2.f4722a = this.mCameraManager.x0();
            aVar2.b = this.mModuleIndex;
            boolean z4 = this.mMultiCap.d;
            aVar2.f4723c = this.mCameraManager.r().W();
            aVar2.d = this.mCameraManager.r().s().f6593K0.a();
            aVar2.e = (!com.android.camera.data.data.v.S() || this.mCameraManager.r() == null || this.mCameraManager.r().W()) ? false : true;
            L3.a aVarA = L3.m.a(new L3.f(aVar2));
            L3.m.f4751a = aVarA;
            lVarG.n(aVarA);
        }
        this.mLastCaptureTime = getImageModuleState().f28959y;
        synchronized (this.mMateDataParserLock) {
            this.mCameraManager.j(3);
        }
        if (!this.mMultiCap.d && s4.i.s(getModuleIndex())) {
            this.mCameraManager.N().L(true);
            AutoLockManager autoLockManagerA = AutoLockManager.a();
            autoLockManagerA.f12063f.a(autoLockManagerA.f12064g);
        }
        P5.G gN2 = this.mCameraManager.N();
        int jpegRotation = getJpegRotation();
        P5.H h10 = gN2.f6521a;
        if (h10.f6623S != jpegRotation) {
            h10.f6623S = jpegRotation;
        }
        V3.U.impl().ifPresent(new C1553p(this, i11));
        Log.d(TAG, "prepareNormalCapture: mOrientation = " + ((C3305a) this.mAppStateMgr).f28147c + ", jpegRotation = " + this.mCameraManager.N().f6521a.f6623S, new Object[0]);
        Location locationUpdateLocation = updateLocation();
        this.mCameraManager.N().f6521a.f6653a = locationUpdateLocation;
        ((C3305a) getAppStateMgr()).f28160r = locationUpdateLocation;
        Optional<InterfaceC1087o0> optionalImpl = InterfaceC1087o0.impl();
        Rect[] rectArr = new Rect[0];
        if (optionalImpl.isPresent() && optionalImpl.get().Ne()) {
            this.mCameraManager.N().f6521a.f6744t2 = true;
            RectF[] rectFArr = (RectF[]) optionalImpl.map(new L0.J(this, i10)).orElse(null);
            this.mDebugFaceInfos = Ae.b.l(rectFArr);
            if (rectFArr != null) {
                this.mNumberOfFace = rectFArr.length;
            }
            if (this.mModuleIndex == 175 && com.android.camera.data.data.h.j0()) {
                P5.J[] jArrRa = optionalImpl.get().ra();
                if (jArrRa == null || jArrRa.length == 0) {
                    Log.w("CameraHardwareFace", "convertCameraHardwareFace warning", new Object[0]);
                    rectArr = new Rect[0];
                } else {
                    Rect[] rectArr2 = new Rect[jArrRa.length];
                    for (int i12 = 0; i12 < jArrRa.length; i12++) {
                        rectArr2[i12] = jArrRa[i12].f6777a;
                    }
                    rectArr = rectArr2;
                }
            }
        } else {
            this.mCameraManager.N().f6521a.f6744t2 = false;
            this.mDebugFaceInfos = null;
            this.mNumberOfFace = 0;
        }
        if (TextUtils.isEmpty(this.mDebugFaceInfos) && optionalImpl.isPresent()) {
            this.mDebugFaceInfos = Ae.b.l(optionalImpl.get().Z8(this.mCameraManager.o0()));
        }
        if (this.mModuleIndex == 175 && com.android.camera.data.data.h.j0() && C3593b.C0436b.f29857a.e.a3()) {
            int i13 = this.mAiSceneMgr.b;
            Rect rectD = C0998h.d(this.mCameraManager.getCapabilities());
            int i14 = ((C3305a) this.mAppStateMgr).f28147c;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("Version", 2);
                jSONObject.put("AIScene", i13);
                jSONObject.put("ActiveSizeWidth", rectD.width());
                jSONObject.put("ActiveSizeHeight", rectD.height());
                jSONObject.put("Orientation", i14);
                if (rectArr.length > 0) {
                    JSONArray jSONArray = new JSONArray();
                    jSONObject.put("FaceSize", rectArr.length);
                    for (int i15 = 0; i15 < rectArr.length; i15++) {
                        jSONArray.put(i15, M2.k(rectArr[i15]));
                    }
                    jSONObject.put("FaceRects", jSONArray);
                }
            } catch (JSONException unused) {
            }
            this.mAiCompositionInfo = jSONObject.toString();
            Log.d(TAG, "mAiCompositionInfo " + this.mAiCompositionInfo, new Object[0]);
        } else {
            this.mAiCompositionInfo = "";
        }
        this.mUpscaleImageWithSR = false;
        if (this.mMultiCap.d) {
            zShouldDoQCFA = false;
        } else {
            zShouldDoQCFA = shouldDoQCFA(this.mCameraManager.r().A());
            Log.d(TAG, A.O.b("prepareNormalCapture: qcfa = ", zShouldDoQCFA), new Object[0]);
        }
        this.mCameraManager.r().s().getClass();
        Log.d("CameraConfigs", "setLockedAlgoSize: null", new Object[0]);
        this.mCameraManager.r().s().f6622R2 = zShouldDoQCFA;
        C0996g capabilities2 = this.mCameraManager.getCapabilities();
        CaptureResult captureResultA = this.mCameraManager.r().A();
        boolean z7 = P5.L.f6802a;
        if (capabilities2 != null) {
            d6.J<CaptureResult.Key<Integer>> j11 = d6.I.f20827o2;
            if (capabilities2.B0(j11.b())) {
                Integer num = (Integer) d6.K.j(captureResultA, j11, 57005);
                if (num == null) {
                    num = -1;
                }
                Log.d("CaptureResultParser", A.W.e("remosaicDetectMode: ", num), new Object[0]);
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
        }
        if (com.android.camera.data.data.m.j()) {
            this.mCameraManager.r().s().f6626S2 = iIntValue;
        } else if (com.android.camera.data.data.m.d() && (capabilities = this.mCameraManager.getCapabilities()) != null && capabilities.w0()) {
            this.mParalManager.getClass();
            if (G3.f.d() < C0998h.g0(this.mCameraManager.getCapabilities()) || iIntValue == -1) {
                this.mCameraManager.r().s().f6626S2 = iIntValue;
            } else {
                this.mCameraManager.r().s().f6626S2 = 1;
            }
        }
        if (captureResult != null && aVar != null) {
            int i16 = getImageCameraMgr().f28175a.s().f6684h0;
            Integer num2 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
            Integer num3 = (Integer) captureResult.get(CaptureResult.FLASH_STATE);
            boolean z10 = 1 == i16 || getImageCameraMgr().f28175a.V(i16, num2);
            aVar.f7001H = z10;
            aVar.f7002I = z10 || isFlashFired(i16, num2, num3);
            aVar.f7008P = captureResult.getFrameNumber();
            Log.i(TAG, "prepareNormalCapture: isNeedFlashOn = " + aVar.f7002I, new Object[0]);
        }
        this.mSupportAnchorFrame = this.mSupportAnchorFrameAsThumbnail;
        this.mCameraManager.N().f6521a.f6560C2 = updateAnchorFramePreview();
        updateDepthExpand(captureResult, aVar);
        C3479w c3479w = this.mNightManager;
        this.mParalManager.getClass();
        c3479w.k(captureResult, aVar, G3.f.d());
        this.mCameraManager.N().f6521a.f6724p1 = isFrontMirror();
        updateBeauty();
        updateHdrDegradeMFNR();
        updateSRAndMFNR();
        updateShotDetermine(captureResult, aVar);
        this.mCameraManager.Z0();
        updateRawCapture();
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.b();
        int i17 = (com.android.camera.data.data.j.L() && C3464h.b(this.mCameraManager.r().s().f6635V0)) ? 256 : this.mLoadStreamSizeBase.f28981D;
        P5.H h11 = this.mCameraManager.N().f6521a;
        h11.f6638W = i17;
        h11.f6647Y0 = com.android.camera.data.data.m.j();
        if (aVar != null) {
            aVar.f7026m = i17;
        }
        String strGeneratePhotoTitle = generatePhotoTitle();
        StringBuilder sbI = A.N.i("prepareNormalCapture title = ", strGeneratePhotoTitle, ", outputPictureFormat: 0x");
        sbI.append(Integer.toHexString(i17));
        LogK.i(TAG, sbI.toString());
        N9.f.i(20, strGeneratePhotoTitle, Long.valueOf(System.currentTimeMillis()));
        String strE = l4.C.e(strGeneratePhotoTitle, C2796a.c(i17));
        this.mCameraManager.N().V(strE, isParallel(), isRefuseOffer(), l4.C.t(Xb.t.g(new File(strE))));
        if (!enablePreviewAsThumbnail() || this.mMutexModePicker.a()) {
            this.mQuickShotAnimateEnable = false;
        } else {
            this.mQuickShotAnimateEnable = C3593b.F() ? Z.a.f().g("pref_camera_quick_shot_anim_enable_key", true) : false;
        }
        Log.d(TAG, "mQuickShotAnimateEnable: " + this.mQuickShotAnimateEnable, new Object[0]);
        setPictureOrientation();
        updateJpegQuality();
        updateAlgorithmName();
        this.mNightManager.g(captureResult, aVar, false);
        prepareQuickShotStatus(aVar);
        prepareNoParallelQuickShotStatus(aVar);
        boolean zIsNeedDelaySound = isNeedDelaySound();
        this.mNeedDelaySoundForCapture = zIsNeedDelaySound;
        if (zIsNeedDelaySound && (aVar == null || !aVar.f7001H || !C0998h.j2(this.mCameraManager.getCapabilities()))) {
            Log.i(TAG, "Need playCameraSound for capture audio", new Object[0]);
            playCameraSound(9);
            if (this.mModuleIndex != 191) {
                this.mHandler.postDelayed(new A3.B2(this, 17), 400L);
            }
        }
        if (!c3593b.e.a6() || getImageModuleState().f28960z <= 0) {
            checkMoreFrameCaptureLockAFAE(true);
        } else {
            this.mCameraManager.N().f6521a.f6725p2 = false;
        }
        P5.H hS = this.mCameraManager.r().s();
        Size size = this.mLoadStreamSizeBase.f28979B;
        hS.getClass();
        Log.d("CameraConfigs", "setOutputSize: " + size, new Object[0]);
        hS.f6693j = null;
        if (size != null) {
            hS.f6693j = new Size(size.getWidth(), size.getHeight());
        }
        getImageCameraMgr().f28953P = false;
        this.mCameraManager.N().f6521a.f6697j3 = this.mCameraManager.y0(aVar);
        this.mCameraManager.N().f6521a.f6702k3 = this.mCameraManager.j0();
        this.mCameraManager.N().f6521a.f6741s3 = calcScreenFiredDelayTime();
    }

    public void onShutter(W0 w02) {
        if (C3479w.e(this.mModuleIndex)) {
            Log.d(TAG, "onShutter: is night capture, hold on!", new Object[0]);
            return;
        }
        if (!C3593b.P() && getEnabledPreviewThumbnail() && !w02.b) {
            C3497a c3497a = w02.e;
            if (c3497a != null) {
                Log.d(TAG, "onShutter: not anchorFrame, check ButtonStatus: " + c3497a, new Object[0]);
                c3497a.a(new RunnableC0615q3(7, this, w02), new D1(this, 18), ca.d.d);
                return;
            }
            Log.d(TAG, "onShutter: not anchorFrame, read pixel", new Object[0]);
            this.mCallback.Cf().w(De.c.f1938a, Boolean.valueOf(!w02.f6857f));
            return;
        }
        if (!C3593b.P() && w02.b) {
            C3497a c3497a2 = w02.e;
            if (c3497a2 != null) {
                Log.d(TAG, "onShutter: anchorFrame, check ButtonStatus: " + c3497a2, new Object[0]);
                c3497a2.a(new J0.b(5, this, w02), new RunnableC1555s(this, 1), ca.d.d);
                return;
            }
            Log.d(TAG, "onShutter: anchorFrame, normal handle", new Object[0]);
            playSoundOrReadPixel(w02.f6856c, w02.d);
            return;
        }
        C1293d0 c1293d0 = (C1293d0) Z.a.a().v(C1293d0.class);
        if (c1293d0 != null && c1293d0.f11273f && com.android.camera.data.data.j.X()) {
            if (C3593b.P() && Z.a.i().f21932B) {
                Log.d(TAG, "onShutter: mivi2.0 not Preview thumbnail, normal handle", new Object[0]);
                playSoundNoPreviewThumbnail(w02.f6857f);
                return;
            }
            return;
        }
        if (w02.e != null) {
            StringBuilder sb2 = new StringBuilder("onShutter: not preview thumbnail, check ButtonStatus: ");
            C3497a c3497a3 = w02.e;
            sb2.append(c3497a3);
            Log.d(TAG, sb2.toString(), new Object[0]);
            c3497a3.a(new M3.a(3, this, w02), null, ca.d.d);
            return;
        }
        Log.d(TAG, "onShutter: not Preview thumbnail, normal handle", new Object[0]);
        playSoundNoPreviewThumbnail(w02.f6857f);
    }

    @JacocoIgnore(ignore = false, key = "supportMoreFrameCaptureLockAFAE", type = 0)
    public boolean checkMoreFrameCaptureLockAFAE() {
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR == null) {
            Log.w(TAG, "mCamera2Device == null, return", new Object[0]);
            return false;
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.e.B6()) {
            return false;
        }
        boolean z7 = abstractC0984aR.s().f6616Q0;
        C0491 c0491 = c3593b.e;
        if (z7 && c0491.l5()) {
            return false;
        }
        boolean z10 = this.mMutexModePicker.a() && (!this.mCameraManager.x0() || c0491.q());
        if (!L.n()) {
            C3479w c3479w = this.mNightManager;
            if (!c3479w.e && !z10 && !c3479w.f29081m && !abstractC0984aR.s().f6616Q0) {
                return false;
            }
        }
        if (this.mNightManager.f29081m && !z10) {
            return false;
        }
        if ((L.n() || this.mNightManager.e) && !c0491.W6()) {
            return false;
        }
        return ((this.mMutexModePicker.a() && abstractC0984aR.u1(this.mCameraManager.getCapabilities())) || this.mCameraManager.u0()) ? false : true;
    }
}
