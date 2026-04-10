package com.android.camera2.compat.theme.custom.cv;

import android.app.Activity;
import android.content.Context;
import com.android.camera2.compat.theme.MiThemeInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationBeautySliderInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationCommonInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationCvLensInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationEquipStreet;
import com.android.camera2.compat.theme.common.MiThemeOperationEquipStreetInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationFilterInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationFragmentIf;
import com.android.camera2.compat.theme.common.MiThemeOperationHistogram;
import com.android.camera2.compat.theme.common.MiThemeOperationHistogramInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationManualInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenu;
import com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyle;
import com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface;
import com.android.camera2.compat.theme.common.MiThemeOperationPreview;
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
public class MiThemeCompatCV implements MiThemeInterface {
    private MiThemeOperationBottomCV miThemeOperationBottomCV = new MiThemeOperationBottomCV();
    private MithemeOperationFocusCV miThemeOperationFocusCV = new MithemeOperationFocusCV();
    private MiThemeOperationNewTopMenu miThemeOperationNewTopMenu = new MiThemeOperationNewTopMenu();
    private MiThemeOperationEquipStreet miThemeOperationEquipStreet = new MiThemeOperationEquipStreet();
    private MiThemeOperationPreviewInterface miThemeOperationPreview = new MiThemeOperationPreview();
    private MiThemeOperationPopUpNewStyle miThemeOperationPopUpNewStyle = new MiThemeOperationPopUpNewStyle();
    private MiThemeOperationHistogramInterface miThemeOperationHistogram = new MiThemeOperationHistogram();

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public void create(Context context) {
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public void destroy() {
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationFragmentIf getFragmentOverlay() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationBeautySliderInterface getOperationBeautySlider() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationBottomInterface getOperationBottom() {
        return this.miThemeOperationBottomCV;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationCommonInterface getOperationCommon() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationCvLensInterface getOperationCvLens() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationEquipStreetInterface getOperationEquipStreet() {
        return this.miThemeOperationEquipStreet;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationFilterInterface getOperationFilter() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MithemeOperationFocusInterface getOperationFocus() {
        return this.miThemeOperationFocusCV;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationHistogramInterface getOperationHistogram() {
        return this.miThemeOperationHistogram;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationManualInterface getOperationManual() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationNewTopMenuInterface getOperationNewTopMenu() {
        return this.miThemeOperationNewTopMenu;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationPanelInterface getOperationPanel() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationPopUpNewStyleInterface getOperationPopUpNewStyle() {
        return this.miThemeOperationPopUpNewStyle;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationPreviewInterface getOperationPreview() {
        return this.miThemeOperationPreview;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationSeekbarInterface getOperationSeekbar() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationTabIf getOperationTab() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationTipsInterface getOperationTips() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationTopInterface getOperationTop() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationTopAlertInterface getOperationTopAlert() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationTopMenuInterface getOperationTopMenu() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationVendorTagIf getOperationVendorTag() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationWaterMarkInterface getOperationWaterMark() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationZoomInterface getOperationZoom() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeShutterSoundIf getShutterSoundIf() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public void setTheme(Activity activity) {
    }
}
