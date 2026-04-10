package com.android.camera2.compat.theme.common;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.android.camera.data.data.w;
import com.android.camera.fragment.O;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.fragment.beauty.MakeupSingleCheckAdapter;
import com.android.camera.fragment.beauty.z;
import com.android.camera.fragment.dialog.BaseDialogFragment;
import com.android.camera.fragment.diraudio.DirectionAudioItemAdapter;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase;
import com.android.camera.ui.ColorImageView;
import com.android.camera2.compat.theme.custom.cv.cvlens.CvLensAdapter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH&J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\rH&J\u0018\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\rH&J.\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u001cH&J\u0018\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H&J\b\u0010$\u001a\u00020\u0018H&J@\u0010%\u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\u00122\n\u0010&\u001a\u0006\u0012\u0002\b\u00030'2\u0006\u0010(\u001a\u00020\u00182\n\u0010)\u001a\u00060*R\u00020+2\u0006\u0010,\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u001fH&J\b\u0010.\u001a\u00020\u0018H&J\u0018\u0010/\u001a\u0012\u0012\u0004\u0012\u00020100j\b\u0012\u0004\u0012\u000201`2H&J\u0018\u00103\u001a\u0012\u0012\u0004\u0012\u00020100j\b\u0012\u0004\u0012\u000201`2H&J\u0012\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u00020\u001fH&J\u0018\u00107\u001a\u00020!2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u001fH&J\b\u0010;\u001a\u00020\u0018H&J\b\u0010<\u001a\u00020\u0018H&¨\u0006=À\u0006\u0003"}, d2 = {"Lcom/android/camera2/compat/theme/common/MiThemeOperationPopUpNewStyleInterface;", "", "getPanelItemStyle", "Lcom/android/camera/fragment/beauty/PanelItemStyle;", "initEffectNameItemView", "Lcom/android/camera/fragment/IEffectNameItemView;", "itemView", "Landroid/view/View;", "getCvLensBottomMenu", "Lcom/android/camera/fragment/modeselector/menu/FragmentBottomMenuBase;", "itemCreator", "Lcom/android/camera/fragment/modeselector/menu/FragmentBottomMenuBase$ItemCreator;", "data", "Lcom/android/camera/data/data/ComponentData;", "getShineBottomMenu", "getCVLensAdapter", "Lcom/android/camera2/compat/theme/custom/cv/cvlens/CvLensAdapter;", "context", "Landroid/content/Context;", "componentData", "getCinematicFlareAdapter", "getDirectionAudioAdapter", "Lcom/android/camera/fragment/diraudio/DirectionAudioItemAdapter;", "selectIndex", "", "", "Lcom/android/camera/data/data/ComponentDataItem;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/android/camera/fragment/beauty/BaseImageTextAdapter$OnItemSelectListener;", "getMakeupTextColorForSelection", "isItemSelected", "", "applyTintFilter", "", "colorImageView", "Lcom/android/camera/ui/ColorImageView;", "getBeautyProcessRingTag", "setDataView", "item", "Lcom/android/camera/data/data/TypeItem;", "position", "viewHolder", "Lcom/android/camera/fragment/beauty/MakeupSingleCheckAdapter$SingleCheckViewHolder;", "Lcom/android/camera/fragment/beauty/MakeupSingleCheckAdapter;", "isSelected", "isAIOrNone", "getButtonsBg", "getBackBeautyFilterInfo", "Ljava/util/ArrayList;", "Lcom/android/camera/effect/FilterInfo;", "Lkotlin/collections/ArrayList;", "getVideoCustomBackFilterInfo", "getLcLooksDescFragment", "Lcom/android/camera/fragment/dialog/BaseDialogFragment;", "isFilter", "setPrompterPaintDrawable", "mPaintDrawable", "Landroid/graphics/drawable/GradientDrawable;", "changeColor", "getBeautyNeDrawable", "getBeautyAIDrawable", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MiThemeOperationPopUpNewStyleInterface {
    void applyTintFilter(ColorImageView colorImageView);

    ArrayList<P0.d> getBackBeautyFilterInfo();

    int getBeautyAIDrawable();

    int getBeautyNeDrawable();

    int getBeautyProcessRingTag();

    int getButtonsBg();

    CvLensAdapter getCVLensAdapter(Context context, com.android.camera.data.data.c cVar);

    CvLensAdapter getCinematicFlareAdapter(Context context, com.android.camera.data.data.c cVar);

    FragmentBottomMenuBase getCvLensBottomMenu(FragmentBottomMenuBase.a aVar, com.android.camera.data.data.c cVar);

    DirectionAudioItemAdapter getDirectionAudioAdapter(Context context, int i10, List<? extends com.android.camera.data.data.d> list, BaseImageTextAdapter.a aVar);

    BaseDialogFragment getLcLooksDescFragment(boolean isFilter);

    int getMakeupTextColorForSelection(Context context, boolean isItemSelected);

    z getPanelItemStyle();

    FragmentBottomMenuBase getShineBottomMenu(FragmentBottomMenuBase.a aVar);

    ArrayList<P0.d> getVideoCustomBackFilterInfo();

    O initEffectNameItemView(View view);

    void setDataView(Context context, w<?> wVar, int i10, MakeupSingleCheckAdapter.SingleCheckViewHolder singleCheckViewHolder, boolean z4, boolean z7);

    void setPrompterPaintDrawable(GradientDrawable mPaintDrawable, boolean changeColor);
}
