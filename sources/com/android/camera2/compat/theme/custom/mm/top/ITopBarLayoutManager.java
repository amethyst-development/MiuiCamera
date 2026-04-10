package com.android.camera2.compat.theme.custom.mm.top;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ITopBarLayoutManager {
    public static final int CINEMASTER_MODULE_FOLD_LAND_PAD_MODE_LAYOUT = 5;
    public static final int CINEMASTER_MODULE_FOLD_PORTRAIT_PAD_MODE_LAYOUT = 9;
    public static final int FLIP_MODE_LAYOUT = 4;
    public static final int FOLD_PAD_MODE_LAYOUT = 7;
    public static final int GALLERY_MODE_LAYOUT = 3;
    public static final int LAPTOP_MODE_LAYOUT = 2;
    public static final int NORMAL_MODE_LAYOUT = 1;
    public static final int PAD_MODE_LAYOUT = 6;
    public static final int SECOND_SCREEN_MODE_LAYOUT = 16;
    public static final int SIMPLE_MODE_LAYOUT = 8;
    public final SparseArray<ITopBarLayout> mSupportTopBarLayouts;

    public ITopBarLayoutManager() {
        SparseArray<ITopBarLayout> sparseArray = new SparseArray<>();
        this.mSupportTopBarLayouts = sparseArray;
        registerLayout(sparseArray);
    }

    public void initView(Activity activity, View view) {
        for (int i10 = 0; i10 < this.mSupportTopBarLayouts.size(); i10++) {
            this.mSupportTopBarLayouts.valueAt(i10).initView(activity, view);
        }
    }

    public abstract void registerLayout(SparseArray<ITopBarLayout> sparseArray);

    public void updateLayout(int i10) {
        ITopBarLayout iTopBarLayout = this.mSupportTopBarLayouts.get(i10);
        if (iTopBarLayout != null) {
            iTopBarLayout.updateLayout();
        }
    }
}
