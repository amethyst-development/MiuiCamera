package O1;

import android.content.Context;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class A extends BaseUserWorkspace<B> {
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
        return new String[]{"p_pref_car_panning_capture_OFF"};
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final String[] getEnforceParameters(int i10) {
        return new String[]{"p_pref_car_panning_capture_OFF"};
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final String getFolderName() {
        return "Street";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final Class<B> getItemClass() {
        return B.class;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    @JacocoForceIgnore
    public final String getOfficialStatName(Context context, String str, long j10) {
        return "";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    @JacocoForceIgnore
    public final int getVersion() {
        return 3;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    @JacocoForceIgnore
    public final void loadAllOfficialItem(Context context, int i10) {
        Iterator it = this.mItemList.iterator();
        while (it.hasNext() && !((B) it.next()).mIsOfficial) {
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final void onDataChanged(int i10) {
    }
}
