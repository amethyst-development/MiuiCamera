package com.android.camera2.compat.theme.custom.mm.manually;

import A.W;
import androidx.exifinterface.media.ExifInterface;
import b0.A0;
import b0.B0;
import b0.C1293d0;
import b0.C1311m0;
import b0.C1317p0;
import b0.C1320r0;
import b0.C1329w;
import b0.C1336z0;
import b0.E0;
import b0.F0;
import b0.K;
import b0.P0;
import b0.R0;
import b0.T0;
import b0.U0;
import b0.V;
import com.android.camera.R;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem.SpaceDataItem;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import f0.q0;
import java.util.ArrayList;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class ManualWorkspaceItem extends BaseWorkspaceItem {
    private static final String TAG = "ManualWorkspaceItem";

    private void generateDetail() {
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1329w.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(K.class));
        C1311m0 c1311m0 = (C1311m0) Z.a.a().v(C1311m0.class);
        if (c1311m0.f21857d0) {
            this.mComponentDataList.add(c1311m0);
        }
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(A0.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(F0.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(B0.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1336z0.class));
        this.mComponentDataList.add(com.android.camera.data.data.h.l(167));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(U0.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(E0.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(R0.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1317p0.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1320r0.class));
        if (Z.a.i().f21935E) {
            this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(T0.class));
        }
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(P0.class));
    }

    private void generateLCDetail() {
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(U0.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(A0.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(F0.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(B0.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(E0.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1329w.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(K.class));
        this.mComponentDataList.add(com.android.camera.data.data.h.l(167));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(R0.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1317p0.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1320r0.class));
        if (Z.a.i().f21935E) {
            this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(T0.class));
        }
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(P0.class));
    }

    private void getComponentConfigAperture(int i10, List<BaseWorkspaceItem.SpaceDataItem> list, String str) {
        if (str.equals(((C1311m0) Z.a.a().v(C1311m0.class)).getKey(i10))) {
            BaseWorkspaceItem.SpaceDataItem spaceDataItem = new BaseWorkspaceItem.SpaceDataItem(str, 0, 0, "");
            spaceDataItem.mKeyIcon = R.drawable.ic_workspace_aperture;
            String str2 = this.mDataItems.get(str);
            spaceDataItem.mValueName = str2;
            if (str2.equals(X.a.b)) {
                spaceDataItem.mValueName = "AUTO";
            } else {
                spaceDataItem.mValueName = "F" + spaceDataItem.mValueName;
            }
            spaceDataItem.mContentDescription = getDescription(O9.f.parameter_aperture_title, spaceDataItem.mValueName);
            list.add(spaceDataItem);
        }
    }

    private void getComponentConfigMeter(int i10, List<BaseWorkspaceItem.SpaceDataItem> list, String str) {
        K k10 = (K) Z.a.a().v(K.class);
        if (str.equals(k10.getKey(i10))) {
            BaseWorkspaceItem.SpaceDataItem spaceDataItem = new BaseWorkspaceItem.SpaceDataItem(str, 0, 0, "");
            spaceDataItem.mValueIcon = K.l(this.mDataItems.get(str));
            spaceDataItem.mValueName = Global.getApplication().getString(k10.getValueDisplayString(i10, this.mDataItems.get(str)));
            spaceDataItem.mContentDescription = getDescription(k10.getContentDescriptionString(), spaceDataItem.mValueName);
            list.add(spaceDataItem);
        }
    }

    private void getComponentManuallyET(int i10, List<BaseWorkspaceItem.SpaceDataItem> list, String str) {
        BaseWorkspaceItem.SpaceDataItem spaceDataItem;
        A0 a02 = (A0) Z.a.a().v(A0.class);
        if (str.equals(a02.getKey(i10))) {
            if (MiThemeCompat.getImpl().getOperationManual().supportLCDetail()) {
                spaceDataItem = new BaseWorkspaceItem.SpaceDataItem(str, Global.getApplication().getResources().getString(O9.f.pref_manual_exposure_title_abbr), Global.getApplication().getResources().getString(a02.getValueDisplayString(i10)), a02.e);
            } else {
                BaseWorkspaceItem.SpaceDataItem spaceDataItem2 = new BaseWorkspaceItem.SpaceDataItem(str, 0, 0, "");
                String str2 = this.mDataItems.get(str);
                spaceDataItem2.mValueName = str2;
                if (str2.equals(SessionDescription.SUPPORTED_SDP_VERSION)) {
                    spaceDataItem2.mValueName = "AUTO";
                } else {
                    spaceDataItem2.mValueName = Global.getApplication().getString(a02.getValueDisplayString(i10, spaceDataItem2.mValueName));
                }
                spaceDataItem2.mKeyIcon = R.drawable.ic_workspace_et;
                spaceDataItem = spaceDataItem2;
            }
            spaceDataItem.mContentDescription = getDescription(O9.f.parameter_et_title, spaceDataItem.mValueName);
            list.add(spaceDataItem);
        }
    }

    private void getComponentManuallyISO(int i10, List<BaseWorkspaceItem.SpaceDataItem> list, String str) {
        BaseWorkspaceItem.SpaceDataItem spaceDataItem;
        F0 f02 = (F0) Z.a.a().v(F0.class);
        if (str.equals(f02.getKey(i10))) {
            if (MiThemeCompat.getImpl().getOperationManual().supportLCDetail()) {
                spaceDataItem = new BaseWorkspaceItem.SpaceDataItem(str, Global.getApplication().getResources().getString(O9.f.pref_camera_iso_title_abbr), Global.getApplication().getResources().getString(f02.getValueDisplayString(i10)), f02.e);
            } else {
                spaceDataItem = new BaseWorkspaceItem.SpaceDataItem(str, 0, 0, "");
                String str2 = this.mDataItems.get(str);
                spaceDataItem.mValueName = str2;
                if (str2.equals(SessionDescription.SUPPORTED_SDP_VERSION)) {
                    spaceDataItem.mValueName = "AUTO";
                }
                spaceDataItem.mKeyIcon = R.drawable.ic_workspace_iso;
            }
            spaceDataItem.mContentDescription = getDescription(O9.f.parameter_iso_title, spaceDataItem.mValueName);
            list.add(spaceDataItem);
        }
    }

    private void getComponentManuallyWB(int i10, List<BaseWorkspaceItem.SpaceDataItem> list, String str) {
        BaseWorkspaceItem.SpaceDataItem spaceDataItem;
        U0 u02 = (U0) Z.a.a().v(U0.class);
        if (str.equals(u02.getKey(i10))) {
            if (MiThemeCompat.getImpl().getOperationManual().supportLCDetail()) {
                spaceDataItem = new BaseWorkspaceItem.SpaceDataItem(str, Global.getApplication().getResources().getString(O9.f.pref_camera_whitebalance_title_abbr), u02.getValueDisplayStringNotFromResource(i10), u02.f11234a);
            } else {
                spaceDataItem = new BaseWorkspaceItem.SpaceDataItem(str, 0, 0, "");
                String valueFromParametersMatchStart = getValueFromParametersMatchStart(str);
                if (valueFromParametersMatchStart.equals(String.valueOf(1))) {
                    spaceDataItem.mValueName = "AUTO";
                } else {
                    spaceDataItem.mValueName = valueFromParametersMatchStart.concat("K");
                }
                spaceDataItem.mKeyIcon = R.drawable.ic_workspace_wb;
            }
            spaceDataItem.mContentDescription = getDescription(O9.f.parameter_wb_title, spaceDataItem.mValueName);
            list.add(spaceDataItem);
        }
    }

    private void getComponentRunningZoom(int i10, List<BaseWorkspaceItem.SpaceDataItem> list, String str) {
        if (str.equals(((q0) Z.a.i().v(q0.class)).getKey(i10))) {
            BaseWorkspaceItem.SpaceDataItem spaceDataItem = new BaseWorkspaceItem.SpaceDataItem(str, 0, 0, "");
            String str2 = this.mDataItems.get(str);
            float f10 = Wb.g.f9889a;
            spaceDataItem.mValueName = Ag.a.z(Ch.j.h(1.0f, str2)) + "x";
            if (MiThemeCompat.getImpl().getOperationManual().supportLCDetail()) {
                spaceDataItem.mValueIcon = MiThemeCompat.getImpl().getOperationManual().getWorkSpaceDetailZoom();
            }
            spaceDataItem.mContentDescription = getDescription(((q0) Z.a.i().v(q0.class)).getContentDescriptionString(), spaceDataItem.mValueName);
            list.add(spaceDataItem);
        }
    }

    private void getDetailDataListByLeica(int i10, List<BaseWorkspaceItem.SpaceDataItem> list) {
        for (int i11 = 0; i11 < this.mComponentDataList.size(); i11++) {
            String key = this.mComponentDataList.get(i11).getKey(i10);
            getComponentConfigCvType(i10, list, key);
            getComponentConfigMeter(i10, list, key);
            getComponentConfigAperture(i10, list, key);
            getComponentManuallyET(i10, list, key);
            getComponentManuallyISO(i10, list, key);
            getComponentManuallyEV(i10, list, key);
            getManuallyDualLens(i10, list, key);
            getComponentRunningZoom(i10, list, key);
            getComponentManuallyWB(i10, list, key);
            getManuallyFocus(i10, list, key);
            getComponentManuallyTone(i10, list, key);
            getComponentManuallyColorTemperature(i10, list, key);
            getComponentManuallyColorTone(i10, list, key);
            getComponentManuallyVibrance(i10, list, key);
            getComponentManuallyTexture(i10, list, key);
        }
    }

    private void getDetailDataListByNoLeica(int i10, List<BaseWorkspaceItem.SpaceDataItem> list) {
        for (int i11 = 0; i11 < this.mComponentDataList.size(); i11++) {
            String key = this.mComponentDataList.get(i11).getKey(i10);
            getComponentConfigMeter(i10, list, key);
            getManuallyFocus(i10, list, key);
            getComponentManuallyET(i10, list, key);
            getComponentManuallyISO(i10, list, key);
            getComponentManuallyWB(i10, list, key);
            getManuallyDualLens(i10, list, key);
            getComponentRunningZoom(i10, list, key);
            getComponentManuallyEV(i10, list, key);
            getComponentManuallyTone(i10, list, key);
            getComponentManuallyColorTemperature(i10, list, key);
            getComponentManuallyColorTone(i10, list, key);
            getComponentManuallyVibrance(i10, list, key);
            getComponentManuallyTexture(i10, list, key);
        }
    }

    private void getManuallyDualLens(int i10, List<BaseWorkspaceItem.SpaceDataItem> list, String str) {
        if (str.equals(((C1336z0) Z.a.a().v(C1336z0.class)).getKey(i10))) {
            BaseWorkspaceItem.SpaceDataItem spaceDataItem = new BaseWorkspaceItem.SpaceDataItem(str, 0, 0, "");
            if ("ultra".equals(this.mDataItems.get(str))) {
                spaceDataItem.mValueName = Global.getApplication().getString(R.string.gd8);
            } else if ("wide".equals(this.mDataItems.get(str))) {
                spaceDataItem.mValueName = Global.getApplication().getString(R.string.g6p);
            } else if ("tele".equals(this.mDataItems.get(str))) {
                spaceDataItem.mValueName = Global.getApplication().getString(R.string.g6n);
            } else if ("Standalone".equals(this.mDataItems.get(str))) {
                spaceDataItem.mValueName = Global.getApplication().getString(R.string.g6o);
            }
            spaceDataItem.mContentDescription = getDescription(O9.f.parameter_lens_title, spaceDataItem.mValueName);
            spaceDataItem.mKeyIcon = R.drawable.ic_workspace_lens;
            list.add(spaceDataItem);
        }
    }

    private void getManuallyFocus(int i10, List<BaseWorkspaceItem.SpaceDataItem> list, String str) {
        BaseWorkspaceItem.SpaceDataItem spaceDataItem;
        E0 e02 = (E0) Z.a.a().v(E0.class);
        if (str.equals(e02.getKey(i10))) {
            if (MiThemeCompat.getImpl().getOperationManual().supportLCDetail()) {
                spaceDataItem = ((BaseWorkspaceItem) this).new SpaceDataItem(str, Global.getApplication().getResources().getString(O9.f.pref_qc_focus_position_title_abbr), Global.getApplication().getResources().getString(e02.getValueDisplayString(i10)), false);
            } else {
                BaseWorkspaceItem.SpaceDataItem spaceDataItem2 = new BaseWorkspaceItem.SpaceDataItem(str, 0, 0, "");
                spaceDataItem2.mKeyIcon = R.drawable.ic_workspace_focus;
                spaceDataItem2.mValueName = Global.getApplication().getString(e02.getValueDisplayString(i10, this.mDataItems.get(str)));
                spaceDataItem = spaceDataItem2;
            }
            spaceDataItem.mContentDescription = getDescription(O9.f.parameter_focus_title, spaceDataItem.mValueName);
            list.add(spaceDataItem);
        }
    }

    private void getPanelComponentConfigMeter(int i10, List<BaseWorkspaceItem.SpaceDataItem> list, String str) {
        K k10 = (K) Z.a.a().v(K.class);
        if (str.equals(k10.getKey(i10))) {
            BaseWorkspaceItem.SpaceDataItem spaceDataItem = new BaseWorkspaceItem.SpaceDataItem(str, 0, 0, "");
            spaceDataItem.mValueIcon = K.l(this.mDataItems.get(str));
            spaceDataItem.mContentDescription = getDescription(k10.getContentDescriptionString(), spaceDataItem.mValueName);
            list.add(spaceDataItem);
            list.add(new BaseWorkspaceItem.SpaceDataItem(str, 0, -1, ""));
        }
    }

    private void getPanelComponentManuallyET(int i10, List<BaseWorkspaceItem.SpaceDataItem> list, String str, boolean z4) {
        A0 a02 = (A0) Z.a.a().v(A0.class);
        if (str.equals(a02.getKey(i10))) {
            BaseWorkspaceItem.SpaceDataItem spaceDataItem = new BaseWorkspaceItem.SpaceDataItem(str, 0, 0, "");
            String str2 = this.mDataItems.get(str);
            spaceDataItem.mValueName = str2;
            if (str2.equals(SessionDescription.SUPPORTED_SDP_VERSION)) {
                spaceDataItem.mValueName = z4 ? ExifInterface.GPS_MEASUREMENT_IN_PROGRESS : "AUTO";
            } else {
                spaceDataItem.mValueName = Global.getApplication().getString(a02.getValueDisplayString(i10, spaceDataItem.mValueName));
            }
            String strH = W.h(new StringBuilder(), spaceDataItem.mValueName, "\nS");
            spaceDataItem.mValueName = strH;
            spaceDataItem.mKeyIcon = R.drawable.ic_workspace_et;
            spaceDataItem.mContentDescription = getDescription(O9.f.parameter_et_title, strH);
            list.add(spaceDataItem);
        }
    }

    private void getPanelComponentManuallyEV(int i10, List<BaseWorkspaceItem.SpaceDataItem> list, String str) {
        String str2;
        if (str.equals(((B0) Z.a.a().v(B0.class)).getKey(i10))) {
            BaseWorkspaceItem.SpaceDataItem spaceDataItem = new BaseWorkspaceItem.SpaceDataItem(str, 0, 0, "");
            if (Float.valueOf(this.mDataItems.get(str)).floatValue() > 0.0f) {
                str2 = "+" + this.mDataItems.get(str);
            } else {
                str2 = this.mDataItems.get(str);
            }
            spaceDataItem.mValueName = str2;
            String strH = W.h(new StringBuilder(), spaceDataItem.mValueName, "\nEV");
            spaceDataItem.mValueName = strH;
            spaceDataItem.mContentDescription = getDescription(O9.f.parameter_exposure_title, strH);
            list.add(spaceDataItem);
        }
    }

    private void getPanelComponentManuallyISO(int i10, List<BaseWorkspaceItem.SpaceDataItem> list, String str, boolean z4) {
        if (str.equals(((F0) Z.a.a().v(F0.class)).getKey(i10))) {
            BaseWorkspaceItem.SpaceDataItem spaceDataItem = new BaseWorkspaceItem.SpaceDataItem(str, 0, 0, "");
            String str2 = this.mDataItems.get(str);
            spaceDataItem.mValueName = str2;
            if (str2.equals(SessionDescription.SUPPORTED_SDP_VERSION)) {
                spaceDataItem.mValueName = z4 ? ExifInterface.GPS_MEASUREMENT_IN_PROGRESS : "AUTO";
            }
            String strH = W.h(new StringBuilder(), spaceDataItem.mValueName, "\nISO");
            spaceDataItem.mValueName = strH;
            spaceDataItem.mKeyIcon = R.drawable.ic_workspace_iso;
            spaceDataItem.mContentDescription = getDescription(O9.f.parameter_iso_title, strH);
            list.add(spaceDataItem);
        }
    }

    private void getpanelGridDataListByLeica(int i10, List<BaseWorkspaceItem.SpaceDataItem> list) {
        for (int i11 = 0; i11 < this.mComponentDataList.size(); i11++) {
            String key = this.mComponentDataList.get(i11).getKey(i10);
            if (key.equals(((C1311m0) Z.a.a().v(C1311m0.class)).getKey(i10))) {
                BaseWorkspaceItem.SpaceDataItem spaceDataItem = new BaseWorkspaceItem.SpaceDataItem(key, 0, 0, "");
                spaceDataItem.mKeyIcon = R.drawable.ic_workspace_aperture;
                String str = this.mDataItems.get(key);
                spaceDataItem.mValueName = str;
                if (str.equals(X.a.b)) {
                    spaceDataItem.mValueName = "AUTO\nA";
                } else {
                    spaceDataItem.mValueName = W.h(new StringBuilder("F"), spaceDataItem.mValueName, "\nA");
                }
                spaceDataItem.mContentDescription = getDescription(O9.f.parameter_aperture_title, spaceDataItem.mValueName);
                list.add(spaceDataItem);
            }
            getPanelComponentManuallyET(i10, list, key, MiThemeCompat.getImpl().getOperationManual().supportLCDetail());
            getPanelComponentManuallyISO(i10, list, key, MiThemeCompat.getImpl().getOperationManual().supportLCDetail());
            getPanelComponentManuallyEV(i10, list, key);
        }
    }

    private void getpanelGridDataListByNoLeica(int i10, List<BaseWorkspaceItem.SpaceDataItem> list) {
        for (int i11 = 0; i11 < this.mComponentDataList.size(); i11++) {
            String key = this.mComponentDataList.get(i11).getKey(i10);
            getPanelComponentManuallyET(i10, list, key, MiThemeCompat.getImpl().getOperationManual().supportLCDetail());
            getPanelComponentManuallyISO(i10, list, key, MiThemeCompat.getImpl().getOperationManual().supportLCDetail());
            getPanelComponentManuallyEV(i10, list, key);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public void declareComponentList(int i10) {
        if (this.mComponentDataList != null) {
            return;
        }
        this.mComponentDataList = new ArrayList(15);
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.v1()) {
            this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(K.class));
            this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(E0.class));
            this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(A0.class));
            this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(F0.class));
            this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(U0.class));
            this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1336z0.class));
            this.mComponentDataList.add(com.android.camera.data.data.h.l(167));
            this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(B0.class));
            if (Z.a.i().f21934D) {
                this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(R0.class));
                this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1317p0.class));
                this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1320r0.class));
                if (Z.a.i().f21935E) {
                    this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(T0.class));
                }
                this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(P0.class));
            }
        } else if (MiThemeCompat.getImpl().getOperationManual().supportLCDetail()) {
            generateLCDetail();
        } else {
            generateDetail();
        }
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(V.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1293d0.class));
    }

    public void getComponentManuallyColorTemperature(int i10, List<BaseWorkspaceItem.SpaceDataItem> list, String str) {
        ((C1317p0) Z.a.a().v(C1317p0.class)).getClass();
        if (str.equals("pref_qc_camera_style_color_temp_key")) {
            BaseWorkspaceItem.SpaceDataItem spaceDataItem = new BaseWorkspaceItem.SpaceDataItem(str, 0, 0, "");
            spaceDataItem.mKeyIcon = MiThemeCompat.getImpl().getOperationManual().getPictureStyleRes(R.drawable.ic_manual_picturestyle_color_temperature_mini);
            spaceDataItem.mValueName = this.mDataItems.get(str);
            spaceDataItem.mLightKeyIcon = R.drawable.ic_manual_picturestyle_color_temperature_light;
            ((C1317p0) Z.a.a().v(C1317p0.class)).getClass();
            int i11 = O9.f.tv_picturestyle_custom_color_temperature;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i11 == 0 ? "" : Global.getApplication().getString(i11));
            sb2.append(spaceDataItem.mValueName);
            spaceDataItem.mContentDescription = sb2.toString();
            list.add(spaceDataItem);
        }
    }

    public void getComponentManuallyColorTone(int i10, List<BaseWorkspaceItem.SpaceDataItem> list, String str) {
        ((C1320r0) Z.a.a().v(C1320r0.class)).getClass();
        if (str.equals("pref_qc_camera_style_color_tone_key")) {
            BaseWorkspaceItem.SpaceDataItem spaceDataItem = new BaseWorkspaceItem.SpaceDataItem(str, 0, 0, "");
            spaceDataItem.mKeyIcon = MiThemeCompat.getImpl().getOperationManual().getPictureStyleRes(R.drawable.ic_manual_picturestyle_color_tone_mini);
            spaceDataItem.mValueName = this.mDataItems.get(str);
            spaceDataItem.mLightKeyIcon = R.drawable.ic_manual_picturestyle_color_tone_light;
            ((C1320r0) Z.a.a().v(C1320r0.class)).getClass();
            int i11 = O9.f.tv_picturestyle_custom_color_tune;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i11 == 0 ? "" : Global.getApplication().getString(i11));
            sb2.append(spaceDataItem.mValueName);
            spaceDataItem.mContentDescription = sb2.toString();
            list.add(spaceDataItem);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public int getCurrentVersion() {
        return 3;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public List<BaseWorkspaceItem.SpaceDataItem> getDetailDataList(int i10) {
        ArrayList arrayList = new ArrayList();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.v1()) {
            getDetailDataListByLeica(i10, arrayList);
        } else {
            getDetailDataListByNoLeica(i10, arrayList);
        }
        return arrayList;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public String getTag() {
        return TAG;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public List<BaseWorkspaceItem.SpaceDataItem> getpanelGridDataList(int i10) {
        ArrayList arrayList = new ArrayList();
        getpanelGridDataListByNoLeica(i10, arrayList);
        return arrayList;
    }
}
