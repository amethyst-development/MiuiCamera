package com.android.camera.features.mode.polaroid;

import A.C0644w3;
import A.M;
import C3.C0778f;
import C3.C0786n;
import De.d;
import Eg.C0833f;
import F1.A;
import F1.i;
import F1.x;
import F3.f;
import Ge.a;
import N5.v;
import P5.C0998h;
import P5.a1;
import Xb.C1115e;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.net.Uri;
import android.os.Handler;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.K;
import com.hannto.avocado.lib.AvocadoManager;
import f0.t0;
import f8.C2346a;
import kotlin.jvm.internal.l;
import o5.C3090f;
import s0.C3294f;
import s3.C3305a;
import v3.C3452D;
import v3.C3461e;
import w7.C3593b;
import x3.C3618d;

/* JADX INFO: loaded from: classes2.dex */
public class PolaroidModule extends Camera2Module {
    private static final String TAG = "PolaroidModule";

    public class a extends C3461e {
        @Override // v3.C3461e, V3.InterfaceC1088p
        public final void onReviewCancelClicked() {
            Camera2Module camera2Module = this.f28950a.get();
            if (camera2Module == null || !camera2Module.mKeepCoverView) {
                return;
            }
            camera2Module.cancelFocus(true);
            camera2Module.mKeepCoverView = false;
            camera2Module.getUserEventMgr().enableCameraControls(true);
            camera2Module.restartPreview();
        }

        @Override // v3.C3461e, V3.InterfaceC1088p
        public final void onReviewDoneClicked() {
        }
    }

