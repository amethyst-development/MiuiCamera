package com.android.camera.fragment.clone;

import A3.C0742y;
import V3.InterfaceC1065d0;
import W1.j;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragmentUseGuide;
import com.android.camera.log.Log;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentSlowShutterUseGuide extends BaseFragmentUseGuide {
    @Override // com.android.camera.fragment.BaseFragmentUseGuide
    public final void fillList(List<W1.b> list) {
        try {
            Resources resources = getResources();
            AssetManager assets = requireContext().getApplicationContext().getAssets();
            list.add(new j(assets.openFd("slow_shutter_sport_use_guide.mp4"), this.mVideoPlayerManager, R.drawable.slow_shutter_guide_sport, String.format(resources.getString(R.string.fac), 1), resources.getString(R.string.gm3), Ch.j.b(" ", resources.getString(R.string.gly), resources.getString(R.string.glz), resources.getString(R.string.gm0)), false));
            list.add(new j(assets.openFd("slow_shutter_stop_use_guide.mp4"), this.mVideoPlayerManager, R.drawable.slow_shutter_guide_stop, String.format(resources.getString(R.string.fae), 2), resources.getString(R.string.gm4), Ch.j.b(" ", resources.getString(R.string.gm1), resources.getString(R.string.glz), resources.getString(R.string.gm2)), true));
        } catch (IOException e) {
            Log.w("FragmentSlowShutterUseGuide", "fillSlowShutterUseGuide ", e);
        }
    }

    @Override // com.android.camera.fragment.BaseFragmentUseGuide, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 16777213;
    }

    @Override // com.android.camera.fragment.BaseFragmentUseGuide, V3.Y
    public final boolean onBackEvent(int i10) {
        InterfaceC1065d0.impl().ifPresent(new C0742y(27));
        return true;
    }
}
