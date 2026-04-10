package com.android.camera2.compat.theme;

import android.app.Activity;
import android.content.Context;
import com.android.camera2.compat.theme.common.MiThemeOperationBeautySliderInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationCommonInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationCvLensInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationEquipStreetInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationFilterInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationFragmentIf;
import com.android.camera2.compat.theme.common.MiThemeOperationHistogramInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationManualInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationPreviewInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationSeekbarInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationTabIf;
import com.android.camera2.compat.theme.common.MiThemeOperationTipsInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationTopInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationVendorTagIf;
import com.android.camera2.compat.theme.common.MiThemeOperationWaterMarkInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationZoomInterface;
import com.android.camera2.compat.theme.common.MiThemeShutterSoundIf;
import com.android.camera2.compat.theme.common.MithemeOperationFocusInterface;

/* JADX INFO: loaded from: classes2.dex */
public interface MiThemeInterface {
    void create(Context context);

    void destroy();

    MiThemeOperationFragmentIf getFragmentOverlay();

    MiThemeOperationBeautySliderInterface getOperationBeautySlider();

    MiThemeOperationBottomInterface getOperationBottom();

    MiThemeOperationCommonInterface getOperationCommon();

    MiThemeOperationCvLensInterface getOperationCvLens();

    MiThemeOperationEquipStreetInterface getOperationEquipStreet();

    MiThemeOperationFilterInterface getOperationFilter();

    MithemeOperationFocusInterface getOperationFocus();

    MiThemeOperationHistogramInterface getOperationHistogram();

    MiThemeOperationManualInterface getOperationManual();

    MiThemeOperationNewTopMenuInterface getOperationNewTopMenu();

    MiThemeOperationPanelInterface getOperationPanel();

    MiThemeOperationPopUpNewStyleInterface getOperationPopUpNewStyle();

    MiThemeOperationPreviewInterface getOperationPreview();

    MiThemeOperationSeekbarInterface getOperationSeekbar();

    MiThemeOperationTabIf getOperationTab();

    MiThemeOperationTipsInterface getOperationTips();

    MiThemeOperationTopInterface getOperationTop();

    MiThemeOperationTopAlertInterface getOperationTopAlert();

    MiThemeOperationTopMenuInterface getOperationTopMenu();

    MiThemeOperationVendorTagIf getOperationVendorTag();

    MiThemeOperationWaterMarkInterface getOperationWaterMark();

    MiThemeOperationZoomInterface getOperationZoom();

    MiThemeShutterSoundIf getShutterSoundIf();

    void setTheme(Activity activity);
}
