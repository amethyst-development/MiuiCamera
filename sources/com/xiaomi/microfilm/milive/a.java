package com.xiaomi.microfilm.milive;

import A.Z2;
import Bg.l;
import Fc.h;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import androidx.core.view.ViewCompat;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.rx.CameraSchedulers;
import s0.C3290b;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentLiveReview f18813a;

    public a(FragmentLiveReview fragmentLiveReview) {
        this.f18813a = fragmentLiveReview;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        FragmentLiveReview fragmentLiveReview = this.f18813a;
        Log.d(((BaseFragmentV2) fragmentLiveReview).TAG, "onSurfaceTextureAvailable : " + surfaceTexture + ", size = " + i10 + "x" + i11, new Object[0]);
        Bitmap bitmap = fragmentLiveReview.f18795o0;
        if ((bitmap == null || bitmap.isRecycled()) ? false : true) {
            fragmentLiveReview.f18795o0.recycle();
            fragmentLiveReview.f18795o0 = null;
        }
        FragmentLiveReview.Gd(fragmentLiveReview);
        Z2.b(fragmentLiveReview.getDegree(), 0, fragmentLiveReview.getActivity());
        if (fragmentLiveReview.f18773c0 == 1) {
            fragmentLiveReview.b.g(fragmentLiveReview.f18772c, fragmentLiveReview.d, i10, i11, fragmentLiveReview.e, fragmentLiveReview.f18776f, fragmentLiveReview.getDegree(), surfaceTexture);
            l.u(CameraSchedulers.sMainThreadScheduler, new h(0, fragmentLiveReview, surfaceTexture));
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        FragmentLiveReview fragmentLiveReview = this.f18813a;
        Log.d(((BaseFragmentV2) fragmentLiveReview).TAG, "onSurfaceTextureDestroyed : " + surfaceTexture, new Object[0]);
        fragmentLiveReview.ah();
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    @JacocoForceIgnore
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        Log.d(((BaseFragmentV2) this.f18813a).TAG, "onSurfaceTextureAvailable : " + surfaceTexture + ", size = " + i10 + "x" + i11, new Object[0]);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        FragmentLiveReview fragmentLiveReview = this.f18813a;
        Bitmap bitmap = fragmentLiveReview.f18795o0;
        if (!((bitmap == null || bitmap.isRecycled()) ? false : true)) {
            Log.d(((BaseFragmentV2) fragmentLiveReview).TAG, "capture cover.", new Object[0]);
            Bitmap bitmap2 = fragmentLiveReview.f18791m0.getBitmap();
            fragmentLiveReview.f18795o0 = bitmap2;
            fragmentLiveReview.f18793n0.setImageBitmap(bitmap2);
            if (C3290b.U()) {
                fragmentLiveReview.f18780h.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            }
        }
        int i10 = fragmentLiveReview.f18773c0;
        if (i10 == 2 || i10 == 5) {
            fragmentLiveReview.yh(3);
        } else if (i10 == 10) {
            fragmentLiveReview.Yf(false);
        }
    }
}
