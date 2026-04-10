package V3;

import S3.g;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public interface e1 extends S3.a, InterfaceC1062c {
    @Deprecated
    static e1 a() {
        return (e1) g.a.f8386a.c(e1.class);
    }

    static Optional<e1> impl() {
        return g.a.f8386a.d(e1.class);
    }

    void animTopBlackCover();

    boolean canProvide();

    void clearAllTipsState();

    void collapseMenuIndicator();

    void disableTopBarItem(boolean z4, int... iArr);

    void enableTopBarItem(boolean z4, int... iArr);

    void expandExtraView(com.android.camera.data.data.c cVar, View view, int i10, int i11);

    void expandMenuIndicator();

    void forceShowConfigMenu();

    void forceShowMenuIndicator();

    int getCurrentAiResId();

    int getCurrentAiSceneLevel();

    int getDeviceDegree();

    boolean getTipsState(String str);

    void hideExtraMenu();

    void hideTopBar(boolean z4, @Nullable int... iArr);

    boolean isExtraMenuShowing();

    boolean isMenuIndicatorExpanding();

    default boolean isShowTopLyingDirectHint() {
        return false;
    }

    void onBeautyModeClick(View view);

    void onCloseFocusClick(View view);

    void onConfigItemsUpdate();

    void onCvClick(View view);

    void onEisClick(View view);

    void onEisProClick(View view);

    void onFlashClick(View view);

    void onHdrClick(View view);

    void onMacroClick(View view);

    void onMeterClick(View view);

    void onMiLiveVideoQualityClick(View view);

    void onRatioClick(View view);

    void onRawClick(View view);

    void onSlowMotionVideoFpsClick(View view);

    void onSlowMotionVideoQualityClick(View view);

    void onTimerClick(View view);

    void onUltraPixelClick(View view);

    void onVideoFpsClick(View view);

    void onVideoQualityClick(View view);

    void onclickCclock(View view);

    void recheckFlashFrontAdjust(String str);

    void refreshExtraMenu();

    void removeExtraMenu(int i10);

    boolean reverseExpandTopBar(boolean z4);

    void setAiSceneImageLevel(int i10);

    void setConfigMenuResetWhenRestartmode();

    default void setIsShowTopLyingDirectHint(boolean z4) {
    }

    void setMenuIndicatorState(int i10);

    void setMenuIndicatorVisibility(int i10);

    default void setTipsExtra(String str, Bundle bundle) {
    }

    void setTipsState(String str, boolean z4);

    void showTips(B b, boolean z4);

    void showTopBar(boolean z4, @Nullable int... iArr);

    void startLiveShotAnimation();

    void updateConfigItem(int... iArr);

    void updateVideoFlash();
}
