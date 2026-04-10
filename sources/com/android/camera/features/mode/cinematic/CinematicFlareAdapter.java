package com.android.camera.features.mode.cinematic;

import com.android.camera.R;
import com.android.camera.module.L;
import com.android.camera2.compat.theme.custom.cv.cvlens.CvLensAdapter;

/* JADX INFO: loaded from: classes2.dex */
public class CinematicFlareAdapter extends CvLensAdapter {
    @Override // com.android.camera2.compat.theme.custom.cv.cvlens.CvLensAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        return i10;
    }

    @Override // com.android.camera2.compat.theme.custom.cv.cvlens.CvLensAdapter, com.android.camera.fragment.beauty.BaseImageTextAdapter
    public final int getLayoutResourceId(int i10) {
        return (L.l() && i10 == 0) ? R.layout.egh : R.layout.e_s;
    }
}
