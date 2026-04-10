package com.android.camera2.compat.theme.custom.mm.manually;

import A.C0592m0;
import A.C0644w3;
import A.N2;
import A3.H2;
import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import b0.C1311m0;
import b0.C1329w;
import com.android.camera.R;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import f0.q0;
import java.io.File;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ManualWorkspace extends BaseUserWorkspace<ManualWorkspaceItem> {
    public static final int AGENT_MIN_INDEX = 1000;
    public static final String DEFAULT_ITEM = "Default";
    private static final int OFFICE_ITEM_SIZE = 3;
    public static final String PREFIX_FOLDER_NAME = "Manual";
    public static final int VERSION_3 = 3;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$pullNew$0(File file) {
        if (file.isDirectory() && file.getName().startsWith(PictureStyleWorkspace.PREFIX_FOLDER_NAME)) {
            File file2 = new File(file.getAbsolutePath());
            file2.renameTo(new File(getWorkspaceDir(), file2.getName().replace(PictureStyleWorkspace.PREFIX_FOLDER_NAME, PREFIX_FOLDER_NAME)));
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void loadAllOfficialItemForAperture(Context context, int i10) {
        String str;
        String str2;
        List<com.android.camera.data.data.d> items = ((C1311m0) Z.a.a().v(C1311m0.class)).getItems();
        String str3 = X.a.b;
        if (items.size() > 0) {
            str2 = items.get(1).f12804p;
            str = ((com.android.camera.data.data.d) H2.g(1, items)).f12804p;
        } else {
            str = str3;
            str2 = str;
        }
        String[] strArr = {"p_pref_qc_camera_style_tone_key_15", "p_pref_qc_camera_style_vibrance_key_8", "p_pref_qc_camera_style_texture_key_18", "p_pref_qc_camera_pro_exposure_value_key_-0.3", "p_pref_qc_camera_exposuretime_key_66700000", N2.g("p_pref_camera_pro_aperture_key_", str), "p_pref_camera_manually_lens_wide", "p_pref_focus_position_key_1000", "p_pref_camera_zoom_retain_key_1.0", "p_pref_camera_cv_type_key_1"};
        new StringBuilder("p_pref_camera_pro_aperture_key_").append(str2);
        new StringBuilder("p_pref_camera_pro_aperture_key_").append(str);
        String[] strArr2 = {"p_pref_qc_camera_style_tone_key_12", "p_pref_qc_camera_style_vibrance_key_-6", "p_pref_qc_camera_style_texture_key_40", "p_pref_qc_camera_exposuretime_key_1000000", "p_pref_camera_pro_aperture_key_" + str3, "p_pref_camera_manually_lens_wide", "p_pref_focus_position_key_1000", "p_pref_camera_zoom_retain_key_1.0", "p_pref_camera_cv_type_key_1"};
        String[] strArr3 = {"p_pref_qc_camera_style_tone_key_28", "p_pref_qc_camera_style_vibrance_key_-50", "p_pref_qc_camera_style_texture_key_30", "p_pref_qc_camera_pro_exposure_value_key_-0.3", "p_pref_qc_camera_exposuretime_key_0", N2.g("p_pref_camera_pro_aperture_key_", str), "p_pref_camera_manually_lens_wide", "p_pref_focus_position_key_1000", "p_pref_camera_zoom_retain_key_2.0", "p_pref_camera_cv_type_key_1"};
        if (getOfficialItem(ExifInterface.GPS_MEASUREMENT_3D) == null) {
            this.mItemList.add(0, (T) createOfficialItemFormParameters(3, context.getString(R.string.feu), context, i10, strArr3));
        }
        if (getOfficialItem(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) == null) {
            this.mItemList.add(0, (T) createOfficialItemFormParameters(1, context.getString(R.string.gy4), context, i10, strArr2));
        }
        if (getOfficialItem(SessionDescription.SUPPORTED_SDP_VERSION) == null) {
            this.mItemList.add(0, (T) createOfficialItemFormParameters(0, context.getString(R.string.gy3), context, i10, strArr));
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void loadAllOfficialItemForCommon(Context context, int i10) {
        String str = !((C1329w) Z.a.a().v(C1329w.class)).isEmpty() ? com.android.camera.data.data.c.VALUE_OFF : BaseWorkspaceItem.SPEDIFIED_VALUE_BYPASS;
        String[] strArr = {"p_pref_qc_camera_style_tone_key_15", "p_pref_qc_camera_style_vibrance_key_8", "p_pref_qc_camera_style_texture_key_18", "p_pref_qc_camera_pro_exposure_value_key_-0.3", "p_pref_qc_camera_exposuretime_key_66700000", "p_pref_camera_manually_lens_wide", "p_pref_focus_position_key_1000", "p_pref_camera_zoom_retain_key_1.0", "p_pref_camera_cv_type_key_1", "p_pref_camera_ultra_pixel_167_".concat(str)};
        "p_pref_camera_ultra_pixel_167_".concat(str);
        String[] strArr2 = {"p_pref_qc_camera_style_tone_key_12", "p_pref_qc_camera_style_vibrance_key_-6", "p_pref_qc_camera_style_texture_key_40", "p_pref_qc_camera_exposuretime_key_1000000", "p_pref_camera_manually_lens_wide", "p_pref_focus_position_key_1000", "p_pref_camera_zoom_retain_key_1.0", "p_pref_camera_cv_type_key_1", "p_pref_camera_ultra_pixel_167_".concat(str)};
        String[] strArr3 = {"p_pref_qc_camera_style_tone_key_28", "p_pref_qc_camera_style_vibrance_key_-50", "p_pref_qc_camera_style_texture_key_30", "p_pref_qc_camera_pro_exposure_value_key_-0.3", "p_pref_qc_camera_exposuretime_key_0", "p_pref_camera_manually_lens_wide", "p_pref_focus_position_key_1000", "p_pref_camera_zoom_retain_key_2.0", "p_pref_camera_cv_type_key_1", "p_pref_camera_ultra_pixel_167_".concat(str)};
        if (getOfficialItem(ExifInterface.GPS_MEASUREMENT_3D) == null) {
            this.mItemList.add(0, (T) createOfficialItemFormParameters(3, context.getString(R.string.feu), context, i10, strArr3));
        }
        if (getOfficialItem(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) == null) {
            this.mItemList.add(0, (T) createOfficialItemFormParameters(1, context.getString(R.string.gy4), context, i10, strArr2));
        }
        if (getOfficialItem(SessionDescription.SUPPORTED_SDP_VERSION) == null) {
            this.mItemList.add(0, (T) createOfficialItemFormParameters(0, context.getString(R.string.gy3), context, i10, strArr));
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace, com.xiaomi.microfilm.vlog.vv.n, h0.AbstractC2668c
    public boolean achieveEndOfCycle() {
        return false;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public String[] getDefaultSpecifiedParameters(int i10) {
        C1329w c1329w = (C1329w) Z.a.a().v(C1329w.class);
        return (c1329w.isEmpty() || !c1329w.getComponentValue(i10).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) ? new String[]{"p_pref_camera_manually_lens_wide", "p_pref_camera_zoom_retain_key_1.0", "p_pref_focus_position_key_1000", "p_pref_camera_raw_key_JPEG", "p_pref_camera_ultra_pixel_167_BYPASS"} : new String[]{"p_pref_camera_manually_lens_wide", "p_pref_camera_zoom_retain_key_1.0", "p_pref_focus_position_key_1000", "p_pref_camera_raw_key_JPEG", "p_pref_camera_ultra_pixel_167_OFF"};
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public String[] getEnforceParameters(int i10) {
        q0 q0VarL = com.android.camera.data.data.h.l(i10);
        boolean zEquals = q0VarL.getComponentValue(i10).equals(q0VarL.getDefaultValue(i10));
        String str = com.android.camera.data.data.c.VALUE_OFF;
        if (zEquals) {
            C1329w c1329w = (C1329w) Z.a.a().v(C1329w.class);
            if (c1329w.isEmpty() || !c1329w.getComponentValue(i10).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                str = BaseWorkspaceItem.SPEDIFIED_VALUE_BYPASS;
            }
        }
        return new String[]{"p_pref_camera_raw_key_JPEG", "p_pref_camera_ultra_pixel_167_".concat(str)};
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public String getFolderName() {
        return PREFIX_FOLDER_NAME;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public Class<ManualWorkspaceItem> getItemClass() {
        return ManualWorkspaceItem.class;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public String getOfficialLoadKey() {
        return "pref_camera_first_manual_official_loaded_3_key";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public String getOfficialStatName(Context context, String str, long j10) {
        return j10 == 3 ? "humanities" : j10 == 2 ? "starlight" : j10 == 1 ? "snap" : j10 == 0 ? "slow" : j10 >= 1000 ? "agent" : "";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public int getVersion() {
        return 3;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public void loadAllOfficialItem(Context context, int i10) {
        if (((C1311m0) Z.a.a().v(C1311m0.class)).f21857d0) {
            loadAllOfficialItemForAperture(context, i10);
        } else {
            loadAllOfficialItemForCommon(context, i10);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public void onDataChanged(int i10) {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public void pullNew(int i10) {
        e0.q qVarF = Z.a.f();
        if (qVarF.B(qVarF.f21573r) != 167) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Global.getApplication().getCacheDir().getAbsolutePath());
        String str = File.separator;
        File file = new File(C0644w3.l(sb2, str, "Workspace", str, PictureStyleWorkspace.PREFIX_FOLDER_NAME));
        if (file.exists()) {
            Arrays.stream(file.listFiles()).forEach(new C0592m0(this, 11));
            Xb.t.c(file.getAbsolutePath());
            file.delete();
        }
        super.pullNew(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createOfficialItem(ILandroid/content/Context;I)Lcom/android/camera2/compat/theme/custom/mm/manually/BaseWorkspaceItem; */
    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public ManualWorkspaceItem createOfficialItem(int i10, Context context, int i11) {
        if (i10 != 0) {
            return null;
        }
        return (ManualWorkspaceItem) BaseWorkspaceItem.createOfficialItem(getFolderName(), getItemClass(), getWorkspaceDir(), false, SessionDescription.SUPPORTED_SDP_VERSION, context.getString(R.string.fsi), context, i11, true, context.getResources().getStringArray(R.array.f12246d8));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createOfficialItemFormParameters(ILjava/lang/String;Landroid/content/Context;I[Ljava/lang/String;)Lcom/android/camera2/compat/theme/custom/mm/manually/BaseWorkspaceItem; */
    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public ManualWorkspaceItem createOfficialItemFormParameters(int i10, String str, Context context, int i11, String[] strArr) {
        return (ManualWorkspaceItem) BaseWorkspaceItem.createOfficialItem(getFolderName(), getItemClass(), getWorkspaceDir(), false, String.valueOf(i10), str, context, i11, true, strArr);
    }
}
