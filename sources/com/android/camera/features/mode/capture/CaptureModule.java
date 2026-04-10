package com.android.camera.features.mode.capture;

import A.C0589l2;
import A.C0594m2;
import A.C0622s1;
import A.C0625t;
import A.C0630u;
import A.C0644w3;
import A.I0;
import A.M0;
import A.O;
import A.P0;
import A.RunnableC0648x2;
import A.W;
import A3.B2;
import A3.C0668c;
import A3.C0714o0;
import A3.C0730u;
import A3.s2;
import C3.C0778f;
import C3.Q;
import C3.U;
import C3.Z;
import C3.k0;
import C3.m0;
import C3.q0;
import Ge.a;
import Ka.s;
import Ka.u;
import N5.C0954c;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import P5.C1004k;
import P5.G;
import P5.H;
import P5.L;
import P5.M;
import P5.N;
import P5.a1;
import S3.g;
import V3.InterfaceC1064d;
import V3.InterfaceC1087o0;
import V3.InterfaceC1108z0;
import V3.O0;
import V3.Z0;
import V3.a1;
import V9.a;
import Xb.C1114d;
import Xb.C1115e;
import android.app.Application;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.SensorEvent;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.location.Location;
import android.media.Image;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b0.F;
import b3.C1345e;
import cc.C1439d;
import com.android.camera.data.data.runing.ComponentRunningTiltValue;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogK;
import com.android.camera.log.LogU;
import com.android.camera.module.BaseModule;
import com.android.camera.module.C1563w;
import com.android.camera.module.Camera2Module;
import com.faceunity.core.camera.FUCameraConstants;
import com.faceunity.wrapper.faceunity;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import d5.C2197a;
import d6.C2215h;
import d6.I;
import d6.J;
import d6.K;
import e6.i;
import f0.C2300b;
import f0.Y;
import f0.j0;
import f0.t0;
import f0.u0;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import j6.C2801f;
import ja.C2808a;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.stream.Stream;
import la.C2897b;
import n9.C3012E;
import o5.C3090f;
import qa.C3189a;
import s0.C3290b;
import s0.C3294f;
import s0.C3299k;
import s3.C3305a;
import s3.C3308d;
import s3.InterfaceC3314j;
import sa.C3324d;
import u3.C3407c;
import v3.C3452D;
import v3.C3461e;
import v3.C3464h;
import v3.C3468l;
import v3.C3477u;
import v9.C3497a;
import vc.EnumC3506b;
import ve.C3508a;
import w7.C3593b;
import xc.C3634a;
import y2.e;
import yc.C3720b;
import za.C3767a;
import zc.C3778g;

/* JADX INFO: loaded from: classes2.dex */
public class CaptureModule extends Camera2Module {
    private static final String TAG = "CaptureModule";
    private static final long WAIT_PROCESS_TIME_INTERVAL = 25;
    private static final long WAIT_PROCESS_TIME_TOTAL = 700;
    private boolean mSdsrCaptureSupported;
    private boolean mSdsrSceneDetected;
    private Disposable mWaitProcessDisposable;
    private final Ka.r mLiveShot = new Ka.r(this);
    private final C3468l mLiveMedia = new C3468l(this);
    private final y2.e mSmartCompositionManager = e.a.f30231a;
    private volatile int mSnapCondition = 0;
    long lastSTUpdatedTimestamp = -1;

    public class a extends C3461e {
        public a(CaptureModule captureModule) {
            super(captureModule);
        }

