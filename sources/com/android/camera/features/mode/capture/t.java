package com.android.camera.features.mode.capture;

import android.content.Context;
import com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import com.android.camera2.compat.theme.custom.mm.manually.ManualWorkspace;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends BaseUserWorkspace<u> {
    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final /* bridge */ /* synthetic */ BaseWorkspaceItem createOfficialItem(int i10, Context context, int i11) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final /* bridge */ /* synthetic */ BaseWorkspaceItem createOfficialItemFormParameters(int i10, String str, Context context, int i11, String[] strArr) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final String[] getDefaultSpecifiedParameters(int i10) {
        return new String[0];
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final String[] getEnforceParameters(int i10) {
        return new String[0];
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final String getFolderName() {
        return "Global";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final Class<u> getItemClass() {
        return u.class;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final String getOfficialStatName(Context context, String str, long j10) {
        return "";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final int getVersion() {
        return 3;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final void loadAllOfficialItem(Context context, int i10) {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final void onDataChanged(int i10) {
        if (i10 != 167) {
            return;
        }
        new ManualWorkspace().onDataChanged(i10);
    }
}
