package com.android.camera2.compat.theme.custom.mm.cinemaster;

import V3.InterfaceC1097u;
import V3.i1;
import android.content.res.Resources;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragmentUseGuide;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentCinemasterGuide extends BaseFragmentUseGuide {
    public static final String TAG = "FragmentCinemasterGuide";

    @Override // com.android.camera.fragment.BaseFragmentUseGuide
    public void fillList(List<W1.b> list) {
        Resources resources = getResources();
        list.add(new W1.j(null, this.mVideoPlayerManager, R.drawable.cine_master_guide_cover, "", resources.getString(R.string.f9y), resources.getString(R.string.g3j), false));
    }

    @Override // com.android.camera.fragment.BaseFragmentUseGuide, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public int getB() {
        return -9;
    }

    @Override // com.android.camera.fragment.BaseFragmentUseGuide, V3.Y
    public boolean onBackEvent(int i10) {
        InterfaceC1097u.impl().ifPresent(new i1(21));
        return true;
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerVisibilityChange(int i10, int i11, boolean z4) {
    }
}
