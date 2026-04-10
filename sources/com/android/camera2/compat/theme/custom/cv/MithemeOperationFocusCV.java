package com.android.camera2.compat.theme.custom.cv;

import Y.d;
import android.content.Context;
import android.graphics.Bitmap;
import com.android.camera.R;
import com.android.camera2.compat.theme.common.MithemeOperationFocusInterface;
import i5.n;

/* JADX INFO: loaded from: classes2.dex */
public class MithemeOperationFocusCV implements MithemeOperationFocusInterface {
    @Override // com.android.camera2.compat.theme.common.MithemeOperationFocusInterface
    public n getCameraFocusPaintCenterIndicator(Context context) {
        return new n(context);
    }

    @Override // com.android.camera2.compat.theme.common.MithemeOperationFocusInterface
    public int getFocusViewOuterRectcolor() {
        return d.f10231c.a(R.color.focus_view_color, true);
    }

    @Override // com.android.camera2.compat.theme.common.MithemeOperationFocusInterface
    public void setCenterFlag(n nVar, boolean z4) {
        nVar.o(z4 ? 6 : 0);
    }

    @Override // com.android.camera2.compat.theme.common.MithemeOperationFocusInterface
    public void setIndicatorBitmapSun(n nVar, Bitmap bitmap) {
        nVar.f22630I = bitmap;
    }
}
