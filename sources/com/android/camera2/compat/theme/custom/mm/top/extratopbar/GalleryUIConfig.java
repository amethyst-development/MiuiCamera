package com.android.camera2.compat.theme.custom.mm.top.extratopbar;

import android.content.Context;
import android.graphics.Rect;
import com.android.camera.R;
import com.xiaomi.camera.basic.Global;

/* JADX INFO: loaded from: classes2.dex */
public class GalleryUIConfig implements IExtraTopBarUIConfig {
    @Override // com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarUIConfig
    public Rect getExtraTopBarItemOffsets(Context context) {
        return new Rect(0, 0, (int) Global.getContext().getResources().getDimension(R.dimen.dq5), 0);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarUIConfig
    public int getStartSnapCount() {
        return 3;
    }
}
