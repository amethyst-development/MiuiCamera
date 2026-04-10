package com.android.camera2.compat.theme.custom.mm.top;

import A.C0561g;
import A3.C0690h1;
import A3.C0693i0;
import A3.C0725s0;
import C3.C0777e;
import S3.g;
import V3.InterfaceC1072h;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.android.camera.R;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.xiaomi.camera.basic.Global;
import io.reactivex.Completable;
import java.util.List;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public class TopBarCompat implements ITopBar, V3.Y, V3.e1 {
    private BaseFragmentTopBar mBaseFragmentTopConfig;
    private int mCurrentAiSceneLevel;
    protected int mCurrentMode;
    private ITopBar mCurrentTopBar;

    public TopBarCompat(BaseFragmentTopBar baseFragmentTopBar) {
        this.mBaseFragmentTopConfig = baseFragmentTopBar;
        e0.q qVarF = Z.a.f();
        this.mCurrentMode = qVarF.B(qVarF.f21573r);
        this.mCurrentTopBar = new MainTopBar(this.mBaseFragmentTopConfig);
    }

    private int getAiSceneResId(int i10) {
        TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(R.array.cm);
        int resourceId = R.drawable.ic_new_ai_scene_off_mm;
        if (i10 >= 0 && i10 < typedArrayObtainTypedArray.length()) {
            resourceId = typedArrayObtainTypedArray.getResourceId(i10, R.drawable.ic_new_ai_scene_off_mm);
        }
        typedArrayObtainTypedArray.recycle();
        return resourceId;
    }

    private BaseFragmentTopBar getFragment() {
        return this.mBaseFragmentTopConfig;
    }

    private Resources getResources() {
        return getFragment().isAdded() ? getFragment().getResources() : Global.getApplication().getResources();
    }

    private Optional<V3.e1> getTopBarOpt() {
        return Optional.of(this.mCurrentTopBar).map(new A3.H(16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ V3.e1 lambda$getTopBarOpt$0(ITopBar iTopBar) {
        return (V3.e1) iTopBar;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a
    public /* bridge */ /* synthetic */ void addPaddingProvideEvent(Runnable runnable) {
    }

    @Override // V3.e1
    public void animTopBlackCover() {
        getTopBarOpt().ifPresent(new a2.e(23));
    }

    @Override // V3.InterfaceC1062c
    public /* bridge */ /* synthetic */ void announceForAccessibility(@StringRes int i10) {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a, k3.j
    public boolean canProvide() {
        return this.mCurrentTopBar.canProvide();
    }

    @Override // V3.InterfaceC1062c
    public void changeViewAccessibility(boolean z4) {
        getTopBarOpt().ifPresent(new C0725s0(z4, 6));
    }

    @Override // V3.e1
    public void clearAllTipsState() {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().clearAllTipsState();
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar
    public /* bridge */ /* synthetic */ void clearPaddingProvideEvent() {
    }

    @Override // V3.e1
    public void collapseMenuIndicator() {
        ITopBar iTopBar = this.mCurrentTopBar;
        if (iTopBar != null) {
            ((V3.e1) iTopBar).collapseMenuIndicator();
        }
    }

    @Override // V3.e1
    public void disableTopBarItem(boolean z4, int... iArr) {
        getTopBarOpt().ifPresent(new P5.F(z4, iArr));
    }

    @Override // V3.e1
    public void enableTopBarItem(boolean z4, int... iArr) {
        getTopBarOpt().ifPresent(new A3.K(z4, iArr, 5));
    }

    @Override // V3.e1
    @JacocoForceIgnore
    public void expandExtraView(com.android.camera.data.data.c cVar, View view, int i10, int i11) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().expandExtraView(cVar, view, i10, i11);
        }
    }

    @Override // V3.e1
    public void expandMenuIndicator() {
        getTopBarOpt().ifPresent(new com.android.camera.features.mode.capture.i(15));
    }

    @Override // V3.e1
    public void forceShowConfigMenu() {
        getTopBarOpt().ifPresent(new Y1.d(20));
    }

    @Override // V3.e1
    public void forceShowMenuIndicator() {
        getTopBarOpt().ifPresent(new a2.d(19));
    }

    @Override // V3.e1
    public int getCurrentAiResId() {
        return getAiSceneResId(this.mCurrentAiSceneLevel);
    }

    @Override // V3.e1
    public int getCurrentAiSceneLevel() {
        return this.mCurrentAiSceneLevel;
    }

    @Override // V3.e1
    public int getDeviceDegree() {
        return getFragment().getDegree();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar
    public int getFragmentInto() {
        return this.mCurrentTopBar.getFragmentInto();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar
    public int getLayoutResourceId() {
        return this.mCurrentTopBar.getLayoutResourceId();
    }

    public /* bridge */ /* synthetic */ Bundle getTipsExtra(String str) {
        return null;
    }

    @Override // V3.e1
    public boolean getTipsState(String str) {
        if (getTopBarOpt().isPresent()) {
            return getTopBarOpt().get().getTipsState(str);
        }
        return true;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar
    public FragmentTopAlert getTopAlert() {
        return this.mCurrentTopBar.getTopAlert();
    }

    @Override // V3.e1
    public void hideExtraMenu() {
        if (isExtraMenuShowing()) {
            onBackEvent(6);
        }
    }

    @Override // V3.e1
    public void hideTopBar(boolean z4, int... iArr) {
        getTopBarOpt().ifPresent(new C0777e(z4, iArr));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar
    public void initView(View view) {
        this.mCurrentTopBar.initView(view);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a
    @JacocoForceIgnore
    public boolean isEnableClick() {
        return this.mCurrentTopBar.isEnableClick();
    }

    @Override // V3.e1
    public boolean isExtraMenuShowing() {
        if (getTopBarOpt().isPresent()) {
            return getTopBarOpt().get().isExtraMenuShowing();
        }
        return false;
    }

    @Override // V3.e1
    public boolean isMenuIndicatorExpanding() {
        ITopBar iTopBar = this.mCurrentTopBar;
        if (iTopBar != null) {
            return ((V3.e1) iTopBar).isMenuIndicatorExpanding();
        }
        return false;
    }

    @Override // V3.e1
    public boolean isShowTopLyingDirectHint() {
        if (getTopBarOpt().isPresent()) {
            return getTopBarOpt().get().isShowTopLyingDirectHint();
        }
        return false;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a
    @JacocoForceIgnore
    public boolean needViewClear() {
        return this.mCurrentTopBar.needViewClear();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a
    public void notifyAfterFrameAvailable(int i10) {
        this.mCurrentTopBar.notifyAfterFrameAvailable(i10);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a
    public void notifyDataChanged(int i10, int i11) {
        this.mCurrentTopBar.notifyDataChanged(i10, i11);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, k3.j
    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public void notifyPreviewRectChange(k3.g gVar, Rect rect, float f10, k3.o oVar) {
        this.mCurrentTopBar.notifyPreviewRectChange(gVar, rect, f10, oVar);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public void notifyThemeChanged(int i10, int i11) {
        this.mCurrentTopBar.notifyThemeChanged(i10, i11);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar
    public void onAttach() {
        ITopBar iTopBar = this.mCurrentTopBar;
        if (iTopBar != null) {
            iTopBar.onAttach();
        }
    }

    @Override // V3.Y
    public boolean onBackEvent(int i10) {
        if (this.mCurrentMode == 188 && i10 == 3) {
            V3.c1.impl().ifPresent(new C1615j(1));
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
        if (reverseExpandTopBar(i10 != 3)) {
            return true;
        }
        if (((Boolean) V3.c1.impl().map(new C0561g(16)).orElse(Boolean.FALSE)).booleanValue()) {
            if (i10 != 4) {
                V3.c1.impl().ifPresent(new a2.i(20));
            } else {
                V3.c1.impl().ifPresent(new V1.x(26));
            }
        }
        return false;
    }

    @Override // V3.e1
    @JacocoIgnore(ignore = false, key = "isTopConfigTextureBeautyMode", type = 0)
    public void onBeautyModeClick(View view) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().onBeautyModeClick(view);
        }
    }

    @Override // V3.e1
    @JacocoIgnore(ignore = false, key = "isCloseFocusSupport", type = 2)
    public void onCloseFocusClick(View view) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().onCloseFocusClick(view);
        }
    }

    @Override // V3.e1
    public void onConfigItemsUpdate() {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().onConfigItemsUpdate();
        }
    }

    @Override // V3.e1
    public void onCvClick(View view) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().onCvClick(view);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar
    public void onDetach() {
        ITopBar iTopBar = this.mCurrentTopBar;
        if (iTopBar != null) {
            iTopBar.onDetach();
        }
    }

    @Override // V3.e1
    public void onEisClick(View view) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().onEisClick(view);
        }
    }

    @Override // V3.e1
    public void onEisProClick(View view) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().onEisProClick(view);
        }
    }

    @Override // V3.e1
    public void onFlashClick(View view) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().onFlashClick(view);
        }
    }

    @Override // V3.e1
    public void onHdrClick(View view) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().onHdrClick(view);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, k3.j
    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public void onLayoutChange(k3.g gVar, k3.g gVar2) {
        this.mCurrentTopBar.onLayoutChange(gVar, gVar2);
    }

    @Override // V3.e1
    public void onMacroClick(View view) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().onMacroClick(view);
        }
    }

    @Override // V3.e1
    public void onMeterClick(View view) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().onMeterClick(view);
        }
    }

    @Override // V3.e1
    public void onMiLiveVideoQualityClick(View view) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().onMiLiveVideoQualityClick(view);
        }
    }

    @Override // V3.e1
    public void onRatioClick(View view) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().onRatioClick(view);
        }
    }

    @Override // V3.e1
    public void onRawClick(View view) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().onRawClick(view);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a
    public void onShot(X.h hVar) {
        this.mCurrentTopBar.onShot(hVar);
    }

    @Override // V3.e1
    public void onSlowMotionVideoFpsClick(View view) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().onSlowMotionVideoFpsClick(view);
        }
    }

    @Override // V3.e1
    public void onSlowMotionVideoQualityClick(View view) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().onSlowMotionVideoQualityClick(view);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar
    public void onStop() {
        this.mCurrentTopBar.onStop();
    }

    @Override // V3.e1
    public void onTimerClick(View view) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().onTimerClick(view);
        }
    }

    @Override // V3.e1
    public void onUltraPixelClick(View view) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().onUltraPixelClick(view);
        }
    }

    @Override // V3.e1
    public void onVideoFpsClick(View view) {
        getTopBarOpt().ifPresent(new C1627p(view, 0));
    }

    @Override // V3.e1
    public void onVideoQualityClick(View view) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().onVideoQualityClick(view);
        }
    }

    @Override // V3.e1
    @JacocoIgnore(ignore = false, key = "isSupportedCclock", type = 2)
    public void onclickCclock(View view) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().onclickCclock(view);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a
    public void provideAnimateElement(int i10, List<Completable> list, int i11) {
        FragmentTopAlert topAlert;
        this.mCurrentMode = i10;
        this.mCurrentAiSceneLevel = 0;
        this.mCurrentTopBar.provideAnimateElement(i10, list, i11);
        if (this.mCurrentMode != 182 || (topAlert = this.mCurrentTopBar.getTopAlert()) == null) {
            return;
        }
        topAlert.clearZoomAlertStatus();
        topAlert.clearLyingDirectHintText();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a
    public void provideRotateItem(List<View> list, int i10) {
        this.mCurrentTopBar.provideRotateItem(list, i10);
    }

    @Override // V3.e1
    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    public void recheckFlashFrontAdjust(String str) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().recheckFlashFrontAdjust(str);
        }
    }

    @Override // V3.e1
    public void refreshExtraMenu() {
        getTopBarOpt().ifPresent(new com.android.camera.features.mode.capture.p(18));
    }

    public final void registerBackStack(V3.Y y10) {
        InterfaceC1072h.impl().ifPresent(new C0693i0(y10, 14));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, S3.a
    public void registerProtocol() {
        registerBackStack(this);
        g.a.f8386a.a(V3.e1.class, this);
    }

    @Override // V3.e1
    public void removeExtraMenu(int i10) {
        onBackEvent(i10);
    }

    @Override // V3.e1
    public boolean reverseExpandTopBar(boolean z4) {
        if (getTopBarOpt().isPresent()) {
            return getTopBarOpt().get().reverseExpandTopBar(z4);
        }
        return false;
    }

    @Override // V3.e1
    public void setAiSceneImageLevel(int i10) {
        this.mCurrentAiSceneLevel = i10;
        updateConfigItem(201);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, com.android.camera.fragment.InterfaceC1480a
    public void setClickEnable(boolean z4) {
        this.mCurrentTopBar.setClickEnable(z4);
    }

    @Override // V3.e1
    @JacocoIgnore(ignore = false, key = "isSupportLongExposureDelay", type = 0)
    public void setConfigMenuResetWhenRestartmode() {
        getTopBarOpt().ifPresent(new Uc.b(27));
    }

    @Override // V3.e1
    public void setIsShowTopLyingDirectHint(boolean z4) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().setIsShowTopLyingDirectHint(z4);
        }
    }

    @Override // V3.e1
    public void setMenuIndicatorState(int i10) {
        ITopBar iTopBar = this.mCurrentTopBar;
        if (iTopBar != null) {
            ((V3.e1) iTopBar).setMenuIndicatorState(i10);
        }
    }

    @Override // V3.e1
    public void setMenuIndicatorVisibility(int i10) {
        ITopBar iTopBar = this.mCurrentTopBar;
        if (iTopBar != null) {
            ((V3.e1) iTopBar).setMenuIndicatorVisibility(i10);
        }
    }

    @Override // V3.e1
    public void setTipsExtra(String str, Bundle bundle) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().setTipsExtra(str, bundle);
        }
    }

    @Override // V3.e1
    public void setTipsState(String str, boolean z4) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().setTipsState(str, z4);
        }
    }

    public /* bridge */ /* synthetic */ void showExtraMenu() {
    }

    public void showOrHideFirstUseBubble() {
    }

    @Override // V3.e1
    public void showTips(V3.B b, boolean z4) {
        if (getTopBarOpt().isPresent()) {
            getTopBarOpt().get().showTips(b, z4);
        }
    }

    @Override // V3.e1
    public void showTopBar(boolean z4, @Nullable int... iArr) {
        getTopBarOpt().ifPresent(new A3.K0(z4, iArr, 3));
    }

    @Override // V3.e1
    @JacocoIgnore(ignore = false, key = "isSupportLiveShot", type = 0)
    public void startLiveShotAnimation() {
        getTopBarOpt().ifPresent(new com.android.camera.features.mode.capture.f(17));
    }

    public final void unRegisterBackStack(V3.Y y10) {
        InterfaceC1072h.impl().ifPresent(new C0690h1(y10, 18));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar, S3.a
    public void unRegisterProtocol() {
        unRegisterBackStack(this);
        g.a.f8386a.b(V3.e1.class, this);
    }

    @Override // V3.e1
    public void updateConfigItem(int... iArr) {
        getTopBarOpt().ifPresent(new A.K0(iArr, 21));
    }

    @Override // V3.e1
    public void updateVideoFlash() {
        getTopBarOpt().ifPresent(new com.android.camera.features.mode.capture.j(20));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBar
    public void updateView(View view, @Nullable Bundle bundle) {
        this.mCurrentTopBar.updateView(view, bundle);
    }
}
