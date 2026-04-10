package com.android.camera.module;

import A.B2;
import A.C0534a2;
import A.C0542c0;
import A.C0550d3;
import A.C0561g;
import A.C0569h2;
import A.C0589l2;
import A.C0591m;
import A.C0594m2;
import A.C0597n0;
import A.C0598n1;
import A.C0627t1;
import A.C0628t2;
import A.C0641w0;
import A.C0644w3;
import A.C0646x0;
import A.C0655z;
import A.D1;
import A.E1;
import A.H1;
import A.H2;
import A.I0;
import A.J2;
import A.K3;
import A.N2;
import A.N3;
import A.O1;
import A.P0;
import A.RunnableC0532a0;
import A.RunnableC0571i;
import A.RunnableC0648x2;
import A.RunnableC0650y;
import A.S3;
import A.V3;
import A.W1;
import A.W3;
import A.Y0;
import A.b4;
import A3.B0;
import A3.C0665b0;
import A3.C0690h1;
import A3.C0693i0;
import A3.C0718p1;
import A3.C0724s;
import A3.C0736w;
import A3.C0739x;
import A3.C0740x0;
import A3.C0745z;
import A3.H0;
import A3.M0;
import C3.C0773a;
import C3.C0787o;
import C3.C0793v;
import C3.w0;
import C3.x0;
import Ge.a;
import Hb.a;
import L0.C0920l;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import P5.C1008m;
import P5.C1025v;
import P5.W0;
import S3.g;
import V3.F0;
import V3.InterfaceC1065d0;
import V3.InterfaceC1070g;
import V3.InterfaceC1073h0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1098u0;
import V3.L0;
import V3.O0;
import V3.R0;
import V3.S0;
import V3.X0;
import V3.c1;
import V3.e1;
import V3.f1;
import V3.m1;
import Xb.C1115e;
import Xb.C1116f;
import Xb.C1119i;
import Y1.a;
import a4.InterfaceC1160a;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageFormat;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.location.Location;
import android.media.AudioManager;
import android.media.AudioParaManger;
import android.media.AudioSystem;
import android.media.CamcorderProfile;
import android.media.Image;
import android.media.MediaRecorder;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Range;
import android.util.Size;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.fragment.app.FragmentActivity;
import b0.A0;
import b0.C1292d;
import b0.C1297f0;
import b0.D0;
import b0.b1;
import b5.C1351b;
import c0.C1409a;
import c5.C1426a;
import cc.C1439d;
import com.android.camera.AutoLockManager;
import com.android.camera.BatteryDetector;
import com.android.camera.R;
import com.android.camera.ThermalDetector;
import com.android.camera.effect.EffectController;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.fragment.top.C1528o;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogK;
import com.android.camera.log.LogU;
import com.android.camera.module.VideoBase;
import com.android.camera.module.video.C1560b;
import com.android.camera.module.video.C1562d;
import com.android.camera.module.video.HandlerC1559a;
import com.android.camera.module.video.RunnableC1561c;
import com.android.camera.module.video.j;
import com.android.camera.module.video.x;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.libyuv.YuvUtils;
import com.xiaomi.renderengine.log.LogRE;
import d6.C2215h;
import defpackage.C0491;
import defpackage.C0523;
import f0.C2291D;
import f0.C2301c;
import f0.n0;
import f8.C2346a;
import f8.C2347b;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import j3.C2791b;
import j4.C2792a;
import j6.C2797b;
import j6.C2801f;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.function.IntFunction;
import l4.C2877d;
import l4.E;
import o5.C3090f;
import p4.C3134a;
import rc.RunnableC3235a;
import s0.C3290b;
import s0.C3294f;
import s3.C3305a;
import s3.InterfaceC3306b;
import s3.InterfaceC3314j;
import t3.C3364a;
import v3.C3451C;
import v3.C3470n;
import v4.C3483a;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class VideoModule extends VideoBase implements m1, x.a {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String CAMERA_AEC_AWB_DEBUG = "camera.aec_awb.debug";
    private boolean isMaxFileSizeReached;
    protected final C1560b mAiAudio;
    private volatile boolean mAsyncInitRecorder;
    private long mBitRate;
    private CompositeDisposable mContinousRecordDisposable;

    @NonNull
    protected Runnable mDelayStopRecording;
    private boolean mEnableVideoSnapshot;
    private int mExcludeScreenRecorderQualityFps;
    private boolean mFovcEnabled;
    private Future<com.android.camera.module.video.p> mFutureRecorder;
    private final Y1.e mMicsBlockingListener;
    protected boolean mOverheatTipAlreadyShown;
    private boolean mPreMicsBlockingState;
    private boolean mQuickVideo;
    protected final com.android.camera.module.video.x mRecorderController;
    private final x.b mRecorderListener;
    private String mRecordingSecondTime;
    private Disposable mStartRecordDisposable;
    public final a.C0047a mTrackInfoBuilder;
    private g mVideoCaptureRunnable;
    private final com.android.camera.module.video.e mAvailableSpaceController = new com.android.camera.module.video.e();
    private final com.android.camera.module.video.A mSubtitilAndTag = new com.android.camera.module.video.A();
    private boolean mNormalHDRTargetState = true;
    private int mBoostHandle = -1;
    protected C3451C mSmartSceneMgr = new C3451C(this);
    private final f1 mTopConfigProtocol = new a();
    private final AbstractC0984a.i mPicCallback = new b();

    public class a implements f1 {
        public a() {
        }

        @Override // V3.f1
        public final boolean getNormalHDRTargetState() {
            VideoModule videoModule = VideoModule.this;
            return videoModule.getModuleIndex() != 162 || videoModule.mNormalHDRTargetState;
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

    public class b implements AbstractC0984a.i {
        public b() {
        }

        @Override // P5.AbstractC0984a.i
        @JacocoIgnore(ignore = false, key = "isFastShutterCallbackSupported", type = 0)
        public final void onCaptureShutter(W0 w02) {
            VideoModule videoModule = VideoModule.this;
            boolean zX0 = videoModule.mCameraManager.x0();
            De.b bVar = De.b.f1936a;
            if (zX0 || Q1.e.c().d()) {
                boolean z4 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.e.d5() || !com.android.camera.data.data.o.J()) {
                    int i10 = ((C3305a) videoModule.mAppStateMgr).f28147c;
                    int i11 = Ge.i.f3142a;
                    if (i10 == 0 || i10 == 180) {
                        bVar = De.b.b;
                    } else if (i10 == 90 || i10 == 270) {
                        bVar = De.b.f1937c;
                    }
                }
            }
            if (videoModule.mModuleIndex == 180) {
                videoModule.mCallback.Cf().w(De.c.f1940f, Boolean.valueOf(com.android.camera.data.data.v.x(videoModule.mModuleIndex)), bVar);
            } else {
                videoModule.mCallback.Cf().w(De.c.e, Boolean.valueOf(com.android.camera.data.data.v.x(videoModule.mModuleIndex)), bVar);
            }
        }

        @Override // P5.AbstractC0984a.i
        public final void onPictureTakenFinished(boolean z4, long j10, int i10) {
            VideoModule videoModule = VideoModule.this;
            boolean zIsPurePreview = videoModule.isPurePreview();
            De.a aVar = De.a.f1930c;
            if (zIsPurePreview) {
                videoModule.mCallback.Cf().E(videoModule.mCallback);
            } else {
                C3090f c3090fCf = videoModule.mCallback.Cf();
                videoModule.getCameraRotation();
                c3090fCf.y(aVar);
            }
            videoModule.mCallback.Cf().e = null;
            videoModule.mCameraManager.j(1);
            L3.l.g().c("recording_capture");
        }
    }

    public class c implements x.b {
        public c() {
        }

        @JacocoForceIgnore
        public final void a() {
            Log.w(VideoModule.this.TAG, "reached max size. fileNumber=" + VideoModule.this.mUserRecordSetting.f15708l, new Object[0]);
            VideoModule.this.isMaxFileSizeReached = true;
            VideoModule.this.stopVideoRecording(false);
            VideoModule.this.mCallback.ke(Global.getContext().getString(R.string.gwb));
        }

        public final void b() {
            VideoModule videoModule = VideoModule.this;
            Log.d(videoModule.TAG, "onOzoCanBeReleased", new Object[0]);
            videoModule.releaseAiAudio();
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0114  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x012a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void c(Image image) {
            int i10;
            VideoModule videoModule;
            int i11;
            byte[] bArr;
            byte[] bArr2;
            int i12;
            int i13;
            int width = image.getWidth();
            int height = image.getHeight();
            VideoModule videoModule2 = VideoModule.this;
            Log.d(videoModule2.TAG, B2.e(width, height, "onRecorderEncoderFirstFrameArrived: width=", ",height="), new Object[0]);
            byte[] bArr3 = new byte[width * height * 4];
            String str = r9.e.f27879a;
            byte[] bArr4 = null;
            try {
                Image.Plane[] planes = image.getPlanes();
                int width2 = image.getWidth();
                int height2 = image.getHeight();
                int i14 = width2 * height2;
                bArr4 = new byte[(ImageFormat.getBitsPerPixel(35) * i14) / 8];
                byte[] bArr5 = new byte[i14 / 4];
                int i15 = i14 / 4;
                byte[] bArr6 = new byte[i15];
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                while (i16 < planes.length) {
                    int pixelStride = planes[i16].getPixelStride();
                    int rowStride = planes[i16].getRowStride();
                    ByteBuffer buffer = planes[i16].getBuffer();
                    Image.Plane[] planeArr = planes;
                    StringBuilder sb2 = new StringBuilder();
                    videoModule = videoModule2;
                    try {
                        sb2.append("===");
                        sb2.append(buffer.capacity());
                        i10 = width;
                    } catch (Exception e) {
                        e = e;
                        i10 = width;
                        Log.w("ImageUtil", e);
                        int i20 = i10;
                        YuvUtils.NV21ToRGBA(bArr4, bArr3, i20, height);
                        image.close();
                        videoModule.genVideoCover(bArr3, i20, height, false);
                    }
                    try {
                        Log.d("malloc_buffer", sb2.toString(), new Object[0]);
                        if (buffer.capacity() >= i14) {
                            bArr2 = new byte[buffer.capacity()];
                            Log.d("malloc1", "1===" + buffer.capacity(), new Object[0]);
                        } else if (buffer.capacity() >= (i14 / 2) - 1) {
                            bArr2 = new byte[buffer.capacity()];
                            Log.d("malloc2", "2===" + buffer.capacity(), new Object[0]);
                        } else {
                            byte[] bArr7 = new byte[buffer.capacity()];
                            i11 = 0;
                            Log.d("malloc3", "3===" + buffer.capacity(), new Object[0]);
                            bArr = bArr7;
                            buffer.get(bArr);
                            if (i16 != 0) {
                                int i21 = i11;
                                int i22 = i21;
                                int i23 = i17;
                                while (i21 < height2) {
                                    System.arraycopy(bArr, i22, bArr4, i23, width2);
                                    i22 += rowStride;
                                    i23 += width2;
                                    i21++;
                                }
                                i17 = i23;
                            } else {
                                int i24 = 1;
                                if (i16 == 1) {
                                    int i25 = i11;
                                    int i26 = i25;
                                    while (i25 < height2 / 2) {
                                        int i27 = 0;
                                        while (i27 < width2 / 2) {
                                            bArr5[i18] = bArr[i26];
                                            i26 += pixelStride;
                                            i27++;
                                            i18++;
                                        }
                                        i24 = 1;
                                        if (pixelStride == 2) {
                                            i26 = (rowStride - width2) + i26;
                                        } else if (pixelStride == 1) {
                                            i26 = (rowStride - (width2 / 2)) + i26;
                                        }
                                        i25++;
                                    }
                                    i12 = i24;
                                    i13 = height2;
                                    i16 += i12;
                                    planes = planeArr;
                                    videoModule2 = videoModule;
                                    width = i10;
                                    height2 = i13;
                                } else if (i16 == 2) {
                                    int i28 = 0;
                                    int i29 = 0;
                                    while (i29 < height2 / 2) {
                                        int i30 = height2;
                                        int i31 = 0;
                                        while (i31 < width2 / 2) {
                                            bArr6[i19] = bArr[i28];
                                            i28 += pixelStride;
                                            i31++;
                                            i19++;
                                        }
                                        if (pixelStride == 2) {
                                            i28 = (rowStride - width2) + i28;
                                        } else if (pixelStride == 1) {
                                            i28 = (rowStride - (width2 / 2)) + i28;
                                        }
                                        i29++;
                                        height2 = i30;
                                    }
                                }
                            }
                            i13 = height2;
                            i12 = 1;
                            i16 += i12;
                            planes = planeArr;
                            videoModule2 = videoModule;
                            width = i10;
                            height2 = i13;
                        }
                        bArr = bArr2;
                        i11 = 0;
                        buffer.get(bArr);
                        if (i16 != 0) {
                        }
                        i13 = height2;
                        i12 = 1;
                        i16 += i12;
                        planes = planeArr;
                        videoModule2 = videoModule;
                        width = i10;
                        height2 = i13;
                    } catch (Exception e2) {
                        e = e2;
                        Log.w("ImageUtil", e);
                        int i202 = i10;
                        YuvUtils.NV21ToRGBA(bArr4, bArr3, i202, height);
                        image.close();
                        videoModule.genVideoCover(bArr3, i202, height, false);
                    }
                }
                i10 = width;
                videoModule = videoModule2;
                for (int i32 = 0; i32 < i15; i32++) {
                    int i33 = i17 + 1;
                    bArr4[i17] = bArr6[i32];
                    i17 += 2;
                    bArr4[i33] = bArr5[i32];
                }
            } catch (Exception e4) {
                e = e4;
                i10 = width;
                videoModule = videoModule2;
            }
            int i2022 = i10;
            YuvUtils.NV21ToRGBA(bArr4, bArr3, i2022, height);
            image.close();
            videoModule.genVideoCover(bArr3, i2022, height, false);
        }

        @JacocoForceIgnore
        public final void d(int i10) {
            Log.e(VideoModule.this.TAG, C0644w3.i("onRecorderError what = ", i10), new Object[0]);
            if (i10 == 1 || i10 == 100) {
                if (VideoModule.this.mRecordRuntimeInfo.f15799f) {
                    VideoModule.this.stopVideoRecording(false);
                }
                VideoModule.this.mCallback.U7();
            }
        }

        public final boolean e() {
            VideoModule videoModule = VideoModule.this;
            Log.d(videoModule.TAG, "release current " + videoModule.mUserRecordSetting.f15705i.f27439a, new Object[0]);
            return videoModule.doVideoPostProcess(SystemClock.uptimeMillis() - videoModule.mRecordRuntimeInfo.f15798c);
        }
    }

    public class d implements Y1.e {
        public d() {
        }

        public final void a(final boolean z4) {
            VideoModule videoModule = VideoModule.this;
            if (!videoModule.mRecordRuntimeInfo.a() || z4 == videoModule.mPreMicsBlockingState) {
                return;
            }
            videoModule.mHandler.post(new Runnable() { // from class: com.android.camera.module.g0
                @Override // java.lang.Runnable
                public final void run() {
                    V3.B.impl().ifPresent(new M0(z4, 3));
                }
            });
            videoModule.mPreMicsBlockingState = z4;
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        @JacocoForceIgnore
        public final void run() {
            VideoModule videoModule = VideoModule.this;
            if (Xe.u.O(com.android.camera.module.video.y.f15822a, videoModule.mUserRecordSetting.f15704h)) {
                if (com.android.camera.data.data.j.M(videoModule.mModuleIndex)) {
                    S0.impl().ifPresent(new C1544g(this, 2));
                }
                com.android.camera.data.data.j.t0(false);
                videoModule.stopVideoRecording(false);
            }
        }
    }

    public static class f extends P.c {
    }

    public static class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<VideoModule> f15618a;

        public g(VideoModule videoModule) {
            this.f15618a = new WeakReference<>(videoModule);
        }

        @Override // java.lang.Runnable
        @JacocoForceIgnore
        public final void run() {
            VideoModule videoModule = this.f15618a.get();
            if (videoModule != null && videoModule.mModuleStateMgr.w() && videoModule.isRecording()) {
                videoModule.takeVideoSnapShoot(false);
                videoModule.mHandler.postDelayed(this, com.android.camera.module.video.D.f15728a);
            }
        }
    }

    public static class h extends P.d {
    }

    public VideoModule() {
        com.android.camera.module.video.i iVar;
        c cVar = new c();
        this.mRecorderListener = cVar;
        this.mMicsBlockingListener = new d();
        this.mDelayStopRecording = new e();
        com.android.camera.module.video.t tVarA = com.android.camera.module.video.t.a();
        synchronized (tVarA.b) {
            iVar = tVarA.f15793c;
        }
        if (iVar != null) {
            this.mFutureRecorder = iVar.f15765a;
            this.mAiAudio = iVar.f15767f;
            this.mTrackInfoBuilder = iVar.e;
            this.mUserRecordSetting = iVar.f15766c;
            this.mRecordRuntimeInfo = iVar.d;
            this.mRecorderController = iVar.b;
        } else {
            this.mAiAudio = new C1560b(this.mRecordRuntimeInfo);
            a.C0047a c0047a = new a.C0047a();
            this.mTrackInfoBuilder = c0047a;
            this.mRecorderController = new com.android.camera.module.video.x(this.mUserRecordSetting, this.mRecordRuntimeInfo, c0047a);
        }
        com.android.camera.module.video.x xVar = this.mRecorderController;
        xVar.getClass();
        xVar.f15814g = new WeakReference<>(this);
        this.mRecorderController.f15817j = cVar;
    }

    private void alertExcludeScreenRecoder(int i10) {
        c1.impl().ifPresent(new com.android.camera.features.mode.capture.n(getVideoQualityDisplayString(i10 >> 8, i10 & 255), 2));
    }

    @JacocoIgnore(ignore = false, key = "isSupportAudio2micStatus", type = 2)
    private void applyAudio2micStatus() {
        Optional map = Optional.ofNullable(this.mCameraManager).map(new H0(4));
        if (!map.isPresent()) {
            Log.d(this.TAG, "applyAudio2micStatus: !cameraCapabilities.isPresent()", new Object[0]);
            return;
        }
        C0996g c0996g = (C0996g) map.get();
        if (c0996g == null || !c0996g.B0(d6.s.f21244I3.b())) {
            return;
        }
        int i10 = (com.android.camera.data.data.j.B(this.mModuleIndex) || com.android.camera.data.data.v.q(this.mModuleIndex) || com.android.camera.data.data.h.c0(this.mModuleIndex) || com.android.camera.data.data.o.B(this.mModuleIndex)) ? 0 : 1;
        Log.d(this.TAG, C0644w3.i("applyAudio2micStatus 2mic status: ", i10), new Object[0]);
        Optional.ofNullable(this.mCameraManager).map(new C0627t1(0)).ifPresent(new C0718p1(i10, 3));
    }

    private int calculateCodecFlip() {
        com.android.camera.module.video.x xVar = this.mRecorderController;
        if (xVar == null) {
            return 0;
        }
        int i10 = xVar.f15820m.get();
        Log.d(this.TAG, C0644w3.i("calculateCodecFlip: startCameraid = ", i10), new Object[0]);
        int i11 = ((C3305a) this.mAppStateMgr).f28147c;
        if (i11 != 0) {
            if (i11 != 90) {
                if (i11 != 180) {
                    if (i11 != 270) {
                        Log.e(this.TAG, "calculateCodecFlip: unknown orientation = " + ((C3305a) this.mAppStateMgr).f28147c, new Object[0]);
                    }
                }
            }
            return 0;
        }
        return F3.f.T().f2680a.f2662a == i10 ? 0 : 3;
    }

    @JacocoIgnore(ignore = false, key = "isLabOptionsVisible", type = 0)
    private void cameraLabsDumpIspNdd() {
        if (C3594c.f29863i && Z.a.f().g("pref_video_dump_ndd", false)) {
            String strI = C0644w3.i("setprop vendor.debug.ndd.prv_ready ", SystemProperties.getInt("vendor.debug.ndd.frame_number", 1));
            Log.d(this.TAG, N2.g("exec cmd, command: ", strI), new Object[0]);
            Ch.j.d(strI);
        }
    }

    private void captureAnim(boolean z4) {
        if (z4) {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.f4()) {
                L0.impl().ifPresent(new com.android.camera.fragment.s(9, (byte) 0));
            }
            if (this.mCallback != null) {
                boolean zIsPurePreview = isPurePreview();
                De.a aVar = De.a.f1930c;
                if (zIsPurePreview) {
                    this.mCallback.Cf().E(this.mCallback);
                    return;
                }
                C3090f c3090fCf = this.mCallback.Cf();
                getCameraRotation();
                c3090fCf.y(aVar);
            }
        }
    }

    private void captureIntentRelated() {
        if (!isCaptureIntent() || this.mModuleStateMgr.isPaused()) {
            return;
        }
        C3134a c3134a = this.mUserRecordSetting.f15705i;
        Uri uri = c3134a.f27439a;
        if (!(c3134a.f27441f != null) && uri != null) {
            this.mIntentVideoUri = saveVideo(true, true, c3134a);
            LogK.i(this.TAG, "onMediaRecorderReleased: outputUri=" + this.mIntentVideoUri);
        }
        boolean z4 = this.mIntentVideoUri != null;
        if (((Boolean) getActivityOpt().map(new A3.U(10)).orElse(Boolean.FALSE)).booleanValue()) {
            doReturnToCaller(z4);
        } else {
            if (!z4 || this.mCallback.isActivityPaused()) {
                return;
            }
            showAlert();
        }
    }

    @JacocoForceIgnore
    private void checkLapseError() {
        if ("fast".equals(this.mUserRecordSetting.e) || VideoBase.VIDEO_MODE_FILM_EXPOSUREDELAY.equals(this.mUserRecordSetting.e)) {
            com.android.camera.module.video.B b4 = this.mUserRecordSetting;
            if (b4.d) {
                int i10 = b4.b + 1000;
                if (i10 < 1000 || i10 > 1008) {
                    this.mHandler.post(new RunnableC0648x2(this, 18));
                }
            }
        }
    }

    @JacocoForceIgnore
    private boolean checkRecordButtonCondition() {
        if (this.mRecordRuntimeInfo.f15803j) {
            Log.d(this.TAG, "checkRecordButtonCondition: mMediaRecorderWorking", new Object[0]);
            return false;
        }
        if (this.mInStartingFocusRecording) {
            Log.d(this.TAG, "checkRecordButtonCondition: mInStartingFocusRecording", new Object[0]);
            return false;
        }
        if (this.mWaitingShutterSoundFinish) {
            Log.d(this.TAG, "checkRecordButtonCondition: mWaitingShutterSoundFinish", new Object[0]);
            return false;
        }
        if (!checkCallingState()) {
            return false;
        }
        this.mCallback.U7();
        return !l4.C.q();
    }

    private boolean checkStopButtonCondition() {
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        if (interfaceC3314j != null && (interfaceC3314j.t() || this.mCameraManager.D0())) {
            Log.w(this.TAG, "checkStopButtonCondition: camera is abnormal", new Object[0]);
            return true;
        }
        if (isActivityPaused() || !isSATTargetZooming()) {
            return true;
        }
        Log.w(this.TAG, "checkStopButtonCondition: video record check sat fallback", new Object[0]);
        return false;
    }

    @JacocoForceIgnore
    private boolean checkStopInvalid(boolean z4) {
        if (!this.mHandler.hasMessages(71)) {
            return ((this.mRecordRuntimeInfo.f15799f || this.mPrepareRecording) && checkRecordTimeValid(z4)) ? false : true;
        }
        this.mHandler.removeMessages(71);
        this.mWaitingShutterSoundFinish = false;
        Log.d(this.TAG, "skip stopVideoRecording & remove startVideoRecording", new Object[0]);
        return true;
    }

    private boolean directRecordingWhenModeChanged() {
        FragmentActivity activity = getActivity();
        if (activity == null || !activity.hasWindowFocus() || !this.mQuickVideo) {
            return false;
        }
        Bg.l.v(CameraSchedulers.sMainThreadScheduler, new D1(this, 24), 500L);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void doStop(boolean z4) {
        boolean z7;
        K k10;
        int i10 = 5;
        int i11 = 0;
        g gVar = this.mVideoCaptureRunnable;
        if (gVar != null) {
            this.mHandler.removeCallbacks(gVar);
        }
        this.mCameraManager.a1(false);
        S3.e.impl().ifPresent(new c0(this, i11));
        C1439d.f().r();
        getZoomManager().i1();
        updatePostProcessingStatus();
        com.android.camera.module.video.u uVar = this.mRecordRuntimeInfo;
        uVar.f15802i = true;
        uVar.f15799f = false;
        Scheduler scheduler = CameraSchedulers.sMainThreadScheduler;
        Bg.l.u(scheduler, new RunnableC0532a0(this, 19));
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        Log.v(this.TAG, "doStop: camera2Proxy=" + abstractC0984aR);
        if (abstractC0984aR != null) {
            abstractC0984aR.m1();
        }
        boolean z10 = !z4 || SystemClock.uptimeMillis() - this.mRecordRuntimeInfo.f15798c > 1500;
        Log.v(this.TAG, "doStop: timeValid: " + z10);
        com.android.camera.module.video.x xVar = this.mRecorderController;
        xVar.getClass();
        e0.q qVarF = Z.a.f();
        qVarF.B(qVarF.f21573r);
        int i12 = F3.f.T().f2680a.f2662a;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.X3()) {
            e0.q qVarF2 = Z.a.f();
            z7 = com.android.camera.data.data.j.w(qVarF2.B(qVarF2.f21573r));
        }
        boolean z11 = c3593b.e.Y3() && com.android.camera.data.data.m.e(xVar.e.b);
        if (z7 || z11) {
            V3.a(xVar.e.b, com.android.camera.module.video.x.f(i12, xVar.e));
        }
        Single.create(new com.android.camera.module.video.w(xVar, i12, z10)).subscribeOn(CameraSchedulers.sCameraSetupScheduler).observeOn(scheduler).subscribe(new F3.h(xVar, i10), new E2.e(xVar, i10));
        String str = this.TAG;
        StringBuilder sbH = A.P.h("doStop: fromRelease: ", ", isPurePreview: ", z4);
        sbH.append(isPurePreview());
        sbH.append(", mCallback: ");
        sbH.append(this.mCallback);
        sbH.append(", isActivityPaused: ");
        K k11 = this.mCallback;
        sbH.append(k11 != null && k11.isActivityPaused());
        Log.d(str, sbH.toString(), new Object[0]);
        if (!z4 || !isPurePreview() || (k10 = this.mCallback) == null || !k10.isActivityPaused()) {
            restartPreviewSession();
        }
        String str2 = com.android.camera.module.video.j.f15768h;
        com.android.camera.module.video.j jVar = j.b.f15774a;
        int i13 = jVar.b;
        if (i13 == 180 || i13 == 164) {
            ((C1292d) Z.a.a().v(C1292d.class)).getClass();
            C1292d.k();
            if (jVar.f15772g) {
                jVar.c();
            }
        }
        doVideoInfoTrack();
        AutoLockManager.a().b();
        exitSavePowerMode();
        exitAutoHibernationRelated();
        startBluetoothSco();
        Global.getContext();
        N3.a();
        Global.getContext();
        N3.c(this.mModuleIndex, false);
        trigerScanFile(z4);
        if (z4) {
            enableCameraControls(true);
        }
    }

    private void doStopUI() {
        com.android.camera.module.video.A a10 = this.mSubtitilAndTag;
        if (a10.f15695a) {
            X0.impl().ifPresent(new com.android.camera.features.mode.capture.j(17));
        }
        a10.a(4);
        InterfaceC1087o0.impl().ifPresent(new Vc.a(17));
        reCheckFastMotionConfig();
        recheckAiAudioConfig(true);
        c1.impl().ifPresent(new C0736w(this, 19));
    }

    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    private void exitAutoHibernationRelated() {
        if (((C3305a) this.mAppStateMgr).e) {
            exitAutoHibernation();
            InterfaceC1070g.impl().ifPresent(new C0534a2(0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean forceOISOn() {
        if (com.android.camera.data.data.h.b1() && this.mCameraManager.N().f6521a.f6660b2) {
            this.mUserRecordSetting.getClass();
            if (com.android.camera.data.data.j.m() != 0) {
                this.mUserRecordSetting.getClass();
                if (com.android.camera.data.data.j.m() == 24) {
                }
            } else if (!isDoviHdrEisSupported()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void genVideoCover(byte[] bArr, int i10, int i11, boolean z4) {
        ContentValues contentValues;
        String asString = ((supportVideoCover() || isEnableVideoPreviewThumbnail()) && (contentValues = this.mUserRecordSetting.f15710n) != null) ? contentValues.getAsString("_data") : "";
        if (TextUtils.isEmpty(asString) || this.mModuleStateMgr.isPaused()) {
            return;
        }
        Log.d(this.TAG, N2.g("onPreviewPixelsRead E , path = ", asString), new Object[0]);
        boolean zNeedMirrorForCover = needMirrorForCover();
        int i12 = this.mRecordRuntimeInfo.f15805l;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
        if (isEnableVideoPreviewThumbnail()) {
            if (z4) {
                bitmapCreateBitmap = r9.e.b(bitmapCreateBitmap, false, 0.0f, false, ((b0.U) Z.a.a().v(b0.U.class)).getComponentValue(getModuleIndex()).equals("2.39x1"), false);
            } else {
                i12 = this.mUserRecordSetting.f15716t;
            }
        }
        int i13 = i12;
        Bitmap bitmap = bitmapCreateBitmap;
        if (r9.e.a(bitmap, "black")) {
            Log.w(this.TAG, "onPreviewPixelsRead， bitmap invalid.", new Object[0]);
            return;
        }
        Bitmap bitmapN = C1115e.n(bitmap, i13, 0.0f, zNeedMirrorForCover, false, false, 58);
        C1409a c1409a = (C1409a) Z.a.a().v(C1409a.class);
        if ((c1409a.k(2) && C3594c.f29863i) | (c1409a.k(2) && !z4 && isEnableVideoPreviewThumbnail())) {
            Log.d(this.TAG, "genVideoCover: need hdr2sdr", new Object[0]);
            Ie.b bVar = new Ie.b(Global.getContext(), "HDR10ThumbnailUtil");
            Bitmap[] bitmapArr = {null};
            RunnableC3235a runnableC3235a = new RunnableC3235a(new J0.b(9, bitmapN, bitmapArr));
            Ge.k kVar = bVar.b;
            if (kVar == null) {
                LogRE.w("PictureRenderEngine", "postToGL: GL thread is null");
            } else {
                Handler handler = kVar.b;
                if (handler != null) {
                    runnableC3235a.a(handler, 2000L);
                }
            }
            Log.d("HDR10ThumbnailUtil", "processHdr2SdrSync: return result:" + bitmapArr, new Object[0]);
            bVar.c();
            bitmapN = bitmapArr[0];
            if (bitmapN == null) {
                Log.w(this.TAG, "processhdr2Sdr,bitmap is null.", new Object[0]);
                return;
            }
        }
        kotlin.jvm.internal.l.f(bitmapN, "<this>");
        byte[] bArrF = C1115e.f(100, bitmapN);
        if (com.android.camera.data.data.h.b1()) {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.k5()) {
                C2347b c2347bC = C2346a.c(bArrF);
                c2347bC.f22096h.a(i8.e.class, Jg.i.k());
                Long l8 = C2877d.b;
                byte[] bArrF2 = C2346a.f(c2347bC, bArrF);
                if (bArrF2 != null) {
                    bArrF = bArrF2;
                } else {
                    Log.e("ExifToolBuild", "write exif error, exifJpegData is null", new Object[0]);
                }
            }
        }
        Message messageObtainMessage = this.mHandler.obtainMessage(70);
        Bundle bundle = new Bundle();
        bundle.putByteArray("video_cover_data", bArrF);
        bundle.putString("video_path", asString);
        messageObtainMessage.setData(bundle);
        this.mHandler.sendMessage(messageObtainMessage);
        bitmap.recycle();
        bitmapN.recycle();
        Log.d(this.TAG, N2.g("onPreviewPixelsRead X , path = ", asString), new Object[0]);
    }

    private int getExcludeScreenRecorderQualityFps() {
        int videoQuality = getVideoQuality();
        int videoFrameRate = getVideoFrameRate();
        if (isHighSpecVideo(videoQuality, videoFrameRate)) {
            return b1.g(videoQuality, videoFrameRate);
        }
        return 0;
    }

    private com.android.camera.module.video.q getJpegPictureCallback() {
        Location locationC = q3.b.j().f27599a.c();
        Size sizeO0 = this.mCameraManager.o0();
        com.android.camera.module.video.u uVar = this.mRecordRuntimeInfo;
        l4.j jVarL2 = this.mCallback.L2();
        P5.G gN = this.mCameraManager.N();
        com.android.camera.module.video.q qVar = new com.android.camera.module.video.q();
        qVar.b = sizeO0;
        qVar.f15787c = uVar;
        qVar.f15786a = locationC;
        qVar.d = jVarL2;
        qVar.e = gN;
        return qVar;
    }

    private VideoBase.e getOnTagsListener(final Uri uri, final String str, final ContentValues contentValues, final boolean z4) {
        byte[] bArr;
        final String str2 = this.mRecorderController.e.f15705i.f27443h;
        final boolean z7 = isEnableVideoPreviewThumbnail() && (isThumbnailUpdated(uri) || ((bArr = this.mUserRecordSetting.f15697A) != null && bArr.length > 0));
        return new VideoBase.e() { // from class: com.android.camera.module.Y
            @Override // com.android.camera.module.VideoBase.e
            public final void a(List list) {
                this.f15633a.lambda$getOnTagsListener$13(uri, str, contentValues, z4, z7, str2, list);
            }
        };
    }

    private int getOrientationAtRecordStart() {
        boolean zT = C3294f.t();
        C3305a c3305a = (C3305a) this.mAppStateMgr;
        return zT ? c3305a.b : c3305a.f28147c;
    }

    private String getTextOfShowTime(long j10, long j11) {
        boolean z4;
        if (!this.mUserRecordSetting.j()) {
            if (!"fast".equals(this.mUserRecordSetting.e) && !VideoBase.VIDEO_MODE_FILM_EXPOSUREDELAY.equals(this.mUserRecordSetting.e)) {
                return Ti.b.e(j11);
            }
            com.android.camera.module.video.B b4 = this.mUserRecordSetting;
            double d10 = b4.f15707k;
            return (this.mModuleIndex == 169 || VideoBase.VIDEO_MODE_FILM_EXPOSUREDELAY.equals(b4.e)) ? Ti.b.e(com.android.camera.module.video.D.k(j10, this.mUserRecordSetting.d(), d10)) : Ti.b.f(com.android.camera.module.video.D.k(j10, this.mUserRecordSetting.d(), d10), false, false, true, 16);
        }
        boolean z7 = this.mModuleIndex == 164;
        boolean z10 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (!C2797b.f22994j) {
            c3593b.e.getClass();
        }
        this.mTrackInfoBuilder.f3430a.f3417k = j11 / 1000;
        if (((C3305a) this.mAppStateMgr).e) {
            z4 = z7 && !InterfaceC1070g.impl().isPresent();
        } else {
            z4 = z7;
        }
        return Ti.b.f(j11, z4, false, z4, 16);
    }

    @JacocoIgnore(ignore = false, key = "isSupportBluetoothHeadsetMic", type = 0)
    private void initBluetoothSco() {
        if (this.mHandler.hasMessages(63)) {
            this.mHandler.removeMessages(63);
            this.mHandler.sendEmptyMessage(63);
        }
        U.a.a(getModuleIndex());
        C1540c.b();
        Global.getContext();
        getModuleIndex();
        N3.a();
    }

    @JacocoForceIgnore
    private boolean initFutureRecorder() {
        com.android.camera.module.video.p pVar;
        long jCurrentTimeMillis;
        if (this.mFutureRecorder == null) {
            return false;
        }
        com.android.camera.module.video.p pVar2 = null;
        try {
            jCurrentTimeMillis = System.currentTimeMillis();
            pVar = this.mFutureRecorder.get();
        } catch (InterruptedException | ExecutionException e2) {
            e = e2;
        }
        try {
            this.mFutureRecorder = null;
            Log.d(this.TAG, "onCameraOpened: wait recorder cost " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
        } catch (InterruptedException | ExecutionException e4) {
            e = e4;
            pVar2 = pVar;
            Log.e(this.TAG, e.getMessage(), new Object[0]);
            pVar = pVar2;
        }
        if (pVar == null) {
            return false;
        }
        com.android.camera.module.video.x xVar = this.mRecorderController;
        Global.getContext();
        vb.q qVarL = xVar.l(this.mModuleIndex, this.mAiAudio.e(), this.mAiAudio.c(), this.mAiAudio.d());
        if (qVarL != null && qVarL.equals(pVar.b) && this.mRecorderController.e() != null) {
            return true;
        }
        Log.w(this.TAG, "onCameraOpened: preparedParam = " + pVar.b, new Object[0]);
        Log.w(this.TAG, "onCameraOpened: currentParam = " + qVarL, new Object[0]);
        return false;
    }

    private boolean initRecorder() {
        if (this.mCallback == null) {
            return false;
        }
        boolean zInitFutureRecorder = initFutureRecorder();
        Log.d(this.TAG, A.O.b("initRecorder: success = ", zInitFutureRecorder), new Object[0]);
        if (!zInitFutureRecorder) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (isCaptureIntent()) {
                getActivityOpt().ifPresent(new a0(this, 1));
            } else {
                this.mUserRecordSetting.f15715s = 0L;
            }
            this.mUserRecordSetting.f15705i = new C3134a(Global.getContext());
            getActivityOpt().ifPresent(new Q(this, 1));
            this.mUserRecordSetting.f15716t = Ag.c.u(this.mCameraManager.G0(), ((C3305a) this.mAppStateMgr).f28147c, 0);
            com.android.camera.module.video.p pVarH = this.mRecorderController.h(false, this.mAiAudio, Global.getContext(), this.mModuleIndex, false);
            if (pVarH.f15785c) {
                this.mBitRate = pVarH.b.f29344h;
            } else {
                this.mBitRate = this.mUserRecordSetting.f15706j.videoBitRate;
                Log.d(this.TAG, "initRecorder, init result fail, set a bitrate: " + this.mBitRate, new Object[0]);
            }
            zInitFutureRecorder = pVarH.f15785c;
            Log.d(this.TAG, C0594m2.d(jCurrentTimeMillis, new StringBuilder("onCameraOpened: prepare recorder cost ")), new Object[0]);
        }
        boolean z4 = zInitFutureRecorder;
        final int orientationAtRecordStart = getOrientationAtRecordStart();
        Bg.l.u(Schedulers.io(), new Runnable() { // from class: com.android.camera.module.d0
            @Override // java.lang.Runnable
            public final void run() {
                VideoModule.lambda$initRecorder$4(orientationAtRecordStart);
            }
        });
        this.mRecordRuntimeInfo.f15805l = orientationAtRecordStart;
        return z4;
    }

    private void initRecordingSetting(final AbstractC0984a abstractC0984a) {
        Log.d(this.TAG, "initRecordingSetting: ", new Object[0]);
        L3.l.g().m("start_record_init_setting");
        D4.i.f1850a.put("start_videorecord_cost", Long.valueOf(System.currentTimeMillis()));
        this.mUserRecordSetting.f15708l.set(isCaptureIntent() ? -1 : 0);
        initBluetoothSco();
        aiAudioV3State(true, this.mAiAudio);
        this.mUserRecordSetting.a();
        if (isCaptureIntent()) {
            getActivityOpt().ifPresent(new Q(this, 0));
        }
        this.mSubtitilAndTag.f15696c = null;
        com.android.camera.module.video.B b4 = this.mUserRecordSetting;
        b4.f15697A = null;
        b4.f15705i = new C3134a(Global.getContext());
        getActivityOpt().ifPresent(new S(this, 0));
        this.mUserRecordSetting.f15716t = Ag.c.u(this.mCameraManager.G0(), ((C3305a) this.mAppStateMgr).f28147c, 0);
        this.isMaxFileSizeReached = false;
        this.mAsyncInitRecorder = true;
        Single singleSubscribeOn = Single.fromCallable(new Callable() { // from class: com.android.camera.module.T
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f15605a.lambda$initRecordingSetting$22();
            }
        }).subscribeOn(Schedulers.io());
        Scheduler scheduler = CameraSchedulers.sMainThreadScheduler;
        final Single map = singleSubscribeOn.unsubscribeOn(scheduler).observeOn(CameraSchedulers.sCameraSetupScheduler).onTerminateDetach().map(new Function() { // from class: com.android.camera.module.U
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return this.f15608a.lambda$initRecordingSetting$23(abstractC0984a, (Boolean) obj);
            }
        });
        if (this.mExcludeScreenRecorderQualityFps > 0) {
            map = Single.fromCallable(new Callable() { // from class: com.android.camera.module.V
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(this.f15609a.isScreenRecorderRecording());
                }
            }).subscribeOn(Schedulers.io()).unsubscribeOn(scheduler).observeOn(scheduler).flatMap(new Function() { // from class: com.android.camera.module.W
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return this.f15619a.lambda$initRecordingSetting$24(map, (Boolean) obj);
                }
            });
        }
        this.mStartRecordDisposable = map.observeOn(scheduler).onTerminateDetach().subscribe(new X(0, this, abstractC0984a));
    }

    private boolean is60FPSSupported() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        return C0998h.o0(this.mUserRecordSetting.b, capabilities) || C0998h.r0(capabilities) || C0998h.E0(this.mUserRecordSetting.b, 60, capabilities);
    }

    private boolean isBackCameraSwitchingAllowedDuringZooming() {
        if (C3294f.t()) {
            return false;
        }
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        C2291D c2291d = (C2291D) Z.a.i().v(C2291D.class);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (!C3593b.u()) {
            return false;
        }
        int i10 = this.mModuleIndex;
        if ((i10 != 162 && i10 != 169) || com.android.camera.data.data.h.A0(i10)) {
            return false;
        }
        if (com.android.camera.data.data.h.A0(this.mModuleIndex) && !c2291d.k(this.mModuleIndex)) {
            return false;
        }
        if (com.android.camera.data.data.j.d0(this.mModuleIndex, this.mCameraManager.getCapabilities()) || this.mRecordRuntimeInfo.f15799f || this.mRecordRuntimeInfo.f15797a || abstractC0984aR == null || abstractC0984aR.f6950a == F3.f.T().l()) {
            return false;
        }
        return Z.a.f().O() || !C0998h.b2(this.mCameraManager.getCapabilities());
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    @JacocoIgnore(ignore = false, key = "isDoviHdrEisSupported", type = 2)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean isDoviHdrEisSupported() {
        boolean z4;
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if (capabilities != null) {
            if (capabilities.f7198S4 == null) {
                d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21134x3;
                if (capabilities.B0(j10.b())) {
                    Boolean bool = (Boolean) d6.K.g(capabilities.d, j10, 57005);
                    capabilities.f7198S4 = Boolean.valueOf(bool != null && bool.booleanValue());
                } else {
                    capabilities.f7198S4 = Boolean.FALSE;
                }
            }
            z4 = capabilities.f7198S4.booleanValue();
        }
        Log.d(this.TAG, A.O.b("isDoviHdrEisSupported: ", z4), new Object[0]);
        return z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @JacocoIgnore(ignore = false, key = "isEnableVideoPreviewThumbnail", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean isEnableVideoPreviewThumbnail() {
        boolean z4;
        if (isPurePreview()) {
            boolean z7 = C3593b.f29847h;
            z4 = C3593b.C0436b.f29857a.e.O3();
        }
        boolean z10 = C3593b.f29847h;
        boolean zH1 = z4 & C3593b.C0436b.f29857a.e.H1() & (!Xe.u.O(com.android.camera.module.video.y.f15822a, this.mUserRecordSetting.f15704h)) & (!this.mUserRecordSetting.h()) & (!this.mUserRecordSetting.i()) & (!com.android.camera.data.data.h.b1());
        return this.mCallback != null ? zH1 & (!r4.isActivityPaused()) : zH1;
    }

    private boolean isFrontCameraSwitchingAllowedDuringZooming() {
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.u()) {
            f0.e0 e0Var = (f0.e0) Z.a.i().v(f0.e0.class);
            if (e0Var.b && e0Var.f21833j && this.mModuleIndex == 162 && !this.mRecordRuntimeInfo.f15799f && !this.mRecordRuntimeInfo.f15797a && abstractC0984aR != null && abstractC0984aR.f6950a != F3.f.T().l()) {
                return true;
            }
        }
        return false;
    }

    private boolean isHighSpecVideo(int i10, int i11) {
        boolean z4 = C3593b.f29847h;
        int[] iArrA0 = C3593b.C0436b.f29857a.e.A0();
        if (iArrA0 == null) {
            return false;
        }
        int i12 = iArrA0[0];
        return i10 > i12 || (i10 == i12 && i11 >= iArrA0[1]);
    }

    private boolean isInRecording() {
        return (getModuleIndex() == 162 || getModuleIndex() == 180) && this.mRecordRuntimeInfo.f15799f;
    }

    @JacocoIgnore(ignore = false, key = "isSatFallbackEnable", type = 2)
    private boolean isSATTargetZooming() {
        return this.mCameraManager.k() != 0 && shouldCheckSatFallbackState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public boolean isScreenRecorderRecording() {
        int i10;
        Uri uri = Uri.parse("content://screenrecorder/recorder_state");
        if (Global.getContext().getPackageManager().resolveContentProvider(uri.getAuthority(), PackageManager.ComponentInfoFlags.of(0L)) == null) {
            Log.d(this.TAG, "isScreenRecorderRecording, screen recorder provider not exist.", new Object[0]);
            return false;
        }
        Cursor cursorQuery = Global.getContext().getContentResolver().query(uri, null, null, null);
        if (cursorQuery != null) {
            if (cursorQuery.moveToNext()) {
                i10 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("miui_screen_recorder_state"));
                Log.d(this.TAG, C0644w3.i("isScreenRecorderRecording, state: ", i10), new Object[0]);
            } else {
                i10 = 0;
            }
            cursorQuery.close();
        } else {
            i10 = 0;
        }
        return i10 == 1;
    }

    private boolean isStreamingRequested() {
        return C1116f.l(Z.a.f().f21575t);
    }

    private boolean isThumbnailUpdated(Uri uri) {
        Uri uri2 = this.mCallback.rf() != null ? this.mCallback.rf().f187a : null;
        return (uri2 == null || uri == null || ContentUris.parseId(uri2) != ContentUris.parseId(uri)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$alertExcludeScreenRecoder$14(String str, c1 c1Var) {
        c1Var.alertRecommendDescTip("record_exclude_screen_recorder_quality", 0, Global.getContext().getString(R.string.gsc, str), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Boolean lambda$captureIntentRelated$40(FragmentActivity fragmentActivity) {
        Intent intent = fragmentActivity.getIntent();
        boolean z4 = false;
        if (intent != null && intent.getBooleanExtra("android.intent.extra.quickCapture", false)) {
            z4 = true;
        }
        return Boolean.valueOf(z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$checkLapseError$8(FragmentActivity fragmentActivity) {
        com.android.camera.ui.f0 f0VarA = com.android.camera.ui.f0.a(fragmentActivity);
        int i10 = ((C3305a) this.mAppStateMgr).f28147c;
        f0VarA.getClass();
        f0VarA.b(i10, 17, Global.getApplication().getString(R.string.gpm), 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkLapseError$9() {
        getActivityOpt().ifPresent(new S(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$directRecordingWhenModeChanged$12() {
        onShutterButtonClick(170);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doStop$34(S3.e eVar) {
        eVar.rd(Global.getContext(), getModuleIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doStop$35() {
        updateZoomButtonForRecording(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$doStopUI$33(c1 c1Var) {
        this.mSubtitilAndTag.f15696c = c1Var.getVideoTagContent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$getOnTagsListener$13(Uri uri, String str, ContentValues contentValues, boolean z4, boolean z7, String str2, List list) {
        if (this.mCallback != null) {
            Location locationC = q3.b.j().f27599a.c();
            if (locationC == null) {
                locationC = q3.b.j().f27599a.e();
            }
            int iB = r9.d.b();
            E.a aVar = new E.a();
            aVar.f23509a = uri;
            aVar.f23474r = str;
            aVar.f23476t = contentValues;
            aVar.f23477u = z4;
            aVar.f23478v = z7;
            aVar.f23517l = locationC;
            aVar.f23479w = iB;
            aVar.f23475s = str2;
            aVar.f23480x = list;
            aVar.f23516k = this.mHandler;
            this.mCallback.L2().e(aVar.a(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initRecorder$2(FragmentActivity fragmentActivity) {
        parseIntent(fragmentActivity.getIntent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initRecorder$3(FragmentActivity fragmentActivity) {
        this.mUserRecordSetting.f15705i.g(fragmentActivity.getIntent(), isCaptureIntent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initRecorder$4(int i10) {
        AudioSystem.setParameters("video_rotation=" + i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initRecordingSetting$20(FragmentActivity fragmentActivity) {
        parseIntent(fragmentActivity.getIntent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initRecordingSetting$21(FragmentActivity fragmentActivity) {
        this.mUserRecordSetting.f15705i.g(fragmentActivity.getIntent(), isCaptureIntent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Boolean lambda$initRecordingSetting$22() throws Exception {
        Log.d(this.TAG, "initRecordingSetting: initializeRecorder start", new Object[0]);
        com.android.camera.module.video.p pVarH = this.mRecorderController.h(true, this.mAiAudio, Global.getContext(), this.mModuleIndex, false);
        Log.d(this.TAG, "initRecordingSetting: initializeRecorder end, succeed: " + pVarH.f15785c, new Object[0]);
        L3.l.g().c("start_record_init_setting");
        return Boolean.valueOf(pVarH.f15785c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Boolean lambda$initRecordingSetting$23(AbstractC0984a abstractC0984a, Boolean bool) throws Exception {
        this.mAsyncInitRecorder = false;
        if (bool.booleanValue()) {
            com.android.camera.module.video.x xVar = this.mRecorderController;
            boolean zIsEnableVideoPreviewThumbnail = isEnableVideoPreviewThumbnail();
            vb.p pVar = xVar.f15811a;
            if (pVar != null) {
                pVar.c(zIsEnableVideoPreviewThumbnail);
            }
        }
        if (bool.booleanValue()) {
            if (this.mRecorderController.n(abstractC0984a.f6950a, this.mUserRecordSetting)) {
                startAIAudio();
                startCameraDeviceRecording(abstractC0984a);
                String str = com.android.camera.module.video.j.f15768h;
                com.android.camera.module.video.j jVar = j.b.f15774a;
                int i10 = jVar.b;
                if (i10 == 180 || i10 == 164) {
                    if (C0628t2.f402f.d) {
                        boolean z4 = BatteryDetector.f12065j;
                        boolean z7 = BatteryDetector.a.f12072a.f12068f <= 2;
                        C1292d c1292d = (C1292d) Z.a.a().v(C1292d.class);
                        if (Z3.a.h()) {
                            c1292d.getClass();
                            C1292d.k();
                            if (z7) {
                                jVar.b();
                                if (z7) {
                                    jVar.f15772g = true;
                                    Log.d("DecibelController", "neededReleaseWhenRecording, set need restart audio map", new Object[0]);
                                }
                            }
                        }
                    }
                }
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ SingleSource lambda$initRecordingSetting$24(Single single, Boolean bool) throws Exception {
        if (!bool.booleanValue()) {
            return single;
        }
        alertExcludeScreenRecoder(this.mExcludeScreenRecorderQualityFps);
        return Single.just(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initRecordingSetting$25(AbstractC0984a abstractC0984a, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            onRecordStarted();
            return;
        }
        onStartRecorderFail();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.Y3() && com.android.camera.data.data.m.e(this.mUserRecordSetting.b)) {
            notifyThermal4KRecordStop(abstractC0984a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$isZoomSegmentEnabled$56(f0.Y y10) {
        return Boolean.valueOf(y10.isSwitchOn(this.mModuleIndex));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyFirstFrameArrived$59() {
        updatePreferenceTrampoline(X.j.f9988h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyFirstFrameArrived$60(e1 e1Var) {
        e1Var.updateConfigItem(194);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyFirstFrameArrived$61() {
        e1.impl().ifPresent(new com.android.camera.features.mode.capture.p(8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyFirstFrameArrived$64(e1 e1Var) {
        e1Var.enableTopBarItem(true, 193);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCameraAbnormal$57() {
        stopVideoRecording(true);
    }

    private /* synthetic */ void lambda$onCameraOpened$0() {
        this.mUserRecordSetting.f15699C++;
        Log.d(this.TAG, "[VideoSwitch] onCameraOpened: sensorSwitch = " + this.mUserRecordSetting.f15699C, new Object[0]);
    }

    private void lambda$onCameraOpened$1() {
        updateZoomButtonForRecording(true);
        Log.d(this.TAG, "[VideoSwitch] onCameraOpened: updateZoomButtonForRecording", new Object[0]);
        com.android.camera.module.video.x xVar = this.mRecorderController;
        if (xVar != null) {
            int i10 = xVar.f15820m.get();
            String str = this.TAG;
            StringBuilder sbG = Mf.f.g(i10, "[VideoSwitch] runContinuesVideoRecording: isPreviousSwitch = ", ",current camera id = ");
            sbG.append(F3.f.T().f2680a.f2662a);
            Log.d(str, sbG.toString(), new Object[0]);
            com.android.camera.module.video.x xVar2 = this.mRecorderController;
            int iCalculateCodecFlip = calculateCodecFlip();
            xVar2.getClass();
            Log.d("RecorderController", "updateCodecMirror", new Object[0]);
            try {
                xVar2.f15811a.i(iCalculateCodecFlip);
            } catch (IllegalStateException unused) {
                Log.e("RecorderController", "failed to pause media recorder", new Object[0]);
            }
        }
    }

    private /* synthetic */ void lambda$onCameraPickerClicked$71() {
        this.mCameraManager.r().m1();
    }

    private /* synthetic */ void lambda$onInactive$10() {
        pauseRecording(false);
        this.mUserRecordSetting.f15699C++;
        Log.d(this.TAG, "[VideoSwitch] onInactive: sensorSwitch = " + this.mUserRecordSetting.f15699C, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onNewUriArrived$51() {
        V3.B.impl().ifPresent(new V1.x(21));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRecordStarted$26(O0 o02) {
        o02.onStart();
        this.mSubtitilAndTag.a(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$onStartRecordButtonClick$6(InterfaceC1065d0 interfaceC1065d0) {
        return Boolean.valueOf(interfaceC1065d0.Wb(7, 251));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStartRecorderSucceed$27(InterfaceC1160a interfaceC1160a) {
        interfaceC1160a.ab(getZoomManager().F());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareRecordingUI$15(O0 o02) {
        o02.le(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareRecordingUI$16(InterfaceC1160a interfaceC1160a) {
        interfaceC1160a.ab(getZoomManager().F());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareRecordingUI$17(V3.J j10) {
        j10.Te(this.mModuleIndex, getActualCameraId(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareRecordingUI$18(S3.e eVar) {
        eVar.E4(Global.getContext(), getModuleIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareRecordingUI$19() {
        Global.getContext();
        N3.c(this.mModuleIndex, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$reCheckFastMotionConfig$37(Object obj) {
        ((V3.B) obj).Fd(new boolean[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$recheckAiAudioConfig$70(boolean z4, V3.B b4) {
        b4.A8(false);
        if (z4) {
            b4.be(this.mModuleIndex, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$releaseResources$52() {
        Log.v(this.TAG, "[WTP] releaseResources auto zoom: E");
        String str = com.android.camera.module.video.j.f15768h;
        j.b.f15774a.b();
        C0646x0 c0646x0 = this.mAvailableSpaceController.b;
        if (c0646x0 != null) {
            synchronized (c0646x0.f423c) {
                try {
                    C1119i c1119i = c0646x0.e;
                    if (c1119i != null) {
                        c1119i.a();
                        c0646x0.e = null;
                    }
                    Log.d("CalculateAvailableSpace", "X: stopCalculate", new Object[0]);
                } finally {
                }
            }
        }
        Log.v(this.TAG, "[WTP] releaseResources auto zoom: X");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$runContinuesVideoRecording$66() throws Exception {
        Log.d(this.TAG, "[VideoSwitch] runContinuesVideoRecording step1", new Object[0]);
        updatePreferenceTrampoline(X.j.f9989i);
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$runContinuesVideoRecording$67(boolean z4, Boolean bool) throws Exception {
        Log.d(this.TAG, "[VideoSwitch] runContinuesVideoRecording: step2", new Object[0]);
        this.mCameraManager.r().r0();
        if (z4) {
            resumeRecording();
        }
        this.mRecordRuntimeInfo.f15800g = false;
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runContinuesVideoRecording$68(Boolean bool) throws Exception {
        Log.d(this.TAG, "[VideoSwitch] runContinuesVideoRecording: success", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runContinuesVideoRecording$69(Throwable th2) throws Exception {
        Log.d(this.TAG, "[VideoSwitch] runContinuesVideoRecording: error", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startVideoRecordingIfNeeded$11() {
        onShutterButtonClick(this.mModuleStateMgr.t());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopVideoRecording$30() {
        doStop(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopVideoRecording$32(V3.J j10) {
        j10.Te(this.mModuleIndex, getActualCameraId(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$takeVideoSnapShoot$47(FragmentActivity fragmentActivity) {
        com.android.camera.ui.f0 f0VarA = com.android.camera.ui.f0.a(fragmentActivity);
        f0VarA.getClass();
        f0VarA.b(0, 17, Global.getApplication().getString(R.string.gsq), 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String lambda$trackProVideoInfo$39(A0 a02) {
        e0.q qVarF = Z.a.f();
        return a02.getComponentValue(qVarF.B(qVarF.f21573r));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$trigerScanFile$38(boolean z4) {
        String strD = this.mUserRecordSetting.f15705i.d();
        if (!z4 || TextUtils.isEmpty(strD)) {
            return;
        }
        MediaScannerConnection.scanFile(Global.getContext(), new String[]{strD}, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateAutoHibernationFirstRecordingTime$58(InterfaceC1070g interfaceC1070g) {
        interfaceC1070g.of(this.mRecordRuntimeInfo.d, this.mRecordingSecondTime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String lambda$updateExposureTime$48(A0 a02) {
        e0.q qVarF = Z.a.f();
        return a02.getComponentValue(qVarF.B(qVarF.f21573r));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateExposureTime$49(String str, AbstractC0984a abstractC0984a) {
        abstractC0984a.B0(Long.parseLong(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$updateMotionDetectionRect$55(S0 s02) {
        boolean z4;
        if (this.mCameraManager != null) {
            Log.d(this.TAG, "Screen coordinate system   rect   =   " + s02.Q4(), new Object[0]);
            Rect rectTranslateRect = translateRect(s02.Q4());
            Log.d(this.TAG, B2.f(rectTranslateRect, "Stream coordinate system   rect   =   "), new Object[0]);
            P5.G gN = this.mCameraManager.N();
            P5.H h10 = gN.f6521a;
            if (rectTranslateRect != null) {
                h10.f6657a3 = rectTranslateRect;
                z4 = true;
            } else {
                h10.getClass();
                z4 = false;
            }
            Log.d("CameraConfigManager", "setMotionDetectionArea: " + gN.f6521a.f6657a3 + "  , changed: " + z4, new Object[0]);
            gN.c().ifPresent(new C1025v(gN, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateRecordStateWhenStopRecording$36(O0 o02) {
        if (this.mRecordRuntimeInfo.f15804k) {
            o02.B2(1);
        } else {
            if (VideoBase.VIDEO_MODE_FILM_EXPOSUREDELAY.equals(this.mUserRecordSetting.e)) {
                return;
            }
            o02.onFinish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$updateRecordingTimeUI$45(String str, c1 c1Var) {
        c1Var.updateRecordingTime(str);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.f4()) {
            L0.impl().ifPresent(new B0(str, 3));
        }
        if (((C3305a) this.mAppStateMgr).e) {
            int i10 = this.mModuleIndex;
            if (i10 == 162 || i10 == 180 || i10 == 164 || i10 == 227 || i10 == 214 || i10 == 172) {
                InterfaceC1070g.impl().ifPresent(new com.android.camera.features.mode.capture.n(str, 1));
            }
        }
    }

    private boolean needDisableEISAndOIS() {
        boolean z4 = com.android.camera.data.data.h.t0() || com.android.camera.data.data.h.u0() || (com.android.camera.data.data.h.b1() && !isDoviHdrEisSupported());
        Optional map = Optional.ofNullable(this.mCameraManager).map(new C0627t1(0)).map(new C0665b0(14)).map(new C0561g(15));
        Boolean bool = Boolean.FALSE;
        boolean z7 = ((Boolean) map.orElse(bool)).booleanValue() && !((Boolean) Optional.ofNullable(this.mCameraManager).map(new C0627t1(0)).map(new C0627t1(14)).map(new H0(13)).orElse(bool)).booleanValue();
        if (!z4 || !z7) {
            return false;
        }
        Log.d(this.TAG, "videoStabilization: disabled EIS and OIS when HDR10+ and HDR are opened at the same time.", new Object[0]);
        return true;
    }

    private boolean needMirrorForCover() {
        int i10;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        return c3593b.e.d5() && this.mCameraManager.x0() && ((i10 = this.mModuleIndex) == 162 || i10 == 169 || i10 == 207) && !((isEnableVideoPreviewThumbnail() && c3593b.e.O3()) || com.android.camera.data.data.o.J());
    }

    @JacocoForceIgnore
    private void notifyThermal4KRecordStop(AbstractC0984a abstractC0984a) {
        com.android.camera.module.video.x xVar = this.mRecorderController;
        int i10 = abstractC0984a.f6950a;
        com.android.camera.module.video.B b4 = this.mUserRecordSetting;
        xVar.getClass();
        V3.a(this.mUserRecordSetting.b, com.android.camera.module.video.x.f(i10, b4));
    }

    private void onCameraOpened() {
        C0996g capabilities;
        Log.d(this.TAG, "onCameraOpened: E", new Object[0]);
        if (this.mModuleIndex == 162) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.S0();
        }
        Log.d(this.TAG, "[VideoSwitch] onCameraOpened: isVideoRecordingSwitch = false", new Object[0]);
        com.android.camera.module.video.A a10 = this.mSubtitilAndTag;
        int i10 = this.mModuleIndex;
        a10.getClass();
        a10.f15695a = ((f0.h0) Z.a.i().v(f0.h0.class)).isSwitchOn(i10);
        com.android.camera.module.video.A a11 = this.mSubtitilAndTag;
        int i11 = this.mModuleIndex;
        boolean zX0 = this.mCameraManager.x0();
        a11.getClass();
        K3 k3V = com.android.camera.data.data.h.V(i11, zX0);
        a11.b = k3V.f92a && !k3V.b && com.android.camera.data.data.h.h1();
        updateAutoHibernation();
        int i12 = this.mUserRecordSetting.b;
        int i13 = com.android.camera.module.video.D.b;
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.e5() && (C0996g.f() <= i12 || i12 == 1)) {
            N9.f.b(c3593b.e.s());
            N9.f.g(162L);
        } else if (com.android.camera.data.data.m.e(i12)) {
            N9.f.b(c3593b.e.r());
            N9.f.g(162L);
        }
        initializeFocusManager();
        this.mCameraManager.W0(isVideoBokehEnabled());
        updateBeauty();
        initRecorder();
        this.mRecordRuntimeInfo.getClass();
        this.mEnableVideoSnapshot = !isEnableScreenShot(this.mUserRecordSetting.k(this.mCameraManager.getCapabilities(), this.mModuleIndex, this.mCameraManager));
        if (isDeparted()) {
            Log.d(this.TAG, "isDeparted", new Object[0]);
            Log.d(this.TAG, "onCameraOpened: X", new Object[0]);
            return;
        }
        startCameraSession(true);
        String str = com.android.camera.module.video.j.f15768h;
        j.b.f15774a.c();
        com.android.camera.module.video.e eVar = this.mAvailableSpaceController;
        int moduleIndex = getModuleIndex();
        Context context = Global.getContext();
        long j10 = this.mBitRate;
        if (moduleIndex == 164) {
            eVar.f15758a = j10;
            if (eVar.b == null) {
                C0646x0 c0646x0 = new C0646x0(context, j10);
                eVar.b = c0646x0;
                c0646x0.b = eVar;
            }
            C0646x0 c0646x02 = eVar.b;
            if (c0646x02 != null) {
                Log.d("CalculateAvailableSpace", "E: startCalculate", new Object[0]);
                synchronized (c0646x02.f423c) {
                    try {
                        C1119i c1119i = c0646x02.e;
                        if (c1119i != null) {
                            c1119i.f10121c = 5;
                            c1119i.f10124h = 150;
                            c1119i.e = Integer.MAX_VALUE;
                            c1119i.b(new C0641w0(c0646x02));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                Log.d("CalculateAvailableSpace", "X: startCalculate", new Object[0]);
            }
        } else {
            eVar.getClass();
        }
        Global.getContext();
        N3.d(getModuleIndex());
        if (!this.mCameraManager.x0() && (capabilities = this.mCameraManager.getCapabilities()) != null) {
            if (capabilities.f7380s1 == null) {
                d6.J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f20946O;
                Byte b4 = capabilities.B0(j11.b()) ? (Byte) d6.K.g(capabilities.d, j11, d6.K.f20871a) : null;
                Log.d("CameraCapabilities", "isFovcSupported: " + b4, new Object[0]);
                capabilities.f7380s1 = Boolean.valueOf(b4 != null && b4.byteValue() == 1);
            }
            if (capabilities.f7380s1.booleanValue()) {
                this.mFovcEnabled = this.mOperatingMode != 0;
            }
        }
        Log.d(this.TAG, "onCameraOpened: X", new Object[0]);
    }

    private void onRecordStarted() {
        O0.impl().ifPresent(new C0745z(this, 15));
        L3.l.g().p(L3.a.f4669a0, L3.a.f4667Z);
        D4.i.b("start_videorecord_cost");
        onStartRecorderSucceed();
        com.android.camera.data.data.v.y();
        this.mHandler.removeMessages(60);
        this.mHandler.sendEmptyMessage(60);
        if (C3593b.C0436b.f29857a.e.N6()) {
            P9.c.b().i(this.mBoostHandle);
        }
    }

    private void onStartRecordButtonClick(int i10) {
        if (checkRecordButtonCondition()) {
            this.mModuleStateMgr.q(i10);
            long jC = com.android.camera.data.data.m.c(this.mModuleIndex);
            Log.d(this.TAG, "mModuleIndex : " + this.mModuleIndex + "  ;timeDelayRecord : " + jC, new Object[0]);
            boolean z4 = jC > 0;
            boolean zIsMusicActive = ((AudioManager) Global.getContext().getSystemService("audio")).isMusicActive();
            C1540c.b();
            if (zIsMusicActive) {
                if (!z4) {
                    jC = 300;
                    z4 = true;
                }
                Log.d(this.TAG, V1.A.c(jC, "onStartRecordButtonClick: isMusicBackground, timeDelayRecord="), new Object[0]);
            }
            playCameraSound(2);
            C1439d.f().r();
            if (!z4 && ((Boolean) InterfaceC1065d0.impl().map(new C0597n0(16)).orElse(Boolean.FALSE)).booleanValue()) {
                X3.e.impl().ifPresent(new C1527n(9));
            }
            F3.s sVarI0 = this.mCameraManager.I0();
            if (sVarI0 != null && sVarI0.H0()) {
                LogU.i(this.TAG, "onShutterButtonClick: startVideoRecording");
                if (z4) {
                    delayTriggerShooting(jC);
                    return;
                } else {
                    startVideoRecording();
                    return;
                }
            }
            Log.v(this.TAG, "wait for autoFocus");
            this.mInStartingFocusRecording = true;
            this.mHandler.sendEmptyMessageDelayed(55, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            if (z4) {
                delayTriggerShooting(jC);
            }
        }
    }

    private void prepareRecordingUI() {
        Log.d(this.TAG, "prepareRecordingUI: ", new Object[0]);
        this.mPrepareRecording = true;
        L3.l.g().m("start_record_ui_prepare");
        enableCameraControls(false);
        O0.impl().ifPresent(new c0(this, 1));
        this.mSubtitilAndTag.a(0);
        getZoomManager().d1();
        InterfaceC1160a.impl().ifPresent(new H2(this, 15));
        if (com.android.camera.data.data.j.V()) {
            V3.J.impl().ifPresent(new C0690h1(this, 11));
        }
        this.mCameraManager.a1(true);
        S3.e.impl().ifPresent(new C0591m(this, 16));
        Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new O1(this, 21));
        L3.l.g().c("start_record_ui_prepare");
    }

    private void reCheckFastMotionConfig() {
        if (this.mUserRecordSetting.d) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.q0() || c3593b.r0()) {
                V3.B.impl().ifPresent(new com.android.camera.features.mode.capture.f(11));
            }
        }
    }

    private void readVideoPreferences() {
        this.mUserRecordSetting.l(this.mCameraManager.r().f6950a, this.mModuleIndex, this.mCallback.Zb(), Ag.c.u(this.mCameraManager.G0(), ((C3305a) this.mAppStateMgr).f28147c, 0));
        checkLapseError();
        this.mTrackInfoBuilder.f3430a.f3414h = this.mUserRecordSetting.f15702f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void recheckAiAudioConfig(boolean z4) {
        this.mPreMicsBlockingState = false;
        V3.B.impl().ifPresent(new A.K(this, z4, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseAiAudio() {
        C1560b c1560b = this.mAiAudio;
        if (c1560b != null) {
            c1560b.g(false);
            aiAudioV3State(false, null);
            C1560b c1560b2 = this.mAiAudio;
            c1560b2.d = null;
            c1560b2.f15740k = 0;
            c1560b2.getClass();
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.Z() && c1560b2.f() && c1560b2.b != null) {
                ((C1292d) Z.a.a().v(C1292d.class)).getClass();
                C1292d.k();
                c1560b2.d = null;
                Log.d("AiAudioController", "releaseAudioEffects", new Object[0]);
                Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new RunnableC1561c(c1560b2));
            }
        }
    }

    private void requestVideoCover() {
        boolean zSupportVideoCover = supportVideoCover();
        De.c cVar = De.c.f1938a;
        if (zSupportVideoCover) {
            C3090f c3090fCf = this.mCallback.Cf();
            if (com.android.camera.data.data.v.x(this.mModuleIndex)) {
                cVar = De.c.b;
            }
            c3090fCf.w(cVar, Boolean.TRUE);
            return;
        }
        if (isEnableVideoPreviewThumbnail()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.O3()) {
                return;
            }
            this.mCallback.Cf().w(cVar, Boolean.TRUE);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    private void resetFocusState() {
        if (3 != this.mVideoFocusMode) {
            F3.s sVarI0 = this.mCameraManager.I0();
            if (sVarI0 != null) {
                sVarI0.d0();
            }
            if (this.mModuleStateMgr.isPaused() || this.mCallback.isActivityPaused()) {
                return;
            }
            InterfaceC1087o0.impl().ifPresent(new Zc.c(11));
            setVideoFocusMode(3, false);
            updatePreferenceInWorkThread(14);
        }
    }

    private void runContinuesVideoRecording(final boolean z4) {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.mContinousRecordDisposable = compositeDisposable;
        compositeDisposable.add(Single.fromCallable(new Callable() { // from class: com.android.camera.module.e0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f15649a.lambda$runContinuesVideoRecording$66();
            }
        }).subscribeOn(CameraSchedulers.sCameraSetupScheduler).observeOn(CameraSchedulers.sMainThreadScheduler).map(new Function() { // from class: com.android.camera.module.f0
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return this.f15651a.lambda$runContinuesVideoRecording$67(z4, (Boolean) obj);
            }
        }).subscribe(new Y0(this, 6), new C0569h2(this, 5)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Uri saveVideo(boolean z4, boolean z7, C3134a c3134a) {
        Uri uri = c3134a.f27439a;
        if (this.mCallback == null) {
            LogK.w(this.TAG, "saveVideo: failed to save " + uri);
            return uri;
        }
        this.mUserRecordSetting.f15705i.j(System.currentTimeMillis());
        LogK.w(this.TAG, "saveVideo: uri=" + uri + " isFinal=" + z4 + ", isSync= " + z7);
        if (!z7) {
            applyTags(getOnTagsListener(uri, null, c3134a.d, z4));
            return uri;
        }
        Location locationC = q3.b.j().f27599a.c();
        if (locationC == null) {
            locationC = q3.b.j().f27599a.e();
        }
        int iB = r9.d.b();
        E.a aVar = new E.a();
        aVar.f23509a = uri;
        aVar.f23474r = null;
        aVar.f23476t = c3134a.d;
        aVar.f23477u = false;
        aVar.f23478v = false;
        aVar.f23517l = locationC;
        aVar.f23479w = iB;
        aVar.f23475s = null;
        aVar.f23480x = null;
        return this.mCallback.L2().g(aVar.a());
    }

    @JacocoForceIgnore
    private void showPostProcessIfNeed() {
        if (this.mRecordRuntimeInfo.f15804k) {
            O0.impl().ifPresent(new a2.i(14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void startAIAudio() {
        AudioParaManger audioParaManger;
        Log.d(this.TAG, "startAIAudio: ", new Object[0]);
        L3.l.g().m("start_record_start_ai_audio");
        AudioSystem.setParameters("video_rotation=" + getOrientationAtRecordStart());
        this.mRecordRuntimeInfo.f15805l = getOrientationAtRecordStart();
        C1560b c1560b = this.mAiAudio;
        c1560b.d = this.mMicsBlockingListener;
        c1560b.f15740k = 0;
        c1560b.getClass();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if ((D.a.b() || C2792a.e()) && c1560b.f15738i && c1560b.f() && !C2792a.g() && (audioParaManger = c1560b.b.f1835a) != null) {
            audioParaManger.start();
            Log.d("AiAudioParameterManager", "start: AiAudioParamManager", new Object[0]);
        }
        if (this.mModuleIndex == 162) {
            C1560b c1560b2 = this.mAiAudio;
            if (c1560b2.f15745p == 0.0f || c1560b2.f15746q == 0.0f) {
                this.mAiAudio.f15745p = C0998h.k0(this.mCameraManager.getCapabilities(), false);
                this.mAiAudio.f15746q = C0998h.k0(this.mCameraManager.getCapabilities(), true);
            }
        }
        L3.l.g().c("start_record_start_ai_audio");
    }

    @JacocoIgnore(ignore = false, key = "isSupportBluetoothHeadsetMic", type = 0)
    private void startBluetoothSco() {
        if (this.mRecordRuntimeInfo.f15799f) {
            return;
        }
        if (this.mCallback.isActivityPaused()) {
            C1540c.a();
        } else {
            U.a.a(getModuleIndex());
        }
    }

    private void startCameraDeviceRecording(AbstractC0984a abstractC0984a) {
        Log.d(this.TAG, "startCameraDeviceRecording: ", new Object[0]);
        L3.l.g().m("start_record_device_record");
        updatePreferenceTrampoline(X.j.f9989i);
        if (isDeviceAndModuleAlive()) {
            if (L.f15593a == 172) {
                abstractC0984a.Z0();
            } else {
                if (this.mModuleIndex == 169) {
                    boolean z4 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.e.getClass();
                }
                abstractC0984a.g1(false);
            }
            boolean z7 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            c3593b.S0();
            LogK.i(this.TAG, "startVideoRecording process done");
            e0.q qVarF = Z.a.f();
            N9.f.i(13, Integer.valueOf(qVarF.B(qVarF.f21573r)), Integer.valueOf(F3.f.T().f2680a.f2662a), Long.valueOf(System.currentTimeMillis()));
            Trace.endSection();
            L3.l.g().c("start_record_device_record");
            String componentValue = ((C1297f0) Z.a.a().v(C1297f0.class)).getComponentValue(this.mModuleIndex);
            Log.d(this.TAG, N2.g("[VideoSwitch] save quality = ", componentValue), new Object[0]);
            Z.a.f().f21570o = componentValue;
            this.mRecordRuntimeInfo.f15799f = true;
            a.C0047a c0047a = this.mTrackInfoBuilder;
            c3593b.S0();
            Hb.a aVar = c0047a.f3430a;
            String str = aVar.f3428v;
            if (str == null || !str.equalsIgnoreCase("null")) {
                aVar.f3428v = "null";
            }
        }
    }

    @JacocoForceIgnore
    private void startVideoRecordingIfNeeded() {
        if (!directRecordingWhenModeChanged() && this.mCallback.Zb().c()) {
            FragmentActivity activity = getActivity();
            if (activity == null || !activity.hasWindowFocus()) {
                Log.d(this.TAG, "startVideoRecordingIfNeeded: reject by dialog. pause:%b", Boolean.valueOf(this.mCallback.isActivityPaused()));
                return;
            }
            if (this.mCallback.Zb().o()) {
                activity.getIntent().removeExtra("android.intent.extra.TIMER_DURATION_SECONDS");
                return;
            }
            activity.getIntent().removeExtra("android.intent.extra.CAMERA_OPEN_ONLY");
            if (this.mCallback.d1()) {
                return;
            }
            this.mHandler.postDelayed(new Z(this, 1), 1500L);
            this.mCallback.v2();
        }
    }

    private boolean supportVideoCover() {
        int i10 = this.mModuleIndex;
        if (i10 == 180 && ((n0) Z.a.i().v(n0.class)).isSwitchOn(i10)) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        int iH6 = c3593b.e.H6();
        boolean zH = this.mUserRecordSetting.h();
        boolean zI = this.mUserRecordSetting.i();
        boolean z7 = (isCaptureIntent() || com.android.camera.data.data.j.H() || isPurePreview()) ? false : true;
        boolean z10 = (iH6 & 1) > 0 && zH && z7;
        boolean z11 = (iH6 & 2) > 0 && zI && z7;
        boolean z12 = (iH6 & 4) > 0 && z7;
        boolean z13 = (iH6 & 8) > 0;
        boolean z14 = (iH6 & 16) > 0 && z7;
        boolean z15 = z12 && ((a.j) c3593b.f29855g.d()).f3103a != Ge.a.f3099f && (com.android.camera.data.data.h.t0() || com.android.camera.data.data.h.v0() || com.android.camera.data.data.h.u0() || (com.android.camera.data.data.h.b1() && z13));
        if (C2801f.f23014a < 8) {
            return z15 || z10 || z11 || z14;
        }
        if (z10 || z11) {
            if (z15) {
                return true;
            }
            if ((com.android.camera.data.data.j.c0(this.mModuleIndex) && zH) || zI) {
                return true;
            }
        }
        return z14;
    }

    private void takePreviewSnapShoot(String str) {
        if (this.mCameraManager.D() == 3) {
            return;
        }
        this.mCameraManager.j(3);
        this.mCameraManager.N().W(-8);
        N n5 = new N(this.mPicCallback, this.mCameraManager.r(), this.mCallback.L2());
        this.mCameraManager.r().p1(this.mPicCallback);
        this.mCallback.Cf().e = n5;
        if (SystemProperties.getBoolean(CAMERA_AEC_AWB_DEBUG, false)) {
            getCameraManager().r().q1(str);
        }
        triggerSnapShotInVideo();
    }

    private void trackBeautyInfo(C1497p c1497p, long j10) {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.l4()) {
            C3483a.b(0, Z.a.f().K(), c1497p, j10, this.mModuleIndex);
        }
    }

    @JacocoIgnore(ignore = false, key = "supportProVideo", type = 0)
    private void trackProVideoInfo() {
        a.C0047a c0047a = this.mTrackInfoBuilder;
        if (com.android.camera.module.video.D.l().booleanValue()) {
            Z.a.f().l("pref_qc_pro_video_whitebalance_k_value_key", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        }
        c0047a.f3430a.getClass();
        a.C0047a c0047a2 = this.mTrackInfoBuilder;
        boolean zBooleanValue = com.android.camera.module.video.D.l().booleanValue();
        String strL = SessionDescription.SUPPORTED_SDP_VERSION;
        if (zBooleanValue) {
        }
        c0047a2.f3430a.getClass();
        a.C0047a c0047a3 = this.mTrackInfoBuilder;
        if (com.android.camera.module.video.D.l().booleanValue()) {
            Z.a.a().l("pref_qc_pro_video_camera_iso_key", SessionDescription.SUPPORTED_SDP_VERSION);
        }
        c0047a3.f3430a.getClass();
        this.mTrackInfoBuilder.f3430a.f3425s = String.valueOf(this.mCameraManager.S());
        a.C0047a c0047a4 = this.mTrackInfoBuilder;
        if (com.android.camera.module.video.D.l().booleanValue()) {
            strL = Z.a.a().l("pref_camera_pro_video_aperture_key", X.a.d);
        }
        c0047a4.f3430a.f3426t = strL;
        a.C0047a c0047a5 = this.mTrackInfoBuilder;
        c0047a5.f3430a.f3412f = this.mUserRecordSetting.b;
        c0047a5.f3430a.f3421o = C2792a.b();
        this.mTrackInfoBuilder.f3430a.f3427u = Hg.g.q();
        this.mTrackInfoBuilder.f3430a.f3426t = C1426a.f(this.mModuleIndex);
        D0 d02 = (D0) Z.a.a().v(D0.class);
        if (d02.f11192h) {
            a.C0047a c0047a6 = this.mTrackInfoBuilder;
            e0.q qVarF = Z.a.f();
            d02.h(qVarF.B(qVarF.f21573r));
            c0047a6.f3430a.getClass();
        }
        Hb.a aVar = this.mTrackInfoBuilder.f3430a;
        if (164 == this.mModuleIndex) {
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "M_cinemaster_";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.a(new W4.c(this.mModuleIndex, getActualCameraId(), String.valueOf(this.mCameraManager.S()), true));
            iVar.a(aVar);
            iVar.d();
        } else {
            Ib.i iVar2 = new Ib.i();
            iVar2.f3746a = "M_proVideo_";
            Ib.g gVar2 = new Ib.g();
            gVar2.f3742a = new LinkedHashMap();
            gVar2.b = new LinkedHashMap();
            gVar2.e = new LinkedHashMap();
            iVar2.b = gVar2;
            iVar2.a(new W4.c(this.mModuleIndex, getActualCameraId(), String.valueOf(this.mCameraManager.S()), false));
            iVar2.a(aVar);
            iVar2.a(new C1351b(this.mModuleStateMgr.t()));
            iVar2.d();
        }
        if (this.mModuleIndex == 180) {
            trackVideoInfo(this.mTrackInfoBuilder);
        }
    }

    private void trigerScanFile(final boolean z4) {
        Bg.l.u(Schedulers.io(), new Runnable() { // from class: com.android.camera.module.b0
            @Override // java.lang.Runnable
            public final void run() {
                this.f15642a.lambda$trigerScanFile$38(z4);
            }
        });
    }

    private void triggerNextRecordTimeUpdate(com.android.camera.module.video.u uVar, long j10, String str) {
        long j11;
        if (uVar.f15797a) {
            j11 = 500;
        } else {
            long nextUpdateDelay = getNextUpdateDelay(str);
            j11 = nextUpdateDelay - (j10 % nextUpdateDelay);
        }
        this.mHandler.sendEmptyMessageDelayed(42, j11);
    }

    private void unlockAeAfAfterRecord() {
        if (this.m3ALocked) {
            unlockAEAF();
            resetEvValue(false);
            if (this.mCameraManager.I0() != null) {
                this.mCameraManager.I0().v0(true);
            }
        }
    }

    private void updateEvValue() {
        String strL;
        if (supportEvOverlap()) {
            strL = ((b0.B0) Z.a.a().v(b0.B0.class)).getComponentValue(this.mModuleIndex);
        } else {
            strL = com.android.camera.module.video.D.l().booleanValue() ? Z.a.a().l(getEvKey(), SessionDescription.SUPPORTED_SDP_VERSION) : SessionDescription.SUPPORTED_SDP_VERSION;
        }
        this.mCameraManager.h0((int) (Float.parseFloat(strL) / C0998h.q(this.mCameraManager.getCapabilities())));
        this.mCameraManager.w0(3);
        setEvValue();
    }

    private void updateLiteGalleryStatus() {
        boolean z4 = GalleryContainerManager.d().f15496m;
        Log.d(this.TAG, C0644w3.i("updateLiteGalleryStatus: status = ", z4 ? 1 : 0), new Object[0]);
        P5.G gN = this.mCameraManager.N();
        gN.f6521a.f6766y1 = z4 ? 1 : 0;
        gN.c().ifPresent(new C1008m(gN, 0));
    }

    private void updateMutexModePreference() {
        if ("on".equals(((b0.F) Z.a.a().v(b0.F.class)).getComponentValue(this.mModuleIndex))) {
            this.mMutexModePicker.e(1);
        }
    }

    private void updatePostProcessingStatus() {
        int iG5;
        if (Xe.u.O(com.android.camera.module.video.y.f15822a, this.mUserRecordSetting.f15704h)) {
            long jUptimeMillis = SystemClock.uptimeMillis() - this.mRecordRuntimeInfo.f15798c;
            long jUptimeMillis2 = SystemClock.uptimeMillis() - this.mRecordRuntimeInfo.f15806m;
            String componentValue = ((b0.Y) Z.a.a().v(b0.Y.class)).getComponentValue(172);
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.K0() == 1) {
                C0491 c0491 = c3593b.e;
                iG5 = ((((c0491.G5() * 30) / 4) * 1000) / com.android.camera.module.video.y.a(componentValue)) + (c0491.F5() * 1000) + (c0491.H5() * 1000);
            } else {
                iG5 = 2000;
            }
            Log.v(this.TAG, "updatePostProcessingStatus, videoMaxDuration: " + iG5 + ", videoLens: " + jUptimeMillis + ", superSlowLens: " + jUptimeMillis2);
            if ((((long) iG5) - jUptimeMillis > 100 || com.android.camera.data.data.j.M(this.mModuleIndex)) && (jUptimeMillis2 <= 1900 || !com.android.camera.data.data.j.M(this.mModuleIndex))) {
                return;
            }
            this.mRecordRuntimeInfo.f15804k = true;
        }
    }

    private void updateVideoThumbnail() {
        com.android.camera.module.video.B b4 = this.mUserRecordSetting;
        byte[] bArr = b4.f15697A;
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        W3 w3C = W3.c(b4.f15705i.f27439a, BitmapFactory.decodeByteArray(bArr, 0, bArr.length), 0, false);
        w3C.f191h = true;
        w3C.f199p = false;
        w3C.p(System.currentTimeMillis());
        this.mCallback.L2().u(w3C, true);
    }

    private void updateWhiteBalance() {
        String strValueOf = String.valueOf(1);
        String whiteBalanceKey = getWhiteBalanceKey();
        if (com.android.camera.module.video.D.l().booleanValue()) {
            strValueOf = Z.a.a().l(whiteBalanceKey, strValueOf);
        }
        this.mCameraManager.y(strValueOf);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioEffect", type = 0)
    public void aiAudioV3State(boolean z4, C1560b c1560b) {
        if (this.mCallback == null || this.mAudioManager == null) {
            Log.w(this.TAG, "aiAudioV3State:params null,listen is returning.", new Object[0]);
            return;
        }
        int i10 = this.mModuleIndex;
        if (i10 == 162 || i10 == 180 || i10 == 164 || i10 == 227) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.Z()) {
                if (z4) {
                    int i11 = Y1.a.f10234c;
                    Y1.a aVar = a.C0142a.f10236a;
                    aVar.b = c1560b;
                    this.mAudioManager.registerAudioRecordingCallback(aVar, this.mHandler);
                    return;
                }
                int i12 = Y1.a.f10234c;
                Y1.a aVar2 = a.C0142a.f10236a;
                aVar2.b = null;
                this.mAudioManager.unregisterAudioRecordingCallback(aVar2);
            }
        }
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void appendModuleExternalASD(B3.b bVar) {
        super.appendModuleExternalASD(bVar);
        int i10 = this.mModuleIndex;
        boolean zM0 = com.android.camera.data.data.o.m0(i10);
        if (((e0.j) Z.a.f().v(e0.j.class)).h(i10) && zM0) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            boolean zB = D.a.b();
            K k10 = this.mCallback;
            bVar.a(new w0(zB, k10 == null ? null : k10.B()));
        }
        bVar.a(new x0());
        bVar.a(new C0787o());
        bVar.a(new C0793v(ThermalDetector.b.f12739a));
        bVar.a(new C0773a());
    }

    @Override // com.android.camera.module.VideoBase
    public void applyTags(@NonNull VideoBase.e eVar) {
        com.android.camera.module.video.A a10 = this.mSubtitilAndTag;
        a10.getClass();
        super.applyTags(new X0.d(3, a10, eVar));
    }

    public Rect calculateTouchArea(Point point) {
        mapTapCoordinate(point);
        return this.mCameraManager.I0().A0(point.x, getCameraManager().t0(), C0998h.d(this.mCameraManager.getCapabilities()), point.y);
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canDragOutSuspendButton() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkDragBurstEnable(float f10, float f11, boolean z4) {
        return false;
    }

    public boolean checkRecordTimeValid(boolean z4) {
        boolean z7 = SystemClock.uptimeMillis() - this.mRecordRuntimeInfo.f15798c < 1000;
        if (z4 || !z7 || this.isMaxFileSizeReached) {
            return true;
        }
        Log.w(this.TAG, "stopVideoRecording fail. Should record less 1s.", new Object[0]);
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public boolean checkShutterCondition() {
        K k10 = this.mCallback;
        if (k10 != null && k10.isActivityPaused()) {
            return false;
        }
        if (isIgnoreTouchEvent()) {
            Log.w(this.TAG, "onShutterButtonClick: ignore touch event", new Object[0]);
            return false;
        }
        if ((this.mCallback != null && superSlowMotionDisableRecord()) || !slowMotionSuperClickEvent()) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.A();
        c3593b.A();
        return true;
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkSnapClickValid() {
        return true;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void closeCamera() {
        super.closeCamera();
    }

    public void configAudioMapRecorder(boolean z4) {
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.O4()) {
            return;
        }
        if (z4) {
            String str = com.android.camera.module.video.j.f15768h;
            j.b.f15774a.c();
        } else {
            String str2 = com.android.camera.module.video.j.f15768h;
            j.b.f15774a.b();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014a  */
    @Override // com.android.camera.module.BaseModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean consumePreference(int i10) {
        if (i10 == 1) {
            updatePictureAndPreviewSize();
        } else if (i10 == 2) {
            updateFilter();
        } else if (i10 == 3) {
            getCameraManager().F(false);
        } else if (i10 == 24) {
            getZoomManager().v2();
        } else if (i10 == 25) {
            focusCenter();
        } else if (i10 == 85) {
            updateAiEnhancedVideo();
        } else if (i10 == 86) {
            updateTrackFocus();
        } else if (i10 == 95) {
            initializeMetaDataCallback(this);
        } else if (i10 == 96) {
            Log.d(this.TAG, "setMotionDetectionArea11: ", new Object[0]);
            updateMotionDetectionRect();
        } else if (i10 == 111 || i10 == 112) {
            this.mCameraManager.c1(i10);
        } else if (i10 == 114) {
            getExposureModeManager().m();
        } else if (i10 == 115) {
            updateAiAudioTrack();
        } else if (i10 == 146) {
            updateFoldState();
        } else if (i10 != 147) {
            switch (i10) {
                case 6:
                    updateWhiteBalance();
                    break;
                case 19:
                    updateFpsRange();
                    break;
                case 29:
                    this.mCameraManager.V0();
                    break;
                case 31:
                    updateVideoStabilization(isEisOn());
                    break;
                case 33:
                case 60:
                case 75:
                case 93:
                case 109:
                    break;
                case 35:
                    updateDeviceOrientation();
                    break;
                case 40:
                    this.mCameraManager.A0();
                    break;
                case 47:
                    updateUltraWideLDC();
                    break;
                case 52:
                    this.mCameraManager.o(this.mModuleIndex);
                    break;
                case 55:
                    updateModuleRelated();
                    break;
                case 63:
                    updateEvValue();
                    break;
                case 104:
                    getApertureManager().s();
                    break;
                case 118:
                    this.mCameraManager.c1(i10);
                    return super.consumePreference(i10);
                case 120:
                    applyAudio2micStatus();
                    break;
                case 151:
                    updateLiteGalleryStatus();
                    break;
                case 51966:
                    updateSessionParams();
                    break;
                default:
                    switch (i10) {
                        case 8:
                            this.mCameraManager.M0();
                            break;
                        case 9:
                            boolean z4 = C3593b.f29847h;
                            C3593b.C0436b.f29857a.w();
                            updateAntiBanding(com.android.camera.data.data.o.b());
                            break;
                        case 10:
                            updateFlashPreference();
                            break;
                        case 11:
                            break;
                        case 12:
                            setEvValue();
                            break;
                        case 13:
                            updateBeauty();
                            break;
                        case 14:
                            updateVideoFocusMode();
                            break;
                        case 15:
                            updateISO(SessionDescription.SUPPORTED_SDP_VERSION);
                            break;
                        case 16:
                            updateExposureTime();
                            break;
                        case 17:
                            updateIntellDolly();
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
                                        case 66:
                                            updateThermalLevel();
                                            break;
                                        case 67:
                                            this.mCameraManager.f();
                                            break;
                                        case 68:
                                        case 69:
                                            break;
                                        case 70:
                                            AbstractC0984a abstractC0984aR = this.mCameraManager.r();
                                            if (abstractC0984aR != null) {
                                                updateASD(this.mUserRecordSetting.g(abstractC0984aR.f6950a));
                                            }
                                            break;
                                        default:
                                            switch (i10) {
                                                case 79:
                                                    this.mCameraManager.M();
                                                    break;
                                                case 80:
                                                    break;
                                                case 81:
                                                    break;
                                                default:
                                                    switch (i10) {
                                                        case 129:
                                                            setFocusDistanceByGear();
                                                            break;
                                                        case 130:
                                                            updateFocusDistance();
                                                            break;
                                                        case 131:
                                                            idleManuallyFocus();
                                                            break;
                                                        case 132:
                                                        case 133:
                                                            break;
                                                        case 134:
                                                            updateCloseFocus();
                                                            break;
                                                        default:
                                                            return super.consumePreference(i10);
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
            setCameraPreviewCompression();
        }
        return true;
    }

    public void doVideoInfoTrack() {
        int i10 = this.mModuleIndex;
        if (i10 == 180 || i10 == 164) {
            trackProVideoInfo();
        } else {
            trackVideoInfo(this.mTrackInfoBuilder);
        }
        this.mTrackInfoBuilder.f3430a.f3417k = 0L;
    }

    public boolean doVideoPostProcess(long j10) {
        return true;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public void enterAutoHibernation() {
        super.enterAutoHibernation();
        this.mTrackInfoBuilder.f3430a.f3423q = ((C3305a) this.mAppStateMgr).f28149g;
    }

    public C1560b getAiAudio() {
        return this.mAiAudio;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public P.f getApertureManager() {
        if (this.mApertureManager == null) {
            this.mApertureManager = new f(this);
        }
        return this.mApertureManager;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getCaptureStartTime() {
        return -1L;
    }

    @Override // com.android.camera.module.BaseModule
    @NonNull
    public a.j getColorSpaceDescriptionInner() {
        return getVideoModuleColorSpace();
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public long getDismissPureBlurDelayTime() {
        return (getModuleIndex() != 162 || ((N5.I) getZoomManager()).E8()) ? 0L : 30L;
    }

    @NonNull
    public String getEvKey() {
        return "pref_qc_camera_pro_video_exposure_value_key";
    }

    @Override // com.android.camera.module.BaseModule
    @NonNull
    public P.g getExposureModeManager() {
        if (this.mExposureModeManager == null) {
            this.mExposureModeManager = new h(this);
        }
        return this.mExposureModeManager;
    }

    @NonNull
    public String getIsoKey() {
        return "pref_qc_pro_video_camera_iso_key";
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public c1.o getModuleDeviceParam() {
        if (this.mModuleIndex == 162) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.S0();
        }
        boolean zK = this.mUserRecordSetting.k(this.mCameraManager.getCapabilities(), this.mModuleIndex, this.mCameraManager);
        this.mEnableVideoSnapshot = !isEnableScreenShot(zK);
        int i10 = this.mModuleIndex;
        int iG0 = this.mCameraManager.G0();
        int actualCameraId = this.mCameraManager.getActualCameraId();
        C0996g capabilities = this.mCameraManager.getCapabilities();
        boolean zIsEisOn = isEisOn(zK);
        boolean zF = this.mUserRecordSetting.f(this.mCameraManager.getActualCameraId());
        boolean zI = this.mUserRecordSetting.i();
        boolean zIs60FPSSupported = is60FPSSupported();
        boolean zNeedDisableEISAndOIS = needDisableEISAndOIS();
        int i11 = this.mUserRecordSetting.b;
        boolean zIsCaptureIntent = isCaptureIntent();
        c1.p pVar = new c1.p();
        pVar.f11627c = actualCameraId;
        pVar.b = iG0;
        pVar.f11626a = i10;
        pVar.d = capabilities;
        pVar.e = zIsEisOn;
        pVar.f11631i = zF;
        pVar.f11632j = zI;
        pVar.f11629g = zIs60FPSSupported;
        pVar.f11628f = zK;
        pVar.f11630h = zNeedDisableEISAndOIS;
        pVar.f11633k = zIsCaptureIntent;
        return pVar;
    }

    public long getNextUpdateDelay(@NonNull String str) {
        if (this.mUserRecordSetting.j()) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            c3593b.getClass();
            if (C2797b.f22994j) {
                return 1000L;
            }
            c3593b.e.getClass();
            return 1000L;
        }
        if (!"fast".equals(this.mUserRecordSetting.e) && !VideoBase.VIDEO_MODE_FILM_EXPOSUREDELAY.equals(this.mUserRecordSetting.e)) {
            return 1000L;
        }
        str.equals(this.mRecordRuntimeInfo.d);
        if ((this.mModuleIndex == 169 || VideoBase.VIDEO_MODE_FILM_EXPOSUREDELAY.equals(this.mUserRecordSetting.e)) && j > 1000) {
            return 1000L;
        }
        return j;
    }

    public C3451C getSmartSceneManager() {
        return this.mSmartSceneMgr;
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.VideoBase
    public String getTag() {
        return "VideoModule";
    }

    @Override // V3.m1
    public int getVideoFrameRate() {
        return this.mUserRecordSetting.f15722z;
    }

    @Override // V3.m1
    public int getVideoQuality() {
        return this.mUserRecordSetting.b;
    }

    @Override // V3.m1
    @NonNull
    public String getVideoQualityDisplayString(int i10, int i11) {
        return b1.c(i10) + i11 + "fps";
    }

    @NonNull
    public String getWhiteBalanceKey() {
        return "pref_camera_video_whitebalance_key_new";
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    @NonNull
    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new N5.I(this);
        }
        return this.mZoomManager;
    }

    @JacocoForceIgnore
    public void holdTag(byte[] bArr) {
        C3134a c3134a = this.mUserRecordSetting.f15705i;
        C2791b.a aVar = new C2791b.a("xiaomi.exifInfo.videoinfo", null, bArr);
        synchronized (c3134a) {
            c3134a.f27445j.add(aVar);
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void initializePreferences() {
        super.initializePreferences();
        if (this.mModuleIndex == 162) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.S0();
        }
        readVideoPreferences();
        updatePreferenceTrampoline(X.j.f9986f);
    }

    @Override // com.android.camera.module.VideoBase
    public boolean isAEAFLockSupported() {
        if (this.mRecordRuntimeInfo.f15799f) {
            if (Xe.u.O(com.android.camera.module.video.y.f15822a, this.mUserRecordSetting.f15704h)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isCameraSwitchingDuringZoomingAllowed() {
        return this.mCameraManager.x0() ? getActualCameraId() != F3.f.T().J() && isFrontCameraSwitchingAllowedDuringZooming() : isBackCameraSwitchingAllowedDuringZooming();
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public boolean isDolbyVisionPreview() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.g1() != -1 && com.android.camera.data.data.h.b1();
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isDownCapturing() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoIgnore(ignore = false, key = "isSupportedMovieSolid", type = 0)
    public boolean isEisOn() {
        return isEisOn(this.mUserRecordSetting.k(this.mCameraManager.getCapabilities(), this.mModuleIndex, this.mCameraManager));
    }

    public boolean isEnableScreenShot(boolean z4) {
        boolean z7 = true;
        if (isCaptureIntent()) {
            return true;
        }
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if (!C0998h.l3(capabilities)) {
            return true;
        }
        if (Z.a.f().g("pref_video_capture_repeating", false)) {
            return false;
        }
        com.android.camera.data.data.v.y();
        if (!this.mUserRecordSetting.f(this.mCameraManager.r() == null ? 0 : this.mCameraManager.r().f6950a) && ((!C0998h.Z2(capabilities) || !z4) && (!com.android.camera.data.data.v.r(this.mModuleIndex) || !C0998h.O3(capabilities)))) {
            z7 = false;
        }
        Log.d(this.TAG, A.O.b("isEnableScreenShot: ", z7), new Object[0]);
        return z7;
    }

    public boolean isIgnoreSingleTap() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public boolean isNeedAlertAudioZoomIndicator() {
        C1560b c1560b = this.mAiAudio;
        com.android.camera.module.video.u uVar = this.mRecordRuntimeInfo;
        if (!c1560b.f() || C2792a.g() || F3.f.T().a0()) {
            return false;
        }
        return (uVar.f15799f || uVar.f15797a) && c1560b.f15749t == 2;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean isNeedMute() {
        return this.mRecordRuntimeInfo.a();
    }

    public boolean isOverheatTipAlreadyShown() {
        return this.mOverheatTipAlreadyShown;
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public boolean isPostProcessing() {
        return this.mRecordRuntimeInfo.f15804k;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public boolean isPurePreview() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.i4() && this.mModuleIndex == 162 && !isStreamingRequested() && !com.android.camera.data.data.h.b1()) {
            if (!com.android.camera.data.data.h.t0()) {
                c3593b.e.getClass();
            } else if (com.android.camera.data.data.h.k1()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public boolean isRecordingPaused() {
        return this.mRecordRuntimeInfo.f15797a;
    }

    @Override // com.android.camera.module.VideoBase
    public boolean isSessionReady() {
        return this.mCameraManager.r() != null && this.mCameraManager.r().Z();
    }

    @Override // com.android.camera.module.VideoBase
    public boolean isSupportResetTouchAFWhileRecording() {
        return true;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean isSupportSunriseSunset() {
        return true;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @JacocoForceIgnore
    public boolean isVideoCaptureUsePreview() {
        if (this.mCameraManager.getCapabilities() != null) {
            C0996g capabilities = this.mCameraManager.getCapabilities();
            if (capabilities.f7270d4 == null) {
                d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20988W2;
                if (capabilities.B0(j10.b())) {
                    Integer num = (Integer) d6.K.g(capabilities.d, j10, 47806);
                    Log.d("CameraCapabilities", A.W.e("LIVE_SHOT_USE_PREVIEW：   LIVE_SHOT_USE_PREVIEW  value =   ", num), new Object[0]);
                    capabilities.f7270d4 = Integer.valueOf(num == null ? 0 : num.intValue());
                } else {
                    capabilities.f7270d4 = 0;
                }
            }
            if (capabilities.f7270d4.intValue() == 8 && this.mCameraManager.x0() && com.android.camera.data.data.j.c0(this.mModuleIndex)) {
                Log.d(this.TAG, "Front Hdr Video Live shot Use Preview", new Object[0]);
                return true;
            }
        }
        return false;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public boolean isZoomEnabled() {
        if (Xe.u.O(com.android.camera.module.video.y.f15822a, this.mUserRecordSetting.f15704h) && this.mRecordRuntimeInfo.f15799f) {
            return false;
        }
        if (com.android.camera.data.data.v.P(this.mModuleIndex) && !C0998h.I3(getCameraCapabilities())) {
            return false;
        }
        C3593b.C0436b.f29857a.e.getClass();
        if (this.mModuleIndex == 208 && this.mRecordRuntimeInfo.f15799f) {
            return false;
        }
        return super.isZoomEnabled();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public boolean isZoomSegmentEnabled() {
        if (((Boolean) Z.a.i().t(f0.Y.class).map(new D7.f(this, 2)).orElse(Boolean.FALSE)).booleanValue() || com.android.camera.data.data.v.T()) {
            return false;
        }
        return super.isZoomSegmentEnabled();
    }

    @Override // com.android.camera.module.BaseModule
    public boolean needPinFace() {
        return getModuleState().K();
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, com.android.camera.module.J
    @SuppressLint({"WrongConstant"})
    public void notifyFirstFrameArrived(int i10) {
        super.notifyFirstFrameArrived(i10);
        K k10 = this.mCallback;
        if (k10 != null) {
            k10.Zb().b();
        }
        Bg.l.u(CameraSchedulers.sASDScheduler, new S3(this, 25));
        if (!shouldCheckSatFallbackState()) {
            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new Wc.c(3));
        }
        this.mExcludeScreenRecorderQualityFps = getExcludeScreenRecorderQualityFps();
        Log.d(this.TAG, "[VideoSwitch] notifyFirstFrameArrived: isTrueRecording = " + this.mRecordRuntimeInfo.a() + ",paused = " + this.mRecordRuntimeInfo.f15797a + ",mRecordingPausedByUser = " + this.mRecordRuntimeInfo.f15807n, new Object[0]);
        if (this.mModuleIndex == 162) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.S0();
        }
    }

    public void notifyVideoStreamEnd(boolean z4, boolean z7) {
        if (isPurePreview() || this.mCameraManager.r() == null) {
            return;
        }
        if ((z4 || (C0998h.M0(this.mCameraManager.getCapabilities()) && z7)) && C3594c.f29864j) {
            this.mCameraManager.r().d0();
        }
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onActionStop() {
        Log.d(this.TAG, "onActionStop: E", new Object[0]);
        Disposable disposable = this.mStartRecordDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            Log.d(this.TAG, "onActionStop: dispose record task", new Object[0]);
            this.mStartRecordDisposable.dispose();
            this.mStartRecordDisposable = null;
        }
        if (this.mAsyncInitRecorder) {
            onStartRecorderFail();
            doLaterReleaseIfNeed();
        } else {
            super.onActionStop();
        }
        Log.d(this.TAG, "onActionStop: X", new Object[0]);
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        a.C0047a c0047a = this.mTrackInfoBuilder;
        c0047a.f3430a.f3411c = this.mModuleIndex;
        boolean zX0 = this.mCameraManager.x0();
        Hb.a aVar = c0047a.f3430a;
        aVar.f3410a = zX0;
        aVar.b = this.mCameraManager.r().f6950a;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.S0();
        String str = com.android.camera.module.video.j.f15768h;
        com.android.camera.module.video.j jVar = j.b.f15774a;
        int i10 = this.mModuleIndex;
        Application application = Global.getApplication();
        jVar.getClass();
        Log.d("DecibelController", "onCreate", new Object[0]);
        jVar.b = i10;
        jVar.f15770c = application.getApplicationContext();
        this.mCallback.zh().n(this.mSensorStateListener);
        enableCameraControls(false);
        this.mVideoFocusMode = 3;
        this.mVideoCaptureRunnable = new g(this);
        onCameraOpened();
        if (isSelectingCapturedResult() && this.mPreviewing) {
            this.mPreviewing = false;
        }
        C1560b c1560b = this.mAiAudio;
        Handler handler = this.mHandler;
        int i11 = this.mModuleIndex;
        c1560b.getClass();
        if (D.a.b() || C2792a.e()) {
            if (c1560b.f15733a == null) {
                c1560b.f15733a = (AudioManager) Global.getContext().getSystemService(AudioManager.class);
            }
            if (c1560b.f15734c == null) {
                c1560b.f15734c = new C1562d();
            }
            if (c1560b.f15751v == null) {
                c1560b.f15751v = new C1560b.C0216b(c1560b);
            }
            c1560b.f15733a.registerAudioDeviceCallback(c1560b.f15734c, handler);
            c1560b.f15734c.f15757a = c1560b.f15751v;
            c1560b.f15736g = i11;
            HandlerThread handlerThread = new HandlerThread("ai_audio_set");
            c1560b.e = handlerThread;
            handlerThread.start();
            c1560b.f15735f = new HandlerC1559a(c1560b, c1560b.e.getLooper());
        }
        Bg.l.u(Schedulers.single(), new RunnableC0650y(jVar, 21));
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public boolean onBackPressed() {
        if (!this.mCameraManager.i0()) {
            return false;
        }
        if (this.mModuleStateMgr.isPaused() || this.mCallback.isActivityPaused() || useBackToStopRecording()) {
            return true;
        }
        return super.onBackPressed();
    }

    @JacocoIgnore(ignore = false, key = "isSupportBluetoothHeadsetMic", type = 0)
    public void onBluetoothHeadsetConnected() {
        startBluetoothSco();
    }

    @JacocoIgnore(ignore = false, key = "isSupportBluetoothHeadsetMic", type = 0)
    public void onBluetoothHeadsetDisconnected() {
        getModuleIndex();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.h0();
        if (!Wb.f.c("support_bluetooth_mic", false)) {
            Log.d("BluetoothScoManager", "(stopBluetoothSco)not supported bluetooth headset mic!", new Object[0]);
            return;
        }
        AudioManager audioManagerA = C2792a.a();
        if (audioManagerA.isBluetoothScoAvailableOffCall()) {
            audioManagerA.stopBluetoothSco();
            audioManagerA.setMode(0);
            Log.d("AudioManagerProxy", "stopBluetoothSco", new Object[0]);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportBluetoothHeadsetMic", type = 0)
    public void onBluetoothHeadsetStateChanged(int i10) {
        Log.v(this.TAG, "<" + getModuleIndex() + "> BluetoothHeadset state " + i10);
        if (i10 == 0) {
            onBluetoothHeadsetDisconnected();
        } else {
            if (i10 != 2) {
                return;
            }
            onBluetoothHeadsetConnected();
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public void onCameraAbnormal(int i10, int i11) {
        if (this.mRecordRuntimeInfo.f15799f) {
            this.mHandler.post(new RunnableC0571i(this, 19));
        }
        super.onCameraAbnormal(i10, i11);
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public boolean onCameraPickerClicked(View view) {
        if (this.mModuleIndex == 162) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.S0();
        }
        return super.onCameraPickerClicked(view);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onCapabilityChanged(C0996g c0996g) {
        super.onCapabilityChanged(c0996g);
        this.mUltraWideAELocked = false;
        if (this.mCameraManager.I0() != null) {
            this.mCameraManager.I0().O0(c0996g);
        }
        this.mCameraManager.L0().ifPresent(new W1(c0996g, 9));
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoIgnore(ignore = false, key = "isSupportTrackFocus", type = 2)
    public boolean onDoubleTap(MotionEvent motionEvent) {
        Log.d(this.TAG, "onDoubleTap", new Object[0]);
        if (this.mModuleStateMgr.isPaused() || !isSessionReady() || hasCameraException() || this.mRecordRuntimeInfo.f15800g || !isInTapableRect((int) motionEvent.getX(), (int) motionEvent.getY()) || !this.mModuleStateMgr.K() || com.android.camera.data.data.o.P(this.mModuleIndex, isRecording())) {
            return false;
        }
        onDoubleTapStartTrackFocus(motionEvent);
        return true;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // com.android.camera.module.VideoBase, F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // com.android.camera.module.VideoBase, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ void onFocusSnapCanceled() {
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onGestureTrack(RectF rectF, boolean z4) {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void onInactive() {
        AudioManager audioManager;
        C1562d c1562d;
        if (this.mModuleIndex == 162) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.S0();
        }
        Log.d(this.TAG, "onInactive: ", new Object[0]);
        notifyVideoStreamEnd(this.mFovcEnabled, isEisOn());
        super.onInactive();
        releaseResources();
        this.mCallback.zh().h();
        resetScreenOn();
        this.mHandler.removeCallbacksAndMessages(null);
        C1560b c1560b = this.mAiAudio;
        c1560b.getClass();
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if ((D.a.b() || C2792a.e()) && (audioManager = c1560b.f15733a) != null && (c1562d = c1560b.f15734c) != null) {
            audioManager.unregisterAudioDeviceCallback(c1562d);
            c1560b.f15734c.f15757a = null;
            c1560b.f15734c = null;
            c1560b.d = null;
            c1560b.f15739j = false;
            c1560b.e.quitSafely();
        }
        stopFaceDetection(true);
        if (this.mCameraManager.I0() != null) {
            this.mCameraManager.I0().M0();
        }
        if (C2792a.b()) {
            C1540c.a();
            getModuleIndex();
            c3593b.h0();
            if (Wb.f.c("support_bluetooth_mic", false)) {
                AudioManager audioManagerA = C2792a.a();
                if (audioManagerA.isBluetoothScoAvailableOffCall()) {
                    audioManagerA.stopBluetoothSco();
                    audioManagerA.setMode(0);
                    Log.d("AudioManagerProxy", "stopBluetoothSco", new Object[0]);
                }
            } else {
                Log.d("BluetoothScoManager", "(stopBluetoothSco)not supported bluetooth headset mic!", new Object[0]);
            }
        }
        String str = com.android.camera.module.video.j.f15768h;
        com.android.camera.module.video.j jVar = j.b.f15774a;
        jVar.getClass();
        Bg.l.u(Schedulers.single(), new H1(jVar, 14));
        exitSavePowerMode();
        if (((C3305a) this.mAppStateMgr).e) {
            exitAutoHibernation();
        }
    }

    public void onMediaRecorderReleased(boolean z4) {
        LogK.v(this.TAG, "onMediaRecorderReleased>> postProcessingSucceed: " + z4);
        long jCurrentTimeMillis = System.currentTimeMillis();
        releaseAiAudio();
        if (this.mHandler.hasCallbacks(this.mDelayStopRecording)) {
            this.mHandler.removeCallbacks(this.mDelayStopRecording);
        }
        N3.a();
        com.android.camera.data.data.o.Q();
        C1540c.a();
        captureIntentRelated();
        trySaveVidoeFile(z4);
        showPostProcessIfNeed();
        Global.getContext().sendBroadcast(new Intent("com.android.camera.action.stop_video_recording"));
        listenPhoneState(false);
        resetFocusState();
        keepScreenOnAwhile();
        LogK.i(this.TAG, "onMediaRecorderReleased<<time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
        D4.i.b("stop_videorecord_cost");
        doLaterReleaseIfNeed();
        com.android.camera.module.video.u uVar = this.mRecordRuntimeInfo;
        uVar.f15804k = false;
        uVar.f15803j = false;
        L3.l.g().c("stop_record_recorder_release");
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onNewUriArrived(Uri uri, boolean z4, String str, boolean z7) {
        super.onNewUriArrived(uri, z4, str, z7);
        if (str == null || !str.contains("VID")) {
            return;
        }
        int i10 = this.mModuleIndex;
        if (i10 == 208 || i10 == 207) {
            this.mHandler.post(new I0(4));
        }
    }

    public void onPauseButtonClick() {
        boolean z4 = SystemClock.uptimeMillis() - this.mRecordRuntimeInfo.f15798c < 1000;
        LogU.i(this.TAG, "onPauseButtonClick: isRecordingPaused=" + this.mRecordRuntimeInfo.f15797a + " isRecording=" + this.mRecordRuntimeInfo.f15799f + " timeValid=" + z4);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.mRecordRuntimeInfo.f15799f) {
            com.android.camera.module.video.u uVar = this.mRecordRuntimeInfo;
            if (jCurrentTimeMillis - uVar.e < 500 || z4) {
                return;
            }
            uVar.e = jCurrentTimeMillis;
            if (!uVar.f15797a) {
                pauseRecording(true);
                return;
            }
            if (uVar.f15807n) {
                uVar.getClass();
            }
            resumeRecording();
        }
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3312h
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void onPreviewPixelsRead(byte[] bArr, int i10, int i11, De.c cVar, boolean z4) {
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        if (C3593b.f29848i && (cVar == De.c.f1939c || cVar == De.c.d)) {
            super.onPreviewPixelsRead(bArr, i10, i11, cVar, z4);
        } else {
            genVideoCover(bArr, i10, i11, true);
        }
    }

    @Override // com.android.camera.module.VideoBase, P5.AbstractC0984a.d
    @JacocoForceIgnore
    public void onPreviewSessionFailed(CameraCaptureSession cameraCaptureSession) {
        super.onPreviewSessionFailed(cameraCaptureSession);
        enableCameraControls(true);
    }

    @Override // com.android.camera.module.VideoBase, P5.AbstractC0984a.d
    @JacocoForceIgnore
    public void onPreviewSessionSuccess(CameraCaptureSession cameraCaptureSession) {
        super.onPreviewSessionSuccess(cameraCaptureSession);
        if (!isCreated()) {
            Log.w(this.TAG, "onPreviewSessionSuccess: module is not ready", new Object[0]);
            enableCameraControls(true);
            return;
        }
        Log.d(this.TAG, "onPreviewSessionSuccess: session=" + cameraCaptureSession, new Object[0]);
        updatePreferenceInWorkThread(X.j.f9987g);
        enableCameraControls(true);
        U.a.a(getModuleIndex());
    }

    @Override // com.android.camera.module.VideoBase
    @MainThread
    public void onPreviewStart() {
        if (this.mPreviewing) {
            updateMutexModePreference();
            onShutterButtonFocus(true, 3);
            startVideoRecordingIfNeeded();
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void onRenderEngineCreate() {
        super.onRenderEngineCreate();
        C3090f c3090fCf = this.mCallback.Cf();
        if (c3090fCf != null) {
            c3090fCf.b(De.d.e);
            c3090fCf.b(De.d.f1954f0);
        }
        if (!isDolbyVisionPreview()) {
            EffectController.q().L(P0.d.f6479w);
            return;
        }
        if (com.android.camera.data.data.j.b(getModuleIndex())) {
            EffectController effectControllerQ = EffectController.q();
            W0.y yVar = W0.y.d;
            effectControllerQ.L(P0.d.b(1, 103));
        } else {
            EffectController effectControllerQ2 = EffectController.q();
            W0.y yVar2 = W0.y.d;
            effectControllerQ2.L(P0.d.b(1, 102));
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onRenderEngineDestroy() {
        super.onRenderEngineDestroy();
        K k10 = this.mCallback;
        C3090f c3090fCf = k10 != null ? k10.Cf() : null;
        if (c3090fCf != null) {
            c3090fCf.g(De.d.e);
            c3090fCf.g(De.d.f1954f0);
        }
        EffectController.q().L(P0.d.f6479w);
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onScaleEnd() {
        super.onScaleEnd();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onSharedPreferenceChanged() {
        if (this.mModuleStateMgr.isPaused() || this.mCallback.isActivityPaused()) {
            return;
        }
        CamcorderProfile camcorderProfile = this.mUserRecordSetting.f15706j;
        int i10 = camcorderProfile.videoFrameWidth;
        int i11 = camcorderProfile.videoFrameHeight;
        readVideoPreferences();
        CamcorderProfile camcorderProfile2 = this.mUserRecordSetting.f15706j;
        int i12 = camcorderProfile2.videoFrameWidth;
        if (i12 == i10 && camcorderProfile2.videoFrameHeight == i11) {
            return;
        }
        String str = this.TAG;
        Locale locale = Locale.ENGLISH;
        Log.d(str, C0644w3.k(C0589l2.b(i10, i11, "profile size changed [", " ", "]->["), i12, " ", camcorderProfile2.videoFrameHeight, "]"), new Object[0]);
        updatePreferenceTrampoline(1);
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public boolean onShutterButtonClick(int i10) {
        if (!checkShutterCondition()) {
            return false;
        }
        this.mUserRecordSetting.f15721y = SystemClock.elapsedRealtimeNanos();
        LogU.i(this.TAG, "onShutterButtonClick isRecording=" + this.mRecordRuntimeInfo.f15799f + " inStartingFocusRecording=" + this.mInStartingFocusRecording);
        ((C3305a) this.mAppStateMgr).f28146a = 0L;
        if (!this.mRecordRuntimeInfo.f15799f) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            c3593b.t0();
            c3593b.e.getClass();
            onStartRecordButtonClick(i10);
            return true;
        }
        LogU.i(this.TAG, "onShutterButtonClick: stop");
        String str = this.TAG;
        Locale locale = Locale.US;
        LogK.i(str, "onShutterButtonClick: stop mode=" + i10);
        stopVideoRecording(false);
        return true;
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonFocus(boolean z4, int i10) {
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onShutterDragging() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onSingleTapUp(int i10, int i11, boolean z4) {
        if (this.mModuleStateMgr.isPaused() || !isSessionReady() || hasCameraException() || this.mRecordRuntimeInfo.f15800g) {
            return;
        }
        if (!this.mCameraManager.i0()) {
            Log.w(this.TAG, "onSingleTapUp: frame not available", new Object[0]);
            return;
        }
        if (handleBackStackFromTapDown(i10, i11) || isIgnoreSingleTap()) {
            return;
        }
        unlockAEAF();
        InterfaceC1087o0.impl().ifPresent(new a2.e(16));
        this.mTouchFocusStartingTime = System.currentTimeMillis();
        Point point = new Point(i10, i11);
        mapTapCoordinate(point);
        if (com.android.camera.data.data.o.A(this.mModuleIndex)) {
            int i12 = point.x;
            int i13 = point.y;
            setTrackRect(new Rect(i12 - 10, i13 - 10, i12 + 10, i13 + 10), 3);
        }
        this.mCameraManager.I0().onSingleTapUp(point.x, point.y, z4);
    }

    @JacocoForceIgnore
    public void onStartRecorderFail() {
        LogK.w(this.TAG, "onStartRecorderFail");
        enableCameraControls(true);
        this.mAsyncInitRecorder = false;
        this.mPrepareRecording = false;
        this.mRecorderController.j();
        N3.a();
        com.android.camera.data.data.o.Q();
        C1540c.a();
        O0.impl().ifPresent(new P0(29));
        notifyRecordingStateChanged(0);
        updateZoomButtonForRecording(false);
        this.mSubtitilAndTag.a(4);
        lockScreenOrientation(false);
        if (C3593b.C0436b.f29857a.e.N6()) {
            P9.c.b().i(this.mBoostHandle);
        }
    }

    public void onStartRecorderSucceed() {
        LogK.i(this.TAG, "onStartRecorderSucceed");
        if (!Xe.u.O(com.android.camera.module.video.y.f15822a, this.mUserRecordSetting.f15704h) || com.android.camera.data.data.j.C(this.mModuleIndex)) {
            enableCameraControls(true);
        }
        this.mUserRecordSetting.f15698B = com.android.camera.data.data.v.x(162);
        Log.d(this.TAG, "[VideoSwitch] onStartRecorderSucceed: isCimenaRatio = " + this.mUserRecordSetting.f15698B, new Object[0]);
        Global.getContext().sendBroadcast(new Intent("com.android.camera.action.start_video_recording"));
        this.mPrepareRecording = false;
        setAiAudioZoomLv();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (D.a.b() && com.android.camera.data.data.j.B(this.mModuleIndex)) {
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_zoom";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.b(new P4.b());
            iVar.d();
        }
        int i10 = com.android.camera.module.video.D.b;
        c1 c1VarA = c1.a();
        if (c1VarA != null) {
            c1VarA.alertMacroModeHint(8, ((f0.T) Z.a.i().v(f0.Y.class)).g());
            c1VarA.alertAiAudioBGHint(8, R.string.gas);
            c1VarA.alertAiAudioSingleBGHint(8, R.string.gge);
            c1VarA.alertAiAudioSingleDescTip("ai_aduio_single_desc", 8, R.string.gk7);
            c1VarA.alertAiEnhancedVideoHint(8, R.string.gbu);
            c1VarA.alertSwitchTip("super_eis", 8, R.string.goe);
            c1VarA.alertSwitchTip("video_beautify", 8, R.string.gue);
            c1VarA.alertSwitchTip("video_beautify", 8, R.string.gud);
            c1VarA.hideSwitchTip();
            c1VarA.alertSwitchTip("esp_display", 8, C3594c.d() ? R.string.fiy : R.string.g6z);
            c1VarA.alertFocusViewDescTip("focus_view_desc", 8, L.f() ? R.string.f_8 : R.string.gdu, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
        if (this.mSubtitilAndTag.f15695a) {
            X0.impl().ifPresent(new C1528o(5));
        }
        if (com.android.camera.data.data.v.h0(this.mModuleIndex)) {
            S3.j.impl().ifPresent(new Zc.c(12));
        }
        InterfaceC1087o0.impl().ifPresent(new com.android.camera.features.mode.capture.i(13));
        notifyRecordingStateChanged(1);
        updateZoomButtonForRecording(true);
        InterfaceC1160a.impl().ifPresent(new C0693i0(this, 11));
        com.android.camera.module.video.u uVar = this.mRecordRuntimeInfo;
        uVar.f15797a = false;
        uVar.f15798c = SystemClock.uptimeMillis();
        this.mRecordRuntimeInfo.e = SystemClock.uptimeMillis();
        this.mRecordRuntimeInfo.d = "";
        listenPhoneState(true);
        updateRecordingTime();
        keepScreenOn();
        AutoLockManager.a().c();
        trackGeneralInfo(false, this.mUserRecordSetting.f15719w, false, 0, Boolean.valueOf(this.m3ALocked));
        trackBeautyInfo(this.mUserRecordSetting.f15719w, System.currentTimeMillis());
        reCheckFastMotionConfig();
        if (this.mModuleIndex == 180) {
            c1.impl().ifPresent(new Uc.b(23));
        }
        checkSceneToEnterHibernation();
        keepPowerSave();
        keepAutoHibernation();
        requestVideoCover();
        if (Z.a.f().g("pref_video_capture_repeating", false)) {
            this.mHandler.removeCallbacks(this.mVideoCaptureRunnable);
            this.mHandler.postDelayed(this.mVideoCaptureRunnable, com.android.camera.module.video.D.f15728a);
        }
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onUserInteraction() {
        super.onUserInteraction();
        if (this.mRecordRuntimeInfo.f15799f) {
            keepPowerSave();
            keepAutoHibernation();
        }
    }

    @Override // com.android.camera.module.VideoBase
    public void onVideoCoverCreated(byte[] bArr, String str) {
        super.onVideoCoverCreated(bArr, str);
        if (supportVideoCover()) {
            ContentValues contentValues = this.mUserRecordSetting.f15710n;
            if (contentValues == null) {
                Log.e(this.TAG, "onVideoCoverCreated: mCurrentVideoValues == null", new Object[0]);
                return;
            }
            String asString = contentValues.getAsString("_data");
            Log.d(this.TAG, A.N.g("onVideoCoverCreated , videoPath = ", str, ", curPath ", asString), new Object[0]);
            if (asString != null && asString.equals(str)) {
                this.mUserRecordSetting.f15710n.put("custom_video_cover", bArr);
            }
        }
        if (isEnableVideoPreviewThumbnail() && isRecording()) {
            this.mUserRecordSetting.f15697A = bArr;
        }
    }

    @Override // com.android.camera.module.VideoBase, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onWindowFocusChanged(boolean z4) {
        super.onWindowFocusChanged(z4);
        if (isInRecording()) {
            this.mCameraManager.P0(z4);
            updatePreferenceInWorkThread(133);
        }
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void openForShotWithWinFocus() {
        super.openForShotWithWinFocus();
        startVideoRecordingIfNeeded();
    }

    @Override // com.android.camera.module.BaseModule
    public void pausePreview() {
        Log.v(this.TAG, "pausePreview");
        this.mPreviewing = false;
        this.mCameraManager.L0().ifPresent(new com.android.camera.features.mode.capture.i(12));
        if (this.mCameraManager.I0() != null) {
            this.mCameraManager.I0().y0();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void pauseRecording(boolean z4) {
        pauseRecording(z4, null);
    }

    @Override // com.android.camera.module.VideoBase
    public /* bridge */ /* synthetic */ void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideo3AExifInfo", type = 2)
    public void record3AExifInfo(byte[] bArr, int i10) {
        C3134a c3134a = this.mUserRecordSetting.f15705i;
        if (c3134a != null) {
            synchronized (c3134a) {
                try {
                    if (c3134a.f27446k.size() > i10) {
                        c3134a.f27446k.removeFirst();
                    }
                    c3134a.f27446k.add(bArr);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void registerProtocol() {
        super.registerProtocol();
        S3.g gVar = g.a.f8386a;
        gVar.a(InterfaceC1088p.class, this);
        gVar.a(R0.class, this);
        gVar.a(V3.I0.class, this);
        gVar.a(V3.I.class, this);
        gVar.a(InterfaceC1073h0.class, this);
        gVar.a(m1.class, this);
        this.mTopConfigProtocol.registerProtocol();
        getModuleCallback().H4().d(V3.B.class, InterfaceC1098u0.class, F0.class, O0.class);
    }

    public void releaseResources() {
        Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new E1(this, 20));
        closeCamera();
        if (this.mModuleIndex == 169) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
        }
        this.mRecorderController.j();
        com.android.camera.module.video.x xVar = this.mRecorderController;
        synchronized (xVar.d) {
            try {
                if (xVar.f15815h != null) {
                    Log.d("RecorderController", "releaseRecordSurface: " + xVar.f15815h, new Object[0]);
                    xVar.f15815h.release();
                    xVar.f15815h = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void restartPreviewSession() {
        startPreviewAfterRecord();
    }

    @Override // com.android.camera.module.BaseModule
    public void resumePreview() {
        Log.v(this.TAG, "resumePreview");
        this.mPreviewing = true;
        this.mCameraManager.L0().ifPresent(new Uc.b(22));
    }

    public void resumeRecording() {
        L3.l.g().m("recording_resume");
        LogU.i(this.TAG, "onPauseButtonClick resumeVideoRecording");
        com.android.camera.module.video.x xVar = this.mRecorderController;
        com.android.camera.module.video.u uVar = this.mRecordRuntimeInfo;
        xVar.getClass();
        try {
            xVar.f15811a.resume();
            uVar.f15798c = SystemClock.uptimeMillis() - uVar.b;
            uVar.b = 0L;
            uVar.f15797a = false;
            uVar.d = "";
            O0.impl().ifPresent(new P.a(23));
            this.mHandler.removeMessages(42);
            if (this.mSubtitilAndTag.f15695a) {
                X0.impl().ifPresent(new Uc.b(24));
            }
            this.mSubtitilAndTag.a(3);
            if (com.android.camera.data.data.v.h0(this.mModuleIndex)) {
                S3.j.impl().ifPresent(new C1527n(7));
            }
            updateRecordingTime();
            Global.getContext().sendBroadcast(new Intent("com.android.camera.action.resume_video_recording"));
            notifyRecordingStateChanged(1);
            this.mRecordRuntimeInfo.f15807n = false;
            G4.a.a("attr_life_state", "click", "video_resume_recording");
        } catch (IllegalStateException e2) {
            Log.e("RecorderController", "failed to resume media recorder", e2);
            xVar.j();
            O0.impl().ifPresent(new P0(29));
            notifyRecordingStateChanged(0);
            this.mSubtitilAndTag.a(4);
        }
        L3.l.g().c("recording_resume");
    }

    public void setAiAudioGain(float f10) {
        C1560b c1560b = this.mAiAudio;
        if (c1560b != null) {
            c1560b.f15735f.removeMessages(5);
            Message messageObtain = Message.obtain();
            messageObtain.what = 5;
            messageObtain.obj = Float.valueOf(f10);
            c1560b.f15735f.sendMessage(messageObtain);
        }
    }

    public void setAiAudioZoomLv() {
        if (this.mRecordRuntimeInfo.f15799f || this.mRecordRuntimeInfo.f15797a) {
            this.mAiAudio.h();
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void setAiAudioZoomLvManually(float f10) {
        if (this.mRecordRuntimeInfo.f15799f || this.mRecordRuntimeInfo.f15797a) {
            C1560b c1560b = this.mAiAudio;
            c1560b.f15743n = f10;
            c1560b.h();
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportCameraPreviewCompressionModes", type = 2)
    public void setCameraPreviewCompression() {
        boolean zF = this.mUserRecordSetting.f(this.mCameraManager.r().f6950a);
        this.mCameraManager.N().f6521a.f6561C3 = zF ? 1 : 0;
    }

    @Override // com.android.camera.module.BaseModule
    public void setNormalHDRTargetState(boolean z4) {
        this.mNormalHDRTargetState = z4;
    }

    @Override // com.android.camera.module.VideoBase
    public void setOrientationParameter() {
        super.setOrientationParameter();
        this.mAiAudio.f15741l = ((C3305a) this.mAppStateMgr).f28147c;
    }

    public void setOverheatTipAlreadyShown(boolean z4) {
        this.mOverheatTipAlreadyShown = z4;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void setParameter(C3364a c3364a) {
        super.setParameter(c3364a);
        if ("quick_video_handle_key".equals(Z.a.f().f21575t)) {
            this.mQuickVideo = true;
            Z.a.f().f21575t = null;
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void setTrackRect(Rect rect, int i10) {
        C1560b c1560b;
        double[] dArr;
        double d10;
        double d11;
        if (this.mRecordRuntimeInfo.f15799f && (c1560b = this.mAiAudio) != null) {
            J2 j2B = this.mCallback.B();
            if (C2792a.g()) {
                return;
            }
            Rect rect2 = c1560b.f15747r;
            if (rect2.equals(rect) && i10 == c1560b.f15748s) {
                return;
            }
            rect2.set(rect);
            c1560b.f15748s = i10;
            if (c1560b.b != null) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (!C3593b.d0()) {
                    if (D.a.b()) {
                        Rect rect3 = new Rect();
                        int iCenterX = rect2.centerX();
                        int iCenterY = rect2.centerY();
                        LogC.v("AiAudioController", "focusRect: " + rect2 + ", recording orientation = " + c1560b.f15742m, new Object[0]);
                        int i11 = j2B.f77s;
                        int i12 = j2B.f78t;
                        LogC.v("AiAudioController", B2.e(i11, i12, "CameraScreenNail: renderWidth = ", ", renderHeight = "), new Object[0]);
                        float f10 = (float) i12;
                        float f11 = 1920.0f / f10;
                        float f12 = i11;
                        float f13 = 1080.0f / f12;
                        if (i11 > i12) {
                            int i13 = c1560b.f15742m;
                            if (i13 == 90) {
                                iCenterX = rect2.centerY();
                                iCenterY = i11 - rect2.centerX();
                            } else if (i13 == 270) {
                                iCenterX = i12 - rect2.centerY();
                                iCenterY = rect2.centerX();
                            }
                            f11 = 1920.0f / f12;
                            f13 = 1080.0f / f10;
                        }
                        int i14 = (int) (iCenterX * f13);
                        int i15 = (int) (iCenterY * f11);
                        rect3.set(i14 - 10, i15 - 10, i14 + 10, i15 + 10);
                        c1560b.f15735f.removeMessages(4);
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 4;
                        messageObtain.arg1 = i10;
                        messageObtain.obj = rect3;
                        c1560b.f15735f.sendMessage(messageObtain);
                        return;
                    }
                    return;
                }
                float f14 = c1560b.f15745p;
                if (f14 == 0.0f || c1560b.f15746q == 0.0f) {
                    dArr = new double[2];
                } else {
                    double degrees = Math.toDegrees(Math.atan(Math.tan(Math.toRadians(f14) / 2.0d) / c1560b.f15743n)) * 2.0d;
                    double degrees2 = Math.toDegrees(Math.atan(Math.tan(Math.toRadians(c1560b.f15746q) / 2.0d) / c1560b.f15743n)) * 2.0d;
                    Locale locale = Locale.US;
                    LogC.v("AiAudioController", "mBaseHorFOV = " + c1560b.f15745p + ", mBaseVerFOV = " + c1560b.f15746q, new Object[0]);
                    LogC.v("AiAudioController", "mBaseZoomRatio = " + c1560b.f15743n + ", currentRatioHorFov = " + degrees + ", currentRatioVerFov = " + degrees2, new Object[0]);
                    double dTan = (Math.tan(Math.toRadians(degrees) / 2.0d) * 2.0d) / 1920.0d;
                    double dTan2 = (Math.tan(Math.toRadians(degrees2) / 2.0d) * 2.0d) / 1080.0d;
                    int iCenterX2 = rect2.centerX() + (-540);
                    int iCenterY2 = rect2.centerY() + (-960);
                    int i16 = c1560b.f15741l;
                    if (i16 != 90) {
                        if (i16 == 180) {
                            d10 = (-dTan2) * ((double) iCenterX2);
                        } else if (i16 != 270) {
                            d10 = ((double) iCenterX2) * dTan2;
                            dTan2 = -dTan2;
                        }
                        d11 = dTan2 * ((double) iCenterY2);
                        double d12 = -Math.toDegrees(Math.atan(d10));
                        dArr = new double[]{d12, Math.toDegrees(Math.atan(Math.cos(Math.toRadians(d12)) * d11))};
                    } else {
                        dTan = -dTan;
                    }
                    double d13 = ((double) iCenterY2) * dTan;
                    double d14 = dTan * ((double) iCenterX2);
                    d10 = d13;
                    d11 = d14;
                    double d122 = -Math.toDegrees(Math.atan(d10));
                    dArr = new double[]{d122, Math.toDegrees(Math.atan(Math.cos(Math.toRadians(d122)) * d11))};
                }
                if (dArr.length >= 2) {
                    c1560b.f15735f.removeMessages(4);
                    Message messageObtain2 = Message.obtain();
                    messageObtain2.what = 4;
                    Bundle bundle = new Bundle();
                    bundle.putDoubleArray("tracker", dArr);
                    bundle.putInt("type", i10);
                    messageObtain2.setData(bundle);
                    c1560b.f15735f.sendMessage(messageObtain2);
                }
            }
        }
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public boolean shouldCheckSatFallbackState() {
        C0996g capabilities;
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        if (interfaceC3314j != null && ((capabilities = interfaceC3314j.getCapabilities()) == null || !capabilities.B0(d6.I.f20710E0.b()))) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (!C3593b.u() || F3.f.T().d() == -1) {
            return false;
        }
        if (getActualCameraId() == F3.f.T().d() || getActualCameraId() == F3.f.T().i()) {
            return !this.mInStartingFocusRecording;
        }
        return false;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean shouldReleaseLater() {
        return super.shouldReleaseLater() || this.mPrepareRecording;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public boolean slowMotionSuperClickEvent() {
        return true;
    }

    public void startCameraSession(boolean z4) {
        Surface surface = this.mRecorderController.f15815h;
        if (surface == null) {
            return;
        }
        Size sizeD = Xb.E.d(surface);
        if (sizeD.getWidth() <= 1 || sizeD.getHeight() <= 1) {
            return;
        }
        if (this.mUserRecordSetting.f(this.mCameraManager.r().f6950a)) {
            startHighSpeedRecordSession();
        } else {
            startRecordSession();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public void startHighSpeedRecordSession() {
        checkDisplayOrientation();
        Surface surfaceE = this.mRecorderController.e();
        C3090f c3090fCf = this.mCallback.Cf();
        LogK.i(this.TAG, "startHighSpeedRecordSession: recordSurface = " + Xb.E.c(surfaceE));
        this.mModuleStateMgr.n(c3090fCf.r());
        startHighSpeedRecordSession(this.mOperatingMode, c3090fCf.p(), surfaceE, this.mUserRecordSetting.b, this.mCameraManager.L(), this.mUserRecordSetting.f15703g, this, this, this.mCameraManager.k0());
        this.mCameraManager.I0().y0();
    }

    @Override // com.android.camera.module.VideoBase
    public void startPreview() {
        Log.v(this.TAG, "startPreview: previewing=" + this.mPreviewing);
        checkDisplayOrientation();
        this.mPreviewing = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void startPreviewAfterRecord() {
        if (!isDeviceAndModuleAlive() || this.mCallback.sc()) {
            return;
        }
        unlockAeAfAfterRecord();
        startPreviewAfterRecord(this.mUserRecordSetting.f(this.mCameraManager.r().f6950a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void startRecordSession() {
        checkDisplayOrientation();
        C3090f c3090fCf = this.mCallback.Cf();
        this.mModuleStateMgr.n(c3090fCf.r());
        Log.d(this.TAG, String.format(Locale.ENGLISH, "startRecordSession: operatingMode = 0x%x enableVideoSnapshot = %b mode = %s", Integer.valueOf(this.mOperatingMode), Boolean.valueOf(this.mEnableVideoSnapshot), this.mUserRecordSetting.e), new Object[0]);
        Surface surfaceP = c3090fCf.p();
        Surface surfaceE = this.mRecorderController.e();
        LogK.i(this.TAG, "startRecordSession: previewSurface: " + Xb.E.c(surfaceP) + ", recordSurface = " + Xb.E.c(surfaceE));
        if (surfaceP == null && this.mCallback.isActivityPaused() && isPurePreview()) {
            Log.w(this.TAG, "startRecordSession: previewSurface is null And Activity is paused.", new Object[0]);
            return;
        }
        startRecordSession(surfaceP, surfaceE, this, this.mCameraManager.L(), this.mCameraManager.o0(), this.mOperatingMode, this.mEnableVideoSnapshot, this.mCameraManager.k0(), this);
        this.mCameraManager.I0().y0();
        this.mPreviewing = true;
    }

    @Override // com.android.camera.module.VideoBase
    public void startVideoRecording() {
        super.startVideoRecording();
        if (this.mInStartingFocusRecording || this.mWaitingShutterSoundFinish) {
            return;
        }
        String str = this.TAG;
        Locale locale = Locale.ENGLISH;
        LogK.i(str, "startVideoRecording: mode=".concat(this.mUserRecordSetting.e));
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (!isDeviceAndModuleAlive() || abstractC0984aR == null || this.mCallback == null) {
            onStartRecorderFail();
            return;
        }
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.N6()) {
            this.mBoostHandle = P9.c.b().f(3000, 0);
        }
        if (com.android.camera.data.data.o.T() && !D.a.b() && com.android.camera.data.data.j.q()) {
            String str2 = com.android.camera.module.video.j.f15768h;
            j.b.f15774a.b();
        }
        prepareRecordingUI();
        if (this.mCameraManager.x0()) {
            L3.l.g().n(L3.a.f4669a0);
        } else {
            L3.l.g().n(L3.a.f4667Z);
        }
        e0.q qVarF = Z.a.f();
        N9.f.i(12, Integer.valueOf(qVarF.B(qVarF.f21573r)), Integer.valueOf(F3.f.T().f2680a.f2662a), Long.valueOf(System.currentTimeMillis()));
        lockScreenOrientation(true);
        initRecordingSetting(abstractC0984aR);
    }

    @Override // com.android.camera.module.VideoBase
    public boolean stopVideoRecording(boolean z4) {
        String str = this.TAG;
        Locale locale = Locale.ENGLISH;
        LogK.i(str, "stopVideoRecording>> recording: " + this.mRecordRuntimeInfo.f15799f + ", from release: " + z4);
        int iF = P9.c.b().f(1200, 6);
        L3.l.g().n(L3.a.f4644A0);
        super.stopVideoRecording(z4);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (checkStopInvalid(z4)) {
            this.isMaxFileSizeReached = false;
            P9.c.b().i(iF);
            return false;
        }
        if (this.mModuleIndex == 180) {
            c1.impl().ifPresent(new Y1.d(13));
        }
        e0.q qVarF = Z.a.f();
        N9.f.i(14, Integer.valueOf(qVarF.B(qVarF.f21573r)), Integer.valueOf(F3.f.T().f2680a.f2662a), Long.valueOf(System.currentTimeMillis()));
        Trace.beginSection("RECORDING_STOP");
        enableCameraControls(false);
        this.isMaxFileSizeReached = false;
        this.mOverheatTipAlreadyShown = false;
        com.android.camera.module.video.u uVar = this.mRecordRuntimeInfo;
        uVar.f15797a = false;
        uVar.f15807n = false;
        a.C0047a c0047a = this.mTrackInfoBuilder;
        String strValueOf = String.valueOf(this.mUserRecordSetting.f15699C);
        Hb.a aVar = c0047a.f3430a;
        String str2 = aVar.f3428v;
        if (str2 == null || !str2.equalsIgnoreCase("null")) {
            aVar.f3428v = strValueOf;
        }
        this.mPrepareRecording = false;
        lockScreenOrientation(false);
        checkActivityOrientation();
        if (z4) {
            Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new Z(this, 0));
        } else {
            doStop(false);
        }
        e0.q qVarF2 = Z.a.f();
        qVarF2.f();
        qVarF2.o(0, "pref_video_recorder_switch_state");
        qVarF2.b();
        doStopUI();
        checkSceneToExitHibernation();
        updateRecordStateWhenStopRecording();
        this.mUserRecordSetting.f15699C = 0;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.S0();
        notifyRecordingStateChanged(0);
        if (com.android.camera.data.data.j.V()) {
            V3.J.impl().ifPresent(new a0(this, 0));
        }
        if (this.mCallback != null && !isThumbnailUpdated(this.mUserRecordSetting.f15705i.f27439a)) {
            updateVideoThumbnail();
        }
        CompositeDisposable compositeDisposable = this.mContinousRecordDisposable;
        if (compositeDisposable != null && !compositeDisposable.isDisposed()) {
            Log.d(this.TAG, "dispose mContinousRecordDisposable", new Object[0]);
            this.mContinousRecordDisposable.dispose();
            this.mContinousRecordDisposable = null;
        }
        C0491 c0491 = c3593b.e;
        c0491.getClass();
        if (!(c0491 instanceof C0523)) {
            P9.c.b().i(iF);
        }
        this.mRecorderController.f15820m.set(-1);
        Trace.endSection();
        LogK.i(this.TAG, "stopVideoRecording<<time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
        return true;
    }

    public boolean superSlowMotionDisableRecord() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public boolean supportEvOverlap() {
        if (com.android.camera.data.data.v.T()) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.b6();
    }

    @JacocoForceIgnore
    public boolean takeVideoSnapShoot(boolean z4) {
        if (!this.mModuleStateMgr.isPaused() && !this.mCallback.isActivityPaused()) {
            com.android.camera.module.video.u uVar = this.mRecordRuntimeInfo;
            if (uVar.f15800g || !uVar.f15799f || !isDeviceAndModuleAlive()) {
                return false;
            }
            if (l4.C.q()) {
                stopVideoRecording(false);
                return false;
            }
            l4.j jVarL2 = this.mCallback.L2();
            if (jVarL2.f23568f) {
                Log.w("ImageSaver", "ImageSaver is full", new Object[0]);
            }
            if (jVarL2.f23568f) {
                getActivityOpt().ifPresent(new Wc.a(19));
                return false;
            }
            L3.l.g().m("recording_capture");
            cameraLabsDumpIspNdd();
            String strA = C0550d3.a(System.currentTimeMillis());
            LogK.i(this.TAG, "takeVideoSnapShoot generateTitle = " + strA);
            this.mCameraManager.N().V(l4.C.d(strA, FUMediaConstants.IMAGE_FORMAT_JPG), true, true, false);
            if (!this.mEnableVideoSnapshot) {
                takePreviewSnapShoot(strA);
                return false;
            }
            if (isVideoCaptureUsePreview()) {
                takePreviewSnapShoot(strA);
                return false;
            }
            captureAnim(z4);
            InterfaceC3314j interfaceC3314j = this.mCameraManager;
            interfaceC3314j.O0(Ag.c.u(interfaceC3314j.G0(), ((C3305a) this.mAppStateMgr).f28147c, 90), getJpegPictureCallback());
            this.mRecordRuntimeInfo.f15800g = true;
            triggerSnapShotInVideo();
            return true;
        }
        return false;
    }

    @Override // com.android.camera.module.VideoBase
    public void trackVideoInfo(a.C0047a c0047a) {
        C2301c c2301c;
        String str = "audio zoom";
        a.C0047a c0047a2 = this.mTrackInfoBuilder;
        c0047a2.f3430a.f3418l = this.mSubtitilAndTag.f15695a;
        C1560b c1560b = this.mAiAudio;
        c1560b.getClass();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        String[] strArr = null;
        if (D.a.b() && c1560b.f() && (c2301c = (C2301c) Z.a.i().v(C2301c.class)) != null) {
            String componentValue = c2301c.getComponentValue(c1560b.f15736g);
            componentValue.getClass();
            if (componentValue.equals("3d record")) {
                str = "3d record";
            } else if (!componentValue.equals("audio zoom")) {
                str = "normal";
            }
            strArr = new String[]{str, String.valueOf(c1560b.f15743n)};
        }
        c0047a2.f3430a.f3420n = strArr;
        super.trackVideoInfo(c0047a);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionArea", type = 2)
    public Rect translateRect(Rect rect) {
        int i10 = C3290b.p(1).right;
        return new Rect((rect.top * 720) / i10, ((i10 - rect.right) * 720) / i10, (rect.bottom * 720) / i10, ((i10 - rect.left) * 720) / i10);
    }

    @JacocoForceIgnore
    public void trySaveVidoeFile(boolean z4) {
        C3134a c3134a = this.mUserRecordSetting.f15705i;
        Uri uri = c3134a.f27439a;
        Log.d(this.TAG, "trySaveVideoFile uri: " + uri + ", postProcessingSucceed: " + z4 + ", isCaptureIntent: " + isCaptureIntent(), new Object[0]);
        if (uri == null) {
            int i10 = this.mModuleIndex;
            if (i10 == 208 || i10 == 207 || i10 == 217) {
                V3.B.impl().ifPresent(new C1527n(8));
                return;
            }
            return;
        }
        if (!isCaptureIntent()) {
            if (z4) {
                saveVideo(true, false, c3134a);
            } else {
                videoFileDurationInvalid();
            }
            this.mUserRecordSetting.f15710n = null;
            return;
        }
        if (this.mModuleStateMgr.isPaused() || this.mCallback.isActivityPaused()) {
            return;
        }
        this.mCallback.T6();
        onNewUriArrived(null, false, "VID", false);
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void unRegisterProtocol() {
        super.unRegisterProtocol();
        S3.g gVar = g.a.f8386a;
        gVar.b(InterfaceC1088p.class, this);
        gVar.b(R0.class, this);
        gVar.b(V3.I0.class, this);
        gVar.b(V3.I.class, this);
        gVar.b(InterfaceC1073h0.class, this);
        gVar.b(m1.class, this);
        this.mTopConfigProtocol.unRegisterProtocol();
        getModuleCallback().H4().c();
    }

    public void updateASD(boolean z4) {
        if (162 == this.mModuleIndex && this.mCameraManager.r() != null) {
            if (z4) {
                boolean z7 = C3593b.f29847h;
                C3593b.C0436b.f29857a.e.getClass();
            }
            Log.d(this.TAG, "Video ASD = false", new Object[0]);
            this.mCameraManager.F0(false);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioTrack", type = 0)
    public void updateAiAudioTrack() {
        int i10 = this.mModuleIndex;
        if (i10 == 162 || i10 == 227) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.b0()) {
                int i11 = this.mModuleIndex;
                com.android.camera.data.data.j.i0(i11, com.android.camera.data.data.o.A(i11));
            }
        }
    }

    public void updateAiEnhancedVideo() {
        if (C0998h.O3(this.mCameraManager.getCapabilities())) {
            boolean zR = com.android.camera.data.data.v.r(this.mModuleIndex);
            if (this.mCameraManager.r() != null) {
                this.mCameraManager.N().k(zR);
                this.mCameraManager.N().g(zR);
            }
        }
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public void updateAutoHibernation() {
        super.updateAutoHibernation();
        this.mTrackInfoBuilder.f3430a.f3422p = ((C3305a) this.mAppStateMgr).e;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public void updateAutoHibernationFirstRecordingTime() {
        InterfaceC1070g.impl().ifPresent(new C0739x(this, 14));
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public void updateColorSpace(@NonNull a.j jVar) {
        C3090f c3090fCf = this.mCallback.Cf();
        Ge.a aVar = jVar.f3103a;
        Ge.a aVar2 = jVar.b;
        c3090fCf.f27137u = aVar;
        c3090fCf.f27138v = aVar2;
        Log.d("RenderEngineV2", "V2: setTextureColorSpace: " + aVar, new Object[0]);
        Be.k kVar = c3090fCf.f27132p;
        kVar.f1150l = aVar;
        kVar.f1152n = false;
        c3090fCf.C(c3090fCf.f27138v);
        c3090fCf.f27132p.f1151m = true;
        Log.d("RenderEngineV2", "setColorSpaceChanged: true", new Object[0]);
        EffectController.q().S(c3090fCf);
    }

    public void updateExposureTime() {
        boolean zBooleanValue = com.android.camera.module.video.D.l().booleanValue();
        String str = SessionDescription.SUPPORTED_SDP_VERSION;
        if (zBooleanValue) {
            str = (String) Z.a.a().t(A0.class).map(new C0598n1(18)).orElse(SessionDescription.SUPPORTED_SDP_VERSION);
        }
        this.mCameraManager.L0().ifPresent(new C0724s(str, 4));
    }

    public void updateFilter() {
        if (!isDolbyVisionPreview()) {
            EffectController.q().L(P0.d.f6479w);
            return;
        }
        if (com.android.camera.data.data.j.b(getModuleIndex())) {
            EffectController effectControllerQ = EffectController.q();
            W0.y yVar = W0.y.d;
            effectControllerQ.L(P0.d.b(1, 103));
        } else {
            EffectController effectControllerQ2 = EffectController.q();
            W0.y yVar2 = W0.y.d;
            effectControllerQ2.L(P0.d.b(1, 102));
        }
    }

    public void updateFpsRange() {
        if (isDeviceAndModuleAlive()) {
            InterfaceC3314j interfaceC3314j = this.mCameraManager;
            interfaceC3314j.v(this.mUserRecordSetting.f15703g, this.mUserRecordSetting.f(interfaceC3314j.r().f6950a));
        }
    }

    @JacocoIgnore(ignore = false, key = "supportProVideo", type = 0)
    public void updateISO(@NonNull String str) {
        String strL = com.android.camera.module.video.D.l().booleanValue() ? Z.a.a().l(getIsoKey(), str) : str;
        if (strL == null || strL.equals(str) || this.mCameraManager.r() == null) {
            this.mCameraManager.r().I0(0);
        } else {
            this.mCameraManager.r().I0(Math.min(Ch.j.i(0, strL), C0998h.w(this.mCameraManager.getCapabilities())));
        }
    }

    @JacocoIgnore(ignore = false, key = "isCinematicDollySupported", type = 0)
    public void updateIntellDolly() {
        if (this.mModuleIndex == 227) {
            com.android.camera.data.data.v.B();
            P5.G gN = this.mCameraManager.N();
            gN.getClass();
            Log.d("CameraConfigManager", "setIntellDollyEnable false", new Object[0]);
            gN.f6521a.getClass();
            P5.G gN2 = this.mCameraManager.N();
            gN2.getClass();
            Log.d("CameraConfigManager", "setIntellDollyFeatureEnable false", new Object[0]);
            gN2.f6521a.getClass();
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionArea", type = 2)
    public void updateMotionDetectionRect() {
        S0.impl().ifPresent(new C0655z(this, 21));
    }

    public void updatePictureAndPreviewSize() {
        CamcorderProfile camcorderProfile = this.mUserRecordSetting.f15706j;
        double d10 = ((double) camcorderProfile.videoFrameWidth) / ((double) camcorderProfile.videoFrameHeight);
        updateVideoSize(d10);
        updatePictureSize(d10, this.mUserRecordSetting.f15701c);
        updatePreviewSize(d10, this.mUserRecordSetting.f15701c);
    }

    public void updatePictureSize(double d10, Size size) {
        int width = size.getWidth();
        int height = size.getHeight();
        C0996g capabilities = this.mCameraManager.getCapabilities();
        this.mCameraManager.Y(C3470n.e(capabilities.b0(256, capabilities.b), d10, width, height));
        LogK.i(this.TAG, "pictureSize: " + this.mCameraManager.o0());
    }

    public void updatePreviewSize(double d10, Size size) {
        Size sizeC = C3470n.c(size);
        C0996g capabilities = this.mCameraManager.getCapabilities();
        this.mCameraManager.p0(C3470n.e(capabilities.c0(capabilities.b, SurfaceTexture.class), d10, sizeC.getWidth(), sizeC.getHeight()));
        updateCameraScreenNailSize(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
    }

    public void updateRatioInRecordingState() {
        if (this.mUserRecordSetting != null) {
            Log.d(this.TAG, "[VideoSwitch] updateRatioInRecordingState: isCimenaRatio = " + this.mUserRecordSetting.f15698B, new Object[0]);
            com.android.camera.data.data.v.m0(162, this.mUserRecordSetting.f15698B);
            updatePreferenceTrampoline(60);
        }
    }

    public void updateRecordStateWhenStopRecording() {
        O0.impl().ifPresent(new C0740x0(this, 15));
    }

    @Override // com.android.camera.module.VideoBase
    public void updateRecordingTime() {
        super.updateRecordingTime();
        if (this.mRecordRuntimeInfo.f15799f) {
            if (Xe.u.O(com.android.camera.module.video.y.f15822a, this.mUserRecordSetting.f15704h)) {
                return;
            }
            com.android.camera.module.video.u uVar = this.mRecordRuntimeInfo;
            uVar.getClass();
            long jUptimeMillis = SystemClock.uptimeMillis() - uVar.f15798c;
            if (uVar.f15797a) {
                jUptimeMillis = uVar.b;
            }
            String textOfShowTime = getTextOfShowTime(jUptimeMillis, this.mUserRecordSetting.e(this.mModuleIndex, jUptimeMillis));
            this.mRecordingSecondTime = Ti.b.f(jUptimeMillis, true, false, false, 28);
            updateRecordingTimeUI(this.mUserRecordSetting, jUptimeMillis, textOfShowTime);
            com.android.camera.module.video.u uVar2 = this.mRecordRuntimeInfo;
            uVar2.d = textOfShowTime;
            triggerNextRecordTimeUpdate(uVar2, jUptimeMillis, textOfShowTime);
            com.android.camera.module.video.B b4 = this.mUserRecordSetting;
            if (!b4.d || b4.f15713q <= 0) {
                return;
            }
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if ((c3593b.q0() || c3593b.r0()) && jUptimeMillis > this.mUserRecordSetting.f15713q) {
                stopVideoRecording(false);
                String str = this.TAG;
                StringBuilder sbC = C0589l2.c(jUptimeMillis, "updateRecordingTime ", " mTimeLapseDuration ");
                sbC.append(this.mUserRecordSetting.f15713q);
                Log.d(str, sbC.toString(), new Object[0]);
            }
        }
    }

    public void updateRecordingTimeUI(com.android.camera.module.video.B b4, long j10, String str) {
        c1.impl().ifPresent(new C0920l(4, this, str));
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    @JacocoIgnore(ignore = false, key = "supportVideoSAT", type = 0)
    public void updateSATZooming(int i10) {
        if (((N5.I) getZoomManager()).E8()) {
            this.mCameraManager.A(getZoomManager().x0(i10));
            updatePreferenceInWorkThread(93);
        } else if (isInRecording()) {
            this.mCameraManager.E(getZoomManager().x0(i10) > 0);
            updatePreferenceInWorkThread(132);
        }
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }

    public void updateSoftLightRing() {
        EffectController.q().T(Y.a.f10219f.f10223a, this.mCallback.Cf());
    }

    public void updateVideoSize(double d10) {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        List listC0 = capabilities.c0(capabilities.b, MediaRecorder.class);
        CamcorderProfile camcorderProfile = this.mUserRecordSetting.f15706j;
        Size sizeE = C3470n.e(listC0, d10, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight);
        this.mUserRecordSetting.f15701c = sizeE;
        LogK.i(this.TAG, "videoSize: " + sizeE);
    }

    public void updateVideoStabilization(boolean z4) {
        boolean zForceOISOn = forceOISOn();
        Log.d(this.TAG, A.M.f("updateVideoStabilization: eisOn = ", ", forceOISOn = ", z4, zForceOISOn), new Object[0]);
        if (needDisableEISAndOIS() && !zForceOISOn) {
            Log.d(this.TAG, "videoStabilization: disabled EIS and OIS", new Object[0]);
            this.mCameraManager.N().B(false);
            this.mCameraManager.N().C(false);
            this.mCallback.Cf().m(1.0f, 1.0f);
            return;
        }
        if (!z4 || zForceOISOn) {
            Log.d(this.TAG, "videoStabilization: OIS", new Object[0]);
            this.mCameraManager.N().B(false);
            this.mCameraManager.N().C(true);
            this.mCallback.Cf().m(1.0f, 1.0f);
            return;
        }
        Log.d(this.TAG, "videoStabilization: EIS", new Object[0]);
        this.mCameraManager.N().C(false);
        this.mCameraManager.N().B(true);
        if (C0998h.M0(this.mCameraManager.getCapabilities())) {
            return;
        }
        this.mCallback.Cf().m(0.8f, 0.8f);
    }

    public void updateZoomButtonForRecording(boolean z4) {
        if (z4) {
            getZoomManager().x2(true);
            getZoomManager().d1();
        } else {
            getZoomManager().i1();
            getZoomManager().x2(false);
        }
    }

    public boolean useBackToStopRecording() {
        if (!this.mRecordRuntimeInfo.f15799f) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC3306b interfaceC3306b = this.mAppStateMgr;
        if (jCurrentTimeMillis - ((C3305a) interfaceC3306b).f28146a <= com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
            stopVideoRecording(false);
            return true;
        }
        ((C3305a) interfaceC3306b).f28146a = jCurrentTimeMillis;
        LogU.i(this.TAG, "onBackPressed, press again to stop recording");
        c1.impl().ifPresent(new Zc.c(13));
        return true;
    }

    @Override // com.android.camera.module.VideoBase
    public void videoFileDurationInvalid() {
        super.videoFileDurationInvalid();
        b4.c(Global.getContext(), R.string.fw0, false);
        this.mUserRecordSetting.c();
        enableCameraControls(true);
        L3.l.g().p(L3.a.f4644A0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void pauseRecording(boolean z4, IntFunction intFunction) {
        L3.l.g().m("recording_pause");
        this.mRecordRuntimeInfo.f15807n = z4;
        if (z4) {
            com.android.camera.module.video.x xVar = this.mRecorderController;
            xVar.getClass();
            Log.d("RecorderController", "pauseVideoRecording", new Object[0]);
            com.android.camera.module.video.u uVar = xVar.f15813f;
            if (uVar.a()) {
                try {
                    vb.p pVar = xVar.f15811a;
                    if (pVar != null) {
                        if (z4) {
                            pVar.pause();
                        } else {
                            pVar.l(intFunction);
                        }
                    }
                } catch (IllegalStateException unused) {
                    Log.e("RecorderController", "failed to pause media recorder", new Object[0]);
                }
                uVar.b = SystemClock.uptimeMillis() - uVar.f15798c;
                uVar.f15797a = true;
                VideoModule videoModule = VideoModule.this;
                videoModule.mHandler.removeMessages(42);
                videoModule.updateRecordingTime();
                videoModule.recheckAiAudioConfig(false);
            }
        }
        this.mSubtitilAndTag.a(2);
        G4.a.a("attr_life_state", "click", "video_pause_recording");
        if (this.mSubtitilAndTag.f15695a) {
            X0.impl().ifPresent(new Y1.d(14));
        }
        if (com.android.camera.data.data.v.h0(this.mModuleIndex)) {
            S3.j.impl().ifPresent(new com.android.camera.features.mode.capture.p(9));
        }
        LogU.i(this.TAG, "onPauseButtonClick onPause");
        O0.impl().ifPresent(new Vc.a(18));
        Global.getContext().sendBroadcast(new Intent("com.android.camera.action.pause_video_recording"));
        notifyRecordingStateChanged(2);
        L3.l.g().c("recording_pause");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean isEisOn(boolean z4) {
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR == null) {
            Log.i(this.TAG, " camera2Proxy is Null, return default eis", new Object[0]);
            return true;
        }
        com.android.camera.module.video.B b4 = this.mUserRecordSetting;
        int i10 = this.mModuleIndex;
        b4.getClass();
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.e.W4()) {
            Log.d("UserRecordSetting", "isEisOn: isSupportedMovieSolid false", new Object[0]);
        } else {
            boolean zA0 = com.android.camera.data.data.h.A0(i10);
            int i11 = abstractC0984aR.f6950a;
            if (zA0 && F3.f.f0(i11)) {
                Log.d("UserRecordSetting", "ultra as macro eis", new Object[0]);
                return true;
            }
            int iH = F3.f.T().h();
            C0491 c0491 = c3593b.e;
            if (i11 == iH && c0491.R6()) {
                Log.d("UserRecordSetting", "isEisOn: standalone macro camera", new Object[0]);
            } else {
                if (com.android.camera.data.data.v.r(i10)) {
                    Log.d("UserRecordSetting", "ai enhanced video enable EIS", new Object[0]);
                    return true;
                }
                if (com.android.camera.data.data.v.P(i10)) {
                    Log.i("UserRecordSetting", "super eis", new Object[0]);
                    return true;
                }
                if (com.android.camera.data.data.h.f1(i10)) {
                    Log.d("UserRecordSetting", "isEisOn: force video eis", new Object[0]);
                    return true;
                }
                C0996g c0996gO = F3.f.T().O(i11);
                if (com.android.camera.data.data.j.d0(i10, c0996gO) && F3.f.T().b0(i11)) {
                    if (c0996gO != null) {
                        if (c0996gO.f7177Q == null) {
                            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20914H;
                            if (c0996gO.B0(j10.b())) {
                                Byte b10 = (Byte) d6.K.g(c0996gO.d, j10, d6.K.f20871a);
                                c0996gO.f7177Q = Boolean.valueOf(b10 != null && b10.byteValue() == 1);
                            } else {
                                c0996gO.f7177Q = Boolean.FALSE;
                            }
                        }
                        if (c0996gO.f7177Q.booleanValue()) {
                        }
                    }
                    Log.d("UserRecordSetting", "isEisOn: vhdr on", new Object[0]);
                } else if (!com.android.camera.data.data.h.C0() && (i10 == 180 || i10 == 169 || i10 == 164)) {
                    Log.d("UserRecordSetting", "isEisOn: isMovieSolidOn false", new Object[0]);
                } else if (!b4.j() && !"fast".equals(b4.e)) {
                    Log.d("UserRecordSetting", "isEisOn: isNormalMode false", new Object[0]);
                } else if (z4 && i10 != 227) {
                    Log.d("UserRecordSetting", C0644w3.i("isEisOn: needChooseBeauty, moduleIndex=", i10), new Object[0]);
                } else {
                    if (com.android.camera.module.video.D.i(i11) == 0 && C0998h.E0(b4.b, 30, c0996gO)) {
                        Log.d("UserRecordSetting", C0542c0.k(new StringBuilder("isEisOn: "), "@30Fps", b4.b), new Object[0]);
                        return true;
                    }
                    boolean z10 = com.android.camera.module.video.D.i(i11) == 60;
                    if (z10 && C0998h.E0(b4.b, 60, c0996gO)) {
                        Log.d("UserRecordSetting", C0542c0.k(new StringBuilder("isEisOn: "), "@60Fps", b4.b), new Object[0]);
                        return true;
                    }
                    if (com.android.camera.module.video.D.i(i11) == 120) {
                        if (C0998h.E0(b4.b, 120, c0996gO)) {
                            Log.d("UserRecordSetting", C0542c0.k(new StringBuilder("isEisOn: "), "@120Fps", b4.b), new Object[0]);
                            return true;
                        }
                        if (b4.h()) {
                            Log.d("UserRecordSetting", C0542c0.k(new StringBuilder("isEisOn : force off EIS for "), "@120Fps", b4.b), new Object[0]);
                        }
                    } else {
                        if (b4.i()) {
                            boolean z11 = C0998h.E0(Integer.parseInt("3001"), 24, c0996gO) && com.android.camera.data.data.h.C0();
                            Log.d("UserRecordSetting", A.O.b("EIS 8k ", z11), new Object[0]);
                            return z11;
                        }
                        if (!z10 ? !com.android.camera.data.data.m.e(b4.b) || c0491.q1() : C0998h.r0(c0996gO) || C0998h.o0(b4.b, c0996gO)) {
                            Log.i("UserRecordSetting", "default eis", new Object[0]);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public void startPreviewAfterRecord(boolean z4) {
        int i10 = this.mModuleIndex;
        if ((i10 == 180 || i10 == 162) && z4) {
            this.mCameraManager.r().X0();
        } else if (L.f15593a == 172) {
            this.mCameraManager.r().X0();
        } else {
            this.mCameraManager.r().e1();
        }
    }

    @Override // com.android.camera.module.VideoBase
    public void resetFocusState(double d10) {
        super.resetFocusState(d10);
        if (com.android.camera.data.data.o.A(this.mModuleIndex)) {
            setTrackRect(new Rect(), 4);
        }
    }

    public void startHighSpeedRecordSession(int i10, Surface surface, Surface surface2, int i11, Size size, Range<Integer> range, AbstractC0984a.d dVar, AbstractC0984a.f fVar, boolean z4) {
        this.mCameraManager.Y(size);
        if (z4) {
            this.mCameraManager.r().D0(fVar);
        }
        this.mCameraManager.r().Y0(surface, surface2, i10, range, dVar);
    }

    public void startRecordSession(Surface surface, Surface surface2, AbstractC0984a.f fVar, Size size, Size size2, int i10, boolean z4, boolean z7, AbstractC0984a.d dVar) {
        this.mCameraManager.Y(size);
        this.mCameraManager.N().f6521a.f6569E1 = size2;
        if (z7) {
            this.mCameraManager.r().D0(fVar);
        }
        this.mCameraManager.r().f1(surface, surface2, z4, i10, dVar);
    }
}