    public static class b extends C3452D {
        @Override // v3.C3452D, fb.c
        public final boolean d() {
            if (Z.a.f().K() && o.L()) {
                return false;
            }
            return e();
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void appendModuleExternalASD(B3.b bVar) {
        super.appendModuleExternalASD(bVar);
        if (C0998h.N3(this.mCameraManager.getCapabilities())) {
            bVar.a(new C0778f());
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.A0();
        bVar.a(new C0786n());
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module
    public C3461e genCameraAction() {
        return new a(this);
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

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.Camera2Module, fb.InterfaceC2586a
    public C3452D getSuperNightCbImpl() {
        if (this.mSuperNightCbImageImpl == null) {
            this.mSuperNightCbImageImpl = new b(this);
        }
        return this.mSuperNightCbImageImpl;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new v(this);
        }
        return this.mZoomManager;
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean handleCoverViewForNormalCapture() {
        Log.d(TAG, "handleCoverViewForNormalCapture", new Object[0]);
        this.mKeepCoverView = true;
        enableCameraControls(false);
        return true;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isCameraSwitchingDuringZoomingAllowed() {
        return C3294f.t() ? this.mCameraManager.r().f6950a != f.T().F() : super.isCameraSwitchingDuringZoomingAllowed();
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isDolbyVisionPreview() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean isNeedDelaySound() {
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.G6()) {
            return false;
        }
        t0 t0Var = (t0) Z.a.i().v(t0.class);
        StringBuilder sb2 = new StringBuilder("isNeedDelaySound: nightData=");
        sb2.append(t0Var == null ? "null" : t0Var.f21962c);
        Log.d(TAG, sb2.toString(), new Object[0]);
        return (t0Var == null || t0Var.f21962c == null || t0Var.g()) ? false : true;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPrepareRecording() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isPurePreview() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isRecordingPaused() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isZoomEnabled() {
        return true;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    public void notifyFirstFrameArrived(int i10) {
        super.notifyFirstFrameArrived(i10);
        ImagePrinterManger.f13154a.getClass();
        ImagePrinterManger.d();
        Ia.b bVar = ImagePrinterManger.d;
        if (bVar != null) {
            bVar.b(ImagePrinterManger.f13163m);
            bVar.f3739a.getClass();
            AvocadoManager.getInstance().getDeviceInfo(new M(2));
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.android.camera.module.BaseModule
    public void onCoverViewShown() {
        stopFaceDetection(true);
        super.onCoverViewShown();
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void onInactive() {
        ImagePrinterManger.f13154a.getClass();
        super.onInactive();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onNewUriArrived(Uri uri, boolean z4, String str, boolean z7) {
        K moduleCallback = getModuleCallback();
        if (moduleCallback != null && moduleCallback.Fh() && !z7) {
            ImagePrinterManger.f13154a.getClass();
            l.f(uri, "uri");
            if (ImagePrinterManger.e().f2539g.d) {
                ImagePrinterManger.e().f2541i.b = uri;
                Handler handler = ImagePrinterManger.f13166p;
                if (handler != null) {
                    handler.post(new i(uri, 0));
                }
            }
        }
        Log.d(TAG, "onNewUriArrived: title: " + str + ", isPreview: " + z7, new Object[0]);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onOriginJpegReceived(byte[] originData) {
        Bitmap bitmapDecodeByteArray;
        Size sizeL = this.mCameraManager.L();
        if (sizeL == null) {
            Log.d(TAG, "previewSize is null, getPortraitAppBoundSize ", new Object[0]);
            sizeL = C3294f.j();
        }
        Log.d(TAG, C0644w3.j("onOriginJpegReceived TargetSize ", sizeL), new Object[0]);
        ImagePrinterManger.f13154a.getClass();
        l.f(originData, "originData");
        A aE = ImagePrinterManger.e();
        if (aE.f2539g.d) {
            int width = sizeL.getWidth();
            int height = sizeL.getHeight();
            if (originData.length == 0) {
                bitmapDecodeByteArray = null;
            } else {
                BitmapFactory.Options options = new BitmapFactory.Options();
                int i10 = 1;
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeByteArray(originData, 0, originData.length, options);
                int i11 = options.outHeight;
                int i12 = options.outWidth;
                if (i11 > height || i12 > width) {
                    int iRound = Math.round(i11 / height);
                    int iRound2 = Math.round(i12 / width);
                    i10 = iRound < iRound2 ? iRound : iRound2;
                }
                options.inSampleSize = i10;
                options.inJustDecodeBounds = false;
                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(originData, 0, originData.length, options);
            }
            aE.g(bitmapDecodeByteArray);
            Bitmap bitmapDecodeByteArray2 = originData.length == 0 ? null : BitmapFactory.decodeByteArray(originData, 0, originData.length);
            x xVar = aE.f2537c;
            Bitmap bitmapH = bitmapDecodeByteArray2 != null ? C1115e.h(C3294f.k(xVar.f2640a), bitmapDecodeByteArray2) : null;
            xVar.f2643g = bitmapH;
            if (xVar.f2645i && bitmapH != null) {
                ColorSpace colorSpace = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
                l.e(colorSpace, "get(...)");
                C1115e.m(bitmapH, colorSpace);
            }
            aE.f2545m.f2634g = C2346a.c(originData);
            C0833f.b(ImagePrinterManger.f13157g, null, new F1.o(2, null), 3);
        }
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
            c3090fCf.b(d.e);
            c3090fCf.b(d.f1954f0);
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onRenderEngineDestroy() {
        super.onRenderEngineDestroy();
        K k10 = this.mCallback;
        C3090f c3090fCf = k10 != null ? k10.Cf() : null;
        if (c3090fCf != null) {
            c3090fCf.g(d.e);
            c3090fCf.g(d.f1954f0);
        }
    }

    @Override // com.xiaomi.camera.module.PhotoBase, com.android.camera.module.BaseModule
    public void pausePreview() {
        if (this.mCameraManager.N().f6521a.f6684h0 == 2) {
            this.mCameraManager.r().j();
        } else {
            this.mCameraManager.r().j0();
        }
        this.mCameraManager.j(0);
    }

    @Override // com.android.camera.module.Camera2Module
    public void prepareNormalCapture(@Nullable CaptureResult captureResult, @Nullable a1.a aVar) {
        super.prepareNormalCapture(captureResult, aVar);
        A a10 = (A) Z.a.d().a(A.class);
        int shootOrientation = getShootOrientation(((C3305a) this.mAppStateMgr).f28147c);
        x xVar = a10.f2537c;
        xVar.f2640a = shootOrientation;
        xVar.d = true;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public boolean supportEvOverlap() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.b6();
    }

    @Override // com.android.camera.module.Camera2Module
    public void updateBeauty() {
        if (getModuleState().G() == null) {
            getModuleState().p(new C1497p());
        }
        h.X(getModuleState().G(), this.mCameraManager.getCapabilities(), this.mModuleIndex);
        Log.d(TAG, "updateBeauty(): " + getModuleState().G(), new Object[0]);
        this.mCameraManager.N().q(getModuleState().G());
        updateFaceAgeAnalyze();
        C3618d c3618d = this.mFaceAnim;
        if (c3618d != null) {
            c3618d.n(getModuleState().G());
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }
}
