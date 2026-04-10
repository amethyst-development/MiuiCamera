package com.android.camera.module.video;

import A.B2;
import A.C0535a3;
import A.C0644w3;
import A.N2;
import A.O;
import A.W;
import A.X;
import A.b4;
import C3.C0784l;
import C3.M;
import C3.d0;
import C3.e0;
import C3.f0;
import Ge.a;
import P5.C0996g;
import P5.C0998h;
import S3.g;
import V3.InterfaceC1093s;
import android.app.Application;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.CamcorderProfile;
import android.net.Uri;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.util.Range;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b0.C1292d;
import b0.C1311m0;
import b0.E0;
import b0.U;
import com.android.camera.R;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.K;
import com.android.camera.module.VideoBase;
import com.android.camera.module.VideoModule;
import com.android.camera.module.video.j;
import com.android.camera.ui.lut.b;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.renderengine.log.LogRE;
import f0.n0;
import j3.C2791b;
import j4.C2792a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import o5.C3090f;
import s3.C3305a;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class ProVideoModule extends VideoModule implements InterfaceC1093s {
    public static final double REAL_CINEMATIC_RATIO = 2.4d;
    private R3.a mManuallyAutoETManager;
    private R3.b mManuallyAutoFocusManager;
    private R3.c mManuallyAutoISOManager;
    private R3.d mManuallyAutoWbManager;
    protected final h mComputeRenderController = new h();
    protected n0 mComponentRunningVideoLogLut = (n0) Z.a.i().v(n0.class);
    protected int mSelectPosition = 0;

    private VideoBase.e getTagsListener(VideoBase.e eVar) {
        return new V2.b(this, eVar);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    private void importFile(Uri uri) {
        String str;
        boolean zC;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        n0 n0Var = this.mComponentRunningVideoLogLut;
        int moduleIndex = getModuleIndex();
        if (n0Var.isSupportMode(moduleIndex)) {
            if (n0Var.f21904a == null) {
                n0Var.i(moduleIndex);
            }
            n0Var.f21904a.getClass();
            str = com.android.camera.ui.lut.a.f16946c;
        } else {
            str = "";
        }
        boolean z4 = true;
        com.android.camera.ui.lut.b bVar = new com.android.camera.ui.lut.b(str, true);
        String name = new File(updateExternalFiles(new File(uri.getPath()).getAbsolutePath())).getName();
        String strSubstring = name.substring(name.lastIndexOf("."));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(new File(bVar.b).getAbsolutePath());
        File file = new File(W.h(sb2, File.separator, name));
        try {
            parcelFileDescriptorOpenFileDescriptor = Global.getContext().getContentResolver().openFileDescriptor(uri, "r");
            try {
                fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    fileOutputStream = new FileOutputStream(file);
                } finally {
                }
            } finally {
            }
        } catch (IOException e) {
            showFailedToast(R.string.gaf);
            Log.e(this.TAG, X.h(e, new StringBuilder("importFile: ")), new Object[0]);
            z4 = false;
        }
        try {
            file.setReadOnly();
            Ae.b.g(fileInputStream, fileOutputStream, 8192);
            fileOutputStream.close();
            fileInputStream.close();
            parcelFileDescriptorOpenFileDescriptor.close();
            bVar.c(bVar.b);
            if (z4) {
                n0 n0Var2 = this.mComponentRunningVideoLogLut;
                int i10 = this.mModuleIndex;
                if (n0Var2.isSupportMode(i10)) {
                    if (n0Var2.f21904a == null) {
                        n0Var2.i(i10);
                    }
                    zC = n0Var2.f21904a.c(bVar);
                } else {
                    zC = false;
                }
                if (zC) {
                    showFailedToast(R.string.gac);
                    bVar.b();
                    z4 = false;
                }
            }
            if (z4 && !updateCubeThumb(bVar, strSubstring)) {
                showFailedToast(R.string.gaf);
                bVar.b();
                z4 = false;
            }
            if (z4) {
                com.android.camera.ui.lut.a aVar = this.mComponentRunningVideoLogLut.f21904a;
                if (aVar != null) {
                    aVar.add(bVar);
                }
                this.mSelectPosition = 2;
                trackLogLutClick("import_text_success");
            } else {
                this.mSelectPosition = 0;
                trackLogLutClick("import_text_fail");
            }
            setProVideoLogLut(this.mSelectPosition);
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getTagsListener$0(VideoBase.e eVar, List list) {
        if (eVar != null) {
            list.add(new C2791b.a("com.xiaomi.pro_video", null, C2791b.b(this.mUserRecordSetting.f15722z)));
            eVar.a(list);
        }
    }

    private void setLogLut(n0 n0Var) {
        String str;
        int iG = n0Var.g();
        com.android.camera.ui.lut.a aVarH = n0Var.h(this.mModuleIndex);
        int size = aVarH.getList().size();
        if (iG < 0 || iG >= size) {
            Log.d(this.TAG, B2.e(iG, size, "setProVideoLogLut index is ", ", but mVideoLogLutWorkSpace is "), new Object[0]);
            return;
        }
        String str2 = null;
        if (iG == 0) {
            EffectController.q().N(null, null);
            EffectController.q().L(P0.d.f6479w);
            return;
        }
        int i10 = com.android.camera.ui.lut.a.f16945a;
        if (iG >= size - i10) {
            EffectController.q().L(P0.d.b(1, ((P0.d) com.android.camera.ui.lut.a.e().get((i10 - size) + iG)).e));
            return;
        }
        com.android.camera.ui.lut.b bVarD = aVarH.d(iG);
        if (bVarD == null || bVarD.d == null) {
            str = null;
        } else {
            str2 = bVarD.b + File.separator;
            str = bVarD.d.f16951f;
        }
        EffectController.q().N(str2, str);
    }

    private void setProVideoLogLut(int i10) {
        this.mComponentRunningVideoLogLut.j(i10);
        V3.B.impl().ifPresent(new com.android.camera.fragment.s(12, (byte) 0));
    }

    private void showFailedToast(int i10) {
        b4.c(Global.getContext(), i10, false);
    }

    private void trackLogLutClick(String str) {
        G4.a.a(str, "click", null);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:18:0x0066 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x006c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:48:0x0036 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008e  */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v9, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean updateCubeThumb(com.android.camera.ui.lut.b bVar, String str) throws Throwable {
        ?? r72;
        ?? r12;
        StringBuilder sb2;
        b.a aVar = bVar.d;
        String str2 = aVar.e;
        String str3 = bVar.b;
        ?? r22 = 0;
        if (str2 != null) {
            String strG = androidx.concurrent.futures.a.g(str3, "/");
            EffectController effectControllerQ = EffectController.q();
            String str4 = aVar.f16951f;
            effectControllerQ.getClass();
            Se.a aVar2 = new Se.a();
            aVar2.b = 0;
            String strG2 = androidx.concurrent.futures.a.g(strG, str4);
            ?? file = new File(androidx.concurrent.futures.a.g(strG2, str));
            if (file.exists()) {
                try {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new FileReader((File) file));
                        try {
                            sb2 = new StringBuilder();
                        } catch (Throwable th2) {
                            th = th2;
                            file = 0;
                        }
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb2.append("\n");
                            sb2.append(line);
                            try {
                                bufferedReader.close();
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                            }
                            throw th;
                        }
                        file = aVar2.c(sb2.toString());
                        ?? D10 = file;
                        if (file != 0) {
                            try {
                                D10 = aVar2.d(strG2);
                            } catch (Throwable th4) {
                                th = th4;
                                bufferedReader.close();
                                throw th;
                            }
                        }
                        bufferedReader.close();
                        r72 = D10;
                    } catch (IOException e) {
                        e = e;
                        file = 0;
                        Log.e("CubeToBitmap", X.h(e, new StringBuilder("uploadFile: ")), new Object[0]);
                        r72 = file;
                        r12 = r72;
                        if (r12 != 0) {
                        }
                        r22 = r12;
                        aVar.d = W.h(androidx.constraintlayout.core.a.g(str3), aVar.f16951f, FUMediaConstants.IMAGE_FORMAT_PNG);
                        return r22;
                    }
                } catch (IOException e2) {
                    e = e2;
                    Log.e("CubeToBitmap", X.h(e, new StringBuilder("uploadFile: ")), new Object[0]);
                    r72 = file;
                    r12 = r72;
                    if (r12 != 0) {
                    }
                    r22 = r12;
                    aVar.d = W.h(androidx.constraintlayout.core.a.g(str3), aVar.f16951f, FUMediaConstants.IMAGE_FORMAT_PNG);
                    return r22;
                }
                r12 = r72;
            } else {
                r12 = 0;
            }
            if (r12 != 0) {
                String strG3 = B2.g(strG, str4, FUMediaConstants.IMAGE_FORMAT_PNG);
                Application application = Global.getApplication();
                String str5 = U0.b.f8729a;
                Resources resources = application.getResources();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = false;
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, R.drawable.log_color_effect_none, options);
                effectControllerQ.f12946o = bitmapDecodeResource;
                effectControllerQ.f12947p = bitmapDecodeResource;
                if (effectControllerQ.f12933E == null) {
                    effectControllerQ.f12933E = new Ie.b(Global.getApplication(), "EffectController");
                }
                Ie.b bVar2 = effectControllerQ.f12933E;
                P0.b bVar3 = new P0.b(0, effectControllerQ, bVar2, B2.g(strG, str4, "_lut.png"), strG3);
                Ge.k kVar = bVar2.b;
                if (kVar == null) {
                    LogRE.w("PictureRenderEngine", "postToGL: GL thread is null");
                } else {
                    Handler handler = kVar.b;
                    if (handler != null) {
                        handler.post(bVar3);
                    }
                }
            }
            r22 = r12;
        }
        aVar.d = W.h(androidx.constraintlayout.core.a.g(str3), aVar.f16951f, FUMediaConstants.IMAGE_FORMAT_PNG);
        return r22;
    }

    private String updateExternalFiles(String str) {
        return str.replaceFirst("external_files", "storage/emulated/0");
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void appendModuleExternalASD(B3.b bVar) {
        super.appendModuleExternalASD(bVar);
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.t1()) {
            bVar.a(new M());
        }
        if (((C1311m0) Z.a.a().v(C1311m0.class)).f21857d0) {
            bVar.a(new C0784l(getApertureManager()));
        }
        bVar.a(new d0(getManuallyAutoWbManager()));
        bVar.a(new e0(getManuallyAutoETManager()));
        bVar.a(new f0(getManuallyAutoISOManager()));
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public void applyTags(@NonNull VideoBase.e eVar) {
        super.applyTags(getTagsListener(eVar));
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canDragOutSuspendButton() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkDragBurstEnable(float f10, float f11, boolean z4) {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkSnapClickValid() {
        return true;
    }

    public void destroyComputeRender() {
        K k10 = this.mCallback;
        C3090f c3090fCf = k10 != null ? k10.Cf() : null;
        if (c3090fCf != null) {
            this.mComputeRenderController.a(c3090fCf);
        }
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule
    public void enterAutoHibernation() {
        super.enterAutoHibernation();
        String str = j.f15768h;
        j.b.f15774a.b();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void exitAutoHibernation() {
        if (((C3305a) this.mAppStateMgr).f28148f) {
            String str = j.f15768h;
            j.b.f15774a.c();
        }
        super.exitAutoHibernation();
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getCaptureStartTime() {
        return -1L;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule
    @NonNull
    public a.j getColorSpaceDescriptionInner() {
        return getVideoModuleColorSpace();
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, com.android.camera.module.J, F3.r.b
    public int getFocusMode() {
        return C0535a3.q(com.android.camera.data.data.j.k());
    }

    public R3.a getManuallyAutoETManager() {
        if (this.mManuallyAutoETManager == null) {
            this.mManuallyAutoETManager = new R3.i(this);
        }
        return this.mManuallyAutoETManager;
    }

    public R3.b getManuallyAutoFocusManager() {
        if (this.mManuallyAutoFocusManager == null) {
            this.mManuallyAutoFocusManager = new R3.j(this);
        }
        return this.mManuallyAutoFocusManager;
    }

    public R3.c getManuallyAutoISOManager() {
        if (this.mManuallyAutoISOManager == null) {
            this.mManuallyAutoISOManager = new R3.m(this);
        }
        return this.mManuallyAutoISOManager;
    }

    public R3.d getManuallyAutoWbManager() {
        if (this.mManuallyAutoWbManager == null) {
            this.mManuallyAutoWbManager = new R3.q(this);
        }
        return this.mManuallyAutoWbManager;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new N5.x(this);
        }
        return this.mZoomManager;
    }

    public void initComputeRender() {
        C3090f c3090fCf = this.mCallback.Cf();
        if (c3090fCf != null) {
            this.mComputeRenderController.b(c3090fCf, this.mModuleIndex);
        }
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule
    public void initializePreferences() {
        super.initializePreferences();
        updatePreferenceTrampoline(2);
        updatePreferenceTrampoline(X.j.f9985c);
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isCameraSwitchingDuringZoomingAllowed() {
        return true;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isDownCapturing() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule
    public boolean isEnableScreenShot(boolean z4) {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        boolean z7 = true;
        if (!C0998h.l3(capabilities)) {
            return true;
        }
        if (Z.a.f().g("pref_video_capture_repeating", false)) {
            return false;
        }
        boolean zF = this.mUserRecordSetting.f(this.mCameraManager.getActualCameraId());
        if ((!C0998h.Z2(capabilities) || !z4) && !com.android.camera.data.data.v.r(this.mModuleIndex)) {
            z7 = zF;
        }
        Log.d(this.TAG, O.b("isEnableScreenShot: ", z7), new Object[0]);
        return z7;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    @JacocoIgnore(ignore = false, key = "isSupportPureSurfaceView", type = 0)
    public boolean isPurePreview() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.i4() && com.android.camera.data.data.h.t0() && !this.mModuleStateMgr.isDeparted();
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.O2()) {
            C2792a.h(true);
        }
        getManuallyAutoWbManager().m();
        getManuallyAutoFocusManager().m();
        getManuallyAutoETManager().m();
        getManuallyAutoISOManager().m();
        n0 n0Var = (n0) Z.a.i().v(n0.class);
        if (n0Var.isSwitchOn(this.mModuleIndex)) {
            setLogLut(n0Var);
        }
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public void onActivityResult(K k10, int i10, int i11, Intent intent) {
        if (i10 != 35895) {
            return;
        }
        if (intent != null) {
            Uri data = intent.getData();
            Log.d(this.TAG, N2.d(data, "onActivityResult: uri"), new Object[0]);
            if (data != null) {
                importFile(data);
            }
        } else {
            int iG = this.mComponentRunningVideoLogLut.g();
            this.mSelectPosition = iG;
            setProVideoLogLut(iG);
        }
        this.mComponentRunningVideoLogLut.b = true;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onDoubleTap(MotionEvent motionEvent) {
        if (((E0) Z.a.a().v(E0.class)).a()) {
            return super.onDoubleTap(motionEvent);
        }
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ void onFocusSnapCanceled() {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void onInactive() {
        super.onInactive();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.O2()) {
            C2792a.h(false);
        }
        h hVar = this.mComputeRenderController;
        if (hVar != null) {
            synchronized (hVar) {
                try {
                    Ge.f fVar = hVar.b;
                    if (fVar != null) {
                        fVar.d();
                    }
                } finally {
                }
            }
        }
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule
    public void onRenderEngineCreate() {
        super.onRenderEngineCreate();
        K k10 = this.mCallback;
        C3090f c3090fCf = k10 != null ? k10.Cf() : null;
        if (c3090fCf != null) {
            h hVar = this.mComputeRenderController;
            if (hVar != null) {
                hVar.b(c3090fCf, this.mModuleIndex);
            }
            float[] fArrS = com.android.camera.data.data.h.s(getModuleIndex(), this.mCameraManager.getCapabilities());
            int length = fArrS.length;
            De.d dVar = De.d.f1944Y;
            if (length != 0) {
                c3090fCf.k(dVar, new Fe.k(fArrS[0], fArrS[1]));
            } else {
                c3090fCf.k(dVar, null);
            }
            c3090fCf.k(De.d.f1945Z, null);
            c3090fCf.b(De.d.e);
        }
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onRenderEngineDestroy() {
        super.onRenderEngineDestroy();
        K k10 = this.mCallback;
        C3090f c3090fCf = k10 != null ? k10.Cf() : null;
        if (c3090fCf != null) {
            h hVar = this.mComputeRenderController;
            if (hVar != null) {
                hVar.a(c3090fCf);
            }
            c3090fCf.u(De.d.f1944Y);
            c3090fCf.u(De.d.f1945Z);
            c3090fCf.g(De.d.e);
        }
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonFocus(boolean z4, int i10) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onShutterDragging() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public /* bridge */ /* synthetic */ void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, S3.a
    public void registerProtocol() {
        g.a.f8386a.a(InterfaceC1093s.class, this);
        super.registerProtocol();
    }

    @Override // com.android.camera.module.VideoModule
    public void releaseResources() {
        super.releaseResources();
    }

    @Override // com.android.camera.module.BaseModule, V3.I
    public void resetEvValue(boolean z4) {
        if (isDeviceAndModuleAlive()) {
            this.mCameraManager.N().E(z4 ? 0 : this.mCameraManager.S());
            this.mCameraManager.N().i(false);
            com.android.camera.data.data.j.g0();
            updatePreferenceInWorkThread(new int[0]);
        }
    }

    @Override // V3.InterfaceC1093s
    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public void setGainValue(float f10) {
        ((C1292d) Z.a.a().v(C1292d.class)).getClass();
        C1292d.k();
        String strValueOf = String.valueOf(f10);
        if (C2792a.c()) {
            C2792a.i(strValueOf);
        }
    }

    @Override // com.android.camera.module.VideoModule
    public void startCameraSession(boolean z4) {
        super.startCameraSession(z4);
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public boolean supportEvOverlap() {
        return false;
    }

    public boolean supportRealCinematicRatio() {
        return ((U) Z.a.a().v(U.class)).getComponentValue(this.mModuleIndex).equals("2.39x1_new");
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, S3.a
    public void unRegisterProtocol() {
        g.a.f8386a.b(InterfaceC1093s.class, this);
        super.unRegisterProtocol();
    }

    @Override // com.android.camera.module.VideoModule
    public void updateExposureTime() {
        super.updateExposureTime();
        if (C3594c.f29863i) {
            updateFpsRange();
        }
    }

    @Override // com.android.camera.module.VideoModule
    public void updateFilter() {
        n0 n0Var = (n0) Z.a.i().v(n0.class);
        if (n0Var.isSwitchOn(this.mModuleIndex)) {
            setLogLut(n0Var);
        } else {
            super.updateFilter();
        }
    }

    @Override // com.android.camera.module.VideoModule
    public void updateFpsRange() {
        if (isDeviceAndModuleAlive()) {
            if (this.mUserRecordSetting.f(this.mCameraManager.r().f6950a)) {
                this.mCameraManager.N().J(this.mUserRecordSetting.f15703g);
                this.mCameraManager.N().d0(this.mUserRecordSetting.f15703g);
                return;
            }
            if (!C3594c.f29863i || !isPurePreview()) {
                this.mCameraManager.P();
                return;
            }
            int i10 = D.i(this.mCameraManager.r().f6950a);
            Log.d(this.TAG, C0644w3.i("updateFpsRange for PurePreview: videoFpsValue = ", i10), new Object[0]);
            if (i10 == 0) {
                i10 = 30;
            }
            Range<Integer> range = new Range<>(Integer.valueOf(i10), Integer.valueOf(i10));
            this.mCameraManager.N().J(range);
            this.mCameraManager.N().d0(range);
        }
    }

    @Override // com.android.camera.module.VideoModule
    public void updatePictureAndPreviewSize() {
        CamcorderProfile camcorderProfile = this.mUserRecordSetting.f15706j;
        double d = ((double) camcorderProfile.videoFrameWidth) / ((double) camcorderProfile.videoFrameHeight);
        if (supportRealCinematicRatio()) {
            CamcorderProfile camcorderProfile2 = this.mUserRecordSetting.f15706j;
            camcorderProfile2.videoFrameHeight = (int) (((double) camcorderProfile2.videoFrameWidth) / 2.4d);
            d = 2.4d;
        }
        updateVideoSize(d);
        updatePictureSize(d, this.mUserRecordSetting.f15701c);
        updatePreviewSize(d, this.mUserRecordSetting.f15701c);
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }
}
