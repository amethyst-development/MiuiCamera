package com.android.camera.features.mode.cinemaster;

import A.C0534a2;
import A.C0535a3;
import A.C0589l2;
import A.C0593m1;
import A.C0644w3;
import A.O;
import A.RunnableC0615q3;
import A.U3;
import A.W;
import A3.C0688h;
import A3.H0;
import A3.J;
import C3.C0784l;
import C3.M;
import C3.d0;
import C3.e0;
import C3.f0;
import Eg.V;
import Ge.a;
import N5.C0955d;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import R3.b;
import R3.c;
import R3.d;
import R3.m;
import S3.g;
import V3.InterfaceC1070g;
import V3.InterfaceC1093s;
import V3.InterfaceC1097u;
import V3.j1;
import android.content.Intent;
import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import b0.A0;
import b0.C1292d;
import b0.C1311m0;
import com.android.camera.data.data.v;
import com.android.camera.features.mode.capture.j;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.K;
import com.android.camera.module.VideoBase;
import com.android.camera.module.VideoModule;
import com.android.camera.module.video.D;
import com.android.camera.module.video.h;
import com.android.camera.module.video.j;
import com.android.camera.module.video.k;
import com.android.camera2.compat.theme.custom.mm.top.C1615j;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.microfilm.vlog.vv.s;
import d3.i;
import e0.q;
import f0.s0;
import j3.C2791b;
import j4.C2792a;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import o5.C3090f;
import s0.C3290b;
import s3.C3305a;
import w7.C3593b;
import w7.C3594c;
import y9.g;

/* JADX INFO: loaded from: classes2.dex */
public class CinemasterModule extends VideoModule implements InterfaceC1093s {
    public static final int HANDLE_CAST_MSG_TIMEOUT = 1000;
    private static final int STATE_DELAY_TIME = 200;
    private static final int WIFI_DISCONNECT_TIMEOUT = 3000;
    private ConnectivityManager mConnectivityManager;
    private R3.a mManuallyAutoETManager;
    private b mManuallyAutoFocusManager;
    private c mManuallyAutoISOManager;
    private d mManuallyAutoWbManager;
    private g mStreamMetadata;
    private ConnectivityManager.NetworkCallback mWiFiStateCallback;
    private final h mComputeRenderController = new h();
    private final Object mStreamMetadataLock = new Object();
    private int mNextRecordUpdateTime = 40;
    private final Runnable mStopTask = new s(this, 3);
    private final Runnable mSendStreamMetadataTask = new U3(this, 18);

