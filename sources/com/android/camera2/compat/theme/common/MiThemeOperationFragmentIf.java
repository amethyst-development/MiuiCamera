package com.android.camera2.compat.theme.common;

import com.android.camera.fragment.FragmentBeauty;
import com.android.camera.fragment.FragmentMainContent;
import com.android.camera.fragment.FragmentMasterFilter;
import com.android.camera.fragment.bottom.FragmentBottomPopupTips;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.fragment.clone.FragmentCloneGallery;
import com.android.camera.fragment.clone.FragmentTimeFreezeProcess;
import com.android.camera.fragment.dialog.IDCardModeNewbieDialogFragment;
import com.android.camera.fragment.dialog.TopMenuNewbieDialogFragment;
import com.android.camera.fragment.dual.FragmentZoomPanel;
import com.android.camera.fragment.dual.FragmentZoomToggle;
import com.android.camera.fragment.fastmotion.FragmentFastMotionExtra;
import com.android.camera.fragment.manually.FragmentManualPictureStyle;
import com.android.camera.fragment.manually.FragmentManually;
import com.android.camera.fragment.manually.FragmentManuallyExtra;
import com.android.camera.fragment.mode.more.FragmentMoreModePopup;
import com.android.camera.fragment.mode.more.FragmentMoreModeTab;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import com.android.camera.fragment.modeselector.FragmentZoomView;
import com.android.camera.fragment.settings.CameraPreferenceFragment;
import com.android.camera.fragment.top.FragmentTopConfig;
import com.android.camera.fragment.top.FragmentTopMenuMM;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompter;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompterAdjust;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompterEdit;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.FragmentExtraTopConfig;
import com.xiaomi.microfilm.vlog.vv.FragmentVVFeature;
import com.xiaomi.milive.ui.FragmentKaleidoscope;
import com.xiaomi.milive.ui.FragmentLiveSpeed;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public interface MiThemeOperationFragmentIf {
    default String getBeautyFragment() {
        return FragmentBeauty.class.getName();
    }

    default String getBottomActionFragment() {
        return FragmentBottomAction.class.getName();
    }

    default String getCameraPreferenceFragment() {
        return CameraPreferenceFragment.class.getName();
    }

    default String getCineManuallyExtraFragment() {
        return FragmentManuallyExtra.class.getName();
    }

    default String getCineManuallyFragment() {
        return FragmentManually.class.getName();
    }

    default String getCinemasterProcessFragment() {
        return null;
    }

    default String getCloneGalleryItemFragment() {
        return FragmentCloneGallery.class.getName();
    }

    default String getExtraTopConfigFragment() {
        return FragmentExtraTopConfig.class.getName();
    }

    default FragmentFastMotionExtra getFastMotionExtraFragment() {
        return new FragmentFastMotionExtra();
    }

    default String getFastMotionProExtraFragment() {
        return FragmentFastMotionExtra.class.getName();
    }

    default String getIDCardModeNewbieDialogFragment() {
        return IDCardModeNewbieDialogFragment.class.getName();
    }

    default String getKaleidoscopeFragment() {
        return FragmentKaleidoscope.class.getName();
    }

    default String getLiveSpeedFragment() {
        return FragmentLiveSpeed.class.getName();
    }

    default String getMainContentFragment() {
        return FragmentMainContent.class.getName();
    }

    default String getManualPictureStyleFragment() {
        return FragmentManualPictureStyle.class.getName();
    }

    default String getManuallyExtraFragment() {
        return FragmentManuallyExtra.class.getName();
    }

    default String getManuallyFragment() {
        return FragmentManually.class.getName();
    }

    default String getMasterFilterFragment() {
        return FragmentMasterFilter.class.getName();
    }

    default String getModeSelectFragment() {
        return FragmentModeSelector.class.getName();
    }

    default String getMoreModeEditFragment() {
        return FragmentMoreModeTab.class.getName();
    }

    default String getMoreModeNormalFragment() {
        return FragmentMoreModeTab.class.getName();
    }

    default String getMoreModePopupFragment() {
        return FragmentMoreModePopup.class.getName();
    }

    default String getPanelEntranceFragment() {
        return FragmentBottomPopupTips.class.getName();
    }

    default int[] getProModeFragment() {
        return new int[]{247};
    }

    default String getSoftlightFragment() {
        return null;
    }

    default String getTimeFreezeFragment() {
        return FragmentTimeFreezeProcess.class.getName();
    }

    default String getTopConfigFragment() {
        return FragmentTopConfig.class.getName();
    }

    default String getTopMenuFragment() {
        return FragmentTopMenuMM.class.getName();
    }

    default String getTopMenuNewBieDialogFragment() {
        return TopMenuNewbieDialogFragment.class.getName();
    }

    default String getVVFeatureFragment() {
        return FragmentVVFeature.class.getName();
    }

    default String getVideoPrompterAdjustFragment() {
        return FragmentVideoPrompterAdjust.class.getName();
    }

    default String getVideoPrompterEditFragment() {
        return FragmentVideoPrompterEdit.class.getName();
    }

    default String getVideoPrompterFragment() {
        return FragmentVideoPrompter.class.getName();
    }

    default String getZoomPanelFragment() {
        return FragmentZoomPanel.class.getName();
    }

    default String getZoomToggleFragment() {
        return FragmentZoomToggle.class.getName();
    }

    default String getZoomViewFragment() {
        return FragmentZoomView.class.getName();
    }

    default boolean isNeedTrackFocusHintShow() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.r2();
    }
}
