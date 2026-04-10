package com.android.camera2.compat.theme.custom.mm.cinemaster;

import A.C0576j;
import A.C0579j2;
import A.C0587l0;
import A.C0592m0;
import A.C0598n1;
import A.C0611q;
import A.C0630u;
import A.C0635v;
import A.C0644w3;
import A.H2;
import A.J0;
import A3.C0665b0;
import A3.C0690h1;
import A3.C0726s1;
import A3.C0727t;
import A3.C0737w0;
import A3.C0740x0;
import A3.C0745z;
import A3.F;
import A3.H;
import A3.H0;
import A3.U1;
import V1.C1056g;
import V1.v;
import V3.B;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1095t;
import V3.InterfaceC1098u0;
import V3.N0;
import V3.Y;
import V3.c1;
import V3.e1;
import V3.i1;
import V3.j1;
import Xb.I;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import b0.A0;
import b0.B0;
import b0.C1299g0;
import b0.C1301h0;
import b0.C1311m0;
import b0.C1336z0;
import b0.D0;
import b0.E0;
import b0.F0;
import b0.U0;
import b0.W0;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.fragment.manually.adapter.ManuallyAdapter;
import com.android.camera.fragment.top.C1524k;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.custom.mm.cinemaster.adapter.CineManuallyAdapter;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import i2.InterfaceC2752h;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentCineManually extends BaseFragment implements View.OnClickListener, Y, InterfaceC1095t, InterfaceC2752h {
    private static final int MANUALLY_ITEM_COUNT = 7;
    private CineManuallyAdapter mAdapter;
    private LinearLayout mCineManuallyParent;
    private boolean mIsSuperEISEnabled;
    private List<com.android.camera.data.data.c> mManuallyComponents;
    private List<Integer> mManuallyItemTypes;
    private HashMap<String, Integer> mManuallyParamIndexMap;
    private int mRecycleViewWidth;
    private RecyclerView mRecyclerView;
    private View mRootView;
    private com.android.camera.data.data.c mSelectComponentData;
    private int mVerticalScreenNormalItemWidth;
    private boolean mOccurRotate = false;
    private int mCurrentAdjustType = -1;

    public static class ItemPadding extends RecyclerView.ItemDecoration {
        public ItemPadding(Context context) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            rect.set(0, 0, 0, 0);
        }
    }

    private void calculateListWidth() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.f29859c) {
            this.mRecycleViewWidth = C3290b.F(getContext());
        } else {
            this.mRecycleViewWidth = C3290b.l();
        }
        this.mVerticalScreenNormalItemWidth = getResources().getDimensionPixelSize(R.dimen.cdv);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.cd5);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.cdu);
        List<Integer> list = this.mManuallyItemTypes;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<Integer> it = this.mManuallyItemTypes.iterator();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue == 0) {
                i10++;
            } else if (iIntValue == 1) {
                i11++;
            } else if (iIntValue == 3) {
                i12++;
            }
        }
        if (i10 != 0) {
            this.mVerticalScreenNormalItemWidth = ((this.mRecycleViewWidth - (i11 * dimensionPixelSize)) - (i12 * dimensionPixelSize2)) / i10;
        }
    }

    private void checkManuallyRecyclerPadding() {
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(getContext(), "cine_manually_recycler_view") { // from class: com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.2
            @Override // com.android.camera.fragment.beauty.LinearLayoutManagerWrapper, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return false;
            }
        };
        linearLayoutManagerWrapper.setOrientation(0);
        this.mRecyclerView.setLayoutManager(linearLayoutManagerWrapper);
        if (this.mRecyclerView.getItemDecorationCount() != 0) {
            RecyclerView recyclerView = this.mRecyclerView;
            recyclerView.removeItemDecoration(recyclerView.getItemDecorationAt(0));
        }
        this.mRecyclerView.addItemDecoration(new ItemPadding(getContext()));
        initManually();
    }

    private void initLandscapeCineManuallyLayout(View view) {
        if (view == null) {
            Log.d(this.TAG, "initLandscapeCineManuallyLayout view is null!", new Object[0]);
            return;
        }
        Optional.ofNullable((FrameLayout.LayoutParams) this.mRootView.getLayoutParams()).ifPresent(new H2(this, 18));
        int i10 = ((C1311m0) Z.a.a().v(C1311m0.class)).f21857d0 ? 8 : 7;
        if (((D0) Z.a.a().v(D0.class)).f11192h) {
            i10++;
        }
        Log.d(this.TAG, C0644w3.i("initLandscapeCineManuallyLayout: childCount ", i10), new Object[0]);
        Optional.ofNullable((FrameLayout.LayoutParams) view.getLayoutParams()).ifPresent(new T1.b(view, i10, 2));
        view.setTranslationX(-(((i10 / 2.0f) - 0.5f) * view.getResources().getDimensionPixelOffset(R.dimen.bgj)));
        view.setTranslationY(0.0f);
        view.setRotation(90.0f);
        view.requestLayout();
    }

    private void initPortraitCineManuallyLayout(View view) {
        if (view == null) {
            return;
        }
        Optional.ofNullable((FrameLayout.LayoutParams) view.getLayoutParams()).ifPresent(new C1524k(view, 1));
        view.setRotation(0.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.requestLayout();
    }

    private boolean isBeautyPanelShow() {
        return ((Boolean) InterfaceC1065d0.impl().map(new C0598n1(20)).orElse(Boolean.FALSE)).booleanValue();
    }

    private boolean isReinitNeeded(int i10, int i11, int i12) {
        return !(this.mCurrentAdjustType == i10 && com.android.camera.data.data.h.C0() == this.mIsSuperEISEnabled) && i12 == 164;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initLandscapeCineManuallyLayout$4(FrameLayout.LayoutParams layoutParams) {
        layoutParams.width = C3294f.f28101g;
        layoutParams.height = C3294f.f28100f;
        this.mRootView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initLandscapeCineManuallyLayout$5(View view, int i10, FrameLayout.LayoutParams layoutParams) {
        layoutParams.gravity = 48;
        layoutParams.height = view.getResources().getDimensionPixelSize(R.dimen.bgj);
        layoutParams.width = view.getResources().getDimensionPixelOffset(R.dimen.bgj) * i10;
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = ((view.getResources().getDimensionPixelOffset(R.dimen.bgj) * i10) / 2) + view.getResources().getDimensionPixelSize(R.dimen.bgq);
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = 0;
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initManually$23(CineManuallyAdapter cineManuallyAdapter, N0 n02) {
        n02.updateData();
        cineManuallyAdapter.setSelectedTitle(-1);
        cineManuallyAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$initPortraitCineManuallyLayout$6(View view, FrameLayout.LayoutParams layoutParams) {
        layoutParams.gravity = 81;
        layoutParams.width = C3294f.f28101g;
        layoutParams.height = view.getResources().getDimensionPixelSize(R.dimen.bgo);
        layoutParams.topMargin = 0;
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = view.getResources().getDimensionPixelSize(R.dimen.bgp);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.d() && !C3290b.b()) {
            layoutParams.bottomMargin = view.getResources().getDimensionPixelSize(R.dimen.bgn);
        }
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$isBeautyPanelShow$20(InterfaceC1065d0 interfaceC1065d0) {
        return Boolean.valueOf(interfaceC1065d0.Wb(7, 251) || interfaceC1065d0.Wb(7, 4018));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyDataChanged$24(int i10, N0 n02) {
        n02.notifyDataChanged(i10, this.mCurrentMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyDataSetChange$29() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || recyclerView.getAdapter() == null) {
            return;
        }
        this.mRecyclerView.getAdapter().notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifySpecifyDataSetChange$30(int i10) {
        if (this.mRecyclerView.getAdapter() != null) {
            this.mRecyclerView.getAdapter().notifyItemChanged(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$onBackEvent$8(RecyclerView.Adapter adapter) {
        return Integer.valueOf(((ManuallyAdapter) adapter).getSelectedTitle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$onCustomWheelScroll$32(RecyclerView.Adapter adapter) {
        return Integer.valueOf(((CineManuallyAdapter) adapter).getSelectedTitle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCustomWheelScroll$34(com.android.camera.data.data.c cVar, boolean z4, int i10, int i11, InterfaceC1065d0 interfaceC1065d0) {
        if (interfaceC1065d0.Wb(7, -7)) {
            showOrHideExtra(cVar, cVar.getDisplayTitleString(), false);
            N0.impl().ifPresent(new U1(cVar, 1, z4));
            return;
        }
        if (isManuallyAdjustShow()) {
            String componentValue = cVar.getComponentValue(this.mCurrentMode);
            String componentNextValue = cVar.getComponentNextValue(i10, z4);
            if (componentNextValue == null || componentNextValue.equals(componentValue)) {
                return;
            }
            if (!(cVar instanceof U0)) {
                cVar.setComponentValue(i10, componentNextValue);
                onManuallyDataChanged(cVar, componentValue, componentNextValue, true, this.mCurrentMode, i11);
                return;
            }
            U0 u02 = (U0) cVar;
            String strValueOf = String.valueOf(u02.g(this.mCurrentMode));
            if (!componentNextValue.equals(String.valueOf(1))) {
                u02.j(i10, Integer.valueOf(componentNextValue).intValue());
                onManuallyDataChanged(u02, strValueOf, componentNextValue, true, this.mCurrentMode, i11);
            } else {
                u02.reset(i10);
                u02.setComponentValue(i10, String.valueOf(1));
                onManuallyDataChanged(u02, strValueOf, componentNextValue, false, this.mCurrentMode, i11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onManuallyDataChanged$0(int i10, InterfaceC1095t interfaceC1095t) {
        interfaceC1095t.updateExposureModeAssociateParam(i10);
        interfaceC1095t.updateEVState(i10);
        interfaceC1095t.resetManuallyUnselected();
        interfaceC1095t.notifyDataSetChange();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$onRecordingPrepare$10(RecyclerView.Adapter adapter) {
        return Integer.valueOf(((ManuallyAdapter) adapter).getSelectedTitle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$provideRotateItem$21(InterfaceC1065d0 interfaceC1065d0) {
        if (interfaceC1065d0.Wb(7, 254)) {
            this.mAdapter.setSelectedTitle(-1);
            this.mAdapter.notifyDataSetChanged();
            removeExtra();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$removeExtra$2(InterfaceC1065d0 interfaceC1065d0) {
        if (InterfaceC1065d0.mh(-7, interfaceC1065d0.u0(7))) {
            InterfaceC1065d0.impl().ifPresent(new g(1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$resetManually$26(RecyclerView.Adapter adapter) {
        return Integer.valueOf(((ManuallyAdapter) adapter).getSelectedTitle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resetManually$27(int i10, N0 n02) {
        n02.resetData(this.mManuallyComponents.get(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$resetManuallyUnselected$22(ManuallyAdapter manuallyAdapter) {
        manuallyAdapter.setSelectedTitle(-1);
        manuallyAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setClickEnable$16(InterfaceC1065d0 interfaceC1065d0) {
        if (interfaceC1065d0.Wb(7, 254)) {
            N0.impl().ifPresent(new Y1.d(16));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showOrHideExtra$13(int i10, int i11, boolean z4, CineManuallyAdapter cineManuallyAdapter, int i12, Optional optional, com.android.camera.data.data.c cVar, InterfaceC1065d0 interfaceC1065d0) {
        if (!interfaceC1065d0.Wb(7, -7)) {
            LogU.i(this.TAG, "onClick FragmentManuallyExtra show");
            InterfaceC1065d0.impl().ifPresent(new v(27));
            cineManuallyAdapter.setSelectedTitle(i11);
        } else if (i10 == i11 && z4) {
            LogU.i(this.TAG, "onClick FragmentManuallyExtra hide");
            cineManuallyAdapter.setSelectedTitle(i12);
            removeExtra();
        } else {
            LogU.i(this.TAG, "onClick FragmentManuallyExtra reset");
            ((N0) optional.get()).resetData(cVar);
            cineManuallyAdapter.setSelectedTitle(i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showOrHideExtra$14(Optional optional, InterfaceC1065d0 interfaceC1065d0) {
        if (interfaceC1065d0.Wb(7, 254)) {
            ((N0) optional.get()).setClickEnable(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateCineManuallyLayout$3(LinearLayout.LayoutParams layoutParams) {
        layoutParams.width = this.mRecycleViewWidth;
        layoutParams.gravity = isLandScape() ? 3 : 1;
        this.mRecyclerView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateEVState$17(W0 w02, InterfaceC1087o0 interfaceC1087o0) {
        E0 e02 = (E0) w02.v(E0.class);
        if (e02 == null || !e02.disableUpdate()) {
            return;
        }
        interfaceC1087o0.Ze(7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$updateEVState$19(RecyclerView.Adapter adapter) {
        return Integer.valueOf(((ManuallyAdapter) adapter).getSelectedTitle());
    }

    private void reInitManuallyLayout(int i10, int i11, int i12, List<Completable> list) {
        if (isReinitNeeded(i10, i11, i12)) {
            this.mIsSuperEISEnabled = com.android.camera.data.data.h.C0();
            this.mCurrentAdjustType = i10;
            if (i10 == 0) {
                initRecyclerView(0);
            } else if (i10 == 1) {
                initRecyclerView(1);
            }
            if (i10 != 0 || list == null) {
                return;
            }
            if (i11 == 167 || i11 == 180 || i11 == 164 || this.mCineManuallyParent.getVisibility() == 0) {
                M.i.d(this.mCineManuallyParent);
                Completable.create(new O.b(this.mCineManuallyParent)).subscribe();
            }
        }
    }

    private boolean recheckClickCondition(com.android.camera.data.data.c cVar) {
        if (!isEnableClick()) {
            Log.d(this.TAG, "ignore click due to disabled", new Object[0]);
            return false;
        }
        if (Z3.a.b()) {
            Log.d(this.TAG, "ignore click due to doing action", new Object[0]);
            return false;
        }
        this.mSelectComponentData = cVar;
        int displayTitleString = cVar.getDisplayTitleString();
        LogU.i(this.TAG, "onClick: " + getString(displayTitleString));
        Optional<c1> optionalImpl = c1.impl();
        if ((cVar instanceof C1311m0) && cVar.disableUpdate()) {
            String strW = ((C1311m0) cVar).w();
            if (!TextUtils.isEmpty(strW) && optionalImpl.isPresent()) {
                e1.impl().ifPresent(new Zc.c(14));
                optionalImpl.get().alertRecommendTipHint(0, strW, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            }
            Log.d(this.TAG, "aperture disable   ", new Object[0]);
            return false;
        }
        if (!(cVar instanceof D0) || !cVar.disableUpdate()) {
            if (cVar.disableUpdate()) {
                Log.d(this.TAG, "ET disable   ", new Object[0]);
                return false;
            }
            if (optionalImpl.isPresent()) {
                optionalImpl.get().setMishotLeftTipsVisibility(I.b(getContext()) || displayTitleString == R.string.gbx);
            }
            return true;
        }
        C1336z0 c1336z0 = (C1336z0) Z.a.a().v(C1336z0.class);
        e0.q qVarF = Z.a.f();
        String string = !c1336z0.getComponentValue(qVarF.B(qVarF.f21573r)).equals("wide") ? Global.getContext().getString(O9.f.exposure_mode_no_wide_camera_tip) : "";
        if (!TextUtils.isEmpty(string) && optionalImpl.isPresent()) {
            e1.impl().ifPresent(new C0727t(17));
            optionalImpl.get().alertRecommendTipHint(0, string, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
        Log.d(this.TAG, "aperture disable   ", new Object[0]);
        return false;
    }

    private void setRecycleViewWidth() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mRecyclerView.getLayoutParams();
        layoutParams.width = this.mRecycleViewWidth;
        this.mRecyclerView.setLayoutParams(layoutParams);
    }

    private void updateCineManuallyLayout() {
        if (C3290b.U()) {
            initPadOrFoldingCineManuallyLayout(this.mCineManuallyParent);
            checkManuallyRecyclerPadding();
            return;
        }
        if (isLandScape()) {
            initLandscapeCineManuallyLayout(this.mCineManuallyParent);
        } else {
            initPortraitCineManuallyLayout(this.mCineManuallyParent);
        }
        Optional.ofNullable((LinearLayout.LayoutParams) this.mRecyclerView.getLayoutParams()).ifPresent(new C0740x0(this, 17));
        checkManuallyRecyclerPadding();
    }

    public void forceUpdateManualView(int i10, boolean z4) {
        LinearLayout linearLayout = this.mCineManuallyParent;
        if (linearLayout != null) {
            if (z4) {
                Completable.create(new O.a(linearLayout)).subscribe();
            } else {
                O.b.e(linearLayout);
                removeExtra();
            }
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public int getB() {
        return -8;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public int getLayoutResourceId() {
        return R.layout.e_a;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public String getLogTag() {
        return "FragmentCineManually";
    }

    @Override // V3.InterfaceC1095t
    public com.android.camera.data.data.c getSelectComponentData() {
        return this.mSelectComponentData;
    }

    public int getSelectIndex(int i10) {
        if (i10 == -1) {
            return -1;
        }
        for (int i11 = 0; i11 < this.mManuallyComponents.size(); i11++) {
            if (this.mManuallyComponents.get(i11) != null && this.mManuallyComponents.get(i11).getDisplayTitleString() == i10) {
                return i11;
            }
        }
        return -1;
    }

    public void initManually() {
        initManuallyDataList();
        CineManuallyAdapter cineManuallyAdapter = new CineManuallyAdapter(this.mCurrentMode, this, this.mManuallyComponents, this.mManuallyItemTypes, 0, getDegree());
        N0.impl().ifPresent(new C0592m0(cineManuallyAdapter, 10));
        if (this.mOccurRotate) {
            this.mOccurRotate = false;
            cineManuallyAdapter.setSelectedTitle(-1);
            cineManuallyAdapter.notifyDataSetChanged();
        }
        this.mAdapter = cineManuallyAdapter;
        cineManuallyAdapter.setRotate(getDegree());
        calculateListWidth();
        setRecycleViewWidth();
        this.mAdapter.setVerticalScreenNormalItemWidth(this.mVerticalScreenNormalItemWidth);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mRecyclerView.setHasFixedSize(true);
        ((SimpleItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
    }

    public List<com.android.camera.data.data.c> initManuallyDataList() {
        int i10;
        List<com.android.camera.data.data.c> list = this.mManuallyComponents;
        if (list == null) {
            this.mManuallyComponents = new ArrayList();
        } else {
            list.clear();
        }
        List<Integer> list2 = this.mManuallyItemTypes;
        if (list2 == null) {
            this.mManuallyItemTypes = new ArrayList();
        } else {
            list2.clear();
        }
        HashMap<String, Integer> map = this.mManuallyParamIndexMap;
        if (map == null) {
            this.mManuallyParamIndexMap = new HashMap<>();
        } else {
            map.clear();
        }
        W0 w0A = Z.a.a();
        D0 d02 = (D0) w0A.v(D0.class);
        if (d02.f11192h) {
            this.mManuallyItemTypes.add(3);
            this.mManuallyComponents.add(d02);
            this.mManuallyParamIndexMap.put(getString(O9.f.pref_camera_exposure_mode_title_abbr), 0);
            i10 = 1;
        } else {
            i10 = 0;
        }
        this.mManuallyItemTypes.add(0);
        U0 u02 = (U0) w0A.v(U0.class);
        int i11 = this.mCurrentMode;
        u02.k(i11, u02.getComponentValue(i11));
        this.mManuallyComponents.add(u02);
        this.mManuallyParamIndexMap.put(getString(O9.f.pref_camera_whitebalance_title_abbr), Integer.valueOf(i10));
        this.mManuallyItemTypes.add(1);
        this.mManuallyComponents.add(null);
        E0 e02 = (E0) w0A.v(E0.class);
        int i12 = this.mCurrentMode;
        e02.g(i12, e02.getComponentValue(i12));
        this.mManuallyItemTypes.add(0);
        this.mManuallyComponents.add(e02);
        this.mManuallyParamIndexMap.put(getString(O9.f.pref_qc_focus_position_title_abbr), Integer.valueOf(i10 + 2));
        this.mManuallyItemTypes.add(1);
        this.mManuallyComponents.add(null);
        A0 a02 = (A0) w0A.v(A0.class);
        int i13 = this.mCurrentMode;
        a02.o(i13, a02.getComponentValue(i13));
        this.mManuallyItemTypes.add(0);
        this.mManuallyComponents.add(a02);
        this.mManuallyParamIndexMap.put(getString(O9.f.pref_manual_exposure_title_abbr), Integer.valueOf(i10 + 4));
        this.mManuallyItemTypes.add(1);
        this.mManuallyComponents.add(null);
        int i14 = i10 + 6;
        C1311m0 c1311m0 = (C1311m0) w0A.v(C1311m0.class);
        if (c1311m0.f21857d0) {
            this.mManuallyItemTypes.add(0);
            int i15 = this.mCurrentMode;
            c1311m0.I(i15, c1311m0.getComponentValue(i15));
            this.mManuallyComponents.add(c1311m0);
            this.mManuallyParamIndexMap.put(getString(O9.f.pref_camera_aperture_title_abbr), Integer.valueOf(i14));
            this.mManuallyItemTypes.add(1);
            this.mManuallyComponents.add(null);
            i14 = i10 + 8;
        }
        this.mManuallyItemTypes.add(0);
        F0 f02 = (F0) w0A.v(F0.class);
        int i16 = this.mCurrentMode;
        f02.h(i16, f02.getComponentValue(i16));
        this.mManuallyComponents.add(f02);
        this.mManuallyParamIndexMap.put(getString(O9.f.pref_camera_iso_title_abbr), Integer.valueOf(i14));
        this.mManuallyItemTypes.add(1);
        this.mManuallyComponents.add(null);
        this.mManuallyItemTypes.add(0);
        B0 b02 = (B0) Z.a.a().v(B0.class);
        this.mManuallyComponents.add(b02);
        HashMap<String, Integer> map2 = this.mManuallyParamIndexMap;
        b02.getClass();
        map2.put(getString(O9.f.pref_camera_manually_exposure_value_abbr), Integer.valueOf(i14 + 2));
        return this.mManuallyComponents;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void initPadOrFoldingCineManuallyLayout(View view) {
        FrameLayout.LayoutParams layoutParams;
        if (view == null || (layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams()) == null) {
            return;
        }
        if (C3290b.e()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.f29859c) {
                if (C3294f.f28108n) {
                    layoutParams.gravity = 83;
                    layoutParams.width = -2;
                    layoutParams.height = -2;
                    layoutParams.topMargin = 0;
                    layoutParams.leftMargin = view.getResources().getDimensionPixelSize(R.dimen.bgl);
                    layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.bgk) + androidx.constraintlayout.core.a.d(1, C3294f.f28100f, 2);
                } else {
                    layoutParams.gravity = 83;
                    layoutParams.width = C3290b.F(getContext());
                    layoutParams.height = view.getResources().getDimensionPixelSize(R.dimen.bgm);
                    layoutParams.leftMargin = (C3294f.f28101g - layoutParams.width) / 2;
                    FrameLayout.LayoutParams layoutParamsA = C1056g.a(getContext(), 6, false);
                    layoutParams.bottomMargin = (int) ((layoutParamsA.height * 1.5f) + layoutParamsA.bottomMargin);
                }
            } else if (C3294f.f28108n) {
                layoutParams.gravity = 83;
                layoutParams.width = -2;
                layoutParams.height = view.getResources().getDimensionPixelSize(R.dimen.bgm);
                layoutParams.topMargin = 0;
                layoutParams.leftMargin = view.getResources().getDimensionPixelSize(R.dimen.bgl);
                layoutParams.bottomMargin = view.getResources().getDimensionPixelSize(R.dimen.bgi);
            } else {
                layoutParams.gravity = 83;
                layoutParams.width = C3290b.p(1).width();
                layoutParams.height = view.getResources().getDimensionPixelSize(R.dimen.bgm);
                layoutParams.topMargin = 0;
                layoutParams.leftMargin = (C3294f.f28101g - C3290b.l()) / 2;
                layoutParams.bottomMargin = view.getResources().getDimensionPixelSize(R.dimen.bgp);
            }
        }
        view.setLayoutParams(layoutParams);
        view.setRotation(0.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.requestLayout();
    }

    public int initRecyclerView(int i10) {
        this.mCurrentAdjustType = i10;
        if (i10 != 0) {
            if (i10 == 1) {
                this.mCurrentAdjustType = 1;
                initManually();
            }
            return this.mRecyclerView.getLayoutParams().height;
        }
        this.mCurrentAdjustType = 0;
        this.mCineManuallyParent.setVisibility(4);
        this.mAdapter = null;
        return 0;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        this.mRootView = view;
        this.mCineManuallyParent = (LinearLayout) view.findViewById(R.id.cine_manually_adjust_layout);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.cine_manually_recycler_view);
        this.mRecyclerView = recyclerView;
        recyclerView.setFocusable(false);
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(getContext(), "cine_manually_recycler_view") { // from class: com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.1
            @Override // com.android.camera.fragment.beauty.LinearLayoutManagerWrapper, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return false;
            }
        };
        linearLayoutManagerWrapper.setOrientation(0);
        this.mRecyclerView.setLayoutManager(linearLayoutManagerWrapper);
        this.mRecyclerView.addItemDecoration(new ItemPadding(getContext()));
        this.mVerticalScreenNormalItemWidth = getResources().getDimensionPixelSize(R.dimen.cdv);
        calculateListWidth();
        setRecycleViewWidth();
        provideAnimateElement(this.mCurrentMode, null, 2);
    }

    public boolean isManuallyAdjustShow() {
        return this.mCurrentAdjustType == 1;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        if (this.mCurrentAdjustType == 1 && this.mAdapter != null) {
            initManuallyDataList();
            calculateListWidth();
            setRecycleViewWidth();
            this.mAdapter.setVerticalScreenNormalItemWidth(this.mVerticalScreenNormalItemWidth);
            this.mRecyclerView.setAdapter(this.mAdapter);
            this.mAdapter.notifyDataSetChanged();
            this.mRecyclerView.setHasFixedSize(true);
            ((SimpleItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        }
        N0.impl().ifPresent(new C0726s1(this, i10, 3));
    }

    @Override // V3.InterfaceC1095t
    public void notifyDataSetChange() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.post(new F(this, 22));
        }
    }

    @Override // V3.InterfaceC1095t
    public void notifySpecifyDataSetChange(int i10) {
        Integer num;
        if (this.mRecyclerView == null || (num = this.mManuallyParamIndexMap.get(getString(i10))) == null) {
            return;
        }
        int iIntValue = num.intValue();
        List<com.android.camera.data.data.c> list = this.mManuallyComponents;
        if (list == null || iIntValue < 0 || iIntValue >= list.size()) {
            return;
        }
        this.mRecyclerView.post(new c(this, iIntValue, 0));
    }

    @Override // V3.Y
    public boolean onBackEvent(int i10) {
        if (i10 == 8) {
            setManuallyLayoutVisible(false);
            return false;
        }
        LinearLayout linearLayout = this.mCineManuallyParent;
        if (linearLayout != null && linearLayout.getVisibility() != 0) {
            return false;
        }
        ManuallyAdapter manuallyAdapter = (ManuallyAdapter) this.mRecyclerView.getAdapter();
        if (((Integer) Optional.ofNullable(this.mRecyclerView).map(new H0(15)).map(new C0576j(13)).orElse(-1)).intValue() == -1) {
            return false;
        }
        if (i10 == 1) {
            removeExtra();
            manuallyAdapter.setSelectedTitle(-1);
            manuallyAdapter.notifyDataSetChanged();
            return true;
        }
        if (i10 == 2) {
            G4.a.d("M_manual_", "manual_edit_tab_hide", 1);
            removeExtra();
            manuallyAdapter.setSelectedTitle(-1);
            manuallyAdapter.notifyDataSetChanged();
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.android.camera.data.data.c cVar = (com.android.camera.data.data.c) view.getTag();
        if (recheckClickCondition(cVar)) {
            showOrHideExtra(cVar, cVar.getDisplayTitleString(), true);
        }
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerVisibilityChange(int i10, int i11, boolean z4) {
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int i10, boolean z4, int i11) {
        return super.onCreateAnimation(i10, z4, i11);
    }

    @Override // V3.InterfaceC1095t
    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public boolean onCustomWheelScroll(com.android.camera.data.data.c cVar, boolean z4, final boolean z7, final int i10, final int i11) {
        if (cVar == null) {
            int iIntValue = ((Integer) Optional.ofNullable(this.mRecyclerView).map(new C0630u(17)).map(new C0635v(17)).orElse(-1)).intValue();
            if (iIntValue == -1) {
                return false;
            }
            cVar = this.mManuallyComponents.get(getSelectIndex(iIntValue));
        }
        if (!recheckClickCondition(cVar)) {
            return false;
        }
        final com.android.camera.data.data.c cVar2 = cVar;
        InterfaceC1065d0.impl().ifPresent(new Consumer() { // from class: com.android.camera2.compat.theme.custom.mm.cinemaster.d
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                boolean z10 = z7;
                int i12 = i10;
                this.f17278a.lambda$onCustomWheelScroll$34(cVar2, z10, i12, i11, (InterfaceC1065d0) obj);
            }
        });
        ManuallyAdapter manuallyAdapter = (ManuallyAdapter) this.mRecyclerView.getAdapter();
        int selectIndex = getSelectIndex(cVar.getDisplayTitleString());
        if (selectIndex == -1) {
            return true;
        }
        manuallyAdapter.notifyItemChanged(selectIndex);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void onManuallyDataChanged(com.android.camera.data.data.c cVar, int i10) {
        if (!isEnableClick() || i10 != this.mCurrentMode) {
            Log.d(this.TAG, "onManuallyDataChanged ignored", new Object[0]);
            return;
        }
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A == null) {
            return;
        }
        if (interfaceC1098u0A.getModuleIndex() != this.mCurrentMode) {
            Log.w(this.TAG, "onManuallyDataChanged canceled receiver %d sender %d", Integer.valueOf(interfaceC1098u0A.getModuleIndex()), Integer.valueOf(this.mCurrentMode));
            return;
        }
        e1 e1VarA = e1.a();
        if (e1VarA == null) {
            return;
        }
        e1VarA.refreshExtraMenu();
        interfaceC1098u0A.q6((C1336z0) cVar, this.mCurrentMode, true);
        InterfaceC1095t.impl().ifPresent(new C0579j2(i10, 4));
    }

    @Override // V3.InterfaceC1095t
    public void onRecordingPrepare() {
        int iIntValue = ((Integer) Optional.ofNullable(this.mRecyclerView).map(new C0737w0(21)).map(new C0665b0(16)).orElse(-1)).intValue();
        if (R.string.gbw == iIntValue || R.string.gbx == iIntValue || R.string.g5x == iIntValue || R.string.g70 == iIntValue) {
            removeExtra();
            ((ManuallyAdapter) this.mRecyclerView.getAdapter()).setSelectedTitle(-1);
        }
        initRecyclerView(1);
        notifyDataChanged(1, 164);
    }

    public void onRecordingStop() {
        initRecyclerView(1);
        notifyDataChanged(1, 164);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideAnimateElement(int i10, List<Completable> list, int i11) {
        int i12 = this.mCurrentMode;
        super.provideAnimateElement(i10, list, i11);
        int i13 = 0;
        if (164 == i10 && !isBeautyPanelShow()) {
            i13 = 1;
        }
        if (i13 != 0) {
            updateExposureModeAssociateParam(i10);
            updateEVState(i10);
        }
        if (i11 == 8) {
            removeExtra();
            return;
        }
        reInitManuallyLayout(i13, i12, i10, list);
        resetManuallyUnselected();
        updateCineManuallyLayout();
    }

    @Override // com.android.camera.fragment.BaseFragment
    public Animation provideEnterAnimation(int i10) {
        return null;
    }

    @Override // com.android.camera.fragment.BaseFragment
    public Animation provideExitAnimation(int i10) {
        return null;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        CineManuallyAdapter cineManuallyAdapter = this.mAdapter;
        if (cineManuallyAdapter != null) {
            cineManuallyAdapter.setRotate(i10);
            this.mAdapter.setVerticalScreenNormalItemWidth(this.mVerticalScreenNormalItemWidth);
        }
        InterfaceC1065d0.impl().ifPresent(new r(this, 1));
        this.mOccurRotate = true;
        updateCineManuallyLayout();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(InterfaceC1095t.class, this);
        registerBackStack(this);
    }

    public void removeExtra() {
        InterfaceC1065d0.impl().ifPresent(new Vc.a(26));
        Optional<c1> optionalImpl = c1.impl();
        if (optionalImpl.isPresent()) {
            optionalImpl.get().setMishotLeftTipsVisibility(true);
        }
    }

    public void resetManually() {
        if (this.mManuallyComponents == null || this.mAdapter == null) {
            return;
        }
        int iIntValue = ((Integer) Optional.ofNullable(this.mRecyclerView).map(new C0611q(21)).map(new H(14)).orElse(-1)).intValue();
        ArrayList arrayList = new ArrayList();
        int i10 = -1;
        for (int i11 = 0; i11 < this.mManuallyComponents.size(); i11++) {
            com.android.camera.data.data.c cVar = this.mManuallyComponents.get(i11);
            if (cVar != null && !(cVar instanceof C1301h0) && !(cVar instanceof C1299g0)) {
                if (cVar.isModified(this.mCurrentMode)) {
                    arrayList.add(cVar);
                }
                cVar.reset(this.mCurrentMode);
                if (cVar.getDisplayTitleString() == iIntValue) {
                    i10 = i11;
                }
            }
        }
        if (iIntValue != -1 && i10 != -1) {
            N0.impl().ifPresent(new J0(this, i10, 4));
            this.mAdapter.setSelectedTitle(iIntValue);
        }
        this.mAdapter.notifyDataSetChanged();
        InterfaceC1098u0.impl().ifPresent(new a(0, arrayList));
        updateExposureModeAssociateParam(this.mCurrentMode);
        updateEVState(this.mCurrentMode);
    }

    @Override // V3.InterfaceC1095t
    public void resetManuallyUnselected() {
        removeExtra();
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            return;
        }
        Optional.ofNullable((ManuallyAdapter) recyclerView.getAdapter()).ifPresent(new Vc.a(25));
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public void setClickEnable(boolean z4) {
        super.setClickEnable(z4);
        InterfaceC1065d0.impl().ifPresent(new i1(20));
    }

    public void setManuallyLayoutVisible(boolean z4) {
        if (164 != this.mCurrentMode) {
            return;
        }
        if (!z4 || com.android.camera.data.data.v.K()) {
            this.mCurrentAdjustType = 0;
            M.i.d(this.mCineManuallyParent);
            this.mCineManuallyParent.setVisibility(4);
        } else {
            M.i.d(this.mCineManuallyParent);
            M.i.a(this.mCineManuallyParent);
            if (this.mCurrentAdjustType != 1) {
                this.mCurrentAdjustType = 1;
            }
        }
        removeExtra();
    }

    public void showOrHideExtra(final com.android.camera.data.data.c cVar, @StringRes final int i10, final boolean z4) {
        this.mSelectComponentData = cVar;
        final CineManuallyAdapter cineManuallyAdapter = (CineManuallyAdapter) this.mRecyclerView.getAdapter();
        final int selectedTitle = cineManuallyAdapter.getSelectedTitle();
        final Optional<N0> optionalImpl = N0.impl();
        InterfaceC1065d0.impl().ifPresent(new Consumer() { // from class: com.android.camera2.compat.theme.custom.mm.cinemaster.b
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                CineManuallyAdapter cineManuallyAdapter2 = cineManuallyAdapter;
                Optional optional = optionalImpl;
                this.f17272a.lambda$showOrHideExtra$13(selectedTitle, i10, z4, cineManuallyAdapter2, -1, optional, cVar, (InterfaceC1065d0) obj);
            }
        });
        int selectIndex = getSelectIndex(selectedTitle);
        if (selectIndex != -1) {
            cineManuallyAdapter.notifyItemChanged(selectIndex);
        }
        int selectIndex2 = getSelectIndex(cineManuallyAdapter.getSelectedTitle());
        if (selectIndex2 != -1) {
            cineManuallyAdapter.notifyItemChanged(selectIndex2);
        }
        InterfaceC1065d0.impl().ifPresent(new C0690h1(optionalImpl, 15));
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(InterfaceC1095t.class, this);
        unRegisterBackStack(this);
        removeExtra();
    }

    @Override // V3.InterfaceC1095t
    public void updateEVState(int i10) {
        W0 w0A = Z.a.a();
        B0 b02 = (B0) w0A.v(B0.class);
        A0 a02 = (A0) w0A.v(A0.class);
        String componentValue = ((F0) w0A.v(F0.class)).getComponentValue(i10);
        String componentValue2 = a02.getComponentValue(i10);
        boolean z4 = Long.parseLong(componentValue2) > 125000000 || !(componentValue2.equals(a02.getDefaultValue(i10)) || componentValue.equals(SessionDescription.SUPPORTED_SDP_VERSION));
        b02.f11177a = z4;
        if (z4) {
            InterfaceC1087o0.impl().ifPresent(new C0745z(w0A, 17));
            if (R.string.g_w == ((Integer) Optional.ofNullable(this.mRecyclerView).map(new C0737w0(20)).map(new C0665b0(15)).orElse(-1)).intValue()) {
                removeExtra();
            }
        }
    }

    @Override // V3.InterfaceC1095t
    @JacocoIgnore(ignore = false, key = "isSupportExposureModeAdjust", type = 2)
    public void updateExposureModeAssociateParam(int i10) {
        if (((D0) Z.a.a().v(D0.class)).f11192h) {
            W0 w0A = Z.a.a();
            C1311m0 c1311m0 = (C1311m0) w0A.v(C1311m0.class);
            A0 a02 = (A0) w0A.v(A0.class);
            F0 f02 = (F0) w0A.v(F0.class);
            c1311m0.f11301s0 = !c1311m0.D();
            a02.getClass();
            a02.f11171c = !A0.n(i10);
            f02.getClass();
            f02.f11208a = !F0.g(i10);
            InterfaceC1095t.impl().ifPresent(new Wc.a(21));
        }
    }

    public /* bridge */ /* synthetic */ void updateManuallyLocation(boolean z4) {
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        updateCineManuallyLayout();
    }

    @Override // i2.InterfaceC2752h
    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public void onManuallyDataChanged(com.android.camera.data.data.c cVar, String str, String str2, boolean z4, int i10, int i11) {
        boolean z7 = false;
        if (isEnableClick() && i10 == this.mCurrentMode) {
            InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
            if (interfaceC1098u0A == null) {
                return;
            }
            if (interfaceC1098u0A.getModuleIndex() != this.mCurrentMode) {
                Log.w(this.TAG, "onManuallyDataChanged canceled receiver %d sender %d", Integer.valueOf(interfaceC1098u0A.getModuleIndex()), Integer.valueOf(this.mCurrentMode));
                return;
            }
            e1 e1VarA = e1.a();
            if (e1VarA == null) {
                return;
            }
            switch (cVar.getDisplayTitleString()) {
                case R.string.g5x /* 2132020073 */:
                    C1311m0 c1311m0 = (C1311m0) cVar;
                    c1311m0.I(i10, str2);
                    interfaceC1098u0A.Tb(c1311m0, str, str2, i11);
                    break;
                case R.string.g_d /* 2132020335 */:
                    ((F0) cVar).h(this.mCurrentMode, str2);
                    interfaceC1098u0A.k5(i11, str, str2);
                    z7 = true;
                    break;
                case R.string.g_w /* 2132020370 */:
                    interfaceC1098u0A.ge(i11, str2);
                    break;
                case R.string.gd6 /* 2132020638 */:
                    ((U0) cVar).k(this.mCurrentMode, str2);
                    interfaceC1098u0A.e7(i11, str2, z4);
                    break;
                case R.string.geb /* 2132020734 */:
                    A0 a02 = (A0) cVar;
                    a02.o(this.mCurrentMode, str2);
                    interfaceC1098u0A.Oa(a02, str, str2, i11);
                    z7 = true;
                    break;
                case R.string.gf7 /* 2132020789 */:
                    E0 e02 = (E0) cVar;
                    e02.g(this.mCurrentMode, str2);
                    interfaceC1098u0A.Jd(e02, str, str2, i11);
                    break;
            }
            B.impl().ifPresent(new V1.p(19));
            if (!C3290b.U()) {
                B.impl().ifPresent(new com.android.camera.features.mode.capture.p(13));
            } else {
                e1VarA.refreshExtraMenu();
                j1.impl().ifPresent(new C0587l0(25));
            }
            updateEVState(i10);
            notifySpecifyDataSetChange(cVar.getDisplayTitleString());
            if (z7) {
                ((B0) Z.a.a().v(B0.class)).getClass();
                notifySpecifyDataSetChange(O9.f.pref_camera_manually_exposure_value_abbr);
                return;
            }
            return;
        }
        Log.d(this.TAG, "onManuallyDataChanged ignored", new Object[0]);
    }
}
