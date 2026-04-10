package com.android.camera2.compat.theme.common;

import M.i;
import V1.D;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.ui.CameraSnapView;
import f0.u0;
import f0.v0;
import l5.C2882b;
import l5.G;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class MiThemeOperationBottom implements MiThemeOperationBottomInterface {
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void adjustProgress(int i10, CameraSnapView cameraSnapView, LottieAnimationView lottieAnimationView) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public Drawable adjustProgressAndGetDrawable(int i10, CameraSnapView cameraSnapView, View view) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void adjustSnapAndPreViewNext(boolean z4, CameraSnapView cameraSnapView, ImageView imageView) {
        cameraSnapView.c();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean adjustThumbBg(Context context, ImageView imageView) {
        return false;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean adjustThumbLoading(Context context, ProgressBar progressBar) {
        return false;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void alignSnapBottomByIntent(Context context, int i10, View... viewArr) {
        for (View view : viewArr) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams.gravity = 17;
            layoutParams.topMargin = i10 - (layoutParams.height / 8);
            layoutParams.bottomMargin = 0;
        }
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void alignSnapLeftByDefault(Context context, View... viewArr) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void alignSnapRightByDefault(Context context, View... viewArr) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void alignSnapTopByIntent(Context context, int i10, View... viewArr) {
        for (View view : viewArr) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams.gravity = 17;
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = i10 - (layoutParams.height / 8);
        }
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean customModify() {
        return false;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean fitThumbnailLayout(Context context, CardView cardView, boolean z4) {
        return false;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public int getAlignMargin(Context context) {
        return context.getResources().getDimensionPixelSize(R.dimen.bec);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public float getAlphaFrom(View view) {
        return 1.0f;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public int getBeautyLensIcon(String str, int i10) {
        return i10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public int getBottomResOverlay(int i10) {
        return i10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public float getScaleRatioFrom(View view) {
        return 1.0f;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public float getScaleRatioTo(View view) {
        if (view.getTag().equals(3)) {
            return 1.0f;
        }
        if (!C3290b.b()) {
            return 1.4923077f;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        return C3593b.T() ? 1.3846154f : 1.4923077f;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public float getScaleSize(float f10) {
        return f10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public float getTransFrom(View view, boolean z4) {
        return 0.0f;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public float getTransTo(View view, boolean z4) {
        if (C3290b.b()) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                return ((-view.getHeight()) * 5) / 26.0f;
            }
        }
        int width = view.getWidth();
        if (z4) {
            width = -width;
        }
        return (width * 16) / 65.0f;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public int getViewBackgroundColor(boolean z4, int i10, int i11) {
        return z4 ? i10 : i11;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public int getViewBackgroundIconRes(boolean z4, int i10, int i11) {
        return z4 ? i10 : i11;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean handleIntoPattern(v0 v0Var, C2882b c2882b) {
        return false;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean handleLongExposeCaptureCompleted(U1.b bVar, C2882b c2882b) {
        return false;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean handlePrepareRecording(U1.b bVar, C2882b c2882b) {
        return false;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean handleScaleDown(int i10, C2882b c2882b) {
        return false;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean handleScaleUp(int i10, C2882b c2882b) {
        return false;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean handleStartRecording(U1.b bVar, C2882b c2882b) {
        return false;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean handleStopRecording(U1.b bVar, C2882b c2882b) {
        return false;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    @JacocoIgnore(ignore = false, key = "supportSuspendShutter", type = 0)
    public boolean handleSuspendShutterIntoPattern(v0 v0Var, G g2) {
        return false;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    @JacocoIgnore(ignore = false, key = "supportSuspendShutter", type = 0)
    public boolean handleSuspendShutterScaleDown(G g2) {
        return false;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean handleThemeChanged(boolean z4, v0 v0Var, C2882b c2882b) {
        return false;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void handleTouch(View... viewArr) {
        i.m(viewArr);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean isNeedBackground(int i10) {
        return true;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean pickerNeedAnimation() {
        return false;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean pickerNeedBackGround(int i10, boolean z4) {
        return z4;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void playPickersAnimation(D d) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setBeautyIconBg(View view) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setDualVideoCancelView(Context context, ImageView imageView) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setDualVideoConfirmIV(Context context, ImageView imageView) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setDualVideoRectBtn(Rect rect) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setExitViewColor(ImageView imageView) {
        Y.d.f10231c.f(imageView, R.color.vector_picker, true);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setExitViewRecourseAndColor(Context context, ImageView imageView) {
        imageView.setImageResource(R.drawable.ic_vector_close_mimoji);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setMoreModePopUpIconColor(ImageView imageView) {
        Y.d.f10231c.f(imageView, R.color.more_menu_icon_bg, true);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setMoreModePopUpTextColor(TextView textView) {
        textView.setTextColor(Y.d.f10231c.a(R.color.text_normal, true));
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setNullBackground(ImageView... imageViewArr) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setPausePlaySwitchTarget(Boolean bool, LottieAnimationView lottieAnimationView) {
        lottieAnimationView.setScale(0.38f);
        if (Y.a.f10219f.b) {
            lottieAnimationView.setAnimation(bool.booleanValue() ? R.raw.switch_pause_play_cv_light : R.raw.switch_play_pause_cv_light);
        } else {
            lottieAnimationView.setAnimation(bool.booleanValue() ? R.raw.switch_pause_play_cv : R.raw.switch_play_pause_cv);
        }
        lottieAnimationView.setProgress(1.0f);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setPickersAnimation(LottieAnimationView lottieAnimationView) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setPickersSwitchCameraColor(LottieAnimationView lottieAnimationView) {
        lottieAnimationView.setColorFilter(Y.d.f10231c.a(R.color.vector_picker, true));
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setTextShadow(TextView textView) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void updateTipNightLayout(View view, boolean z4) {
        ImageView imageView = (ImageView) view.findViewById(R.id.tip_image);
        TextView textView = (TextView) view.findViewById(R.id.tip_text);
        imageView.setImageResource(R.drawable.ic_vector_night_tip);
        imageView.clearColorFilter();
        textView.setTextColor(z4 ? o.x() : -1);
        imageView.setColorFilter(z4 ? o.x() : -1);
        view.setBackgroundResource(((u0) Z.a.i().v(u0.class)).b.e() ? R.drawable.square_module_bg_beautylens_indicator_no_stroke : R.drawable.bg_beautylens_indicator_no_stroke);
    }
}
