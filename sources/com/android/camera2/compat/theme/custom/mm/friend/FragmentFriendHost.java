package com.android.camera2.compat.theme.custom.mm.friend;

import A.C0563g1;
import A.C0587l0;
import A.C0589l2;
import A.C0591m;
import A.C0598n1;
import A.C0622s1;
import A.C0627t1;
import A.C0644w3;
import A.C0655z;
import A.G0;
import A.N2;
import A.O;
import A.Q3;
import A.RunnableC0532a0;
import A.RunnableC0571i;
import A.RunnableC0648x2;
import A.b4;
import A3.C0668c;
import A3.C0673d0;
import A3.C0707m;
import A3.C0727t;
import A3.C0737w0;
import A3.C0742y;
import A3.C2;
import A3.O0;
import Ib.g;
import Ib.i;
import P5.C0998h;
import V3.A0;
import V3.B;
import V3.InterfaceC1065d0;
import V3.InterfaceC1072h;
import V3.InterfaceC1088p;
import V3.U;
import V3.Y;
import V3.a1;
import V3.b1;
import V3.c1;
import V3.e1;
import V3.i1;
import V3.j1;
import V5.c;
import V5.d;
import Wb.f;
import Xb.p;
import Z.a;
import a2.e;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import b0.Z0;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.top.C1528o;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.J;
import com.android.camera.module.loader.base.StartControl;
import com.android.camera2.compat.theme.custom.mm.friend.utils.FriendModeUtils;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizard;
import f0.l0;
import f0.s0;
import f0.u0;
import h2.h;
import io.reactivex.Completable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import miuix.appcompat.app.AlertDialog;
import ob.q;
import ob.u;
import org.json.JSONException;
import org.json.JSONObject;
import pb.b;
import s0.C3290b;
import tb.C3377a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentFriendHost extends BaseFragment implements U, Y, FriendWizard.ICallBack, View.OnClickListener {
    public static final int FRAGMENT_INFO = -4;
    private static final long TOP_ALERT_TIME = 5000;
    private AlertDialog mCancelDialog;
    private boolean mExitConfirm;
    private ImageView mFriendHostView;
    private FriendWizard mFriendWizard;
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private AlertDialog mInviteAlertDialog;

    private Optional<J> getModule() {
        return Optional.ofNullable((Camera) getActivity()).map(new C0737w0(2));
    }

    private Q3 getStreamingController() {
        return (Q3) Optional.ofNullable(getActivity()).map(new C0598n1(8)).map(new C0627t1(15)).orElse(null);
    }

    private void handleTimeBurst(int i10) {
        a1.impl().ifPresent(new O0(this, i10, 2));
    }

    private boolean isInConnectMode(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        return i10 == 163;
    }

    private boolean isRemoteCaptureAvailable(J j10) {
        if (j10.getUserEventMgr().isIgnoreTouchEvent()) {
            Log.d(this.TAG, "isRemoteCaptureAvailable: isIgnoreTouchEvent", new Object[0]);
            return false;
        }
        if (!j10.getCameraManager().i0()) {
            Log.d(this.TAG, "isRemoteCaptureAvailable: isFrameNotAvailable", new Object[0]);
            return false;
        }
        if (j10.getCameraManager().D() != 3) {
            return true;
        }
        Log.d(this.TAG, "isRemoteCaptureAvailable: Camera State is in progress", new Object[0]);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ActivityBase lambda$getStreamingController$21(FragmentActivity fragmentActivity) {
        return (ActivityBase) fragmentActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleTimeBurst$3(A0 a02) {
        a02.Z2(this.mCurrentMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleTimeBurst$4() {
        A0.impl().ifPresent(new C0655z(this, 14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleTimeBurst$5(int i10, a1 a1Var) {
        int iUg;
        if (i10 == 100 && o.L()) {
            iUg = v.d();
            if (iUg == 0) {
                iUg = 3;
            }
        } else {
            iUg = i10 == 20 ? 2 : a1Var.Ug(190);
        }
        if (iUg == 0 && getActivity() != null) {
            getActivity().runOnUiThread(new RunnableC0571i(this, 7));
        }
        this.mFriendWizard.sendExtendMsg(160, String.valueOf(iUg));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$loadTimerFragment$18(l0 l0Var, InterfaceC1065d0 interfaceC1065d0) {
        o3.o oVarD = C0589l2.d(20, 268435449, 1);
        oVarD.f27103c = h.d(l0Var);
        interfaceC1065d0.Bd(oVarD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onFriendModeConnectSuccess$16(e1 e1Var) {
        e1Var.updateConfigItem(Z0.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRemoteCallCapture$6(int i10, a1 a1Var) {
        FriendWizard friendWizard;
        a1Var.pd(i10);
        if (i10 == 0 || (friendWizard = this.mFriendWizard) == null) {
            return;
        }
        friendWizard.sendExtendMsg(173, String.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onRemoteCallTimerChanged$9(e1 e1Var) {
        e1Var.updateConfigItem(226);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStartError$20() {
        ImageView imageView = this.mFriendHostView;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeFragment$11(InterfaceC1065d0 interfaceC1065d0) {
        interfaceC1065d0.U3(8, -4, 3);
        Log.d(this.TAG, "removeFragment: ", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showInviteDialog$12() {
        FriendWizard friendWizard = this.mFriendWizard;
        if (friendWizard != null) {
            friendWizard.sendAcceptMsg();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showInviteDialog$13() {
        FriendWizard friendWizard = this.mFriendWizard;
        if (friendWizard != null) {
            friendWizard.sendRejectMsg();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showInviteDialog$14(DialogInterface dialogInterface) {
        FriendWizard friendWizard = this.mFriendWizard;
        if (friendWizard != null) {
            friendWizard.sendRejectMsg();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$tryStopFriendProcess$1() {
        FriendWizard friendWizard = this.mFriendWizard;
        if (friendWizard != null) {
            friendWizard.sendLeave();
            this.mFriendWizard.stopFriendShotService();
            this.mFriendWizard.stopTcpChannel();
            this.mFriendWizard.release();
        }
        stopStreaming();
        stopFriendProcess();
        trackFriendModeConnected("click_exit_final");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$tryStopFriendProcess$2(DialogInterface dialogInterface) {
        this.mCancelDialog = null;
    }

    private void loadTimerFragment() {
        if (b1.impl().isPresent()) {
            return;
        }
        InterfaceC1065d0.impl().ifPresent(new d((l0) a.i().v(l0.class), 0));
    }

    private void onFriendDisplayAcceptInvite() {
        stopClient();
        a.f().Y(226);
        ((Camera) requireContext()).ac(StartControl.create(226).setResetType(8).setNeedBlurAnimation(false).setViewConfigType(2));
    }

    private void onRemoteCallCapture(String str) {
        J j10;
        Camera camera = (Camera) getContext();
        if (camera == null || (j10 = camera.Si().f18266i) == null || !isInConnectMode(this.mCurrentMode)) {
            return;
        }
        if (q.b.f27203a.f27198f.f27189a != null ? !r1.b.isEmpty() : false) {
            FriendWizard friendWizard = this.mFriendWizard;
            if (friendWizard != null) {
                friendWizard.sendExtendMsg(170, "");
                return;
            }
            return;
        }
        if (isRemoteCaptureAvailable(j10)) {
            ((Camera2Module) j10).setRemoteCapture(true);
            loadTimerFragment();
            int i10 = Integer.parseInt(str);
            if (i10 == 0 || b1.impl().isPresent()) {
                a1.impl().ifPresent(new c(this, i10, 0));
                InterfaceC1088p.impl().ifPresent(new C0563g1(28));
            }
        }
    }

    @JacocoForceIgnore
    private void onRemoteCallStopTimer() {
        if (a.i().f21957x) {
            a1.impl().ifPresent(new e(5));
        }
    }

    @JacocoForceIgnore
    private void onRemoteCallTimerChanged(String str) {
        B.impl().ifPresent(new C0707m(str, 5));
        e1.impl().ifPresent(new C0727t(23));
    }

    private void removeFragment() {
        InterfaceC1065d0.impl().ifPresent(new C0591m(this, 8));
    }

    private void showInviteDialog(String str) {
        AlertDialog alertDialog = this.mInviteAlertDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.mInviteAlertDialog = null;
        }
        AlertDialog alertDialogC = p.c(getActivity(), getString(R.string.fnj), getString(R.string.fmx, str), getString(R.string.ffm), new RunnableC0532a0(this, 11), null, null, getString(R.string.fft), new V5.a(this, 1), null, false, null);
        this.mInviteAlertDialog = alertDialogC;
        alertDialogC.setOnCancelListener(new V5.e(this, 0));
    }

    private void showNetworkTips() {
        boolean z4 = ((Camera) getActivity()) != null && b.c(getActivity());
        Log.d(this.TAG, O.b("showNetworkTips: wifi24g = ", z4), new Object[0]);
        if (z4 && s0.f21930K) {
            c1.impl().ifPresent(new C0673d0(String.format(getResources().getString(R.string.gr3), "5"), 4));
            s0.f21930K = false;
            trackFriendModeConnected("tips_change_to_5g");
        }
    }

    private void stopClient() {
        FriendWizard friendWizard = this.mFriendWizard;
        if (friendWizard != null) {
            friendWizard.stopFriendShotService();
            this.mFriendWizard.stopClientChannel();
            this.mFriendWizard.release();
        }
        stopStreaming();
        stopFriendProcess();
    }

    private void stopFriendProcess() {
        ExecutorService executorService;
        Log.d(this.TAG, "stopFriendProcess: ", new Object[0]);
        if (this.mExitConfirm) {
            return;
        }
        a.g().f20609l = false;
        B.impl().ifPresent(new Qc.c(5));
        ob.d dVar = q.b.f27203a.f27198f.f27189a;
        if (dVar != null && (executorService = dVar.f27168c) != null && !executorService.isShutdown() && !executorService.isTerminated()) {
            LinkedBlockingQueue<u> linkedBlockingQueue = dVar.b;
            Objects.requireNonNull(linkedBlockingQueue);
            executorService.execute(new RunnableC0648x2(linkedBlockingQueue, 27));
        }
        ImageView imageView = this.mFriendHostView;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        this.mExitConfirm = true;
        removeFragment();
        getModule().ifPresent(new C1528o(6));
    }

    private static void trackFriendModeConnected(String str) {
        i iVar = new i();
        iVar.f3746a = "key_multi_link_click";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Nb.a(str, "master", null));
        iVar.d();
    }

    @Override // V3.U
    public void callRemoteOnCaptureResult(final Uri uri, boolean z4, final String str, boolean z7) {
        final Context context;
        ExecutorService executorService;
        if (z7) {
            return;
        }
        boolean z10 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (f.c("persist.friend.shot.real.capture", true) && (context = getContext()) != null) {
            q qVar = q.b.f27203a;
            qVar.getClass();
            Log.d("SocketManager", "sendUri: " + str, new Object[0]);
            final ob.d dVar = qVar.f27198f.f27189a;
            if (dVar == null || (executorService = dVar.f27168c) == null || executorService.isShutdown() || executorService.isTerminated()) {
                return;
            }
            final int i10 = z4 ? 1 : 0;
            executorService.execute(new Runnable() { // from class: ob.c
                @Override // java.lang.Runnable
                public final void run() {
                    d dVar2 = dVar;
                    AtomicBoolean atomicBoolean = dVar2.f27169f;
                    boolean z11 = atomicBoolean.get();
                    Context context2 = context;
                    Uri uri2 = uri;
                    int i11 = i10;
                    String str2 = str;
                    if (!z11) {
                        atomicBoolean.set(true);
                        dVar2.f(context2, uri2, str2, i11);
                        return;
                    }
                    u uVar = new u(context2, uri2, str2, i11);
                    LinkedBlockingQueue<u> linkedBlockingQueue = dVar2.b;
                    linkedBlockingQueue.offer(uVar);
                    String str3 = "produceTransitFile: " + str2 + ", size  = " + linkedBlockingQueue.size();
                    boolean z12 = t.f27213a;
                    android.util.Log.println(3, "FileChannelClient", str3);
                }
            });
        }
    }

    @Override // V3.U
    @JacocoForceIgnore
    public void callRemoteOnCenterMarkChanged(String str) {
        FriendWizard friendWizard;
        if (this.mExitConfirm || !isInConnectMode(this.mCurrentMode) || (friendWizard = this.mFriendWizard) == null) {
            return;
        }
        friendWizard.sendExtendMsg(166, str);
    }

    @Override // V3.U
    @JacocoForceIgnore
    public void callRemoteOnGradienterChanged(String str) {
        FriendWizard friendWizard;
        if (this.mExitConfirm || !isInConnectMode(this.mCurrentMode) || (friendWizard = this.mFriendWizard) == null) {
            return;
        }
        friendWizard.sendExtendMsg(165, str);
    }

    @Override // V3.U
    public void callRemoteOnPrepareNormalCapture(String str) {
        FriendWizard friendWizard;
        if (this.mExitConfirm || !isInConnectMode(this.mCurrentMode) || (friendWizard = this.mFriendWizard) == null) {
            return;
        }
        friendWizard.sendExtendMsg(169, str);
    }

    public void callRemoteOnRatioChanged(String str) {
        if (this.mExitConfirm || !isInConnectMode(this.mCurrentMode) || this.mFriendWizard == null) {
            return;
        }
        boolean zV3 = C0998h.v3(F3.f.T().P());
        FriendModeParam friendModeParam = new FriendModeParam();
        friendModeParam.setSupportedRealSquare(zV3);
        friendModeParam.setRatio(str);
        this.mFriendWizard.sendExtendMsg(175, friendModeParam.objectToString());
    }

    @JacocoForceIgnore
    public void callRemoteOnReferenceChanged(String str) {
        FriendWizard friendWizard;
        if (this.mExitConfirm || !isInConnectMode(this.mCurrentMode) || (friendWizard = this.mFriendWizard) == null) {
            return;
        }
        friendWizard.sendExtendMsg(163, str);
    }

    @Override // V3.U
    @JacocoForceIgnore
    public void callRemoteOnReferenceTypeChanged(String str) {
        FriendWizard friendWizard;
        if (this.mExitConfirm || !isInConnectMode(this.mCurrentMode) || (friendWizard = this.mFriendWizard) == null) {
            return;
        }
        friendWizard.sendExtendMsg(164, str);
    }

    @Override // V3.U
    public void callRemoteOnShutterButtonClick(int i10) {
        if (!isAdded() || this.mExitConfirm || !isInConnectMode(this.mCurrentMode) || this.mFriendWizard == null) {
            return;
        }
        handleTimeBurst(i10);
    }

    @Override // V3.U
    @JacocoForceIgnore
    public void callRemoteOnStopTimer() {
        if (this.mExitConfirm || !isInConnectMode(this.mCurrentMode)) {
            return;
        }
        this.mHandler.removeCallbacksAndMessages(null);
        FriendWizard friendWizard = this.mFriendWizard;
        if (friendWizard != null) {
            friendWizard.sendExtendMsg(171, "");
        }
    }

    @JacocoForceIgnore
    public void callRemoteOnTimerChanged(String str) {
        FriendWizard friendWizard;
        if (this.mExitConfirm || !isInConnectMode(this.mCurrentMode) || (friendWizard = this.mFriendWizard) == null) {
            return;
        }
        friendWizard.sendExtendMsg(162, str);
    }

    @Override // V3.U
    public void callRemoteOnZoomRatioChanged(float f10) {
        FriendWizard friendWizard;
        if (this.mExitConfirm || !isInConnectMode(this.mCurrentMode) || (friendWizard = this.mFriendWizard) == null) {
            return;
        }
        friendWizard.sendExtendMsg(161, String.valueOf(f10));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public int getB() {
        return -4;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public int getLayoutResourceId() {
        return R.layout.eau;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public String getLogTag() {
        return C3377a.a("FragmentFriendHost");
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        ImageView imageView = (ImageView) view.findViewById(R.id.ic_friend_host_sign);
        this.mFriendHostView = imageView;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.rightMargin = (int) requireContext().getResources().getDimension(R.dimen.bx6);
        layoutParams.topMargin = C3290b.p(0).top;
        this.mFriendHostView.setLayoutParams(layoutParams);
        this.mFriendHostView.setOnClickListener(this);
    }

    @Override // V3.U
    @JacocoForceIgnore
    public boolean isTransitQueueFull() {
        boolean z4 = q.b.f27203a.f27198f.f27189a != null ? !r0.b.isEmpty() : false;
        Log.d(this.TAG, O.b("isTransitQueueFull: ", z4), new Object[0]);
        if (z4) {
            b4.c(getActivity(), R.string.fng, false);
            trackFriendModeConnected("tips_picture_transmission");
        }
        return z4;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        int iB = ((u0) a.i().v(u0.class)).b();
        String str = iB != 1 ? iB != 4 ? "4x3" : "1x1" : "16x9";
        B.impl().ifPresent(new C0622s1(23));
        callRemoteOnRatioChanged(str);
        loadTimerFragment();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoForceIgnore
    public void notifyThemeChanged(int i10, int i11) {
        super.notifyThemeChanged(i10, i11);
        if (!Y.a.f10219f.b) {
            this.mFriendHostView.setImageResource(R.drawable.vector_drawable_friend_mode_normal);
        } else {
            this.mFriendHostView.setImageResource(R.drawable.vector_drawable_friend_mode);
            Y.d.f10231c.f(this.mFriendHostView, R.color.beautycamera_fragment_background, true);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        Log.d(this.TAG, "onAttach: ", new Object[0]);
        if (C3290b.Z()) {
            Log.d(this.TAG, "onAttach: simple mode return", new Object[0]);
            return;
        }
        FriendWizard friendWizard = new FriendWizard((ActivityBase) context, this);
        this.mFriendWizard = friendWizard;
        friendWizard.onAttach();
        startFriendProcess();
    }

    @Override // V3.Y
    public boolean onBackEvent(int i10) {
        Log.d(this.TAG, C0644w3.i("onBackEvent , callingFrom ", i10), new Object[0]);
        if (i10 != 1) {
            return false;
        }
        if (a.i().f21957x) {
            a1.impl().ifPresent(new e(5));
            return true;
        }
        trackFriendModeConnected("click_back_exit");
        return tryStopFriendProcess();
    }

    @Override // android.view.View.OnClickListener
    @JacocoForceIgnore
    public void onClick(View view) {
        if (view.getId() == R.id.ic_friend_host_sign) {
            tryStopFriendProcess();
            trackFriendModeConnected("click_exit");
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
        FriendWizard friendWizard = this.mFriendWizard;
        if (friendWizard != null) {
            friendWizard.stopFriendShotService();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        Log.d(this.TAG, "onDetach: ", new Object[0]);
        FriendWizard friendWizard = this.mFriendWizard;
        if (friendWizard != null) {
            friendWizard.onDetach();
        }
    }

    @Override // V3.U
    public void onExtendMsgFromRemoteReceived(String str, String str2) {
        if (isAdded() && !this.mExitConfirm && isInConnectMode(this.mCurrentMode)) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                int iOptInt = jSONObject.optInt("type");
                String strOptString = jSONObject.optString("content");
                if (iOptInt == 160) {
                    onRemoteCallCapture(strOptString);
                } else if (iOptInt == 162) {
                    onRemoteCallTimerChanged(strOptString);
                } else if (iOptInt == 171) {
                    onRemoteCallStopTimer();
                }
            } catch (JSONException e) {
                Log.e(this.TAG, "onExtendMsg: " + e, new Object[0]);
            }
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizard.ICallBack
    public void onFriendModeCancel() {
        stopFriendProcess();
        FriendModeUtils.showDebugToast("It's over before it starts");
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizard.ICallBack
    public void onFriendModeConnectSuccess(String str) {
        if (!isAdded() || getActivity() == null) {
            return;
        }
        ImageView imageView = this.mFriendHostView;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        j1.impl().ifPresent(new C0587l0(25));
        loadTimerFragment();
        if (v.f0()) {
            B.impl().ifPresent(new C0668c(29));
        } else {
            e1.impl().ifPresent(new G0(23));
        }
        B.impl().ifPresent(new C0587l0(29));
        InterfaceC1072h.impl().ifPresent(new i1(7));
        b4.e(getActivity(), getString(R.string.gsh), false);
        startStreaming();
        showNetworkTips();
        trackFriendModeConnected("connect_success");
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizard.ICallBack
    public void onFriendModeServerReceiveCancelConnect() {
        AlertDialog alertDialog;
        if (!isAdded() || getActivity() == null || (alertDialog = this.mInviteAlertDialog) == null) {
            return;
        }
        alertDialog.dismiss();
        this.mInviteAlertDialog = null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizard.ICallBack
    public void onFriendModeServerReceiveConnect(String str) {
        if (!isAdded() || getActivity() == null) {
            return;
        }
        showInviteDialog(str);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizard.ICallBack
    public void onFriendReady(String str) {
        Log.d(this.TAG, N2.g("onFriendReady: ", str), new Object[0]);
        B.impl().ifPresent(new C0742y(24));
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Log.d(this.TAG, "onPause: ", new Object[0]);
        if (((ActivityBase) getActivity()) != null) {
            AlertDialog alertDialog = this.mCancelDialog;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            FriendWizard friendWizard = this.mFriendWizard;
            if (friendWizard != null) {
                friendWizard.onPause();
            }
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizard.ICallBack
    public void onRemoteCancel() {
        if (isAdded()) {
            stopFriendProcess();
            stopStreaming();
            if (C3290b.Z()) {
                return;
            }
            b4.c(getActivity(), R.string.gr7, false);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizard.ICallBack
    @JacocoForceIgnore
    public void onRemoteError() {
        FriendModeUtils.showDebugToast("other device error");
        b4.c(getContext(), R.string.g25, false);
    }

    @Override // V3.U
    public void onRemoteServerClose() {
        stopStreaming();
        if (isAdded()) {
            onRemoteCancel();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Log.d(this.TAG, "onResume: ", new Object[0]);
        if (C3290b.Z()) {
            this.mFriendHostView.setVisibility(8);
            stopStreaming();
            return;
        }
        if (q.b.f27203a.d()) {
            this.mFriendHostView.setVisibility(0);
        } else {
            this.mFriendHostView.setVisibility(8);
            stopStreaming();
        }
        FriendWizard friendWizard = this.mFriendWizard;
        if (friendWizard != null) {
            friendWizard.onResume();
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizard.ICallBack
    public void onServerTimeOut() {
        if (!isAdded() || getActivity() == null) {
            return;
        }
        b4.c(getActivity(), R.string.gr6, false);
        stopFriendProcess();
        stopStreaming();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizard.ICallBack
    public void onStartError(FriendModeError friendModeError) {
        if (!isAdded() || getActivity() == null) {
            return;
        }
        Log.d(this.TAG, "onStartError: " + friendModeError.getMessage(), new Object[0]);
        if (friendModeError.getErrorType() == 1) {
            FriendModeUtils.showDebugToast("IDM error");
        } else if (friendModeError.getErrorType() == 2) {
            FriendModeUtils.showDebugToast("Socket error");
            getActivity().runOnUiThread(new C2(this, 6));
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizard.ICallBack
    public void onStreamStart(String str, String str2) {
        if (!isAdded() || getActivity() == null) {
            return;
        }
        FriendModeUtils.setHostIP(str);
        FriendModeUtils.setHostInitParam(str2);
        onFriendDisplayAcceptInvite();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i11 == 8) {
            Log.d(this.TAG, "provideAnimateElement: RESET_TYPE_SWITCH_MODE", new Object[0]);
            if (q.b.f27203a.d()) {
                this.mFriendHostView.setVisibility(isInConnectMode(i10) ? 0 : 8);
                return;
            }
            stopClient();
        }
        if (i11 == 4) {
            Log.d(this.TAG, "provideAnimateElement: RESET_TYPE_TIME_OUT", new Object[0]);
            stopClient();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        ImageView imageView = this.mFriendHostView;
        if (imageView != null) {
            list.add(imageView);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void register(S3.f fVar) {
        super.register(fVar);
        registerBackStack(this);
        ((S3.g) fVar).a(U.class, this);
    }

    @Override // V3.U
    public void showOrHideFriendHostSign(boolean z4) {
        ImageView imageView = this.mFriendHostView;
        if (imageView != null) {
            imageView.setVisibility(z4 ? 0 : 8);
        }
    }

    @Override // V3.U
    public void startFriendProcess() {
        Log.d(this.TAG, "startFriendProcess: ", new Object[0]);
        this.mExitConfirm = false;
        if (this.mFriendWizard != null) {
            q qVar = q.b.f27203a;
            if (!qVar.d() && !qVar.e()) {
                this.mFriendWizard.startFriendShotService();
                return;
            }
        }
        getModule().ifPresent(new com.android.camera.features.mode.capture.i(14));
    }

    public void startStreaming() {
        Q3 streamingController = getStreamingController();
        if (streamingController != null) {
            Log.d(this.TAG, "startStreaming: ", new Object[0]);
            streamingController.g(true);
        }
    }

    public void stopStreaming() {
        Q3 streamingController = getStreamingController();
        if (streamingController != null) {
            Log.d(this.TAG, "stopStreaming: ", new Object[0]);
            streamingController.h();
        }
    }

    @Override // V3.U
    public boolean tryStopFriendProcess() {
        Context context = getContext();
        if (this.mExitConfirm || context == null || this.mCancelDialog != null) {
            return false;
        }
        AlertDialog alertDialogB = p.b(context, context.getResources().getString(R.string.fmw), context.getResources().getString(R.string.fmv), context.getString(R.string.fuk), new V5.a(this, 0), null, null, context.getString(R.string.gm_), null);
        this.mCancelDialog = alertDialogB;
        alertDialogB.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: V5.b
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f8977a.lambda$tryStopFriendProcess$2(dialogInterface);
            }
        });
        return true;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(U.class, this);
        unRegisterBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
    }
}
