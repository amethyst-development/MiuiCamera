package com.android.camera.fragment.beauty;

import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class VideoBokehColorRetentionFragment extends BaseBeautyMakeupFragment {
    @Override // com.android.camera.fragment.beauty.BaseBeautyMakeupFragment
    public final void Cf() {
        super.Cf();
        int i10 = 0;
        int i11 = Z.a.i().i("pref_video_bokeh_color_retention_mode_key", 0);
        if (i11 != 0 && i11 != 1) {
            if (i11 == 2) {
                i10 = 4;
            } else if (i11 == 3) {
                i10 = 3;
            } else if (i11 == 4) {
                i10 = 2;
            } else if (i11 == 6) {
                i10 = 1;
            }
        }
        this.e = i10;
        this.f13551f = i10;
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyMakeupFragment
    public final AdapterView.OnItemClickListener Fh() {
        return new E(this, 1);
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyMakeupFragment
    public final String ah() {
        return "8";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM.onBeautyChangeListener
    public final void closeExtraNoneBeauty() {
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "VideoBokehColorRetentionFragment";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM.onBeautyChangeListener
    public final int getOnClickIndex() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSingleCheckAdapterMM.onFunctionClickListener
    public final void onFunctionClick(AdapterView<?> adapterView, View view, int i10, long j10) {
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyMakeupFragment
    public final void onResetClick() {
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyMakeupFragment, com.android.camera.fragment.BaseViewPagerFragment
    public final void onViewCreatedAndVisibleToUser(boolean z4) {
        int i10 = 0;
        int i11 = Z.a.i().i("pref_video_bokeh_color_retention_mode_key", 0);
        if (i11 != 0 && i11 != 1) {
            if (i11 == 2) {
                i10 = 4;
            } else if (i11 == 3) {
                i10 = 3;
            } else if (i11 == 4) {
                i10 = 2;
            } else if (i11 == 6) {
                i10 = 1;
            }
        }
        this.e = i10;
        this.f13551f = i10;
        this.f13549a.setSelectedPosition(i10);
        super.onViewCreatedAndVisibleToUser(z4);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM.onBeautyChangeListener
    public final void setAccessibleWhenStateIdle() {
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyMakeupFragment
    public final void yh() {
        this.f13555j = -1;
        this.f13556k = -1;
    }
}
