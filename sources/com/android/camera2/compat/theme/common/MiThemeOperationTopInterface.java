package com.android.camera2.compat.theme.common;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import c1.n;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface MiThemeOperationTopInterface {
    default List<r2.g> getAIWaterModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    String getAdditionalTagValue();

    int getAiArrays();

    int getAiDetectAnim();

    long getAlphaDuaration();

    default List<r2.g> getAmbilightModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    default List<r2.g> getCaptureModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    default List<r2.g> getCinemasterModeTopConfigItems(int i10, int i11, n nVar) {
        return new ArrayList();
    }

    int getCinematicAnim();

    default List<r2.g> getCloneModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    default List<r2.g> getDefaultTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    default List<r2.g> getDocModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    default List<r2.g> getDreamModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    default List<r2.g> getDualCamModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    long getDuration();

    default List<r2.g> getFastMotionModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    default List<r2.g> getFilmDollyZoomModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    int getHdrHaloOffAnim();

    int getHdrHaloOnAnim();

    int getHdrOffAnim();

    int getHdrOnAnim();

    int getHdrVideoOnAnim();

    default List<r2.g> getIDCardModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    default List<r2.g> getLongExpModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    int getMacroAnim();

    default int getMainTopBarStyle() {
        return 0;
    }

    default List<r2.g> getMiLiveModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    default List<r2.g> getMimojiModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    int getModeTintColor();

    default List<r2.g> getMoreModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    default List<r2.g> getMoreVVModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    default List<r2.g> getMoreVlogProModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    int getMotionPhotoAnim();

    default List<r2.g> getNightModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    default List<r2.g> getNightVideoModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    default List<r2.g> getPanorama3ModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    int getPanoramaTintColor();

    default List<r2.g> getPixelModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    int getPortraitAnim();

    default List<r2.g> getPortraitModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    int getPortraitRepairOffAnim();

    int getPortraitRepairOnAnim();

    default List<r2.g> getProModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    default List<r2.g> getProVideoModeTopConfigItems(int i10, int i11, n nVar) {
        return new ArrayList();
    }

    default int getSecondTopBarStyle() {
        return 1;
    }

    int getShineAnim();

    default List<r2.g> getSlowMotionModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    default List<r2.g> getSlowShutterModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    default List<r2.g> getStreetModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    default List<r2.g> getSuperMoonModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    TimeInterpolator getTagExpandInterpolator();

    TimeInterpolator getTagHideInterpolator();

    default List<r2.g> getTimeFreezeModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    int getTopConfigColor();

    int getTopConfigRes(int i10);

    int getTopConfigRes(Context context, int i10);

    void getTopConfigTint(View view);

    TimeInterpolator getTopInterpolator();

    int getTopMargin(Context context);

    int getTopTintColor();

    int getUseGuideBackMarginEnd(Context context);

    void getVibrator(Context context);

    default List<r2.g> getVideoModeTopConfigItems(int i10, int i11, n nVar) {
        return new ArrayList();
    }

    long getVideoTagExpandDuration();

    float getVideoTagPointFValue(PointF pointF);

    int getVideoTagSize(Context context);

    default List<r2.g> getVlogModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    default List<r2.g> getVlogProModeTopConfigItems(int i10, int i11) {
        return new ArrayList();
    }

    int getZoomMapEisResource();

    default boolean isSupportedTopEditor() {
        return false;
    }

    void setTopColorAnimator(View view, long j10, int i10, int i11);

    void setVideoTagCountLayout(Context context, ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11);

    void setVideoTagLayout(Context context, View view, ImageView imageView, TextView textView);
}
