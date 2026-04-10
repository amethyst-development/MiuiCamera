package com.android.camera2.compat.theme.common;

import A.C0580j3;
import M.i;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.mode.FragmentMoreModeBase;
import com.android.camera.fragment.mode.more.BaseEditCommonModeAdapter;
import com.android.camera.fragment.mode.more.DragMoreModeRecycleView;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.ui.DragLayout;
import com.android.camera.ui.PopupMenuLayout;
import com.android.camera.ui.StrokeAdaptiveTextView;
import java.util.List;
import k2.InterfaceC2832e;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public interface MiThemeOperationTabIf {
    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ TextView lambda$getMenuItemCreator$0(Context context, ViewGroup viewGroup, boolean z4) {
        return (TextView) LayoutInflater.from(context).inflate(R.layout.e7_, viewGroup, false);
    }

    BaseEditCommonModeAdapter getAdapter(List<com.android.camera.data.data.d> list, FragmentMoreModeBase fragmentMoreModeBase, boolean z4);

    float getDragCommonModeBgHeight(Context context, float f10, float f11);

    default DragLayout.b getDragConfig(Context context) {
        return new DragLayout.b(context);
    }

    Paint getDragFloatViewBackgroundPaint(boolean z4);

    float getDragTextBottomMargin(Context context, float f10, float f11);

    int getFragmentModeSelectedLayout();

    RecyclerView.ItemDecoration getItemDecoration(Context context, InterfaceC2832e interfaceC2832e);

    default FragmentBottomMenuBase.a getMenuItemCreator(Context context) {
        return new C0580j3(context, 6);
    }

    default int getModeDrawableRes(Context context, int i10) {
        return i10;
    }

    default int getModeItemHeight(Context context) {
        return context.getResources().getDimensionPixelSize(R.dimen.cun);
    }

    float getModeItemTextAlpha();

    default int getModeItemWidth(Context context) {
        return context.getResources().getDimensionPixelSize(R.dimen.cuq);
    }

    default int getMoreItemBottomMargin(Context context) {
        return getModeItemHeight(context) - getModeItemWidth(context);
    }

    default boolean getMoreModeDefaultStyleIsNew() {
        return false;
    }

    default int getMoreModeEditIconResource(Context context, int i10) {
        return i10;
    }

    @JacocoForceIgnore
    default int getMoreModeNormalHorMargin(Context context) {
        return context.getResources().getDimensionPixelSize(R.dimen.cus);
    }

    @JacocoForceIgnore
    default int getMoreModePopupHorMargin(Context context) {
        return context.getResources().getDimensionPixelSize(R.dimen.cur);
    }

    default int getMoreModeTabMarginVer(Context context, int i10, int i11) {
        return context.getResources().getDimensionPixelSize(R.dimen.cuo) - context.getResources().getDimensionPixelSize(R.dimen.cuq);
    }

    default int getMoreModeTabRow() {
        return 4;
    }

    default int getMoreModeTabTopPadding(Context context, int i10, boolean z4) {
        return 0;
    }

    default int getNewModeDrawableRes(Context context, int i10) {
        return i10;
    }

    default int getNewMoreModeTabRow() {
        return 4;
    }

    default int getNewStyleMoreModeTabMarginVer(Context context, int i10, int i11) {
        return context.getResources().getDimensionPixelSize(R.dimen.cup);
    }

    default DragLayout.c getPopupMenuDragListener(PopupMenuLayout popupMenuLayout) {
        return popupMenuLayout;
    }

    int getResId(int i10);

    default ValueAnimator getRotationAnim(int i10, int i11) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i10, i11);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.removeAllUpdateListeners();
        return valueAnimatorOfInt;
    }

    void onDragProgress(DragMoreModeRecycleView dragMoreModeRecycleView, int i10, boolean z4, boolean z7);

    default void onModeEnter(RecyclerView recyclerView) {
    }

    default void popupMoreMode(float f10, float f11, float f12, i.c cVar) {
    }

    void reInitViewBackground(FrameLayout frameLayout, int i10, TextView textView);

    default boolean supportCustomColorTint() {
        return true;
    }

    default void updateMenuLayout(View view, View view2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = C3290b.s() + view2.getResources().getDimensionPixelSize(R.dimen.bbw);
        view.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
        layoutParams2.height = Math.round(C3290b.h() * 0.3f);
        view2.setLayoutParams(layoutParams2);
    }

    void updateTextState(boolean z4, boolean z7, boolean z10, StrokeAdaptiveTextView strokeAdaptiveTextView);
}
