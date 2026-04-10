package com.android.camera.fragment;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.ui.CameraSnapView;
import l5.C2882b;
import s0.C3290b;

/* JADX INFO: renamed from: com.android.camera.fragment.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1504h {
    public static void a(ImageView imageView) {
        boolean zH = Y.a.f10219f.h();
        Y.d.f10231c.f(imageView, zH ? R.color.color_333333 : R.color.white, zH);
    }

    public static void b(CameraSnapView cameraSnapView, LottieAnimationView lottieAnimationView) {
        if (cameraSnapView == null || lottieAnimationView == null) {
            return;
        }
        if (cameraSnapView.getCameraSnapAnimateDrawable() != null) {
            C2882b cameraSnapAnimateDrawable = cameraSnapView.getCameraSnapAnimateDrawable();
            cameraSnapAnimateDrawable.f23658f.e = 8;
            cameraSnapAnimateDrawable.invalidateSelf();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lottieAnimationView.getLayoutParams();
        int iMin = ((int) (Math.min(cameraSnapView.getLayoutParams().width, cameraSnapView.getLayoutParams().height) * 0.735f)) + 4;
        marginLayoutParams.width = iMin;
        marginLayoutParams.height = iMin;
        lottieAnimationView.setScale(1.0f);
        lottieAnimationView.setScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    public static Drawable c(CameraSnapView cameraSnapView, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int iMin = ((int) (Math.min(cameraSnapView.getLayoutParams().width, cameraSnapView.getLayoutParams().height) * 0.735f)) + 4;
        marginLayoutParams.width = iMin;
        marginLayoutParams.height = iMin;
        return Y.a.f10219f.h() ? view.getContext().getDrawable(R.drawable.post_process_progress_gray_cv_light) : view.getContext().getDrawable(R.drawable.post_process_progress_gray_cv);
    }

    public static Drawable d(int i10, Context context, int i11) {
        if (i11 == -1) {
            return context.getDrawable(i10);
        }
        Drawable drawable = context.getResources().getDrawable(i10, null);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        if (Y.a.f10219f.h()) {
            return drawable;
        }
        Drawable drawable2 = context.getResources().getDrawable(i11, null);
        drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
        return new LayerDrawable(new Drawable[]{drawable2, drawable});
    }

    public static int e(boolean z4, boolean z7) {
        return z7 ? C3290b.Y() ? R.drawable.bg_thumbnail_background_second_screen_light : R.drawable.bg_thumbnail_background_cv_light : z4 ? C3290b.Y() ? R.drawable.bg_thumbnail_background_second_screen_half : R.drawable.bg_thumbnail_background_half_cv : C3290b.Y() ? R.drawable.bg_thumbnail_background_second_screen_full : R.drawable.bg_thumbnail_background_full_cv;
    }

    public static void f(boolean z4, View... viewArr) {
        boolean zL = Y.a.f10219f.l();
        int i10 = z4 ? R.color.halfscreen_prime_cv : R.color.fullscreen_prime_cv;
        int iE = e(z4, zL);
        for (View view : viewArr) {
            Y.d.f10231c.c(view, iE, i10, zL);
        }
    }
}
