package com.android.camera2.compat.theme.custom.mm;

import android.util.SparseArray;
import android.view.View;
import com.android.camera.R;
import com.android.camera.fragment.clone.VideoViewHolder;
import com.android.camera.fragment.clone.VideoViewHolderMM;
import com.android.camera2.compat.theme.custom.cv.MiThemeOperationBottomCV;
import defpackage.C0482;
import defpackage.C0514;
import h3.AbstractC2681a;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class MiThemeOperationBottomMM extends MiThemeOperationBottomCV {
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean addCustomInputDevices(SparseArray<AbstractC2681a> sparseArray) {
        sparseArray.put(1, new C0514());
        sparseArray.put(2, new C0482());
        return true;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public int getCineBottomMarginGap() {
        return C3290b.j() / 4;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public int getStreetActiveBottomFragment() {
        return 7;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public int getStreetBottomDelegate() {
        return 103;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public VideoViewHolder getVideoGuideViewHolder(View view) {
        return new VideoViewHolderMM(view);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public int getVideoGuideViewLayout() {
        return R.layout.e9t;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean isMMVersion() {
        return true;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean moveDownCamPicker4Mimoji() {
        return true;
    }
}
