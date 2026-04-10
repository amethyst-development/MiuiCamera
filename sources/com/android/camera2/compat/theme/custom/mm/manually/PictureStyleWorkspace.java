package com.android.camera2.compat.theme.custom.mm.manually;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.R;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;

/* JADX INFO: loaded from: classes2.dex */
public class PictureStyleWorkspace extends BaseUserWorkspace<PictureStyleWorkspaceItem> {
    private static final int OFFICE_ITEM_SIZE = 3;
    public static final String PREFIX_FOLDER_NAME = "Style";
    public static final int VERSION_2 = 2;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: createOfficialItemFormParameters(ILjava/lang/String;Landroid/content/Context;I[Ljava/lang/String;)Lcom/android/camera2/compat/theme/custom/mm/manually/BaseWorkspaceItem; */
    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public PictureStyleWorkspaceItem createOfficialItemFormParameters(int i10, String str, Context context, int i11, String[] strArr) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public String[] getDefaultSpecifiedParameters(int i10) {
        return new String[0];
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public String[] getEnforceParameters(int i10) {
        return new String[0];
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public String getFolderName() {
        return PREFIX_FOLDER_NAME;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public Class<PictureStyleWorkspaceItem> getItemClass() {
        return PictureStyleWorkspaceItem.class;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public String getOfficialLoadKey() {
        return "pref_camera_first_style_official_loaded_key";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public String getOfficialStatName(Context context, String str, long j10) {
        return Z.a.i().f21935E ? j10 == 3 ? "d3" : j10 == 2 ? "d2" : j10 == 1 ? "classical_film" : j10 == 0 ? "d0" : "" : j10 == 2 ? "high_contrast" : j10 == 1 ? "soft_blues" : j10 == 0 ? "classical_film" : "";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public int getVersion() {
        return 2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public void loadAllOfficialItem(Context context, int i10) {
        int i11;
        if (!Z.a.i().f21935E) {
            String[] strArr = {"p_pref_qc_camera_style_tone_key_-25", "p_pref_qc_camera_style_color_tone_key_-25", "p_pref_qc_camera_style_color_temp_key_5"};
            String[] strArr2 = {"p_pref_qc_camera_style_tone_key_-50", "p_pref_qc_camera_style_texture_key_-20", "p_pref_qc_camera_style_color_tone_key_5", "p_pref_qc_camera_style_color_temp_key_-35"};
            String[] strArr3 = {"p_pref_qc_camera_style_tone_key_35", "p_pref_qc_camera_style_color_temp_key_-6"};
            if (getOfficialItem(ExifInterface.GPS_MEASUREMENT_2D) == null) {
                this.mItemList.add(0, (T) ((PictureStyleWorkspaceItem) BaseWorkspaceItem.createOfficialItem(getFolderName(), getItemClass(), getWorkspaceDir(), false, ExifInterface.GPS_MEASUREMENT_2D, context.getString(R.string.fsh), context, i10, true, strArr3)));
            }
            if (getOfficialItem(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) == null) {
                this.mItemList.add(0, (T) ((PictureStyleWorkspaceItem) BaseWorkspaceItem.createOfficialItem(getFolderName(), getItemClass(), getWorkspaceDir(), false, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, context.getString(R.string.fsf), context, i10, true, strArr2)));
            }
            if (getOfficialItem(SessionDescription.SUPPORTED_SDP_VERSION) == null) {
                this.mItemList.add(0, (T) ((PictureStyleWorkspaceItem) BaseWorkspaceItem.createOfficialItem(getFolderName(), getItemClass(), getWorkspaceDir(), false, SessionDescription.SUPPORTED_SDP_VERSION, context.getString(R.string.fsg), context, i10, true, strArr)));
                return;
            }
            return;
        }
        if (getOfficialItem(ExifInterface.GPS_MEASUREMENT_3D) == null) {
            i11 = 0;
            this.mItemList.add(0, (T) ((PictureStyleWorkspaceItem) BaseWorkspaceItem.createOfficialItem(getFolderName(), getItemClass(), getWorkspaceDir(), false, ExifInterface.GPS_MEASUREMENT_3D, context.getString(R.string.fsk), context, i10, true, context.getResources().getStringArray(R.array.f12248da))));
        } else {
            i11 = 0;
        }
        if (getOfficialItem(ExifInterface.GPS_MEASUREMENT_2D) == null) {
            this.mItemList.add(i11, (T) ((PictureStyleWorkspaceItem) BaseWorkspaceItem.createOfficialItem(getFolderName(), getItemClass(), getWorkspaceDir(), false, ExifInterface.GPS_MEASUREMENT_2D, context.getString(R.string.fsj), context, i10, true, context.getResources().getStringArray(R.array.d_))));
        }
        if (getOfficialItem(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) == null) {
            this.mItemList.add(i11, (T) ((PictureStyleWorkspaceItem) BaseWorkspaceItem.createOfficialItem(getFolderName(), getItemClass(), getWorkspaceDir(), false, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, context.getString(R.string.fsg), context, i10, true, context.getResources().getStringArray(R.array.f12247d9))));
        }
        if (getOfficialItem(SessionDescription.SUPPORTED_SDP_VERSION) == null) {
            this.mItemList.add(i11, (T) ((PictureStyleWorkspaceItem) BaseWorkspaceItem.createOfficialItem(getFolderName(), getItemClass(), getWorkspaceDir(), false, SessionDescription.SUPPORTED_SDP_VERSION, context.getString(R.string.fsi), context, i10, true, context.getResources().getStringArray(R.array.f12246d8))));
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public void onDataChanged(int i10) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createOfficialItem(ILandroid/content/Context;I)Lcom/android/camera2/compat/theme/custom/mm/manually/BaseWorkspaceItem; */
    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public PictureStyleWorkspaceItem createOfficialItem(int i10, Context context, int i11) {
        if (i10 != 0) {
            return null;
        }
        return (PictureStyleWorkspaceItem) BaseWorkspaceItem.createOfficialItem(getFolderName(), getItemClass(), getWorkspaceDir(), false, SessionDescription.SUPPORTED_SDP_VERSION, context.getString(R.string.fsi), context, i11, true, context.getResources().getStringArray(R.array.f12246d8));
    }
}
