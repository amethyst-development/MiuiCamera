package com.android.camera.fragment.clone;

import V1.v;
import V3.InterfaceC1065d0;
import W1.j;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragmentUseGuide;
import com.android.camera.log.Log;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentTimeFreezeUseGuide extends BaseFragmentUseGuide {
    @Override // com.android.camera.fragment.BaseFragmentUseGuide
    public final void fillList(List<W1.b> list) {
        try {
            Resources resources = getResources();
            AssetManager assets = requireContext().getApplicationContext().getAssets();
            boolean z4 = C3593b.f29847h;
            boolean zV1 = C3593b.C0436b.f29857a.v1();
            list.add(new j(assets.openFd("cn".equalsIgnoreCase(Locale.getDefault().getCountry()) ? zV1 ? "time_freeze_use_guide_cv.mp4" : "time_freeze_use_guide.mp4" : zV1 ? "time_freeze_use_guide_en_cv.mp4" : "time_freeze_use_guide_en.mp4"), this.mVideoPlayerManager, R.drawable.time_freeze_use_guide_cover_cv, String.format(resources.getString(R.string.fac), 1), resources.getString(R.string.gpw), Ch.j.b(String.format(resources.getQuantityString(R.plurals.ep9, 1), 1), resources.getString(R.string.gpq), resources.getString(R.string.gpr), ""), false));
            list.add(new j(assets.openFd("time_freeze_use_samples.mp4"), this.mVideoPlayerManager, R.drawable.time_freeze_use_samples_cover, String.format(resources.getString(R.string.fae), 2), resources.getString(R.string.faf), Ch.j.b(resources.getString(R.string.gps), resources.getString(R.string.gpt), resources.getString(R.string.gpu), resources.getString(R.string.gpv)), true));
        } catch (IOException unused) {
            Log.e("FragmentTimeFreezeUseGuide", "fill List exception.", new Object[0]);
        }
    }

    @Override // com.android.camera.fragment.BaseFragmentUseGuide, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 16777210;
    }

    @Override // com.android.camera.fragment.BaseFragmentUseGuide, V3.Y
    public final boolean onBackEvent(int i10) {
        InterfaceC1065d0.impl().ifPresent(new v(3));
        return true;
    }
}
