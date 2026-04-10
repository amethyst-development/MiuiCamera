package com.android.camera2.compat.theme.custom.mm.manually;

import V3.InterfaceC1098u0;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import com.android.camera.R;
import java.util.List;
import miuix.appcompat.app.AlertDialog;
import miuix.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentPictureStyleWorkspace extends BaseWorkspaceFragment<PictureStyleWorkspaceItem, PictureStyleWorkspace> {
    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public BaseWorkspaceAdapter<PictureStyleWorkspaceItem> createAdapter(Activity activity, int i10, List<PictureStyleWorkspaceItem> list, View.OnClickListener onClickListener) {
        return new PictureStyleAdapter(activity, i10, ((PictureStyleWorkspace) this.mStyleWorkspace).getList(), this);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public AlertDialog.a getFirstUseDialog(int i10, View view, int i11) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public Class<PictureStyleWorkspace> getGenericsClass() {
        return PictureStyleWorkspace.class;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public int getImportStringRes() {
        return R.string.fse;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public String getLogTag() {
        return "FragmentPictureStyleWorkspace";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public String getOfficialLoadKey() {
        return "pref_camera_first_style_official_loaded_key";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public String getPrefixCreateName() {
        return "C";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public int getShareStringRes() {
        return R.string.fsl;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public String getTargetOfficialIndex() {
        String str = Z.a.i().f21942i;
        Z.a.i().f21942i = null;
        return str;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public String[] getTargetOfficialParameters() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public int getWorkSpaceType() {
        return 3;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public Class<PictureStyleWorkspace> getWorkspaceClass() {
        return PictureStyleWorkspace.class;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public String getWorkspaceTotalCountKey() {
        return "pref_camera_style_workspace_sum_key";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public String getWorkspaceUsedKey() {
        return "pref_camera_style_workspace_used_key";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment, V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public void onDataChanged() {
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A == null) {
            return;
        }
        interfaceC1098u0A.r0();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: onPrepareDataChange(Lcom/android/camera2/compat/theme/custom/mm/manually/BaseWorkspaceItem;)V */
    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public void onPrepareDataChange(PictureStyleWorkspaceItem pictureStyleWorkspaceItem) {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment, i2.InterfaceC2750f
    public /* bridge */ /* synthetic */ void showOrHideExtra(com.android.camera.data.data.c cVar, @StringRes int i10, boolean z4) {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public boolean supportItemMenuDetail() {
        return false;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public void tractStat(String str, String str2) {
        G4.a.c(167, str, ((PictureStyleWorkspace) this.mStyleWorkspace).getFolderName());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createWorkspace()Lcom/android/camera2/compat/theme/custom/mm/manually/BaseUserWorkspace; */
    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public PictureStyleWorkspace createWorkspace() {
        return new PictureStyleWorkspace();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: initAddOrRenameRecyclerView(Lcom/android/camera2/compat/theme/custom/mm/manually/BaseWorkspaceItem;)Landroid/view/View; */
    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public View initAddOrRenameRecyclerView(PictureStyleWorkspaceItem pictureStyleWorkspaceItem) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.eeu, (ViewGroup) null);
        WorkSpaceDetailManager.fillDetail(this.mCurrentMode, pictureStyleWorkspaceItem, (RecyclerView) viewInflate.findViewById(R.id.style_dialog_add_recyclerview), true);
        return viewInflate;
    }
}