        @Override // V3.InterfaceC1088p
        public final boolean checkDragBurstEnable(float f10, float f11, boolean z4) {
            int i10;
            CaptureModule captureModule = CaptureModule.this;
            if (z4) {
                Log.d(CaptureModule.TAG, "checkDragBurstEnable: reset and dispose", new Object[0]);
                if (captureModule.mWaitProcessDisposable != null) {
                    captureModule.mWaitProcessDisposable.dispose();
                }
                return false;
            }
            if (Z.a.i().f21937G) {
                Log.d(CaptureModule.TAG, "batteryEmergencyDisableBurstCapture ", new Object[0]);
                return false;
            }
            j0 j0Var = (j0) Z.a.i().v(j0.class);
            if (j0Var != null && j0Var.f21890a && com.android.camera.data.data.h.M0()) {
                Log.d(CaptureModule.TAG, "checkDragBurstEnable: disable burst capture when super moon is on", new Object[0]);
                return false;
            }
            if (Z.a.g().f20609l || C3294f.t() || !captureModule.checkDragCondition()) {
                return false;
            }
            if (f10 < 0.0f) {
                if (captureModule.mSnapCondition != 2 || !captureModule.checkRunningConditionDisableBurst()) {
                    return captureModule.mSnapCondition != 0;
                }
                Log.d(CaptureModule.TAG, "checkDraggingEnable: disable burst condition overrides processing condition", new Object[0]);
                captureModule.mCameraAction.updateSnapCondition(3);
                return true;
            }
            if (f10 >= f11 && (i10 = captureModule.mSnapCondition) != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return false;
                    }
                    Log.d(CaptureModule.TAG, "checkDraggingEnable: disable burst", new Object[0]);
                    return false;
                }
                if (captureModule.mWaitProcessDisposable == null || captureModule.mWaitProcessDisposable.isDisposed()) {
                    captureModule.mWaitProcessDisposable = Observable.intervalRange(1L, 28L, CaptureModule.WAIT_PROCESS_TIME_INTERVAL, CaptureModule.WAIT_PROCESS_TIME_INTERVAL, TimeUnit.MILLISECONDS, CameraSchedulers.sMainThreadScheduler).doOnComplete(new C1479c()).doOnDispose(new d()).subscribe(new K2.h(this, 3));
                    Log.d(CaptureModule.TAG, "checkDraggingEnable: processing, start wait", new Object[0]);
                }
            }
            return true;
        }

        @Override // V3.InterfaceC1088p
        public final boolean checkSnapClickValid() {
            if (!CaptureModule.this.mLiveMedia.f28968f) {
                return true;
            }
            onShutterButtonLongClickCancel(true);
            return false;
        }

        @Override // v3.C3461e, V3.InterfaceC1088p
        @JacocoForceIgnore
        public final boolean onShutterButtonClick(int i10) {
            if (!CaptureModule.this.mLiveMedia.f28968f) {
                return super.onShutterButtonClick(i10);
            }
            Log.v(CaptureModule.TAG, "skip shutter when recording.");
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:104:0x01ce  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00ff  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x010f  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0111  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x011d  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0120  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0135  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x0137  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x0146  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x015b  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x015d  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x016b  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x0179  */
        @Override // V3.InterfaceC1088p
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onShutterButtonFocus(boolean z4, int i10) {
            boolean z7;
            long j10;
            boolean z10;
            boolean z11;
            Integer num;
            ((Camera2Module) CaptureModule.this).mIsCaptureDownScene = false;
            boolean z12 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.a6()) {
                if (2 == i10 || 5 == i10) {
                    boolean z13 = ((BaseModule) CaptureModule.this).mTimerBurst.Ug(140) > 0;
                    if (CaptureModule.this.getImageModuleState().f28960z != 0 || CaptureModule.this.isBlockSnap() || CaptureModule.this.couldTriggerLongExp() || ((((BaseModule) CaptureModule.this).mMutexModePicker.a() && ((Camera2Module) CaptureModule.this).mAiSceneMgr.f28944c) || CaptureModule.this.checkMoreFrameCaptureLockAFAE())) {
                        z7 = false;
                    } else {
                        CaptureModule captureModule = CaptureModule.this;
                        if (!captureModule.mMultiCap.d && !s4.i.s(captureModule.getModuleIndex()) && !z13 && SessionDescription.SUPPORTED_SDP_VERSION.equals(((Camera2Module) CaptureModule.this).mLastFlashMode) && !((C3305a) CaptureModule.this.getAppStateMgr()).f28151i) {
                            CaptureModule captureModule2 = CaptureModule.this;
                            CaptureResult captureResultA = captureModule2.getCameraManager().r().A();
                            C0996g capabilities = ((BaseModule) captureModule2).mCameraManager.getCapabilities();
                            if (capabilities == null) {
                                z10 = false;
                                List<String> list = M.f6804a;
                                Integer num2 = (Integer) K.j(captureResultA, I.f20729K1, 47806);
                                int iIntValue = num2 != null ? 0 : num2.intValue() & 15;
                                z11 = (iIntValue == 2 || z10) ? false : true;
                                int iIntValue2 = (captureResultA == null || (num = (Integer) K.j(captureResultA, I.f20734M1, 47806)) == null) ? 0 : num.intValue();
                                boolean z14 = (iIntValue2 & 12) == 0;
                                i.a[] aVarArrA = e6.i.a(captureResultA);
                                int i11 = ((aVarArrA != null || aVarArrA.length <= 0) ? 0 : aVarArrA[0].b) >> 8;
                                boolean z15 = (i11 != 5 || i11 == 6) && !z10;
                                boolean z16 = L.f6802a;
                                e6.f fVarB = !C0998h.K1(capabilities) ? null : e6.f.b((byte[]) K.j(captureResultA, I.f20812k2, 47806));
                                boolean z17 = fVarB != null && fVarB.a() && com.android.camera.data.data.h.l0();
                                Log.d(CaptureModule.TAG, String.format(Locale.ENGLISH, "isMotionActive: motionCapture %x, frameResult %x, nonSemantic %x, supportDownCaptureBand: %b, depthExpandDetected: %b", Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Integer.valueOf(i11), Boolean.valueOf(z10), Boolean.valueOf(z17)), new Object[0]);
                                if (z11 && !z14 && !z15 && !z17 && !CaptureModule.this.sdsrCaptureRequired()) {
                                    if (!c3593b.e.h() ? true : !((BaseModule) CaptureModule.this).mCameraManager.N().f6521a.f6678f3) {
                                        z7 = true;
                                    }
                                }
                            } else {
                                if (capabilities.f7335m2 == null) {
                                    J<CameraCharacteristics.Key<Integer>> j11 = C2215h.f21080o0;
                                    if (capabilities.B0(j11.b())) {
                                        Integer num3 = (Integer) K.g(capabilities.d, j11, K.f20871a);
                                        Log.d("CameraCapabilities", W.e("getSupportDownCaptureBand support is ", num3), new Object[0]);
                                        capabilities.f7335m2 = Integer.valueOf(num3 != null ? num3.intValue() : 0);
                                    } else {
                                        Log.d("CameraCapabilities", "getSupportDownCaptureBand not defined", new Object[0]);
                                        capabilities.f7335m2 = 0;
                                    }
                                }
                                if (capabilities.f7335m2.intValue() == 1) {
                                    z10 = true;
                                }
                                List<String> list2 = M.f6804a;
                                Integer num22 = (Integer) K.j(captureResultA, I.f20729K1, 47806);
                                if (num22 != null) {
                                }
                                if (iIntValue == 2) {
                                    if (captureResultA == null) {
                                        if ((iIntValue2 & 12) == 0) {
                                        }
                                        i.a[] aVarArrA2 = e6.i.a(captureResultA);
                                        if (aVarArrA2 != null) {
                                            int i112 = ((aVarArrA2 != null || aVarArrA2.length <= 0) ? 0 : aVarArrA2[0].b) >> 8;
                                            if (i112 != 5) {
                                                boolean z162 = L.f6802a;
                                                if (!C0998h.K1(capabilities)) {
                                                }
                                                if (fVarB != null) {
                                                    Log.d(CaptureModule.TAG, String.format(Locale.ENGLISH, "isMotionActive: motionCapture %x, frameResult %x, nonSemantic %x, supportDownCaptureBand: %b, depthExpandDetected: %b", Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Integer.valueOf(i112), Boolean.valueOf(z10), Boolean.valueOf(z17)), new Object[0]);
                                                    if (z11) {
                                                        z7 = false;
                                                    }
                                                }
                                            } else {
                                                boolean z1622 = L.f6802a;
                                                if (!C0998h.K1(capabilities)) {
                                                }
                                                if (fVarB != null) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (z7) {
                        ((Camera2Module) CaptureModule.this).mIsCaptureDownScene = true;
                        Log.i(CaptureModule.TAG, "onShutterButtonFocus: " + i10, new Object[0]);
                        CaptureModule.this.getImageModuleState().f28960z = System.currentTimeMillis();
                        CaptureModule captureModule3 = CaptureModule.this;
                        captureModule3.mCaptureButtonStatus = new C3497a(captureModule3.getImageModuleState().f28960z);
                        if (onShutterButtonClick(140)) {
                            Log.i(CaptureModule.TAG, "onShutterButtonFocus capture", new Object[0]);
                            return;
                        }
                        Log.i(CaptureModule.TAG, "onShutterButtonFocus not capture: reset", new Object[0]);
                        j10 = 0;
                        CaptureModule.this.getImageModuleState().f28960z = 0L;
                        CaptureModule.this.mCaptureButtonStatus = null;
                    } else {
                        j10 = 0;
                    }
                    Log.i(CaptureModule.TAG, "onShutterButtonFocus not capture", new Object[0]);
                    if (CaptureModule.this.getImageModuleState().f28960z > j10) {
                        Log.e(CaptureModule.TAG, "not receive up or cancel yet, twice down", new Object[0]);
                        CaptureModule captureModule4 = CaptureModule.this;
                        captureModule4.mCaptureButtonStatus.d(captureModule4.getImageModuleState().f28960z);
                        if (CaptureModule.this.mCaptureButtonStatus.b() == 1) {
                            CaptureModule.this.getImageModuleState().f28960z = 0L;
                            CaptureModule captureModule5 = CaptureModule.this;
                            captureModule5.mCaptureButtonStatus = null;
                            ((BaseModule) captureModule5).mCameraManager.r().x0(null);
                        }
                    }
                }
            }
        }

        @Override // v3.C3461e, V3.InterfaceC1088p
        public final boolean onShutterButtonLongClick() {
            if (!n() && (((BaseModule) CaptureModule.this).mCameraManager.k() == 0 || !CaptureModule.this.shouldCheckSatFallbackState())) {
                LogU.i(CaptureModule.TAG, "onShutterButtonLongClick");
                boolean zB = ((s4.e) Z.a.g().v(s4.e.class)).b();
                if (com.android.camera.module.L.c() && ((!com.android.camera.data.data.j.T() || C0998h.v3(((BaseModule) CaptureModule.this).mCameraManager.getCapabilities())) && !Z.a.g().f20609l && !((C3305a) CaptureModule.this.getAppStateMgr()).f28151i && !CaptureModule.this.mLiveMedia.f28968f && ((BaseModule) CaptureModule.this).mHandler != null && !((BaseModule) CaptureModule.this).mHandler.hasMessages(2) && !com.android.camera.data.data.v.e0() && !((C2300b) Z.a.i().v(C2300b.class)).g() && !zB && !((BaseModule) CaptureModule.this).mCallback.isActivityPaused() && !C3290b.Z())) {
                    InterfaceC1108z0 interfaceC1108z0A = InterfaceC1108z0.a();
                    if (interfaceC1108z0A == null || !interfaceC1108z0A.S2()) {
                        CaptureModule captureModule = CaptureModule.this;
                        captureModule.mInStartingFocusRecording = false;
                        O0 o0A = O0.a();
                        if (o0A != null) {
                            ((Z0) g.a.f8386a.c(Z0.class)).E0(false);
                            o0A.le(captureModule);
                            if (captureModule.checkCallingState()) {
                                ((BaseModule) captureModule).mCallback.U7();
                                if (!l4.C.q()) {
                                    Z.a.i().f21958y = true;
                                    ((BaseModule) CaptureModule.this).mModuleStateMgr.q(10);
                                    CaptureModule.this.enableCameraControls(false);
                                    C1439d.f().r();
                                    CaptureModule.this.mLiveMedia.c(false);
                                    CaptureModule.this.mLiveMedia.f28969g = System.currentTimeMillis();
                                    if (((BaseModule) CaptureModule.this).mCameraManager.I0().H0()) {
                                        CaptureModule captureModule2 = CaptureModule.this;
                                        captureModule2.mIsShutterLongClickRecording = true;
                                        captureModule2.updatePreferenceInWorkThread(61);
                                        ((BaseModule) CaptureModule.this).mHandler.sendEmptyMessage(2);
                                    } else {
                                        Log.v(CaptureModule.TAG, "wait for autoFocus");
                                        CaptureModule.this.mInStartingFocusRecording = true;
                                    }
                                    return true;
                                }
                                o0A.Ye();
                            } else {
                                o0A.Ye();
                            }
                        }
                    } else {
                        Log.d(CaptureModule.TAG, "skip record caz mode changing.", new Object[0]);
                    }
                    return true;
                }
                if (!((C3305a) CaptureModule.this.getAppStateMgr()).f28151i) {
                    this.e = true;
                    InterfaceC1087o0.impl().get().w9(false);
                    ((BaseModule) CaptureModule.this).mCameraManager.q0();
                    ((BaseModule) CaptureModule.this).mCameraManager.I0().S0();
                }
                ((BaseModule) CaptureModule.this).mCallback.U7();
            }
            return false;
        }

        @Override // v3.C3461e, V3.InterfaceC1088p
        public final void onShutterButtonLongClickCancel(boolean z4) {
            m();
            Optional<a1> optionalImpl = a1.impl();
            if (!optionalImpl.isPresent()) {
                Log.e(CaptureModule.TAG, "TimeBurstProtocol is null.", new Object[0]);
                return;
            }
            if (optionalImpl.get().isShooting()) {
                Log.w(CaptureModule.TAG, "ignore longClickCancel isInTimerBurstShotting", new Object[0]);
                return;
            }
            CaptureModule captureModule = CaptureModule.this;
            captureModule.mIsShutterLongClickRecording = false;
            captureModule.updatePreferenceInWorkThread(61);
            if (((BaseModule) CaptureModule.this).mHandler == null || !((BaseModule) CaptureModule.this).mHandler.hasMessages(2)) {
                CaptureModule captureModule2 = CaptureModule.this;
                if (!captureModule2.mInStartingFocusRecording) {
                    if (captureModule2.mLiveMedia.f28968f) {
                        C1439d.f().r();
                        CaptureModule.this.mLiveMedia.e();
                        return;
                    }
                    CaptureModule.this.mLiveMedia.a();
                    CaptureModule.this.mMultiCap.c();
                    if (((BaseModule) CaptureModule.this).mCameraManager.r() != null) {
                        ((BaseModule) CaptureModule.this).mCameraManager.N().f6521a.f6648Y1 = true;
                    }
                    if (!this.e) {
                        if (((C3305a) CaptureModule.this.getAppStateMgr()).f28151i && z4) {
                            onShutterButtonClick(10);
                            return;
                        }
                        return;
                    }
                    if (z4) {
                        onShutterButtonClick(10);
                        return;
                    } else {
                        this.e = false;
                        ((BaseModule) CaptureModule.this).mCameraManager.I0().P0();
                        return;
                    }
                }
            }
            CaptureModule captureModule3 = CaptureModule.this;
            captureModule3.mInStartingFocusRecording = false;
            ((BaseModule) captureModule3).mCameraManager.I0().x0();
            if (((BaseModule) CaptureModule.this).mHandler != null) {
                ((BaseModule) CaptureModule.this).mHandler.removeMessages(2);
            }
            O0.impl().ifPresent(new P0(29));
            Log.v(CaptureModule.TAG, "onShutterButtonLongClickCancel, remove start recording task");
            CaptureModule.this.enableCameraControls(true);
            if (((BaseModule) CaptureModule.this).mCameraManager.x0()) {
                boolean z7 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.e.z3()) {
                    return;
                }
            }
            CaptureModule.this.getZoomManager().x2(false);
        }

        @Override // V3.InterfaceC1088p
        public final boolean onShutterDragging() {
            if (((BaseModule) CaptureModule.this).mCameraManager.k() != 0 && CaptureModule.this.shouldCheckSatFallbackState()) {
                Log.d(CaptureModule.TAG, "onShutterDragging: sat fallback", new Object[0]);
                return false;
            }
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.r() && CaptureModule.this.mMultiCap.f29061h) {
                Log.d(CaptureModule.TAG, "onShutterDragging: wait last multi capture picture all received!", new Object[0]);
                return false;
            }
            this.d = false;
            ((BaseModule) CaptureModule.this).mCameraManager.X0(false);
            if (CaptureModule.this.getImageModuleState().f28960z > 0) {
                Log.d(CaptureModule.TAG, "onShutterDragging notifyCancel", new Object[0]);
                CaptureModule captureModule = CaptureModule.this;
                captureModule.mCaptureButtonStatus.c(captureModule.getImageModuleState().f28960z);
                if (CaptureModule.this.mCaptureButtonStatus.b() == 1) {
                    Log.d(CaptureModule.TAG, "onShutterDragging: reset button status", new Object[0]);
                    CaptureModule.this.getImageModuleState().f28960z = 0L;
                    CaptureModule captureModule2 = CaptureModule.this;
                    captureModule2.mCaptureButtonStatus = null;
                    ((BaseModule) captureModule2).mCameraManager.r().x0(null);
                    this.d = true;
                } else {
                    Log.d(CaptureModule.TAG, "onShutterDragging: button status focusing", new Object[0]);
                }
                if (CaptureModule.this.isIgnoreTouchEvent()) {
                    CaptureModule.this.enableCameraControls(true);
                }
            } else {
                Log.d(CaptureModule.TAG, "onShutterDragging: not down capture", new Object[0]);
                if (CaptureModule.this.isDoingAction()) {
                    Log.d(CaptureModule.TAG, "onShutterDragging: doing action", new Object[0]);
                    return false;
                }
            }
            LogU.i(CaptureModule.TAG, "onShutterDragging");
            CaptureModule.this.mMultiCap.f29058c = true;
            Z.a.i().f21958y = true;
            O0 o0A = O0.a();
            if (o0A != null) {
                o0A.le(CaptureModule.this);
            }
            L3.l.g().m("algo_prepare_capture");
            ((BaseModule) CaptureModule.this).mCameraManager.I0().j0();
            return true;
        }

        @Override // V3.InterfaceC1088p
        public final void updateSnapCondition(int i10) {
            CaptureModule captureModule = CaptureModule.this;
            if (i10 == 2) {
                boolean z4 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                if (c3593b.K() && (2 & c3593b.e.s2()) <= 0) {
                    captureModule.mSnapCondition = 3;
                    return;
                }
            }
            captureModule.mSnapCondition = i10;
        }
    }

    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<com.android.camera.module.K> f13042a;

        public b(com.android.camera.module.K k10) {
            this.f13042a = new WeakReference<>(k10);
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.android.camera.module.K k10 = this.f13042a.get();
            if (k10 != null) {
                k10.zh().l(true);
            }
        }
    }

    public class c extends C3452D {
        public c(CaptureModule captureModule) {
            super(captureModule);
        }

        @Override // v3.C3452D, fb.c
        public final boolean d() {
            if (com.android.camera.data.data.h.A0(CaptureModule.this.getModuleIndex())) {
                return false;
            }
            if (C3593b.C0436b.f29857a.w0() || C3593b.x0() || !com.android.camera.data.data.j.L()) {
                return e();
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkRunningConditionDisableBurst() {
        return com.android.camera.data.data.v.e0() || this.mCameraManager.K0();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int getRawCallbackTypeForBackCamera() {
        if (!com.android.camera.data.data.h.A0(this.mModuleIndex)) {
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.C4() && c3593b.e.L6()) {
                int iG = C3593b.g();
                if (8 == iG) {
                    Log.d(TAG, "getRawCallbackTypeForBackCamera:RAW_CALLBACK_RAW_ALGO_HIDL_SE", new Object[0]);
                    iG = 32;
                }
                if (64 == iG) {
                    Log.d(TAG, "getRawCallbackTypeForBackCamera:QCOM_RAW_CALLBACK_SUPERNIGHT", new Object[0]);
                    iG = 64;
                }
                if (16 != iG || C0998h.c1(this.mCameraManager.getCapabilities())) {
                    return iG;
                }
                Log.d(TAG, "mivi raw super night is not enabled in capture mode", new Object[0]);
            } else {
                if (isMultipleRawHdrSupported()) {
                    return 16;
                }
                if (C3593b.C0436b.f29857a.M()) {
                    return 48;
                }
            }
        }
        return 0;
    }

    private int getRawCallbackTypeForFrontCamera() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.H();
        if (!C0998h.Z0(this.mCameraManager.getCapabilities())) {
            return 0;
        }
        int iG = C3593b.g();
        if (8 == iG) {
            Log.d(TAG, "getRawCallbackTypeForFrontCamera ：RAW_CALLBACK_RAW_ALGO_HIDL_SE", new Object[0]);
            return 32;
        }
        if (!c3593b.U()) {
            return iG;
        }
        Log.d(TAG, "getRawCallbackTypeForFrontCamera:QCOM_RAW_CALLBACK_SUPERNIGHT", new Object[0]);
        return 64;
    }

    private int getSuperMoonStatus(boolean z4) {
        j0 j0Var = (j0) Z.a.i().v(j0.class);
        boolean z7 = j0Var != null && j0Var.f21890a;
        if (!com.android.camera.data.data.o.e0() || this.mIsShutterLongClickRecording) {
            return 0;
        }
        if (com.android.camera.data.data.h.M0()) {
            return (!z4 && z7) ? 7 : 3;
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$isZoomSegmentEnabled$3(Y y10) {
        return Boolean.valueOf(y10.isSwitchOn(this.mModuleIndex));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$prepareAIWatermark$4(long j10, H.m mVar) {
        mVar.a(j10, mVar.f3230i, true);
        Rect rect = mVar.f3232k;
        mVar.f3236o.put(Long.valueOf(j10), rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setFrameAvailable$2() {
        V3.B.impl().ifPresent(new C0622s1(29));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sdsrCaptureRequired() {
        b0.W w5;
        if (!this.mSdsrCaptureSupported || (w5 = (b0.W) Z.a.a().v(b0.W.class)) == null || w5.e) {
            return false;
        }
        return this.mSdsrSceneDetected || (w5.h(this.mModuleIndex) && this.mZoomManager.l0() >= ((float) w5.f11242f));
    }

    @JacocoIgnore(ignore = false, key = "isSupportSmartCompositon", type = 2)
    private void updateSmartComposition() {
        if (C0998h.M2(getCameraCapabilities())) {
            if (com.android.camera.data.data.v.s(getModuleIndex())) {
                getCameraManager().N().p(16);
            } else {
                getCameraManager().N().o(286331137);
            }
        }
    }

    private void updateSuperMoon() {
        if (Z.a.f().I() && C0998h.O2(getCameraCapabilities())) {
            G gN = this.mCameraManager.N();
            int superMoonStatus = getSuperMoonStatus(true);
            H h10 = gN.f6521a;
            if (h10.f6594K1 != superMoonStatus) {
                h10.f6594K1 = superMoonStatus;
                gN.c().ifPresent(new C1004k(gN, 3));
            }
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void appendModuleExternalASD(B3.b bVar) {
        super.appendModuleExternalASD(bVar);
        Ka.r rVar = this.mLiveShot;
        Q q10 = new Q();
        Log.d("CircularLivePhotoResultMultipleASD", "LivePhotoResultMultipleASD（）", new Object[0]);
        q10.f1396p = new WeakReference<>(rVar);
        bVar.a(q10);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.G0() && com.android.camera.data.data.o.S()) {
            bVar.a(new Z());
        }
        if (c3593b.e.W0() != 0) {
            bVar.a(new U());
        }
        C3.A a10 = new C3.A();
        a10.f1316m = true;
        bVar.a(a10);
        if (C0998h.O2(this.mCameraManager.getCapabilities()) && com.android.camera.data.data.o.e0()) {
            bVar.a(new q0());
        }
        k0 k0Var = new k0();
        k0Var.f1512k = false;
        k0Var.f1514m = false;
        k0Var.f1516o = false;
        bVar.a(k0Var);
        if (C0998h.N3(this.mCameraManager.getCapabilities())) {
            bVar.a(new C0778f());
        }
        if (C0998h.M2(this.mCameraManager.getCapabilities())) {
            y2.e eVar = this.mSmartCompositionManager;
            m0 m0Var = new m0();
            m0Var.f1537h = Wb.f.c("debug_composition_enable", false);
            m0Var.f1539j = new ArrayList();
            m0Var.f1540k = new ArrayList();
            m0Var.f1538i = new WeakReference<>(eVar);
            bVar.a(m0Var);
        }
    }

    @Override // com.android.camera.module.Camera2Module
    public void appendPreviewDecoder(ba.d dVar, ba.f fVar, C1114d c1114d) {
        super.appendPreviewDecoder(dVar, fVar, c1114d);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.getClass();
        if (((Boolean) Z.a.f().t(C3767a.class).map(new C0630u(15)).orElse(Boolean.FALSE)).booleanValue()) {
            dVar.c(ya.g.class, fVar);
            c1114d.a(2);
        }
        if (c3593b.G0() && com.android.camera.data.data.o.S()) {
            dVar.c(C3324d.class, fVar);
            c1114d.a(64);
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void beforeGotoGallery() {
        super.beforeGotoGallery();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.G0() && com.android.camera.data.data.o.S()) {
            a.c.d.a();
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public boolean canMoveWhenProcessing() {
        return true;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public boolean canStartCount() {
        if (this.mLiveMedia.f28968f) {
            return false;
        }
        return super.canStartCount();
    }

    @Override // com.android.camera.module.BaseModule
    public void checkMultiCaptureAllReceived() {
        C3477u c3477u = this.mMultiCap;
        if (c3477u.f29060g) {
            return;
        }
        Log.v("MultiCaptureManager", "updateNeedWaitAllReceived needWait: true");
        c3477u.f29061h = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0098  */
    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean consumePreference(int i10) {
        int i11;
        H h10;
        int i12 = 0;
        if (i10 == 49) {
            Ka.r rVar = this.mLiveShot;
            rVar.getClass();
            if (s2.p()) {
                boolean zL = com.android.camera.data.data.j.L();
                Log.d("LiveShotManager", O.b("updateLiveShot = ", zL), new Object[0]);
                Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new Ka.p(rVar, zL));
                Bg.l.u(CameraSchedulers.sSDKScheduler, new Ka.m(rVar, zL, i12));
            }
            this.mCameraManager.N().c().ifPresent(new A3.W(com.android.camera.data.data.j.L(), 3));
        } else if (i10 == 61) {
            updateSuperMoon();
        } else if (i10 == 142) {
            b0.W w5 = (b0.W) Z.a.a().v(b0.W.class);
            if (w5 != null && Z.a.f().I()) {
                G gN = this.mCameraManager.N();
                int i13 = this.mModuleIndex;
                if (w5.f11240a) {
                    String componentValue = w5.getComponentValue(i13);
                    componentValue.getClass();
                    if (componentValue.equals("on")) {
                        if (!w5.f11243g) {
                            i11 = 2;
                        }
                        gN.getClass();
                        Log.d("CameraConfigManager", "setSdsrMode: " + i11, new Object[0]);
                        h10 = gN.f6521a;
                        if (h10.f6644X1 != i11) {
                        }
                        gN.c().ifPresent(new C1004k(gN, 5));
                    } else {
                        if (!componentValue.equals(TtmlNode.TEXT_EMPHASIS_AUTO)) {
                        }
                        gN.getClass();
                        Log.d("CameraConfigManager", "setSdsrMode: " + i11, new Object[0]);
                        h10 = gN.f6521a;
                        if (h10.f6644X1 != i11) {
                        }
                        gN.c().ifPresent(new C1004k(gN, 5));
                    }
                    i11 = 1;
                    gN.getClass();
                    Log.d("CameraConfigManager", "setSdsrMode: " + i11, new Object[0]);
                    h10 = gN.f6521a;
                    if (h10.f6644X1 != i11) {
                    }
                    gN.c().ifPresent(new C1004k(gN, 5));
                } else {
                    i11 = 0;
                    gN.getClass();
                    Log.d("CameraConfigManager", "setSdsrMode: " + i11, new Object[0]);
                    h10 = gN.f6521a;
                    if (h10.f6644X1 != i11) {
                        h10.f6644X1 = i11;
                    }
                    gN.c().ifPresent(new C1004k(gN, 5));
                }
            }
        } else if (i10 == 144) {
            updateSmartComposition();
        } else if (i10 == 148) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
        } else {
            if (i10 != 151) {
                return super.consumePreference(i10);
            }
            updateLiteGalleryStatus();
        }
        return true;
    }

    public boolean couldTriggerLongExp() {
        if (!this.mNightManager.f29081m && !com.android.camera.data.data.v.S()) {
            return false;
        }
        Log.d(TAG, "could trigger supernight se", new Object[0]);
        return true;
    }

    @Override // com.android.camera.module.Camera2Module
    public C3461e genCameraAction() {
        return new a(this);
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase
    @NonNull
    public String generatePhotoTitle() {
        if (!this.mLiveShot.f4320g) {
            return super.generatePhotoTitle();
        }
        return "MV" + super.generatePhotoTitle();
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean getAiSceneEnabled() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.b3() && String.valueOf(com.android.camera.data.data.h.n()).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            return true;
        }
        return super.getAiSceneEnabled();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public long getCaptureExposureTime() {
        if (((t0) Z.a.i().v(t0.class)) != null) {
            return r2.b();
        }
        return 0L;
    }

    @Override // com.android.camera.module.BaseModule
    @NonNull
    public a.j getColorSpaceDescriptionInner() {
        return getTexP3DpyP3ColorSpaceDescription();
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getDismissPureBlurDelayTime() {
        return 0L;
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "isSupportP2done", type = 2)
    public long getFixTimeBackCamera() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if (!com.android.camera.data.data.h.A0(this.mModuleIndex)) {
            return getFixTimeForBackSAT(capabilities);
        }
        if ((capabilities.M() & 64424509440L) != 0) {
            return ((capabilities.M() & 64424509440L) >> 32) * ((long) capabilities.L());
        }
        return 0L;
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "isSupportP2done", type = 2)
    public long getFixTimeFrontCamera() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if (this.mMutexModePicker.a()) {
            if ((capabilities.M() & 61440) != 0) {
                return ((capabilities.M() & 61440) >> 12) * ((long) capabilities.L());
            }
            return 0L;
        }
        if ((capabilities.M() & 4026531840L) != 0) {
            return ((capabilities.M() & 4026531840L) >> 28) * ((long) capabilities.L());
        }
        return 0L;
    }

    @Override // com.android.camera.module.Camera2Module
    public int getJpegRotation() {
        int jpegRotation = super.getJpegRotation();
        if (!this.mCameraManager.N().f6521a.f6549A1) {
            return jpegRotation;
        }
        this.mTimerBurst.Sg(((C3305a) this.mAppStateMgr).f28147c, true);
        return this.mTimerBurst.lg(jpegRotation);
    }

    public Ka.r getLiveShotManager() {
        return this.mLiveShot;
    }

    @Override // com.android.camera.module.Camera2Module
    public Surface getLivephotoEisSurface() {
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.w0() || !C0998h.d2(this.mCameraManager.getCapabilities()) || this.mLiveShot == null || com.android.camera.data.data.j.X()) {
            return super.getLivephotoEisSurface();
        }
        Ka.r rVar = this.mLiveShot;
        WeakReference<com.android.camera.module.J> weakReference = rVar.f4317a;
        boolean z7 = (!C0998h.d2(weakReference.get().getCameraManager().getCapabilities()) || weakReference.get().getCameraManager().x0() || com.android.camera.data.data.h.A0(weakReference.get().getModuleIndex()) || C3593b.x0()) ? false : true;
        rVar.f4339z = z7;
        if (!z7 || rVar.f4323j != null) {
            return null;
        }
        Log.i("LiveShotManager", "genLivephotoSuriface mSupportEis = " + rVar.f4339z, new Object[0]);
        if (!rVar.f4339z) {
            throw new IllegalArgumentException("needReversal = false,can not create liveshotSurface and config camera streams");
        }
        if (rVar.f4323j == null) {
            rVar.f4323j = rVar.n();
        }
        return rVar.f4323j;
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean getMixedQuickShotSupportOfBackCamera() {
        C0996g capabilities;
        return ((!isIn3OrMoreSatMode() && !this.mCameraManager.s() && 36869 != this.mOperatingMode) || this.mMutexModePicker.b() || this.mMutexModePicker.a() || this.mNightManager.f() || this.mCameraManager.N().f6521a.f6734r1 || (capabilities = this.mCameraManager.getCapabilities()) == null || (capabilities.U() & 16777216) == 0) ? false : true;
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean getMixedQuickShotSupportOfFrontCamera() {
        C0996g capabilities;
        return (this.mMutexModePicker.a() || (capabilities = this.mCameraManager.getCapabilities()) == null || (capabilities.U() & faceunity.FUAITYPE_HUMAN_PROCESSOR_3D_DANCE) == 0) ? false : true;
    }

    @Override // com.android.camera.module.Camera2Module
    public int getRawCallbackType() {
        if (((C3305a) getAppStateMgr()).f28151i) {
            return 0;
        }
        return !this.mCameraManager.x0() ? getRawCallbackTypeForBackCamera() : getRawCallbackTypeForFrontCamera();
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public int getSnapCondition() {
        return this.mSnapCondition;
    }

    @Override // com.android.camera.module.Camera2Module, fb.InterfaceC2586a
    public C3452D getSuperNightCbImpl() {
        if (this.mSuperNightCbImageImpl == null) {
            this.mSuperNightCbImageImpl = new c(this);
        }
        return this.mSuperNightCbImageImpl;
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "isSupportEnableHighQualityQuickShotByTag", type = 2)
    public boolean getTagSupportModeBackCamera() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if (com.android.camera.data.data.h.A0(this.mModuleIndex)) {
            return (capabilities == null || (capabilities.U() & 8192) == 0) ? false : true;
        }
        if (!isIn3OrMoreSatMode() && !this.mCameraManager.s() && 36869 != this.mOperatingMode) {
            return false;
        }
        if (this.mMutexModePicker.b()) {
            return (capabilities == null || (capabilities.U() & 4) == 0) ? false : true;
        }
        if (!this.mMutexModePicker.a()) {
            return (this.mCameraManager.r() == null || !this.mCameraManager.N().f6521a.f6734r1) ? (capabilities == null || (capabilities.U() & 1) == 0) ? false : true : (capabilities == null || (capabilities.U() & 8) == 0) ? false : true;
        }
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR != null && abstractC0984aR.s() != null) {
            R5.a aVar = abstractC0984aR.s().f6593K0;
            if (abstractC0984aR.s().f6593K0.b()) {
                return (capabilities == null || (capabilities.U() & 16) == 0) ? false : true;
            }
        }
        return (capabilities == null || (capabilities.U() & 2) == 0) ? false : true;
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoForceIgnore
    public boolean getTagSupportModeFrontCamera() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        return this.mMutexModePicker.a() ? (capabilities == null || (capabilities.U() & 2048) == 0) ? false : true : (capabilities == null || (capabilities.U() & 1024) == 0) ? false : true;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new C0954c(this);
        }
        return this.mZoomManager;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public boolean handleMessage(int i10, @NonNull Message message) {
        if (i10 != 2) {
            return super.handleMessage(i10, message);
        }
        this.mLiveMedia.d();
        return true;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoIgnore(ignore = false, key = "isSupportOCR", type = 0)
    public void handlePreviewTouchEvent(boolean z4, Point point) {
        super.handlePreviewTouchEvent(z4, point);
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.G0() && com.android.camera.data.data.o.S()) {
            C3189a.f27673g.c(point);
        }
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "isSatPipSupported", type = 2)
    public void initZoomMapControllerIfNeeded() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.a1() || this.mZoomMapController != null || this.mCameraManager.x0() || C3290b.Y() || ((C3305a) getAppStateMgr()).f28151i || !C0998h.k1(capabilities) || com.android.camera.data.data.h.A0(this.mModuleIndex) || this.mCameraManager.r().f6950a != F3.f.T().F()) {
            return;
        }
        this.mZoomMapController = new O5.k(this.mCallback, com.android.camera.data.data.v.x(this.mModuleIndex), capabilities.h0(), capabilities);
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isCameraSwitchingDuringZoomingAllowed() {
        if (C3294f.t() && this.mCameraManager.r() != null) {
            return this.mCameraManager.r().f6950a != F3.f.T().F();
        }
        if (!com.android.camera.data.data.j.X() || this.mCameraManager.x0()) {
            return super.isCameraSwitchingDuringZoomingAllowed();
        }
        return true;
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean isCaptureWillCostHugeMemory() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.l1() || c3593b.e.j0() == C2801f.b) {
            F f10 = (F) Z.a.a().v(F.class);
            boolean z7 = (!this.mHdrManager.e || f10.isEmpty() || "off".equals(f10.getComponentValue(this.mModuleIndex))) ? false : true;
            boolean zBooleanValue = ((Boolean) Optional.ofNullable(getModuleState()).map(new A3.U(7)).map(new C0714o0(15)).orElse(Boolean.FALSE)).booleanValue();
            if (!this.mCameraManager.x0() && z7 && this.mAiSceneMgr.f28944c && zBooleanValue) {
                Log.d(TAG, "isCaptureWillCostHugeMemory: true >>> hdr_ai_beauty_watermark_0 ", new Object[0]);
                return true;
            }
        }
        return isHugeMemCaptureScene();
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean isCupCaptureEnabled() {
        if (!this.mCameraManager.x0()) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.H();
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0, com.android.camera.module.J
    public boolean isDoingAction() {
        Handler handler = this.mHandler;
        return (handler != null && handler.hasMessages(2)) || this.mLiveMedia.f28968f || super.isDoingAction();
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isDolbyVisionPreview() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoIgnore(ignore = false, key = "allowCapturingHeicImage", type = 0)
    public boolean isHeicPreferred() {
        return !((C3305a) getAppStateMgr()).f28151i && (this.mParalManager.e || C3593b.P()) && com.android.camera.data.data.h.w0() && C3593b.C0436b.f29857a.e.b() && C0998h.T0(this.mCameraManager.getCapabilities());
    }

    public boolean isLongPressedRecording() {
        return this.mLiveMedia.f28968f;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public boolean isMultiSnapStarted() {
        Boolean bool = this.mMultiCap.e;
        return bool != null && bool.booleanValue();
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public boolean isMultipleRawHdrSupported() {
        int iC0;
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if (capabilities != null) {
            iC0 = C0998h.c0(capabilities);
            Log.d(TAG, C0644w3.i("isMultipleRawHdrSupported: hdrType = ", iC0), new Object[0]);
        } else {
            iC0 = 0;
        }
        return 4 == iC0;
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean isNeedBottomTip() {
        if (this.mLiveMedia.f28968f || this.mLiveMedia.f28971i || this.mIsShutterLongClickRecording || this.mTimerBurst.isShooting() || this.mTimerBurst.Ca()) {
            return false;
        }
        return super.isNeedBottomTip();
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean isNeedDelaySound() {
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.G6() || this.mMultiCap.d) {
            return false;
        }
        t0 t0Var = (t0) Z.a.i().v(t0.class);
        StringBuilder sb2 = new StringBuilder("isNeedDelaySound: nightData=");
        sb2.append(t0Var == null ? "null" : t0Var.f21962c);
        Log.d(TAG, sb2.toString(), new Object[0]);
        return (t0Var == null || t0Var.f21962c == null || t0Var.g()) ? false : true;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public boolean isNeedMute() {
        return com.android.camera.data.data.j.L() || Z.a.i().f21938H;
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "supportNearRangeMode", type = 2)
    public boolean isNeedNearRangeTip() {
        if (this.mLiveMedia.f28968f || this.mLiveMedia.f28971i || this.mIsShutterLongClickRecording) {
            return false;
        }
        C3477u c3477u = this.mMultiCap;
        if (!c3477u.f29058c && !c3477u.d) {
            return super.isNeedNearRangeTip();
        }
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public boolean isPendingMultiCapture() {
        return this.mMultiCap.f29058c;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPrepareRecording() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isPurePreview() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoForceIgnore
    public boolean isQuickShotSupport() {
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if ((abstractC0984aR != null && abstractC0984aR.s().f6734r1) || this.mMutexModePicker.a() || this.mNightManager.f()) {
            return false;
        }
        if (com.android.camera.data.data.h.A0(this.mModuleIndex)) {
            return androidx.concurrent.futures.a.j(C3593b.C0436b.f29857a.y1(), Locale.ENGLISH, ":", "MACRO");
        }
        if (this.mCameraManager.x0()) {
            return androidx.concurrent.futures.a.j(C3593b.C0436b.f29857a.y1(), Locale.ENGLISH, ":", "FRONT");
        }
        if (getZoomManager().l0() >= 2.0d) {
            return false;
        }
        if (getZoomManager().l0() < 2.0d && getZoomManager().l0() > 1.0d) {
            return androidx.concurrent.futures.a.j(C3593b.C0436b.f29857a.y1(), Locale.ENGLISH, ":", "TELE");
        }
        if (getZoomManager().l0() < 1.0d) {
            return androidx.concurrent.futures.a.j(C3593b.C0436b.f29857a.y1(), Locale.ENGLISH, ":", "ULTRA_WIDE");
        }
        C3593b c3593b = C3593b.C0436b.f29857a;
        return androidx.concurrent.futures.a.j(c3593b.y1(), Locale.ENGLISH, ":", "WIDE") || c3593b.e.f2();
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, V3.R0, com.android.camera.module.J, fb.InterfaceC2586a
    public boolean isRecording() {
        return this.mLiveMedia.f28968f || super.isRecording();
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isRecordingPaused() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean isSatMultipleRawUseCase(@Nullable a1.a aVar) {
        int i10;
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        boolean z4 = aVar != null ? aVar.f6999F : abstractC0984aR != null && (!((i10 = abstractC0984aR.s().U2) == 0 || i10 == 10) || (abstractC0984aR.s().f6734r1 && !abstractC0984aR.W()));
        int rawCallbackType = getRawCallbackType();
        Log.d(TAG, "isSatMultipleRawUseCase: isSuperNightOn = " + z4 + ", rawCallback=" + rawCallbackType, new Object[0]);
        if (!z4 && !this.mNightManager.f()) {
            return false;
        }
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        return c3593b.L() ? 32 == rawCallbackType : c3593b.M() ? 48 == rawCallbackType : c3593b.U() ? 64 == rawCallbackType : 16 == rawCallbackType;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean isSupportSunriseSunset() {
        return true;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.ui.InterfaceC1588t
    public boolean isSupportTapShoot() {
        return !this.mLiveMedia.f28968f && super.isSupportTapShoot();
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isZoomEnabled() {
        if (this.mLiveMedia.f28968f || isInCountDown()) {
            return false;
        }
        if (this.mTimerBurst.isShooting()) {
            Log.w(TAG, "ignore zoom isInTimerBurstShotting", new Object[0]);
            return false;
        }
        if (getImageCameraMgr().g0()) {
            return super.isZoomEnabled();
        }
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public boolean isZoomSegmentEnabled() {
        if (((Boolean) Z.a.i().t(Y.class).map(new M0(this, 3)).orElse(Boolean.FALSE)).booleanValue()) {
            return false;
        }
        return super.isZoomSegmentEnabled();
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public boolean isZslPreferred() {
        return true;
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "!isSupportEnableHighQualityQuickShotByTag", type = 2)
    public boolean judgeHighQualityQuickShotSupportByFeature() {
        if (com.android.camera.data.data.h.A0(this.mModuleIndex)) {
            return androidx.concurrent.futures.a.j(C3593b.C0436b.f29857a.s1(), Locale.ENGLISH, ":", "MACRO");
        }
        if (this.mCameraManager.x0()) {
            return androidx.concurrent.futures.a.j(C3593b.C0436b.f29857a.s1(), Locale.ENGLISH, ":", "FRONT");
        }
        if (getZoomManager().l0() >= 2.0d) {
            return false;
        }
        return (((double) getZoomManager().l0()) >= 2.0d || ((double) getZoomManager().l0()) <= 1.0d) ? ((double) getZoomManager().l0()) < 1.0d ? androidx.concurrent.futures.a.j(C3593b.C0436b.f29857a.s1(), Locale.ENGLISH, ":", "ULTRA_WIDE") : androidx.concurrent.futures.a.j(C3593b.C0436b.f29857a.s1(), Locale.ENGLISH, ":", "WIDE") : androidx.concurrent.futures.a.j(C3593b.C0436b.f29857a.s1(), Locale.ENGLISH, ":", "TELE");
    }

    @Override // com.xiaomi.camera.module.PhotoBase
    public boolean needASD() {
        return true;
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "isMfAutoMfnrSupported", type = 0)
    public boolean needMixQuickShot() {
        return this.mCameraAction.s();
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "isFastShutterCallbackSupported", type = 0)
    public boolean needQuickShot() {
        if (getNeedBlockQuickShot() || ((C3305a) getAppStateMgr()).f28151i || !Jg.i.s()) {
            return false;
        }
        boolean z4 = (!enablePreviewAsThumbnail() || getZoomManager().l0() != 1.0f || this.mCameraManager.x0() || com.android.camera.data.data.h.c1(this.mModuleIndex) || com.android.camera.data.data.h.A0(this.mModuleIndex) || this.mCameraManager.r().W() || com.android.camera.data.data.j.L() || (getModuleState().G() != null && getModuleState().G().e())) ? false : true;
        Log.d(TAG, O.b("needQuickShot bRet:", z4), new Object[0]);
        return z4;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public void onActionStop() throws Throwable {
        Handler handler;
        boolean z4 = false;
        if (this.mInStartingFocusRecording || ((handler = this.mHandler) != null && handler.hasMessages(2))) {
            this.mInStartingFocusRecording = false;
            Handler handler2 = this.mHandler;
            if (handler2 != null) {
                handler2.removeMessages(2);
            }
            O0 o0A = O0.a();
            if (o0A != null) {
                o0A.onFinish();
            }
        }
        if (this.mLiveMedia.f28971i) {
            this.mLiveMedia.a();
            z4 = true;
        }
        boolean zB = ((s4.e) Z.a.g().v(s4.e.class)).b();
        boolean z7 = z4 | zB;
        if (zB) {
            this.mTimerBurst.Qb();
        }
        if (isRecording()) {
            this.mLiveMedia.e();
        }
        if (this.mMultiCap.d) {
            onBurstPictureTakenFinished(true, 0L);
        }
        if (z7) {
            doLaterReleaseIfNeed();
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        createFaceBeautyAnimatorManager();
        C0996g capabilities = this.mCameraManager.getCapabilities();
        this.mSdsrCaptureSupported = C0998h.I2(capabilities) && com.android.camera.data.data.o.Z() && Z.a.f().O() && C0998h.P0(capabilities);
        this.socketController.a();
        this.socketController.d();
        y2.e eVar = this.mSmartCompositionManager;
        eVar.d = getModuleIndex();
        eVar.rh(false);
        if (eVar.f30230g == 1111111) {
            return;
        }
        eVar.f30230g = 1111111;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(com.android.camera.module.K k10, int i10, int i11, Intent intent) {
    }

    /* JADX DEBUG: Type inference failed for r0v60. Raw type applied. Possible types: B */
    /* JADX DEBUG: Type inference failed for r3v11. Raw type applied. Possible types: A */
    /* JADX DEBUG: Type inference failed for r4v34. Raw type applied. Possible types: A */
    /* JADX DEBUG: Type inference failed for r4v37. Raw type applied. Possible types: B */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x06cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0149  */
    /* JADX WARN: Type inference failed for: r0v103, types: [Ka.b] */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v14 */
    /* JADX WARN: Type inference failed for: r20v15 */
    /* JADX WARN: Type inference failed for: r20v16 */
    /* JADX WARN: Type inference failed for: r20v18 */
    /* JADX WARN: Type inference failed for: r20v19 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r2v4, types: [Ka.o] */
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
    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public P9.o onCaptureStart(P9.o oVar, N n5) throws Throwable {
        InterfaceC3314j cameraManager;
        AbstractC0984a abstractC0984aR;
        P9.o oVar2;
        boolean z4;
        InterfaceC3314j interfaceC3314j;
        Object obj;
        boolean z7;
        boolean z10;
        boolean z11;
        long j10;
        Bitmap bitmapCreateBitmap;
        ?? r20;
        Bitmap bitmap;
        int i10;
        ArrayList arrayList;
        We.j jVar;
        ArrayList arrayList2;
        Ka.b bVar;
        ?? r202;
        String str;
        We.j jVar2;
        ?? r203;
        int i11;
        ve.e eVar;
        Rect rect;
        C3508a c3508aC;
        int i12;
        Bitmap bitmapR;
        P9.o oVar3 = oVar;
        boolean z12 = false;
        Ka.r rVar = this.mLiveShot;
        int i13 = oVar3.f7760c;
        if (!rVar.f4317a.get().getModuleState().isDeparted() && com.android.camera.data.data.j.L() && C3464h.b(i13)) {
            synchronized (rVar.b) {
                try {
                    if (rVar.f4318c != null && rVar.f4320g) {
                        Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0648x2(rVar, 7));
                    }
                } finally {
                }
            }
        }
        P9.o oVarOnCaptureStart = super.onCaptureStart(oVar, n5);
        Ka.r rVar2 = this.mLiveShot;
        if (rVar2.f4317a.get().getModuleState().isDeparted() || (cameraManager = rVar2.f4317a.get().getCameraManager()) == null || (abstractC0984aR = cameraManager.r()) == null) {
            oVar2 = oVarOnCaptureStart;
        } else {
            boolean z13 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.x0()) {
                abstractC0984aR.k0();
            }
            boolean z14 = com.android.camera.data.data.j.L() && C3464h.b(oVar3.f7760c);
            if (!z14 || rVar2.f4317a.get().getModuleCallback() == null) {
                oVar2 = oVarOnCaptureStart;
                z4 = z14;
            } else {
                WeakReference<com.android.camera.module.J> weakReference = rVar2.f4317a;
                Ka.o oVar4 = weakReference.get().getModuleCallback() == null ? null : new Ka.o(weakReference.get().getModuleCallback().L2(), new B2(rVar2, 3));
                if (oVar4 != null) {
                    P5.a1 a1VarJ = rVar2.f4317a.get().getCameraManager().r().J();
                    boolean z15 = a1VarJ.b().f7010R < 1000 && a1VarJ.b().f6999F;
                    Ka.b bVar2 = rVar2.f4318c;
                    if (bVar2 != null) {
                        bVar2.a(oVar3, oVar3.f7788r.f7861v, com.android.camera.data.data.o.z());
                    }
                    if (rVar2.f4318c == null) {
                        interfaceC3314j = cameraManager;
                        oVar2 = oVarOnCaptureStart;
                        z4 = z14;
                        obj = oVar4;
                        z7 = z15;
                        synchronized (rVar2.b) {
                        }
                    } else if (oVar3.f7788r.f7829a) {
                        C3012E c3012e = C3012E.f26691a;
                        com.xiaomi.cam.watermark.b bVarA = c3012e.a();
                        if (bVarA == null) {
                            Log.i("LiveShotManager", "isSupportLivePhoto currentItem is null", new Object[0]);
                            z10 = false;
                        } else {
                            z10 = !bVarA.l().f28812c.f30044j.contains("livephoto");
                        }
                        if (z10) {
                            La.d dVar = rVar2.f4318c.b;
                            if ((dVar != null ? dVar.l() : false) || rVar2.f4318c.f4278g) {
                                com.xiaomi.cam.watermark.b bVarA2 = c3012e.a();
                                if (bVarA2 == null) {
                                    Log.i("LiveShotManager", "isSupportLivePhoto currentItem is null", new Object[0]);
                                    z11 = false;
                                } else {
                                    z11 = !bVarA2.l().f28812c.f30044j.contains("livephoto");
                                }
                                if (z11) {
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    Size sizeL = rVar2.l();
                                    C3090f c3090fCf = rVar2.f4317a.get().getModuleCallback().Cf();
                                    byte[] bArrK = oVar3.f7796v ? Jg.i.k() : null;
                                    ColorSpace colorSpace = bArrK != null ? ColorSpace.get(ColorSpace.Named.DISPLAY_P3) : ColorSpace.get(ColorSpace.Named.SRGB);
                                    oVar2 = oVarOnCaptureStart;
                                    z4 = z14;
                                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(sizeL.getWidth(), sizeL.getHeight(), Bitmap.Config.ARGB_8888, true, colorSpace);
                                    if (c3090fCf != null) {
                                        if (rVar2.f4316F == null) {
                                            u.a aVar = new u.a();
                                            Ka.u uVar = new Ka.u();
                                            uVar.f4360f = true;
                                            aVar.f4361a = uVar;
                                            rVar2.f4316F = aVar;
                                        }
                                        CountDownLatch countDownLatch = new CountDownLatch(1);
                                        Ka.u uVar2 = rVar2.f4316F.f4361a;
                                        uVar2.f4358a = countDownLatch;
                                        c3090fCf.e = uVar2;
                                        De.c cVar = De.c.e;
                                        Boolean bool = Boolean.FALSE;
                                        obj = Z.a.f().K() ? De.b.f1937c : De.b.f1936a;
                                        z7 = z15;
                                        c3090fCf.w(cVar, bool, obj);
                                        try {
                                            Ka.o oVar5 = oVar4;
                                            try {
                                                countDownLatch.await(500L, TimeUnit.MILLISECONDS);
                                                Ka.u uVar3 = rVar2.f4316F.f4361a;
                                                try {
                                                    if (uVar3.f4360f) {
                                                        byte[] bArr = uVar3.e;
                                                        int i14 = uVar3.b;
                                                        int i15 = uVar3.f4359c;
                                                        ColorSpace colorSpace2 = ColorSpace.get(ColorSpace.Named.SRGB);
                                                        obj = oVar5;
                                                        kotlin.jvm.internal.l.e(colorSpace2, "get(...)");
                                                        bitmapR = C1115e.b(bArr != null ? ByteBuffer.wrap(bArr) : null, i14, i15, colorSpace2);
                                                        if (bitmapR != null) {
                                                            bitmapR = Ka.r.r(bitmapR, sizeL.getHeight(), sizeL.getWidth());
                                                        }
                                                        rVar2.f4316F.f4361a.e = null;
                                                    } else {
                                                        obj = oVar5;
                                                        bitmapR = Ka.r.r(uVar3.d, sizeL.getHeight(), sizeL.getWidth());
                                                    }
                                                    if (bitmapR != null) {
                                                        bitmapR.setColorSpace(colorSpace);
                                                        bitmapCreateBitmap2.recycle();
                                                        bitmapCreateBitmap2 = bitmapR;
                                                    }
                                                } catch (InterruptedException e) {
                                                    e = e;
                                                    Log.e("LiveShotManager", "live-photo watermark screenshot error : " + e.getMessage(), new Object[0]);
                                                }
                                            } catch (InterruptedException e2) {
                                                e = e2;
                                                obj = oVar5;
                                            }
                                        } catch (InterruptedException e4) {
                                            e = e4;
                                            obj = oVar4;
                                        }
                                        c3090fCf.e = null;
                                    } else {
                                        obj = oVar4;
                                        z7 = z15;
                                    }
                                    Location location = oVar3.f7788r.f7805B;
                                    boolean zP0 = com.android.camera.data.data.o.p0();
                                    if (com.android.camera.data.data.o.q0()) {
                                        Z.a.f().g("pref_leica100_watermark_time", true);
                                        D5.b.a().getClass();
                                        D5.b.e();
                                        zP0 = com.android.camera.data.data.o.r0();
                                    }
                                    Log.i("LiveShotManager", "updateWatermark " + bitmapCreateBitmap2.getWidth() + ", " + bitmapCreateBitmap2.getHeight(), new Object[0]);
                                    String strB = C1345e.b(Global.getApplication(), location);
                                    boolean zE = C1345e.e(Global.getApplication());
                                    EnumC3506b enumC3506b = EnumC3506b.f29373f;
                                    P9.p pVar = oVar3.f7788r;
                                    int i16 = pVar.f7862w;
                                    C2808a c2808a = new C2808a(bitmapCreateBitmap2, enumC3506b, i16);
                                    c2808a.f23026a = pVar.f7806C;
                                    c2808a.f23033k = location;
                                    c2808a.f23034l = strB;
                                    c2808a.f23035m = zE;
                                    Ka.e eVar2 = rVar2.e;
                                    c2808a.f23028f = eVar2 == null ? (short) 0 : eVar2.f4293g;
                                    c2808a.f23029g = eVar2 == null ? 0.0f : eVar2.f4294h;
                                    c2808a.f23030h = eVar2 == null ? 0L : eVar2.f4295i;
                                    boolean z16 = C3593b.f29847h;
                                    C3593b.C0436b.f29857a.o();
                                    Ka.e eVar3 = rVar2.e;
                                    c2808a.f23031i = eVar3 == null ? 0 : Hg.g.n(eVar3.f4296j);
                                    c2808a.f23032j = oVar3.f7740I;
                                    c2808a.f23036n = bArrK;
                                    com.android.camera.data.data.o.z();
                                    c2808a.f23040r = zP0;
                                    Bitmap bitmapG = D5.b.a().g(c2808a);
                                    int i17 = oVar3.f7788r.f7862w;
                                    com.xiaomi.cam.watermark.b bVarA3 = C3012E.f26691a.a();
                                    if (bVarA3 == null) {
                                        Log.i("LiveShotManager", "getWatermarkOrientation currentItem is null", new Object[0]);
                                    } else {
                                        String str2 = bVarA3.l().e;
                                        int i18 = 0;
                                        if (!Stream.of((Object[]) new De.f[]{De.f.OUTER_BORDER_RIGHT, De.f.INNER_BORDER_RIGHT}).anyMatch(new Ka.g(str2, 0))) {
                                            int i19 = Stream.of((Object[]) new De.f[]{De.f.OUTER_BORDER_LEFT, De.f.INNER_BORDER_LEFT}).anyMatch(new Ka.j(str2, i18)) ? i17 == 0 ? i17 : FUCameraConstants.FRONT_CAMERA_ORIENTATION : 90;
                                            StringBuilder sb2 = new StringBuilder("updateWatermark processPreviewWatermark >>>>>>>>>>>>>>>> ");
                                            int i20 = i19;
                                            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                            sb2.append(",jpegRotation = ");
                                            sb2.append(i17);
                                            Log.i("LiveShotManager", sb2.toString(), new Object[0]);
                                            if (bitmapG == null) {
                                                if (Z.a.f().K() && (i17 == 90 || i17 == 270)) {
                                                    Matrix matrix = new Matrix();
                                                    i17 = 360 - i17;
                                                    matrix.postRotate(180.0f);
                                                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapG, 0, 0, bitmapG.getWidth(), bitmapG.getHeight(), matrix, true);
                                                    bitmapG.recycle();
                                                } else {
                                                    bitmapCreateBitmap = bitmapG;
                                                }
                                                C2897b c2897b = D5.b.a().b;
                                                c2897b.getClass();
                                                interfaceC3314j = cameraManager;
                                                Log.d("CloudWatermark", "getSizeAndRect", new Object[0]);
                                                com.xiaomi.cam.watermark.b bVarB = C2897b.b(c2808a.f23026a);
                                                if (bVarB != null) {
                                                    Application context = Global.getApplication();
                                                    c2897b.c(bVarB, c2808a);
                                                    kotlin.jvm.internal.l.f(context, "context");
                                                    com.xiaomi.cam.watermark.c cVar2 = new com.xiaomi.cam.watermark.c();
                                                    uc.v watermarkConfig = bVarB.l();
                                                    String folderPath = bVarB.f18246a.toString();
                                                    j10 = jCurrentTimeMillis;
                                                    kotlin.jvm.internal.l.f(watermarkConfig, "watermarkConfig");
                                                    C3634a c3634a = watermarkConfig.f28812c;
                                                    kotlin.jvm.internal.l.f(folderPath, "folderPath");
                                                    try {
                                                        cVar2.f18257h = c3634a.a();
                                                        C3778g c3778gC = watermarkConfig.m().c();
                                                        i10 = i20;
                                                        try {
                                                            eVar = (ve.e) C3508a.l(new ve.n(360 - i16), -1, -1, 0, 0, 0, 28);
                                                            com.xiaomi.cam.watermark.c cVar3 = cVar2;
                                                            bitmap = bitmapCreateBitmap2;
                                                            eVar.o(cVar3.a(context, bitmap, enumC3506b, i16, watermarkConfig, folderPath, c3778gC, false, null));
                                                            eVar.i(0, 0);
                                                            eVar.g(eVar.f29379g, eVar.f29380h);
                                                            rect = new Rect();
                                                            c3508aC = eVar.c("src_image_view");
                                                            try {
                                                            } catch (Exception e7) {
                                                                e = e7;
                                                                str = cVar2.f18257h;
                                                                if (str == null) {
                                                                }
                                                            }
                                                        } catch (Exception e10) {
                                                            e = e10;
                                                            i11 = i17;
                                                        }
                                                    } catch (Exception e11) {
                                                        e = e11;
                                                        r202 = i17;
                                                        bitmap = bitmapCreateBitmap;
                                                        i10 = i20;
                                                    }
                                                    if (c3508aC != null) {
                                                        rect = c3508aC.e();
                                                        String str3 = cVar2.f18257h;
                                                        if (str3 == null) {
                                                            kotlin.jvm.internal.l.n("mWmDec");
                                                            throw null;
                                                        }
                                                        int i21 = i17;
                                                        try {
                                                            bitmap = bitmapCreateBitmap;
                                                            Ag.a.l("WatermarkProcessor", str3 + " getSizeAndRect:  " + c3508aC.e + " " + c3508aC.f29378f + " " + c3508aC.f29379g + " " + c3508aC.f29380h);
                                                            String str4 = cVar2.f18257h;
                                                            if (str4 == null) {
                                                                kotlin.jvm.internal.l.n("mWmDec");
                                                                throw null;
                                                            }
                                                            Ag.a.l("WatermarkProcessor", str4 + " getSizeAndRect: " + c3634a.b() + " -> globalRect: " + rect);
                                                            i12 = i21;
                                                        } catch (Exception e12) {
                                                            e = e12;
                                                            i11 = i21;
                                                            bitmap = bitmapCreateBitmap;
                                                            r202 = i11;
                                                            str = cVar2.f18257h;
                                                            if (str == null) {
                                                            }
                                                        }
                                                        bitmap = bitmapCreateBitmap;
                                                        r202 = i11;
                                                        str = cVar2.f18257h;
                                                        if (str == null) {
                                                            kotlin.jvm.internal.l.n("mWmDec");
                                                            throw null;
                                                        }
                                                        Ag.a.n("WatermarkProcessor", str + " getSizeAndRect Exception: " + e.getMessage(), null);
                                                        jVar2 = new We.j(new Size(bitmapCreateBitmap2.getWidth(), bitmapCreateBitmap2.getHeight()), new Rect(0, 0, bitmapCreateBitmap2.getWidth(), bitmapCreateBitmap2.getHeight()));
                                                        r203 = r202;
                                                        jVar = jVar2;
                                                        arrayList = null;
                                                        r20 = r203;
                                                    } else {
                                                        i12 = i17;
                                                        bitmap = bitmapCreateBitmap;
                                                    }
                                                    Size size = new Size(eVar.f29379g, eVar.f29380h);
                                                    Rect rect2 = new Rect(rect.left, rect.top, rect.width(), rect.height());
                                                    String str5 = cVar2.f18257h;
                                                    if (str5 == null) {
                                                        kotlin.jvm.internal.l.n("mWmDec");
                                                        throw null;
                                                    }
                                                    Ag.a.l("WatermarkProcessor", str5 + " getSizeAndRect: " + c3634a.b() + " -> outputSize: " + size + " srcImageRect:" + rect2);
                                                    jVar2 = new We.j(size, rect2);
                                                    r203 = i12;
                                                    jVar = jVar2;
                                                    arrayList = null;
                                                    r20 = r203;
                                                } else {
                                                    r20 = i17;
                                                    bitmap = bitmapCreateBitmap;
                                                    j10 = jCurrentTimeMillis;
                                                    i10 = i20;
                                                    arrayList = null;
                                                    Log.d("CloudWatermark", "getSizeAndRect currentItem is null", new Object[0]);
                                                    jVar = null;
                                                }
                                                Size size2 = new Size(((Size) jVar.f9910a).getHeight(), ((Size) jVar.f9910a).getWidth());
                                                RectF rectF = new RectF((Rect) jVar.b);
                                                com.xiaomi.cam.watermark.b bVarA4 = C3012E.f26691a.a();
                                                if (bVarA4 == null) {
                                                    Log.i("LiveShotManager", "processTypePreviewDynamicWatermark currentItem is null", new Object[0]);
                                                } else {
                                                    boolean zContains = bVarA4.l().f28812c.f30044j.contains("livephoto");
                                                    ArrayList<C3720b.a> arrayList3 = bVarA4.l().b.f30059a.f30392a;
                                                    if (arrayList3 == null || zContains) {
                                                        Log.i("LiveShotManager", "processTypePreviewDynamicWatermark dynamicImg is null", new Object[0]);
                                                    } else {
                                                        ArrayList arrayList4 = new ArrayList();
                                                        arrayList3.forEach(new C0730u(bVarA4, size2, rectF, arrayList4));
                                                        arrayList2 = arrayList4;
                                                        if (rVar2.f4320g && (bVar = rVar2.f4318c) != null) {
                                                            bVar.j(bitmap, size2, (Rect) jVar.b, arrayList2, r20 == true ? 1 : 0, i10);
                                                        }
                                                    }
                                                }
                                                arrayList2 = arrayList;
                                                if (rVar2.f4320g) {
                                                    bVar.j(bitmap, size2, (Rect) jVar.b, arrayList2, r20 == true ? 1 : 0, i10);
                                                }
                                            } else {
                                                interfaceC3314j = cameraManager;
                                                j10 = jCurrentTimeMillis;
                                            }
                                            Log.i("LiveShotManager", C0594m2.d(j10, new StringBuilder("updateWatermark end >>>>>>>>>>>>>>>> ")), new Object[0]);
                                            oVar3 = oVar;
                                        }
                                    }
                                    StringBuilder sb22 = new StringBuilder("updateWatermark processPreviewWatermark >>>>>>>>>>>>>>>> ");
                                    int i202 = i19;
                                    sb22.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                    sb22.append(",jpegRotation = ");
                                    sb22.append(i17);
                                    Log.i("LiveShotManager", sb22.toString(), new Object[0]);
                                    if (bitmapG == null) {
                                    }
                                    Log.i("LiveShotManager", C0594m2.d(j10, new StringBuilder("updateWatermark end >>>>>>>>>>>>>>>> ")), new Object[0]);
                                    oVar3 = oVar;
                                }
                            } else {
                                StringBuilder sb3 = new StringBuilder("updateWatermark: not update, because Codec not Pause isCodecPaused = ");
                                La.d dVar2 = rVar2.f4318c.b;
                                sb3.append(dVar2 != null ? dVar2.l() : false);
                                sb3.append(", needUpdateWatermark = ");
                                sb3.append(rVar2.f4318c.f4278g);
                                Log.w("LiveShotManager", sb3.toString(), new Object[0]);
                            }
                            interfaceC3314j = cameraManager;
                            oVar2 = oVarOnCaptureStart;
                            z4 = z14;
                            obj = oVar4;
                            z7 = z15;
                        }
                        synchronized (rVar2.b) {
                        }
                    } else {
                        interfaceC3314j = cameraManager;
                        oVar2 = oVarOnCaptureStart;
                        z4 = z14;
                        obj = oVar4;
                        z7 = z15;
                        Size sizeM = rVar2.m();
                        oVar3 = oVar;
                        rVar2.f4318c.i(oVar3.f7788r.f7862w, new Rect(0, 0, sizeM.getWidth(), sizeM.getHeight()), sizeM);
                        synchronized (rVar2.b) {
                            try {
                                int iG0 = interfaceC3314j.G0();
                                P9.p pVar2 = oVar3.f7788r;
                                int iQ = Ag.c.q(iG0, pVar2.f7862w, pVar2.f7861v);
                                Ka.b bVar3 = rVar2.f4318c;
                                if (bVar3 != null && bVar3.h()) {
                                    oVar3.f7735D = rVar2.f4318c.l(iQ, obj, oVar, rVar2.f4319f, z7, com.android.camera.data.data.o.z());
                                }
                            } finally {
                            }
                        }
                        z12 = z7;
                    }
                }
                oVar2 = oVarOnCaptureStart;
            }
            LogK.i("LiveShotManager", "onCaptureStart: isLiveShot = " + z4 + " onlyPreDuration = " + z12 + ", hashcode = " + Integer.valueOf(oVar.hashCode()) + ", savePath = " + oVar3.f7786q);
        }
        Objects.requireNonNull((b0.W) Z.a.a().v(b0.W.class));
        oVar3.f7752V = r0.f11242f;
        return oVar2;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    @JacocoIgnore(ignore = false, key = "isSupportOCR", type = 0)
    public void onDrawBlackFrameChanged(boolean z4) {
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.G0() && c3593b.G0() && com.android.camera.data.data.o.S()) {
            if (z4) {
                a.c.e.a();
            } else {
                a.c.e.b(false);
            }
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, F3.r.b
    public void onFocusReset() {
        super.onFocusReset();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.G0() && com.android.camera.data.data.o.S()) {
            C3189a.f27673g.c(null);
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void onInactive() {
        this.mLiveShot.v(true);
        C3407c c3407c = this.mLiveMedia.f28967c;
        if (c3407c != null) {
            c3407c.g();
            c3407c.f();
        }
        super.onInactive();
        this.socketController.c();
        this.socketController.b();
        setSdsrDetected(false, false);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public void onLayoutModeChanged(k3.g gVar, k3.g gVar2) {
        super.onLayoutModeChanged(gVar, gVar2);
        O5.k kVar = this.mZoomMapController;
        if (kVar != null) {
            kVar.c();
        }
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.G0() && com.android.camera.data.data.o.S()) {
            if (C3290b.P() || C3290b.K() || C3290b.L()) {
                a.c.f9009f.a();
            } else {
                a.c.f9009f.b(true);
            }
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onNewUriArrived(Uri uri, boolean z4, String str, boolean z7) {
        super.onNewUriArrived(uri, z4, str, z7);
        V3.U.impl().ifPresent(new C0625t(1, uri, str, z4, z7));
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ boolean onPictureTakenImageConsumed(Image image, TotalCaptureResult totalCaptureResult) {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public void onRenderEngineCreate() {
        super.onRenderEngineCreate();
        C3090f c3090fCf = this.mCallback.Cf();
        if (c3090fCf != null) {
            c3090fCf.b(De.d.f1955g);
            c3090fCf.b(De.d.f1957h);
            c3090fCf.b(De.d.f1958i);
            c3090fCf.b(De.d.e);
            c3090fCf.b(De.d.f1954f0);
            De.d dVar = De.d.f1959j;
            c3090fCf.b(dVar);
            De.d dVar2 = De.d.f1960k;
            c3090fCf.b(dVar2);
            c3090fCf.b(De.d.f1963n);
            InterfaceC3314j interfaceC3314j = this.mCameraManager;
            int iG0 = interfaceC3314j != null ? interfaceC3314j.G0() : -1;
            if (iG0 == 1) {
                c3090fCf.i(dVar, false);
                c3090fCf.i(dVar2, false);
            }
            Log.d(TAG, C0644w3.i("onRenderEngineCreate camId:", iG0), new Object[0]);
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onRenderEngineDestroy() {
        super.onRenderEngineDestroy();
        com.android.camera.module.K k10 = this.mCallback;
        C3090f c3090fCf = k10 != null ? k10.Cf() : null;
        if (c3090fCf != null) {
            c3090fCf.g(De.d.e);
            c3090fCf.g(De.d.f1954f0);
            c3090fCf.g(De.d.f1955g);
            c3090fCf.g(De.d.f1957h);
            c3090fCf.g(De.d.f1958i);
            c3090fCf.g(De.d.f1959j);
            c3090fCf.g(De.d.f1960k);
            c3090fCf.g(De.d.f1963n);
        }
    }

    @Override // com.android.camera.module.BaseModule, C3.i0.a
    @JacocoIgnore(ignore = false, key = "iNeedWaitBurstCapturePictureForLensSwitch", type = 0)
    public void onSATMasterIdChanged(int i10) {
        super.onSATMasterIdChanged(i10);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.r() && c3593b.a1()) {
            checkMultiCaptureAllReceived();
        }
        if (c3593b.G0() && com.android.camera.data.data.o.S()) {
            g.a.f8386a.d(lb.b.class).ifPresent(new a2.e(3));
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, s3.InterfaceC3312h
    public void onSurfaceTextureUpdated(Q0.b bVar) {
        if (bVar == null || bVar.f7951a != 8) {
            return;
        }
        Q0.e eVar = (Q0.e) bVar;
        if (C3294f.z() && !C3299k.g()) {
            int i10 = ((C3305a) getAppStateMgr()).f28150h;
            android.opengl.Matrix.translateM(eVar.f7955c, 0, 0.5f, 0.5f, 0.0f);
            android.opengl.Matrix.rotateM(eVar.f7955c, 0, i10, 0.0f, 0.0f, 1.0f);
            android.opengl.Matrix.translateM(eVar.f7955c, 0, -0.5f, -0.5f, 0.0f);
        }
        if (!this.mLiveMedia.f28968f && !this.mLiveShot.f4339z) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (!C3593b.x0()) {
                com.android.camera.module.K moduleCallback = getModuleCallback();
                long timestamp = (moduleCallback == null || !moduleCallback.getSurfaceTexture().c()) ? -1L : moduleCallback.getSurfaceTexture().f6264c.getTimestamp();
                if (timestamp >= 0 && timestamp - this.lastSTUpdatedTimestamp <= 0) {
                    StringBuilder sbC = C0589l2.c(timestamp, "onSurfaceTextureUpdated timeStamp err timeStamp = ", ", lastUpdatedTimestamp = ");
                    sbC.append(this.lastSTUpdatedTimestamp);
                    sbC.append(",gap = ");
                    Log.e(TAG, A.Q.d(timestamp, this.lastSTUpdatedTimestamp, sbC), new Object[0]);
                    timestamp = this.lastSTUpdatedTimestamp + 33000000;
                }
                this.mLiveShot.q(eVar, timestamp);
                this.lastSTUpdatedTimestamp = timestamp;
            }
        }
        C3468l c3468l = this.mLiveMedia;
        if (c3468l.f28968f) {
            C3407c c3407c = c3468l.f28967c;
            if (c3407c != null) {
                c3407c.e(eVar);
                return;
            }
            return;
        }
        if (C3294f.z() && !C3299k.g()) {
            int i11 = ((C3305a) getAppStateMgr()).f28150h;
            android.opengl.Matrix.translateM(eVar.f7955c, 0, 0.5f, 0.5f, 0.0f);
            android.opengl.Matrix.rotateM(eVar.f7955c, 0, -i11, 0.0f, 0.0f, 1.0f);
            android.opengl.Matrix.translateM(eVar.f7955c, 0, -0.5f, -0.5f, 0.0f);
        }
        super.onSurfaceTextureUpdated(bVar);
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void onThermalConstrained() {
        super.onThermalConstrained();
        if (this.mLiveMedia.f28968f) {
            this.mLiveMedia.e();
        }
    }

    @Override // com.android.camera.module.Camera2Module
    public void onTiltShiftSwitched(boolean z4) {
        super.onTiltShiftSwitched(z4);
        C3090f c3090fCf = this.mCallback.Cf();
        if (c3090fCf != null) {
            String componentValue = ((ComponentRunningTiltValue) Z.a.i().v(ComponentRunningTiltValue.class)).getComponentValue(160);
            boolean z7 = false;
            c3090fCf.i(De.d.f1959j, "circle".equals(componentValue) && z4);
            if (ComponentRunningTiltValue.TILT_PARALLEL.equals(componentValue) && z4) {
                z7 = true;
            }
            c3090fCf.i(De.d.f1960k, z7);
        }
        boolean z10 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.G0() && com.android.camera.data.data.o.S()) {
            if (z4) {
                a.c.f9008c.a();
            } else {
                a.c.f9008c.b(true);
            }
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onUserInteraction() {
        super.onUserInteraction();
        this.socketController.e();
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, F3.r.b
    @JacocoForceIgnore
    public boolean onWaitingFocusFinished() {
        enableCameraControls(true);
        com.android.camera.module.K k10 = this.mCallback;
        if (k10 == null || k10.isActivityPaused()) {
            Log.w(TAG, "onWaitingFocusFinished : Activity already paused, ignore!", new Object[0]);
            return false;
        }
        if (isBlockSnap() || !this.mModuleStateMgr.w()) {
            return false;
        }
        if (this.mInStartingFocusRecording) {
            this.mInStartingFocusRecording = false;
            if (this.mCameraManager.k() != 0 && shouldCheckSatFallbackState()) {
                Log.w(TAG, "video record check: sat fallback", new Object[0]);
                return false;
            }
            onFocusSnapCanceled();
            this.mLiveMedia.d();
            return true;
        }
        if (this.mCameraManager.k() != 0 && shouldCheckSatFallbackState() && !isDownCapturing()) {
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

    public void prepareAIWatermark(final long j10) {
        Z.a.i().t(C2300b.class).map(new A.J(13)).ifPresent(new Consumer() { // from class: com.android.camera.features.mode.capture.b
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                CaptureModule.lambda$prepareAIWatermark$4(j10, (H.m) obj);
            }
        });
    }

    @Override // com.android.camera.module.Camera2Module
    public void prepareNormalCapture(@Nullable CaptureResult captureResult, @Nullable a1.a aVar) {
        boolean zH;
        super.prepareNormalCapture(captureResult, aVar);
        if (captureResult == null || aVar == null) {
            return;
        }
        if (sdsrCaptureRequired()) {
            Integer num = (Integer) K.j(captureResult, I.f20750S, 47806);
            int i10 = this.mModuleIndex;
            boolean z4 = this.mSdsrSceneDetected && num != null && num.intValue() == 1;
            b0.W w5 = (b0.W) Z.a.a().v(b0.W.class);
            if (!(!w5.f11240a ? false : TtmlNode.TEXT_EMPHASIS_AUTO.equals(w5.getComponentValue(i10))) && (!(zH = w5.h(i10)) || !D9.a.c())) {
                z4 = zH;
            }
            if (z4) {
                aVar.f7014V = true;
            }
        }
        if (aVar.f7025l && this.mLiveShot != null && Z.a.f().L()) {
            InterfaceC1064d.impl().ifPresent(new C0668c(21));
        }
        if (this.mCameraManager.x0() || !C0998h.O2(getCameraCapabilities())) {
            return;
        }
        H h10 = this.mCameraManager.N().f6521a;
        int superMoonStatus = getSuperMoonStatus(false);
        if (h10.f6594K1 != superMoonStatus) {
            h10.f6594K1 = superMoonStatus;
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, S3.a
    public void registerProtocol() {
        super.registerProtocol();
        y2.e eVar = this.mSmartCompositionManager;
        if (eVar != null) {
            eVar.registerProtocol();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x027d  */
    @Override // com.android.camera.module.Camera2Module
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void sensorChanged(SensorEvent sensorEvent) {
        s.b bVar;
        int i10;
        int i11;
        long j10;
        float f10;
        float fMax;
        float f11;
        s.c cVar;
        float f12;
        float f13;
        s.c cVar2;
        Ka.r rVar = this.mLiveShot;
        rVar.getClass();
        if (sensorEvent.sensor.getType() == 4) {
            rVar.f4322i = rVar.f4321h;
            rVar.f4321h = sensorEvent.values;
        }
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.v0() && rVar.f4320g) {
            if (rVar.f4311A == null) {
                WeakReference<com.android.camera.module.J> weakReference = rVar.f4317a;
                Ka.s sVar = new Ka.s();
                sVar.f4351k = weakReference;
                sVar.f4349i = true;
                sVar.f4350j = new s.a();
                rVar.f4311A = sVar;
            }
            Ka.s sVar2 = rVar.f4311A;
            int i12 = 0;
            if (sVar2.f4349i) {
                int type = sensorEvent.sensor.getType();
                if (type == 1) {
                    s.c cVar3 = sVar2.f4344a;
                    if (cVar3 == null) {
                        sVar2.f4344a = new s.c(sensorEvent);
                    } else {
                        cVar3.f4355a = sensorEvent.timestamp;
                        float[] fArr = sensorEvent.values;
                        cVar3.b = fArr[0];
                        cVar3.f4356c = fArr[1];
                        cVar3.d = fArr[2];
                    }
                } else if (type == 4) {
                    s.c cVar4 = sVar2.b;
                    if (cVar4 == null) {
                        sVar2.b = new s.c(sensorEvent);
                    } else {
                        cVar4.f4355a = sensorEvent.timestamp;
                        float[] fArr2 = sensorEvent.values;
                        cVar4.b = fArr2[0];
                        cVar4.f4356c = fArr2[1];
                        cVar4.d = fArr2[2];
                    }
                }
                if (sensorEvent.sensor.getType() == 1 && sVar2.f4344a != null && sVar2.b != null) {
                    if (sVar2.f4345c == null) {
                        s.b bVar2 = new s.b();
                        bVar2.f4354a = -1;
                        bVar2.b = new s.c[20];
                        sVar2.f4345c = bVar2;
                    }
                    s.a aVar = sVar2.f4350j;
                    float f14 = s.a.f4352c;
                    aVar.getClass();
                    float[] fArr3 = sensorEvent.values;
                    long j11 = sensorEvent.timestamp;
                    if (fArr3.length < 3) {
                        Log.w("LiveShotShakeDetector", O.d(new StringBuilder("check accel event abnormal, values: "), fArr3), new Object[0]);
                    } else {
                        float fAbs = Math.abs(fArr3[0]);
                        float f15 = s.a.f4352c;
                        if (fAbs >= f15 || Math.abs(fArr3[1]) >= f15 || Math.abs(fArr3[2]) >= f15) {
                            Log.w("LiveShotShakeDetector", "accel event values abnormal: " + Arrays.toString(fArr3) + ", timestamp: " + j11 + ", first: " + aVar.f4353a, new Object[0]);
                            if (aVar.f4353a == 0) {
                                aVar.f4353a = j11;
                            }
                            aVar.b = 0;
                        } else if (aVar.f4353a > 0) {
                            Log.w("LiveShotShakeDetector", "accel event values normal: " + Arrays.toString(fArr3) + ", timestamp: " + j11 + ", count: " + aVar.b, new Object[0]);
                            int i13 = aVar.b + 1;
                            aVar.b = i13;
                            if (i13 > s.a.d) {
                                aVar.f4353a = 0L;
                                aVar.b = 0;
                                Log.w("LiveShotShakeDetector", "accel event values normal: mFirstAbnormalTimestamp: " + aVar.f4353a, new Object[0]);
                            }
                        }
                        long j12 = aVar.f4353a;
                        if (j12 <= 0 || j11 - j12 < 1000000000) {
                        }
                        bVar = sVar2.f4345c;
                        long j13 = sensorEvent.timestamp;
                        synchronized (bVar) {
                            try {
                                if (bVar.f4354a >= 19) {
                                    bVar.f4354a = -1;
                                }
                                int i14 = bVar.f4354a + 1;
                                bVar.f4354a = i14;
                                s.c[] cVarArr = bVar.b;
                                s.c cVar5 = cVarArr[i14];
                                if (cVar5 == null) {
                                    s.c cVar6 = new s.c();
                                    cVar6.f4355a = j13;
                                    cVar6.b = i12;
                                    cVarArr[i14] = cVar6;
                                } else {
                                    cVar5.f4355a = j13;
                                    cVar5.b = i12;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    s.c cVar7 = sVar2.f4344a;
                    s.c cVar8 = sVar2.b;
                    if (cVar7 == null || cVar8 == null) {
                        i12 = 0;
                    } else {
                        if (sVar2.f4347g == null) {
                            sVar2.f4347g = new s.c[15];
                        }
                        if (sVar2.f4348h == null) {
                            sVar2.f4348h = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 15, 2);
                        }
                        int iAtan2 = (((int) ((Math.atan2(cVar7.b, cVar7.f4356c) * 180.0d) / 3.141592653589793d)) + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
                        if (45 <= iAtan2 && iAtan2 < 135) {
                            i11 = 90;
                        } else if (135 <= iAtan2 && iAtan2 < 225) {
                            i11 = 180;
                        } else if (225 > iAtan2 || iAtan2 >= 315) {
                            i10 = 0;
                            float f16 = Ka.s.f4342n;
                            float f17 = 2.0f * f16;
                            j10 = sVar2.e;
                            int i15 = (int) (j10 % 15);
                            if (j10 >= 15 || (cVar2 = sVar2.f4347g[i15]) == null) {
                                f10 = 0.0f;
                                fMax = 0.0f;
                                f11 = 0.0f;
                            } else {
                                float fAbs2 = Math.abs(cVar7.d - sVar2.f4347g[i15].d) + Math.abs(cVar7.f4356c - sVar2.f4347g[i15].f4356c) + Math.abs(cVar7.b - cVar2.b);
                                if (Math.abs(cVar8.f4356c) < f17 || Math.abs(cVar8.b) < f17) {
                                    f11 = fAbs2;
                                    f10 = 1.0f;
                                    fMax = Math.max(Math.abs(cVar8.b), Math.abs(cVar8.f4356c));
                                } else {
                                    f11 = fAbs2;
                                    fMax = Math.abs(cVar8.f4356c) + Math.abs(cVar8.b);
                                    f10 = 0.0f;
                                }
                            }
                            s.c[] cVarArr2 = sVar2.f4347g;
                            cVar = cVarArr2[i15];
                            if (cVar != null) {
                                s.c cVar9 = new s.c();
                                f12 = f17;
                                cVar9.f4355a = cVar7.f4355a;
                                cVar9.b = cVar7.b;
                                cVar9.f4356c = cVar7.f4356c;
                                cVar9.d = cVar7.d;
                                cVarArr2[i15] = cVar9;
                            } else {
                                f12 = f17;
                                cVar.f4355a = cVar7.f4355a;
                                cVar.b = cVar7.b;
                                cVar.f4356c = cVar7.f4356c;
                                cVar.d = cVar7.d;
                            }
                            float[] fArr4 = sVar2.f4348h[i15];
                            fArr4[0] = fMax;
                            fArr4[1] = f10;
                            sVar2.e++;
                            float f18 = Ka.s.f4343o;
                            if (f10 == 1.0f) {
                                f18 *= 1.6f;
                                f13 = f12;
                            } else {
                                f13 = f16;
                            }
                            if (!sVar2.d || ((f11 < Ka.s.f4341m || fMax < f13) && fMax < f18)) {
                                i12 = 0;
                            } else {
                                sVar2.f4346f = 0;
                                for (int i16 = 1; i16 < 15; i16++) {
                                    float[] fArr5 = sVar2.f4348h[((i15 - i16) + 15) % 15];
                                    if (fArr5[0] < (fArr5[1] == 1.0f ? f16 : f12)) {
                                        break;
                                    }
                                    sVar2.f4346f++;
                                }
                                i12 = sVar2.f4346f + 1;
                                sVar2.d = true;
                            }
                            if (sVar2.d) {
                                if (fMax >= f13) {
                                    i12 = sVar2.f4346f + 1;
                                } else {
                                    sVar2.d = false;
                                    i12 = 0;
                                }
                            }
                            Locale locale = Locale.ENGLISH;
                            float f19 = f10;
                            LogC.v("LiveShotShakeDetector", String.format(locale, "detectShakingAndAngle, isFrameShake: %d, deviceAngle: %d, shakeAccel:%.2f, accel:%s, shakeGyro:%.2f,  gyro:%s, gyroThreshold: %.2f, justUseOneAxis: %.1f", Integer.valueOf(i12), Integer.valueOf(i10), Float.valueOf(f11), cVar7, Float.valueOf(fMax), cVar8, Float.valueOf(f13), Float.valueOf(f10)), new Object[0]);
                            if (Ka.s.f4340l) {
                                com.android.camera.module.J j14 = sVar2.f4351k.get();
                                com.android.camera.module.K moduleCallback = j14 == null ? null : j14.getModuleCallback();
                                if (moduleCallback != null) {
                                    StringBuilder sb2 = new StringBuilder("LiveShot detect shaking......");
                                    sb2.append("\nisFrameShake:");
                                    sb2.append(i12);
                                    sb2.append(", deviceAngle:");
                                    sb2.append(i10);
                                    sb2.append(", useOneAxis: ");
                                    sb2.append(f19);
                                    sb2.append(String.format(locale, "\nshakeAccel:%.2f, accel:%s", Float.valueOf(f11), cVar7));
                                    sb2.append(String.format(locale, "\nshakeGyro:%.2f,  gyro:%s", Float.valueOf(fMax), cVar8));
                                    Bg.l.u(CameraSchedulers.sMainThreadScheduler, new Be.f(4, moduleCallback, sb2));
                                }
                            }
                        } else {
                            i11 = FUCameraConstants.FRONT_CAMERA_ORIENTATION;
                        }
                        i10 = i11;
                        float f162 = Ka.s.f4342n;
                        float f172 = 2.0f * f162;
                        j10 = sVar2.e;
                        int i152 = (int) (j10 % 15);
                        if (j10 >= 15) {
                            f10 = 0.0f;
                            fMax = 0.0f;
                            f11 = 0.0f;
                            s.c[] cVarArr22 = sVar2.f4347g;
                            cVar = cVarArr22[i152];
                            if (cVar != null) {
                            }
                            float[] fArr42 = sVar2.f4348h[i152];
                            fArr42[0] = fMax;
                            fArr42[1] = f10;
                            sVar2.e++;
                            float f182 = Ka.s.f4343o;
                            if (f10 == 1.0f) {
                            }
                            if (sVar2.d) {
                                i12 = 0;
                                if (sVar2.d) {
                                }
                                Locale locale2 = Locale.ENGLISH;
                                float f192 = f10;
                                LogC.v("LiveShotShakeDetector", String.format(locale2, "detectShakingAndAngle, isFrameShake: %d, deviceAngle: %d, shakeAccel:%.2f, accel:%s, shakeGyro:%.2f,  gyro:%s, gyroThreshold: %.2f, justUseOneAxis: %.1f", Integer.valueOf(i12), Integer.valueOf(i10), Float.valueOf(f11), cVar7, Float.valueOf(fMax), cVar8, Float.valueOf(f13), Float.valueOf(f10)), new Object[0]);
                                if (Ka.s.f4340l) {
                                }
                            }
                        }
                    }
                    bVar = sVar2.f4345c;
                    long j132 = sensorEvent.timestamp;
                    synchronized (bVar) {
                    }
                }
            } else {
                sVar2.d = false;
                sVar2.e = 0L;
                sVar2.f4347g = null;
                sVar2.f4348h = null;
                sVar2.f4345c = null;
                s.a aVar2 = sVar2.f4350j;
                float f20 = s.a.f4352c;
                Log.v("LiveShotShakeDetector", "accel abnormal reset, timestamp: " + aVar2.f4353a + ", count: " + aVar2.b);
                aVar2.f4353a = 0L;
                aVar2.b = 0;
            }
        }
        super.sensorChanged(sensorEvent);
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    public void setFrameAvailable(boolean z4) {
        int i10 = 3;
        super.setFrameAvailable(z4);
        com.android.camera.module.K k10 = this.mCallback;
        Handler handler = this.mHandler;
        if (k10 != null && z4 && !this.mCameraManager.x0() && com.android.camera.data.data.o.D() && handler != null) {
            handler.post(new b(k10));
        }
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.G0() && com.android.camera.data.data.o.S() && (C3290b.P() || C3290b.K() || C3290b.L())) {
            a.c.f9009f.a();
        } else {
            a.c.f9009f.b(true);
        }
        int iB = ((u0) Z.a.i().v(u0.class)).b();
        if ((iB == 5 || iB == 3) && Z.a.g().f20609l && handler != null) {
            handler.post(new I0(i10));
        }
    }

    @Override // com.android.camera.module.Camera2Module
    public void setOrientationParameter() {
        super.setOrientationParameter();
        Ka.r rVar = this.mLiveShot;
        int i10 = ((C3305a) this.mAppStateMgr).f28147c;
        Ka.b bVar = rVar.f4318c;
        if (bVar != null) {
            Log.d("CircularMediaRecorder", C0644w3.i("setOrientationHint(): ", i10), new Object[0]);
            bVar.e = i10;
        }
    }

    public void setSdsrDetected(boolean z4, boolean z7) {
        b0.W w5 = (b0.W) Z.a.a().v(b0.W.class);
        if (z4 != this.mSdsrSceneDetected) {
            Log.d(TAG, O.b("setSdsrDetected : ", z4), new Object[0]);
            this.mSdsrSceneDetected = z4;
            if (w5 != null) {
                w5.d = z4;
            }
        }
        if (w5 == null || w5.e == z7) {
            return;
        }
        Log.d(w5.TAG, O.b("setDisabledByThermal : ", z7), new Object[0]);
        w5.e = z7;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public boolean shouldReleaseLater() {
        Handler handler = this.mHandler;
        if ((handler != null && handler.hasMessages(2)) || this.mLiveMedia.f28971i || this.mLiveMedia.f28968f) {
            return true;
        }
        return super.shouldReleaseLater();
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public boolean supportAnchorFrameAsThumbnail() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if (!((C3305a) getAppStateMgr()).f28151i && M9.a.a() && C0998h.t1(capabilities)) {
            return (capabilities == null ? 0 : capabilities.i()) == 0 ? !this.mCameraManager.x0() : this.mCameraManager.x0() ? C0998h.A0(1, 100, capabilities) : C0998h.A0(0, 1, capabilities);
        }
        return false;
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean supportEdgeWideLDC() {
        return true;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public boolean supportEvOverlap() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.b6();
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "supportHDRReprocess", type = 0)
    public boolean supportMTKHDRReprocess() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.q1();
        c3593b.H1();
        return false;
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "supportMtkIspHidl", type = 0)
    public boolean supportMTKMFNRAlgo() {
        return true;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, V3.R0
    public boolean supportMultiCaptureByRunningCondition() {
        if (checkRunningConditionDisableBurst()) {
            this.mCameraAction.updateSnapCondition(3);
            return false;
        }
        C3477u c3477u = this.mMultiCap;
        if (!c3477u.d && !c3477u.f29058c) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.r() || !this.mMultiCap.f29061h) {
                this.mCameraAction.updateSnapCondition(1);
                return true;
            }
        }
        this.mCameraAction.updateSnapCondition(2);
        return false;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, V3.R0
    public boolean supportMultiCaptureByStableCondition() {
        if (!com.android.camera.data.data.h.X0(getModuleIndex(), getCameraCapabilities())) {
            this.mCameraAction.updateSnapCondition(3);
            return false;
        }
        if (((C3305a) getAppStateMgr()).f28151i) {
            this.mCameraAction.updateSnapCondition(0);
            return false;
        }
        this.mCameraAction.updateSnapCondition(1);
        return true;
    }

    @Override // com.android.camera.module.BaseModule
    public void trackModeCustomInfo(v9.g gVar) {
        if (Z.a.f().N()) {
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "M_idphoto";
            Ib.g gVar2 = new Ib.g();
            gVar2.f3742a = new LinkedHashMap();
            gVar2.b = new LinkedHashMap();
            gVar2.e = new LinkedHashMap();
            iVar.b = gVar2;
            iVar.a(gVar);
            iVar.a(new S4.a(gVar.f29239m, gVar.f29233g));
            iVar.d();
        }
        C2197a c2197a = this.mTrackInfo;
        String str = c2197a == null ? null : c2197a.b;
        Ib.i iVar2 = new Ib.i();
        iVar2.f3746a = "M_capture_";
        Ib.g gVar3 = new Ib.g();
        gVar3.f3742a = new LinkedHashMap();
        gVar3.b = new LinkedHashMap();
        gVar3.e = new LinkedHashMap();
        iVar2.b = gVar3;
        iVar2.a(gVar);
        iVar2.a(new Q4.c(this.mIsShowLyingDirectHintStatus, this.mModuleStateMgr.t(), gVar.b, isHeicPreferred(), this.mLoadStreamSizeBase.f28981D, C0998h.S3(this.mCameraManager.getCapabilities()), gVar.f29234h, C0998h.U3(this.mCameraManager.getCapabilities()), getModuleState().l()));
        iVar2.a(new Q4.b(str, this.mSmartCompositionManager.f30230g, com.android.camera.data.data.v.X(this.mModuleIndex, this.mCameraManager.getCapabilities()), C0998h.O2(this.mCameraManager.getCapabilities())));
        iVar2.d();
        if (gVar.b) {
            G4.a.f("burst_shot", Integer.valueOf(gVar.f29230a), null, "icon");
        }
        trackBeautyInfo(gVar.f29230a, this.mCameraManager.x0(), gVar.f29233g, gVar.f29235i);
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, S3.a
    public void unRegisterProtocol() {
        super.unRegisterProtocol();
        y2.e eVar = this.mSmartCompositionManager;
        if (eVar != null) {
            eVar.unRegisterProtocol();
        }
    }

    @Override // com.android.camera.module.Camera2Module
    public void updateCinematicPhoto() {
        boolean zX = com.android.camera.data.data.v.x(this.mModuleIndex);
        this.mCameraManager.N().f6521a.f6753v1 = zX;
        if (zX) {
            EffectController effectControllerQ = EffectController.q();
            effectControllerQ.f12942k = true;
            effectControllerQ.E(9);
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "isSupportDepthExpand", type = 2)
    public void updateDepthExpand(CaptureResult captureResult, a1.a aVar) {
        if (captureResult == null || aVar == null || !com.android.camera.data.data.h.l0()) {
            Log.d(TAG, "updateDepthExpand : isDepthExpandSelected = " + com.android.camera.data.data.h.l0(), new Object[0]);
            return;
        }
        if (com.android.camera.data.data.v.e0()) {
            Log.d(TAG, "updateDepthExpand : isTiltShiftOn = " + com.android.camera.data.data.v.e0(), new Object[0]);
            return;
        }
        if (Q1.e.c().d()) {
            Log.d(TAG, "updateDepthExpand : isFlatSelfieState !", new Object[0]);
            return;
        }
        if (1 == getCameraManager().r().s().f6684h0) {
            Log.d(TAG, "updateDepthExpand : isNeedFlashOn!", new Object[0]);
            return;
        }
        C0996g capabilities = this.mCameraManager.getCapabilities();
        boolean z4 = L.f6802a;
        e6.f fVarB = !C0998h.K1(capabilities) ? null : e6.f.b((byte[]) K.j(captureResult, I.f20812k2, 47806));
        Log.d(TAG, "updateDepthExpand : data = " + fVarB, new Object[0]);
        if (fVarB != null) {
            aVar.f7013U = fVarB.a();
        }
    }

    @Override // com.android.camera.module.Camera2Module
    public void updateEnablePreviewThumbnail(boolean z4) {
        if (C3593b.P() || Z.a.i().g("pref_camera_tilt_shift_mode", false)) {
            setEnabledPreviewThumbnail(false);
        } else if ((C3593b.C0436b.f29857a.e.h7() && this.mCameraManager.N().f6521a.f6689i0) || ((C3305a) getAppStateMgr()).f28151i) {
            setEnabledPreviewThumbnail(false);
        } else if (this.mParalManager.e || this.mEnableShot2Gallery || z4 || (this.mMultiCap.b == 0 && enablePreviewAsThumbnail())) {
            setEnabledPreviewThumbnail(true);
        }
        com.android.camera.module.K k10 = this.mCallback;
        if (k10 != null) {
            k10.Eg(getEnabledPreviewThumbnail());
        }
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoIgnore(ignore = false, key = "isSupportHighDynamicColorRepFromFilter", type = 2)
    public void updateEvValueForHdrColorReproduction(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createCameraManager()Ls3/j; */
    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public C3308d createCameraManager() {
        return new C1563w(this);
    }
}
