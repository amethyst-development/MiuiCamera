package com.android.camera2.compat.theme.common;

import M.i;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.DrawableRes;
import b0.W0;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.fragment.dialog.DetailWorkSpaceDialogFragment;
import com.android.camera.fragment.fastmotion.FragmentFastMotionPro;
import com.android.camera.fragment.manually.adapter.ExtraRecyclerViewAdapter;
import com.android.camera.fragment.manually.adapter.ManuallyAdapter;
import com.android.camera.fragment.manually.adapter.ManuallyConfigAdapter;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.ActivateColorImageView;
import com.android.camera.ui.ActivateImageView;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceAdapter;
import com.android.camera2.compat.theme.custom.mm.manually.FragmentManualPictureStyleNewCustom;
import com.android.camera2.compat.theme.custom.mm.manually.FragmentManualWorkspace;
import com.android.camera2.compat.theme.custom.mm.manually.ManualWorkspaceAdapter;
import com.android.camera2.compat.theme.custom.mm.manually.ManualWorkspaceItem;
import com.android.camera2.compat.theme.custom.mm.manually.adapter.PictureStyleTextAdapter;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import i2.C2751g;
import i2.InterfaceC2752h;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface MiThemeOperationManualInterface {
    @DrawableRes
    default int getAutoBackgroundResDrawable(int i10) {
        return 0;
    }

    default ActivateImageView getAutoImageView(Context context) {
        ActivateColorImageView activateColorImageView = new ActivateColorImageView(context);
        i.n(activateColorImageView);
        return activateColorImageView;
    }

    default Drawable getAutoResDrawable(Context context, int i10) {
        return null;
    }

    default ExtraRecyclerViewAdapter getCinemastExtraRecyclerViewAdapter(BaseFragment baseFragment, com.android.camera.data.data.c cVar, int i10, InterfaceC2752h interfaceC2752h, int i11, int i12) {
        return new ExtraRecyclerViewAdapter(baseFragment, cVar, i10, interfaceC2752h, i11, i12);
    }

    default ManuallyAdapter getCinemastManuallyAdapter(int i10, View.OnClickListener onClickListener, List<com.android.camera.data.data.c> list, int i11, float f10) {
        return null;
    }

    default List<com.android.camera.data.data.d> getComponentManuallyDualLensItems(int i10) {
        return new ArrayList();
    }

    @DrawableRes
    default int getCvTypeRes(int i10) {
        return i10;
    }

    default String getDetailWorkSpaceDialogFragment() {
        return DetailWorkSpaceDialogFragment.class.getName();
    }

    default ExtraRecyclerViewAdapter getExtraRecyclerViewAdapter(BaseFragment baseFragment, com.android.camera.data.data.c cVar, int i10, InterfaceC2752h interfaceC2752h, int i11, int i12) {
        return new ExtraRecyclerViewAdapter(baseFragment, cVar, i10, interfaceC2752h, i11, i12);
    }

    default int getFastMotionExtraBottom(View view) {
        return 0;
    }

    default BaseFragmentV2 getFastMotionFragment() {
        return new FragmentFastMotionPro();
    }

    default int getFastmotionExtraHeight(View view) {
        return view.getResources().getDimensionPixelSize(R.dimen.e23);
    }

    default int getIconResDrawable(String str) {
        return -1;
    }

    default int getIconShadowResDrawable(String str) {
        return -1;
    }

    default int getManualSecondItemLayout() {
        return R.layout.egi;
    }

    default BaseWorkspaceAdapter<ManualWorkspaceItem> getManualWorkSpaceAdapter(Activity activity, int i10, List<ManualWorkspaceItem> list, View.OnClickListener onClickListener) {
        return new ManualWorkspaceAdapter(activity, i10, list, onClickListener);
    }

    default ManuallyAdapter getManuallyAdapter(int i10, View.OnClickListener onClickListener, List<com.android.camera.data.data.c> list, int i11) {
        return null;
    }

    default ManuallyConfigAdapter getManuallyConfigAdapter(int i10, View.OnClickListener onClickListener, List<C2751g> list) {
        return new ManuallyConfigAdapter(i10, onClickListener, list);
    }

    BaseViewPagerFragment getManuallyFragment();

    default String getManuallyValue(com.android.camera.data.data.c cVar, View view, int i10) {
        if (!cVar.mIsDisplayStringFromResourceId) {
            return cVar.getValueDisplayStringNotFromResource(i10);
        }
        int valueDisplayString = cVar.getValueDisplayString(i10);
        if (valueDisplayString == -1) {
            return null;
        }
        return view.getResources().getString(valueDisplayString);
    }

    default int getMaskCoverLayoutColor() {
        return R.color.recom_top_tip_bg_color;
    }

    default BaseViewPagerFragment getPictureStyleFragment() {
        return new FragmentManualPictureStyleNewCustom();
    }

    default String getPictureStyleFragmentByName() {
        return FragmentManualPictureStyleNewCustom.class.getName();
    }

    default int getPictureStyleLayout() {
        return R.layout.ecu;
    }

    @DrawableRes
    default int getPictureStyleRes(int i10) {
        return i10;
    }

    default PictureStyleTextAdapter getPictureStyleTextAdapter(Context context, int i10, List<com.android.camera.data.data.d> list, Map<String, com.android.camera.data.data.c> map, View.OnClickListener onClickListener, boolean z4) {
        return new PictureStyleTextAdapter(context, i10, list, map, onClickListener, z4);
    }

    @DrawableRes
    default int getProRightBackgroundDrawable() {
        return 0;
    }

    @DrawableRes
    default int getSoftlightAutoButtonDrawable(boolean z4) {
        return -1;
    }

    @DrawableRes
    default int getUgceOperationRes(int i10) {
        return i10;
    }

    @DrawableRes
    default int getValueSelectedDrawable(com.android.camera.data.data.c cVar, int i10) {
        return -1;
    }

    default int getValueSelectedShadowDrawable(com.android.camera.data.data.c cVar, int i10) {
        return -1;
    }

    @DrawableRes
    default int getVideoBokeButtonDrawable(boolean z4, Context context) {
        return 0;
    }

    @DrawableRes
    default int getWorkSpaceDetailLayoutBg(int i10) {
        return i10;
    }

    @DrawableRes
    default int getWorkSpaceDetailZoom() {
        return 0;
    }

    default BaseViewPagerFragment getWorkSpaceFragment() {
        return new FragmentManualWorkspace();
    }

    @DrawableRes
    default int getWorkSpaceItemBg(int i10) {
        return i10;
    }

    default int getWorkSpaceOperationItemLayout() {
        return R.layout.ecz;
    }

    default int getWorkSpacemanualItemLayout() {
        return R.layout.eeq;
    }

    default void initManuallyDataListAperture(List<com.android.camera.data.data.c> list, W0 w02) {
    }

    default void initManuallyDataListDualLens(List<com.android.camera.data.data.c> list, W0 w02, boolean z4) {
    }

    default void initManuallyDataListVideoFps(List<com.android.camera.data.data.c> list, W0 w02, int i10, boolean z4) {
    }

    default void initManuallyDataListVideoQuality(List<com.android.camera.data.data.c> list, W0 w02, int i10, boolean z4) {
    }

    default boolean isCustomMM() {
        return false;
    }

    default void setHistogramLayoutParams(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = view.getResources().getDimensionPixelSize(R.dimen.c0a);
        layoutParams.height = view.getResources().getDimensionPixelSize(R.dimen.c09);
        view.setLayoutParams(layoutParams);
        view.setBackgroundResource(R.drawable.shape_round_corner_histogram);
    }

    default void setVideoBokehButtonPadding(LinearLayout linearLayout, int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams();
        marginLayoutParams.leftMargin = linearLayout.getResources().getDimensionPixelSize(R.dimen.cc8);
        marginLayoutParams.bottomMargin = 0;
        linearLayout.setLayoutParams(marginLayoutParams);
    }

    default void setVideoBokehZoomViewPadding(AbstractC1571c abstractC1571c) {
        abstractC1571c.setPadding(abstractC1571c.getResources().getDimensionPixelSize(R.dimen.cc7), 0, abstractC1571c.getResources().getDimensionPixelSize(R.dimen.cc7), 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) abstractC1571c.getLayoutParams();
        marginLayoutParams.bottomMargin = 0;
        abstractC1571c.setLayoutParams(marginLayoutParams);
    }

    default boolean supportLCDetail() {
        return false;
    }

    default void updateManuallyLocation(View view, boolean z4, int i10) {
    }

    default void updateMaskCover(int i10) {
    }
}
