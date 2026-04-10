package com.android.camera.fragment.dollyZoom;

import A.X;
import A3.C0742y;
import V3.InterfaceC1065d0;
import W1.b;
import W1.j;
import android.content.res.Resources;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragmentUseGuide;
import com.android.camera.log.Log;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentDollyZoomUseGuide extends BaseFragmentUseGuide {
    @Override // com.android.camera.fragment.BaseFragmentUseGuide
    public final void fillList(List<b> list) {
        String str;
        int i10;
        try {
            Resources resources = getResources();
            boolean z4 = C3593b.f29847h;
            boolean zV1 = C3593b.C0436b.f29857a.v1();
            if ("cn".equalsIgnoreCase(Locale.getDefault().getCountry())) {
                str = zV1 ? "dollyzoom/dolly_zoom_mode_use_guide_cv.mp4" : "dollyzoom/dolly_zoom_mode_use_guide.mp4";
                i10 = R.drawable.dolly_zoom_guide_video_cover_cv;
            } else {
                str = zV1 ? "dollyzoom/dolly_zoom_mode_use_guide_en_cv.mp4" : "dollyzoom/dolly_zoom_mode_use_guide_en.mp4";
                i10 = R.drawable.dolly_zoom_guide_video_cover_en_cv;
            }
            list.add(new j(getContext().getApplicationContext().getAssets().openFd(str), this.mVideoPlayerManager, i10, String.format(resources.getString(R.string.fac), 1), resources.getString(R.string.fgz), Ch.j.b(resources.getString(R.string.fgp), resources.getString(R.string.fgr), resources.getString(R.string.fgs), resources.getString(R.string.fgt), resources.getString(R.string.fgu), resources.getString(R.string.fgv)), false));
            list.add(new j(getContext().getApplicationContext().getAssets().openFd("dollyzoom/dolly_zoom_mode_samples.mp4"), this.mVideoPlayerManager, R.drawable.dolly_zoom_guide_video_samples_cover, String.format(resources.getString(R.string.fae), 2), resources.getString(R.string.fh0), Ch.j.b(resources.getString(R.string.fgw), resources.getString(R.string.fgx), resources.getString(R.string.fgy), resources.getString(R.string.fgq), "", ""), true));
        } catch (IOException e) {
            Log.w("FragmentDollyZoomUseGuide", X.h(e, new StringBuilder("openFd failed ")), new Object[0]);
        }
    }

    @Override // com.android.camera.fragment.BaseFragmentUseGuide, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 16777212;
    }

    @Override // com.android.camera.fragment.BaseFragmentUseGuide, V3.Y
    public final boolean onBackEvent(int i10) {
        InterfaceC1065d0.impl().ifPresent(new C0742y(29));
        return true;
    }
}
