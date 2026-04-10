package com.android.camera.features.mode.doc;

import A.C0581k;
import A.C0591m;
import A.C0644w3;
import A.N;
import A.Q;
import A.R2;
import A.W1;
import A.Z;
import A3.C0671c2;
import Bg.l;
import Ge.a;
import L0.f0;
import N5.C0960i;
import P5.C0998h;
import P5.W0;
import P5.a1;
import P9.o;
import P9.p;
import Ta.d;
import Ua.a;
import V3.InterfaceC1064d;
import Va.c;
import Wb.f;
import Xb.C1112b;
import Xb.C1114d;
import Xb.C1115e;
import android.content.Intent;
import android.graphics.Bitmap;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.util.Pair;
import android.util.Size;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import b0.C1333y;
import ba.h;
import bb.InterfaceC1367a;
import cb.C1435a;
import cb.b;
import com.android.camera.SensorStateManager;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.capture.i;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.K;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.google.android.material.search.k;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.vlog.vv.s;
import com.xiaomi.ocr.sdk.imgprocess.DocumentProcessJNI;
import f0.C2288A;
import ha.C2696a;
import he.C2702a;
import i2.C2748d;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Single;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.Functions;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.function.Consumer;
import l4.C;
import s0.C3290b;
import s3.C3305a;
import s3.InterfaceC3306b;
import v9.C3497a;
import v9.g;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class DocModule extends Camera2Module {
    private static final boolean IS_SAVE_DOC_PREVIEW = f.c("camera.doc.save_preview", false);
    private static final String TAG = "DocModule";
    private final c mDocDecoderFactory;
    private volatile Uri mDocPicUri;
    private a mDocShotData;
    private final d mDocumentManager;
    private volatile boolean mJumpToEdit;

    public DocModule() {
        d dVar = d.f8521g;
        this.mDocumentManager = dVar;
        this.mDocDecoderFactory = new c(dVar);
    }

    @JacocoIgnore(ignore = false, key = "isSupportDocumentMode1", type = 0)
    private void callGalleryDocumentPage(String str, final String str2, K k10) {
        LogK.i(TAG, "callGalleryDocumentPage effect: " + str2);
        final String strJ = C0671c2.p() ? C0671c2.j() : "";
        if (this.mDocPicUri == null) {
            Log.w(TAG, "callGalleryDocumentPage: doc pic deleted, return", new Object[0]);
            return;
        }
        final Uri uriC = Build.VERSION.SDK_INT > 33 ? this.mDocPicUri : C1435a.c(str);
        getActivityOpt().ifPresent(new Consumer() { // from class: j1.g
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Uri uri = uriC;
                String str3 = str2;
                this.f22929a.lambda$callGalleryDocumentPage$23(uri, str3, strJ, (FragmentActivity) obj);
            }
        });
        if (this.mJumpToEdit) {
            k10.yh(M9.c.f5195f);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportDocumentMode1", type = 0)
    private void clearPrevDocPic() {
        Uri uri = this.mDocPicUri;
        if (uri != null) {
            this.mDocPicUri = null;
            l.u(Schedulers.io(), new Z(uri, 22));
        }
    }

    private void dumpPreview(Bitmap bitmap, String str) {
        l.u(Schedulers.io(), new j1.f(this, str, bitmap, 0));
    }

    @Nullable
    private static String getImageNameFromPath(@Nullable String str) {
        if (str != null) {
            return new File(str).getName();
        }
        return null;
    }

    @JacocoIgnore(ignore = false, key = "isSupportDocumentMode1", type = 0)
    private void handleSaveFinishIfNeed(Uri uri, String str) {
        K k10 = this.mCallback;
        if (str == null || k10 == null || k10.isActivityPaused() || !this.mModuleStateMgr.w()) {
            if (uri != null) {
                l.u(Schedulers.io(), new s(uri, 6));
            }
            setNeedWaitSaveFinish(false);
            return;
        }
        LogK.i(TAG, "handleSaveFinishIfNeed title: ".concat(str));
        if (C.n(str)) {
            this.mHandler.removeMessages(61);
            l.u(CameraSchedulers.sMainThreadScheduler, new Hc.a(3));
            this.mDocPicUri = uri;
            callGalleryDocumentPage(C.d(str, FUMediaConstants.IMAGE_FORMAT_JPG), ((C1333y) Z.a.a().v(C1333y.class)).getComponentValue(this.mModuleIndex), this.mCallback);
        }
        setNeedWaitSaveFinish(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$callGalleryDocumentPage$23(Uri uri, String str, String str2, FragmentActivity fragmentActivity) {
        Intent intent = new Intent();
        if (b.a(fragmentActivity)) {
            Log.d("DocModeUtils", "saveDocument: use mediaEditor.", new Object[0]);
            intent.setAction("com.miui.mediaeditor.action.EDIT_DOCUMENT_PHOTO");
            intent.setPackage("com.miui.mediaeditor");
        } else {
            Log.d("DocModeUtils", "saveDocument: use extraPhoto.", new Object[0]);
            intent.setAction("com.miui.extraphoto.action.EDIT_DOCUMENT_PHOTO");
            intent.setPackage("com.miui.extraphoto");
        }
        intent.setFlags(1);
        intent.setData(uri);
        intent.putExtra("com.miui.extraphoto.extra.DOCUMENT_PHOTO_EFFECT", str);
        intent.putExtra("privacyWatermark", str2);
        C1435a.b(fragmentActivity, intent);
        this.mJumpToEdit = C1112b.a(fragmentActivity, intent, 35893);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$clearPrevDocPic$19(Uri uri) {
        q4.d.b(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$dumpPreview$15(String str, Bitmap bitmap) {
        try {
            String strReplace = str.replace("IMG_", "IMG_Preview_");
            Log.i(TAG, "showDocumentPreview mShootOrientation = " + ((C3305a) this.mAppStateMgr).f28159q, new Object[0]);
            InterfaceC3306b interfaceC3306b = this.mAppStateMgr;
            if (((C3305a) interfaceC3306b).f28159q != 0) {
                bitmap = C1115e.i(bitmap, ((C3305a) interfaceC3306b).f28159q, 1.0f, false);
            }
            C1115e.j(bitmap, strReplace);
            MediaScannerConnection.scanFile(Global.getContext(), new String[]{strReplace}, null, null);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleSaveFinishIfNeed$20(Uri uri) {
        q4.d.b(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleSaveFinishIfNeed$22() {
        InterfaceC1064d.impl().ifPresent(new Zc.c(29));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onShutter$0(W0 w02) {
        playSoundNoPreviewThumbnail(w02.f6857f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onTransitionDone$13(K k10) {
        k10.Fb().e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$savePreview$14(o oVar, K k10) {
        k10.L2().p(oVar, null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ CompletableSource lambda$showDocumentPreview$10(float[] fArr, final h hVar, final String str, Pair pair) throws Exception {
        final Bitmap bitmap = (Bitmap) ((Optional) pair.first).orElse(null);
        final float[] fArr2 = (float[]) pair.second;
        Log.d(TAG, "showDocumentPreview: points=" + Arrays.toString(fArr) + ", rotatePoints=" + Arrays.toString(fArr2), new Object[0]);
        if (bitmap != null && fArr2.length == 8) {
            return Completable.fromAction(new Action() { // from class: j1.a
                @Override // io.reactivex.functions.Action
                public final void run() throws Exception {
                    float[] fArr3 = fArr2;
                    this.f22917a.lambda$showDocumentPreview$8(bitmap, fArr3, hVar);
                }
            }).subscribeOn(CameraSchedulers.sMainThreadScheduler).mergeWith(Completable.fromAction(new Action() { // from class: j1.b
                @Override // io.reactivex.functions.Action
                public final void run() throws Exception {
                    this.lambda$showDocumentPreview$9(bitmap, str);
                }
            }).subscribeOn(CameraSchedulers.sImageProcessScheduler));
        }
        Log.d(TAG, "showDocumentPreview: cropImage null or rotatePoints invalid", new Object[0]);
        setNeedWaitSaveFinish(false);
        getModuleCallback().Fb().e();
        return Completable.fromAction(new j1.h()).subscribeOn(CameraSchedulers.sMainThreadScheduler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Optional lambda$showDocumentPreview$2(h hVar, float[] fArr, String str, int i10) throws Exception {
        Bitmap bitmapNativeCropAndEnhanceYUV;
        d dVar = this.mDocumentManager;
        byte[] bArr = hVar.f11475a;
        int i11 = hVar.b;
        int i12 = hVar.f11476c;
        C2702a c2702a = dVar.f8522a.f22393a.get();
        if (c2702a == null) {
            bitmapNativeCropAndEnhanceYUV = null;
        } else {
            C2702a.EnumC0309a enumC0309aA = C2696a.a(str);
            C2702a.c cVarB = C2696a.b(i10);
            synchronized (c2702a.b) {
                bitmapNativeCropAndEnhanceYUV = DocumentProcessJNI.nativeCropAndEnhanceYUV(c2702a.f22483a, bArr, i11, i12, fArr, enumC0309aA.ordinal(), 0, false, cVarB.ordinal());
            }
        }
        return Optional.ofNullable(bitmapNativeCropAndEnhanceYUV);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float[] lambda$showDocumentPreview$3(float[] fArr, h hVar, int i10) throws Exception {
        return this.mDocumentManager.b(hVar.b, hVar.f11476c, i10, fArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showDocumentPreview$5() throws Exception {
        InterfaceC1367a.impl().ifPresent(new a2.d(27));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$showDocumentPreview$6(InterfaceC1367a interfaceC1367a) {
        return shouldPlayTransition();
    }

    private void lambda$showDocumentPreview$7(Bitmap bitmap, float[] fArr, h hVar, InterfaceC1367a interfaceC1367a) {
        interfaceC1367a.wa(bitmap, fArr, new Size(hVar.b, hVar.f11476c), new gd.h(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showDocumentPreview$8(Bitmap bitmap, float[] fArr, h hVar) throws Exception {
        Log.d(TAG, "showDocumentPreview: pending transition", new Object[0]);
        Optional<InterfaceC1367a> optionalFilter = InterfaceC1367a.impl().filter(new f0(this, 2));
        if (optionalFilter.isPresent()) {
            lambda$showDocumentPreview$7(bitmap, fArr, hVar, optionalFilter.get());
        } else {
            onTransitionDone();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showDocumentPreview$9(Bitmap bitmap, String str) throws Exception {
        if (IS_SAVE_DOC_PREVIEW) {
            dumpPreview(bitmap, str);
        }
        savePreview(bitmap, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    public void onTransitionDone() {
        setNeedWaitSaveFinish(false);
        this.mHandler.removeMessages(61);
        InterfaceC1367a.impl().ifPresent(new C2288A(3));
        Optional.ofNullable(getModuleCallback()).ifPresent(new C1527n(25));
        Log.i(TAG, "onTransitionDone", new Object[0]);
    }

    private void savePreview(Bitmap bitmap, String str) {
        R2 r22 = R2.NORMAL;
        byte[] bArrF = C1115e.f(87, bitmap);
        if (bArrF.length < 1) {
            Log.w(TAG, "showDocumentPreview: jpegData is null!", new Object[0]);
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        o oVar = new o(this.mCameraManager.getActualCameraId(), -1, str, System.currentTimeMillis());
        oVar.f7753W = getImageNameFromPath(str);
        oVar.f7734C = true;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.J3()) {
            oVar.a(6, bArrF);
        } else {
            oVar.a(0, bArrF);
        }
        Size size = new Size(width, height);
        Size size2 = new Size(width, height);
        Size size3 = new Size(width, height);
        p pVar = new p();
        pVar.f7806C = "";
        pVar.f7819Q = 87;
        pVar.f7828Z = false;
        pVar.f7830a0 = (byte) 0;
        pVar.f7831b0 = false;
        pVar.f7842i = size;
        pVar.f7844j = size2;
        pVar.f7812I = size3;
        pVar.f7813J = 256;
        pVar.f7861v = ((C3305a) this.mAppStateMgr).f28147c;
        pVar.f7853n0 = r9.d.b();
        oVar.f7788r = pVar;
        oVar.l(EffectController.q().c());
        if (c3593b.B1()) {
            oVar.f7741J = true;
        }
        getModuleCallbackOpt().ifPresent(new C0591m(oVar, 25));
    }

    private boolean shouldPlayTransition() {
        return (C3290b.N() || C3290b.P()) ? false : true;
    }

    private void showDocumentPreview() {
        playCameraSound(0);
        a aVar = this.mDocShotData;
        final float[] fArr = aVar.b;
        final String strB = this.mCameraManager.N().f6521a.b();
        StringBuilder sbI = N.i("showDocumentPreview: savePath=", strB, ", docEffect=");
        final String str = aVar.f8783c;
        sbI.append(str);
        Log.d(TAG, sbI.toString(), new Object[0]);
        final h hVar = this.mDocShotData.f8782a;
        final int iU = C0998h.U(this.mCameraManager.getCapabilities());
        Single.fromCallable(new Callable() { // from class: j1.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f22921a.lambda$showDocumentPreview$2(hVar, fArr, str, iU);
            }
        }).zipWith(Single.fromCallable(new Callable() { // from class: j1.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f22923a.lambda$showDocumentPreview$3(fArr, hVar, iU);
            }
        }), new Q(13)).subscribeOn(CameraSchedulers.sCameraWorkScheduler).flatMapCompletable(new Function() { // from class: j1.e
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                float[] fArr2 = fArr;
                ba.h hVar2 = hVar;
                return this.f22925a.lambda$showDocumentPreview$10(fArr2, hVar2, strB, (Pair) obj);
            }
        }).subscribe(Functions.EMPTY_ACTION, new V2.f(2));
    }

    @Override // com.android.camera.module.Camera2Module
    public void appendPhotoSaveInterceptors(Bb.a aVar) {
        super.appendPhotoSaveInterceptors(aVar);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.m0()) {
            Xa.a aVar2 = new Xa.a(this.mDocumentManager, this.mDocShotData);
            aVar.getClass();
            aVar.f1087a.add(aVar2);
        }
    }

    @Override // com.android.camera.module.Camera2Module
    public void appendPreviewDecoder(ba.d dVar, ba.f fVar, C1114d c1114d) {
        super.appendPreviewDecoder(dVar, fVar, c1114d);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.m0()) {
            dVar.b(this.mDocDecoderFactory, fVar);
            c1114d.a(32);
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void beforeGotoGallery() {
        super.beforeGotoGallery();
        InterfaceC1367a.impl().ifPresent(new g5.c(4));
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase
    @NonNull
    public String generatePhotoTitle() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.L() != 1) {
            return super.generatePhotoTitle();
        }
        String str = "DOCUMENT_PICTURE_" + System.currentTimeMillis();
        blockSnapClickUntilSaveFinish(true);
        return str;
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

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase
    @NonNull
    public R2 getEncodingQuality() {
        return R2.NORMAL;
    }

    @Override // com.android.camera.module.Camera2Module
    public int getPictureFormatSuitableForShot(int i10) {
        return 256;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new C0960i(this);
        }
        return this.mZoomManager;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, V3.R0
    public boolean isBlockSnap() {
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.m0() || this.mDocumentManager.e != null) {
            return super.isBlockSnap();
        }
        Log.i(TAG, "isBlockSnap: document cache preview is null...", new Object[0]);
        return true;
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

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public boolean isZslPreferred() {
        return true;
    }

    @Override // com.xiaomi.camera.module.PhotoBase
    public boolean needASD() {
        return true;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public boolean needFaceDetection() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    @JacocoIgnore(ignore = false, key = "isSupportDocumentMode1", type = 0)
    public void onActivityResult(K k10, int i10, int i11, Intent intent) {
        if (i10 != 35893) {
            return;
        }
        Optional.ofNullable(intent).map(new C2748d(2)).ifPresent(new W1(k10, 20));
        clearPrevDocPic();
        this.mJumpToEdit = false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void onInactive() {
        super.onInactive();
        if (!this.mJumpToEdit) {
            Log.d(TAG, "onInactive: do clearPrevDocPic", new Object[0]);
            clearPrevDocPic();
        }
        this.mDocumentManager.e = null;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoIgnore(ignore = false, key = "isSupportDocumentMode1", type = 0)
    public void onNewUriArrived(Uri uri, boolean z4, String str, boolean z7) {
        if (uri == null || C.t(str)) {
            handleSaveFinishIfNeed(uri, str);
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ boolean onPictureTakenImageConsumed(Image image, TotalCaptureResult totalCaptureResult) {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module
    public void onShutter(W0 w02) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.m0() && this.mDocShotData != null) {
            showDocumentPreview();
            return;
        }
        if (c3593b.e.L() == 1) {
            if (w02.e == null) {
                Log.d(TAG, "onShutter: not Preview thumbnail, normal handle", new Object[0]);
                playSoundNoPreviewThumbnail(w02.f6857f);
                return;
            }
            StringBuilder sb2 = new StringBuilder("onShutter: not preview thumbnail, check ButtonStatus: ");
            C3497a c3497a = w02.e;
            sb2.append(c3497a);
            Log.d(TAG, sb2.toString(), new Object[0]);
            c3497a.a(new Fc.h(6, this, w02), null, ca.d.d);
        }
    }

    @Override // com.android.camera.module.Camera2Module
    public void prepareNormalCapture(@Nullable CaptureResult captureResult, @Nullable a1.a aVar) {
        super.prepareNormalCapture(captureResult, aVar);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.m0()) {
            setNeedWaitSaveFinish(true);
            InterfaceC1367a.impl().ifPresent(new i(28));
            getModuleCallback().Fb().a(c.class);
            Pair<h, float[]> pair = this.mDocumentManager.e;
            this.mDocShotData = new Ua.a((h) pair.first, (float[]) pair.second, ((C1333y) Z.a.a().v(C1333y.class)).getComponentValue(getModuleIndex()), C0671c2.p() ? C0671c2.j() : "");
            Log.d("DocumentManager", C0644w3.i("onShotBegin: increase count to ", this.mDocumentManager.b.incrementAndGet()), new Object[0]);
        }
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "isSupportFaceAEStrategy", type = 2)
    public void setFaceAEStrategy() {
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    public void setFrameAvailable(boolean z4) {
        super.setFrameAvailable(z4);
        SensorStateManager sensorStateManager = (SensorStateManager) Optional.ofNullable(getModuleCallback()).map(new C0581k(22)).orElse(null);
        if (sensorStateManager != null && z4 && com.android.camera.data.data.o.D()) {
            l.u(CameraSchedulers.sMainThreadScheduler, new k(sensorStateManager, 13));
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean supportEvOverlap() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public void trackModeCustomInfo(g gVar) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "M_capture_";
        Ib.g gVar2 = new Ib.g();
        gVar2.f3742a = new LinkedHashMap();
        gVar2.b = new LinkedHashMap();
        gVar2.e = new LinkedHashMap();
        iVar.b = gVar2;
        iVar.a(gVar);
        iVar.a(new Q4.c(this.mIsShowLyingDirectHintStatus, this.mModuleStateMgr.t(), gVar.b, isHeicPreferred(), this.mLoadStreamSizeBase.f28981D, C0998h.S3(this.mCameraManager.getCapabilities()), gVar.f29234h, C0998h.U3(this.mCameraManager.getCapabilities()), getModuleState().l()));
        iVar.d();
        if (gVar.b) {
            G4.a.f("burst_shot", Integer.valueOf(gVar.f29230a), null, "icon");
        }
        trackBeautyInfo(gVar.f29230a, this.mCameraManager.x0(), gVar.f29233g, gVar.f29235i);
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    @Override // com.android.camera.module.Camera2Module
    public void updateEnablePreviewThumbnail(boolean z4) {
        setEnabledPreviewThumbnail(false);
        getModuleCallbackOpt().ifPresent(new com.android.camera.features.mode.capture.f(24));
    }
}
