package com.android.camera2.compat.theme.common;

import V1.D;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.fragment.clone.VideoViewHolder;
import com.android.camera.ui.CameraSnapView;
import f0.v0;
import h3.AbstractC2681a;
import java.util.Collections;
import java.util.List;
import l5.C2882b;
import l5.G;

/* JADX INFO: loaded from: classes2.dex */
public interface MiThemeOperationBottomInterface {
    default boolean addCustomInputDevices(SparseArray<AbstractC2681a> sparseArray) {
        return false;
    }

    default void adjustCompareLayout(Context context, View view) {
    }

    default void adjustMiLiveTintColor(ImageView imageView, ImageView imageView2, ImageView imageView3, Context context) {
    }

    void adjustProgress(int i10, CameraSnapView cameraSnapView, LottieAnimationView lottieAnimationView);

    Drawable adjustProgressAndGetDrawable(int i10, CameraSnapView cameraSnapView, View view);

    void adjustSnapAndPreViewNext(boolean z4, CameraSnapView cameraSnapView, ImageView imageView);

    boolean adjustThumbBg(Context context, ImageView imageView);

    boolean adjustThumbLoading(Context context, ProgressBar progressBar);

    default void alignSnapBottomByIntent(Context context, int i10, View... viewArr) {
    }

    void alignSnapLeftByDefault(Context context, View... viewArr);

    void alignSnapRightByDefault(Context context, View... viewArr);

    default void alignSnapTopByIntent(Context context, int i10, View... viewArr) {
    }

    boolean customModify();

    boolean fitThumbnailLayout(Context context, CardView cardView, boolean z4);

    int getAlignMargin(Context context);

    float getAlphaFrom(View view);

    default Interpolator getAnimationInterpolator() {
        return new Ui.g();
    }

    int getBeautyLensIcon(String str, int i10);

    int getBottomResOverlay(int i10);

    default int getCineBottomMarginGap() {
        return 0;
    }

    default List<r2.g> getCineConfigItems() {
        return Collections.emptyList();
    }

    default int getLeftMargin(Context context) {
        return 0;
    }

    float getScaleRatioFrom(View view);

    float getScaleRatioTo(View view);

    float getScaleSize(float f10);

    default int getSnapLeftDefaultMarginStart(Context context, int i10) {
        return context.getResources().getDimensionPixelSize(R.dimen.bec);
    }

    default int getStreetActiveBottomFragment() {
        return 2;
    }

    default int getStreetBottomDelegate() {
        return 43;
    }

    float getTransFrom(View view, boolean z4);

    float getTransTo(View view, boolean z4);

    default VideoViewHolder getVideoGuideViewHolder(View view) {
        return new VideoViewHolder(view);
    }

    default int getVideoGuideViewLayout() {
        return R.layout.e9s;
    }

    default int getVideoSwitcherDefaultMarginEnd(Context context, int i10) {
        return 0;
    }

    int getViewBackgroundColor(boolean z4, int i10, int i11);

    int getViewBackgroundIconRes(boolean z4, int i10, int i11);

    boolean handleIntoPattern(v0 v0Var, C2882b c2882b);

    boolean handleLongExposeCaptureCompleted(U1.b bVar, C2882b c2882b);

    boolean handlePrepareRecording(U1.b bVar, C2882b c2882b);

    boolean handleScaleDown(int i10, C2882b c2882b);

    boolean handleScaleUp(int i10, C2882b c2882b);

    boolean handleStartRecording(U1.b bVar, C2882b c2882b);

    boolean handleStopRecording(U1.b bVar, C2882b c2882b);

    boolean handleSuspendShutterIntoPattern(v0 v0Var, G g2);

    boolean handleSuspendShutterScaleDown(G g2);

    boolean handleThemeChanged(boolean z4, v0 v0Var, C2882b c2882b);

    void handleTouch(View... viewArr);

    default boolean isMMVersion() {
        return false;
    }

    boolean isNeedBackground(int i10);

    default boolean moveDownCamPicker4Mimoji() {
        return false;
    }

    boolean pickerNeedAnimation();

    boolean pickerNeedBackGround(int i10, boolean z4);

    void playPickersAnimation(D d);

    void setBeautyIconBg(View view);

    void setDualVideoCancelView(Context context, ImageView imageView);

    void setDualVideoConfirmIV(Context context, ImageView imageView);

    void setDualVideoRectBtn(Rect rect);

    default void setExitViewColor(ImageView imageView) {
    }

    default void setExitViewRecourseAndColor(Context context, ImageView imageView) {
    }

    default void setMoreModePopUpIconColor(ImageView imageView) {
    }

    default void setMoreModePopUpTextColor(TextView textView) {
    }

    void setNullBackground(ImageView... imageViewArr);

    default void setPausePlaySwitchTarget(Boolean bool, LottieAnimationView lottieAnimationView) {
    }

    void setPickersAnimation(LottieAnimationView lottieAnimationView);

    default void setPickersRecordReverseColor(LottieAnimationView lottieAnimationView) {
    }

    default void setPickersSwitchCameraColor(LottieAnimationView lottieAnimationView) {
    }

    void setTextShadow(TextView textView);

    void updateTipNightLayout(View view, boolean z4);
}
