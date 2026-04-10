package com.android.camera2.compat.theme.custom.mm.top;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes2.dex */
public class TopBarLayoutManager extends ITopBarLayoutManager {
    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBarLayoutManager
    public void registerLayout(SparseArray<ITopBarLayout> sparseArray) {
        sparseArray.put(1, new NormalModeTopBarLayout());
        sparseArray.put(5, new CinemasterModuleFoldLandPadModeTopBarLayout());
        sparseArray.put(9, new CinemasterModuleFoldPortraitPadModeTopBarLayout());
        sparseArray.put(2, new LaptopModeTopBarLayout());
        sparseArray.put(3, new GalleryModeTopBarLayout());
        sparseArray.put(6, new PadModeTopBarLayout());
        sparseArray.put(7, new FoldPadModeTopBarLayout());
        sparseArray.put(8, new SimpleModeTopBarLayout());
        sparseArray.put(4, new FlipModeTopBarLayout());
        sparseArray.put(16, new SecondScreenModeTopBarLayout());
    }
}
