package com.android.camera2.compat.theme.custom.mm.cinemaster;

import A.C0558f1;
import A.C0620s;
import A.C0628t2;
import A3.B;
import A3.C0671c2;
import A3.C0725s0;
import A3.C0737w0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1096t0;
import V3.InterfaceC1097u;
import Xb.G;
import Xb.I;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import com.android.camera.AutoLockManager;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.N;
import com.android.camera.fragment.top.C1528o;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import com.android.camera.ui.CameraSnapView;
import com.android.camera.ui.f0;
import com.android.camera.ui.j0;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicAdapter;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicIndicator;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicView;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.StreamTextureView;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.basic.Global;
import f0.v0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import s0.C3290b;
import s0.C3294f;
import tb.C3377a;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentCinemasterClient extends BaseFragment implements CinemasterClient, MagicView.OnModeChangeListener, MagicView.OnScrollIndexListener, MagicView.OnRemoteStateListener, N {
    private ImageButton mCloseButton;
    private ImageView mIconModify;
    private MagicIndicator mIndicator;
    private ViewGroup mLayoutSwitch;
    private MagicAdapter mMagicAdapter;
    private MagicView mMagicView;
    private boolean mRemoteControlAllowed;
    private View mRootView;
    private ImageButton mSetupButton;
    private CameraSnapView mSnapView;
    private TextView mTipsView;
    private LinearLayout mTopMenuLayout;

    private Optional<J> getModule() {
        return Optional.ofNullable((Camera) getActivity()).map(new C0737w0(2));
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    private void handlePadOrFoldFit() {
        refreshTopMenu();
        refreshIndicator();
        refreshSnapView();
        refreshIconModify();
        this.mMagicView.setPadOrFold(true);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mMagicView.getLayoutParams();
        layoutParams.topMargin = 0;
        layoutParams.addRule(13);
        if (C3294f.f28108n) {
            Log.d(this.TAG, "handlePadOrFoldFit: pad or fold landscape", new Object[0]);
            this.mTipsView.setRotation(0.0f);
            this.mMagicView.setLandscape(true);
            this.mMagicView.setRotation(0.0f);
            this.mMagicView.setAspectRatio(1.7777778f);
        } else {
            Log.d(this.TAG, "handlePadOrFoldFit: pad or fold portrait", new Object[0]);
            this.mMagicView.setLandscape(false);
            this.mMagicView.setRotation(0.0f);
            this.mMagicView.setAspectRatio(0.5625f);
        }
        this.mRootView.requestLayout();
    }

    private void initListener() {
        this.mCloseButton.setOnClickListener(new j(0));
        this.mSetupButton.setOnClickListener(new k(0));
        this.mIconModify.setOnClickListener(new X1.f(this, 1));
        this.mMagicView.addModeChangeListener(this);
        this.mMagicView.addScrollIndexListener(this);
        this.mMagicView.addRemoteStateListener(this);
        CameraSnapView cameraSnapView = this.mSnapView;
        v0 v0VarB = v0.b(164);
        v0VarB.e = C0671c2.l(164, -1);
        v0VarB.d = false;
        cameraSnapView.setParameters(v0VarB);
        this.mSnapView.setSnapListener(new j0() { // from class: com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterClient.1
            @Override // com.android.camera.ui.j0
            public boolean blockSnap() {
                return false;
            }

            @Override // com.android.camera.ui.j0
            public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
                return false;
            }

            @Override // com.android.camera.ui.j0
            public boolean canMultiCaptureByRunningCondition() {
                return false;
            }

            @Override // com.android.camera.ui.j0
            public Boolean canMultiCaptureByStableCondition() {
                return null;
            }

            @Override // com.android.camera.ui.j0
            public boolean canSnap() {
                return false;
            }

            @Override // com.android.camera.ui.j0
            public /* bridge */ /* synthetic */ int getDragCondition() {
                return 0;
            }

            @Override // com.android.camera.ui.j0
            public /* bridge */ /* synthetic */ boolean handleDragCondition(float f10, float f11, boolean z4) {
                return false;
            }

            @Override // com.android.camera.ui.j0
            public boolean isFeatureEnable() {
                return true;
            }

            @Override // com.android.camera.ui.j0
            public /* bridge */ /* synthetic */ void onSnapCancelOut() {
            }

            @Override // com.android.camera.ui.j0
            public void onSnapClick() {
                Log.d(((BaseFragmentV2) FragmentCinemasterClient.this).TAG, "onSnapClick: ", new Object[0]);
                FragmentCinemasterClient.this.mMagicAdapter.startOrStopRecording(FragmentCinemasterClient.this.mMagicView.getLayoutType(), FragmentCinemasterClient.this.mMagicView.getCurrentIp());
            }

            @Override // com.android.camera.ui.j0
            public void onSnapDragging() {
            }

            @Override // com.android.camera.ui.j0
            public /* bridge */ /* synthetic */ void onSnapForceUp() {
            }

            @Override // com.android.camera.ui.j0
            public void onSnapLongPress() {
            }

            @Override // com.android.camera.ui.j0
            public void onSnapLongPressCancelIn() {
            }

            @Override // com.android.camera.ui.j0
            public void onSnapLongPressCancelOut() {
            }

            @Override // com.android.camera.ui.j0
            public void onSnapPrepare() {
            }

            @Override // com.android.camera.ui.j0
            public /* bridge */ /* synthetic */ void onSuspendShutterDown() {
            }

            @Override // com.android.camera.ui.j0
            public void onTrackSnapMissTaken(long j10) {
            }

            @Override // com.android.camera.ui.j0
            public void onTrackSnapTaken(long j10) {
            }

            @Override // com.android.camera.ui.j0
            public /* bridge */ /* synthetic */ void recordTouchDownTime() {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initListener$2(View view) {
        InterfaceC1097u.impl().ifPresent(new Zc.c(15));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initListener$3(View view) {
        InterfaceC1097u.impl().ifPresent(new C0558f1(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initListener$4(View view) {
        this.mMagicView.toggleShowMode();
        this.mIndicator.toggleShowMode();
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_multi_link_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Nb.c("attr_compose_type", "click"));
        int size = this.mMagicAdapter.getDeviceList().size();
        iVar.c(size != 0 ? size != 2 ? size != 3 ? size != 4 ? "full" : "quarter" : "trisection" : "bisect" : "none", "attr_compose_type");
        iVar.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(InterfaceC1097u interfaceC1097u) {
        this.mRemoteControlAllowed = interfaceC1097u.isRemoteControl();
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    private void refreshIconModify() {
        if (getContext() == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mLayoutSwitch.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.mSnapView.getLayoutParams();
        layoutParams.height = layoutParams2.height;
        layoutParams.width = layoutParams2.width;
        if (!C3294f.f28108n) {
            if (I.b(getContext())) {
                layoutParams.removeRule(10);
                layoutParams.addRule(20);
                layoutParams.addRule(12);
                layoutParams.rightMargin = getResources().getDimensionPixelSize(R.dimen.cvj) + ((C3294f.f28103i - ((C3294f.f28102h * 9) / 16)) / 2);
            } else {
                layoutParams.removeRule(21);
                layoutParams.addRule(20);
                layoutParams.addRule(12);
                layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.cvj) + ((C3294f.f28103i - ((C3294f.f28102h * 9) / 16)) / 2);
            }
            layoutParams.bottomMargin = C3294f.v() ? 0 : Math.round(C3290b.h() * 0.3f);
            return;
        }
        if (I.b(getContext())) {
            layoutParams.removeRule(12);
            layoutParams.addRule(10);
            layoutParams.addRule(20);
            layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.cvj) + ((C3294f.f28103i - ((C3294f.f28102h * 9) / 16)) / 2);
        } else {
            layoutParams.removeRule(20);
            layoutParams.addRule(12);
            layoutParams.addRule(21);
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.cvj) + ((C3294f.f28103i - ((C3294f.f28102h * 9) / 16)) / 2);
        }
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    private void refreshIndicator() {
        if (C3294f.f28108n) {
            this.mIndicator.setDegree(0);
            this.mIndicator.setOrientation(1);
            this.mIndicator.setGravity(17);
            this.mIndicator.setLayoutDirection(0);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mIndicator.getLayoutParams();
            layoutParams.width = C3290b.E();
            layoutParams.height = -2;
            layoutParams.leftMargin = 0;
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.cw1) + ((C3294f.f28103i - ((C3294f.f28102h * 9) / 16)) / 2);
            layoutParams.removeRule(20);
            layoutParams.addRule(12);
            return;
        }
        this.mIndicator.setDegree(90);
        this.mIndicator.setOrientation(0);
        this.mIndicator.setGravity(17);
        this.mIndicator.setLayoutDirection(1);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.mIndicator.getLayoutParams();
        layoutParams2.width = -2;
        layoutParams2.height = C3290b.E();
        layoutParams2.topMargin = 0;
        layoutParams2.bottomMargin = 0;
        layoutParams2.leftMargin = getResources().getDimensionPixelSize(R.dimen.cw1) + ((C3294f.f28103i - ((C3294f.f28102h * 9) / 16)) / 2);
        layoutParams2.removeRule(12);
        layoutParams2.addRule(20);
    }

    private void refreshSetupView() {
        if (this.mMagicAdapter.getDeviceList().size() > 0) {
            this.mSetupButton.setImageResource(R.drawable.ic_vector_cine_popup_connect_view_green_mm);
        } else {
            this.mSetupButton.setImageResource(R.drawable.ic_vector_cine_popup_connect_view_mm);
        }
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    private void refreshSnapView() {
        if (getContext() == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mSnapView.getLayoutParams();
        if (!C3294f.f28108n) {
            if (I.b(getContext())) {
                layoutParams.removeRule(20);
                layoutParams.addRule(12);
                layoutParams.addRule(21);
                layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.cvj) + ((C3294f.f28103i - ((C3294f.f28102h * 9) / 16)) / 2);
            } else {
                layoutParams.removeRule(10);
                layoutParams.addRule(12);
                layoutParams.addRule(21);
                layoutParams.rightMargin = getResources().getDimensionPixelSize(R.dimen.cvj) + ((C3294f.f28103i - ((C3294f.f28102h * 9) / 16)) / 2);
            }
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.cvl) + C3294f.i();
            return;
        }
        if (I.b(getContext())) {
            layoutParams.removeRule(21);
            layoutParams.addRule(12);
            layoutParams.addRule(20);
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.cvj) + ((C3294f.f28103i - ((C3294f.f28102h * 9) / 16)) / 2);
        } else {
            layoutParams.removeRule(12);
            layoutParams.addRule(10);
            layoutParams.addRule(21);
            layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.cvj) + ((C3294f.f28103i - ((C3294f.f28102h * 9) / 16)) / 2);
        }
        layoutParams.rightMargin = getResources().getDimensionPixelSize(R.dimen.cvl) + C3294f.i();
        layoutParams.leftMargin = 0;
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    private void refreshTopMenu() {
        this.mTopMenuLayout.setBackgroundColor(ContextCompat.getColor(Global.getApplication(), R.color.transparent));
        if (C3294f.f28108n) {
            refreshTopMenuLand();
        } else {
            refreshTopMenuPor();
        }
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    private void refreshTopMenuLand() {
        if (I.b(getContext())) {
            this.mTopMenuLayout.setOrientation(1);
            this.mTopMenuLayout.setGravity(81);
            this.mTopMenuLayout.setRotation(0.0f);
            this.mSetupButton.setRotation(0.0f);
        } else {
            this.mTopMenuLayout.setOrientation(1);
            this.mTopMenuLayout.setGravity(49);
            this.mTopMenuLayout.setRotation(180.0f);
            this.mSetupButton.setRotation(180.0f);
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mTopMenuLayout.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.width = C3290b.E();
        if (I.b(getContext())) {
            layoutParams.bottomMargin = (C3294f.f28103i - ((C3294f.f28102h * 9) / 16)) / 2;
        } else {
            layoutParams.topMargin = (C3294f.f28103i - ((C3294f.f28102h * 9) / 16)) / 2;
        }
        layoutParams.leftMargin = 0;
        if (!I.b(getContext())) {
            layoutParams.removeRule(21);
            layoutParams.addRule(20);
        } else {
            layoutParams.removeRule(20);
            layoutParams.addRule(21);
            layoutParams.addRule(12);
        }
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    private void refreshTopMenuPor() {
        this.mTopMenuLayout.setOrientation(0);
        this.mTopMenuLayout.setGravity(8388629);
        this.mTopMenuLayout.setRotation(0.0f);
        this.mSetupButton.setRotation(0.0f);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mTopMenuLayout.getLayoutParams();
        layoutParams.height = C3290b.E();
        layoutParams.width = -2;
        layoutParams.topMargin = 0;
        if (I.b(getContext())) {
            layoutParams.rightMargin = 0;
            layoutParams.leftMargin = (C3294f.f28103i - ((C3294f.f28102h * 9) / 16)) / 2;
        } else {
            layoutParams.rightMargin = (C3294f.f28103i - ((C3294f.f28102h * 9) / 16)) / 2;
            layoutParams.leftMargin = 0;
        }
        if (!I.b(getContext())) {
            layoutParams.removeRule(20);
            layoutParams.addRule(21);
        } else {
            layoutParams.removeRule(12);
            layoutParams.removeRule(20);
            layoutParams.addRule(21);
        }
    }

    private void refreshVisibleNoDeviceTips() {
        if (this.mMagicAdapter.getDeviceList().size() > 0) {
            this.mTipsView.setVisibility(8);
        } else {
            this.mTipsView.setVisibility(0);
        }
    }

    @JacocoForceIgnore
    private void refreshVisibleSnapView() {
        if (this.mMagicAdapter.getDeviceList().isEmpty()) {
            this.mSnapView.setVisibility(4);
            return;
        }
        if (this.mMagicView.getLayoutType() == 1) {
            boolean zIsRemoteAllInRecordingState = this.mMagicAdapter.isRemoteAllInRecordingState();
            if (!zIsRemoteAllInRecordingState && (!this.mMagicAdapter.isRemoteAllInStandbyState() || !this.mRemoteControlAllowed)) {
                this.mSnapView.setVisibility(4);
                return;
            } else {
                this.mSnapView.setVisibility(0);
                switchSnapView(zIsRemoteAllInRecordingState);
                return;
            }
        }
        String currentIp = this.mMagicView.getCurrentIp();
        StreamTextureView streamTextureView = this.mMagicAdapter.getPlayerMap().get(currentIp);
        if (TextUtils.isEmpty(currentIp) || !this.mRemoteControlAllowed || streamTextureView == null || !streamTextureView.isPlaying()) {
            this.mSnapView.setVisibility(4);
        } else {
            this.mSnapView.setVisibility(0);
            switchSnapView(this.mMagicAdapter.isRemoteInRecordingState(currentIp));
        }
    }

    private void showRotateToast(String str) {
        f0.a(getActivity()).b(360 - getDegree(), getDegree() >= 90 ? GravityCompat.START : 80, str, 1500L);
    }

    private void updateLayoutSwitchButtonVisibility() {
        if (this.mMagicAdapter.getDeviceList().size() > 1) {
            this.mLayoutSwitch.setVisibility(0);
        } else {
            this.mLayoutSwitch.setVisibility(8);
        }
    }

    @Override // com.android.camera.fragment.N
    public void changeCaptureViewViewAccessibility(boolean z4) {
        super.changeCaptureViewViewAccessibility(z4);
        int i10 = 4;
        InterfaceC1087o0.impl().ifPresent(new C0620s(z4, i10));
        InterfaceC1096t0.impl().ifPresent(new C0725s0(z4, i10));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.CinemasterClient, X3.a
    public boolean dismiss(int i10, int i11) {
        changeCaptureViewViewAccessibility(true);
        return false;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.CinemasterClient
    public Set<I0.c> getCameraDeviceList() {
        return this.mMagicAdapter.getDeviceList();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public int getB() {
        return -10;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public int getLayoutResourceId() {
        return R.layout.e_g;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public String getLogTag() {
        return "FragmentCinemasterClient";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.CinemasterClient
    public void handleEndpointFound(@NonNull I0.c cVar) {
        G.a();
        Log.d(this.TAG, "handleEndpointFound: ip = " + C3377a.d(cVar.e), new Object[0]);
        if (isAdded()) {
            if (this.mMagicAdapter.getDeviceList().size() >= 4) {
                showRotateToast(getResources().getQuantityString(R.plurals.eos, 4, 4));
                return;
            }
            if (TextUtils.isEmpty(cVar.e)) {
                return;
            }
            this.mMagicView.addEndPoint(cVar.e, cVar.d);
            this.mIndicator.addEndpoint(cVar.e);
            updateLayoutSwitchButtonVisibility();
            refreshVisibleNoDeviceTips();
            refreshVisibleSnapView();
            refreshSetupView();
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.CinemasterClient
    public void handleEndpointLost(@NonNull I0.c cVar) {
        G.a();
        Log.d(this.TAG, "handleEndpointLost: " + C3377a.d(cVar.e), new Object[0]);
        if (!isAdded() || getContext() == null) {
            return;
        }
        StreamTextureView streamTextureView = this.mMagicAdapter.getPlayerMap().get(cVar.e);
        if (streamTextureView != null && pb.b.d(getContext())) {
            showRotateToast(getString(R.string.f_2, streamTextureView.getLabel()));
        }
        this.mMagicView.removeEndpoint(cVar.e);
        this.mIndicator.removeEndPoint(cVar.e);
        updateLayoutSwitchButtonVisibility();
        refreshVisibleNoDeviceTips();
        refreshVisibleSnapView();
        refreshSetupView();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        registerProtocol();
        InterfaceC1097u.impl().ifPresent(new B(this, 19));
        this.mMagicAdapter = new MagicAdapter(this.mRemoteControlAllowed);
        Log.d(this.TAG, "initView: isRemoteControl = " + this.mRemoteControlAllowed, new Object[0]);
        this.mRootView = view.findViewById(R.id.cine_client_root);
        this.mTopMenuLayout = (LinearLayout) view.findViewById(R.id.top_config_layout);
        this.mIndicator = (MagicIndicator) view.findViewById(R.id.cine_indicator);
        this.mCloseButton = (ImageButton) view.findViewById(R.id.iv_close);
        this.mSetupButton = (ImageButton) view.findViewById(R.id.iv_monitor_statue);
        this.mMagicView = (MagicView) view.findViewById(R.id.cine_magic_view);
        this.mLayoutSwitch = (ViewGroup) view.findViewById(R.id.rl_monitor_modify_layout);
        this.mIconModify = (ImageView) view.findViewById(R.id.iv_monitor_modify_layout);
        this.mSnapView = (CameraSnapView) view.findViewById(R.id.iv_snap_view);
        TextView textView = (TextView) view.findViewById(R.id.tv_tips);
        this.mTipsView = textView;
        textView.setVisibility(0);
        this.mTipsView.setRotation(getDegree());
        this.mIndicator.setDegree(90);
        this.mSetupButton.setRotation(getDegree());
        this.mCloseButton.setRotation(getDegree());
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mTopMenuLayout.getLayoutParams();
        layoutParams.width = C3294f.f28102h;
        layoutParams.height = C3290b.E();
        layoutParams.topMargin = C3290b.H();
        this.mIndicator.bindView(this.mMagicView);
        this.mIndicator.setOrientation(0);
        this.mIndicator.setGravity(16);
        this.mIndicator.setLayoutDirection(1);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.mIndicator.getLayoutParams();
        layoutParams2.height = C3290b.E();
        layoutParams2.topMargin = C3290b.H();
        layoutParams2.setMarginStart(getResources().getDimensionPixelSize(R.dimen.cw2));
        ((RelativeLayout.LayoutParams) this.mMagicView.getLayoutParams()).topMargin = C3290b.E() + C3290b.H();
        this.mMagicView.setAdapter(this.mMagicAdapter);
        this.mMagicView.setAspectRatio(0.5625f);
        this.mMagicView.setResizeMode(0);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.mSnapView.getLayoutParams();
        refreshSnapView();
        this.mLayoutSwitch.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.mLayoutSwitch.getLayoutParams();
        layoutParams4.addRule(20);
        layoutParams4.addRule(12);
        layoutParams4.setMarginStart(0);
        layoutParams4.bottomMargin = C3290b.j();
        layoutParams4.height = layoutParams3.height;
        layoutParams4.width = layoutParams3.width;
        initListener();
        if (C0628t2.f402f.d) {
            changeCaptureViewViewAccessibility(false);
            this.mRootView.sendAccessibilityEvent(128);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.CinemasterClient
    public boolean isRemoteRecoding() {
        if (this.mMagicAdapter != null) {
            return !r0.isRemoteAllInStandbyState();
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment, V3.InterfaceC1069f0
    @JacocoForceIgnore
    public boolean isShowing() {
        return false;
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    @JacocoForceIgnore
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Log.d(this.TAG, "onConfigurationChanged: ", new Object[0]);
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerVisibilityChange(int i10, int i11, boolean z4) {
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        f0 f0VarA = f0.a(getActivity());
        Handler handler = f0VarA.f16913c;
        if (handler != null) {
            f0.a aVar = f0VarA.d;
            handler.removeCallbacks(aVar);
            handler.post(aVar);
        }
        this.mMagicView.release();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        MagicView magicView = this.mMagicView;
        if (magicView != null) {
            magicView.onPause();
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicView.OnRemoteStateListener
    public void onRemoteCameraStateChanged(String str, int i10) {
        Log.i(this.TAG, "onRemoteCameraStateChanged: ip = " + C3377a.d(str) + ", state = " + i10, new Object[0]);
        InterfaceC1097u.impl().ifPresent(new V5.c(str, i10, 1));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicView.OnRemoteStateListener
    public void onRemoteRecordingStateChanged(String str, boolean z4) {
        if (isAdded()) {
            Log.d(this.TAG, "onRemoteRecordingStateChanged: ip = " + C3377a.d(str) + ", recording = " + z4, new Object[0]);
            refreshVisibleSnapView();
            AutoLockManager.a().b();
            if (this.mMagicAdapter.isRemoteAllInStandbyState()) {
                getModule().ifPresent(new C1528o(6));
            } else {
                getModule().ifPresent(new com.android.camera.features.mode.capture.i(14));
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        MagicView magicView = this.mMagicView;
        if (magicView != null) {
            magicView.onResume();
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicView.OnScrollIndexListener
    public void onScrollIndex() {
        Log.d(this.TAG, "onScrollIndex: ", new Object[0]);
        refreshVisibleSnapView();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicView.OnModeChangeListener
    public void onToggleMode() {
        Log.d(this.TAG, "onToggleMode: ", new Object[0]);
        refreshVisibleSnapView();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        this.mCloseButton.setRotation(getDegree());
        this.mSetupButton.setRotation(getDegree());
        this.mTipsView.setRotation(getDegree());
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void register(S3.f fVar) {
        super.register(fVar);
        Log.d(this.TAG, "register: ", new Object[0]);
        ((S3.g) fVar).a(CinemasterClient.class, this);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.CinemasterClient, X3.a
    public void show() {
    }

    public void switchSnapView(boolean z4) {
        U1.b bVarB = U1.b.b(162, false, z4, false, false);
        bVarB.a();
        if (z4) {
            this.mSnapView.l(bVarB);
        } else {
            this.mSnapView.t(bVarB);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        Log.d(this.TAG, "unRegister: ", new Object[0]);
        ((S3.g) fVar).b(CinemasterClient.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateView(View view, @Nullable Bundle bundle) {
        Log.d(this.TAG, "updateView: ", new Object[0]);
        if (C3290b.b()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                if (C3290b.e() && C3594c.f29859c) {
                    handlePadOrFoldFit();
                    return;
                } else if (!C3290b.d()) {
                    handlePadOrFoldFit();
                    return;
                } else {
                    Log.d(this.TAG, "updateView: pad = 4:3", new Object[0]);
                    handlePadOrFoldFit();
                    return;
                }
            }
        }
        if (C3290b.f()) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.k0();
        }
        Log.d(this.TAG, "updateView: normal screen", new Object[0]);
    }
}
