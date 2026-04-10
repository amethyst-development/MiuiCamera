package com.android.camera2.compat.theme.custom.mm;

import android.content.Context;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface;
import com.android.camera2.compat.theme.custom.cv.MiThemeCompatCV;

/* JADX INFO: loaded from: classes2.dex */
public class MiThemeCompatMM extends MiThemeCompatCV {
    private Context mContext;
    private MiThemeOperationBottomMM mMiThemeOperationBottomMM = new MiThemeOperationBottomMM();

    @Override // com.android.camera2.compat.theme.custom.cv.MiThemeCompatCV, com.android.camera2.compat.theme.MiThemeInterface
    public void create(Context context) {
        this.mContext = context;
    }

    @Override // com.android.camera2.compat.theme.custom.cv.MiThemeCompatCV, com.android.camera2.compat.theme.MiThemeInterface
    @JacocoForceIgnore
    public void destroy() {
        this.mContext = null;
    }

    @Override // com.android.camera2.compat.theme.custom.cv.MiThemeCompatCV, com.android.camera2.compat.theme.MiThemeInterface
    public MiThemeOperationBottomInterface getOperationBottom() {
        return this.mMiThemeOperationBottomMM;
    }
}
