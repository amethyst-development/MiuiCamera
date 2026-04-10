package com.android.camera2.compat.theme.custom.mm.aid;

import A.C0589l2;
import A.C0600n3;
import A.H1;
import A.H2;
import A.N2;
import A.O;
import A.P;
import A.RunnableC0567h0;
import A.W2;
import A.b4;
import A3.B;
import A3.C0673d0;
import A3.C0690h1;
import A3.C0732u1;
import A3.C1;
import A3.M;
import A3.T0;
import Ib.i;
import S3.d;
import S3.g;
import S3.h;
import V1.p;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1088p;
import V3.InterfaceC1108z0;
import V3.P0;
import V3.Y;
import V3.a1;
import V3.b1;
import V3.c1;
import V3.e1;
import Wb.f;
import a2.e;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.core.view.ViewCompat;
import androidx.work.WorkRequest;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.features.mode.capture.n;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.FriendModule;
import com.android.camera.module.J;
import com.android.camera2.compat.theme.custom.mm.aid.FriendStreamTextureView;
import com.android.camera2.compat.theme.custom.mm.friend.FriendModeParam;
import com.android.camera2.compat.theme.custom.mm.friend.utils.FriendModeUtils;
import com.google.android.exoplayer2.C;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import f0.l0;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.function.Consumer;
import miuix.appcompat.app.AlertDialog;
import o3.o;
import ob.C3107a;
import ob.q;
import org.json.JSONObject;
import tb.C3377a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentFriendDisplay extends BaseFragment implements d, Y, FriendStreamTextureView.DisplayActionOnVideoListener {
    private static final int EXIT = 1;
    private static final int EXIT_TIME = 2000;
    private static final int HEARTBEAT_TIME = 15000;
    private static final int HEARTBEAT_TIME_OUT = 4;
    private static final int LEAVE = 3;
    private static final int LEAVE_TIME = 1000;
    private static final int RESET_STATE = 2;
    private static final int SHOT_FLASH_DELAY_TIME = 30;
    private static final int SHOT_TRANSIT_DELAY_TIME = 10000;
    private View mBlackCover;
    private AlertDialog mCancelDialog;
    private String mCurrentRatio;
    private FriendModeParam mFriendModeParam;
    private h mRemoteFileSaveListener;
    private FriendStreamTextureView mTextureView;
    private int mTargetUiStyle = 0;
    private boolean mIsVideoPause = false;
    private boolean mFirstFramePrepared = false;
    private String mCurrentReferenceType = "jiugongge";
    private final Handler mHandler = new AnonymousClass1(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay$1, reason: invalid class name */
    public class AnonymousClass1 extends Handler {
        public AnonymousClass1(Looper looper) {
            super(looper);
        }

        private void handlePlayerPause() {
            if (FragmentFriendDisplay.this.mTextureView != null && FragmentFriendDisplay.this.mTextureView.isPlaying()) {
                Log.d(((BaseFragmentV2) FragmentFriendDisplay.this).TAG, "handlePlayerPause: pausePlay", new Object[0]);
                FragmentFriendDisplay.this.mTextureView.pausePlay();
            }
            c1.impl().ifPresent(new Consumer() { // from class: com.android.camera2.compat.theme.custom.mm.aid.b
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f17269a.lambda$handlePlayerPause$1((c1) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$handlePlayerPause$1(c1 c1Var) {
            c1Var.alertFriendDisplayDeviceNameTip("host_name", 0, FragmentFriendDisplay.this.getString(R.string.gr5), false);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                InterfaceC1108z0.impl().ifPresent(new p(0));
                return;
            }
            if (i10 == 2) {
                InterfaceC1064d.impl().ifPresent(new c());
                return;
            }
            if (i10 == 3) {
                handlePlayerPause();
            } else {
                if (i10 != 4) {
                    return;
                }
                Log.d(((BaseFragmentV2) FragmentFriendDisplay.this).TAG, "handleMessage: HEARTBEAT_TIME_OUT", new Object[0]);
                FragmentFriendDisplay.this.showErrorTips();
                FragmentFriendDisplay.this.forceExitFriendMode(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void forceExitFriendMode(boolean z4) {
        if (this.mHandler.hasMessages(1)) {
            Log.d(this.TAG, O.b("forceExitFriendMode: EXIT has fire ", z4), new Object[0]);
            return;
        }
        if (getActivity() == null) {
            return;
        }
        Log.d(this.TAG, O.b("forceExitFriendMode: EXIT start fire,delay = ", z4), new Object[0]);
        this.mHandler.removeMessages(3);
        this.mHandler.removeMessages(1);
        if (z4) {
            q.b.f27203a.c();
            this.mHandler.sendEmptyMessageDelayed(1, 2000L);
        } else {
            q.b.f27203a.c();
            InterfaceC1108z0.impl().ifPresent(new p(0));
        }
    }

    private void initRemoteUI() {
        Log.d(this.TAG, "initRemoteUI: " + FriendModeUtils.getHostParams(), new Object[0]);
        FriendModeParam friendModeParam = new FriendModeParam(FriendModeUtils.getHostParams());
        this.mFriendModeParam = friendModeParam;
        onExtendValueChanged(167, friendModeParam.getRatio());
        onExtendValueChanged(164, this.mFriendModeParam.getReferenceType());
        onExtendValueChanged(163, this.mFriendModeParam.getReference());
        onExtendValueChanged(165, this.mFriendModeParam.getGradienter());
        onExtendValueChanged(166, this.mFriendModeParam.getCenterMark());
        onExtendValueChanged(172, String.valueOf(this.mFriendModeParam.isSupportedRealSquare()));
        g.a.f8386a.d(P0.class).ifPresent(new B(this, 18));
        b1.impl().ifPresent(new E3.b(this, 17));
        refreshTopTips();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initRemoteUI$3(P0 p02) {
        p02.R(this.mTargetUiStyle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initRemoteUI$4(b1 b1Var) {
        b1Var.R(this.mTargetUiStyle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onAcceptCountDownTimeChange$13(e1 e1Var) {
        e1Var.updateConfigItem(226);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onAcceptShutter$15(String str, a1 a1Var) {
        a1Var.pd(Integer.parseInt(str));
        a1Var.Z9(190);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onAcceptTimerAck$20(String str, a1 a1Var) {
        a1Var.pd(Integer.parseInt(str));
        a1Var.Z9(190);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onResume$0(l0 l0Var, InterfaceC1065d0 interfaceC1065d0) {
        o oVarD = C0589l2.d(20, 268435449, 1);
        oVarD.f27103c = h2.h.d(l0Var);
        interfaceC1065d0.Bd(oVarD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSocketClose$5() {
        showErrorTips();
        forceExitFriendMode(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshRatioTargetStyle$7(P0 p02) {
        p02.R(this.mTargetUiStyle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshRatioTargetStyle$8(b1 b1Var) {
        b1Var.R(this.mTargetUiStyle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$refreshTopTips$6(boolean z4, c1 c1Var) {
        boolean z7;
        String str = this.TAG;
        StringBuilder sbH = P.h("refreshTopTips: isPlaying = ", ",isVideoPause = ", z4);
        sbH.append(this.mIsVideoPause);
        String string = sbH.toString();
        boolean z10 = C3377a.f28533a;
        android.util.Log.println(3, str, string);
        String string2 = getString(R.string.gr4);
        if (!this.mIsVideoPause) {
            if (!z4) {
                z7 = false;
            }
            c1Var.alertFriendDisplayDeviceNameTip("host_name", z7 ? 0 : 8, string2, true);
        }
        string2 = getString(R.string.gr5);
        z7 = true;
        c1Var.alertFriendDisplayDeviceNameTip("host_name", z7 ? 0 : 8, string2, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showBackProcessDialog$11() {
        if (Z.a.i().f21957x) {
            a1.impl().ifPresent(new e(5));
        }
        InterfaceC1064d.impl().ifPresent(new Y1.d(15));
        refreshTopTips();
        forceExitFriendMode(false);
        trackFriendModeConnected("click_exit_final");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showErrorTips$9(boolean z4, c1 c1Var) {
        String string = getString(R.string.gr6);
        if (!z4) {
            string = getString(R.string.gr7);
        }
        c1Var.alertFriendDisplayDeviceNameTip("host_name", 0, string, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startCaptureAnimation$1() {
        this.mBlackCover.setVisibility(8);
        refreshTopTips();
    }

    @JacocoForceIgnore
    private void onAcceptCountDownTimeChange(String str) {
        Log.d(this.TAG, N2.g("onAcceptCountDownTimeChange: ", str), new Object[0]);
        V3.B.impl().ifPresent(new C0732u1(str, 4));
        e1.impl().ifPresent(new e(18));
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.FriendModule.K8(com.android.camera.module.FriendModule, byte[], java.lang.String, boolean):void */
    private void onAcceptJpegRotationChanged(String str) {
        Log.d(this.TAG, N2.g("onAcceptJpegRotationChanged: ", str), new Object[0]);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (f.c("persist.friend.shot.real.capture", true) || this.mRemoteFileSaveListener == null) {
            return;
        }
        Bitmap bitmap = this.mTextureView.getTextureView().getBitmap();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        ((FriendModule) ((C0600n3) this.mRemoteFileSaveListener).f345a).lambda$new$0(byteBufferAllocate.array(), "", false);
    }

    @JacocoForceIgnore
    private void onAcceptQueueFull() {
        Log.d(this.TAG, "shutter ignore isTransitQueueFull: ", new Object[0]);
        b4.c(getActivity(), R.string.fng, false);
        trackFriendModeConnected("tips_picture_transmission");
    }

    private void onAcceptRatioChanged(String str) {
        Log.d(this.TAG, N2.g("onAcceptRatioChanged: ", str), new Object[0]);
        if (TextUtils.equals(str, this.mCurrentRatio)) {
            Log.d(this.TAG, N2.g("onAcceptRatioChanged: same ratio:", str), new Object[0]);
        } else {
            this.mCurrentRatio = str;
            refreshRatioTargetStyle();
        }
    }

    private void onAcceptShutter(String str) {
        if (!isAdded() || getContext() == null) {
            return;
        }
        InterfaceC1088p.impl().ifPresent(new Vc.a(24));
        if (!TextUtils.isEmpty(str) && Integer.parseInt(str) > 0) {
            a1.impl().ifPresent(new T0(str, 1));
            return;
        }
        J j10 = ((ActivityBase) getContext()).Si().f18266i;
        if (j10 instanceof FriendModule) {
            ((FriendModule) j10).startNormalCapture(190);
        }
    }

    @JacocoForceIgnore
    private void onAcceptStopTimer() {
        if (Z.a.i().f21957x) {
            a1.impl().ifPresent(new e(5));
        }
    }

    private void onAcceptTimerAck(String str) {
        if (TextUtils.isEmpty(str) || Integer.parseInt(str) <= 0) {
            return;
        }
        a1.impl().ifPresent(new C0673d0(str, 7));
    }

    @JacocoForceIgnore
    private void onAcceptZoomRatioChange(String str) {
        c1.impl().ifPresent(new n(androidx.concurrent.futures.a.g(str, "x"), 3));
    }

    private void refreshRatioTargetStyle() {
        String str = this.mCurrentRatio;
        str.getClass();
        switch (str) {
            case "1x1":
                this.mTargetUiStyle = 4;
                break;
            case "4x3":
                this.mTargetUiStyle = 0;
                break;
            case "16x9":
                this.mTargetUiStyle = 1;
                break;
            case "2.39x1":
                this.mTargetUiStyle = 5;
                break;
            default:
                this.mTargetUiStyle = 3;
                break;
        }
        g.a.f8386a.d(P0.class).ifPresent(new H2(this, 17));
        b1.impl().ifPresent(new C0690h1(this, 14));
        FriendStreamTextureView friendStreamTextureView = this.mTextureView;
        if (friendStreamTextureView != null) {
            friendStreamTextureView.fitRatio(this.mTargetUiStyle);
        }
    }

    private void refreshTopTips() {
        boolean z4 = false;
        if (getContext() == null) {
            Log.d(this.TAG, "refreshTopTips: return", new Object[0]);
            return;
        }
        FriendStreamTextureView friendStreamTextureView = this.mTextureView;
        if (friendStreamTextureView != null && friendStreamTextureView.isPlaying()) {
            z4 = true;
        }
        c1.impl().ifPresent(new a(this, z4));
    }

    private boolean showBackProcessDialog() {
        if (!isAdded()) {
            return false;
        }
        Context context = getContext();
        this.mCancelDialog = Xb.p.b(context, context.getResources().getString(R.string.fmw), context.getResources().getString(R.string.fmv), context.getString(R.string.fuk), new H1(this, 16), null, null, context.getString(R.string.gm_), null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showErrorTips() {
        if (getContext() != null) {
            boolean zD = pb.b.d(getContext());
            Log.d(this.TAG, O.b("showErrorTips: wifiEnabled = ", zD), new Object[0]);
            c1.impl().ifPresent(new C1(this, zD, 1));
        }
    }

    private static void trackFriendModeConnected(String str) {
        i iVar = new i();
        iVar.f3746a = "key_multi_link_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Nb.a(str, "remote_control", null));
        iVar.d();
    }

    @JacocoForceIgnore
    private void tryStopFriendProcess() {
        showBackProcessDialog();
    }

    @Override // V3.InterfaceC1062c
    public /* bridge */ /* synthetic */ void announceForAccessibility(@StringRes int i10) {
    }

    @Override // S3.d
    public void callHostFriendSnap() {
        int iD = v.d();
        q.b.f27203a.h(160, String.valueOf(iD));
        i iVar = new i();
        iVar.f3746a = "key_multi_link_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Nb.a("capture", "remote_control", null));
        iVar.c(String.valueOf(iD), "attr_timer");
        iVar.d();
    }

    @Override // S3.d
    public void callHostPictureReceived(byte[] bArr, String str, int i10) {
        if (getContext() != null) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (f.c("persist.friend.shot.real.capture", true)) {
                h hVar = this.mRemoteFileSaveListener;
                if (hVar != null) {
                    ((FriendModule) ((C0600n3) hVar).f345a).lambda$new$0(bArr, str, i10 == 1);
                    return;
                }
                return;
            }
        }
        InterfaceC1064d.impl().ifPresent(new a2.i(17));
    }

    @Override // S3.d
    public void callHostStopTimer() {
        q.b.f27203a.h(171, "");
    }

    public void callHostTimerChanged(String str) {
        q.b.f27203a.h(162, str);
    }

    @Override // V3.InterfaceC1062c
    public void changeViewAccessibility(boolean z4) {
    }

    public void configCenterMarkSwitch(boolean z4) {
        Log.d(this.TAG, O.b("configCenterMarkSwitch: ", z4), new Object[0]);
        com.android.camera.data.data.o.w0(z4);
        V3.B.impl().ifPresent(new Qc.c(28));
    }

    public void configGradientSwitch(boolean z4) {
        Log.d(this.TAG, O.b("configGradientSwitch: ", z4), new Object[0]);
        com.android.camera.data.data.o.x0(z4);
        V3.B.impl().ifPresent(new com.android.camera.features.mode.capture.p(12));
    }

    public void configReferenceSwitch(String str) {
        String str2;
        if (str.equals(com.xiaomi.onetrack.util.a.f20365i)) {
            str2 = this.mCurrentReferenceType;
        } else {
            if (!str.equals("false")) {
                this.mCurrentReferenceType = str;
            }
            str2 = str;
        }
        Log.d(str2, "configReferenceSwitch: ".concat(str), new Object[0]);
        V3.B.impl().ifPresent(new M(str2, 4));
        refreshRatioTargetStyle();
    }

    @Override // S3.d
    public boolean exitFriendMode() {
        trackFriendModeConnected("click_back_exit");
        return showBackProcessDialog();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public int getB() {
        return -3;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public int getLayoutResourceId() {
        return R.layout.eat;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public String getLogTag() {
        return C3377a.a("FragmentFriendDisplay");
    }

    @Override // S3.d
    public int getRatioUiType() {
        return this.mTargetUiStyle;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        ViewGroup viewGroup = (ViewGroup) view;
        viewGroup.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        View viewFindViewById = view.findViewById(R.id.fl_black_cover);
        this.mBlackCover = viewFindViewById;
        viewFindViewById.setVisibility(8);
        String hostIP = FriendModeUtils.getHostIP();
        if (TextUtils.isEmpty(hostIP)) {
            Log.e(this.TAG, "initView: hostIP = " + C3377a.d(hostIP), new Object[0]);
            return;
        }
        FriendStreamTextureView friendStreamTextureView = new FriendStreamTextureView(getContext(), hostIP);
        this.mTextureView = friendStreamTextureView;
        viewGroup.addView(friendStreamTextureView, 0);
        this.mTextureView.setVideoListener(this);
        q qVar = q.b.f27203a;
        C3107a c3107a = qVar.d;
        if (c3107a != null && c3107a.a()) {
            C3107a c3107a2 = qVar.d;
            c3107a2.getClass();
            JSONObject jSONObject = new JSONObject();
            C3107a.b(jSONObject, "type", 4);
            c3107a2.e(jSONObject.toString());
        }
        this.mFirstFramePrepared = false;
        initRemoteUI();
        trackFriendModeConnected("connect_success");
        this.mHandler.sendEmptyMessageDelayed(4, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        Log.d(this.TAG, "notifyAfterFrameAvailable: init params , ratio : " + this.mCurrentRatio, new Object[0]);
        initRemoteUI();
    }

    @Override // V3.Y
    public boolean onBackEvent(int i10) {
        if (i10 != 1) {
            return false;
        }
        tryStopFriendProcess();
        trackFriendModeConnected("click_exit");
        return true;
    }

    @Override // S3.d
    public void onClientStreamStream(boolean z4) {
        FriendStreamTextureView friendStreamTextureView;
        this.mIsVideoPause = z4;
        if (!this.mFirstFramePrepared) {
            Log.d(this.TAG, "onClientStreamStream:isPause = " + z4 + " return", new Object[0]);
            return;
        }
        if (isAdded()) {
            FriendStreamTextureView friendStreamTextureView2 = this.mTextureView;
            boolean z7 = friendStreamTextureView2 != null && friendStreamTextureView2.isPlaying();
            Log.d(this.TAG, A.M.f("onClientStreamStream: isPause = ", ",isPlaying = ", z4, z7), new Object[0]);
            if (z4) {
                this.mHandler.sendEmptyMessageDelayed(3, 1000L);
                return;
            }
            this.mHandler.removeMessages(3);
            if (!z7 && (friendStreamTextureView = this.mTextureView) != null) {
                friendStreamTextureView.resumePlay();
            }
            refreshTopTips();
        }
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerVisibilityChange(int i10, int i11, boolean z4) {
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.d(this.TAG, "onDestroy: ", new Object[0]);
        if (q.b.f27203a.e()) {
            forceExitFriendMode(false);
        }
    }

    @Override // S3.d
    public void onExtendValueChanged(int i10, String str) {
        if (isAdded()) {
            if (this.mFriendModeParam == null) {
                this.mFriendModeParam = new FriendModeParam(FriendModeUtils.getHostParams());
            }
            switch (i10) {
                case 160:
                    onAcceptShutter(str);
                    break;
                case 161:
                    onAcceptZoomRatioChange(str);
                    break;
                case 162:
                    this.mFriendModeParam.setTimer(str);
                    onAcceptCountDownTimeChange(str);
                    break;
                case 163:
                    this.mFriendModeParam.setReference(str);
                    configReferenceSwitch(str);
                    break;
                case 164:
                    this.mFriendModeParam.setReferenceType(str);
                    configReferenceSwitch(str);
                    break;
                case 165:
                    this.mFriendModeParam.setGradienter(str);
                    configGradientSwitch(Boolean.parseBoolean(str));
                    break;
                case 166:
                    this.mFriendModeParam.setCenterMark(str);
                    configCenterMarkSwitch(Boolean.parseBoolean(str));
                    break;
                case 167:
                    this.mFriendModeParam.setRatio(str);
                    onAcceptRatioChanged(str);
                    break;
                case 169:
                    onAcceptJpegRotationChanged(str);
                    break;
                case 170:
                    onAcceptQueueFull();
                    break;
                case 171:
                    onAcceptStopTimer();
                    break;
                case 172:
                    this.mFriendModeParam.setSupportedRealSquare(Boolean.parseBoolean(str));
                    FriendStreamTextureView friendStreamTextureView = this.mTextureView;
                    if (friendStreamTextureView != null) {
                        friendStreamTextureView.setSupportedRealSquare(Boolean.parseBoolean(str));
                    }
                    break;
                case 173:
                    onAcceptTimerAck(str);
                    break;
                case 175:
                    FriendModeParam friendModeParam = new FriendModeParam(str);
                    String ratio = friendModeParam.getRatio();
                    onExtendValueChanged(172, String.valueOf(friendModeParam.isSupportedRealSquare()));
                    onExtendValueChanged(167, ratio);
                    break;
            }
            FriendModeUtils.setHostInitParam(this.mFriendModeParam.objectToString());
        }
    }

    @Override // S3.d
    public void onHostPictureSaveFinished() {
    }

    @JacocoForceIgnore
    public void onMainDeviceLeave() {
        if (isAdded()) {
            forceExitFriendMode(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        AlertDialog alertDialog = this.mCancelDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        boolean z4 = true;
        if (q.b.f27203a.e() && !this.mHandler.hasMessages(1)) {
            z4 = false;
        }
        Z.a.i().f21953t = z4;
        this.mHandler.removeCallbacksAndMessages(null);
        FriendStreamTextureView friendStreamTextureView = this.mTextureView;
        if (friendStreamTextureView != null) {
            friendStreamTextureView.pausePlay();
        }
    }

    @Override // S3.d
    public void onReceiveHeartBeat() {
        String str = this.TAG;
        boolean z4 = C3377a.f28533a;
        android.util.Log.println(3, str, "onReceiveHeartBeat");
        if (this.mHandler.hasMessages(4)) {
            this.mHandler.removeMessages(4);
        }
        this.mHandler.sendEmptyMessageDelayed(4, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        boolean zE = q.b.f27203a.e();
        String str = this.TAG;
        StringBuilder sbH = P.h("onResume: serverConnected = ", ",isVideoPause = ", zE);
        sbH.append(this.mIsVideoPause);
        Log.d(str, sbH.toString(), new Object[0]);
        if (!zE) {
            showErrorTips();
            forceExitFriendMode(false);
            return;
        }
        if (!b1.impl().isPresent()) {
            InterfaceC1065d0.impl().ifPresent(new V5.d((l0) Z.a.i().v(l0.class), 1));
        }
        FriendStreamTextureView friendStreamTextureView = this.mTextureView;
        if (friendStreamTextureView != null && !this.mIsVideoPause) {
            friendStreamTextureView.resumePlay();
        }
        refreshTopTips();
    }

    @Override // S3.d
    public void onSocketClose() {
        if (isAdded()) {
            this.mHandler.post(new RunnableC0567h0(this, 25));
        }
        trackFriendModeConnected("tips_exit_opposite");
    }

    @Override // com.android.camera2.compat.theme.custom.mm.aid.FriendStreamTextureView.DisplayActionOnVideoListener
    @JacocoForceIgnore
    public void onStreamingError() {
        Log.d(this.TAG, "onStreamingError", new Object[0]);
        showErrorTips();
        forceExitFriendMode(true);
        trackFriendModeConnected("tips_signal_lost");
    }

    @Override // com.android.camera2.compat.theme.custom.mm.aid.FriendStreamTextureView.DisplayActionOnVideoListener
    public void onStreamingReConnect() {
        Log.d(this.TAG, "onStreamingReConnect", new Object[0]);
    }

    @Override // S3.d
    public void onTimerFinish() {
        if (isAdded()) {
            refreshTopTips();
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.aid.FriendStreamTextureView.DisplayActionOnVideoListener
    public void onVideoRenderStart() {
        FriendStreamTextureView friendStreamTextureView;
        if (isAdded()) {
            Log.d(this.TAG, "onVideoRenderStart", new Object[0]);
            this.mFirstFramePrepared = true;
            if (this.mIsVideoPause && (friendStreamTextureView = this.mTextureView) != null && friendStreamTextureView.isPlaying()) {
                Log.d(this.TAG, "handlePlayerPause: pausePlay", new Object[0]);
                this.mTextureView.pausePlay();
            }
            refreshTopTips();
        }
    }

    @Override // S3.d
    public void prepareCapture(h hVar) {
        this.mRemoteFileSaveListener = hVar;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void register(S3.f fVar) {
        super.register(fVar);
        registerBackStack(this);
        ((g) fVar).a(d.class, this);
    }

    @Override // S3.d
    public void startCaptureAnimation() {
        Log.d(this.TAG, "startCaptureAnimation: ", new Object[0]);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (f.c("persist.friend.shot.real.capture", true)) {
            this.mHandler.removeMessages(2);
            this.mHandler.sendEmptyMessageDelayed(2, WorkRequest.MIN_BACKOFF_MILLIS);
        }
        this.mBlackCover.setVisibility(0);
        this.mHandler.postDelayed(new W2(this, 18), 30L);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        unRegisterBackStack(this);
        ((g) fVar).b(d.class, this);
    }
}
