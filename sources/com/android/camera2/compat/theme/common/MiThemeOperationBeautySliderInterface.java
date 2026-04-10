package com.android.camera2.compat.theme.common;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.android.camera.fragment.beauty.BaseBeautyMakeupFragment;
import com.android.camera.fragment.beauty.BeautySmoothLevelFragment;
import com.android.camera.fragment.beauty.VideoBokehLevelFragment;
import com.android.camera.ui.AbstractC1571c;
import i2.InterfaceC2753i;
import java.util.ArrayList;
import java.util.List;
import p2.g;

/* JADX INFO: loaded from: classes2.dex */
public interface MiThemeOperationBeautySliderInterface {
    ViewGroup.LayoutParams adjustItemWidthHeight(View view, Context context, boolean z4, boolean z7);

    ViewGroup.LayoutParams adjustKaleImageViewWidthHeight(View view, Context context);

    ViewGroup.LayoutParams adjustKaleRoundViewWidthHeight(View view, Context context);

    void adjustRecyclerViewWidthHeight(View view, Context context, boolean z4);

    g.a createFilter(int i10, int i11);

    BaseBeautyMakeupFragment getBeautyBodyFragment();

    BaseBeautyMakeupFragment getBeautyJsonParamsFragment(String str);

    BaseBeautyMakeupFragment getBeautyPortraitParamsFragment();

    BeautySmoothLevelFragment getBeautySmoothLevelFragment();

    AbstractC1571c getHorizontalZoomView(Context context);

    int getItemWidthMM(Context context);

    List<String> getLiveSpeedNumbers(Context context);

    BaseBeautyMakeupFragment getMakeupParamsFragment();

    BaseBeautyMakeupFragment getMiLiveParamsFragment();

    BaseBeautyMakeupFragment getMiNightParamsFragment();

    BaseBeautyMakeupFragment getRemodelingParamsFragment();

    int getSlideBottomHeight();

    int getSlideHeight(Context context);

    int getSlideMaskHeight();

    com.android.camera.fragment.manually.adapter.b getSliderAdapter(Context context, String str, InterfaceC2753i interfaceC2753i);

    BaseBeautyMakeupFragment getTemplateMakeupsFragment();

    BaseBeautyMakeupFragment getTsBeautyParamsFragment();

    AbstractC1571c getVerticalZoomView(Context context);

    VideoBokehLevelFragment getVideoBokehLevelFragment();

    AbstractC1571c getZoomView(Context context);

    List<com.android.camera.data.data.d> initKaleidoscopeItems();

    void initSlideFNumberViewPro(com.android.camera.fragment.manually.adapter.b bVar, AbstractC1571c abstractC1571c);

    ArrayList<P0.d> initVideoMasterFilterInfoBack(ArrayList<P0.d> arrayList);

    ArrayList<P0.d> initVideoMasterFilterInfoFront(ArrayList<P0.d> arrayList);

    boolean isMmVersion();
}
