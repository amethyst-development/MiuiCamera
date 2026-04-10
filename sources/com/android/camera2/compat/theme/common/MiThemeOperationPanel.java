package com.android.camera2.compat.theme.common;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.android.camera.R;
import com.android.camera.data.data.w;
import com.android.camera.fragment.EffectItemAdapter;
import com.android.camera.fragment.EffectItemPadding;
import com.android.camera.fragment.beauty.MakeupSingleCheckAdapter;
import com.android.camera.ui.NoScrollViewPager;
import java.util.List;
import miuix.animation.base.AnimConfig;

/* JADX INFO: loaded from: classes2.dex */
public class MiThemeOperationPanel implements MiThemeOperationPanelInterface {
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public void FilterOutRectPosition(Context context, Rect rect, int i10, int i11, int i12, boolean z4, int i13) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public void LightingOutRectPosition(Context context, Rect rect, int i10, int i11, boolean z4, int i12) {
        if (z4) {
            rect.set(i11, i11, i10 == 0 ? i11 : 0, i11);
        } else {
            rect.set(i10 == 0 ? i11 : 0, i11, i11, i11);
        }
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public void WaterMarkOutRectPosition(Context context, Rect rect, int i10, int i11, int i12, boolean z4, int i13) {
        if (z4) {
            rect.set(i11, i12, i10 == 0 ? i11 : 0, i11);
        } else {
            rect.set(i10 == 0 ? i11 : 0, i12, i11, i11);
        }
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public void adjustMakeupsItem(View view, Context context, boolean z4) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public void beautyOutRectLaptopPosition(Context context, Rect rect, int i10, int i11, int i12, boolean z4, int i13) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public void beautyOutRectPosition(Context context, Rect rect, int i10, int i11, int i12, boolean z4, int i13) {
        if (z4) {
            rect.set(i11, 0, i10 == 0 ? i12 + i11 : 0, 0);
        } else {
            rect.set(i10 == 0 ? i12 + i11 : 0, 0, i11, 0);
        }
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public void correctionSelectView(View view, boolean z4) {
        r5.c.g(view, z4);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public void functionOutRectLaptopPosition(Context context, Rect rect, int i10, int i11, int i12, boolean z4, int i13) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public void functionOutRectPosition(Context context, Rect rect, int i10, int i11, int i12, boolean z4, int i13) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getAmbilightLayout() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getAmbilightPanelLayout() {
        return R.layout.e9o;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getBeautyFxMakeupString(int i10) {
        return i10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getBeautyMoPrString(int i10) {
        return i10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getBeautyPanelLaptopPadding(Context context) {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getBeautyPanelpadding(Context context) {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getBeautySmTextureString(int i10) {
        return i10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getCalculateLP(Context context, String str) {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getDownLoadFinishResource() {
        return R.raw.resource_anim_finish;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getDownLoadImageResource() {
        return R.drawable.ic_vector_download;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getEffectFilterItemSelectorLayout() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public EffectItemAdapter getEffectItemAdapter(Context context, com.android.camera.data.data.c cVar, boolean z4) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public EffectItemPadding getEffectItemPadding(Context context) {
        return new EffectItemPadding(context);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getMakeUpAndFilterPanelMarginBottom(Context context, int i10) {
        return i10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public MakeupSingleCheckAdapter getMakeupSingleCheckAdapter(Context context, List<w> list, int i10, int i11) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getModeDrawableRes(Context context, int i10) {
        return i10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getNormalRoundViewColor() {
        return Y.d.f10231c.a(R.color.mode_icon_bg, true);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public AnimConfig getPanelAnimate() {
        return new AnimConfig().setEase(-2, 0.9f, 0.3f);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getPanelIndicatorInnerRadius(Context context) {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getPanelIndicatorOuterRadius(Context context) {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getPanelMarginStart(Context context) {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getPanelpadding(Context context) {
        return context.getResources().getDimensionPixelSize(R.dimen.bco);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getVVAndFilmGalleryItemLayout() {
        return R.layout.ee8;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getVVAndFilmGalleryItemLayoutId() {
        return R.id.vv_gallery_item_root;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getVVGalleryPanelLayout() {
        return R.layout.ee6;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public int getWarterRecyclerviewItemLayout() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public void setWatermarkHeightMargin(Context context, NoScrollViewPager noScrollViewPager) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPanelInterface
    public void setWatermarkMarginBottom(Context context, NoScrollViewPager noScrollViewPager) {
    }
}
