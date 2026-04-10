package com.android.camera2.compat.theme.custom.mm.manually;

import b0.C1317p0;
import b0.C1320r0;
import b0.P0;
import b0.R0;
import b0.T0;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PictureStyleWorkspaceItem extends BaseWorkspaceItem {
    private static final String TAG = "StyleWorkspaceItem";

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public void declareComponentList(int i10) {
        if (this.mComponentDataList != null) {
            return;
        }
        ArrayList arrayList = new ArrayList(5);
        this.mComponentDataList = arrayList;
        arrayList.add((com.android.camera.data.data.c) Z.a.a().v(R0.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1317p0.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1320r0.class));
        if (Z.a.i().f21935E) {
            this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(T0.class));
        }
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(P0.class));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public int getCurrentVersion() {
        return 2;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public List<BaseWorkspaceItem.SpaceDataItem> getDetailDataList(int i10) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.mComponentDataList.size(); i11++) {
            String key = this.mComponentDataList.get(i11).getKey(i10);
            getComponentManuallyTone(i10, arrayList, key);
            getComponentManuallyColorSubTemperature(i10, arrayList, key);
            getComponentManuallyVibrance(i10, arrayList, key);
            getComponentManuallyTexture(i10, arrayList, key);
        }
        return arrayList;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public String getTag() {
        return TAG;
    }
}
