package com.android.camera2.compat.theme.common;

import android.app.Activity;
import android.content.Context;
import com.android.camera2.compat.theme.MiThemeInterface;

/* JADX INFO: loaded from: classes2.dex */
public class MiThemeCompatBaseImpl implements MiThemeInterface {
    private static final String RESOURCE_SUFFIX = "_shadow";
    private Context mContext;
    private MiThemeOperationFragment mMiThemeOperationFragment = new MiThemeOperationFragment();
    private MiThemeOperationBottom miThemeOperationBottom = new MiThemeOperationBottom();
    private MiThemeOperationTab mMiThemeOperationModeSelect = new MiThemeOperationTab();
    private MiThemeOperationTop miThemeOperationTop = new MiThemeOperationTop();
    private MiThemeOperationTopAlert miThemeOperationTopAlert = new MiThemeOperationTopAlert();
    private MiThemeOperationManual miThemeOperationManual = new MiThemeOperationManual();
    private MiThemeOperationTips miThemeOperationTips = new MiThemeOperationTips();
    private MiThemeOperationZoom miThemeOperationZoom = new MiThemeOperationZoom();
    private MiThemeOperationSeekbar miThemeOperationSeekbar = new MiThemeOperationSeekbar();
    private MiThemeOperationPanel miThemeOperationPanel = new MiThemeOperationPanel();
    private MithemeOperationFocus miThemeOperationFocus = new MithemeOperationFocus();
    private MiThemeOperationTopMenu miThemeOperationTopMenu = new MiThemeOperationTopMenu();
    private MiThemeOperationFilter miThemeOperationFilter = new MiThemeOperationFilter();
    private MiThemeShutterSoundBase miThemeShutterSoundBase = new MiThemeShutterSoundBase();
    private MiThemeOperationVendorTag miThemeOperationVendorTag = new MiThemeOperationVendorTag();
    private MiThemeOperationNewTopMenu miThemeOperationNewTopMenu = new MiThemeOperationNewTopMenu();
    private MiThemeOperationCvLens miThemeOperationCvLens = new MiThemeOperationCvLens();
    private MiThemeOperationWaterMark miThemeOperationWaterMark = new MiThemeOperationWaterMark();
    private MiThemeOperationBeautySlider miThemeOperationBeautySlider = new MiThemeOperationBeautySlider();
    private MiThemeOperationEquipStreetInterface miThemeOperationEquipStreet = new MiThemeOperationEquipStreet();
    private MiThemeOperationPopUpNewStyle miThemeOperationPopUpNewStyle = new MiThemeOperationPopUpNewStyle();
    private MiThemeOperationHistogramInterface miThemeOperationHistogram = new MiThemeOperationHistogram();
    private MiThemeOperationPreviewInterface miThemeOperationPreview = new MiThemeOperationPreview();
    private MiThemeOperationCommon miThemeOperationCommon = new MiThemeOperationCommon();

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public void create(Context context) {
        this.mContext = context;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public void destroy() {
        this.mContext = null;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationFragmentIf getFragmentOverlay() {
        return this.mMiThemeOperationFragment;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationBeautySliderInterface getOperationBeautySlider() {
        return this.miThemeOperationBeautySlider;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationBottomInterface getOperationBottom() {
        return this.miThemeOperationBottom;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationCommonInterface getOperationCommon() {
        return this.miThemeOperationCommon;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationCvLensInterface getOperationCvLens() {
        return this.miThemeOperationCvLens;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationEquipStreetInterface getOperationEquipStreet() {
        return this.miThemeOperationEquipStreet;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationFilterInterface getOperationFilter() {
        return this.miThemeOperationFilter;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MithemeOperationFocusInterface getOperationFocus() {
        return this.miThemeOperationFocus;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationHistogramInterface getOperationHistogram() {
        return this.miThemeOperationHistogram;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationManualInterface getOperationManual() {
        return this.miThemeOperationManual;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationNewTopMenuInterface getOperationNewTopMenu() {
        return this.miThemeOperationNewTopMenu;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationPanelInterface getOperationPanel() {
        return this.miThemeOperationPanel;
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
        return this.miThemeOperationSeekbar;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationTabIf getOperationTab() {
        return this.mMiThemeOperationModeSelect;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationTipsInterface getOperationTips() {
        return this.miThemeOperationTips;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationTopInterface getOperationTop() {
        return this.miThemeOperationTop;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationTopAlertInterface getOperationTopAlert() {
        return this.miThemeOperationTopAlert;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationTopMenuInterface getOperationTopMenu() {
        return this.miThemeOperationTopMenu;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationVendorTagIf getOperationVendorTag() {
        return this.miThemeOperationVendorTag;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationWaterMarkInterface getOperationWaterMark() {
        return this.miThemeOperationWaterMark;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationZoomInterface getOperationZoom() {
        return this.miThemeOperationZoom;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeShutterSoundIf getShutterSoundIf() {
        return this.miThemeShutterSoundBase;
    }

    @Override // com.android.camera2.compat.theme.MiThemeInterface
    public void setTheme(Activity activity) {
    }
}
