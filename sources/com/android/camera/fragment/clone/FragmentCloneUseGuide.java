package com.android.camera.fragment.clone;

import A.N2;
import A3.C0727t;
import Ch.j;
import V3.InterfaceC1065d0;
import W1.c;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragmentUseGuide;
import com.android.camera.log.Log;
import com.xiaomi.fenshen.FenShenCam;
import j6.C2797b;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentCloneUseGuide extends BaseFragmentUseGuide {
    public static String We(String... strArr) {
        String strB = j.b(strArr);
        return C2797b.b() ? N2.g("\n", strB) : strB;
    }

    @Override // com.android.camera.fragment.BaseFragmentUseGuide
    public final void fillList(List<W1.b> list) {
        if (c.f9761a == FenShenCam.Mode.PHOTO) {
            Resources resources = getResources();
            AssetManager assets = requireContext().getApplicationContext().getAssets();
            boolean z4 = C3593b.f29847h;
            boolean zV1 = C3593b.C0436b.f29857a.v1();
            try {
                list.add(new W1.j(assets.openFd("cn".equalsIgnoreCase(Locale.getDefault().getCountry()) ? zV1 ? "clone_photo_mode_use_guide_cv.mp4" : "clone_photo_mode_use_guide.mp4" : zV1 ? "clone_photo_mode_use_guide_en_cv.mp4" : "clone_photo_mode_use_guide_en.mp4"), this.mVideoPlayerManager, R.drawable.clone_guide_photo_cover, String.format(resources.getString(R.string.fac), 1), resources.getString(R.string.fad), We(resources.getString(R.string.fa6), String.format(resources.getQuantityString(R.plurals.eou, 4), 4), resources.getString(R.string.fa7), resources.getString(R.string.fa8)), false));
            } catch (IOException e) {
                Log.w("CloneUseGuide", "fillPhotoUseGuide ", e);
            }
            list.add(new W1.j(null, this.mVideoPlayerManager, R.drawable.clone_guide_photo_samples_cover, String.format(resources.getString(R.string.fae), 2), resources.getString(R.string.faf), We(resources.getString(R.string.fa9), resources.getString(R.string.fa_), resources.getString(R.string.faa), resources.getString(R.string.fab)), true));
            return;
        }
        if (c.f9761a == FenShenCam.Mode.VIDEO) {
            Resources resources2 = getResources();
            AssetManager assets2 = requireContext().getApplicationContext().getAssets();
            boolean z7 = C3593b.f29847h;
            boolean zV12 = C3593b.C0436b.f29857a.v1();
            try {
                list.add(new W1.j(assets2.openFd("cn".equalsIgnoreCase(Locale.getDefault().getCountry()) ? zV12 ? "clone_video_mode_use_guide_cv.mp4" : "clone_video_mode_use_guide.mp4" : zV12 ? "clone_video_mode_use_guide_en_cv.mp4" : "clone_video_mode_use_guide_en.mp4"), this.mVideoPlayerManager, R.drawable.clone_guide_video_cover, String.format(resources2.getString(R.string.fac), 1), resources2.getString(R.string.fag), We(resources2.getString(R.string.fa6), String.format(resources2.getQuantityString(R.plurals.eou, 2), 2), resources2.getString(R.string.fa7), resources2.getString(R.string.fa8)), false));
                list.add(new W1.j(assets2.openFd("clone_video_mode_samples.mp4"), this.mVideoPlayerManager, R.drawable.clone_guide_video_samples_cover, String.format(resources2.getString(R.string.fae), 2), resources2.getString(R.string.faf), We(resources2.getString(R.string.fa9), resources2.getString(R.string.fa_), resources2.getString(R.string.faa), resources2.getString(R.string.fab)), true));
                return;
            } catch (IOException e2) {
                Log.w("CloneUseGuide", "fillVideoUseGuide ", e2);
                return;
            }
        }
        if (c.f9761a == FenShenCam.Mode.MCOPY) {
            Resources resources3 = getResources();
            AssetManager assets3 = requireContext().getApplicationContext().getAssets();
            boolean z10 = C3593b.f29847h;
            boolean zV13 = C3593b.C0436b.f29857a.v1();
            try {
                list.add(new W1.j(assets3.openFd("cn".equalsIgnoreCase(Locale.getDefault().getCountry()) ? zV13 ? "clone_freeze_frame_mode_use_guide_cv.mp4" : "clone_freeze_frame_mode_use_guide.mp4" : zV13 ? "clone_freeze_frame_mode_use_guide_en_cv.mp4" : "clone_freeze_frame_mode_use_guide_en.mp4"), this.mVideoPlayerManager, R.drawable.clone_guide_freeze_frame_cover, String.format(resources3.getString(R.string.fac), 1), resources3.getString(R.string.fa5), We(resources3.getString(R.string.fa6), String.format(resources3.getQuantityString(R.plurals.eou, 2), 4), resources3.getString(R.string.fa2), resources3.getString(R.string.fa8)), false));
                list.add(new W1.j(assets3.openFd("clone_freeze_frame_mode_samples.mp4"), this.mVideoPlayerManager, R.drawable.clone_guide_freeze_frame_samples_cover, String.format(resources3.getString(R.string.fae), 2), resources3.getString(R.string.faf), We(resources3.getString(R.string.fa3), resources3.getString(R.string.fa4), resources3.getString(R.string.fab)), true));
            } catch (IOException e4) {
                Log.w("CloneUseGuide", "fillCopyUseGuide ", e4);
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragmentUseGuide, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 1048565;
    }

    @Override // com.android.camera.fragment.BaseFragmentUseGuide, V3.Y
    public final boolean onBackEvent(int i10) {
        InterfaceC1065d0.impl().ifPresent(new C0727t(24));
        return true;
    }
}
