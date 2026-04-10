package com.android.camera.module;

import A.C0550d3;
import A.C0561g;
import A.C0627t1;
import A.C0649x3;
import A.E1;
import A.K0;
import A.M2;
import A.N2;
import A.R2;
import A.RunnableC0556f;
import A.RunnableC0609p2;
import A.S2;
import A3.C0673d0;
import A3.C0732u1;
import A3.C0734v0;
import A3.C0741x1;
import C3.C0783k;
import Ge.a;
import N5.C0953b;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import P5.C1031y;
import P5.W0;
import S3.g;
import Se.b;
import V3.F0;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1066e;
import V3.InterfaceC1068f;
import V3.InterfaceC1070g;
import V3.InterfaceC1072h;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1098u0;
import V3.InterfaceC1108z0;
import V3.O0;
import V3.R0;
import V3.U0;
import V3.a1;
import V3.c1;
import V3.e1;
import V3.i1;
import Xb.C1113c;
import Xb.C1116f;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.location.Location;
import android.media.Image;
import android.net.Uri;
import android.opengl.EGLContext;
import android.opengl.Matrix;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.UiThread;
import androidx.collection.SimpleArrayMap;
import b0.C1296f;
import b3.C1345e;
import cc.C1439d;
import com.android.camera.AutoLockManager;
import com.android.camera.R;
import com.android.camera.SensorStateManager;
import com.android.camera.ambilight.AmbilightEngine;
import com.android.camera.ambilight.AmbilightRoi;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.log.LogU;
import com.android.camera.module.loader.base.StartControl;
import com.android.camera.module.loader.camera2.FocusTask;
import com.market.sdk.utils.Constants$Properties;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.libyuv.YuvUtils;
import e6.i;
import f0.l0;
import f6.C2341f;
import f6.InterfaceC2342g;
import f8.C2346a;
import f8.C2347b;
import h6.C2688a;
import j6.C2797b;
import ja.C2808a;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import ka.C2844b;
import l4.C2877d;
import l4.E;
import ma.C2972a;
import n9.C3012E;
import s0.C3294f;
import s0.C3299k;
import s3.C3305a;
import s3.InterfaceC3314j;
import u3.C3407c;
import v3.C3470n;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class AmbilightModule extends BaseModule implements AbstractC0984a.f, InterfaceC1088p, InterfaceC1066e, S2 {
    public static final String ALGO_XML_FILENAME = "ambilight_parameter.xml";
    public static final String ALGO_XML_FOLDER_NAME = "ambilight";
    private static final int COUNTDOWN_INTERVAL = 1;
    private static final boolean DEBUG = false;
    public static final int LONG_EXPOSURE_VERSION = 1;
    private static final int MAX_DROP_COUNT = 5;
    private static final int MAX_IMAGES_COUNT = 6;
    private static final int MIN_RECORD_TIME = 1800000;
    private static final int MIN_SHOOTING_TIME = 600;
    private static final int SKIP_FRAME = 4;
    public static final float STAR_TRACK_VIDEO_SPEED = 0.0027777778f;
    public static final int STAT_TRACK_VIDEO_FPS = 60;
    public static final String TAG = "AmbilightModule";
    private AmbilightEngine mAmbilightEngine;
    private boolean mAmbilightEngineInitedData;
    private int mAmbilightHeight;
    private int mAmbilightWidth;
    private i.a[] mAsdScenes;
    private e mBackgroundHandler;
    private HandlerThread mBackgroundThread;
    private long mCaptureStartTime;
    private long mCaptureStopTime;
    private Rect mCropRegion;
    private float mFocalLength35mmFromPreviewMeta;
    private float mFocusDistance;
    private boolean mIsInRendering;
    private boolean mIsPrepared;
    private int mJpegRotation;
    private C3407c mLiveMediaRecorder;
    protected volatile boolean mMediaRecorderRecording;
    private int mPreviewHeight;
    private int mPreviewWidth;
    private boolean mReceivedImage;
    private int mReceivedPicturesCount;
    private long mRecordingStartTime;
    private long mRequestStartTime;
    private g mSaveOutputImageTask;
    private long mShootingStartTime;
    private int mTranslateX;
    private int mTranslateY;
    private ByteBuffer mUBuffer;
    private ByteBuffer mVBuffer;
    private Size mVideoSize;
    private Q0.a mYuvAttribute;
    private Q0.a mYuvAttributeForVideo;
    private float mZoom;
    private boolean mInDebugMode = false;
    private volatile boolean mIsShooting = false;
    private volatile boolean mIsPrepareSaveTask = false;
    private Se.b mImage = null;
    private int mSceneMode = 0;
    private int mDropCount = 0;
    private final AtomicInteger mAcquiredCount = new AtomicInteger(0);
    private final AtomicInteger mReleaseedCount = new AtomicInteger(0);
    private final Object mRenderLock = new Object();
    private ByteBuffer mPhotoBuffer = null;
    private boolean mIsRegisterSensorListener = false;
    private float[] mTransform = new float[16];
    private ByteBuffer mYBuffer = null;
    private AmbilightRoi mAmbilightRoi = new AmbilightRoi();
    private int mIso = 0;
    private long mExposureTime = 0;
    private CaptureResult mCaptureResult = null;
    private byte[] mImagedata = null;
    private String mRecordingTime = "";
    private long prevOutputPTSUs = 0;
    private int mTripodMode = 0;
    private int mDropFrameCount = 0;
    private boolean mSkipSaveVideo = false;
    private int frameNo = 0;
    private int mBoostHandle = -1;
    private ArrayList<h> mPendingSaveTaskList = new ArrayList<>();
    private final C3407c.a mMediaEncoderListener = new a();
    private SensorStateManager.p mSensorStateListener = new c();

    public class a implements C3407c.a {
        public a() {
        }

        @Override // u3.e.a
        public final void a(u3.e eVar, boolean z4) {
            Log.v(AmbilightModule.TAG, "onStopped: encoder=" + eVar + " muxerStopped:" + z4);
            AmbilightModule ambilightModule = AmbilightModule.this;
            if (z4) {
                ambilightModule.executeSaveTask(true);
            } else {
                ambilightModule.executeRelease();
            }
        }

        @Override // u3.C3407c.b
        @JacocoForceIgnore
        public final void b(Uri uri, String str, ContentValues contentValues) {
            AmbilightModule.this.addSaveTask(uri, str, contentValues);
        }
    }

    public class b implements AbstractC0984a.i {
        public b() {
        }

        @Override // P5.AbstractC0984a.i
        public final void onCaptureProgress(W0 w02, CaptureResult captureResult) {
            Long l8;
            if (C3594c.f29864j) {
                AmbilightModule ambilightModule = AmbilightModule.this;
                if (!C0998h.s1(ambilightModule.mCameraManager.getCapabilities()) || (l8 = (Long) d6.K.j(captureResult, d6.I.f20830p1, 47806)) == null || ambilightModule.mHandler == null) {
                    return;
                }
                LogK.i(AmbilightModule.TAG, "onCaptureProgress: [exposureTime] " + l8);
                ambilightModule.mHandler.obtainMessage(107, l8).sendToTarget();
            }
        }

        @Override // P5.AbstractC0984a.i
        public final P9.o onCaptureStart(P9.o oVar, P5.N n5) {
            LogK.i(AmbilightModule.TAG, "onCaptureStart pictureSize= " + n5.b);
            return oVar;
        }

        @Override // P5.AbstractC0984a.i
        @JacocoForceIgnore
        public final void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
            LogK.i(AmbilightModule.TAG, "onPictureTaken");
            AmbilightModule ambilightModule = AmbilightModule.this;
            if (ambilightModule.mCaptureResult != null || ambilightModule.mImagedata == null || ambilightModule.mHandler == null) {
                return;
            }
            ambilightModule.mCaptureResult = captureResult;
            ambilightModule.mHandler.obtainMessage(102, ambilightModule.mImagedata).sendToTarget();
        }

        @Override // P5.AbstractC0984a.i
        public final boolean onPictureTakenImageConsumed(Image image, TotalCaptureResult totalCaptureResult) {
            if (image == null) {
                return true;
            }
            byte[] bArrA = C2688a.a(image);
            AmbilightModule ambilightModule = AmbilightModule.this;
            ambilightModule.mImagedata = bArrA;
            image.close();
            if (totalCaptureResult == null || ambilightModule.mHandler == null) {
                return true;
            }
            ambilightModule.mCaptureResult = totalCaptureResult;
            ambilightModule.mHandler.obtainMessage(102, ambilightModule.mImagedata).sendToTarget();
            return true;
        }
    }

    public class c extends SensorStateManager.o {
        public c() {
        }

        @Override // com.android.camera.SensorStateManager.p
        public final boolean c() {
            AmbilightModule ambilightModule = AmbilightModule.this;
            return ambilightModule.mModuleStateMgr.w() && ambilightModule.mCameraManager.D() != 0;
        }

        @Override // com.android.camera.SensorStateManager.o, com.android.camera.SensorStateManager.p
        public final void d(float f10, boolean z4) {
            AmbilightModule ambilightModule = AmbilightModule.this;
            if (z4) {
                f10 = ((C3305a) ambilightModule.mAppStateMgr).f28147c;
            }
            ((C3305a) ambilightModule.mAppStateMgr).d = f10;
            if (ambilightModule.mCameraManager.D() != 3 || com.android.camera.data.data.o.K()) {
                EffectController.q().K(ambilightModule.getShootRotation(((C3305a) ambilightModule.mAppStateMgr).d));
            }
        }

        @Override // com.android.camera.SensorStateManager.o, com.android.camera.SensorStateManager.p
        public final void e(float f10, float f11) {
            if (AmbilightModule.this.mModuleStateMgr.isPaused() || !com.android.camera.data.data.o.K()) {
                return;
            }
            EffectController.q().Q(f10, f11);
        }
    }

    public class d extends P.c {
    }

    public static class e extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f15549a;
        public final WeakReference<AmbilightModule> b;

        public e(Looper looper, AmbilightModule ambilightModule) {
            super(looper);
            this.f15549a = false;
            this.b = new WeakReference<>(ambilightModule);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            int i10 = message.what;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        return;
                    }
                    this.f15549a = true;
                    return;
                }
                this.f15549a = false;
                if (message.obj != null) {
                    AmbilightModule ambilightModule = this.b.get();
                    if (ambilightModule != null && ambilightModule.mPhotoBuffer != null) {
                        ambilightModule.mHandler.obtainMessage(106, ambilightModule.mPhotoBuffer.array()).sendToTarget();
                        ambilightModule.playCameraSound(0);
                    }
                    AmbilightEngine ambilightEngine = (AmbilightEngine) message.obj;
                    int iPostProc = ambilightEngine.postProc();
                    Log.d(AmbilightModule.TAG, "on PostProc done.", new Object[0]);
                    if (iPostProc != 0 || ambilightModule == null || ambilightModule.mPhotoBuffer == null) {
                        ambilightModule.mPhotoBuffer = null;
                    } else {
                        ambilightModule.mHandler.obtainMessage(101).sendToTarget();
                        ambilightModule.handleDoneMsg(ambilightModule.mPhotoBuffer.array());
                    }
                    ambilightModule.mIsPrepareSaveTask = false;
                    ambilightEngine.destroy();
                    ambilightModule.mHandler.post(new RunnableC0609p2(2));
                    return;
                }
                return;
            }
            AmbilightModule ambilightModule2 = this.b.get();
            Image image = (Image) message.obj;
            if (!this.f15549a || ambilightModule2 == null) {
                image.close();
                return;
            }
            ByteBuffer buffer = image.getPlanes()[0].getBuffer();
            ByteBuffer buffer2 = C3594c.f29864j ? image.getPlanes()[1].getBuffer() : null;
            Log.d(AmbilightModule.TAG, "handleMessage timestamp: " + image.getTimestamp() + ", initedData: " + ambilightModule2.mAmbilightEngineInitedData, new Object[0]);
            if (!ambilightModule2.mAmbilightEngineInitedData) {
                Log.d(AmbilightModule.TAG, "stride: " + image.getPlanes()[0].getRowStride(), new Object[0]);
                ambilightModule2.mAmbilightEngine.initData(image.getPlanes()[0].getRowStride());
                ambilightModule2.mAmbilightEngineInitedData = true;
            }
            ambilightModule2.mAmbilightEngine.prepareData(buffer, buffer2, null);
            if (ambilightModule2.mAmbilightEngine.frameProc() == 0) {
                ambilightModule2.mHandler.obtainMessage(100).sendToTarget();
            }
            synchronized (ambilightModule2.mRenderLock) {
                try {
                    if (ambilightModule2.frameNo <= 4) {
                        ambilightModule2.frameNo++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            image.close();
            ambilightModule2.mReleaseedCount.incrementAndGet();
            ambilightModule2.mAcquiredCount.get();
            ambilightModule2.mReleaseedCount.get();
        }
    }

    public static class f implements AbstractC0984a.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<AmbilightModule> f15550a;

        @Override // P5.AbstractC0984a.i
        public final void onPictureTakenFinished(boolean z4, long j10, int i10) {
            LogK.i(AmbilightModule.TAG, "onPictureBurstFinished success = " + z4);
        }

        @Override // P5.AbstractC0984a.i
        public final boolean onPictureTakenImageConsumed(Image image, TotalCaptureResult totalCaptureResult) {
            Float f10;
            LogK.v(AmbilightModule.TAG, "onPictureTaken>>image=" + image + ", captureResult=" + totalCaptureResult);
            AmbilightModule ambilightModule = this.f15550a.get();
            if (image != null) {
                if (ambilightModule == null) {
                    image.close();
                } else if (totalCaptureResult == null || ambilightModule.mSceneMode != 5 || (f10 = (Float) totalCaptureResult.get(CaptureResult.LENS_FOCUS_DISTANCE)) == null || f10.floatValue() <= 0.15d || ambilightModule.mDropFrameCount >= 5) {
                    ambilightModule.mReceivedPicturesCount++;
                    if (totalCaptureResult != null) {
                        ambilightModule.mCaptureResult = totalCaptureResult;
                    }
                    if (!ambilightModule.mIsShooting) {
                        image.close();
                    } else if (ambilightModule.mAcquiredCount.get() - ambilightModule.mReleaseedCount.get() > 4) {
                        image.close();
                        ambilightModule.mDropCount++;
                        if (ambilightModule.mInDebugMode) {
                            ambilightModule.mHandler.obtainMessage(103, "L: " + ambilightModule.mDropCount).sendToTarget();
                        }
                        Log.e(AmbilightModule.TAG, "Proc is busy, drop this frame, All drop count:" + ambilightModule.mDropCount, new Object[0]);
                    } else {
                        ambilightModule.mAcquiredCount.incrementAndGet();
                        if (ambilightModule.mBackgroundHandler != null) {
                            image.setTimestamp(ambilightModule.mReceivedPicturesCount);
                            if (!ambilightModule.mBackgroundHandler.sendMessage(ambilightModule.mBackgroundHandler.obtainMessage(0, image))) {
                                image.close();
                            }
                        } else {
                            image.close();
                        }
                    }
                } else {
                    Log.d(AmbilightModule.TAG, "Focus does not reach infinity : " + f10, new Object[0]);
                    ambilightModule.mDropFrameCount = ambilightModule.mDropFrameCount + 1;
                    image.close();
                }
            }
            return true;
        }
    }

    public static class g extends AsyncTask<Void, Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f15551a;
        public final CaptureResult b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.constraintlayout.core.state.a f15552c;
        public final byte[] d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f15553f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f15554g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final WeakReference<AmbilightModule> f15555h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f15556i = System.currentTimeMillis();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f15557j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public C2808a f15558k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final SimpleArrayMap<Float, Float> f15559l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final float f15560m;

        public g(@Nullable AmbilightModule ambilightModule, byte[] bArr, long j10, androidx.constraintlayout.core.state.a aVar) {
            this.d = bArr;
            this.e = ambilightModule.mAmbilightWidth;
            this.f15553f = ambilightModule.mAmbilightHeight;
            this.f15554g = ambilightModule.mJpegRotation;
            this.f15552c = aVar;
            this.b = ambilightModule.mCaptureResult;
            this.f15555h = new WeakReference<>(ambilightModule);
            this.f15551a = j10;
            D5.b.a().getClass();
            this.f15557j = D5.b.b();
            this.f15559l = ((f0.P) Z.a.i().v(f0.P.class)).b;
            this.f15560m = ambilightModule.mFocalLength35mmFromPreviewMeta;
        }

        public final byte[] a(C2347b c2347b, byte[] bArr, Location location, short s9) throws IOException {
            StringBuilder sbG = Mf.f.g(s9, "appendExif(): focalLength35mm: ", ", mWidth: ");
            sbG.append(this.e);
            sbG.append(", mHeight: ");
            sbG.append(this.f15553f);
            sbG.append(", mOrientation: ");
            sbG.append(this.f15554g);
            sbG.append(", mDateTakenTime: ");
            long j10 = this.f15556i;
            sbG.append(j10);
            sbG.append(", mCaptureTime: ");
            long j11 = this.f15551a;
            sbG.append(j11);
            sbG.append(", mCaptureResult: ");
            CaptureResult captureResult = this.b;
            sbG.append(captureResult);
            Log.i(AmbilightModule.TAG, sbG.toString(), new Object[0]);
            C2877d.a aVarH = C2877d.h(c2347b, bArr);
            aVarH.b(this.f15554g, this.e, this.f15553f);
            aVarH.f23530c = j10 - j11;
            aVarH.f23535j = location;
            aVarH.a(captureResult);
            aVarH.d = j11;
            aVarH.f23542q = s9;
            Boolean bool = Boolean.TRUE;
            aVarH.f23540o = bool;
            aVarH.f23541p = bool;
            aVarH.f23545t = false;
            aVarH.f23546u = 187;
            aVarH.f23537l = Jg.i.k();
            C2347b c2347bC = aVarH.c();
            r9.f fVar = null;
            if (this.f15558k != null) {
                com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
                n9.I i10 = bVarA != null ? bVarA.f18248f : null;
                String strM = i10 != null ? i10.m() : null;
                boolean z4 = (i10 == null || i10.q() == null || !i10.q().booleanValue()) ? false : true;
                r9.f fVar2 = new r9.f(c2347bC, bArr);
                C2808a c2808a = this.f15558k;
                fVar2.c(c2808a.f23027c, true, c2808a.f23038p, c2808a.f23039q, strM != null && ("location_latlng_switch".equals(strM) || "location_latlng".equals(strM)), z4, !this.f15558k.f23040r, false);
                fVar = fVar2;
            }
            if (fVar != null) {
                return fVar.i().b;
            }
            Log.d(AmbilightModule.TAG, "xmpMetaUtil is null", new Object[0]);
            return bArr;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object[]] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.AsyncTask
        public final Integer doInBackground(Void[] voidArr) {
            long jLongValue;
            WeakReference<AmbilightModule> weakReference;
            String str;
            ja.f fVar;
            byte[] bArrF;
            SimpleArrayMap<Float, Float> simpleArrayMap;
            float fFloatValue;
            float fFloatValue2;
            R2 r2R = com.android.camera.data.data.h.r();
            float f10 = this.f15560m;
            WeakReference<AmbilightModule> weakReference2 = this.f15555h;
            if (f10 <= 0.0f) {
                float fZ = Ag.a.z(com.android.camera.data.data.h.J(weakReference2.get().getModuleIndex()));
                int i10 = 0;
                while (true) {
                    simpleArrayMap = this.f15559l;
                    if (i10 >= simpleArrayMap.size()) {
                        fFloatValue = 0.0f;
                        fFloatValue2 = 0.0f;
                        break;
                    }
                    if (i10 == simpleArrayMap.size() - 1 || (fZ >= simpleArrayMap.valueAt(i10).floatValue() && fZ < simpleArrayMap.valueAt(i10 + 1).floatValue())) {
                        break;
                    }
                    i10++;
                }
                fFloatValue2 = simpleArrayMap.valueAt(i10).floatValue();
                fFloatValue = simpleArrayMap.keyAt(i10).floatValue();
                f10 = fFloatValue2 != 0.0f ? (fZ / fFloatValue2) * fFloatValue : 0.0f;
            }
            short sRound = (short) Math.round(f10);
            Location locationC = q3.b.j().f27599a.c();
            byte[] bArr = this.d;
            int i11 = r2R.f146a;
            if (this.f15557j) {
                CaptureResult captureResult = this.b;
                if (captureResult == null) {
                    weakReference = weakReference2;
                    str = AmbilightModule.TAG;
                    bArrF = null;
                } else {
                    long j10 = this.f15551a;
                    if (j10 > 0) {
                        long jRound = Math.round(j10 / 1000.0f);
                        boolean z4 = C2972a.f24138a;
                        jLongValue = jRound * 1000000000;
                    } else {
                        jLongValue = ((Long) captureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME)).longValue();
                    }
                    List<String> list = P5.M.f6804a;
                    Integer num = (Integer) d6.K.j(captureResult, d6.I.f20783c1, 47806);
                    int iIntValue = num == null ? 0 : num.intValue();
                    if (iIntValue == 0) {
                        Integer num2 = (Integer) captureResult.get(CaptureResult.SENSOR_SENSITIVITY);
                        Integer num3 = (Integer) captureResult.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
                        iIntValue = num2 != null ? num2.intValue() : 0;
                        if (num3 != null) {
                            iIntValue = (num3.intValue() / 100) * iIntValue;
                        }
                    }
                    float fFloatValue3 = ((Float) captureResult.get(CaptureResult.LENS_APERTURE)).floatValue();
                    C2844b c2844b = C2844b.a.f23291a;
                    byte[] bArrB = c2844b.b(((this.e * this.f15553f) * 3) / 2);
                    weakReference = weakReference2;
                    YuvUtils.NV21ToI420(bArr, bArrB, this.e, this.f15553f);
                    Log.d(AmbilightModule.TAG, "processCvWatermark: orientation=" + this.f15554g, new Object[0]);
                    String strA = C0550d3.a(j10);
                    C2972a.a(strA, "ambilight_origin", bArrB, this.e, this.f15553f);
                    boolean zE = C1345e.e(Global.getApplication());
                    String strB = C1345e.b(Global.getApplication(), locationC);
                    int i12 = this.e;
                    str = AmbilightModule.TAG;
                    C2808a c2808a = new C2808a(new ja.f(bArrB, i12, this.f15553f), this.f15554g);
                    c2808a.f23028f = sRound;
                    c2808a.f23029g = fFloatValue3;
                    c2808a.f23030h = jLongValue;
                    c2808a.f23031i = Hg.g.n(iIntValue);
                    C3012E c3012e = C3012E.f26691a;
                    c2808a.f23026a = C3012E.d();
                    c2808a.f23033k = locationC;
                    c2808a.f23034l = strB;
                    c2808a.f23035m = zE;
                    c2808a.f23032j = this.f15556i;
                    D5.b.a().getClass();
                    D5.b.c();
                    com.android.camera.data.data.o.G();
                    boolean z7 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.o();
                    c2808a.f23037o = strA;
                    com.android.camera.data.data.o.z();
                    c2808a.f23040r = com.android.camera.data.data.o.p0();
                    c2808a.f23036n = Jg.i.k();
                    if (L9.r.a()) {
                        fVar = D5.b.a().h(c2808a, true, i11);
                        this.f15554g = 0;
                        this.e = fVar.b;
                        this.f15553f = fVar.f23048c;
                        this.f15558k = c2808a;
                    } else {
                        fVar = new ja.f(bArrB, this.e, this.f15553f);
                    }
                    int i13 = fVar.f23048c;
                    byte[] bArr2 = fVar.f23047a;
                    C2972a.a(strA, "ambilight_final", bArr2, fVar.b, i13);
                    if (fVar.d == 0) {
                        byte[] bArrA = fVar.a(i11);
                        c2844b.c(bArr2);
                        bArrF = bArrA;
                    } else {
                        bArrF = bArr2;
                    }
                }
            } else {
                bArrF = r9.e.f(bArr, this.e, this.f15553f, i11);
                weakReference = weakReference2;
                str = AmbilightModule.TAG;
            }
            if (bArrF == null) {
                Log.w(str, "jpegData is null, can't save", new Object[0]);
                return null;
            }
            String str2 = str;
            C2347b c2347bC = C2346a.c(bArrF);
            try {
                if (L9.r.a()) {
                    com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
                    C1345e.f(C2972a.d(locationC), C1345e.b(Global.getApplication(), locationC), C1345e.e(Global.getApplication()));
                    if (bVarA != null && bVarA.w().length > 0) {
                        c2347bC.T(bVarA.w());
                    }
                }
                byte[] bArrA2 = a(c2347bC, bArrF, locationC, sRound);
                if (weakReference.get() == null) {
                    return null;
                }
                Size size = new Size(this.e, this.f15553f);
                P9.o oVar = new P9.o(null, System.currentTimeMillis(), this.f15556i, 0, 12);
                oVar.a(0, bArrA2);
                oVar.f7789r0.b = c2347bC;
                P9.p pVar = new P9.p();
                pVar.f7806C = "";
                R2 r22 = R2.NORMAL;
                pVar.f7819Q = 87;
                pVar.f7828Z = false;
                pVar.f7830a0 = (byte) 0;
                pVar.f7831b0 = false;
                pVar.f7842i = size;
                pVar.f7844j = size;
                pVar.f7812I = size;
                pVar.f7813J = 256;
                boolean zN0 = com.android.camera.data.data.h.n0();
                boolean z10 = com.android.camera.data.data.h.m0() && com.android.camera.data.data.h.Y0();
                ec.e eVarH = com.android.camera.data.data.o.h(z10);
                ec.e eVarW = com.android.camera.data.data.o.w(z10);
                if (Xb.I.b(Global.getApplication())) {
                    eVarH = ec.e.a(eVarH);
                    eVarW = ec.e.a(eVarW);
                }
                ec.b bVar = new ec.b(false);
                bVar.f21664c = !Xb.I.b(Global.getContext());
                bVar.d = zN0 ? com.android.camera.data.data.o.g() : "";
                bVar.e = eVarH;
                bVar.f21665f = eVarW;
                pVar.f7832c = com.android.camera.data.data.h.n0();
                pVar.e = com.android.camera.data.data.o.s0();
                pVar.f7836f = Z.a.f().i("pref_westcoast_watermark_figure", 1);
                pVar.f7862w = this.f15554g;
                pVar.f7863x = !Xb.I.b(Global.getContext());
                pVar.f7819Q = com.android.camera.data.data.h.r().f146a;
                pVar.f7852n = P0.d.f6481y;
                int i14 = P0.d.f6479w;
                pVar.f7848l = i14;
                pVar.f7854o = P0.d.f6464V;
                pVar.f7855p = P0.d.f6465W;
                pVar.f7856q = P0.d.f6466Y;
                pVar.f7857r = 0;
                pVar.f7858s = 0;
                pVar.f7859t = 0;
                pVar.f7809F = com.android.camera.data.data.h.Y0() ? E2.x.j() : null;
                pVar.f7818P = bVar;
                v9.f pictureInfo = weakReference.get().getPictureInfo();
                pictureInfo.f29228y = weakReference.get().getModuleIndex();
                pVar.f7815M = pictureInfo;
                pVar.f7853n0 = r9.d.b();
                oVar.f7788r = pVar;
                oVar.l(EffectController.q().c());
                oVar.m(EffectController.q().x(false, pVar.a()) || pVar.f7848l != i14);
                oVar.f7734C = true;
                weakReference.get().getModuleCallback().L2().p(oVar, null, null, null, null);
                return null;
            } catch (IOException e) {
                Log.w(str2, A.X.h(e, new StringBuilder("create ExifInterface error, ")), new Object[0]);
                return null;
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // android.os.AsyncTask
        public final void onPostExecute(Integer num) {
            super.onPostExecute(num);
            androidx.constraintlayout.core.state.a aVar = this.f15552c;
            if (aVar != null) {
                ((AmbilightModule) aVar.f11015a).lambda$startSaveTask$12();
            }
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            super.onPreExecute();
            Log.w(AmbilightModule.TAG, "onPreExecute", new Object[0]);
        }
    }

    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f15561a;
        public ContentValues b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Uri f15562c;
    }

    private void ambilightEngineInit() {
        startCpuBoost(3);
        this.mAmbilightEngine.init(AmbilightEngine.getEngineModeByScene(this.mSceneMode), this.mAmbilightWidth, this.mAmbilightHeight, this.mTripodMode);
        if (this.mPhotoBuffer == null) {
            this.mPhotoBuffer = ByteBuffer.allocateDirect(((this.mAmbilightWidth * this.mAmbilightHeight) * 3) / 2);
        }
        this.mAmbilightEngine.prepare(this.mPhotoBuffer, this.mPhotoBuffer.arrayOffset());
        if (this.mZoom != 1.0f) {
            AmbilightEngine ambilightEngine = this.mAmbilightEngine;
            Rect rect = this.mCropRegion;
            ambilightEngine.setZoomRoi(rect.left, rect.top, rect.right, rect.bottom);
        }
        this.mPreviewWidth = this.mAmbilightEngine.getPreviewWidth();
        this.mPreviewHeight = this.mAmbilightEngine.getPreviewHeight();
        Log.d(TAG, "update preview size [%d, %d]", Integer.valueOf(this.mPreviewWidth), Integer.valueOf(this.mPreviewHeight));
        if (this.mSceneMode == 3) {
            int i10 = this.mJpegRotation;
            if (i10 == 0 || i10 == 180) {
                this.mAmbilightEngine.setFlipMode(1);
            } else {
                this.mAmbilightEngine.setFlipMode(2);
            }
        }
        updateBuffers(this.mPreviewWidth * this.mPreviewHeight);
        this.mAcquiredCount.set(0);
        this.mReleaseedCount.set(0);
        this.mReceivedPicturesCount = 0;
    }

    private void clearBuffer() {
        ByteBuffer byteBuffer = this.mYBuffer;
        if (byteBuffer != null) {
            byteBuffer.clear();
            this.mUBuffer.clear();
            this.mVBuffer.clear();
        }
        this.mYBuffer = null;
        this.mUBuffer = null;
        this.mVBuffer = null;
        Se.b bVar = this.mImage;
        if (bVar != null) {
            b.a aVar = bVar.f8417c;
            aVar.f8418a = null;
            aVar.b = null;
            aVar.f8419c = null;
            this.mImage = null;
        }
    }

    private void doLaterReleaseIfNeed() {
        K k10 = this.mCallback;
        if (k10 == null || !k10.isActivityPaused()) {
            return;
        }
        this.mCallback.a1();
        this.mCallback.sf(this, true);
    }

    private long getLightTrackExposureTime() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        return C3594c.f29863i ? 500000000L : 333333333L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public v9.f getPictureInfo() {
        v9.f fVar = new v9.f();
        fVar.f(false);
        fVar.e(this.mOperatingMode);
        fVar.a();
        return fVar;
    }

    @StringRes
    private int getTipHint(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.G()) {
            return R.string.f0z;
        }
        if (this.mIsShooting) {
            return R.string.gox;
        }
        if (i10 == 3) {
            return R.string.f10;
        }
        if (i10 == 4) {
            return R.string.f13;
        }
        if (i10 != 5) {
            return 0;
        }
        return R.string.f11;
    }

    @JacocoIgnore(ignore = false, key = "!isSupportDepthFocus", type = 2)
    private void handleFocusStateChange(FocusTask focusTask) {
        String str = focusTask.d() ? "onAutoFocusMoving start" : null;
        if (C2797b.b && str != null) {
            Log.v(TAG, str);
        }
        if (this.mCameraManager.D() != 3 || focusTask.f15663a == 3) {
            this.mCameraManager.I0().p0(focusTask);
        }
    }

    private boolean isCannotGotoGallery() {
        return this.mModuleStateMgr.isPaused() || this.mModuleStateMgr.M() || this.mCameraManager.D() == 0 || isInCountDown();
    }

    private boolean isProcessingSaveTask() {
        g gVar = this.mSaveOutputImageTask;
        return (gVar == null || gVar.getStatus() == AsyncTask.Status.FINISHED) ? false : true;
    }

    private boolean isShootingTooShort() {
        if (!this.mIsInRendering) {
            return true;
        }
        synchronized (this.mRenderLock) {
            try {
                int i10 = this.mSceneMode;
                if ((i10 == 1 || i10 == 2 || i10 == 3) && this.frameNo <= 4) {
                    return true;
                }
                return SystemClock.elapsedRealtime() - this.mShootingStartTime < 600;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyFirstFrameArrived$15() {
        updatePreferenceTrampoline(95);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAmbilightShooting$4(c1 c1Var) {
        c1Var.setShow(true);
        c1Var.alertAiDetectTipHint(0, R.string.gox, -1L);
        c1Var.setRecordingTimeState(1, shouldHideTimeLabel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startSaveTask$12() {
        Log.d(TAG, "onSaveCompleted", new Object[0]);
        onSaveFinish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateAutoHibernationFirstRecordingTime$13(InterfaceC1070g interfaceC1070g) {
        interfaceC1070g.of(this.mRecordingTime, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateRecordingTimeStyle$11(boolean z4) {
        c1.impl().ifPresent(new C0734v0(z4, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateTips$6(e1 e1Var, int i10, c1 c1Var) {
        if (e1Var == null || e1Var.getTipsState("speech_shutter_desc")) {
            return;
        }
        if (i10 == 3 || i10 == 4 || i10 == 5) {
            c1Var.alertAiDetectTipHint(0, getTipHint(i10), -1L);
        } else if (c1Var.isCurrentRecommendTipText(R.string.f11) || c1Var.isCurrentRecommendTipText(R.string.f13) || c1Var.isCurrentRecommendTipText(R.string.f10) || c1Var.isCurrentRecommendTipText(R.string.f0z)) {
            c1Var.alertAiDetectTipHint(8, 0, -1L);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    private boolean needAutoHibernationScene() {
        int i10 = this.mSceneMode;
        return i10 == 1 || i10 == 2 || i10 == 3 || i10 == 5;
    }

    private void onAmbilightPreviewAvailable() {
        O0 o0A = O0.a();
        if (o0A == null || !shouldDisableStopButton()) {
            return;
        }
        o0A.onResume();
    }

    private void onSaveFinish() {
        LogK.i(TAG, "onSaveFinish E");
        stopCpuBoost();
        updateRecordingTimeStyle(true);
        doLaterReleaseIfNeed();
        Log.d(TAG, A.M.e(System.currentTimeMillis() - this.mCaptureStopTime, "ms", new StringBuilder("Photo generation cost = ")), new Object[0]);
    }

    private void registerSensorListener() {
        if (this.mIsRegisterSensorListener) {
            return;
        }
        this.mIsRegisterSensorListener = true;
        this.mCallback.zh().n(this.mSensorStateListener);
    }

    private boolean shouldHideTimeLabel() {
        return this.mSceneMode == 0 || (C0998h.s1(this.mCameraManager.getCapabilities()) && this.mSceneMode == 4);
    }

    private void startAmbilightShooting() {
        this.mRequestStartTime = System.currentTimeMillis();
        this.prevOutputPTSUs = 0L;
        if (this.mSceneMode == 5) {
            startVideoRecording();
        }
        lockScreenOrientation(true);
        c1.impl().ifPresent(new K0(this, 13));
        e1.impl().ifPresent(new com.android.camera.features.mode.capture.i(8));
        updateSpeechShutter(false);
        if (this.mInDebugMode) {
            this.mHandler.obtainMessage(103, "").sendToTarget();
        }
        this.mJpegRotation = Ag.c.u(this.mCameraManager.G0(), ((C3305a) this.mAppStateMgr).f28147c, 90);
        LogK.i(TAG, "startAmbilightShooting mJpegRotation = " + this.mJpegRotation);
        if (this.mSceneMode != 4) {
            ambilightEngineInit();
        }
        this.mIsShooting = true;
        this.mAmbilightEngineInitedData = false;
        updateExposureParameters();
        updateAutoAeParameters(false);
        this.mCameraManager.N().I(0);
        Log.d(TAG, "focus distance:" + this.mFocusDistance, new Object[0]);
        int i10 = this.mSceneMode;
        if (i10 == 4 || i10 == 5) {
            this.mCameraManager.N().H(0.0f);
        } else {
            this.mCameraManager.N().H(this.mFocusDistance);
        }
        this.mCameraManager.N().f6521a.f6653a = q3.b.j().f27599a.c();
        P5.H h10 = this.mCameraManager.N().f6521a;
        if (!h10.f6719o1) {
            h10.f6719o1 = true;
        }
        if (this.mIso != 0 && this.mCameraManager.O()) {
            this.mCameraManager.N().i(true);
        }
        this.mFocalLength35mmFromPreviewMeta = 0.0f;
        if (a4.c.impl().map(new C0627t1(13)).orElse(null) != null && this.mCameraManager.r() != null) {
            this.mFocalLength35mmFromPreviewMeta = P5.M.c(this.mCameraManager.r().A());
        }
        if (this.mSceneMode == 4) {
            this.mCameraManager.r().o1(new b(), null, null);
        } else {
            this.mCameraManager.N().N(true);
            this.mCameraManager.N().D(isZslPreferred());
            P5.G gN = this.mCameraManager.N();
            gN.getClass();
            Log.v("CameraConfigManager", "setZoomRatioForCapture(): 1.0");
            gN.f6521a.f(1.0f);
            this.mCameraManager.N().W(12);
            this.mCameraManager.N().f6521a.f6725p2 = this.mIso == 0 && !(C0998h.s1(this.mCameraManager.getCapabilities()) && this.mSceneMode == 5);
            f fVar = new f();
            fVar.f15550a = new WeakReference<>(this);
            this.mCameraManager.r().o1(fVar, null, null);
        }
        O0 o0A = O0.a();
        if (o0A != null) {
            if (C0998h.s1(this.mCameraManager.getCapabilities()) && this.mSceneMode == 4 && this.mExposureTime == 0) {
                Handler handler = this.mHandler;
                handler.sendMessageDelayed(handler.obtainMessage(108, 30000000000L), 600L);
            } else {
                this.mIsPrepared = true;
                o0A.le(this);
                o0A.onStart();
                Log.d(TAG, "startAmbilightShooting, record state start.", new Object[0]);
            }
        }
        keepScreenOn();
        trackGeneralInfo(false, null, false, 0, Boolean.FALSE);
        AutoLockManager.a().c();
        e eVar = this.mBackgroundHandler;
        if (eVar != null) {
            eVar.obtainMessage(2, this.mAmbilightEngine).sendToTarget();
        }
        keepAutoHibernation();
    }

    private void startBackgroundThread() {
        HandlerThread handlerThread = new HandlerThread("AmbilightBackground");
        this.mBackgroundThread = handlerThread;
        handlerThread.start();
        this.mBackgroundHandler = new e(this.mBackgroundThread.getLooper(), this);
    }

    @JacocoIgnore(ignore = false, key = "enableAmbilightCPUBoost", type = 0)
    private void startCpuBoost(int i10) {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.k()) {
            this.mBoostHandle = P9.c.b().f(5000, i10);
        }
    }

    private void startPreviewSession() {
        LogK.i(TAG, "startPreviewSession");
        if (this.mCameraManager.r() == null) {
            Log.e(TAG, "startPreview: camera has been closed", new Object[0]);
            return;
        }
        int i10 = this.mSceneMode;
        if (i10 == 4 || i10 == 5) {
            this.mCameraManager.N().J(new Range<>(0, 30));
        }
        this.mCameraManager.r().D0(this);
        this.mCameraManager.N().R(this.mCameraManager.L());
        this.mCameraManager.r().v0(this.mCameraManager.L());
        this.mCameraManager.r().O0(this.mCameraManager.o0());
        this.mCameraManager.r().N0(6);
        this.mCameraManager.r().M0(35);
        this.mModuleStateMgr.n(this.mCallback.h0());
        this.mCameraManager.r().d1(this.mCallback.getSurfaceTexture().a(), 0, null, this.mOperatingMode, false, this);
    }

    @UiThread
    private void startSaveTask(byte[] bArr) {
        Log.v(TAG, "startSaveTask stitchResult ");
        keepScreenOnAwhile();
        long j10 = this.mCaptureStopTime - this.mCaptureStartTime;
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_ambilight";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        int i10 = this.mSceneMode;
        C3305a c3305a = (C3305a) this.mAppStateMgr;
        iVar.a(new C4.a(i10, j10, c3305a.e, c3305a.f28149g, false));
        iVar.d();
        if (this.mSceneMode == 4) {
            j10 = 0;
        }
        g gVar2 = new g(this, bArr, j10, new androidx.constraintlayout.core.state.a(this));
        this.mSaveOutputImageTask = gVar2;
        gVar2.execute(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopAmbilightShooting() {
        C3407c c3407c;
        if (this.mCameraManager.r() == null) {
            return;
        }
        lockScreenOrientation(false);
        updateSpeechShutter(true);
        this.mCaptureStopTime = System.currentTimeMillis();
        if (!this.mIsShooting) {
            Log.w(TAG, "stopAmbilightShooting return, is not shooting", new Object[0]);
            return;
        }
        c1.impl().ifPresent(new V1.v(17));
        LogK.i(TAG, "stopAmbilightShooting");
        if (this.mMediaRecorderRecording && (c3407c = this.mLiveMediaRecorder) != null) {
            this.mSkipSaveVideo = this.mCaptureStopTime - this.mCaptureStartTime < 1800000;
            u3.f fVar = c3407c.b;
            if (fVar != null) {
                fVar.d();
            }
            C3407c.a aVar = c3407c.f28691l;
            if (aVar != null) {
                aVar.onStop();
            }
        }
        this.mMediaRecorderRecording = false;
        this.mIsShooting = false;
        if (this.mSceneMode == 4 || this.mBackgroundHandler == null) {
            this.mPhotoBuffer = null;
        } else {
            this.mIsPrepareSaveTask = true;
            this.mBackgroundHandler.sendMessageAtTime(this.mBackgroundHandler.obtainMessage(1, this.mAmbilightEngine), 0L);
        }
        this.mCameraManager.r().e();
        O0 o0A = O0.a();
        if (o0A == null) {
            Log.w(TAG, "onPreExecute recordState is null", new Object[0]);
            return;
        }
        o0A.onFinish();
        o0A.B2(3);
        this.mCallback.ac(StartControl.create(187).setViewConfigType(2).setNeedBlurAnimation(true));
        if (((C3305a) this.mAppStateMgr).e) {
            exitAutoHibernation();
        }
    }

    @JacocoForceIgnore
    private void stopBackgroundThread() {
        HandlerThread handlerThread = this.mBackgroundThread;
        if (handlerThread == null) {
            return;
        }
        handlerThread.quitSafely();
        try {
            this.mBackgroundThread.join();
        } catch (InterruptedException unused) {
            Log.e(TAG, "thread interrupted!", new Object[0]);
        }
        this.mBackgroundThread = null;
        this.mBackgroundHandler = null;
    }

    @JacocoIgnore(ignore = false, key = "enableAmbilightCPUBoost", type = 0)
    private void stopCpuBoost() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.k()) {
            P9.c.b().i(this.mBoostHandle);
        }
    }

    private void takeShot() {
        this.mCallback.U7();
        if (l4.C.q()) {
            O0 o0A = O0.a();
            if (o0A != null) {
                o0A.Ye();
            }
            Log.w(TAG, "onShutterButtonClick return, isLowStorageAtLastPoint", new Object[0]);
            return;
        }
        this.mCaptureStartTime = System.currentTimeMillis();
        this.mShootingStartTime = SystemClock.elapsedRealtime();
        this.mRecordingStartTime = SystemClock.uptimeMillis();
        startAmbilightShooting();
        updateRecordingTimeStyle(false);
        updateRecordingTime();
    }

    private void unregisterSensor() {
        if (com.android.camera.data.data.o.K()) {
            this.mCallback.zh().j(false);
        }
        if (this.mIsRegisterSensorListener) {
            this.mIsRegisterSensorListener = false;
            this.mCallback.zh().n(null);
        }
    }

    private void updateASD() {
        this.mCameraManager.F0(true);
    }

    private boolean updateAutoAeParameters(boolean z4) {
        int iE = this.mInDebugMode ? Wb.f.e("ambi_auto_ae_target", 40) : 40;
        int i10 = this.mSceneMode;
        boolean z7 = true;
        if (i10 == 4) {
            this.mCameraManager.N().l(C3594c.f29863i ? 3 : 1);
            P5.G gN = this.mCameraManager.N();
            if (z4) {
                iE = 0;
            }
            gN.m(iE);
        } else if (i10 == 5) {
            this.mCameraManager.N().l(C3594c.f29863i ? 4 : 2);
            P5.G gN2 = this.mCameraManager.N();
            if (z4) {
                iE = 0;
            }
            gN2.m(iE);
        } else {
            if (i10 == 2) {
                this.mCameraManager.N().l(5);
            } else {
                this.mCameraManager.N().l(0);
            }
            z7 = false;
        }
        P5.G gN3 = this.mCameraManager.N();
        int engineModeByScene = AmbilightEngine.getEngineModeByScene(this.mSceneMode);
        gN3.getClass();
        Log.d("CameraConfigManager", "setAmbilightMode: " + engineModeByScene, new Object[0]);
        gN3.f6521a.f6554B1 = engineModeByScene;
        gN3.c().ifPresent(new C1031y(gN3, 3));
        return z7;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023 A[PHI: r4
      0x0023: PHI (r4v1 int) = (r4v0 int), (r4v4 int), (r4v6 int), (r4v8 int) binds: [B:3:0x0011, B:7:0x0017, B:24:0x0059, B:13:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void updateExposureParameters() {
        float fF1;
        long lightTrackExposureTime;
        this.mIso = 0;
        int i10 = this.mSceneMode;
        int i11 = 1;
        if (i10 != 0) {
            int i12 = 2;
            if (i10 != 1) {
                i11 = 3;
                if (i10 != 2) {
                    i12 = 4;
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 5) {
                                i11 = 0;
                            } else {
                                i12 = 6;
                                if (C0998h.s1(this.mCameraManager.getCapabilities())) {
                                    fF1 = 0.0f;
                                    lightTrackExposureTime = 0;
                                } else {
                                    lightTrackExposureTime = ((long) getDuration()) * 1000000;
                                    this.mIso = 800;
                                }
                            }
                        } else if (C0998h.s1(this.mCameraManager.getCapabilities())) {
                            i11 = 5;
                        } else {
                            lightTrackExposureTime = ((long) getDuration()) * 1000000;
                            this.mIso = 800;
                            i11 = 5;
                            fF1 = 0.0f;
                        }
                        fF1 = 0.0f;
                        lightTrackExposureTime = 0;
                    } else {
                        lightTrackExposureTime = getLightTrackExposureTime();
                        this.mIso = 50;
                    }
                    fF1 = 0.0f;
                } else {
                    fF1 = 0.0f;
                    lightTrackExposureTime = 0;
                }
            } else {
                boolean z4 = C3593b.f29847h;
                fF1 = C3593b.C0436b.f29857a.e.f1();
                lightTrackExposureTime = 50000000;
            }
            i11 = i12;
        }
        if (this.mInDebugMode) {
            String strA = Wb.f.a("ambi_ev_" + i11);
            if (!TextUtils.isEmpty(strA)) {
                try {
                    fF1 = Float.parseFloat(strA);
                    LogK.i(TAG, "set ev:" + fF1);
                } catch (NumberFormatException unused) {
                    LogK.e(TAG, "wrong ev:" + strA);
                }
            }
            int iE = Wb.f.e("ambi_fps_" + i11, -1);
            i = iE != -1 ? iE : 0;
            int iE2 = Wb.f.e("ambi_ms_" + i11, -1);
            if (iE2 != -1) {
                lightTrackExposureTime = ((long) iE2) * 1000000;
            }
            int iE3 = Wb.f.e("ambi_iso_" + i11, -1);
            if (iE3 != -1) {
                this.mIso = iE3;
            }
        }
        if (fF1 != 0.0f) {
            Rational rationalU = this.mCameraManager.getCapabilities().u();
            this.mCameraManager.N().E((int) ((fF1 * rationalU.getDenominator()) / rationalU.getNumerator()));
        }
        if (this.mIso != 0) {
            this.mCameraManager.r().I0(this.mIso);
        }
        if (lightTrackExposureTime != 0) {
            this.mCameraManager.r().B0(lightTrackExposureTime);
        }
        if (i != 0) {
            boolean z7 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            c3593b.getClass();
            if (C3594c.f29863i || c3593b.e.t6()) {
                this.mCameraManager.N().J(new Range<>(5, Integer.valueOf(i)));
            }
        }
    }

    private void updateFocusMode() {
        this.mCameraManager.a0(this.mCameraManager.I0().a0(getFocusMode()));
    }

    private void updateOis() {
        this.mCameraManager.r0();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void updatePictureAndPreviewSize() {
        Size size;
        C0996g capabilities = this.mCameraManager.getCapabilities();
        List<Size> listB0 = capabilities.b0(35, capabilities.b);
        boolean z4 = C3593b.f29847h;
        String strO = C3593b.C0436b.f29857a.e.o();
        if (!TextUtils.isEmpty(strO)) {
            Locale locale = Locale.ENGLISH;
            if (strO.toLowerCase(locale).contains(":")) {
                String[] strArrSplit = strO.toLowerCase(locale).split(":");
                if (strArrSplit.length > 1) {
                    String[] strArrSplit2 = strArrSplit[1].toLowerCase(locale).split("x");
                    size = strArrSplit2.length == 2 ? new Size(Integer.parseInt(strArrSplit2[0]), Integer.parseInt(strArrSplit2[1])) : null;
                }
            }
        }
        if (size == null) {
            size = new Size(4184, 3138);
        }
        C0649x3.g(listB0, 0, size.getWidth() * size.getHeight(), 187, this.mCameraManager.G0(), this.mCameraManager.getCapabilities());
        Size sizeC = C0649x3.c(this.mModuleIndex, C0649x3.f426a);
        C0996g capabilities2 = this.mCameraManager.getCapabilities();
        List listC0 = capabilities2.c0(capabilities2.b, SurfaceTexture.class);
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        interfaceC3314j.p0(C3470n.d(this.mModuleIndex, interfaceC3314j.G0(), listC0, com.android.camera.data.data.h.I(sizeC.getWidth(), sizeC.getHeight(), this.mCameraManager.getCapabilities()), null, false));
        this.mCameraManager.Y(sizeC);
        Log.d(TAG, "pictureSize= " + sizeC.getWidth() + "X" + sizeC.getHeight() + " previewSize=" + this.mCameraManager.L().getWidth() + "X" + this.mCameraManager.L().getHeight(), new Object[0]);
        if (this.mAmbilightEngine == null) {
            String strA = Wb.f.a(Constants$Properties.RO_PRODUCT_MOD_DEVICE);
            if (strA != null && strA.contains("_")) {
                strA = strA.split("_")[0];
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Global.getApplication().getFilesDir().getAbsolutePath());
            String str = File.separator;
            sb2.append(str);
            String string = sb2.toString();
            if (!C1113c.f(Global.getApplication(), N2.h(ALGO_XML_FOLDER_NAME, str, strA, str, ALGO_XML_FILENAME), string)) {
                C1113c.f(Global.getApplication(), A.Q.e(ALGO_XML_FOLDER_NAME, str, ALGO_XML_FILENAME), string);
            }
            this.mAmbilightEngine = new AmbilightEngine();
        }
        this.mAmbilightWidth = sizeC.getWidth();
        this.mAmbilightHeight = sizeC.getHeight();
        updateCameraScreenNailSize(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
    }

    private void updateRecordingTimeStyle(final boolean z4) {
        Bg.l.u(CameraSchedulers.sMainThreadScheduler, new Runnable() { // from class: com.android.camera.module.b
            @Override // java.lang.Runnable
            public final void run() {
                AmbilightModule.lambda$updateRecordingTimeStyle$11(z4);
            }
        });
    }

    @JacocoIgnore(ignore = false, key = "isSupportSpeechShutter", type = 0)
    private void updateSpeechShutter(boolean z4) {
        if (com.android.camera.data.data.o.d0(getModuleIndex())) {
            U0 u02 = (U0) g.a.f8386a.c(U0.class);
            if (u02 != null) {
                u02.Ia(z4);
            }
            InterfaceC1064d interfaceC1064dA = InterfaceC1064d.a();
            if (interfaceC1064dA != null) {
                interfaceC1064dA.Y8(z4, false);
            }
        }
    }

    @JacocoForceIgnore
    public void addSaveTask(Uri uri, String str, ContentValues contentValues) {
        contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        h hVar = new h();
        hVar.f15561a = str;
        hVar.b = contentValues;
        hVar.f15562c = uri;
        synchronized (this) {
            this.mPendingSaveTaskList.add(hVar);
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void appendModuleExternalASD(B3.b bVar) {
        super.appendModuleExternalASD(bVar);
        bVar.a(new C3.T());
        bVar.a(new C0783k());
        bVar.a(new C3.J());
    }

    @Override // A.S2
    public /* bridge */ /* synthetic */ boolean blockPreviewForPrepare() {
        return false;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean canDragOutSuspendButton() {
        return false;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // V3.InterfaceC1066e
    public boolean cancelCapture() {
        if (!this.mIsShooting) {
            return false;
        }
        if (isProcessingSaveTask()) {
            return true;
        }
        stopAmbilightShooting();
        return true;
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

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkDragBurstEnable(float f10, float f11, boolean z4) {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public boolean checkShutterCondition() {
        if (isBlockSnap() || isIgnoreTouchEvent()) {
            Log.w(TAG, "checkShutterCondition: blockSnap=" + isBlockSnap() + " ignoreTouchEvent=" + isIgnoreTouchEvent(), new Object[0]);
            return false;
        }
        if (l4.C.q()) {
            Log.w(TAG, "checkShutterCondition: low storage", new Object[0]);
            return false;
        }
        InterfaceC1072h interfaceC1072hA = InterfaceC1072h.a();
        if (interfaceC1072hA == null) {
            return true;
        }
        interfaceC1072hA.Ua();
        return true;
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkSnapClickValid() {
        return true;
    }

    @Override // com.android.camera.module.BaseModule
    public void closeCamera() {
        Log.d(TAG, "closeCamera: start", new Object[0]);
        K k10 = this.mCallback;
        if (k10 != null && k10.Cf() != null) {
            this.mCallback.Cf().D(null);
        }
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.F0(false);
            this.mCameraManager.r().l0();
            this.mCameraManager.r().D0(null);
            this.mCameraManager.r().b = null;
            this.mCameraManager.r().J0(null);
            this.mCameraManager.R0(null);
        }
        stopCpuBoost();
        Log.d(TAG, "closeCamera: end", new Object[0]);
    }

    @Override // com.android.camera.module.BaseModule
    public boolean consumePreference(int i10) {
        switch (i10) {
            case 1:
                updatePictureAndPreviewSize();
                return true;
            case 3:
                getCameraManager().F(false);
                return true;
            case 9:
                updateAntiBanding(com.android.camera.data.data.o.b());
                return true;
            case 12:
                setEvValue();
                return true;
            case 14:
                updateFocusMode();
                return true;
            case 19:
                updateAutoAeParameters(true);
                return true;
            case 20:
                updateOis();
                return true;
            case 24:
                getZoomManager().v2();
                return true;
            case 29:
                this.mCameraManager.V0();
                return true;
            case 55:
                updateModuleRelated();
                return true;
            case 59:
                updateOnTripMode();
                return true;
            case 70:
                updateASD();
                return true;
            case 95:
                initializeMetaDataCallback(this);
                return true;
            case 104:
                getApertureManager().s();
                return true;
            case 114:
                getExposureModeManager().m();
                return true;
            case 138:
                updateESPDisplay();
                return true;
            case 139:
                updateOpMode();
                return true;
            case 51966:
                updateSessionParams();
                return true;
            default:
                return super.consumePreference(i10);
        }
    }

    public void executeRelease() {
        C3407c c3407c = this.mLiveMediaRecorder;
        if (c3407c != null) {
            c3407c.g();
            c3407c.f();
        }
    }

    public void executeSaveTask(boolean z4) {
        synchronized (this) {
            try {
                C3407c c3407c = this.mLiveMediaRecorder;
                if (c3407c != null) {
                    c3407c.a(this.mSkipSaveVideo);
                }
                while (!this.mPendingSaveTaskList.isEmpty()) {
                    h hVarRemove = this.mPendingSaveTaskList.remove(0);
                    Log.d(TAG, "executeSaveTask: " + hVarRemove.f15561a, new Object[0]);
                    Location locationC = q3.b.j().f27599a.c();
                    if (locationC == null) {
                        locationC = q3.b.j().f27599a.e();
                    }
                    int iB = r9.d.b();
                    E.a aVar = new E.a();
                    aVar.f23509a = hVarRemove.f15562c;
                    aVar.f23474r = hVarRemove.f15561a;
                    aVar.f23476t = hVarRemove.b;
                    aVar.f23477u = true;
                    aVar.f23478v = false;
                    aVar.f23517l = locationC;
                    aVar.f23479w = iB;
                    aVar.f23475s = null;
                    aVar.f23480x = null;
                    this.mCallback.L2().e(aVar.a(), true);
                    Ib.i iVar = new Ib.i();
                    iVar.f3746a = "key_ambilight";
                    Ib.g gVar = new Ib.g();
                    gVar.f3742a = new LinkedHashMap();
                    gVar.b = new LinkedHashMap();
                    gVar.e = new LinkedHashMap();
                    iVar.b = gVar;
                    iVar.c("success", "attr_ambilight_generate_video");
                    iVar.d();
                    if (z4) {
                        break;
                    }
                }
                C3407c c3407c2 = this.mLiveMediaRecorder;
                if (c3407c2 != null) {
                    c3407c2.g();
                    c3407c2.f();
                }
                doLaterReleaseIfNeed();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public void exitAutoHibernation() {
        super.exitAutoHibernation();
        if (needAutoHibernationScene() && this.mIsShooting) {
            c1.impl().ifPresent(new P.a(18));
        }
    }

    public int getAmbilightHeight() {
        return this.mAmbilightHeight;
    }

    public int getAmbilightWidth() {
        return this.mAmbilightWidth;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public P.f getApertureManager() {
        if (this.mApertureManager == null) {
            this.mApertureManager = new d(this);
        }
        return this.mApertureManager;
    }

    @Override // V3.InterfaceC1066e
    public boolean getAutoFinish() {
        int i10 = this.mSceneMode;
        return i10 == 0 || i10 == 4;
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

    public Rect getCropRegion() {
        return this.mCropRegion;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getDismissPureBlurDelayTime() {
        return 0L;
    }

    @Override // V3.InterfaceC1066e
    public int getDuration() {
        int iE;
        int i10 = this.mSceneMode;
        if (i10 != 0) {
            if (i10 != 4) {
                if (i10 != 5) {
                    return 2000;
                }
                return X.d.b;
            }
            iE = C0998h.s1(this.mCameraManager.getCapabilities()) ? (int) (this.mExposureTime / 1000000) : 30000;
        } else if (!this.mInDebugMode || (iE = Wb.f.e("ambi_crowd_duration", -1)) == -1) {
            return 2000;
        }
        return iE;
    }

    @Override // com.android.camera.module.J
    public c1.o getModuleDeviceParam() {
        int i10 = this.mModuleIndex;
        int iG0 = this.mCameraManager.G0();
        int actualCameraId = this.mCameraManager.getActualCameraId();
        C0996g capabilities = this.mCameraManager.getCapabilities();
        c1.e eVar = new c1.e();
        eVar.f11615f = false;
        eVar.b = iG0;
        eVar.e = false;
        eVar.d = capabilities;
        eVar.f11627c = actualCameraId;
        eVar.f11626a = i10;
        return eVar;
    }

    public long getPTSUs() {
        long jNanoTime = System.nanoTime() / 1000;
        long j10 = this.prevOutputPTSUs;
        return jNanoTime < j10 ? jNanoTime + (j10 - jNanoTime) : jNanoTime;
    }

    @Override // V3.InterfaceC1066e
    @JacocoForceIgnore
    public boolean getPressAnimationEnabled() {
        return C0998h.s1(this.mCameraManager.getCapabilities()) && this.mSceneMode == 4;
    }

    @Override // A.S2
    public /* bridge */ /* synthetic */ int getProcessorType() {
        return 0;
    }

    @JacocoForceIgnore
    public int getSceneMode() {
        return this.mSceneMode;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // V3.InterfaceC1066e
    public boolean getTripodAsdEnable() {
        return false;
    }

    public float getZoom() {
        return this.mZoom;
    }

    public void handleDoneMsg(byte[] bArr) {
        if (bArr != null) {
            startSaveTask(bArr);
        } else {
            onSaveFinish();
        }
        this.mPhotoBuffer = null;
        if (this.mCallback.Cf() != null) {
            this.mCallback.Cf().D(null);
        }
    }

    public void handleFrameProcessDone() {
        synchronized (this.mRenderLock) {
            try {
                this.mAmbilightEngine.updatePreview(this.mYBuffer, this.mUBuffer, this.mVBuffer, this.mAmbilightRoi);
                AmbilightRoi ambilightRoi = this.mAmbilightRoi;
                updateTransform(ambilightRoi.xOffset, ambilightRoi.yOffset, this.mZoom * ambilightRoi.zoomRatio, ambilightRoi.xTrans, ambilightRoi.yTrans);
                K k10 = this.mCallback;
                if (k10 != null) {
                    k10.Cf().requestRender();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.android.camera.module.BaseModule
    public boolean handleMessage(int i10, @NonNull Message message) {
        if (i10 != 9) {
            if (i10 == 42) {
                updateRecordingTime();
            } else if (i10 == 65) {
                this.mHandler.sendEmptyMessageDelayed(66, 5000L);
                showAutoHibernationTip();
            } else if (i10 != 66) {
                switch (i10) {
                    case 100:
                        if (this.mIsShooting) {
                            handleFrameProcessDone();
                            if (!this.mIsInRendering) {
                                this.mCallback.B().f56A = C3294f.B(getDisplayRotation(), this.mCallback.B().e, C3294f.j());
                                this.mCallback.Cf().D(this);
                                onAmbilightPreviewAvailable();
                                this.mIsInRendering = true;
                            }
                        }
                        break;
                    case 101:
                        this.mIsInRendering = false;
                        break;
                    case 102:
                        playCameraSound(0);
                        C1439d.f().r();
                        stopAmbilightShooting();
                        handleDoneMsg((byte[]) message.obj);
                        this.mIsInRendering = false;
                        this.mReceivedImage = true;
                        break;
                    case 103:
                        InterfaceC1068f interfaceC1068f = (InterfaceC1068f) g.a.f8386a.c(InterfaceC1068f.class);
                        if (interfaceC1068f != null) {
                            interfaceC1068f.ka((String) message.obj);
                        }
                        break;
                    case 104:
                        if (!this.mIsShooting && !isBlockSnap()) {
                            takeShot();
                        }
                        break;
                    case 105:
                        closeCamera();
                        clearBuffer();
                        break;
                    case 106:
                        if (this.mIsInRendering) {
                            C1439d.f().r();
                        }
                        break;
                    case 107:
                    case 108:
                        this.mExposureTime = ((Long) message.obj).longValue();
                        O0 o0A = O0.a();
                        if (o0A != null && !this.mIsPrepared && !this.mReceivedImage) {
                            this.mIsPrepared = true;
                            o0A.le(this);
                            o0A.onStart();
                            Log.d(TAG, "check prepare or receive exposure time, record state start.", new Object[0]);
                        }
                        break;
                    case 109:
                        this.mLiveMediaRecorder.d((Q0.b) message.obj, this.mMediaRecorderRecording);
                        break;
                    default:
                        return super.handleMessage(i10, message);
                }
            } else {
                enterAutoHibernation();
            }
        } else if (this.mCallback.Cf() != null) {
            this.mCallback.Cf().D(null);
        }
        return true;
    }

    @Override // V3.R0, com.android.camera.module.J
    public boolean isDoingAction() {
        return this.mModuleStateMgr.isPaused() || this.mModuleStateMgr.M() || this.mCameraManager.D() == 0 || isInCountDown() || isProcessingSaveTask() || this.mIsPrepareSaveTask || this.mIsShooting;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isDolbyVisionPreview() {
        return false;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isDownCapturing() {
        return false;
    }

    @Override // A.S2
    public /* bridge */ /* synthetic */ boolean isGamutMappingSupported(@NonNull Ge.a aVar, @NonNull Ge.a aVar2) {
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

    public /* bridge */ /* synthetic */ boolean isNeedAuxDisplay() {
        return false;
    }

    @Override // A.S2
    public /* bridge */ /* synthetic */ boolean isNeedCopyPreviewFromExternal() {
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

    @Override // A.S2
    public boolean isProcessorReady() {
        return this.mHandler != null && this.mIsInRendering;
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
    public boolean isZoomEnabled() {
        return !this.mIsShooting && super.isZoomEnabled();
    }

    @Override // com.android.camera.module.BaseModule
    public boolean isZslPreferred() {
        return C3594c.f29863i;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void keepScreenOn() {
        this.mHandler.removeMessages(17);
        this.mHandler.removeMessages(3);
        getWindowOpt().ifPresent(new com.android.camera.features.mode.capture.j(9));
    }

    @Override // com.android.camera.module.BaseModule
    public boolean needFaceDetection() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoIgnore(ignore = false, key = "isSupportAfGridResults", type = 2)
    public boolean needShowAfGridView(boolean z4) {
        if (isRecording()) {
            return false;
        }
        return super.needShowAfGridView(z4);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void notifyFirstFrameArrived(int i10) {
        super.notifyFirstFrameArrived(i10);
        Bg.l.u(CameraSchedulers.sASDScheduler, new RunnableC0556f(this, 17));
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onActionPause() {
        if (this.mTimerBurst.isShooting() || Z.a.i().f21957x) {
            this.mTimerBurst.Qb();
        }
        if (isInCountDown()) {
            tryRemoveCountDownMessage();
        }
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onActionStop() {
        if (this.mTimerBurst.isShooting()) {
            this.mTimerBurst.Qb();
        }
        if (this.mIsShooting) {
            O0 o0A = O0.a();
            if (o0A != null) {
                o0A.onFinish();
            }
            stopAmbilightShooting();
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        this.mSceneMode = ((C1296f) Z.a.a().v(C1296f.class)).i(getModuleIndex());
        onCameraOpened();
        EffectController.q().L(P0.d.f6479w);
        if (this.mYuvAttribute == null) {
            this.mYuvAttribute = new Q0.a();
        }
        this.mYuvAttributeForVideo = new Q0.a();
        g4.c.a();
        this.mTripodMode = 0;
        Size size = null;
        this.mImagedata = null;
        this.mIsPrepared = false;
        this.mDropFrameCount = 0;
        boolean z4 = C3593b.f29847h;
        String strO = C3593b.C0436b.f29857a.e.o();
        if (!TextUtils.isEmpty(strO)) {
            Locale locale = Locale.ENGLISH;
            if (strO.toLowerCase(locale).contains(":")) {
                String[] strArrSplit = strO.toLowerCase(locale).split(":");
                if (strArrSplit.length == 3) {
                    String[] strArrSplit2 = strArrSplit[2].toLowerCase(locale).split("x");
                    if (strArrSplit2.length == 2) {
                        size = new Size(Integer.parseInt(strArrSplit2[0]), Integer.parseInt(strArrSplit2[1]));
                    }
                }
            }
        }
        if (size == null) {
            size = new Size(1440, 1920);
        }
        this.mVideoSize = size;
        startBackgroundThread();
        registerSensorListener();
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onBackPressed() {
        if (cancelCapture()) {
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
                onShutterButtonClick(this.mModuleStateMgr.t());
                this.mBroadcastIntent = null;
            }
        } else if ("com.android.camera.action.SPEECH_SHUTTER".equals(intent.getAction())) {
            Log.d(TAG, "on Receive speech shutter broadcast action intent", new Object[0]);
            if (((Boolean) InterfaceC1108z0.impl().map(new A.J(15)).orElse(Boolean.FALSE)).booleanValue()) {
                Log.w(TAG, "on Speech shutter: ingore caz mode changing", new Object[0]);
                return;
            } else if (!this.mIsShooting) {
                onShutterButtonClick(110);
            }
        }
        super.onBroadcastReceived(context, intent);
    }

    public void onCameraOpened() {
        LogK.i(TAG, "Ambilight Moduleon CameraOpened");
        initializeFocusManager();
        updatePreferenceTrampoline(X.j.f9990j);
        updatePreferenceTrampoline(20);
        startPreviewSession();
        updateAutoHibernation();
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onCameraPickerClicked(View view) {
        return false;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.S2
    public /* bridge */ /* synthetic */ boolean onDrawFrame(InterfaceC2342g interfaceC2342g, float[] fArr, Rect rect, C2341f c2341f, Size size) {
        return false;
    }

    @Override // F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ void onFocusSnapCanceled() {
    }

    @Override // P5.AbstractC0984a.f
    public void onFocusStateChanged(FocusTask focusTask) {
        if (this.mCameraManager.i0() && !isDeparted() && ((Boolean) InterfaceC1065d0.impl().map(new C0561g(21)).orElse(Boolean.FALSE)).booleanValue()) {
            int i10 = focusTask.f15663a;
            if (i10 == 1) {
                Log.v(TAG, String.format(Locale.ENGLISH, "FocusTime=%1$dms focused=%2$b", Long.valueOf(focusTask.c()), Boolean.valueOf(focusTask.d)));
                if (!this.mCameraManager.I0().G0() && this.mCameraManager.D() != 3) {
                    this.mCameraManager.j(1);
                }
                this.mCameraManager.I0().p0(focusTask);
                this.mCallback.zh().h();
                return;
            }
            if (i10 != 2) {
                return;
            }
            if (focusTask.d) {
                Log.v(TAG, String.format(Locale.ENGLISH, "AutoFocusTime=%1$dms focused=%2$b", Long.valueOf(focusTask.c()), Boolean.valueOf(focusTask.d)));
            }
            if (focusTask.f15666g) {
                return;
            }
            handleFocusStateChange(focusTask);
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void onInactive() {
        stopBackgroundThread();
        super.onInactive();
        unregisterSensor();
        resetScreenOn();
        this.mHandler.sendMessageAtFrontOfQueue(this.mHandler.obtainMessage(105));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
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
                            performKeyClicked(50, Global.getContext().getString(R.string.gc9), keyEvent, true);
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
    public void onPreviewLayoutChanged(Rect rect, int i10) {
        super.onPreviewLayoutChanged(rect, i10);
        if (this.mYuvAttribute == null) {
            this.mYuvAttribute = new Q0.a();
        }
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.o0()) {
            Q0.a aVar = this.mYuvAttribute;
            aVar.f7949c = 0;
            aVar.d = 0;
        } else {
            this.mTranslateX = this.mCallback.B().f71m;
            int i11 = this.mCallback.B().f72n;
            this.mTranslateY = i11;
            Q0.a aVar2 = this.mYuvAttribute;
            aVar2.f7949c = this.mTranslateX;
            aVar2.d = i11;
        }
    }

    @Override // P5.AbstractC0984a.d
    @JacocoForceIgnore
    public void onPreviewSessionClosed(CameraCaptureSession cameraCaptureSession) {
        LogK.i(TAG, "onPreviewSessionClosed");
    }

    @Override // P5.AbstractC0984a.d
    @JacocoForceIgnore
    public void onPreviewSessionFailed(CameraCaptureSession cameraCaptureSession) {
        LogK.e(TAG, "onPreviewSessionFailed");
        if (isTextureExpired() && this.mCallback.na()) {
            Log.d(TAG, "sessionFailed due to surfaceTexture expired, retry", new Object[0]);
        } else {
            this.mHandler.sendEmptyMessage(51);
        }
    }

    @Override // P5.AbstractC0984a.d
    public void onPreviewSessionSuccess(CameraCaptureSession cameraCaptureSession) {
        LogK.i(TAG, "onPreviewSessionSuccess");
        if (cameraCaptureSession == null || !this.mModuleStateMgr.w()) {
            return;
        }
        this.mHandler.sendEmptyMessage(9);
        this.mCameraManager.j(1);
        updatePreferenceInWorkThread(X.j.f9997q);
    }

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public void onReviewCancelClicked() {
    }

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public void onReviewDoneClicked() {
    }

    @Override // V3.InterfaceC1066e
    public void onSceneModeSelect(int i10, int i11) {
        StringBuilder sbG = Mf.f.g(i11, "onSceneModeSelect:", ", mSceneMode = ");
        sbG.append(this.mSceneMode);
        LogK.i(TAG, sbG.toString());
        if (i11 == this.mSceneMode) {
            return;
        }
        this.mSceneMode = i11;
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR != null) {
            if (abstractC0984aR.q() == null) {
                Log.w(TAG, "CaptureSession is null", new Object[0]);
                return;
            }
            abstractC0984aR.j0();
        }
        if (updateAutoAeParameters(true) && C3594c.f29864j) {
            this.mCameraManager.N().J(new Range<>(0, 30));
        }
        resumePreview();
        updateAutoHibernation();
    }

    @Override // V3.InterfaceC1066e
    @JacocoForceIgnore
    public void onShutterAnimationEnd() {
        if (this.mSceneMode == 0) {
            if (!isShootingTooShort()) {
                stopAmbilightShooting();
            } else {
                Log.w(TAG, "shooting is too short, ignore this animationEnd.", new Object[0]);
                this.mHandler.postDelayed(new E1(this, 16), getDuration());
            }
        }
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // V3.InterfaceC1088p
    public boolean onShutterButtonClick(int i10) {
        if (!this.mModuleStateMgr.isPaused() && this.mCameraManager.D() != 0 && !isIgnoreTouchEvent() && !this.mIsPrepareSaveTask && !isProcessingSaveTask()) {
            if (i10 == 110) {
                getActivityOpt().ifPresent(new V1.x(16));
                c1.impl().ifPresent(new Wc.a(14));
            }
            this.mModuleStateMgr.q(i10);
            LogU.i(TAG, "onShutterButtonClick " + this.mCameraManager.D());
            LogK.i(TAG, "onShutterButtonClick " + this.mCameraManager.D());
            if (!this.mIsShooting) {
                Optional<a1> optionalImpl = a1.impl();
                if (!optionalImpl.isPresent() || optionalImpl.get().Z9(i10)) {
                    return false;
                }
                LogU.i(TAG, "onShutterButtonClick takeShot");
                if (isBlockSnap()) {
                    return false;
                }
                takeShot();
                return true;
            }
            if (isShootingTooShort()) {
                Log.w(TAG, "shooting is too short, ignore this click", new Object[0]);
                return false;
            }
            int i11 = this.mSceneMode;
            if (i11 != 4 && i11 != 0) {
                LogU.i(TAG, "onShutterButtonClick stopAmbilightShooting");
                stopAmbilightShooting();
                return true;
            }
        }
        return false;
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonFocus(boolean z4, int i10) {
    }

    @Override // V3.InterfaceC1088p
    public boolean onShutterButtonLongClick() {
        return onShutterButtonClick(10);
    }

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public void onShutterButtonLongClickCancel(boolean z4) {
        if (z4 && this.mIsShooting) {
            onShutterButtonClick(10);
        }
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onShutterDragging() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onSingleTapUp(int i10, int i11, boolean z4) {
        super.onSingleTapUp(i10, i11, z4);
        if (this.mModuleStateMgr.isPaused() || this.mCameraManager.r() == null || !this.mCameraManager.r().Z() || this.mCameraManager.D() == 3 || this.mCameraManager.D() == 0 || this.mIsShooting || isInCountDown() || !this.mCameraManager.i0() || handleBackStackFromTapDown(i10, i11)) {
            return;
        }
        InterfaceC1087o0.impl().get().w9(true);
        Point point = new Point(i10, i11);
        mapTapCoordinate(point);
        unlockAEAF();
        handlePreviewTouchEvent(z4, point);
    }

    @Override // A.S2
    public /* bridge */ /* synthetic */ void onSurfaceViewPause() {
    }

    @Override // A.S2
    public /* bridge */ /* synthetic */ void onSurfaceViewResume() {
    }

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public void onThumbnailClicked(View view) {
        if (this.mModuleStateMgr.isPaused() || isProcessingSaveTask()) {
            return;
        }
        if (isCannotGotoGallery()) {
            Log.d(TAG, "onThumbnailClicked: CannotGotoGallery...", new Object[0]);
        } else {
            gotoGallery(false);
        }
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onUserInteraction() {
        super.onUserInteraction();
        if (!this.mModuleStateMgr.isPaused() && !this.mIsShooting) {
            keepScreenOnAwhile();
        }
        if (this.mIsShooting && needAutoHibernationScene()) {
            keepAutoHibernation();
        }
    }

    @Override // F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onWindowFocusChanged(boolean z4) {
        super.onWindowFocusChanged(z4);
        Log.d(TAG, A.O.b("onWindowFocusChanged: ", z4), new Object[0]);
        if (z4 && this.mIsShooting) {
            keepAutoHibernation();
        }
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void pausePreview() {
        LogK.v(TAG, "pausePreview");
        this.mCameraManager.r().j0();
        this.mCameraManager.j(0);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void performKeyClicked(int i10, String str, KeyEvent keyEvent, boolean z4) {
        if (!isModeEditing() && keyEvent.getRepeatCount() == 0 && z4) {
            c1.impl().ifPresent(new i1(13));
            if (str.equals(Global.getContext().getString(R.string.gcb))) {
                this.mTimerBurst.xd(2, 160);
            } else {
                trackKeyShutterEvent(keyEvent, false, i10);
                onShutterButtonClick(i10);
            }
        }
    }

    public /* bridge */ /* synthetic */ void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
    }

    @Override // A.S2
    public /* bridge */ /* synthetic */ void prepareGL() {
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void registerProtocol() {
        super.registerProtocol();
        S3.g gVar = g.a.f8386a;
        gVar.a(InterfaceC1088p.class, this);
        gVar.a(R0.class, this);
        gVar.a(V3.I.class, this);
        gVar.a(InterfaceC1066e.class, this);
        K moduleCallback = getModuleCallback();
        if (moduleCallback != null) {
            moduleCallback.H4().d(V3.B.class, InterfaceC1098u0.class, F0.class, O0.class);
        }
        this.mTimerBurst.registerProtocol();
    }

    @Override // A.S2
    @JacocoForceIgnore
    public void releaseRender() {
    }

    @Override // com.android.camera.module.BaseModule
    public void resumePreview() {
        LogK.v(TAG, "resumePreview");
        this.mCameraManager.r().q0();
        this.mCameraManager.j(1);
    }

    public void setAmbilightHeight(int i10) {
        this.mAmbilightHeight = i10;
    }

    public void setAmbilightWidth(int i10) {
        this.mAmbilightWidth = i10;
    }

    public void setAsdScenes(i.a[] aVarArr) {
        this.mAsdScenes = aVarArr;
    }

    public void setCropRegion(Rect rect) {
        this.mCropRegion = rect;
    }

    @JacocoIgnore(ignore = false, key = "isMTKPlatform", type = 1)
    public void setExposureTime(long j10) {
        if (this.mExposureTime == j10) {
            return;
        }
        this.mExposureTime = j10;
        if (!this.mIsShooting || this.mIsPrepared) {
            return;
        }
        Log.d(TAG, "[setExposureTime] mExposureTime: " + this.mExposureTime + ", mIsShooting: " + this.mIsShooting + ", mIsPrepared: " + this.mIsPrepared, new Object[0]);
        this.mHandler.obtainMessage(107, Long.valueOf(this.mExposureTime)).sendToTarget();
    }

    @Override // com.android.camera.module.BaseModule
    public void setFocusDistance(Float f10) {
        if (f10 != null) {
            this.mFocusDistance = f10.floatValue();
        }
    }

    public void setZoom(float f10) {
        this.mZoom = f10;
    }

    @Override // V3.InterfaceC1066e
    public boolean shouldDisableStopButton() {
        return this.mSceneMode == 5;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean shouldReleaseLater() {
        return isRecording() || this.mIsShooting || isProcessingSaveTask();
    }

    @Override // A.S2
    public /* bridge */ /* synthetic */ int skipFrameDrawnNum() {
        return 0;
    }

    @Override // com.android.camera.module.BaseModule
    public void startTimerCapture(int i10) {
        takeShot();
    }

    public void startVideoRecording() {
        Log.v(TAG, "startVideoRecording");
        if (this.mLiveMediaRecorder == null) {
            this.mLiveMediaRecorder = new C3407c();
        }
        ContentValues contentValuesE = com.android.camera.module.video.D.e(this.mVideoSize.getWidth(), this.mVideoSize.getHeight(), com.android.camera.module.video.D.h(Global.getContext().getString(R.string.gvc)));
        boolean zG0 = com.android.camera.data.data.h.G0(this.mCallback.Zh());
        C3407c c3407c = this.mLiveMediaRecorder;
        int i10 = ((C3305a) this.mAppStateMgr).b;
        EGLContext eGLContext = getModuleCallback().Cf().f27132p.f1146h;
        a.C0042a c0042a = Ge.a.f3097a;
        if (c3407c.b(contentValuesE, i10, eGLContext, c0042a, c0042a, null, this.mMediaEncoderListener, false, 0.0027777778f) && this.mLiveMediaRecorder.h(this.mRequestStartTime, zG0)) {
            this.mMediaRecorderRecording = true;
            M2.g(TAG, "startVideoRecording process done");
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
    @JacocoForceIgnore
    public boolean supportMultiCaptureByStableCondition() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public void trackKeyShutterEvent(KeyEvent keyEvent, boolean z4, int i10) {
        if (this.mIsShooting) {
            return;
        }
        super.trackKeyShutterEvent(keyEvent, z4, i10);
    }

    @Override // com.android.camera.module.BaseModule
    public void tryRemoveCountDownMessage() {
        this.mTimerBurst.F7();
        this.mTimerBurst.tryRemoveCountDownMessage();
        if (((l0) Z.a.i().v(l0.class)).i() || 163 == this.mModuleIndex) {
            c1.impl().ifPresent(new V1.p(12));
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void unRegisterModulePersistProtocol() {
        super.unRegisterModulePersistProtocol();
        Log.d(TAG, "unRegisterModulePersistProtocol", new Object[0]);
        K moduleCallback = getModuleCallback();
        if (moduleCallback != null) {
            moduleCallback.H4().a();
        }
        this.mTimerBurst.unRegisterProtocol();
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void unRegisterProtocol() {
        tryRemoveCountDownMessage();
        this.mHandler.removeMessages(104);
        super.unRegisterProtocol();
        S3.g gVar = g.a.f8386a;
        gVar.b(InterfaceC1088p.class, this);
        gVar.b(R0.class, this);
        gVar.b(V3.I.class, this);
        gVar.b(InterfaceC1066e.class, this);
        K k10 = this.mCallback;
        if (k10 != null) {
            k10.H4().c();
        }
    }

    public void unlockAEAF() {
        Log.d(TAG, "unlockAEAF", new Object[0]);
        if (this.mCameraManager.n()) {
            this.mCameraManager.N().d(false);
        }
        this.mCameraManager.I0().l0(false);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public void updateAutoHibernation() {
        boolean z4 = C3593b.f29847h;
        ((C3305a) this.mAppStateMgr).e = C3593b.C0436b.f29857a.e.u1() ? com.android.camera.data.data.h.g0(this.mModuleIndex) : com.android.camera.data.data.h.f0(this.mModuleIndex);
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public void updateAutoHibernationFirstRecordingTime() {
        InterfaceC1070g.impl().ifPresent(new C0741x1(this, 19));
    }

    public void updateBuffers(int i10) {
        if (this.mYBuffer == null) {
            this.mYBuffer = ByteBuffer.allocateDirect(i10);
            this.mUBuffer = ByteBuffer.allocateDirect(i10);
            this.mVBuffer = ByteBuffer.allocateDirect(i10);
        }
        if (this.mImage == null) {
            int i11 = this.mPreviewWidth;
            int i12 = this.mPreviewHeight;
            Se.b bVar = new Se.b();
            b.a aVar = new b.a();
            aVar.f8418a = null;
            aVar.b = null;
            aVar.f8419c = null;
            bVar.f8417c = aVar;
            bVar.f8416a = i11;
            bVar.b = i12;
            this.mImage = bVar;
        }
        b.a aVar2 = this.mImage.f8417c;
        ByteBuffer byteBuffer = this.mYBuffer;
        ByteBuffer byteBuffer2 = this.mUBuffer;
        ByteBuffer byteBuffer3 = this.mVBuffer;
        aVar2.f8418a = byteBuffer;
        aVar2.b = byteBuffer2;
        aVar2.f8419c = byteBuffer3;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    public void updateOnTripMode() {
        i.a[] aVarArr;
        int i10 = this.mSceneMode;
        if (i10 == 2 || i10 == 1) {
            this.mTripodMode = 0;
            return;
        }
        if (this.mCameraManager.r() == null || (aVarArr = this.mAsdScenes) == null) {
            return;
        }
        for (i.a aVar : aVarArr) {
            if (aVar.f21620a == 4) {
                this.mTripodMode = aVar.b;
            }
        }
    }

    public void updateRecordingTime() {
        if (!this.mIsShooting || shouldHideTimeLabel()) {
            return;
        }
        String strE = Ti.b.e(SystemClock.uptimeMillis() - this.mRecordingStartTime);
        this.mRecordingTime = strE;
        c1.impl().ifPresent(new C0732u1(strE, 3));
        if (((C3305a) this.mAppStateMgr).e) {
            InterfaceC1070g.impl().ifPresent(new C0673d0(strE, 6));
        }
        this.mHandler.sendEmptyMessageDelayed(42, 500L);
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateSATZooming(int i10) {
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }

    @Override // V3.InterfaceC1066e
    public void updateTips(final int i10) {
        final e1 e1VarA = e1.a();
        c1.impl().ifPresent(new Consumer() { // from class: com.android.camera.module.a
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f15638a.lambda$updateTips$6(e1VarA, i10, (c1) obj);
            }
        });
    }

    public void updateTransform(float f10, float f11, float f12, float f13, float f14) {
        K k10 = this.mCallback;
        if (k10 == null || k10.Cf() == null || this.mCallback.Cf().f27131o == null) {
            return;
        }
        float[] fArr = this.mCallback.Cf().f27131o.f21996c.e;
        int length = fArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            this.mTransform[i11] = fArr[i10];
            i10++;
            i11++;
        }
        int displayRotation = getDisplayRotation();
        if (C3299k.g()) {
            displayRotation = 0;
        }
        Matrix.translateM(this.mTransform, 0, f10, f11, 0.0f);
        Matrix.rotateM(this.mTransform, 0, displayRotation, 0.0f, 0.0f, 1.0f);
        Matrix.translateM(this.mTransform, 0, f13, f14, 0.0f);
        Matrix.scaleM(this.mTransform, 0, f12, f12, 1.0f);
        Matrix.translateM(this.mTransform, 0, -f10, -f11, 0.0f);
        Q0.a aVar = this.mYuvAttribute;
        if (aVar != null) {
            aVar.b = this.mTransform;
        }
        Q0.a aVar2 = this.mYuvAttributeForVideo;
        if (aVar2 != null) {
            aVar2.b = this.mTransform;
            aVar2.f7949c = 0;
            aVar2.d = 0;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getZoomManager()LL5/a; */
    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public M5.g getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new C0953b(this);
        }
        return (M5.g) this.mZoomManager;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // A.S2
    public boolean onDrawFrame(Rect rect, int i10, int i11, boolean z4) {
        O5.d dVar = this.mCallback.Cf().f27131o;
        int i12 = 0;
        if (dVar == null || this.mYuvAttribute == null) {
            return false;
        }
        EffectController effectControllerQ = EffectController.q();
        int i13 = P0.d.f6475r;
        effectControllerQ.m(dVar, i13);
        if (dVar.b.f(i13) == null) {
            dVar.b.a(dVar.f21995a.f(i13));
        }
        synchronized (this.mRenderLock) {
            try {
                Q0.a aVar = this.mYuvAttribute;
                boolean z7 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.o0()) {
                    i12 = this.mTranslateX;
                }
                int i14 = this.mTranslateY;
                aVar.f7949c = i12;
                aVar.d = i14;
                Q0.a aVar2 = this.mYuvAttribute;
                Se.b bVar = this.mImage;
                Size size = new Size(rect.width(), rect.height());
                aVar2.e = bVar;
                aVar2.f7950f = size;
                dVar.b(aVar2);
                long pTSUs = getPTSUs();
                if (this.mMediaRecorderRecording && this.mLiveMediaRecorder != null && pTSUs - this.prevOutputPTSUs > 5900000.0f) {
                    Q0.a aVar3 = this.mYuvAttributeForVideo;
                    Se.b bVar2 = this.mImage;
                    Size size2 = this.mVideoSize;
                    aVar3.e = bVar2;
                    aVar3.f7950f = size2;
                    this.mHandler.obtainMessage(109, aVar3).sendToTarget();
                    this.prevOutputPTSUs = pTSUs;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
