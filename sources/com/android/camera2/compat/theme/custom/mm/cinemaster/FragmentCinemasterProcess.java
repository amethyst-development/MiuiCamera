package com.android.camera2.compat.theme.custom.mm.cinemaster;

import A.A1;
import A.C0548d1;
import A.C0559f2;
import A.C0586l;
import A.C0627t1;
import A.C0628t2;
import A.C0635v;
import A.H0;
import A.O;
import A.P0;
import A.Q3;
import A.S;
import A.Z;
import A3.C0685g0;
import A3.C0701k0;
import A3.C0737w0;
import Eg.V;
import L0.U;
import V3.B;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V3.InterfaceC1096t0;
import V3.InterfaceC1097u;
import V3.InterfaceC1108z0;
import V3.L0;
import V3.c1;
import V3.e1;
import V3.i1;
import Xb.G;
import Xb.u;
import android.app.Application;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.ActivityBase;
import com.android.camera.AutoLockManager;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.N;
import com.android.camera.fragment.s;
import com.android.camera.fragment.top.C1528o;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import com.android.camera.module.VideoModule;
import com.android.camera.ui.RotateLayout;
import com.android.camera.ui.f0;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.CinePopupView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.onetrack.a.a;
import defpackage.C0479;
import defpackage.C0491;
import f0.s0;
import io.reactivex.Completable;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import miuix.appcompat.app.AlertDialog;
import o3.x;
import pb.C3154a;
import s0.C3290b;
import s0.C3294f;
import tb.C3377a;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentCinemasterProcess extends BaseFragment implements InterfaceC1097u, N {
    private static final boolean IGNORE_ENDPOINT_LOST_EVENT = Wb.f.c("cinemaster.ignore_endpoint_lost_event", false);
    private static final long TOP_ALERT_TIME = 5000;
    private int mCheckType;
    private CinePopupView mCinePopupView;
    protected AlertDialog mExitDialog;
    private boolean mIsClientShow;
    private boolean mIsRemoteControl;
    private boolean mIsScreenPromptEnable;
    private rb.e mNetworkStateManager;
    private AlertDialog mVideoCastDialog;
    private String mIpAddress = "";
    private final List<String> mMonitorDeviceList = Collections.synchronizedList(new ArrayList());
    private final Map<String, I0.c> mRemoteDeviceCache = new HashMap();
    private final Set<String> mRejectedRemoteDeviceSet = new HashSet();
    private final rb.f mNetworkStateCallback = new AnonymousClass1();

    /* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess$1, reason: invalid class name */
    public class AnonymousClass1 implements rb.f {
        public AnonymousClass1() {
        }

        @Override // rb.f
        public void onAdvertingResult(boolean z4) {
            if (FragmentCinemasterProcess.this.isAdded()) {
                G.a();
                if (z4) {
                    B.impl().ifPresent(new V1.p(5));
                } else {
                    Log.w(((BaseFragmentV2) FragmentCinemasterProcess.this).TAG, "onAdvertingResult failed", new Object[0]);
                }
            }
        }

        @Override // rb.f
        public void onDiscoveryResult(boolean z4) {
            if (FragmentCinemasterProcess.this.isAdded()) {
                G.a();
                if (z4) {
                    return;
                }
                Log.w(((BaseFragmentV2) FragmentCinemasterProcess.this).TAG, "onDiscoveryResult failed", new Object[0]);
            }
        }

        @Override // rb.f
        public void onEndpointFound(C3154a c3154a, int i10) {
            if (FragmentCinemasterProcess.this.isAdded()) {
                G.a();
                String str = c3154a.f27475a;
                if (str == null || str.isEmpty()) {
                    return;
                }
                try {
                    if (InetAddress.getByName(str) instanceof Inet4Address) {
                        Map map = FragmentCinemasterProcess.this.mRemoteDeviceCache;
                        String str2 = c3154a.b;
                        I0.c cVar = (I0.c) map.get(str2);
                        if (cVar == null) {
                            cVar = new I0.c(str, c3154a.f27476c);
                            cVar.e = str;
                            FragmentCinemasterProcess.this.mRemoteDeviceCache.put(str2, cVar);
                        }
                        FragmentCinemasterProcess.this.handleEndpointFound(cVar);
                        Ib.i iVar = new Ib.i();
                        iVar.f3746a = "key_multi_link_click";
                        Ib.g gVar = new Ib.g();
                        gVar.f3742a = new LinkedHashMap();
                        gVar.b = new LinkedHashMap();
                        gVar.e = new LinkedHashMap();
                        iVar.b = gVar;
                        S.l(iVar, "attr_feature_name", i10 == 1 ? "lyra" : "idm", "attr_module_name", "M_cinemaster_");
                        return;
                    }
                } catch (UnknownHostException unused) {
                    Log.d("NetworkUtils", "Failed to detect ip version", new Object[0]);
                }
                Log.d(((BaseFragmentV2) FragmentCinemasterProcess.this).TAG, "Only Ipv4 is supported", new Object[0]);
            }
        }

        @Override // rb.f
        public void onEndpointLost(C3154a c3154a) {
            if (FragmentCinemasterProcess.this.isAdded()) {
                G.a();
                I0.c cVar = (I0.c) FragmentCinemasterProcess.this.mRemoteDeviceCache.get(c3154a.b);
                if (cVar == null || TextUtils.isEmpty(cVar.e) || FragmentCinemasterProcess.IGNORE_ENDPOINT_LOST_EVENT) {
                    return;
                }
                FragmentCinemasterProcess.this.handleEndpointLost(cVar);
            }
        }

        @Override // rb.f
        public void onServiceBind() {
            if (FragmentCinemasterProcess.this.isAdded()) {
                G.a();
                Z.a.i().m("pref_cinemaster_online_state", true);
                y9.i.b(Global.getApplication(), 4);
                if (FragmentCinemasterProcess.this.mCinePopupView != null) {
                    FragmentCinemasterProcess.this.mCinePopupView.showResultStatue(true);
                    FragmentCinemasterProcess.this.mCinePopupView.hideView();
                    FragmentCinemasterProcess.this.changeCaptureViewViewAccessibility(true);
                }
                if (FragmentCinemasterProcess.this.mNetworkStateManager != null && FragmentCinemasterProcess.this.mNetworkStateManager.k() == 2) {
                    FragmentCinemasterProcess.this.showClient();
                }
                FragmentCinemasterProcess.this.showBindSuccessToast();
                FragmentActivity activity = FragmentCinemasterProcess.this.getActivity();
                boolean z4 = activity != null && pb.b.c(activity);
                Log.d(((BaseFragmentV2) FragmentCinemasterProcess.this).TAG, O.b("onServiceBind: wifi24g = ", z4), new Object[0]);
                if (z4 && s0.f21930K) {
                    c1.impl().ifPresent(new r(String.format(FragmentCinemasterProcess.this.getResources().getString(R.string.f_5), "5"), 0));
                    s0.f21930K = false;
                }
            }
        }

        @Override // rb.f
        public void onServiceError(int i10, String str) {
            if (FragmentCinemasterProcess.this.isAdded()) {
                G.a();
                FragmentCinemasterProcess.this.showErrorToast();
                FragmentCinemasterProcess.this.stopConnectManager();
                Q3 streamingController = FragmentCinemasterProcess.this.getStreamingController();
                if (streamingController != null) {
                    streamingController.h();
                }
                B.impl().ifPresent(new V1.p(5));
            }
        }

        @Override // rb.f
        public void onServiceUnbind() {
            if (FragmentCinemasterProcess.this.isAdded()) {
                G.a();
                if (FragmentCinemasterProcess.this.mCinePopupView != null) {
                    FragmentCinemasterProcess.this.mCinePopupView.showResultStatue(false);
                }
                B.impl().ifPresent(new V1.p(5));
            }
        }
    }

    private Optional<J> getModule() {
        return Optional.ofNullable((Camera) getActivity()).map(new C0737w0(2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public Q3 getStreamingController() {
        return (Q3) Optional.ofNullable(getActivity()).map(new C0635v(18)).map(new C0627t1(15)).orElse(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleEndpointFound(@NonNull final I0.c cVar) {
        CinemasterClient.impl().ifPresent(new Consumer() { // from class: com.android.camera2.compat.theme.custom.mm.cinemaster.m
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f17289a.lambda$handleEndpointFound$20(cVar, (CinemasterClient) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleEndpointLost(@NonNull I0.c cVar) {
        CinemasterClient.impl().ifPresent(new l(0, this, cVar));
        rb.e eVar = this.mNetworkStateManager;
        if (eVar != null) {
            eVar.p();
        }
    }

    private void handleStartIDM(int i10) {
        if (i10 != 1) {
            startConnectManager(false);
            return;
        }
        Q3 streamingController = getStreamingController();
        if (streamingController == null) {
            showErrorToast();
        } else {
            streamingController.g(true);
            startConnectManager(true);
        }
    }

    private void initListener() {
        this.mCinePopupView.setClickEventListener(new C0559f2(this, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ActivityBase lambda$getStreamingController$28(FragmentActivity fragmentActivity) {
        return (ActivityBase) fragmentActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$handleEndpointFound$19(I0.c cVar) {
        return this.mRejectedRemoteDeviceSet.contains(cVar.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleEndpointFound$20(I0.c cVar, CinemasterClient cinemasterClient) {
        cinemasterClient.handleEndpointFound(cVar);
        Set<I0.c> cameraDeviceList = cinemasterClient.getCameraDeviceList();
        if (!cameraDeviceList.isEmpty() && !this.mRejectedRemoteDeviceSet.isEmpty()) {
            cameraDeviceList.removeIf(new U1.f(this, 2));
        }
        this.mCinePopupView.refreshCameraDeviceList(cameraDeviceList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$handleEndpointLost$21(I0.c cVar) {
        return this.mRejectedRemoteDeviceSet.contains(cVar.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleEndpointLost$22(I0.c cVar, CinemasterClient cinemasterClient) {
        cinemasterClient.handleEndpointLost(cVar);
        Set<I0.c> cameraDeviceList = cinemasterClient.getCameraDeviceList();
        if (!cameraDeviceList.isEmpty() && !this.mRejectedRemoteDeviceSet.isEmpty()) {
            cameraDeviceList.removeIf(new U(this, 2));
        }
        this.mCinePopupView.refreshCameraDeviceList(cameraDeviceList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$hideClient$10(InterfaceC1065d0 interfaceC1065d0) {
        if (interfaceC1065d0.Wb(7, -8)) {
            return;
        }
        interfaceC1065d0.H2(7, 1, 20);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$hideClient$11(J j10) {
        if (j10 instanceof VideoModule) {
            ((VideoModule) j10).resumePreview();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$hideClient$8(e1 e1Var) {
        e1Var.showTopBar(true, new int[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$hidePopupBottom$13(InterfaceC1065d0 interfaceC1065d0) {
        o3.o oVar = new o3.o();
        oVar.c(-1, -1, 24);
        oVar.f27103c = new x();
        interfaceC1065d0.Bd(oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initListener$2(int i10, boolean z4, boolean z7, boolean z10) {
        if (getContext() == null) {
            return;
        }
        if (!Eh.a.e()) {
            showVideoCastDialog();
            CinePopupView cinePopupView = this.mCinePopupView;
            if (cinePopupView != null) {
                cinePopupView.showResultStatue(false);
                return;
            }
            return;
        }
        this.mCheckType = i10;
        this.mIsRemoteControl = z4;
        this.mIsScreenPromptEnable = z7;
        if (z10) {
            this.mCinePopupView.refreshCameraDeviceList(Collections.emptySet());
            stopMonitorConnect();
        } else {
            handleStartIDM(i10);
        }
        InterfaceC1086o.impl().ifPresent(new Vc.a(10));
        String str = i10 == 1 ? "camera" : a.C0282a.b;
        String strC = i10 == 1 ? "null" : V.c(this.mIsRemoteControl);
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_multi_link_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Nb.a(TtmlNode.START, str, strC));
        iVar.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        hidePopupBottom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onRemoteCameraStateChanged$16(I0.c cVar) {
        return this.mRejectedRemoteDeviceSet.contains(cVar.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRemoteCameraStateChanged$17(CinemasterClient cinemasterClient) {
        Set<I0.c> cameraDeviceList = cinemasterClient.getCameraDeviceList();
        if (!cameraDeviceList.isEmpty() && !this.mRejectedRemoteDeviceSet.isEmpty()) {
            cameraDeviceList.removeIf(new C0701k0(this, 2));
        }
        this.mCinePopupView.refreshCameraDeviceList(cameraDeviceList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showClient$4(e1 e1Var) {
        e1Var.hideTopBar(false, new int[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showClient$5(J j10) {
        if (j10 instanceof VideoModule) {
            VideoModule videoModule = (VideoModule) j10;
            videoModule.pausePreview();
            videoModule.updateFlashPreference();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showClient$6(InterfaceC1065d0 interfaceC1065d0) {
        if (interfaceC1065d0.Wb(7, -8)) {
            interfaceC1065d0.H2(7, 1, 21);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showExitDialog$25(boolean z4) {
        this.mCinePopupView.refreshCameraDeviceList(Collections.emptySet());
        stopMonitorConnect();
        if (z4) {
            InterfaceC1108z0.impl().ifPresent(new V1.p(0));
        }
        AlertDialog alertDialog = this.mExitDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        B.impl().ifPresent(new Zc.c(17));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showExitDialog$26() {
        AlertDialog alertDialog = this.mExitDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showExitDialog$27(DialogInterface dialogInterface) {
        this.mExitDialog = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$showPopupBottom$12(InterfaceC1065d0 interfaceC1065d0) {
        o3.o oVar = new o3.o();
        oVar.c(8, interfaceC1065d0.y5(9) + interfaceC1065d0.y5(8), 24);
        oVar.f27103c = new x();
        interfaceC1065d0.Bd(oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showRotateToast$23(String str) {
        if (isAdded()) {
            this.mCinePopupView.announceForAccessibility(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showBindSuccessToast() {
        if (this.mCheckType == 0) {
            showRotateToast(getString(R.string.fe9));
        } else {
            showRotateToast(getString(R.string.fe8));
        }
        trackClickMiShotStartState(this.mCheckType == 1 ? "camera" : a.C0282a.b, "land");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showErrorToast() {
        if (this.mCheckType == 0) {
            showRotateToast(getString(R.string.fe7));
        } else {
            showRotateToast(getString(R.string.fe6));
        }
        trackClickMiShotStartState(this.mCheckType == 1 ? "camera" : a.C0282a.b, "fail");
    }

    private void showExitDialog(final boolean z4) {
        Log.d(this.TAG, O.b("showExitDialog: ", z4), new Object[0]);
        FragmentActivity activity = getActivity();
        int degree = getDegree();
        View viewInflate = activity.getLayoutInflater().inflate(R.layout.em1, (ViewGroup) activity.getWindow().getDecorView());
        viewInflate.findViewById(R.id.rotate_dialog_root_layout);
        RotateLayout rotateLayout = (RotateLayout) viewInflate.findViewById(R.id.rotate_dialog_layout);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(activity, android.R.anim.fade_in);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(activity, android.R.anim.fade_out);
        if (animationLoadAnimation != null) {
            animationLoadAnimation.setDuration(150L);
        }
        if (animationLoadAnimation2 != null) {
            animationLoadAnimation2.setDuration(150L);
        }
        int i10 = degree % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        if (rotateLayout.f16512a != i10) {
            rotateLayout.f16512a = i10;
            rotateLayout.requestLayout();
        }
        AlertDialog alertDialogB = Xb.p.b(getContext(), null, getString(R.string.f9u), getString(R.string.f9t), new Runnable() { // from class: com.android.camera2.compat.theme.custom.mm.cinemaster.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f17290a.lambda$showExitDialog$25(z4);
            }
        }, null, null, getString(R.string.f9s), new Z(this, 20));
        this.mExitDialog = alertDialogB;
        alertDialogB.setOnDismissListener(new q(this, 0));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void showRotateToast(int i10) {
        showRotateToast(getString(i10));
    }

    private void showVideoCastDialog() {
        if (getActivity() == null) {
            return;
        }
        AlertDialog alertDialog = this.mVideoCastDialog;
        if (alertDialog == null || !alertDialog.isShowing()) {
            AlertDialog.a aVar = new AlertDialog.a(getActivity());
            aVar.H(R.string.fe5);
            aVar.n(C3594c.f29867m ? R.string.f9v : R.string.f9w);
            aVar.B(R.string.ffs, new o());
            aVar.w(new p());
            this.mVideoCastDialog = aVar.L();
        }
    }

    private void startConnectManager(boolean z4) {
        v.n0(Integer.parseInt("-1"));
        InterfaceC1087o0.impl().ifPresent(new V1.p(21));
        this.mIpAddress = pb.b.a();
        if (z4) {
            this.mNetworkStateManager = rb.e.o(Global.getApplication(), 1, (byte) 0);
        } else {
            this.mNetworkStateManager = rb.e.o(Global.getApplication(), 2, (byte) 2);
        }
        this.mNetworkStateManager.n(this.mNetworkStateCallback);
        this.mNetworkStateManager.i();
        this.mNetworkStateManager.e(47806);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopConnectManager() {
        Z.a.i().m("pref_cinemaster_online_state", false);
        this.mRemoteDeviceCache.clear();
        this.mRejectedRemoteDeviceSet.clear();
        if (this.mNetworkStateManager != null) {
            Log.d(this.TAG, "stopIDMManager", new Object[0]);
            this.mNetworkStateManager.q(this.mNetworkStateCallback);
            this.mNetworkStateManager.u();
            this.mNetworkStateManager = null;
        }
        trackClickMiShotStartState(this.mCheckType == 1 ? "camera" : a.C0282a.b, TtmlNode.END);
        Application application = Global.getApplication();
        boolean z4 = C3593b.f29847h;
        C0491 c0491 = C3593b.C0436b.f29857a.e;
        c0491.getClass();
        if (c0491 instanceof C0479) {
            Log.d("Utils", "closeLowLatency", new Object[0]);
            y9.i.b(application, 1);
        }
    }

    private void stopMonitorConnect() {
        if (this.mCheckType == 0) {
            Log.d(this.TAG, "stopMonitorConnect: role = monitor", new Object[0]);
            hideClient();
            AutoLockManager.a().b();
            getModule().ifPresent(new C1528o(6));
            return;
        }
        Log.d(this.TAG, "stopMonitorConnect: role = camera", new Object[0]);
        stopConnectManager();
        getModule().ifPresent(new a2.e(20));
        Q3 streamingController = getStreamingController();
        if (streamingController != null) {
            streamingController.h();
        }
        CinePopupView cinePopupView = this.mCinePopupView;
        if (cinePopupView != null) {
            cinePopupView.showResultStatue(false);
        }
        this.mMonitorDeviceList.clear();
        if (Z3.a.i()) {
            return;
        }
        B.impl().ifPresent(new V1.p(5));
    }

    private static void trackClickMiShotStartState(String str, String str2) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_multi_link_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Nb.a(str2, str, null));
        iVar.c("M_cinemaster_", "attr_module_name");
        iVar.d();
    }

    @Override // com.android.camera.fragment.N
    public void changeCaptureViewViewAccessibility(boolean z4) {
        super.changeCaptureViewViewAccessibility(z4);
        InterfaceC1087o0.impl().ifPresent(new C0548d1(z4, 8));
        InterfaceC1096t0.impl().ifPresent(new C0685g0(z4, 2));
    }

    @Override // V3.InterfaceC1097u
    public int getCheckType() {
        return this.mCheckType;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public int getB() {
        return -11;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public int getLayoutResourceId() {
        return R.layout.e_f;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public String getLogTag() {
        return "FragmentCinemasterProcess";
    }

    @Override // V3.InterfaceC1097u
    public int getMonitorCount() {
        return this.mMonitorDeviceList.size();
    }

    @Override // V3.InterfaceC1097u
    public boolean handleExitRequest(boolean z4) {
        Log.d(this.TAG, "handleExitRequest", new Object[0]);
        if (this.mNetworkStateManager == null) {
            return false;
        }
        showExitDialog(z4);
        return true;
    }

    public void hideClient() {
        Log.d(this.TAG, "hideClient", new Object[0]);
        if (isAdded()) {
            this.mIsClientShow = false;
            stopConnectManager();
            CinePopupView cinePopupView = this.mCinePopupView;
            if (cinePopupView != null) {
                cinePopupView.showResultStatue(false);
            }
            CinemasterClient.impl().ifPresent(new Uc.b(25));
            e1.impl().ifPresent(new Y1.d(17));
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.f4() && com.android.camera.data.data.j.I()) {
                L0.impl().ifPresent(new com.android.camera.features.mode.capture.j(18));
            }
            InterfaceC1065d0.impl().ifPresent(new Qc.c(29));
            getModule().ifPresent(new V1.v(28));
            u.c(getChildFragmentManager(), String.valueOf(-10));
        }
    }

    @Override // V3.InterfaceC1097u
    public boolean hideGuide() {
        if (!isAdded()) {
            return false;
        }
        boolean zC = u.c(getChildFragmentManager(), String.valueOf(-9));
        if (zC) {
            getBaseModule().ifPresent(new s(14, (byte) 0));
        }
        return zC;
    }

    @Override // V3.InterfaceC1097u
    public void hidePopupBottom() {
        CinePopupView cinePopupView = this.mCinePopupView;
        if (cinePopupView != null) {
            cinePopupView.hideView();
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.d()) {
                InterfaceC1065d0.impl().ifPresent(new i1(22));
            }
            if (!v.w()) {
                B.impl().ifPresent(new a2.i(18));
            }
            changeCaptureViewViewAccessibility(true);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        Log.d(this.TAG, "initView", new Object[0]);
        CinePopupView cinePopupView = (CinePopupView) view.findViewById(R.id.cine_popup_view);
        this.mCinePopupView = cinePopupView;
        cinePopupView.setDegree(getDegree());
        this.mCinePopupView.setOnClickListener(new W5.a(this, 3));
        this.mCheckType = this.mCinePopupView.getCheckedType();
        this.mIsScreenPromptEnable = this.mCinePopupView.getScreenPromptEnable();
        initListener();
        provideAnimateElement(this.mCurrentMode, null, 8);
    }

    @Override // V3.InterfaceC1097u
    public boolean isBottomShow() {
        CinePopupView cinePopupView = this.mCinePopupView;
        return cinePopupView != null && cinePopupView.getVisibility() == 0;
    }

    @Override // V3.InterfaceC1097u
    public boolean isClientVisible() {
        return this.mIsClientShow;
    }

    @Override // V3.InterfaceC1097u
    public boolean isGuideShown() {
        Fragment fragmentFindFragmentByTag;
        return isAdded() && (fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(String.valueOf(-9))) != null && fragmentFindFragmentByTag.isAdded();
    }

    @Override // V3.InterfaceC1097u
    public boolean isRemoteControl() {
        return this.mIsRemoteControl;
    }

    @Override // V3.InterfaceC1097u
    public boolean isRemoteRecoding() {
        return ((Boolean) CinemasterClient.impl().map(new C0586l(14)).orElse(Boolean.FALSE)).booleanValue();
    }

    public boolean isScreenPrompt() {
        return this.mIsScreenPromptEnable;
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
        Log.d(this.TAG, "onDestroy", new Object[0]);
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Log.d(this.TAG, "onDestroyView", new Object[0]);
        this.mIsClientShow = false;
        f0 f0VarA = f0.a(getActivity());
        Handler handler = f0VarA.f16913c;
        if (handler != null) {
            f0.a aVar = f0VarA.d;
            handler.removeCallbacks(aVar);
            handler.post(aVar);
        }
        stopConnectManager();
        Q3 streamingController = getStreamingController();
        if (streamingController != null) {
            streamingController.h();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Log.d(this.TAG, "onPause", new Object[0]);
        hideGuide();
    }

    @Override // V3.InterfaceC1097u
    public void onRemoteCameraStateChanged(String str, int i10) {
        I0.c next;
        Log.d(this.TAG, "onRemoteCameraStateChanged: ip = " + C3377a.d(str) + ", state = " + i10, new Object[0]);
        if (i10 == 2) {
            this.mRejectedRemoteDeviceSet.add(str);
            CinemasterClient.impl().ifPresent(new H0(this, 17));
            return;
        }
        if (i10 == 0) {
            Iterator<I0.c> it = this.mRemoteDeviceCache.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next != null && str.equals(next.e)) {
                    break;
                }
            }
            if (next != null) {
                handleEndpointLost(next);
            }
        }
    }

    @Override // V3.InterfaceC1097u
    public void onRemoteMonitorStateChanged(String str, int i10) {
        Log.d(this.TAG, "onRemoteMonitorStateChanged: ip = " + C3377a.d(str) + ", state = " + i10, new Object[0]);
        rb.e eVar = this.mNetworkStateManager;
        if (eVar == null || eVar.k() != 1 || getContext() == null) {
            return;
        }
        if (i10 != 1) {
            this.mMonitorDeviceList.remove(str);
            if (Eh.a.e()) {
                showRotateToast(R.string.f_3);
            }
        } else if (this.mMonitorDeviceList.size() >= 4) {
            showRotateToast(getResources().getQuantityString(R.plurals.eot, 4, 4));
            return;
        } else if (!this.mMonitorDeviceList.contains(str)) {
            this.mMonitorDeviceList.add(str);
        }
        CinePopupView cinePopupView = this.mCinePopupView;
        if (cinePopupView != null) {
            cinePopupView.refreshMonitorDeviceList(this.mMonitorDeviceList);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        Q3 streamingController;
        super.onResume();
        Log.d(this.TAG, "onResume", new Object[0]);
        CinePopupView cinePopupView = this.mCinePopupView;
        if (cinePopupView != null) {
            cinePopupView.hideView();
            changeCaptureViewViewAccessibility(true);
        }
        rb.e eVar = this.mNetworkStateManager;
        if (eVar != null && eVar.k() == 1 && (streamingController = getStreamingController()) != null) {
            streamingController.g(true);
        }
        c1.impl().ifPresent(new a2.d(16));
    }

    @Override // V3.InterfaceC1097u
    public void onWiFiLost() {
        if (isAdded()) {
            stopMonitorConnect();
            showRotateToast(R.string.f9z);
            showPopupBottom();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        Q3 streamingController = getStreamingController();
        boolean z4 = i11 == 4;
        if (i11 == 8 && i10 != 180) {
            z4 = true;
        }
        if (z4) {
            stopConnectManager();
            if (streamingController != null) {
                streamingController.h();
            }
            Log.d(this.TAG, "provideAnimateElement: stop streaming", new Object[0]);
        } else if (v.w() && i11 == 8) {
            if (streamingController != null) {
                streamingController.g(true);
                startConnectManager(true);
            }
            Log.d(this.TAG, "provideAnimateElement: start streaming", new Object[0]);
        }
        CinePopupView cinePopupView = this.mCinePopupView;
        if (cinePopupView != null) {
            cinePopupView.updateColor();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        CinePopupView cinePopupView = this.mCinePopupView;
        if (cinePopupView != null) {
            cinePopupView.setDegree(getDegree());
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void register(S3.f fVar) {
        super.register(fVar);
        Log.d(this.TAG, "register", new Object[0]);
        ((S3.g) fVar).a(InterfaceC1097u.class, this);
    }

    public void showClient() {
        byte b = 0;
        if (isAdded()) {
            Log.d(this.TAG, "showClient", new Object[0]);
            Optional<CinemasterClient> optionalImpl = CinemasterClient.impl();
            if (optionalImpl.isPresent()) {
                optionalImpl.get().show();
                return;
            }
            e1.impl().ifPresent(new s(13, b));
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.f4() && com.android.camera.data.data.j.I()) {
                L0.impl().ifPresent(new P0(b));
            }
            this.mIsClientShow = true;
            getModule().ifPresent(new a2.e(19));
            InterfaceC1065d0.impl().ifPresent(new Zc.c(16));
            FragmentCinemasterClient fragmentCinemasterClient = new FragmentCinemasterClient();
            fragmentCinemasterClient.setContainerType(getContainerType());
            u.b(getChildFragmentManager(), R.id.cinemaster_client_fragment, fragmentCinemasterClient, fragmentCinemasterClient.getFragmentTag());
        }
    }

    @Override // V3.InterfaceC1097u
    public void showPopupBottom() {
        Log.d(this.TAG, "showPopupBottom", new Object[0]);
        CinePopupView cinePopupView = this.mCinePopupView;
        if (cinePopupView != null) {
            cinePopupView.setIpAddress(this.mIpAddress);
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.d()) {
                InterfaceC1065d0.impl().ifPresent(new com.android.camera.features.mode.capture.p(15));
            }
            this.mCinePopupView.showView();
            this.mCinePopupView.setDegree(getDegree());
            if (C0628t2.f402f.d) {
                changeCaptureViewViewAccessibility(false);
                this.mCinePopupView.sendAccessibilityEvent(128);
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void unRegister(S3.f fVar) {
        Log.d(this.TAG, "unRegister", new Object[0]);
        super.unRegister(fVar);
        ((S3.g) fVar).b(InterfaceC1097u.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateView(View view, @Nullable Bundle bundle) {
        Log.d(this.TAG, "updateView", new Object[0]);
        if (C3290b.b()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                if (C3290b.e() && C3594c.f29859c) {
                    if (C3294f.f28108n) {
                        Log.d(this.TAG, "updateView: pad landscape", new Object[0]);
                        this.mCinePopupView.setShowDirection(1);
                        return;
                    } else {
                        Log.d(this.TAG, "updateView: pad portrait", new Object[0]);
                        this.mCinePopupView.setShowDirection(0);
                        return;
                    }
                }
                if (C3290b.d()) {
                    Log.d(this.TAG, "updateView: pad = 4:3", new Object[0]);
                    return;
                }
                if (C3290b.P()) {
                    this.mCinePopupView.setShowDirection(2);
                    Log.d(this.TAG, "updateView: fold laptop", new Object[0]);
                    return;
                } else if (C3294f.f28108n) {
                    this.mCinePopupView.setShowDirection(1);
                    Log.d(this.TAG, "updateView: pad < 4:3 e.g.:L81 landscape", new Object[0]);
                    return;
                } else {
                    this.mCinePopupView.setShowDirection(0);
                    Log.d(this.TAG, "updateView: pad < 4:3 e.g.:L81 portrait", new Object[0]);
                    return;
                }
            }
        }
        if (C3290b.f()) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.k0();
        }
        Log.d(this.TAG, "updateView: normal screen", new Object[0]);
        this.mCinePopupView.setShowDirection(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private void showRotateToast(String str) {
        Log.d(this.TAG, "showRotateToast: mDegree = " + getDegree(), new Object[0]);
        int degree = getDegree();
        f0.a(getActivity()).b(360 - getDegree(), degree >= 270 ? GravityCompat.END : degree >= 180 ? 48 : degree >= 90 ? GravityCompat.START : 80, str, 1500L);
        CinePopupView cinePopupView = this.mCinePopupView;
        if (cinePopupView == null || !C0628t2.f402f.d) {
            return;
        }
        cinePopupView.postDelayed(new A1(8, this, str), 500L);
    }
}
