package com.android.camera2.compat.theme.common;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import com.android.camera.R;
import com.android.camera.data.data.w;
import com.android.camera.fragment.EffectItemAdapter;
import com.android.camera.fragment.EffectItemPadding;
import com.android.camera.fragment.beauty.MakeupSingleCheckAdapter;
import com.android.camera.ui.NoScrollViewPager;
import d2.j;
import i2.InterfaceC2753i;
import java.util.List;
import miuix.animation.base.AnimConfig;

/* JADX INFO: loaded from: classes2.dex */
public interface MiThemeOperationPanelInterface {
    void FilterOutRectPosition(Context context, Rect rect, int i10, int i11, int i12, boolean z4, int i13);

    void LightingOutRectPosition(Context context, Rect rect, int i10, int i11, boolean z4, int i12);

    void WaterMarkOutRectPosition(Context context, Rect rect, int i10, int i11, int i12, boolean z4, int i13);

    void adjustMakeupsItem(View view, Context context, boolean z4);

    default boolean alignMasterFilterBottom(View view, int i10) {
        return false;
    }

    default void applyIndicatorButton(ImageView imageView, @DrawableRes int i10) {
    }

    void beautyOutRectLaptopPosition(Context context, Rect rect, int i10, int i11, int i12, boolean z4, int i13);

    void beautyOutRectPosition(Context context, Rect rect, int i10, int i11, int i12, boolean z4, int i13);

    void correctionSelectView(View view, boolean z4);

    void functionOutRectLaptopPosition(Context context, Rect rect, int i10, int i11, int i12, boolean z4, int i13);

    void functionOutRectPosition(Context context, Rect rect, int i10, int i11, int i12, boolean z4, int i13);

    int getAmbilightLayout();

    int getAmbilightPanelLayout();

    int getBeautyFxMakeupString(int i10);

    int getBeautyMoPrString(int i10);

    int getBeautyPanelLaptopPadding(Context context);

    int getBeautyPanelpadding(Context context);

    int getBeautySmTextureString(int i10);

    default int getBottomTipsPanelMarginBottom(Context context, int i10) {
        return 0;
    }

    int getCalculateLP(Context context, String str);

    int getDownLoadFinishResource();

    int getDownLoadImageResource();

    int getEffectFilterItemSelectorLayout();

    EffectItemAdapter getEffectItemAdapter(Context context, com.android.camera.data.data.c cVar, boolean z4);

    EffectItemPadding getEffectItemPadding(Context context);

    @LayoutRes
    default int getFnumberSliderLayoutResId() {
        return R.layout.e9k;
    }

    default com.android.camera.fragment.manually.adapter.b getFnumberSlidingAdapter(Context context, String str, InterfaceC2753i interfaceC2753i, int i10) {
        return null;
    }

    int getMakeUpAndFilterPanelMarginBottom(Context context, int i10);

    MakeupSingleCheckAdapter getMakeupSingleCheckAdapter(Context context, List<w> list, int i10, int i11);

    int getModeDrawableRes(Context context, int i10);

    int getNormalRoundViewColor();

    AnimConfig getPanelAnimate();

    int getPanelIndicatorInnerRadius(Context context);

    int getPanelIndicatorOuterRadius(Context context);

    int getPanelMarginStart(Context context);

    int getPanelpadding(Context context);

    default d2.h getSliderStateContainer(Context context, LinearLayout linearLayout, int i10) {
        return new j(context, linearLayout, i10);
    }

    int getVVAndFilmGalleryItemLayout();

    int getVVAndFilmGalleryItemLayoutId();

    int getVVGalleryPanelLayout();

    int getWarterRecyclerviewItemLayout();

    void setWatermarkHeightMargin(Context context, NoScrollViewPager noScrollViewPager);

    void setWatermarkMarginBottom(Context context, NoScrollViewPager noScrollViewPager);
}
