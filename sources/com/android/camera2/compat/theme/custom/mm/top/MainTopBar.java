package com.android.camera2.compat.theme.custom.mm.top;

import A.B2;
import A.C0551e;
import A.C0586l;
import A.C0597n0;
import A.C0628t2;
import A.C0644w3;
import A.E2;
import A.RunnableC0532a0;
import A.RunnableC0568h1;
import A.RunnableC0640w;
import A.W2;
import A.Y1;
import A.b4;
import A3.C0665b0;
import A3.C0673d0;
import A3.C0676e;
import A3.C0681f0;
import A3.C0682f1;
import A3.C0688h;
import A3.C0705l0;
import A3.C0708m0;
import A3.C0716p;
import A3.C0725s0;
import A3.C0730u;
import A3.C0740x0;
import A3.C0746z0;
import A3.L1;
import S3.g;
import V3.InterfaceC1064d;
import V3.InterfaceC1086o;
import V3.InterfaceC1097u;
import V3.l1;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import b0.C1293d0;
import b0.C1297f0;
import b0.C1299g0;
import b0.C1300h;
import b0.C1301h0;
import b0.C1327v;
import b0.C1329w;
import c5.C1426a;
import com.android.camera.R;
import com.android.camera.data.observeable.RxData;
import com.android.camera.data.observeable.VMFeature;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.fragment.top.C1533u;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.AdaptiveTextView;
import com.android.camera.ui.ShapeBackGroundView;
import com.android.camera2.compat.theme.custom.mm.top.editor.TopEditorHelperKt;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.DefaultItemAnimator;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.MenuTopBarLayoutManager;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.NoneMenuTopBarLayoutManager;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarAdapter;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarExpandManager;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.expandview.TopBarExpandView;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.camera.basic.Global;
import f0.C2291D;
import f0.C2318u;
import io.reactivex.Completable;
import j0.C2784a;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.IntPredicate;
import r2.g;
import s0.C3290b;
import s0.C3294f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import ui.C3435c;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class MainTopBar implements ITopBar, V3.Y, View.OnClickListener, View.OnLongClickListener, V3.e1 {
    private static final boolean DEBUG_TOPBAR_VIEW = true;
    public static final boolean DEBUG_UI_LAYER = false;
    private static final int DURATION_FIRST_USE_BUBLLE_DISPLAY = 3000;
    private static final String TAG = "FragmentMainTopBar";
    private static final int TOP_BAR_STATUS_HIDE = 1;
    private static final int TOP_BAR_STATUS_SHOW = 0;
    private static final int TOP_CONFIG_REMOVE_DURATION = 200;
    private final BaseFragmentTopBar mBaseFragmentTopConfig;
    protected int mCurrentMode;
    private FragmentMiShotTopAlert mFragmentMiShotTopAlert;
    private FragmentTopAlert mFragmentTopAlert;
    private int[] mHideTopBarExcludeConfigItems;
    private boolean mIsShowTopLyingDirectHint;
    private boolean mIsVideoCastIntent;
    private TopBarView.ItemAnimator mItemAnimator;
    private MenuIndicatorView mMenuIndicatorView;
    private TopBarView.TopBarLayoutManager mMenuTopBarViewLayoutManager;
    private TextView mMultiSnapNum;
    private TopBarView.TopBarLayoutManager mNoneMenuTopBarViewLayoutManager;
    private C3435c mPopupWindow;
    private int mTopBackgroundHeight;
    private ShapeBackGroundView mTopBackgroundView;
    private TopBarAdapter mTopBarAdapter;
    private TopBarExpandManager mTopBarExpandManager;
    private TopBarExpandView mTopBarExpandView;
    private RecyclerView.ItemDecoration mTopBarItemDecoration;
    private TopBarView mTopBarView;
    private TopBarView.TopBarLayoutManager mTopBarViewLayoutManager;
    private MainTopBarLayout mTopConfigMenu;
    private VMFeature mVMFeature;
    private boolean mIsShowRecommendLandscapeTips = false;
    private boolean mCaptureNumberAutoHibernationOffset = false;
    private boolean mEnableClick = true;
    private int mTopBarStyle = 0;
    private int mTopBarStatus = 0;
    private Map<String, Boolean> mTipsState = new HashMap();
    private Map<String, Bundle> mTipsExtra = new HashMap();

    public MainTopBar(BaseFragmentTopBar baseFragmentTopBar) {
        this.mBaseFragmentTopConfig = baseFragmentTopBar;
        e0.q qVarF = Z.a.f();
        this.mCurrentMode = qVarF.B(qVarF.f21573r);
        FragmentTopAlert fragmentTopAlert = new FragmentTopAlert();
        this.mFragmentTopAlert = fragmentTopAlert;
        fragmentTopAlert.setContainerType(baseFragmentTopBar.getContainerType());
        this.mFragmentTopAlert.setRegisterAuto(true);
    }

    private void attachFragmentTopAlert() {
        if (this.mFragmentTopAlert == null) {
            FragmentTopAlert fragmentTopAlert = new FragmentTopAlert();
            this.mFragmentTopAlert = fragmentTopAlert;
            fragmentTopAlert.setContainerType(this.mBaseFragmentTopConfig.getContainerType());
            this.mFragmentTopAlert.setRegisterAuto(true);
        }
        if (this.mCurrentMode != 164) {
            if (this.mFragmentTopAlert.isAdded()) {
                return;
            }
            this.mFragmentTopAlert.setShow(true ^ isExtraMenuShowing());
            FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
            FragmentTopAlert fragmentTopAlert2 = this.mFragmentTopAlert;
            Xb.u.b(supportFragmentManager, R.id.top_alert, fragmentTopAlert2, fragmentTopAlert2.getFragmentTag());
            return;
        }
        if (this.mFragmentMiShotTopAlert == null) {
            FragmentMiShotTopAlert fragmentMiShotTopAlert = new FragmentMiShotTopAlert();
            this.mFragmentMiShotTopAlert = fragmentMiShotTopAlert;
            fragmentMiShotTopAlert.setContainerType(this.mBaseFragmentTopConfig.getContainerType());
            this.mFragmentMiShotTopAlert.setRegisterAuto(true);
        }
        if (this.mFragmentMiShotTopAlert.isAdded()) {
            return;
        }
        this.mFragmentMiShotTopAlert.setShow(true ^ isExtraMenuShowing());
        FragmentManager supportFragmentManager2 = getActivity().getSupportFragmentManager();
        FragmentMiShotTopAlert fragmentMiShotTopAlert2 = this.mFragmentMiShotTopAlert;
        Xb.u.b(supportFragmentManager2, R.id.top_alert, fragmentMiShotTopAlert2, fragmentMiShotTopAlert2.getFragmentTag());
    }

    private void checkFeatureState() {
        String featureNameByLocalMode = VMFeature.getFeatureNameByLocalMode(this.mCurrentMode);
        if (TextUtils.isEmpty(featureNameByLocalMode) || V3.E0.a().e1(featureNameByLocalMode)) {
            return;
        }
        hideTopBar(false, new int[0]);
        if (this.mVMFeature == null) {
            VMFeature vMFeature = (VMFeature) Z.a.d().a(VMFeature.class);
            this.mVMFeature = vMFeature;
            vMFeature.startObservable(getFragment(), new Fc.g(this, 4));
        }
    }

    private void configTopCoverBackground(f0.v0 v0Var, List<Completable> list, int i10, int i11) {
        int i12 = C3290b.b() ? 0 : v0Var.d().top;
        this.mTopBackgroundView.setBlackOriginHeight(i12);
        this.mTopBackgroundView.setCurrentRadius(0);
        this.mTopBackgroundView.setVisibility(4);
        this.mTopBackgroundView.setBackgroundAlpha(0);
        this.mTopBackgroundView.i(0, i11);
        Integer num = (Integer) this.mTopBackgroundView.getTag();
        if (num == null || num.intValue() != i12) {
            this.mTopBackgroundView.setTag(Integer.valueOf(i12));
            if (i12 > this.mTopBackgroundView.getCurrentMaskHeight() || i10 == 254) {
                this.mTopBackgroundView.f(i12, list, list != null);
            } else if (list == null) {
                this.mTopBackgroundView.f(i12, list, list != null);
            }
        }
    }

    private void detachFragmentTopAlert() {
        if (this.mCurrentMode == 164) {
            FragmentMiShotTopAlert fragmentMiShotTopAlert = this.mFragmentMiShotTopAlert;
            if (fragmentMiShotTopAlert == null || !fragmentMiShotTopAlert.isAdded()) {
                return;
            }
            Xb.u.c(getActivity().getSupportFragmentManager(), this.mFragmentMiShotTopAlert.getFragmentTag());
            return;
        }
        FragmentTopAlert fragmentTopAlert = this.mFragmentTopAlert;
        if (fragmentTopAlert == null || !fragmentTopAlert.isAdded()) {
            return;
        }
        Xb.u.c(getActivity().getSupportFragmentManager(), this.mFragmentTopAlert.getFragmentTag());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FragmentActivity getActivity() {
        return getFragment().getActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context getContext() {
        return getFragment().getContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BaseFragmentTopBar getFragment() {
        return this.mBaseFragmentTopConfig;
    }

    private int[] getHideTopBarExcludeConfigItems() {
        Log.d(TAG, V1.A.g(new StringBuilder("getHideTopBarExcludeConfigItems: "), this.mHideTopBarExcludeConfigItems), new Object[0]);
        return this.mHideTopBarExcludeConfigItems;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Resources getResources() {
        return getFragment().getResources();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTopBarStatus() {
        Log.d(TAG, "getTopBarStatus: " + this.mTopBarStatus, new Object[0]);
        return this.mTopBarStatus;
    }

    private void hidePopUpTip() {
        C3435c c3435c = this.mPopupWindow;
        if (c3435c == null || !c3435c.isShowing()) {
            return;
        }
        this.mPopupWindow.dismiss();
    }

    private boolean inTopMaskRegion(int i10) {
        return i10 < ((f0.u0) Z.a.i().v(f0.u0.class)).b.d().top;
    }

    private void initTopBarItemDecoration() {
        this.mTopBarItemDecoration = new RecyclerView.ItemDecoration() { // from class: com.android.camera2.compat.theme.custom.mm.top.MainTopBar.2
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
                super.getItemOffsets(rect, view, recyclerView, state);
                MainTopBar.this.updateItemoutRect(rect, view, recyclerView);
            }
        };
    }

    private void initTopBarView(View view) {
        this.mTopBarView = (TopBarView) view.findViewById(R.id.top_bar_view);
        this.mTopBarAdapter = new TopBarAdapter(this, this);
        this.mMenuTopBarViewLayoutManager = new MenuTopBarLayoutManager();
        this.mNoneMenuTopBarViewLayoutManager = new NoneMenuTopBarLayoutManager();
        this.mTopBarViewLayoutManager = this.mMenuTopBarViewLayoutManager;
        this.mTopBarView.setAdapter(this.mTopBarAdapter);
        this.mTopBarView.setLayoutManager(this.mTopBarViewLayoutManager);
        this.mItemAnimator = new DefaultItemAnimator();
        TopBarExpandView topBarExpandView = (TopBarExpandView) view.findViewById(R.id.top_bar_expand_view);
        this.mTopBarExpandView = topBarExpandView;
        this.mTopBarExpandManager = new TopBarExpandManager(topBarExpandView, new TopBarExpandManager.Callback() { // from class: com.android.camera2.compat.theme.custom.mm.top.MainTopBar.1
            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarExpandManager.Callback
            public void onExpandClickFlash(View view2, String str) {
                MainTopBar.this.updateFlash(str);
            }

            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarExpandManager.Callback
            public void onExpandClickMeter(View view2, String str) {
                MainTopBar.this.updateMeter(str);
            }

            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarExpandManager.Callback
            public void onExpandClickRatio(View view2, String str) {
                MainTopBar.this.updateRatio(str);
            }

            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarExpandManager.Callback
            public void onExpandClickRaw(View view2, String str) {
                MainTopBar.this.updateRaw(str);
            }

            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarExpandManager.Callback
            public void onExpandClickSlowVideoFps(View view2, String str) {
                MainTopBar.this.updateSlowMotionVideoFps(str);
            }

            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarExpandManager.Callback
            public void onExpandClickSlowVideoQuality(View view2, String str) {
                MainTopBar.this.updateSlowMotionVideoQuality(str);
            }

            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarExpandManager.Callback
            public void onExpandClickTimer(View view2, String str) {
                MainTopBar.this.updateTimer(str);
            }

            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarExpandManager.Callback
            public void onExpandClickUltraPixel(View view2, String str) {
                MainTopBar.this.updateUltraPixel(str);
            }

            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarExpandManager.Callback
            public void onExpandClickVideoFps(View view2, String str) {
                MainTopBar.this.updateVideoFps(str);
            }

            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarExpandManager.Callback
            public void onExpandClickVideoQuality(View view2, String str) {
                MainTopBar.this.updateVideoQuality(str);
            }

            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarExpandManager.Callback
            public void onExpandViewEnd() {
            }

            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarExpandManager.Callback
            public void onExpandViewStart() {
                if (MainTopBar.this.mTopBarView != null) {
                    MainTopBar.this.getFragment().animateViews(-1, false, (View) MainTopBar.this.mMenuIndicatorView);
                    MainTopBar mainTopBar = MainTopBar.this;
                    mainTopBar.traversalTopBarChildViews(mainTopBar.mTopBarView, -1, false, new int[0]);
                }
            }

            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarExpandManager.Callback
            public void onUnexpandViewEnd() {
                if (MainTopBar.this.mTopBarView != null) {
                    if (MainTopBar.this.mTopBarStyle == 0 && MainTopBar.this.getTopBarStatus() == 0) {
                        MainTopBar.this.getFragment().animateViews(1, false, (View) MainTopBar.this.mMenuIndicatorView);
                    }
                    MainTopBar mainTopBar = MainTopBar.this;
                    mainTopBar.traversalTopBarChildViews(mainTopBar.mTopBarView, 1, false, new int[0]);
                }
            }

            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarExpandManager.Callback
            public void onUnexpandViewStart() {
                MainTopBar.this.mTopBarExpandView.notifyDataChanged(false);
            }
        });
    }

    private void intoTopBarUIDebugMode() {
    }

    private boolean isShowMenuIndicatorView() {
        TopBarExpandView topBarExpandView;
        return (this.mTopBarExpandManager.isItemAnimateRunning() || (topBarExpandView = this.mTopBarExpandView) == null || topBarExpandView.getVisibility() == 0 || Z3.a.h() || !com.android.camera.data.data.h.k1() || this.mCurrentMode == 253) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$checkFeatureState$43(RxData.c cVar) throws Exception {
        onInstallStateChanged((HashMap) cVar.f12835a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$collapseMenuIndicator$31() {
        if (getFragment().isAdded()) {
            this.mMenuIndicatorView.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$expandMenuIndicator$30() {
        if (getFragment().isAdded()) {
            this.mMenuIndicatorView.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$notifyDataChanged$42(int i10, f0.m0 m0Var) {
        m0Var.f21903c = i10 == 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$onBackEvent$34(V3.c1 c1Var) {
        return Boolean.valueOf(c1Var.alertFlashFrontAdjustLayoutIsShow());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBeautyModeClick$20(View view) {
        if (getFragment().isAdded()) {
            view.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onBeautyModeClick$21(C1300h c1300h, String str, V3.c1 c1Var) {
        c1300h.getClass();
        c1Var.alertTopBarOperationTip("beauty_mode", 0, str.equals("female") ? O9.f.tip_beauty_mode_title1 : O9.f.tip_beauty_mode_title2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$onClick$49(r2.g gVar, int i10) {
        return i10 == gVar.f27820c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCloseFocusClick$29(V3.c1 c1Var) {
        C2318u c2318u;
        if (!com.android.camera.data.data.v.C(this.mCurrentMode) || (c2318u = (C2318u) Z.a.i().v(C2318u.class)) == null) {
            return;
        }
        DecimalFormat decimalFormat = new DecimalFormat("#.#");
        String str = decimalFormat.format(c2318u.d);
        String str2 = decimalFormat.format(c2318u.f21975c);
        Locale.getDefault();
        c1Var.alertTopBarOperationTip("close_focus", 0, getActivity().getString(R.string.fax, new Object[]{str + "-" + str2}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCvClick$17(View view) {
        if (getFragment().isAdded()) {
            view.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onCvClick$18(C1329w c1329w, String str, V3.c1 c1Var) {
        c1Var.alertTopBarOperationTip("cvtype", 0, c1329w.i(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onEisClick$22(boolean z4, V3.B b) {
        b.x8(this.mCurrentMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onFlashClick$0(int i10, V3.c1 c1Var) {
        c1Var.alertRecommendTipHint(0, Global.getApplication().getResources().getString(i10), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFlashClick$1(View view) {
        if (getFragment().isAdded()) {
            view.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onHdrClick$2(V3.c1 c1Var) {
        c1Var.alertRecommendTipHint(0, Global.getContext().getString(R.string.f7q), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onHdrClick$5(b0.F f10, V3.c1 c1Var) {
        int i10;
        i10 = -1;
        String componentValue = f10.getComponentValue(this.mCurrentMode);
        componentValue.getClass();
        switch (componentValue) {
            case "normal":
            case "on":
                i10 = O9.f.tip_hdr_auto;
                break;
            case "off":
                i10 = O9.f.tip_hdr_off;
                break;
            case "auto":
                i10 = O9.f.tip_hdr_auto;
                break;
        }
        c1Var.alertTopBarOperationTip("hdr", 0, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onHdrClick$6(View view) {
        if (getFragment().isAdded()) {
            view.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onMeterClick$10(View view) {
        if (getFragment().isAdded()) {
            view.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onMeterClick$9(View view, b0.K k10) {
        if (this.mTopBarView == null || !k10.f()) {
            updateMeter(k10.h(this.mCurrentMode));
        } else {
            expandExtraView(k10, view, 214, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onMiLiveVideoQualityClick$14(View view) {
        if (getFragment().isAdded()) {
            view.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRatioClick$7(View view, b0.U u10) {
        if (this.mTopBarView == null || !u10.f()) {
            updateRatio(u10.j(this.mCurrentMode));
        } else {
            expandExtraView(u10, view, 210, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRatioClick$8(View view) {
        if (getFragment().isAdded()) {
            view.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onRawClick$25(boolean z4, InterfaceC1064d interfaceC1064d) {
        interfaceC1064d.announceForAccessibility(z4 ? R.string.gs_ : R.string.gru);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSlowMotionVideoFpsClick$13(View view) {
        if (getFragment().isAdded()) {
            view.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSlowMotionVideoQualityClick$12(View view) {
        if (getFragment().isAdded()) {
            view.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onTimerClick$26(View view, f0.l0 l0Var) {
        if (this.mTopBarView == null || !l0Var.f()) {
            updateTimer(l0Var.g(this.mCurrentMode));
        } else {
            expandExtraView(l0Var, view, 226, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onVideoFpsClick$32(View view) {
        if (getFragment().isAdded()) {
            view.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onVideoQualityClick$11(View view) {
        if (getFragment().isAdded()) {
            view.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onclickCclock$27(View view) {
        if (getFragment().isAdded()) {
            view.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$setTopBarChildViewVisibility$41(r2.g gVar, V3.e1 e1Var) {
        e1Var.updateConfigItem(gVar.f27820c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$traversalTopBarChildViews$40(r2.g gVar, int i10) {
        return i10 == gVar.f27820c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateMeter$62(String str, b0.K k10) {
        String componentValue = k10.getComponentValue(this.mCurrentMode);
        Log.d(TAG, A.N.g("oldValue=", componentValue, ",newValue=", str), new Object[0]);
        if (TextUtils.equals(str, componentValue)) {
            return;
        }
        k10.setComponentValue(this.mCurrentMode, str);
        updateConfigItem(214);
        V3.B.impl().ifPresent(new A3.B0(str, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateRatio$60(String str, b0.U u10) {
        String componentValue = u10.getComponentValue(this.mCurrentMode);
        Log.d(TAG, A.N.g("oldValue=", componentValue, ",newValue=", str), new Object[0]);
        if (TextUtils.equals(str, componentValue)) {
            return;
        }
        u10.setComponentValue(this.mCurrentMode, str);
        updateConfigItem(210);
        V3.B.impl().ifPresent(new C0705l0(str, 7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateRaw$52(V3.e1 e1Var) {
        e1Var.updateConfigItem(237);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateTimer$64(String str, f0.l0 l0Var) {
        String componentValue = l0Var.getComponentValue(this.mCurrentMode);
        Log.d(TAG, A.N.g("oldValue=", componentValue, ",newValue=", str), new Object[0]);
        if (TextUtils.equals(str, componentValue)) {
            return;
        }
        l0Var.setComponentValue(this.mCurrentMode, str);
        updateConfigItem(226);
        V3.B.impl().ifPresent(new A3.T0(str, 2));
    }

    private static void lambda$updateTopBarData$38(int i10, List list, C1327v c1327v) {
        List<Integer> listD = c1327v.D(i10);
        Log.d(TAG, "updateTopBarData: configItems = " + listD, new Object[0]);
        int i11 = GravityCompat.START;
        for (int i12 = 0; i12 < listD.size(); i12++) {
            r2.g topConfigItem = TopConfigItemUtil.INSTANCE.getTopConfigItem(listD.get(i12).intValue());
            topConfigItem.b = i12;
            list.add(topConfigItem);
            if (topConfigItem.f27820c == 197) {
                topConfigItem.f27819a = 17;
                i11 = GravityCompat.END;
            } else {
                topConfigItem.f27819a = i11;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateTopBarData$39(InterfaceC1097u interfaceC1097u) {
        if (interfaceC1097u.isClientVisible()) {
            this.mMenuIndicatorView.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$updateUltraPixel$58(String str, V3.B b) {
        Log.d(TAG, A.N.g("oldValue=", ((C1293d0) Z.a.a().v(C1293d0.class)).getComponentValue(this.mCurrentMode), ",newValue=", str), new Object[0]);
        Z.a.i().F("REARx7".equals(str));
        b.oe(str);
    }

    private void onInstallStateChanged(HashMap<String, Integer> map) {
        if (getFragment().isAdded()) {
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                if (entry.getKey().equals(VMFeature.getFeatureNameByLocalMode(this.mCurrentMode))) {
                    int iIntValue = entry.getValue().intValue();
                    if (VMFeature.getScope(iIntValue) == 16 && iIntValue == 22) {
                        showTopBar(false, new int[0]);
                    }
                }
            }
        }
    }

    private boolean reConfigHDRIfFlashChanged(b0.W0 w02, String str, String str2) {
        int[] iArr;
        b0.D d = (b0.D) w02.v(b0.D.class);
        b0.F f10 = (b0.F) w02.v(b0.F.class);
        boolean zR = f10.r(this.mCurrentMode, str, str2);
        if (zR) {
            String key = d.getKey(this.mCurrentMode);
            key.getClass();
            if (key.equals("pref_camera_flashmode_key")) {
                iArr = new int[]{163, 175, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR};
            } else {
                Log.w("ComponentConfigFlash", new IllegalStateException("Unexpected value: ".concat(key)));
                iArr = new int[]{160};
            }
            for (int i10 : iArr) {
                if (i10 != 160 && i10 != this.mCurrentMode) {
                    f10.r(i10, str, str2);
                }
            }
            updateConfigItem(194);
            V3.j1 j1VarA = V3.j1.a();
            if (j1VarA != null && j1VarA.isShowing()) {
                j1VarA.refreshTopMenu();
            }
        }
        return zR;
    }

    private void refreshMenuIndicatorBackgroundColor() {
        int iE = ((C3290b.E() / 2) - (this.mMenuIndicatorView.getHeight() / 2)) + C3290b.H();
        Y.a aVar = Y.a.f10219f;
        if (aVar.b && !C3290b.Y()) {
            boolean zM = aVar.m();
            if (inTopMaskRegion(iE) || C3290b.L()) {
                this.mMenuIndicatorView.refreshTheme(Y.d.f10231c.a(R.color.top_bar_menu_indicator_bg_color_mm, zM));
                return;
            } else {
                this.mMenuIndicatorView.refreshTheme(getResources().getColor(R.color.top_bar_menu_indicator_bg_color_mm_fullscreen_light));
                return;
            }
        }
        if (C3290b.P()) {
            this.mMenuIndicatorView.refreshTheme(Y.d.f10231c.a(R.color.top_bar_menu_indicator_bg_color_mm, true));
            return;
        }
        if (C3290b.L()) {
            this.mMenuIndicatorView.refreshTheme(Y.d.f10231c.a(R.color.top_bar_menu_indicator_bg_color_mm, true));
        } else if (inTopMaskRegion(iE)) {
            this.mMenuIndicatorView.refreshTheme(Y.d.f10231c.a(R.color.top_bar_menu_indicator_bg_color_mm, true));
        } else {
            this.mMenuIndicatorView.refreshTheme(Y.d.f10231c.a(R.color.top_bar_menu_indicator_bg_color_mm_fullscreen, true));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCineLookGuidePopLocation(View view) {
        getDeviceDegree();
        getResources().getDimensionPixelSize(R.dimen.bgx);
        getResources().getDimensionPixelSize(R.dimen.bgy);
        if (C3290b.U() || C3290b.N()) {
            return;
        }
        C3290b.P();
    }

    private void setHideTopBarExcludeConfigItems(int[] iArr) {
        this.mHideTopBarExcludeConfigItems = iArr;
        Log.d(TAG, V1.A.g(new StringBuilder("setHideTopBarExcludeConfigItems: "), iArr), new Object[0]);
    }

    private void setTopBarChildViewVisibility(int i10, boolean z4, r2.g gVar, View view) {
        r2.h hVarUpdateResource;
        if (i10 != 1) {
            this.mTopBarAdapter.disableItem(Integer.valueOf(gVar.f27820c));
            getFragment().animateViews(-1, z4, view);
            return;
        }
        this.mTopBarAdapter.enableItem(Integer.valueOf(gVar.f27820c));
        getFragment().animateViews(1, z4, view);
        g.c cVar = gVar.f27822g;
        if (cVar == null || (hVarUpdateResource = cVar.updateResource(this.mCurrentMode)) == null || !hVarUpdateResource.f27841l) {
            return;
        }
        V3.e1.impl().ifPresent(new C0740x0(gVar, 18));
    }

    private void setTopBarStatus(int i10) {
        this.mTopBarStatus = i10;
        Log.d(TAG, C0644w3.i("setTopBarStatus: ", i10), new Object[0]);
    }

    private void setTopBarVisibility(int i10, boolean z4, int... iArr) {
        if (i10 != 0) {
            TopBarView topBarView = this.mTopBarView;
            if (topBarView != null) {
                traversalTopBarChildViews(topBarView, -1, z4, iArr);
            }
            if (this.mMenuIndicatorView != null) {
                getFragment().animateViews(-1, z4, this.mMenuIndicatorView);
                return;
            }
            return;
        }
        TopBarView topBarView2 = this.mTopBarView;
        if (topBarView2 != null) {
            traversalTopBarChildViews(topBarView2, 1, z4, iArr);
        }
        MenuIndicatorView menuIndicatorView = this.mMenuIndicatorView;
        if (menuIndicatorView == null || menuIndicatorView.getTag() == null) {
            return;
        }
        getFragment().animateViews(1, z4, this.mMenuIndicatorView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void traversalTopBarChildViews(TopBarView topBarView, int i10, boolean z4, int... iArr) {
        for (int i11 = 0; i11 < topBarView.getChildCount(); i11++) {
            View childAt = topBarView.getChildAt(i11);
            final r2.g gVar = (r2.g) childAt.getTag();
            if (iArr == null || iArr.length <= 0 || gVar == null) {
                setTopBarChildViewVisibility(i10, z4, gVar, childAt);
            } else if (!Arrays.stream(iArr).anyMatch(new IntPredicate() { // from class: com.android.camera2.compat.theme.custom.mm.top.h
                @Override // java.util.function.IntPredicate
                public final boolean test(int i12) {
                    return MainTopBar.lambda$traversalTopBarChildViews$40(gVar, i12);
                }
            })) {
                setTopBarChildViewVisibility(i10, z4, gVar, childAt);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateFlash(final String str) {
        b0.W0 w0A = ((C2784a.C0314a) Z.a.h()).a();
        b0.D d = (b0.D) w0A.v(b0.D.class);
        final String componentValue = d.getComponentValue(this.mCurrentMode);
        d.setComponentValue(this.mCurrentMode, str);
        if (O9.f.pref_camera_flashmode_title == R.string.g94 && !componentValue.equals(str)) {
            Y.a aVar = Y.a.f10219f;
            int i10 = this.mCurrentMode;
            aVar.getClass();
            Y.a.n(i10, false, false, false, false);
        }
        G4.a.f("attr_flash_mode", C1426a.e(str), null, "top_bar");
        FragmentMiShotTopAlert fragmentMiShotTopAlert = this.mFragmentMiShotTopAlert;
        if (fragmentMiShotTopAlert != null) {
            fragmentMiShotTopAlert.updateConfigItem(193);
        }
        final boolean zReConfigHDRIfFlashChanged = reConfigHDRIfFlashChanged(w0A, componentValue, str);
        Log.d(TAG, "flash change", new Object[0]);
        V3.B.impl().ifPresent(new Consumer() { // from class: com.android.camera2.compat.theme.custom.mm.top.e
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((V3.B) obj).Nh(componentValue, str, zReConfigHDRIfFlashChanged);
            }
        });
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA != null) {
            c1VarA.alertTopBarOperationTip("flash", 0, d.u(this.mCurrentMode));
            recheckFlashFrontAdjust(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JacocoIgnore(ignore = false, key = "isSupportLaptopMode", type = 0)
    public void updateItemoutRect(Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView) {
        LinearLayoutManager linearLayoutManager;
        if (C3290b.c() && C3290b.U() && (linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager()) != null) {
            int dimensionPixelSize = this.mCurrentMode == 164 ? getResources().getDimensionPixelSize(R.dimen.dn1) : getResources().getDimensionPixelSize(R.dimen.dn6);
            if (recyclerView.getChildAdapterPosition(view) != 0) {
                if (linearLayoutManager.getReverseLayout()) {
                    if (Xb.I.b(view.getContext())) {
                        rect.left = dimensionPixelSize;
                        return;
                    } else {
                        rect.right = dimensionPixelSize;
                        return;
                    }
                }
                if (Xb.I.b(view.getContext())) {
                    rect.right = dimensionPixelSize;
                } else {
                    rect.left = dimensionPixelSize;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateMeter(String str) {
        Z.a.a().t(b0.K.class).ifPresent(new C1617k(0, this, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRatio(String str) {
        Z.a.a().t(b0.U.class).ifPresent(new C0730u(this, str, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRaw(String str) {
        V3.B.impl().ifPresent(new C1607f(0, ((b0.V) Z.a.a().v(b0.V.class)).getComponentValue(this.mCurrentMode), str));
        V3.e1.impl().ifPresent(new Y1.d(18));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSlowMotionVideoFps(String str) {
        b0.Y y10 = (b0.Y) Z.a.a().v(b0.Y.class);
        if (str == null || str.equals(y10.getComponentValue(this.mCurrentMode))) {
            return;
        }
        y10.setComponentValue(this.mCurrentMode, str);
        updateConfigItem(213);
        V3.B.impl().ifPresent(new C1533u(str, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSlowMotionVideoQuality(String str) {
        b0.Z z4 = (b0.Z) Z.a.a().v(b0.Z.class);
        String componentValue = z4.getComponentValue(this.mCurrentMode);
        if (str == null || TextUtils.equals(str, componentValue)) {
            return;
        }
        z4.setComponentValue(this.mCurrentMode, str);
        updateConfigItem(213);
        V3.B.impl().ifPresent(new C0716p(str, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTimer(String str) {
        Z.a.i().t(f0.l0.class).ifPresent(new com.android.camera2.compat.theme.custom.mm.cinemaster.l(2, this, str));
    }

    private void updateTopBarData(int i10, Optional<c1.l> optional, int i11) {
        r2.g gVar;
        if (i11 == 512) {
            this.mTopBarView.setItemAnimator(null);
        } else {
            this.mTopBarView.setItemAnimator(this.mItemAnimator);
        }
        ArrayList arrayList = new ArrayList();
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.T0();
        c3593b.T0();
        arrayList.addAll(optional.get().a());
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            ((r2.g) arrayList.get(i12)).b = i12;
        }
        Log.d(TAG, "updateTopBarData: " + arrayList, new Object[0]);
        TopBarAdapter topBarAdapter = this.mTopBarAdapter;
        if (topBarAdapter != null) {
            topBarAdapter.setMode(i10);
            this.mTopBarAdapter.setData(arrayList, false);
        }
        if (arrayList.isEmpty()) {
            this.mMenuIndicatorView.setVisibility(4);
            this.mMenuIndicatorView.setTag(null);
            this.mMenuIndicatorView.setOnClickListener(null);
            C3593b.C0436b.f29857a.T0();
        } else {
            int i13 = 0;
            while (true) {
                if (i13 >= arrayList.size()) {
                    gVar = null;
                    break;
                }
                gVar = (r2.g) arrayList.get(i13);
                if (gVar.f27819a == 17) {
                    break;
                } else {
                    i13++;
                }
            }
            if (gVar == null || (this.mCurrentMode == 183 && C3593b.C0436b.f29857a.e.Q3())) {
                TopBarView.TopBarLayoutManager topBarLayoutManager = this.mNoneMenuTopBarViewLayoutManager;
                this.mTopBarViewLayoutManager = topBarLayoutManager;
                this.mTopBarView.setLayoutManager(topBarLayoutManager);
                this.mTopBarStyle = 1;
                this.mMenuIndicatorView.setVisibility(4);
                this.mMenuIndicatorView.setTag(null);
                this.mMenuIndicatorView.setOnClickListener(null);
                C3593b.C0436b.f29857a.T0();
            } else {
                TopBarView.TopBarLayoutManager topBarLayoutManager2 = this.mMenuTopBarViewLayoutManager;
                this.mTopBarViewLayoutManager = topBarLayoutManager2;
                this.mTopBarView.setLayoutManager(topBarLayoutManager2);
                this.mTopBarStyle = 0;
                if (isShowMenuIndicatorView()) {
                    getFragment().animateViews(1, false, (View) this.mMenuIndicatorView);
                }
                this.mMenuIndicatorView.setTag(gVar);
                this.mMenuIndicatorView.setOnClickListener(this);
                C3593b.C0436b.f29857a.T0();
            }
        }
        InterfaceC1097u.impl().ifPresent(new A.E0(this, 12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateUltraPixel(String str) {
        V3.B.impl().ifPresent(new C0681f0(4, this, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateVideoFps(String str) {
        String strK = ((C1297f0) Z.a.a().v(C1297f0.class)).f11284f.f11287a.k(this.mCurrentMode);
        LogU.i(TAG, "onVideoFpsClick: current fps:" + strK + ",next fps:" + str);
        if (str == null || strK.equals(str)) {
            return;
        }
        if (M9.a.c(this.mCurrentMode, ((C1297f0) Z.a.a().v(C1297f0.class)).e.f11288a.l(this.mCurrentMode), str)) {
            com.android.camera.data.data.o.B0(this.mCurrentMode, false);
        } else {
            com.android.camera.data.data.o.B0(this.mCurrentMode, true);
        }
        G4.a.f("attr_video_fps", C1299g0.g(str), "click", "top_bar");
        updateConfigItem(208);
        V3.B.impl().ifPresent(new C0673d0(str, 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateVideoQuality(String str) {
        C1301h0 c1301h0 = ((C1297f0) Z.a.a().v(C1297f0.class)).e;
        String strL = c1301h0.f11288a.l(this.mCurrentMode);
        LogU.i(TAG, "onTopAnimClick: current quality:" + strL + ",next quality:" + str);
        if (strL.equals(str)) {
            return;
        }
        if (M9.a.c(this.mCurrentMode, str, ((C1297f0) Z.a.a().v(C1297f0.class)).f11284f.f11287a.k(this.mCurrentMode))) {
            com.android.camera.data.data.o.B0(this.mCurrentMode, false);
        } else {
            com.android.camera.data.data.o.B0(this.mCurrentMode, true);
        }
        c1301h0.setComponentValue(this.mCurrentMode, str);
        V3.B.impl().ifPresent(new com.android.camera.features.mode.capture.n(str, 4));
        G4.a.f("attr_video_quality", c1301h0.i(this.mCurrentMode), "click", "top_bar");
        updateConfigItem(208);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a
    public /* bridge */ /* synthetic */ void addPaddingProvideEvent(Runnable runnable) {
    }

    @Override // V3.e1
    public void animTopBlackCover() {
    }

    @Override // V3.InterfaceC1062c
    public /* bridge */ /* synthetic */ void announceForAccessibility(@StringRes int i10) {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a, k3.j
    public boolean canProvide() {
        return getFragment().isAdded();
    }

    @Override // V3.InterfaceC1062c
    public void changeViewAccessibility(boolean z4) {
        MainTopBarLayout mainTopBarLayout = this.mTopConfigMenu;
        if (mainTopBarLayout != null) {
            mainTopBarLayout.setImportantForAccessibility(z4 ? 1 : 4);
        }
        FragmentTopAlert fragmentTopAlert = this.mFragmentTopAlert;
        if (fragmentTopAlert != null) {
            fragmentTopAlert.changeViewAccessibility(z4);
        }
    }

    @Override // V3.e1
    public void clearAllTipsState() {
        this.mTipsState.clear();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar
    public /* bridge */ /* synthetic */ void clearPaddingProvideEvent() {
    }

    @Override // V3.e1
    public void collapseMenuIndicator() {
        MenuIndicatorView menuIndicatorView;
        MenuIndicatorView menuIndicatorView2 = this.mMenuIndicatorView;
        if (menuIndicatorView2 != null) {
            menuIndicatorView2.setContentDescription(getContext().getString(R.string.esr));
            if (C0628t2.f402f.d && (menuIndicatorView = this.mMenuIndicatorView) != null) {
                menuIndicatorView.postDelayed(new E2(this, 19), 400L);
            }
            this.mMenuIndicatorView.collapse();
        }
    }

    @Override // V3.e1
    public void disableTopBarItem(boolean z4, int... iArr) {
        View topView;
        if (iArr == null) {
            return;
        }
        for (int i10 : iArr) {
            TopBarAdapter topBarAdapter = this.mTopBarAdapter;
            if (topBarAdapter != null) {
                topBarAdapter.disableItem(Integer.valueOf(i10));
            }
            if (z4 && (topView = getTopView(i10)) != null) {
                O.b.e(topView);
            }
        }
    }

    @Override // V3.e1
    public void enableTopBarItem(boolean z4, int... iArr) {
        View topView;
        if (iArr == null) {
            return;
        }
        for (int i10 : iArr) {
            TopBarAdapter topBarAdapter = this.mTopBarAdapter;
            if (topBarAdapter != null) {
                topBarAdapter.enableItem(Integer.valueOf(i10));
            }
            if (z4 && (topView = getTopView(i10)) != null) {
                O.a.d(topView);
            }
        }
    }

    @Override // V3.e1
    public void expandExtraView(com.android.camera.data.data.c cVar, View view, int i10, int i11) {
        if (this.mTopBarView == null) {
            return;
        }
        this.mTopBarExpandManager.expandView(cVar, view, i10, i11, this.mCurrentMode);
    }

    @Override // V3.e1
    public void expandMenuIndicator() {
        MenuIndicatorView menuIndicatorView;
        MenuIndicatorView menuIndicatorView2 = this.mMenuIndicatorView;
        if (menuIndicatorView2 != null) {
            menuIndicatorView2.setContentDescription(getContext().getString(R.string.ess));
            if (C0628t2.f402f.d && (menuIndicatorView = this.mMenuIndicatorView) != null) {
                menuIndicatorView.postDelayed(new W2(this, 19), 400L);
            }
            this.mMenuIndicatorView.expand();
        }
    }

    @Override // V3.e1
    public void forceShowConfigMenu() {
        if (getFragment().isAdded()) {
            O.a.d(this.mTopConfigMenu);
        }
    }

    @Override // V3.e1
    public void forceShowMenuIndicator() {
        if (this.mMenuIndicatorView != null) {
            Log.d(TAG, "[VideoSwitch] forceShowMenuIndicator", new Object[0]);
            Completable.create(new O.a(this.mMenuIndicatorView)).subscribe();
        }
    }

    @Override // V3.e1
    public int getCurrentAiResId() {
        return 0;
    }

    @Override // V3.e1
    public int getCurrentAiSceneLevel() {
        return 0;
    }

    @Override // V3.e1
    public int getDeviceDegree() {
        return getFragment().getDegree();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar
    public int getFragmentInto() {
        return IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar
    public int getLayoutResourceId() {
        return R.layout.edr;
    }

    public Bundle getTipsExtra(String str) {
        return this.mTipsExtra.get(str);
    }

    @Override // V3.e1
    public boolean getTipsState(String str) {
        Boolean bool;
        return (isExtraMenuShowing() || (bool = this.mTipsState.get(str)) == null || !bool.booleanValue()) ? false : true;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar
    public FragmentTopAlert getTopAlert() {
        if (this.mCurrentMode != 164) {
            FragmentTopAlert fragmentTopAlert = this.mFragmentTopAlert;
            if (fragmentTopAlert == null) {
                Log.d(TAG, "getTopAlert(): fragment is null" + getFragment().getDegree(), new Object[0]);
                return null;
            }
            if (fragmentTopAlert.isAdded()) {
                return this.mFragmentTopAlert;
            }
            Log.d(TAG, "getTopAlert(): fragment is not added yet" + getFragment().getDegree(), new Object[0]);
            return null;
        }
        FragmentMiShotTopAlert fragmentMiShotTopAlert = this.mFragmentMiShotTopAlert;
        if (fragmentMiShotTopAlert == null) {
            Log.d(TAG, "getTopAlert(): fragment is null" + getFragment().getDegree(), new Object[0]);
            return null;
        }
        if (fragmentMiShotTopAlert.isAdded()) {
            return this.mFragmentMiShotTopAlert;
        }
        Log.d(TAG, "getTopAlert(): fragment is not added yet" + getFragment().getDegree(), new Object[0]);
        return null;
    }

    public ImageView getTopImage(int i10) {
        return null;
    }

    @Nullable
    public View getTopView(int i10) {
        TopBarView topBarView = this.mTopBarView;
        if (topBarView != null && topBarView.getChildCount() > 0) {
            for (int i11 = 0; i11 < this.mTopBarView.getChildCount(); i11++) {
                View childAt = this.mTopBarView.getChildAt(i11);
                r2.g gVar = (r2.g) childAt.getTag();
                if (gVar != null && gVar.f27820c == i10) {
                    return childAt;
                }
            }
        }
        MenuIndicatorView menuIndicatorView = this.mMenuIndicatorView;
        if (menuIndicatorView != null && menuIndicatorView.getTag() != null) {
            if ((this.mMenuIndicatorView.getTag() instanceof r2.g ? (r2.g) this.mMenuIndicatorView.getTag() : null).f27820c == i10) {
                return this.mMenuIndicatorView;
            }
        }
        return null;
    }

    @Override // V3.e1
    public void hideExtraMenu() {
    }

    @Override // V3.e1
    public void hideTopBar(boolean z4, int... iArr) {
        setTopBarStatus(1);
        if (getFragment().isAdded()) {
            setTopBarVisibility(4, z4, iArr);
            setHideTopBarExcludeConfigItems(iArr);
            V3.K k10 = (V3.K) g.a.f8386a.c(V3.K.class);
            if (k10 != null) {
                k10.hideExtraTopConfig(z4);
            }
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar
    public void initView(View view) {
        this.mMultiSnapNum = (TextView) view.findViewById(R.id.v6_multi_snap_number);
        this.mTopBackgroundView = (ShapeBackGroundView) view.findViewById(R.id.top_config_background);
        this.mTopConfigMenu = (MainTopBarLayout) view.findViewById(R.id.top_config_menu);
        this.mIsVideoCastIntent = Z.a.f().T();
        this.mIsShowRecommendLandscapeTips = true;
        initTopBarItemDecoration();
        initTopBarView(view);
        MenuIndicatorView menuIndicatorView = (MenuIndicatorView) view.findViewById(R.id.menu_indicator);
        this.mMenuIndicatorView = menuIndicatorView;
        menuIndicatorView.setContentDescription(getContext().getString(R.string.esr));
        provideAnimateElement(this.mCurrentMode, null, 2);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a
    public boolean isEnableClick() {
        return this.mEnableClick;
    }

    @Override // V3.e1
    public boolean isExtraMenuShowing() {
        return false;
    }

    @Override // V3.e1
    public boolean isMenuIndicatorExpanding() {
        MenuIndicatorView menuIndicatorView = this.mMenuIndicatorView;
        if (menuIndicatorView != null) {
            return menuIndicatorView.isExpanding();
        }
        return false;
    }

    @Override // V3.e1
    public boolean isShowTopLyingDirectHint() {
        return this.mIsShowTopLyingDirectHint;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a
    @JacocoForceIgnore
    public boolean needViewClear() {
        return true;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a
    public void notifyAfterFrameAvailable(int i10) {
        ((f0.m0) Z.a.i().v(f0.m0.class)).j();
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null && ((Boolean) V3.c1.impl().map(new C0586l(15)).orElse(Boolean.FALSE)).booleanValue()) {
            topAlert.notifyAfterFrameAvailable(i10);
        }
        int i11 = this.mCurrentMode;
        if (i11 != 254 && i11 != 209 && i11 != 210 && i11 != 164 && getTopAlert() != null) {
            if (i10 != 4 && i10 != 8) {
                V3.c1.impl().ifPresent(new V1.p(22));
            }
            V3.c1.impl().ifPresent(new com.android.camera.features.mode.capture.p(17));
            if (this.mCurrentMode != 162) {
                V3.c1.impl().ifPresent(new com.android.camera.features.mode.capture.f(15));
            }
        }
        if (this.mCurrentMode == 162) {
            updateConfigItem(193);
        }
        if (this.mCurrentMode != 204) {
            animTopBlackCover();
        }
        V3.B bA = V3.B.a();
        if (this.mCurrentMode != 254 && bA != null) {
            showTips(bA, false);
        }
        l1 l1VarA = l1.a();
        V3.F fA = V3.F.a();
        Gc.d dVarA = Gc.d.a();
        if (!isExtraMenuShowing() && ((Boolean) V3.R0.impl().map(new C0597n0(13)).orElse(Boolean.FALSE)).booleanValue() && !Z3.a.f()) {
            if (!this.mIsVideoCastIntent || l1VarA == null) {
                if ((fA == null || !fA.jd()) && (dVarA == null || !dVarA.isShowing())) {
                    showTopBar(false, 217, 187);
                }
            } else if (!l1VarA.li() && !l1VarA.w3()) {
                showTopBar(false, new int[0]);
            }
        }
        checkFeatureState();
        refreshMenuIndicatorBackgroundColor();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a
    public void notifyDataChanged(int i10, int i11) {
        Log.d(TAG, C0644w3.i("notifyDataChanged currentMode = ", i11), new Object[0]);
        Z.a.i().t(f0.m0.class).ifPresent(new A3.I(i10, 2));
        int resetType = getFragment().getResetType();
        if (resetType == 4) {
            provideAnimateElement(i11, null, resetType);
        }
        if (i11 == 162 || i11 == 227) {
            updateConfigItem(2848, 178);
        }
        if (i11 == 204) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.n0();
        }
        if (i11 == 163) {
            updateConfigItem(206, 201);
        }
        if (i11 == 171) {
            updateConfigItem(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR);
        }
        attachFragmentTopAlert();
        if (!((Tc.v) Z.a.d().a(Tc.v.class)).c()) {
            updateConfigItem(MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 193);
        }
        FragmentMiShotTopAlert fragmentMiShotTopAlert = this.mFragmentMiShotTopAlert;
        if (fragmentMiShotTopAlert != null) {
            fragmentMiShotTopAlert.updateConfigItem(193);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, k3.j
    public void notifyPreviewRectChange(k3.g gVar, Rect rect, float f10, k3.o oVar) {
        FragmentTopAlert fragmentTopAlert = this.mFragmentTopAlert;
        if (fragmentTopAlert == null || !fragmentTopAlert.canProvide()) {
            return;
        }
        this.mFragmentTopAlert.notifyPreviewRectChange(gVar, rect, f10, oVar);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    @SuppressLint({"NotifyDataSetChanged"})
    public void notifyThemeChanged(int i10, int i11) {
        Log.d(TAG, "notifyThemeChanged", new Object[0]);
        Optional<c1.l> modeUIOpt = getFragment().getModeUIOpt();
        if (modeUIOpt.isPresent()) {
            updateTopBarData(i10, modeUIOpt, 2);
        }
        f0.v0 v0Var = ((f0.u0) Z.a.i().v(f0.u0.class)).b;
        if (v0Var != null) {
            configTopCoverBackground(v0Var, null, i10, 1);
        }
        refreshMenuIndicatorBackgroundColor();
        TopBarExpandManager topBarExpandManager = this.mTopBarExpandManager;
        if (topBarExpandManager != null) {
            topBarExpandManager.reCheckSelectedValueWhileExpand(this.mCurrentMode);
        }
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.notifyThemeChanged(i10, i11);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar
    public void onAttach() {
        attachFragmentTopAlert();
    }

    @Override // V3.Y
    public boolean onBackEvent(int i10) {
        TopBarExpandManager topBarExpandManager = this.mTopBarExpandManager;
        if (topBarExpandManager != null && topBarExpandManager.unexpandViews(true)) {
            return true;
        }
        if (this.mCurrentMode == 188 && i10 == 3) {
            V3.c1.impl().ifPresent(new a2.d(17));
        }
        FragmentTopAlert topAlert = getTopAlert();
        int i11 = this.mCurrentMode;
        if ((i11 == 180 || i11 == 164) && com.android.camera.data.data.o.T() && topAlert != null && topAlert.getAudioMapVisibilityState() == 8) {
            topAlert.removeHandlerCallBack();
            topAlert.setAudioMapVisibility(0);
            topAlert.setVolumeControlAnimationViewVisibility(8);
            topAlert.setVolumeControlPanelVisibility(8);
        }
        if (topAlert != null) {
            topAlert.showRightPart(true);
            topAlert.showMishotLeftTips(true);
        }
        if (((Boolean) V3.c1.impl().map(new A3.H(15)).orElse(Boolean.FALSE)).booleanValue()) {
            if (i10 != 4) {
                V3.c1.impl().ifPresent(new a2.e(22));
            } else {
                V3.c1.impl().ifPresent(new C1527n(11));
            }
        }
        return false;
    }

    @Override // V3.e1
    @JacocoIgnore(ignore = false, key = "isTopConfigTextureBeautyMode", type = 0)
    public void onBeautyModeClick(View view) {
        C1300h c1300h = (C1300h) Z.a.a().v(C1300h.class);
        String strG = c1300h.g(this.mCurrentMode);
        if (strG.equals(c1300h.getComponentValue(this.mCurrentMode))) {
            return;
        }
        c1300h.setComponentValue(this.mCurrentMode, strG);
        G4.a.f("attr_beauty_type_button", com.android.camera.data.data.h.d1("female") ? "classic" : "texture", "click", "none");
        V3.B.impl().ifPresent(new C0746z0(strG, 4));
        if (C0628t2.f402f.d && view != null) {
            view.postDelayed(new Be.i(4, this, view), 400L);
        }
        V3.c1.impl().ifPresent(new S0.c(2, c1300h, strG));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener;
        final r2.g gVar = (r2.g) view.getTag();
        boolean zAnyMatch = (getHideTopBarExcludeConfigItems() == null || gVar == null) ? false : Arrays.stream(getHideTopBarExcludeConfigItems()).anyMatch(new IntPredicate() { // from class: com.android.camera2.compat.theme.custom.mm.top.i
            @Override // java.util.function.IntPredicate
            public final boolean test(int i10) {
                return MainTopBar.lambda$onClick$49(gVar, i10);
            }
        });
        if (Z3.a.b() && !zAnyMatch) {
            Log.d(TAG, "TopBar onClick: doing action", new Object[0]);
            return;
        }
        if (!isEnableClick()) {
            Log.d(TAG, "TopBar onClick: disable click", new Object[0]);
            return;
        }
        if (Z3.a.f()) {
            Log.d(TAG, "TopBar onClick: isPrepareRecording", new Object[0]);
            return;
        }
        Optional<U> map = a4.d.impl().map(new A3.U(11));
        Boolean bool = Boolean.FALSE;
        if (((Boolean) map.orElse(bool)).booleanValue() || ((Boolean) a4.b.impl().map(new C0665b0(26)).orElse(bool)).booleanValue()) {
            Log.d(TAG, "TopBar onClick: disable click, cuz zooming condition", new Object[0]);
            return;
        }
        TopBarExpandManager topBarExpandManager = this.mTopBarExpandManager;
        if (topBarExpandManager != null && topBarExpandManager.isItemAnimateRunning()) {
            Log.d(TAG, "TopBar onClick: item animate running", new Object[0]);
            return;
        }
        if (g.a.f8386a.d(V3.g1.class).isPresent()) {
            Log.d(TAG, "top editor running", new Object[0]);
            return;
        }
        d3.m.impl().ifPresent(new Y1.d(19));
        if (R.id.menu_indicator == view.getId()) {
            if (getFragment().isEnableClick() && (onClickListener = gVar.f27824i) != null) {
                onClickListener.onClick(view);
                return;
            }
            return;
        }
        View.OnClickListener onClickListener2 = gVar.f27824i;
        if (onClickListener2 != null) {
            gVar.e = true;
            onClickListener2.onClick(view);
        }
    }

    @Override // V3.e1
    @JacocoIgnore(ignore = false, key = "isCloseFocusSupport", type = 2)
    public void onCloseFocusClick(View view) {
        V3.B.impl().ifPresent(new com.android.camera.fragment.s(15, (byte) 0));
        V3.c1.impl().ifPresent(new C0740x0(this, 19));
    }

    @Override // V3.e1
    public void onConfigItemsUpdate() {
        Optional<c1.l> modeUIOpt = getFragment().getModeUIOpt();
        if (modeUIOpt.isPresent()) {
            updateTopBarData(this.mCurrentMode, modeUIOpt, 2);
            this.mTopBarAdapter.notifyDataSetChanged();
            Log.d(TAG, "onConfigItemsUpdate", new Object[0]);
        }
    }

    @Override // V3.e1
    public void onCvClick(View view) {
        LogU.i(TAG, "onCvClick");
        C1329w c1329w = (C1329w) Z.a.a().v(C1329w.class);
        if (c1329w.j(this.mCurrentMode)) {
            String disableReasonString = c1329w.getDisableReasonString(getContext());
            if (disableReasonString != null) {
                V3.c1.impl().ifPresent(new A3.N(disableReasonString, 4));
                return;
            }
            return;
        }
        String strG = c1329w.g(this.mCurrentMode);
        if (strG == null || strG.equals(c1329w.getComponentValue(this.mCurrentMode))) {
            return;
        }
        c1329w.setComponentValue(this.mCurrentMode, strG);
        V3.B.impl().ifPresent(new L1(strG, 4));
        if (C0628t2.f402f.d && view != null) {
            view.postDelayed(new Fc.k(5, this, view), 400L);
        }
        updateConfigItem(190);
        V3.c1.impl().ifPresent(new com.android.camera2.compat.theme.custom.mm.cinemaster.l(1, c1329w, strG));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar
    public void onDetach() {
        detachFragmentTopAlert();
    }

    @Override // V3.e1
    public void onEisClick(View view) {
        boolean zC0 = com.android.camera.data.data.h.C0();
        boolean z4 = !zC0;
        e0.q qVarF = Z.a.f();
        qVarF.f();
        qVarF.m(com.android.camera.data.data.h.D(this.mCurrentMode), z4);
        qVarF.b();
        updateConfigItem(160);
        V3.B.impl().ifPresent(new C0682f1(this, z4, 3));
        Resources resources = view.getResources();
        V3.c1.impl().ifPresent(new C0688h(!zC0 ? resources.getString(R.string.gt0, resources.getString(R.string.gsb)) : resources.getString(R.string.gsz, resources.getString(R.string.gsb)), 2));
        if (C0628t2.f402f.d) {
            view.postDelayed(new RunnableC0532a0(view, 21), 400L);
        }
    }

    @Override // V3.e1
    public void onEisProClick(View view) {
        LogU.i(TAG, "onEisProClick");
        C2291D c2291d = (C2291D) Z.a.i().v(C2291D.class);
        String componentValue = c2291d.getComponentValue(this.mCurrentMode);
        c2291d.setComponentValue(this.mCurrentMode, "off");
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_common";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c("super_eis_pro", "attr_feature_name");
        iVar.c(Boolean.FALSE, "attr_value");
        iVar.c("click", "attr_trigger_mode");
        iVar.d();
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.qd("off");
        }
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA != null) {
            c1VarA.alertTopBarOperationTip("super_eis_pro", 0, "normal".equals(componentValue) ? O9.f.tip_eis_off : "pro".equals(componentValue) ? O9.f.tip_eis_pro_off : -1);
        }
    }

    public void onExpandValueChange(com.android.camera.data.data.c cVar, String str, String str2) {
    }

    @Override // V3.e1
    public void onFlashClick(View view) {
        LogU.i(TAG, "onFlashClick");
        if (((StrikethroughImageView) view).isAnimating()) {
            return;
        }
        b0.D d = (b0.D) ((C2784a.C0314a) Z.a.h()).a().v(b0.D.class);
        if (d.y(this.mCurrentMode)) {
            int disableReasonString = d.getDisableReasonString();
            if (disableReasonString != 0) {
                V3.c1.impl().ifPresent(new c1.f(disableReasonString, 3));
                return;
            }
            return;
        }
        if (d.getComponentValue(this.mCurrentMode).equals("108")) {
            b4.c(getActivity(), R.string.f0d, false);
            return;
        }
        if (d.disableUpdate()) {
            int disableReasonString2 = d.getDisableReasonString();
            if (disableReasonString2 != 0) {
                b4.c(getActivity(), disableReasonString2, false);
            }
            Log.w(TAG, "ignore click flash for disable update", new Object[0]);
            return;
        }
        if (this.mTopBarView != null && d.f()) {
            expandExtraView(d, view, 193, 4);
            return;
        }
        updateFlash(d.n(this.mCurrentMode));
        if (!C0628t2.f402f.d || view == null) {
            return;
        }
        view.postDelayed(new RunnableC1601d(this, view, 0), 400L);
    }

    @Override // V3.e1
    public void onHdrClick(View view) {
        LogU.i(TAG, "onHdrClick");
        if (com.android.camera.data.data.j.G(this.mCurrentMode)) {
            V3.c1.impl().ifPresent(new C1615j(0));
            return;
        }
        b0.W0 w0A = Z.a.a();
        b0.F f10 = (b0.F) w0A.v(b0.F.class);
        b0.D d = (b0.D) w0A.v(b0.D.class);
        if (f10.isEmpty() || f10.getItems().size() < 2) {
            return;
        }
        String strG = f10.g(this.mCurrentMode);
        V3.B.impl().ifPresent(new C0708m0(strG, 4));
        f10.setComponentValue(this.mCurrentMode, strG);
        if (d.C(this.mCurrentMode, strG)) {
            updateConfigItem(193);
        }
        V3.B.impl().ifPresent(new C0746z0(strG, 5));
        V3.c1.impl().ifPresent(new S0.c(3, this, f10));
        if (C0628t2.f402f.d && view != null) {
            view.postDelayed(new RunnableC1601d(this, view, 1), 400L);
        }
        G4.a.f("attr_hdr", strG, null, "top_bar");
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, k3.j
    @SuppressLint({"NotifyDataSetChanged"})
    public void onLayoutChange(k3.g gVar, k3.g gVar2) {
        if (Y.a.f10219f.b) {
            Optional<c1.l> modeUIOpt = getFragment().getModeUIOpt();
            if (modeUIOpt.isPresent()) {
                updateTopBarData(this.mCurrentMode, modeUIOpt, 2);
            }
        }
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !topAlert.canProvide()) {
            return;
        }
        topAlert.onLayoutChange(gVar, gVar2);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        if (!Z.a.f().O()) {
            return false;
        }
        V3.j1.A9();
        TopEditorHelperKt.loadTopEditor();
        return false;
    }

    @Override // V3.e1
    public void onMacroClick(View view) {
        LogU.i(TAG, "onMacroClick");
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(255);
        }
        int i10 = com.android.camera.data.data.h.A0(this.mCurrentMode) ? R.string.grg : R.string.grf;
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA != null) {
            c1VarA.alertTopBarOperationTip("macro", 0, i10);
        }
    }

    @Override // V3.e1
    public void onMeterClick(View view) {
        LogU.i(TAG, "onMeterClick");
        Z.a.a().t(b0.K.class).ifPresent(new Y1(3, this, view));
        if (!C0628t2.f402f.d || view == null) {
            return;
        }
        view.postDelayed(new Be.f(10, this, view), 400L);
    }

    @Override // V3.e1
    public void onMiLiveVideoQualityClick(View view) {
        d0.g gVar = (d0.g) Z.a.g().v(d0.g.class);
        String componentValue = gVar.getComponentValue(this.mCurrentMode);
        String strG = gVar.g(this.mCurrentMode);
        LogU.i(TAG, "onMiLiveVideoQualityClick: current quality:" + componentValue + ",next quality:" + strG);
        if (componentValue.equals(strG)) {
            return;
        }
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.B1(187, strG);
        }
        if (!C0628t2.f402f.d || view == null) {
            return;
        }
        view.postDelayed(new RunnableC1609g(this, view, 1), 400L);
    }

    @Override // V3.e1
    public void onRatioClick(View view) {
        LogU.i(TAG, "onRatioClick");
        Z.a.a().t(b0.U.class).ifPresent(new S0.g(1, this, view));
        if (!C0628t2.f402f.d || view == null) {
            return;
        }
        view.postDelayed(new RunnableC0640w(6, this, view), 400L);
    }

    @Override // V3.e1
    public void onRawClick(View view) {
        LogU.i(TAG, "onRawClick");
        boolean zL = ((b0.V) Z.a.a().v(b0.V.class)).l(this.mCurrentMode);
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(237);
        }
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA != null) {
            c1VarA.alertTopBarOperationTip("raw", 0, zL ? R.string.gs_ : R.string.gru);
        }
        InterfaceC1064d.impl().ifPresent(new A3.O(zL, 2));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a
    public void onShot(X.h hVar) {
    }

    @Override // V3.e1
    public void onSlowMotionVideoFpsClick(View view) {
        LogU.i(TAG, "onSlowMotionVideoFpsClick");
        b0.Y y10 = (b0.Y) Z.a.a().v(b0.Y.class);
        if (this.mTopBarView != null && y10.f()) {
            expandExtraView(y10, view, 204, 4);
            return;
        }
        String strG = y10.g(this.mCurrentMode);
        if (C0628t2.f402f.d && view != null) {
            view.postDelayed(new Be.d(7, this, view), 400L);
        }
        updateSlowMotionVideoFps(strG);
    }

    @Override // V3.e1
    public void onSlowMotionVideoQualityClick(View view) {
        LogU.i(TAG, "onSlowMotionVideoQualityClick");
        b0.Z z4 = (b0.Z) Z.a.a().v(b0.Z.class);
        if (this.mTopBarView != null && z4.f()) {
            expandExtraView(z4, view, 213, 4);
            return;
        }
        if (C0628t2.f402f.d && view != null) {
            view.postDelayed(new RunnableC0568h1(6, this, view), 400L);
        }
        String strG = z4.g(this.mCurrentMode);
        if (strG == null || strG.equals(z4.getComponentValue(this.mCurrentMode))) {
            return;
        }
        updateSlowMotionVideoQuality(strG);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar
    public void onStop() {
        this.mIsShowTopLyingDirectHint = false;
        reverseExpandTopBar(false);
    }

    @Override // V3.e1
    public void onTimerClick(View view) {
        LogU.i(TAG, "onTimerClick");
        Z.a.i().t(f0.l0.class).ifPresent(new C0551e(2, this, view));
    }

    @Override // V3.e1
    public void onUltraPixelClick(View view) {
        C1293d0 c1293d0 = (C1293d0) ((C2784a.C0314a) Z.a.h()).a().v(C1293d0.class);
        if (this.mTopBarView == null || !c1293d0.f()) {
            updateUltraPixel(c1293d0.l(this.mCurrentMode));
        } else {
            expandExtraView(c1293d0, view, 209, 4);
        }
    }

    @Override // V3.e1
    public void onVideoFpsClick(View view) {
        C1299g0 c1299g0 = ((C1297f0) Z.a.a().v(C1297f0.class)).f11284f;
        if (this.mTopBarView != null && c1299g0.f()) {
            expandExtraView(c1299g0, view, 174, 4);
            return;
        }
        if (C0628t2.f402f.d && view != null) {
            view.postDelayed(new M3.a(4, this, view), 400L);
        }
        updateVideoFps(c1299g0.i(this.mCurrentMode));
    }

    @Override // V3.e1
    public void onVideoQualityClick(View view) {
        C1301h0 c1301h0 = ((C1297f0) Z.a.a().v(C1297f0.class)).e;
        if (this.mTopBarView != null && c1301h0.f()) {
            expandExtraView(c1301h0, view, 173, 4);
            return;
        }
        if (C0628t2.f402f.d && view != null) {
            view.postDelayed(new I.a(6, this, view), 400L);
        }
        updateVideoQuality(c1301h0.h(this.mCurrentMode));
    }

    @Override // V3.e1
    public void onclickCclock(View view) {
        LogU.i(TAG, "onclickCclock");
        V3.B.impl().ifPresent(new Vc.a(11));
        if (!C0628t2.f402f.d || view == null) {
            return;
        }
        view.postDelayed(new RunnableC1609g(this, view, 0), 400L);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a
    public void provideAnimateElement(int i10, List<Completable> list, int i11) {
        Log.d(TAG, B2.e(i10, i11, "provideAnimateElement mode = ", " resetType = "), new Object[0]);
        Optional<c1.l> modeUIOpt = getFragment().getModeUIOpt();
        if (modeUIOpt.isPresent() && !((Tc.v) Z.a.d().a(Tc.v.class)).c()) {
            int i12 = this.mCurrentMode;
            if (i12 != i10 && (i12 == 164 || i10 == 164)) {
                V3.c1.impl().ifPresent(new P.a(29));
            }
            boolean z4 = i11 == 4;
            if (z4) {
                showTopBar(true, new int[0]);
            }
            if (i10 != this.mCurrentMode) {
                boolean z7 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.k4()) {
                    this.mIsShowRecommendLandscapeTips = true;
                }
            }
            this.mCurrentMode = i10;
            if (getFragment().getIsInModeChanging() || i11 == 4) {
                this.mIsShowTopLyingDirectHint = false;
            }
            onBackEvent((i11 == 64 || i11 == 16) ? 7 : 4);
            f0.v0 v0Var = ((f0.u0) Z.a.i().v(f0.u0.class)).b;
            if (v0Var != null) {
                configTopCoverBackground(v0Var, list, i10, i11);
            }
            FragmentTopAlert topAlert = getTopAlert();
            if (topAlert != null) {
                topAlert.provideAnimateElement(i10, list, i11);
            }
            if (this.mTopConfigMenu.getVisibility() != 0 && !((s4.e) Z.a.g().v(s4.e.class)).b() && z4) {
                showTopBar(false, new int[0]);
            }
            int degree = getFragment().getDegree();
            boolean z10 = C3294f.z();
            if ((getFragment().isLeftLandscapeMode() && !z10) || com.android.camera.module.L.b(this.mCurrentMode)) {
                degree = 90;
            }
            TopBarView topBarView = this.mTopBarView;
            if (topBarView != null) {
                topBarView.setDegree(degree);
            }
            l1 l1VarA = l1.a();
            if (this.mIsVideoCastIntent && l1VarA != null && (l1VarA.w3() || l1VarA.li())) {
                hideTopBar(false, new int[0]);
            }
            if ((i11 & 256) == 256) {
                this.mTopBarAdapter.resetData();
            }
            updateTopBarData(i10, modeUIOpt, i11);
            hidePopUpTip();
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a
    public void provideRotateItem(List<View> list, int i10) {
        TopBarExpandManager topBarExpandManager;
        if (this.mTopBarView != null && !getFragment().isLeftLandscapeMode() && !com.android.camera.module.L.b(this.mCurrentMode)) {
            this.mTopBarView.setDegree(i10);
            for (int i11 = 0; i11 < this.mTopBarView.getChildCount(); i11++) {
                View childAt = this.mTopBarView.getChildAt(i11);
                if ((childAt.getTag() instanceof r2.g) && ((r2.g) childAt.getTag()).f27821f) {
                    list.add(childAt);
                }
            }
        }
        if (this.mTopBarExpandView != null && (topBarExpandManager = this.mTopBarExpandManager) != null) {
            topBarExpandManager.setDegree(i10);
            for (int i12 = 0; i12 < this.mTopBarExpandView.getChildCount(); i12++) {
                list.add(this.mTopBarExpandView.getChildAt(i12));
            }
        }
        list.add(this.mMultiSnapNum);
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.provideRotateItem(list, i10);
        }
    }

    @Override // V3.e1
    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    public void recheckFlashFrontAdjust(String str) {
        boolean zEquals = Objects.equals(str, "107");
        int i10 = 5;
        InterfaceC1086o.impl().ifPresent(new C0725s0(zEquals, i10));
        V3.c1.impl().ifPresent(new C0676e(zEquals, i10));
    }

    @Override // V3.e1
    public void refreshExtraMenu() {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, S3.a
    public void registerProtocol() {
    }

    @Override // V3.e1
    public void removeExtraMenu(int i10) {
    }

    @Override // V3.e1
    public boolean reverseExpandTopBar(boolean z4) {
        if (this.mTopBarView == null) {
            return false;
        }
        return this.mTopBarExpandManager.unexpandViews(z4);
    }

    @Override // V3.e1
    public void setAiSceneImageLevel(int i10) {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a
    public void setClickEnable(boolean z4) {
        this.mEnableClick = z4;
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.setClickEnable(z4);
        }
    }

    @Override // V3.e1
    public void setConfigMenuResetWhenRestartmode() {
        this.mTopConfigMenu.setTag(-1);
    }

    @Override // V3.e1
    public void setIsShowTopLyingDirectHint(boolean z4) {
        this.mIsShowTopLyingDirectHint = z4;
    }

    @Override // V3.e1
    public void setMenuIndicatorState(int i10) {
        MenuIndicatorView menuIndicatorView = this.mMenuIndicatorView;
        if (menuIndicatorView != null) {
            menuIndicatorView.setState(i10);
        }
    }

    @Override // V3.e1
    public void setMenuIndicatorVisibility(int i10) {
        MenuIndicatorView menuIndicatorView = this.mMenuIndicatorView;
        if (menuIndicatorView != null) {
            menuIndicatorView.setVisibility(i10);
        }
    }

    @Override // V3.e1
    public void setTipsExtra(String str, Bundle bundle) {
        this.mTipsExtra.put(str, bundle);
    }

    @Override // V3.e1
    public void setTipsState(String str, boolean z4) {
        this.mTipsState.put(str, Boolean.valueOf(z4));
    }

    public /* bridge */ /* synthetic */ void showExtraMenu() {
    }

    public void showOrHideFirstUseBubble() {
        TopBarView topBarView;
        if (Z.a.f().g("pref_camera_first_cinematic_style_use_hint_shown_key", true)) {
            C3435c c3435c = this.mPopupWindow;
            if ((c3435c == null || !c3435c.isShowing()) && (topBarView = this.mTopBarView) != null) {
                topBarView.post(new Runnable() { // from class: com.android.camera2.compat.theme.custom.mm.top.MainTopBar.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (MainTopBar.this.mTopBarView == null) {
                            return;
                        }
                        TopBarView.TopBarViewHolder topBarViewHolderFindViewHolderForAdapterPosition = MainTopBar.this.mTopBarView.findViewHolderForAdapterPosition(MainTopBar.this.mTopBarView.getChildCount() - 1);
                        if (topBarViewHolderFindViewHolderForAdapterPosition == null) {
                            return;
                        }
                        View view = topBarViewHolderFindViewHolderForAdapterPosition.itemView;
                        MainTopBar.this.mPopupWindow = new C3435c(MainTopBar.this.getActivity());
                        MainTopBar.this.mPopupWindow.b(10);
                        AdaptiveTextView adaptiveTextView = new AdaptiveTextView(MainTopBar.this.getContext());
                        adaptiveTextView.setGravity(17);
                        adaptiveTextView.setText(R.string.fnt);
                        adaptiveTextView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                        adaptiveTextView.setMarqueeRepeatLimit(-1);
                        adaptiveTextView.setSingleLine();
                        adaptiveTextView.setFocusable(true);
                        adaptiveTextView.setFocusableInTouchMode(true);
                        adaptiveTextView.setHorizontallyScrolling(true);
                        adaptiveTextView.setTextSize(0, MainTopBar.this.getResources().getDimensionPixelSize(R.dimen.bgw));
                        adaptiveTextView.measure(View.MeasureSpec.getMode(0), View.MeasureSpec.getMode(0));
                        int dimensionPixelSize = MainTopBar.this.getContext().getResources().getDimensionPixelSize(R.dimen.bgz);
                        adaptiveTextView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
                        adaptiveTextView.setMaxWidth(MainTopBar.this.getContext().getResources().getDimensionPixelSize(R.dimen.bgv));
                        MainTopBar.this.mPopupWindow.setContentView(adaptiveTextView);
                        MainTopBar.this.mPopupWindow.f28847g = 3000;
                        MainTopBar.this.mPopupWindow.setFocusable(false);
                        MainTopBar.this.mPopupWindow.setTouchable(false);
                        MainTopBar.this.setCineLookGuidePopLocation(view);
                    }
                });
            }
        }
    }

    @Override // V3.e1
    public void showTips(V3.B b, boolean z4) {
        FragmentTopAlert topAlert;
        b.M5();
        if (getTipsState("ai_watermark")) {
            setTipsState("ai_watermark", false);
            b.D5(true);
        }
        if (getTipsState("hdr")) {
            setTipsState("hdr", false);
            b.I8();
        }
        if (getTipsState("cvtype")) {
            setTipsState("cvtype", false);
            b.R2();
        }
        if (getTipsState("live_shot")) {
            setTipsState("live_shot", false);
            b.t2();
        }
        if (!isExtraMenuShowing()) {
            b.r6();
        }
        if (this.mIsShowRecommendLandscapeTips && Z.a.f().K() && !C3294f.f28108n) {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.k4()) {
                this.mIsShowRecommendLandscapeTips = false;
                b.Pb();
            }
        }
        if (getTipsState("track_focus_desc") && !com.android.camera.data.data.v.A()) {
            setTipsState("track_focus_desc", false);
            b.C8();
        }
        if (getTipsState("audio_track_desc")) {
            setTipsState("audio_track_desc", false);
            b.Pc();
        }
        if (getTipsState("mutex_hdr_quality")) {
            setTipsState("mutex_hdr_quality", false);
            b.Sh(getTipsExtra("mutex_hdr_quality"));
        }
        int i10 = this.mCurrentMode;
        boolean z10 = (i10 == 162 || i10 == 169) && Z3.a.h();
        if (!isExtraMenuShowing() && !z10) {
            setTipsState("macro", false);
            b.S1();
        }
        if (!isExtraMenuShowing()) {
            setTipsState("timer_burst", false);
            b.W6();
        }
        if (!isExtraMenuShowing()) {
            b.K7();
        }
        if (!isExtraMenuShowing()) {
            b.Ad();
        }
        l1 l1VarA = l1.a();
        if (this.mIsVideoCastIntent && l1VarA != null) {
            if (l1VarA.li()) {
                b.ce();
            }
            if (!isExtraMenuShowing() && (topAlert = getTopAlert()) != null) {
                topAlert.hideRecordingTime();
            }
        }
        if (!isExtraMenuShowing()) {
            b.X8();
        }
        if (!isExtraMenuShowing() && !((Boolean) V3.R0.impl().map(new C0586l(11)).orElse(Boolean.FALSE)).booleanValue()) {
            b.q3();
        }
        FragmentTopAlert topAlert2 = getTopAlert();
        s4.e eVar = (s4.e) Z.a.g().v(s4.e.class);
        if (!isExtraMenuShowing() && (((com.android.camera.data.data.h.I0(this.mCurrentMode) && !com.android.camera.data.data.v.K()) || (com.android.camera.data.data.h.I0(this.mCurrentMode) && !eVar.b())) && topAlert2 != null && !Z.a.i().f21957x)) {
            topAlert2.alertHistogram(0);
        }
        if (!isExtraMenuShowing() && com.android.camera.data.data.h.J0(this.mCurrentMode) && !com.android.camera.data.data.v.K() && topAlert2 != null) {
            topAlert2.alertAudioMap(0);
            topAlert2.getVolumeControlPanel().a(com.android.camera.data.data.j.l(this.mCurrentMode));
            topAlert2.setAudioMapVisibility(0);
            topAlert2.setVolumeControlPanelGone(8);
        }
        if (isExtraMenuShowing()) {
            return;
        }
        b.k8(false);
    }

    @Override // V3.e1
    public void showTopBar(boolean z4, @Nullable int... iArr) {
        setHideTopBarExcludeConfigItems(null);
        setTopBarStatus(0);
        if (getFragment().isAdded()) {
            setTopBarVisibility(0, z4, iArr);
        }
        V3.K k10 = (V3.K) g.a.f8386a.c(V3.K.class);
        if (k10 != null) {
            k10.showExtraTopConfig();
        }
    }

    @Override // V3.e1
    @JacocoIgnore(ignore = false, key = "isSupportLiveShot", type = 0)
    public void startLiveShotAnimation() {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, S3.a
    public void unRegisterProtocol() {
    }

    @Override // V3.e1
    public void updateConfigItem(int... iArr) {
        for (int i10 : iArr) {
            Log.d(TAG, C0644w3.i("updateConfigItem configItem = ", i10), new Object[0]);
            this.mTopBarAdapter.notifyTopBarItemChanged(i10);
            V3.K k10 = (V3.K) g.a.f8386a.c(V3.K.class);
            TopBarExpandManager topBarExpandManager = this.mTopBarExpandManager;
            if (topBarExpandManager != null) {
                topBarExpandManager.reCheckSelectedValueWhileExpand(this.mCurrentMode);
            }
            if (k10 != null) {
                k10.updateExtraConfigItem(iArr);
            }
            FragmentMiShotTopAlert fragmentMiShotTopAlert = this.mFragmentMiShotTopAlert;
            if (fragmentMiShotTopAlert != null) {
                fragmentMiShotTopAlert.updateConfigItem(i10);
            }
        }
    }

    @Override // V3.e1
    public void updateVideoFlash() {
        updateFlash(((b0.D) ((C2784a.C0314a) Z.a.h()).a().v(b0.D.class)).n(162));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar
    public void updateView(View view, @Nullable Bundle bundle) {
        int iB = C3290b.n().b.B();
        this.mTopBackgroundHeight = iB;
        this.mTopBackgroundView.e(C3294f.f28101g, iB);
        ((ViewGroup.MarginLayoutParams) this.mTopBackgroundView.getLayoutParams()).height = this.mTopBackgroundHeight;
        if (C3290b.b()) {
            ShapeBackGroundView shapeBackGroundView = this.mTopBackgroundView;
            int iA = C3290b.n().b.A();
            shapeBackGroundView.f16583s = true;
            shapeBackGroundView.f16585u = iA;
        }
        refreshMenuIndicatorBackgroundColor();
        intoTopBarUIDebugMode();
    }
}
