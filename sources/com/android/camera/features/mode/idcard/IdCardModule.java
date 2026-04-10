package com.android.camera.features.mode.idcard;

import A.RunnableC0609p2;
import A.W3;
import A3.C0671c2;
import A3.C0729t1;
import A3.J;
import Ge.a;
import M9.c;
import N5.C0960i;
import N9.d;
import P5.C0998h;
import S3.g;
import V3.InterfaceC1064d;
import V3.InterfaceC1108z0;
import Xb.C1112b;
import Xe.k;
import Z.a;
import android.app.Activity;
import android.content.Intent;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import cb.C1435a;
import cb.b;
import com.android.camera.data.data.o;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.K;
import com.android.camera2.compat.theme.custom.mm.top.C1638v;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.xiaomi.camera.rx.CameraSchedulers;
import gd.i;
import i2.C2748d;
import io.reactivex.schedulers.Schedulers;
import j0.C2784a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import kb.InterfaceC2845a;
import kotlin.jvm.internal.l;
import l4.C;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class IdCardModule extends Camera2Module {
    private static final String TAG = "IdCardModule";
    private final String[] mIDCardPaths = new String[2];
    private final Uri[] mIDCardUris = new Uri[2];
    private volatile boolean mJumpToEdit;

    /* JADX DEBUG: Multi-variable search result rejected for r11v0, resolved type: com.android.camera.module.K */
    /* JADX WARN: Multi-variable type inference failed */
    private void callGalleryIDCardPage(String[] array, K k10) {
        List listT;
        LogK.i(TAG, "callGalleryIDCardPage");
        String strJ = C0671c2.p() ? C0671c2.j() : "";
        Uri[] uriArr = this.mIDCardUris;
        l.f(uriArr, "<this>");
        for (Uri uri : uriArr) {
            if (uri == null) {
                Log.w(TAG, "callGalleryIDCardPage: id card pics deleted, return", new Object[0]);
                return;
            }
        }
        int i10 = a.i().f21950q;
        if (i10 == 0) {
            i10 = 186;
        }
        if (Build.VERSION.SDK_INT > 33) {
            Uri[] array2 = this.mIDCardUris;
            l.f(array2, "array");
            listT = k.T(array2);
        } else {
            l.f(array, "array");
            ArrayList arrayList = new ArrayList(array.length);
            for (String str : array) {
                arrayList.add(C1435a.c(str));
            }
            listT = arrayList;
        }
        if (k10 != 0) {
            Activity activity = (Activity) k10;
            ArrayList<? extends Parcelable> arrayList2 = (ArrayList) listT;
            Intent intent = new Intent();
            if (b.a(activity)) {
                Log.d("DocModeUtils", "saveIDCard: use mediaEditor.", new Object[0]);
                intent.setAction("com.miui.mediaeditor.action.EDIT_IDCARD_PHOTO");
                intent.setPackage("com.miui.mediaeditor");
            } else {
                Log.d("DocModeUtils", "saveIDCard: use extraPhoto.", new Object[0]);
                intent.setAction("com.miui.extraphoto.action.EDIT_IDCARD_PHOTO");
                intent.setPackage("com.miui.extraphoto");
            }
            intent.putExtra("volumeKey", o.y(false));
            intent.setFlags(1);
            intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList2);
            intent.putExtra("privacyWatermark", strJ);
            C1435a.b(activity, intent);
            this.mJumpToEdit = C1112b.a(activity, intent, 35893);
            Log.d(TAG, "callGalleryIDCardPage: saveIDCard result is " + this.mJumpToEdit, new Object[0]);
        }
        k10.yh(c.f5195f);
        ((C2784a.C0314a) a.h()).b.Y(i10);
        this.mHandler.post(new d(this, i10));
    }

    @JacocoForceIgnore
    private boolean checkHandleSaveFinish(K k10, Uri uri, String str) {
        if (k10 != null && !k10.isActivityPaused() && this.mModuleStateMgr.w()) {
            return str != null;
        }
        if (uri != null) {
            Bg.l.u(Schedulers.io(), new i(uri, 7));
        }
        return false;
    }

    private void clearPrevPictures() {
        Uri[] uriArr = this.mIDCardUris;
        Uri uri = uriArr[0];
        Uri uri2 = uriArr[1];
        Arrays.fill(uriArr, (Object) null);
        Bg.l.u(Schedulers.io(), new I.a(12, uri, uri2));
    }

    private void handleSaveFinishIfNeed(Uri uri, String str) {
        setNeedWaitSaveFinish(false);
        if (checkHandleSaveFinish(this.mCallback, uri, str)) {
            LogK.i(TAG, "handleSaveFinishIfNeed title: " + str);
            this.mHandler.removeMessages(61);
            if (C.o(str)) {
                String strD = C.d(str, FUMediaConstants.IMAGE_FORMAT_JPG);
                if (C.p(str)) {
                    if (this.mIDCardUris[0] != null) {
                        clearPrevPictures();
                    }
                    this.mIDCardPaths[0] = strD;
                    this.mIDCardUris[0] = uri;
                    Bg.l.u(CameraSchedulers.sMainThreadScheduler, new Wc.c(5));
                    return;
                }
                Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0609p2(5));
                String[] strArr = this.mIDCardPaths;
                strArr[1] = strD;
                this.mIDCardUris[1] = uri;
                callGalleryIDCardPage(strArr, this.mCallback);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$callGalleryIDCardPage$7(int i10, InterfaceC1108z0 interfaceC1108z0) {
        interfaceC1108z0.N6(i10);
        lockScreenOrientation(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$callGalleryIDCardPage$8(int i10) {
        InterfaceC1108z0.impl().ifPresent(new J(this, i10, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$checkHandleSaveFinish$3(Uri uri) {
        q4.d.b(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$clearPrevPictures$1(Uri uri, Uri uri2) {
        q4.d.b(uri, uri2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$generatePhotoTitle$0(InterfaceC2845a interfaceC2845a) {
        String str = interfaceC2845a.Dd() + "_" + System.currentTimeMillis();
        blockSnapClickUntilSaveFinish(str.equals("ID_CARD_PICTURE_2"));
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$handleSaveFinishIfNeed$4() {
        g.a.f8386a.d(InterfaceC2845a.class).ifPresent(new C1638v(11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleSaveFinishIfNeed$6() {
        InterfaceC1064d.impl().ifPresent(new C1527n(27));
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:android.net.Uri:0x0000: IGET (r1v0 A.W3) A[WRAPPED] A.W3.a android.net.Uri) == (r0v0 android.net.Uri)) ? true : false */
    private static boolean lambda$notifyGalleryContainerManager$2(Uri uri, W3 w32) {
        return w32.f187a == uri;
    }

    private void notifyGalleryContainerManager(Uri uri) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.t0();
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase
    @NonNull
    public String generatePhotoTitle() {
        return (String) g.a.f8386a.d(InterfaceC2845a.class).map(new C0729t1(this, 4)).orElse(super.generatePhotoTitle());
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
    public int getJpegRotation() {
        return getDisplayRotation() == 270 ? 180 : 0;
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

    @Override // com.android.camera.module.BaseModule
    public boolean ignoreKeyEvent() {
        return super.ignoreKeyEvent() || !((Boolean) g.a.f8386a.d(InterfaceC2845a.class).map(new u2.d(1)).orElse(Boolean.FALSE)).booleanValue();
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

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public boolean isZoomEnabled() {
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
    public void onActivityResult(K k10, int i10, int i11, Intent intent) {
        if (i10 != 35893) {
            return;
        }
        Uri uri = (Uri) Optional.ofNullable(intent).map(new C2748d(2)).orElse(null);
        if (uri != null) {
            k10.H9(uri, true);
        }
        clearPrevPictures();
        this.mJumpToEdit = false;
        notifyGalleryContainerManager(uri);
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
        if (this.mJumpToEdit) {
            return;
        }
        Log.d(TAG, "onInactive: do clearPrevPictures", new Object[0]);
        clearPrevPictures();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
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
    @JacocoIgnore(ignore = false, key = "isSupportFaceAEStrategy", type = 2)
    public void setFaceAEStrategy() {
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean supportEvOverlap() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public void trackModeCustomInfo(v9.g gVar) {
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
        K k10 = this.mCallback;
        if (k10 != null) {
            k10.Eg(false);
        }
    }
}