    public class a extends ConnectivityManager.NetworkCallback {
        public a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(@NonNull Network network) {
            CinemasterModule cinemasterModule = CinemasterModule.this;
            Log.d(((VideoBase) cinemasterModule).TAG, "WiFi connection onAvailable: ", new Object[0]);
            if (((BaseModule) cinemasterModule).mHandler.hasCallbacks(cinemasterModule.mStopTask)) {
                ((BaseModule) cinemasterModule).mHandler.removeCallbacks(cinemasterModule.mStopTask);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(@NonNull Network network) {
            CinemasterModule cinemasterModule = CinemasterModule.this;
            Log.d(((VideoBase) cinemasterModule).TAG, "WiFi connection lost: " + network, new Object[0]);
            ((BaseModule) cinemasterModule).mHandler.postDelayed(cinemasterModule.mStopTask, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            s0.f21930K = true;
        }
    }

    private VideoBase.e getTagsListener(VideoBase.e eVar) {
        return new k(4, this, eVar);
    }

    private void initStreamMetadata() {
        synchronized (this.mStreamMetadataLock) {
            this.mStreamMetadata = new g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getTagsListener$6(VideoBase.e eVar, List list) {
        if (eVar != null) {
            list.add(new C2791b.a("com.xiaomi.cinemaster", null, C2791b.b(this.mUserRecordSetting.f15722z)));
            eVar.a(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$new$10() {
        boolean zIsRecording = isRecording();
        int i10 = this.mUserRecordSetting.b;
        int i11 = D.i(getActualCameraId());
        String str = this.TAG;
        StringBuilder sbB = C0589l2.b(i10, i11, "sendStreamMetadata: quality = ", ", fps = ", ",recording = ");
        sbB.append(zIsRecording);
        Log.d(str, sbB.toString(), new Object[0]);
        synchronized (this.mStreamMetadataLock) {
            try {
                g gVar = this.mStreamMetadata;
                if (gVar != null) {
                    gVar.d = zIsRecording;
                    gVar.b(i10, i11);
                    sendStreamMetadata(this.mStreamMetadata);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$8(j1 j1Var) {
        if (j1Var.isShowing()) {
            j1Var.dismiss(4, 6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$9() {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        j1.impl().ifPresent(new j(28));
        InterfaceC1097u.impl().ifPresent(new i(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$onBackPressed$7(InterfaceC1097u interfaceC1097u) {
        if (interfaceC1097u.handleExitRequest(false)) {
            return Boolean.TRUE;
        }
        if (!interfaceC1097u.isBottomShow()) {
            return Boolean.valueOf(interfaceC1097u.hideGuide());
        }
        interfaceC1097u.hidePopupBottom();
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCineMonitorStateChanged$4(Bundle bundle) {
        int i10 = 2;
        String str = nb.h.f26751a;
        int i11 = bundle.getInt("com.xiaomi.camera.rcs.sessionState", -1);
        String string = bundle.getString("session_client_url");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        InterfaceC1097u.impl().ifPresent(new J(string, i11 == 2 ? 1 : 0, i10));
        updateAutoHibernationState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$setVideoCastStateImpl$5(InterfaceC1097u interfaceC1097u) {
        int monitorCount = interfaceC1097u.getMonitorCount();
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_multi_link_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Nb.b(0, monitorCount));
        iVar.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String lambda$updateExposureTime$0(A0 a02) {
        q qVarF = Z.a.f();
        return a02.getComponentValue(qVarF.B(qVarF.f21573r));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateExposureTime$1(String str, AbstractC0984a abstractC0984a) {
        abstractC0984a.B0(Long.parseLong(str));
    }

    private void registerWifiState() {
        this.mConnectivityManager = (ConnectivityManager) Global.getContext().getSystemService(ConnectivityManager.class);
        this.mWiFiStateCallback = new a();
        ConnectivityManager connectivityManager = this.mConnectivityManager;
        if (connectivityManager != null) {
            try {
                connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), this.mWiFiStateCallback);
            } catch (Exception e) {
                Log.d(this.TAG, W.d(e, "registerWifiState: "), new Object[0]);
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isCinemasterSupported", type = 0)
    private void sendStreamMetadata(g gVar) {
        if (this.mCallback == null || gVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putByteArray("video_stream_header_ext", gVar.a());
        this.mCallback.K9(bundle);
    }

    /* JADX DEBUG: Method merged with bridge method: lambda$onVideoCastStateChanged$2(Landroid/os/Bundle;)V */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setVideoCastStateImpl, reason: merged with bridge method [inline-methods] */
    public void lambda$onVideoCastStateChanged$2(Bundle bundle) {
        if (this.mHandler.hasMessages(76)) {
            Log.d(this.TAG, "setVideoCastStateImpl: discard control state msg", new Object[0]);
            return;
        }
        this.mHandler.sendEmptyMessageDelayed(76, 1000L);
        String str = nb.h.f26751a;
        int i10 = bundle.getInt("com.xiaomi.camera.rcs.recordingState", 0);
        Log.d(this.TAG, C0644w3.i("setVideoCastStateImpl: ", i10), new Object[0]);
        if (i10 != 1) {
            if (i10 == 4) {
                stopVideoRecording(false);
            }
        } else {
            if (isRecording()) {
                return;
            }
            startVideoRecording();
            InterfaceC1097u.impl().ifPresent(new C1615j(8));
        }
    }

    private void unRegisterWifiState() {
        ConnectivityManager connectivityManager = this.mConnectivityManager;
        if (connectivityManager != null) {
            try {
                connectivityManager.unregisterNetworkCallback(this.mWiFiStateCallback);
            } catch (Exception e) {
                Log.d(this.TAG, W.d(e, "unRegisterWifiState: "), new Object[0]);
            }
        }
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void appendModuleExternalASD(B3.b bVar) {
        super.appendModuleExternalASD(bVar);
        bVar.a(new M());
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

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule
    public void enterAutoHibernation() {
        super.enterAutoHibernation();
        this.mNextRecordUpdateTime = 1000;
        String str = com.android.camera.module.video.j.f15768h;
        j.b.f15774a.b();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void exitAutoHibernation() {
        if (((C3305a) this.mAppStateMgr).f28148f) {
            this.mNextRecordUpdateTime = 40;
            String str = com.android.camera.module.video.j.f15768h;
            j.b.f15774a.c();
            this.mHandler.removeMessages(42);
            this.mHandler.sendEmptyMessageDelayed(42, this.mNextRecordUpdateTime);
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

    @Override // com.android.camera.module.VideoModule
    @NonNull
    public String getEvKey() {
        return "pref_qc_camera_cinemaster_pro_exposure_value_key";
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, com.android.camera.module.J, F3.r.b
    public int getFocusMode() {
        return C0535a3.q(com.android.camera.data.data.j.k());
    }

    @Override // com.android.camera.module.VideoModule
    @NonNull
    public String getIsoKey() {
        return "pref_qc_cinemaster_pro_camera_iso_key";
    }

    public R3.a getManuallyAutoETManager() {
        if (this.mManuallyAutoETManager == null) {
            this.mManuallyAutoETManager = new R3.i(this);
        }
        return this.mManuallyAutoETManager;
    }

    public b getManuallyAutoFocusManager() {
        if (this.mManuallyAutoFocusManager == null) {
            this.mManuallyAutoFocusManager = new R3.j(this);
        }
        return this.mManuallyAutoFocusManager;
    }

    public c getManuallyAutoISOManager() {
        if (this.mManuallyAutoISOManager == null) {
            this.mManuallyAutoISOManager = new m(this);
        }
        return this.mManuallyAutoISOManager;
    }

    public d getManuallyAutoWbManager() {
        if (this.mManuallyAutoWbManager == null) {
            this.mManuallyAutoWbManager = new R3.q(this);
        }
        return this.mManuallyAutoWbManager;
    }

    @Override // com.android.camera.module.VideoModule
    public long getNextUpdateDelay(String str) {
        long j10 = this.mNextRecordUpdateTime;
        if (this.mUserRecordSetting.j()) {
            return j10;
        }
        if (!"fast".equals(this.mUserRecordSetting.e) && !VideoBase.VIDEO_MODE_FILM_EXPOSUREDELAY.equals(this.mUserRecordSetting.e)) {
            return j10;
        }
        str.equals(this.mRecordRuntimeInfo.d);
        return j;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public String getTag() {
        return "CinemasterModule";
    }

    @Override // com.android.camera.module.VideoModule
    @NonNull
    public String getWhiteBalanceKey() {
        return "pref_camera_cinemaster_pro_whitebalance_key_new";
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new C0955d(this);
        }
        return this.mZoomManager;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean isCineNeedStartStream() {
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
        boolean zF = this.mUserRecordSetting.f(this.mCameraManager.r().f6950a);
        if ((!C0998h.Z2(capabilities) || !z4) && !v.r(this.mModuleIndex)) {
            z7 = zF;
        }
        Log.d(this.TAG, O.b("isEnableScreenShot: ", z7), new Object[0]);
        return z7;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean isInTapableRect(int i10, int i11) {
        Rect rectS = this.mModuleStateMgr.s();
        if (rectS == null) {
            return false;
        }
        Rect rectF = V.f(rectS, judgeTapableRectByUiStyle());
        rectF.bottom = C3290b.w() + rectF.bottom;
        return rectF.contains(i10, i11);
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

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, V3.R0, com.android.camera.module.J, fb.InterfaceC2586a
    public boolean isRecording() {
        Optional<InterfaceC1097u> optionalImpl = InterfaceC1097u.impl();
        return (optionalImpl.isPresent() && optionalImpl.get().isClientVisible()) ? optionalImpl.get().isRemoteRecoding() : super.isRecording();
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
        C3090f c3090fCf = this.mCallback.Cf();
        if (c3090fCf != null) {
            this.mComputeRenderController.b(c3090fCf, this.mModuleIndex);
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
        registerWifiState();
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onBackPressed() {
        Log.d(this.TAG, "onBackPressed", new Object[0]);
        return this.mRecordRuntimeInfo.f15799f ? super.onBackPressed() : ((Boolean) InterfaceC1097u.impl().map(new C0593m1(20)).orElse(Boolean.FALSE)).booleanValue() || super.onBackPressed();
    }

    public void onCineMonitorHandleCameraParamRequest() {
        synchronized (this.mStreamMetadataLock) {
            try {
                g gVar = this.mStreamMetadata;
                if (gVar != null) {
                    sendStreamMetadata(gVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void onCineMonitorHandleRecordingStateRequest() {
        Log.d(this.TAG, "onCineMonitorHandleRecordingStateRequest: ", new Object[0]);
        this.mHandler.removeCallbacks(this.mSendStreamMetadataTask);
        this.mHandler.postDelayed(this.mSendStreamMetadataTask, 200L);
    }

    public void onCineMonitorStateChanged(Bundle bundle) {
        this.mHandler.post(new B2.a(3, this, bundle));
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
        K k10 = this.mCallback;
        C3090f c3090fCf = k10 != null ? k10.Cf() : null;
        if (c3090fCf != null) {
            this.mComputeRenderController.a(c3090fCf);
            c3090fCf.u(De.d.f1944Y);
            c3090fCf.u(De.d.f1945Z);
            c3090fCf.g(De.d.e);
        }
        unRegisterWifiState();
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, P5.AbstractC0984a.d
    public void onPreviewSessionSuccess(CameraCaptureSession cameraCaptureSession) {
        updatePreferenceInWorkThread(X.j.f9985c);
        super.onPreviewSessionSuccess(cameraCaptureSession);
        synchronized (this.mStreamMetadataLock) {
            initStreamMetadata();
            sendStreamMetadata(this.mStreamMetadata);
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onRemoteControlRequest(String str, Bundle bundle) {
        str.getClass();
        switch (str) {
            case "com.xiaomi.camera.rcs.onRequestRemoteCameraParam":
                onCineMonitorHandleCameraParamRequest();
                break;
            case "com.xiaomi.camera.rcs.onRequestRemoteState":
                onCineMonitorHandleRecordingStateRequest();
                break;
            case "com.xiaomi.camera.rcs.onVideoCastStateChanged":
                onVideoCastStateChanged(bundle);
                break;
            case "com.xiaomi.camera.rcs.onSessionStateChanged":
                onCineMonitorStateChanged(bundle);
                break;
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

    @Override // com.android.camera.module.VideoModule
    @JacocoForceIgnore
    public void onStartRecorderFail() {
        super.onStartRecorderFail();
        synchronized (this.mStreamMetadataLock) {
            try {
                if (this.mStreamMetadata != null) {
                    Log.d(this.TAG, "onStartRecorderFail", new Object[0]);
                    g gVar = this.mStreamMetadata;
                    gVar.d = false;
                    sendStreamMetadata(gVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.android.camera.module.VideoModule
    public void onStartRecorderSucceed() {
        super.onStartRecorderSucceed();
        synchronized (this.mStreamMetadataLock) {
            try {
                if (this.mStreamMetadata != null) {
                    Log.d(this.TAG, "onStartRecorderSucceed", new Object[0]);
                    g gVar = this.mStreamMetadata;
                    gVar.d = true;
                    sendStreamMetadata(gVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public void onThumbnailClicked(View view) {
        super.onThumbnailClicked(view);
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    public void onVideoCastStateChanged(Bundle bundle) {
        this.mHandler.removeCallbacks(this.mSendStreamMetadataTask);
        this.mHandler.post(new RunnableC0615q3(11, this, bundle));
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
        consumePreference(15);
        super.startCameraSession(z4);
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public boolean supportEvOverlap() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, S3.a
    public void unRegisterProtocol() {
        g.a.f8386a.b(InterfaceC1093s.class, this);
        super.unRegisterProtocol();
    }

    public void updateAutoHibernationState() {
        Optional<InterfaceC1097u> optionalImpl = InterfaceC1097u.impl();
        boolean z4 = optionalImpl.isPresent() && optionalImpl.get().getMonitorCount() > 0;
        Z.a.i().m("pref_cinemaster_connect_state", z4);
        updateAutoHibernation();
        if (isRecording()) {
            if (z4) {
                keepAutoHibernation();
            } else {
                InterfaceC1070g.impl().ifPresent(new C0534a2(0));
                exitAutoHibernation();
            }
        }
    }

    @Override // com.android.camera.module.VideoModule
    public void updateExposureTime() {
        boolean zBooleanValue = D.l().booleanValue();
        String str = SessionDescription.SUPPORTED_SDP_VERSION;
        if (zBooleanValue) {
            str = (String) Z.a.a().t(A0.class).map(new H0(23)).orElse(SessionDescription.SUPPORTED_SDP_VERSION);
        }
        this.mCameraManager.L0().ifPresent(new C0688h(str, 3));
        if (C3594c.f29863i) {
            updateFpsRange();
        }
    }

    @Override // com.android.camera.module.VideoModule
    public void updateFpsRange() {
        if (isDeviceAndModuleAlive()) {
            if (!this.mUserRecordSetting.f(this.mCameraManager.r().f6950a)) {
                this.mCameraManager.P();
            } else {
                this.mCameraManager.N().J(this.mUserRecordSetting.f15703g);
                this.mCameraManager.N().d0(this.mUserRecordSetting.f15703g);
            }
        }
    }

    @Override // com.android.camera.module.VideoModule
    public void updateRecordStateWhenStopRecording() {
        super.updateRecordStateWhenStopRecording();
        synchronized (this.mStreamMetadataLock) {
            try {
                if (this.mStreamMetadata != null) {
                    Log.d(this.TAG, "updateRecordStateWhenStopRecording", new Object[0]);
                    y9.g gVar = this.mStreamMetadata;
                    gVar.d = false;
                    sendStreamMetadata(gVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }
}
