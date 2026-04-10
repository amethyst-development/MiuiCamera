package com.android.camera2.compat.theme.custom.mm.filter;

import A.C0555e3;
import A.C0586l;
import A.C0628t2;
import A.C0642w1;
import A.C0644w3;
import A.C0655z;
import A.N2;
import A.O;
import A.S;
import A.X;
import A.b4;
import A3.C0745z;
import P0.f;
import S0.i;
import S0.j;
import S0.r;
import Ui.g;
import V3.InterfaceC1076j;
import V3.InterfaceC1084n;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import androidx.view.Observer;
import b0.AbstractC1286a;
import b0.C1285C;
import c5.C1426a;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.data.data.h;
import com.android.camera.fragment.BaseFilterItemAdapter;
import com.android.camera.fragment.BaseHeaderFilterItemAdapter;
import com.android.camera.fragment.C1481b;
import com.android.camera.fragment.DefaultItemAnimator;
import com.android.camera.fragment.beauty.BaseSlideViewPagerFragment;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.BasePanelSnapHelper;
import com.android.camera.ui.CombineSlideView;
import com.android.camera.ui.EdgeSpringBackLayout;
import com.android.camera.ui.J;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.cv.FilterSelectViewCV;
import com.android.camera2.compat.theme.custom.mm.beauty.ComponentRunningBeautyLevelMM;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.cloudfilter.constant.CameraType;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import e0.q;
import f0.N;
import g0.C2619b;
import j0.C2784a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.l;
import r5.C3226a;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseFilterFragment extends BaseSlideViewPagerFragment implements FilterSelectViewCV.onFilterChangeListener, View.OnClickListener, BaseFilterItemAdapter.c, AbstractC1571c.e {
    protected List<MutableLiveData<d>> mCloudLiveDataList;
    protected AbstractC1286a mComponentFilter;
    private N mComponentRunningFilterSlide;
    protected BaseHeaderFilterItemAdapter mEffectItemAdapter;
    protected int mFilterCategory;
    protected List<d> mFilterDataList;
    protected TextView mFilterTextView;
    private boolean mIsInitData;
    protected LinearLayoutManagerWrapper mLayoutManager;
    private FrameLayout mMasterFilterFrameLayout;
    private boolean mNeedNetworkDownLoad;
    protected FilterSelectViewCV mRecyclerView;
    protected ImageView mSelectedIndicator;
    protected EdgeSpringBackLayout mSpringBackLayout;
    protected boolean mSupportCloudFilter;
    protected int mLastIndex = -1;
    protected int mCurrentIndex = -1;
    protected String mCurrentSlideValue = SessionDescription.SUPPORTED_SDP_VERSION;
    private boolean mIsNeedUpdateData = false;
    private AtomicInteger mCurrentSelected = new AtomicInteger(0);

    private ViewGroup.LayoutParams adjustItemWidthHeight(View view, Context context) {
        if (view == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (view instanceof CardView) {
            ((CardView) view).setRadius(context.getResources().getDimensionPixelSize(R.dimen.bv0));
        }
        layoutParams.width = context.getResources().getDimensionPixelSize(R.dimen.ddd);
        layoutParams.height = getResources().getDimensionPixelSize(R.dimen.ddc) + ((int) (getResources().getDimensionPixelSize(R.dimen.dvv) * 1.5f));
        ((FrameLayout.LayoutParams) layoutParams).bottomMargin = context.getResources().getDimensionPixelSize(R.dimen.bux);
        return layoutParams;
    }

    private void adjustRecyclerViewWidthHeight(View view, Context context) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = context.getResources().getDimensionPixelSize(R.dimen.dd_);
        view.setPadding(0, context.getResources().getDimensionPixelSize(R.dimen.bvd), 0, 0);
        view.setLayoutParams(layoutParams);
    }

    private void cancelRecyclerViewTouch() {
        this.mRecyclerView.suppressLayout(true);
        this.mRecyclerView.suppressLayout(false);
    }

    private void initData() {
        if (this.mIsInitData) {
            return;
        }
        this.mIsNeedUpdateData = true;
        this.mSupportCloudFilter = isSupportCloudFilter();
        q qVarF = Z.a.f();
        this.mCurrentMode = qVarF.B(qVarF.f21573r);
        AbstractC1286a componentConfigFilter = getComponentConfigFilter();
        this.mComponentFilter = componentConfigFilter;
        if (this.mSupportCloudFilter) {
            this.mCloudLiveDataList = new ArrayList();
            this.mComponentFilter.mapToCloudItems(this.mCurrentMode, i.b());
            AbstractC1286a abstractC1286a = this.mComponentFilter;
            this.mFilterCategory = abstractC1286a.f11252a;
            List<d> items = abstractC1286a.getItems();
            this.mFilterDataList = items;
            ((ArrayList) items).forEach(new C0655z(this, 24));
            initCloudFilter();
        } else {
            componentConfigFilter.initItems(this.mCurrentMode);
            AbstractC1286a abstractC1286a2 = this.mComponentFilter;
            this.mFilterCategory = abstractC1286a2.f11252a;
            this.mFilterDataList = abstractC1286a2.getItems();
        }
        this.mIsInitData = true;
    }

    private boolean isNeedMoveDownFilter() {
        return ((Boolean) InterfaceC1076j.impl().map(new C0586l(27)).orElse(Boolean.FALSE)).booleanValue() && !getComponentFilterSlide().h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initCloudFilter$4(d dVar) {
        this.mCloudLiveDataList.add(new MutableLiveData<>());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initCloudFilter$5(ConcurrentHashMap concurrentHashMap) {
        if (concurrentHashMap.isEmpty()) {
            Log.i(this.TAG, "filterData is null", new Object[0]);
            return;
        }
        try {
            i.a(concurrentHashMap);
            C2619b c2619bJ = Z.a.j();
            c2619bJ.f();
            c2619bJ.q("CLOUD_FILTER", C0555e3.f292a.toJson(concurrentHashMap));
            c2619bJ.b();
            this.mComponentFilter.mapToCloudItems(this.mCurrentMode, concurrentHashMap);
            AbstractC1286a abstractC1286a = this.mComponentFilter;
            this.mFilterCategory = abstractC1286a.f11252a;
            this.mFilterDataList = abstractC1286a.getItems();
            int index = getIndex();
            FilterSelectViewCV filterSelectViewCV = this.mRecyclerView;
            if (filterSelectViewCV != null) {
                filterSelectViewCV.updateCurrentIndex(index);
            }
            this.mCurrentIndex = index + 1;
            this.mCurrentSelected.set(index);
            this.mCloudLiveDataList.clear();
            List<d> list = this.mFilterDataList;
            if (list != null) {
                list.forEach(new C0745z(this, 18));
            }
            if (this.mIsNeedUpdateData) {
                this.mEffectItemAdapter.updateData(this.mComponentFilter);
                this.mIsNeedUpdateData = false;
            }
        } catch (Exception e) {
            Log.e(this.TAG, S.h(e, new StringBuilder("initCloudFilter error:")), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initData$0(d dVar) {
        this.mCloudLiveDataList.add(new MutableLiveData<>());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyItemChanged$1(int i10, InterfaceC1084n interfaceC1084n) {
        this.mFilterDataList.get(i10);
        interfaceC1084n.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyItemChanged$2(RecyclerView.ViewHolder viewHolder, String str) {
        View view = viewHolder.itemView;
        if ("".equals(str)) {
            str = getString(R.string.fow);
        }
        view.setContentDescription(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyItemChanged$3(RecyclerView.ViewHolder viewHolder, String str) {
        this.mEffectItemAdapter.setCloudAccessible(viewHolder.itemView, str, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$processCloudFilter$6(d dVar, FilterData filterData) {
        return (filterData.getData().getFilterId() & 4095) == (Integer.parseInt(dVar.f12804p) & 4095);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$processCloudFilter$8(int i10, String str, d dVar) {
        Map<Integer, List<FilterData<CloudFilterItem>>> mapB = i.b();
        this.mRecyclerView.getItemAnimator().endAnimations();
        this.mComponentFilter.g(this.mFilterCategory, this.mFilterDataList);
        com.android.camera.data.data.b bVar = dVar.f12792a;
        d dVar2 = (d) ((ArrayList) this.mComponentFilter.getItems()).get(i10);
        if (dVar2 != null && f.f(dVar2.f12804p)) {
            dVar2.f12792a.f12782a = bVar.f12782a;
        }
        this.mEffectItemAdapter.updateDataItem(this.mComponentFilter, i10 + 1);
        if (bVar.f12782a == 17) {
            Iterator<Integer> it = mapB.keySet().iterator();
            while (it.hasNext()) {
                mapB.get(it.next()).stream().filter(new O1.i(dVar, 3)).forEach(new Zc.c(18));
            }
            C2619b c2619bJ = Z.a.j();
            c2619bJ.f();
            c2619bJ.q("CLOUD_FILTER", C0555e3.f292a.toJson(mapB));
            c2619bJ.b();
            this.mComponentRunningFilterSlide.f21770c = bVar.f12786h;
            if (this.mCurrentSelected.get() == i10) {
                setFilter(str, i10, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setCombineViewContentDescription$9(String str) {
        CombineSlideView combineSlideView = this.mCombineSlideView;
        if (TextUtils.isEmpty(str)) {
            str = getString(R.string.fow);
        }
        combineSlideView.setContentDescription(str);
    }

    private void setCombineViewContentDescription(String str) {
        for (d dVar : this.mFilterDataList) {
            if (Objects.equals(dVar.f12804p, str)) {
                if (f.f(str)) {
                    BaseFilterItemAdapter.setCloudItemStringRes(this.mCombineSlideView, this.mFilterTextView, dVar.f12792a, new C0642w1(this));
                } else {
                    CombineSlideView combineSlideView = this.mCombineSlideView;
                    Application application = Global.getApplication();
                    int i10 = dVar.f12799k;
                    if (i10 == -1) {
                        i10 = R.string.fow;
                    }
                    combineSlideView.setContentDescription(application.getString(i10));
                }
            }
        }
    }

    @Override // com.android.camera2.compat.theme.custom.cv.FilterSelectViewCV.onFilterChangeListener
    public boolean canFilterViewScroll() {
        return !Z3.a.b() && Z3.a.g();
    }

    public abstract AbstractC1286a getComponentConfigFilter();

    public N getComponentFilterSlide() {
        int iZ = Z.a.f().z();
        if (h.o0()) {
            iZ = CameraType.CAMERA_FRONT_ID.getValue();
        }
        return !C1285C.e.contains(Integer.valueOf(this.mCurrentMode)) ? (N) Z.a.i().v(N.class) : (C1285C) ((C2784a.C0314a) Z.a.h()).b(iZ).v(C1285C.class);
    }

    @Override // com.android.camera.fragment.BaseFilterItemAdapter.c
    public int getCurrentIndex() {
        return this.mCurrentIndex - 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.android.camera.fragment.beauty.s
    public String getCurrentType() {
        return getCurrentType(getFilterValue());
    }

    @NonNull
    public BaseHeaderFilterItemAdapter getEffectItemAdapter() {
        return new StillEffectItemAdapter(getContext(), this.mComponentFilter, isCinematicLUTs(), isSupportFilterOff());
    }

    public abstract int getFilterNone();

    public abstract String getFilterValue();

    public int getIndex() {
        String filterValue = getFilterValue();
        int iFindIndexOfValue = this.mComponentFilter.findIndexOfValue(filterValue);
        if (iFindIndexOfValue == -1) {
            Log.w(this.TAG, N2.g("invalid filter ", filterValue), new Object[0]);
            iFindIndexOfValue = 0;
        }
        Log.d(this.TAG, "initView currentValue " + filterValue + ", index " + iFindIndexOfValue, new Object[0]);
        return iFindIndexOfValue;
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public int getLayoutResourceId() {
        return C3290b.Y() ? R.layout.ear : R.layout.eap;
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public View getListView() {
        return this.mRecyclerView;
    }

    @Override // com.android.camera2.compat.theme.custom.cv.FilterSelectViewCV.onFilterChangeListener
    public int getOnClickIndex() {
        return this.mCurrentIndex;
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.BasePanelFragment
    public View getSeekbarView() {
        if (getComponentFilterSlide().h()) {
            return super.getSeekbarView();
        }
        return null;
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public int getSingleLineHeight() {
        if (!isNeedMoveDownFilter()) {
            return super.getSingleLineHeight();
        }
        return Global.getApplication().getResources().getDimensionPixelSize(R.dimen.dhw) + X.f(R.dimen.dd_);
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public int getTwoLinesHeight() {
        if (!isNeedMoveDownFilter()) {
            return super.getTwoLinesHeight();
        }
        return Global.getApplication().getResources().getDimensionPixelSize(R.dimen.dhw) + X.f(R.dimen.ddb);
    }

    public void initCloudFilter() {
        r.b.observe(this, new a(this, 0));
    }

    public void initSlideView() {
        this.mSlidingAdapter = MiThemeCompat.getImpl().getOperationSeekbar().getBeautyLevelSeekbarAdapter(requireContext(), "", this);
        this.mCombineSlideView.setListener(this);
        this.mCombineSlideView.b(this.mSlidingAdapter, -2.0f, getButtons());
        this.mCombineSlideView.l(isFlashHaloEnable());
        this.mComponentRunningFilterSlide = getComponentFilterSlide();
        updateSlide(getFilterValue(), getIndex());
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public void initView(@NonNull View view) {
        initData();
        super.initView(view);
        this.mFilterTextView = (TextView) view.findViewById(R.id.filter_title);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.filter_cv_frame_layout);
        this.mMasterFilterFrameLayout = frameLayout;
        frameLayout.setClipChildren(false);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mMasterFilterFrameLayout.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-2, -1);
        }
        this.mMasterFilterFrameLayout.setLayoutParams(layoutParams);
        EdgeSpringBackLayout edgeSpringBackLayout = (EdgeSpringBackLayout) view.findViewById(R.id.filter_spring_layout);
        this.mSpringBackLayout = edgeSpringBackLayout;
        edgeSpringBackLayout.setScrollOrientation(isVerType() ? 2 : 1);
        FilterSelectViewCV filterSelectViewCV = (FilterSelectViewCV) view.findViewById(R.id.effect_list);
        this.mRecyclerView = filterSelectViewCV;
        filterSelectViewCV.setFocusable(false);
        this.mRecyclerView.setClipChildren(false);
        ViewGroup.LayoutParams layoutParams2 = this.mRecyclerView.getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = isNeedMoveDownFilter() ? getHeight() : getHeight() - getResources().getDimensionPixelSize(R.dimen.bp_);
        this.mRecyclerView.setLayoutParams(layoutParams2);
        BaseHeaderFilterItemAdapter effectItemAdapter = getEffectItemAdapter();
        this.mEffectItemAdapter = effectItemAdapter;
        effectItemAdapter.setOnClickListener(this);
        this.mEffectItemAdapter.setOnEffectItemListener(this);
        this.mEffectItemAdapter.setFlashHaloEnable(isFlashHaloEnable());
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(getContext(), "base_filter_list");
        this.mLayoutManager = linearLayoutManagerWrapper;
        linearLayoutManagerWrapper.setOrientation(0);
        this.mRecyclerView.setLayoutManager(this.mLayoutManager);
        this.mRecyclerView.setAdapter(this.mEffectItemAdapter);
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setChangeDuration(150L);
        defaultItemAnimator.setMoveDuration(150L);
        defaultItemAnimator.setAddDuration(150L);
        this.mRecyclerView.setItemAnimator(defaultItemAnimator);
        initSlideView();
        this.mSelectedIndicator = (ImageView) view.findViewById(R.id.effect_item_selected_indicator);
        setSelectedIndicatorBackground();
    }

    public boolean isCinematicLUTs() {
        return false;
    }

    public boolean isFlashHaloEnable() {
        return isNeedChangeColor();
    }

    public boolean isNeedShowSlideView() {
        int i10 = this.mCurrentMode;
        if (i10 != 190 && i10 != 183) {
            return this.mComponentRunningFilterSlide.h();
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        return false;
    }

    public abstract boolean isSupportCloudFilter();

    public boolean isSupportFilterOff() {
        return false;
    }

    public boolean isVerType() {
        return C3290b.U();
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public List<String> mapItemsToStringList() {
        initData();
        ArrayList arrayList = new ArrayList();
        for (d dVar : this.mFilterDataList) {
            if (f.f(dVar.f12804p)) {
                arrayList.add(dVar.f12792a.f12785g);
            } else {
                arrayList.add(Global.getApplication().getString(dVar.f12799k));
            }
        }
        return arrayList;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        if (i10 == 5) {
            cancelRecyclerViewTouch();
        }
    }

    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    @SuppressLint({"RestrictedApi"})
    public void notifyItemChanged(int i10, int i11) {
        if (this.mEffectItemAdapter == null) {
            return;
        }
        if (i11 > -1) {
            InterfaceC1084n.impl().ifPresent(new com.android.camera.features.mode.cinematic.f(this, i11, 1));
        }
        if (i10 > -1 && C0628t2.f402f.d && this.mComponentFilter != null) {
            if (f.f(this.mFilterDataList.get(i10).f12804p)) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.mRecyclerView.findViewHolderForAdapterPosition(i10 + 1);
                if (viewHolderFindViewHolderForAdapterPosition != null) {
                    BaseFilterItemAdapter.setCloudItemStringRes(viewHolderFindViewHolderForAdapterPosition.itemView, this.mFilterTextView, this.mFilterDataList.get(i10).f12792a, new C1481b(this, viewHolderFindViewHolderForAdapterPosition));
                }
            } else {
                int i12 = this.mFilterDataList.get(i10).f12799k;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = this.mRecyclerView.findViewHolderForAdapterPosition(i10 + 1);
                if (viewHolderFindViewHolderForAdapterPosition2 != null) {
                    View view = viewHolderFindViewHolderForAdapterPosition2.itemView;
                    if (i12 <= 0) {
                        i12 = R.string.fow;
                    }
                    view.setContentDescription(getString(i12));
                }
            }
        }
        if (i11 <= -1 || !C0628t2.f402f.d || this.mComponentFilter == null) {
            return;
        }
        if (f.f(this.mFilterDataList.get(i11).f12804p)) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition3 = this.mRecyclerView.findViewHolderForAdapterPosition(i11 + 1);
            if (viewHolderFindViewHolderForAdapterPosition3 != null) {
                BaseFilterItemAdapter.setCloudItemStringRes(viewHolderFindViewHolderForAdapterPosition3.itemView, this.mFilterTextView, this.mFilterDataList.get(i11).f12792a, new com.android.camera.module.pano.a(1, this, viewHolderFindViewHolderForAdapterPosition3));
                return;
            }
            return;
        }
        int i13 = this.mFilterDataList.get(i11).f12799k;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition4 = this.mRecyclerView.findViewHolderForAdapterPosition(i11 + 1);
        if (viewHolderFindViewHolderForAdapterPosition4 == null || !isAdded()) {
            return;
        }
        this.mEffectItemAdapter.setAccessible(viewHolderFindViewHolderForAdapterPosition4.itemView, i13, true, (i10 == 0 && i11 == 1) || (i10 == 1 && i11 == 0));
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    @SuppressLint({"NotifyDataSetChanged"})
    public void notifyThemeChanged(int i10, int i11) {
        BaseHeaderFilterItemAdapter baseHeaderFilterItemAdapter = this.mEffectItemAdapter;
        if (baseHeaderFilterItemAdapter != null) {
            baseHeaderFilterItemAdapter.setFlashHaloEnable(isFlashHaloEnable());
            this.mEffectItemAdapter.notifyDataSetChanged();
        }
        setSelectedIndicatorBackground();
        CombineSlideView combineSlideView = this.mCombineSlideView;
        if (combineSlideView != null) {
            combineSlideView.l(isFlashHaloEnable());
        }
    }

    @Override // android.view.View.OnClickListener
    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public void onClick(View view) {
        Integer num;
        Log.d(this.TAG, "onClick: ", new Object[0]);
        if (!this.mRecyclerView.isEnabled() || this.mComponentFilter == null || this.mFilterDataList == null || Z3.a.b() || !Z3.a.g() || (num = (Integer) view.getTag()) == null) {
            return;
        }
        int iIntValue = num.intValue();
        Log.d(this.TAG, O.c(new StringBuilder("click to change index, mCurIndex = "), this.mCurrentIndex, iIntValue, ", newIndex = "), new Object[0]);
        if (this.mCurrentIndex == iIntValue) {
            if (C0628t2.f402f.d && isAdded()) {
                view.sendAccessibilityEvent(32768);
            }
            if (!this.mSupportCloudFilter || !this.mNeedNetworkDownLoad || !Eh.a.d()) {
                return;
            }
        }
        BasePanelSnapHelper snapHelper = this.mRecyclerView.getSnapHelper();
        if (snapHelper != null) {
            this.mRecyclerView.setOnclickStatus(true);
            int[] iArrCalculateDistanceToFinalSnap = snapHelper.calculateDistanceToFinalSnap(this.mRecyclerView.getLayoutManager(), view);
            this.mRecyclerView.smoothScrollBy(iArrCalculateDistanceToFinalSnap[0], iArrCalculateDistanceToFinalSnap[1], new g());
            onFilterItemChange(iIntValue - 1, true);
        }
    }

    public /* bridge */ /* synthetic */ void onClickViewScaleValue(float f10, int i10) {
    }

    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    public void onFilterItemChange(int i10, boolean z4) {
        onFilterItemSelected(i10, true);
    }

    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public void onFilterItemSelected(int i10, boolean z4) {
        String str = this.TAG;
        StringBuilder sb2 = new StringBuilder("onFilterItemSelected: index = ");
        sb2.append(i10);
        sb2.append(", fromClick = ");
        sb2.append(z4);
        sb2.append(", mCurrentMode = ");
        sb2.append(this.mCurrentMode);
        sb2.append(", DataRepository.dataItemGlobal().getCurrentMode() = ");
        q qVarF = Z.a.f();
        sb2.append(qVarF.B(qVarF.f21573r));
        LogU.i(str, sb2.toString());
        if (this.mComponentFilter == null) {
            Log.e(this.TAG, "onFilterItemSelected: mComponentConfigPortraitStyleFilter = null", new Object[0]);
            return;
        }
        try {
            String str2 = this.mFilterDataList.get(i10).f12804p;
            this.mCurrentSelected.set(i10);
            if (f.f(str2)) {
                processCloudFilter(str2, i10);
                return;
            }
            int i11 = this.mFilterDataList.get(i10).f12799k;
            if (i11 > 0) {
                LogU.i(this.TAG, "onFilterItemSelected: filterId = " + str2 + " filterName = " + Global.getApplication().getString(i11));
            }
            this.mComponentRunningFilterSlide.f21770c = "100";
            setFilter(str2, i10, false);
        } catch (NumberFormatException e) {
            Log.e(this.TAG, "invalid filter id: " + e.getMessage(), new Object[0]);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.cv.FilterSelectViewCV.onFilterChangeListener
    public void onFilterStatsTracked(int i10, boolean z4) {
        List<d> list = this.mFilterDataList;
        if (i10 >= list.size() || i10 < 0) {
            Log.e(this.TAG, "onFilterStatsTracked ArrayIndexOutOfBoundsException", new Object[0]);
            return;
        }
        try {
            String str = list.get(i10).f12804p;
            if (f.f(str)) {
                trackCloudFilterChanged(list.get(i10).f12792a.f12785g, z4);
            } else {
                trackFilterChanged(Integer.parseInt(str), z4);
            }
        } catch (NumberFormatException unused) {
            Log.e(this.TAG, "onFilterStatsTracked format error", new Object[0]);
        }
    }

    public /* bridge */ /* synthetic */ boolean onInterceptOtherAction() {
        return false;
    }

    @Override // i2.InterfaceC2753i
    public void onManuallyDataChanged(String str, int i10) {
        if (str == null || str.isEmpty()) {
            return;
        }
        LogU.i(this.TAG, "onManuallyDataChanged: zoomValue=" + str + ", action=" + i10);
        showSlideTip();
        this.mComponentRunningFilterSlide.setComponentValue(this.mCurrentMode, str);
        setEffect(Integer.parseInt(this.mComponentFilter.getComponentValue(this.mCurrentMode)), Integer.parseInt(str));
        this.mCurrentSlideValue = str;
    }

    public void onScrollEnd(boolean z4, float f10, int i10) {
    }

    public void onScrollStart(float f10) {
    }

    public /* bridge */ /* synthetic */ void onTouchDownState(int i10) {
    }

    @Override // com.android.camera.ui.AbstractC1571c.e
    public void onTouchUpState(int i10) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_beauty_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(C1426a.c(Integer.parseInt(getFilterValue())), "attr_port");
        iVar.c(C1426a.d(Integer.parseInt(this.mCurrentSlideValue)), "attr_value");
        iVar.c("click", "attr_trigger_mode");
        iVar.d();
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.BaseViewPagerFragment
    public void onViewCreatedAndJumpOut() {
        super.onViewCreatedAndJumpOut();
        FilterSelectViewCV filterSelectViewCV = this.mRecyclerView;
        if (filterSelectViewCV != null) {
            filterSelectViewCV.stopScroll();
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.BaseViewPagerFragment
    public void onViewCreatedAndVisibleToUser(boolean z4) {
        super.onViewCreatedAndVisibleToUser(z4);
        setSelectedIndicatorBackground();
    }

    public void processCloudFilter(final String str, final int i10) {
        d dVar = this.mFilterDataList.get(i10);
        int i11 = Integer.parseInt(str);
        int filterNone = getFilterNone();
        com.android.camera.data.data.b bVar = dVar.f12792a;
        String str2 = this.TAG;
        StringBuilder sbI = A.N.i("onFilterItemSelected: filterId = ", str, " filterName = ");
        sbI.append(bVar.f12785g);
        LogU.i(str2, sbI.toString());
        int i12 = bVar.f12782a;
        if (i12 == 17 || i12 == 0 || i11 == filterNone) {
            this.mComponentRunningFilterSlide.f21770c = bVar.f12786h;
            setFilter(str, i10, false);
        } else {
            if (Eh.a.d()) {
                this.mNeedNetworkDownLoad = false;
                if (this.mCloudLiveDataList.isEmpty() || bVar.f12782a == 19) {
                    return;
                }
                j.a(dVar, this.mCloudLiveDataList.get(i10));
                this.mCloudLiveDataList.get(i10).observe(this, new Observer() { // from class: com.android.camera2.compat.theme.custom.mm.filter.b
                    @Override // androidx.view.Observer
                    public final void onChanged(Object obj) {
                        this.f17299a.lambda$processCloudFilter$8(i10, str, (d) obj);
                    }
                });
                return;
            }
            this.mNeedNetworkDownLoad = true;
            selectItem(i10 + 1);
            b4.c(getContext(), R.string.fqc, false);
            this.mComponentRunningFilterSlide.f21770c = bVar.f12786h;
            updateSlide(str, 0);
        }
    }

    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public void selectItem(int i10) {
        Log.d(this.TAG, C0644w3.i("selectItem ", i10), new Object[0]);
        if (i10 == -1 || this.mRecyclerView == null) {
            return;
        }
        int i11 = this.mCurrentIndex;
        this.mLastIndex = i11;
        this.mCurrentIndex = i10;
        notifyItemChanged(i11 - 1, i10 - 1);
    }

    @Override // com.android.camera2.compat.theme.custom.cv.FilterSelectViewCV.onFilterChangeListener
    public void setAccessibleWhenStateIdle() {
        notifyItemChanged(this.mLastIndex - 1, this.mCurrentIndex - 1);
    }

    public abstract void setEffect(int i10, int i11);

    public void setFilter(String str, int i10, boolean z4) {
        resetSlideTip();
        updateSlide(str, i10);
    }

    public void setSelectedIndicatorBackground() {
        Drawable drawable;
        if (this.mSelectedIndicator == null || getContext() == null || this.mEffectItemAdapter == null || (drawable = AppCompatResources.getDrawable(getContext(), this.mEffectItemAdapter.getIndicatorDrawable())) == null) {
            return;
        }
        drawable.setTint(this.mEffectItemAdapter.getIndicatorColor(isFlashHaloEnable()));
        this.mSelectedIndicator.setImageDrawable(drawable);
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment
    public void setSlideContentDescription() {
        this.mCombineSlideView.announceForAccessibility("");
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public void toRightOrLeftSlideView(boolean z4) {
        super.toRightOrLeftSlideView(z4);
        if (isAdded()) {
            int iFindFirstVisibleItemPosition = this.mLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = this.mLayoutManager.findLastVisibleItemPosition();
            int index = getIndex();
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), z4 ? R.anim.bn : R.anim.bo);
            if (z4 && index < iFindLastVisibleItemPosition && iFindLastVisibleItemPosition > -1) {
                animationLoadAnimation.setStartOffset(((long) (iFindLastVisibleItemPosition - index)) * 8);
            } else if (!z4 && index > iFindFirstVisibleItemPosition && iFindFirstVisibleItemPosition > -1) {
                animationLoadAnimation.setStartOffset(((long) (index - iFindFirstVisibleItemPosition)) * 8);
            }
            animationLoadAnimation.setInterpolator(new DecelerateInterpolator());
            this.mSelectedIndicator.startAnimation(animationLoadAnimation);
        }
    }

    public void trackCloudFilterChanged(String str, boolean z4) {
        G4.a.e("attr_filter", str, z4 ? "click" : "slide", "icon");
    }

    public void trackFilterChanged(int i10, boolean z4) {
        G4.a.e("attr_filter", C1426a.c(i10), z4 ? "click" : "slide", "icon");
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4GalleryMode(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mMasterFilterFrameLayout.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
        }
        layoutParams.width = C3290b.l();
        layoutParams.leftMargin = 0;
        layoutParams.height = getHeight();
        this.mMasterFilterFrameLayout.setLayoutParams(layoutParams);
        updateView4Normal(view, bundle);
        this.mSpringBackLayout.setScrollOrientation(1);
        this.mSpringBackLayout.setEdgeFlags(0);
        this.mRecyclerView.setAdapter(this.mEffectItemAdapter);
        this.mLayoutManager.setReverseLayout(false);
        this.mLayoutManager.setOrientation(0);
        this.mRecyclerView.setLayoutManager(this.mLayoutManager);
        this.mRecyclerView.init(this.mComponentFilter, this.mComponentFilter.findIndexOfValue(getFilterValue()), this);
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4LaptopMode(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mMasterFilterFrameLayout.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        }
        layoutParams.width = C3290b.l();
        layoutParams.leftMargin = 0;
        layoutParams.height = getHeight();
        layoutParams.gravity = 49;
        this.mMasterFilterFrameLayout.setLayoutParams(layoutParams);
        updateView4Normal(view, bundle);
        this.mSpringBackLayout.setScrollOrientation(1);
        this.mSpringBackLayout.setEdgeFlags(0);
        this.mRecyclerView.setAdapter(this.mEffectItemAdapter);
        this.mLayoutManager.setReverseLayout(false);
        this.mLayoutManager.setOrientation(0);
        this.mRecyclerView.setLayoutManager(this.mLayoutManager);
        this.mRecyclerView.init(this.mComponentFilter, this.mComponentFilter.findIndexOfValue(getFilterValue()), this);
    }

    public void updateSelectFilter(int i10) {
        View viewFindSnapView;
        FilterSelectViewCV filterSelectViewCV = this.mRecyclerView;
        if (filterSelectViewCV == null || !filterSelectViewCV.isEnabled() || this.mComponentFilter == null || this.mFilterDataList == null || Z3.a.b() || !Z3.a.g() || (viewFindSnapView = this.mRecyclerView.getSnapHelper().findSnapView(this.mLayoutManager)) == null) {
            return;
        }
        int i11 = 0;
        for (int size = this.mFilterDataList.size() - 1; size >= 0; size--) {
            if (i10 == Integer.parseInt(this.mFilterDataList.get(size).f12804p)) {
                i11 = size;
            }
        }
        int childAdapterPosition = this.mRecyclerView.getChildAdapterPosition(viewFindSnapView) - 1;
        if (i11 != childAdapterPosition || (this.mSupportCloudFilter && this.mNeedNetworkDownLoad && Eh.a.d())) {
            this.mRecyclerView.setOnclickStatus(true);
            if (this.mLayoutManager.canScrollHorizontally()) {
                this.mRecyclerView.smoothScrollBy(getResources().getDimensionPixelSize(R.dimen.ddo) * (-(childAdapterPosition - i11)), 0, new g());
            } else {
                this.mRecyclerView.smoothScrollBy(0, (getResources().getDimensionPixelSize(R.dimen.ddh) + getResources().getDimensionPixelSize(R.dimen.d65)) * (childAdapterPosition - i11), new g());
            }
            onFilterItemChange(i11, true);
        }
    }

    public void updateSlide(String str, int i10) {
        this.mCurrentSlideValue = this.mComponentRunningFilterSlide.g(this.mCurrentMode, Integer.parseInt(str));
        J j10 = this.mSlidingAdapter;
        s5.d dVar = new s5.d();
        dVar.f28267a = null;
        dVar.b = 0;
        dVar.f28268c = null;
        dVar.d = 2;
        dVar.f28269f = null;
        dVar.e = 5;
        j10.initDataList(dVar, ComponentRunningBeautyLevelMM.createBeautyData("pref_beautify_skin_smooth_ratio_key"), this.mComponentRunningFilterSlide.getDefaultValue(this.mCurrentMode));
        this.mCombineSlideView.f16018a.d(Math.round(this.mSlidingAdapter.mapValueToPosition(this.mCurrentSlideValue)), false);
        setCombineViewContentDescription(str);
        this.mComponentRunningFilterSlide.setComponentValue(this.mCurrentMode, this.mCurrentSlideValue);
        if (i10 == 0 || !isNeedShowSlideView()) {
            this.mCombineSlideView.setVisibility(8);
        } else {
            this.mCombineSlideView.setVisibility(0);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateView4Normal(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mSelectedIndicator.getLayoutParams();
        layoutParams.gravity = 49;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.ddc);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.ddd);
        int i10 = dimensionPixelSize2 - ((dimensionPixelSize2 - dimensionPixelSize) % 2);
        layoutParams.width = i10;
        layoutParams.height = i10;
        layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.ddh) - ((layoutParams.height - dimensionPixelSize) / 2);
        this.mSelectedIndicator.setLayoutParams(layoutParams);
        this.mSpringBackLayout.setEdgeFlags(0);
        this.mLayoutManager.setOrientation(0);
        this.mRecyclerView.setLayoutManager(this.mLayoutManager);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.mCombineSlideView.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = C3290b.l();
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public void updateView4Pad(View view, @Nullable Bundle bundle) {
        super.updateView4Pad(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mCombineSlideView.getLayoutParams();
        layoutParams.height = getResources().getDimensionPixelSize(R.dimen.d69);
        layoutParams.gravity = 16;
        layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.d6f);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.mMasterFilterFrameLayout.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) adjustItemWidthHeight(this.mSelectedIndicator, getContext());
        if (layoutParams3 == null) {
            return;
        }
        layoutParams3.gravity = 81;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.ddh) + getResources().getDimensionPixelSize(R.dimen.d65);
        layoutParams3.bottomMargin = ((dimensionPixelSize * 2) - (getResources().getDimensionPixelSize(R.dimen.ddh) + getResources().getDimensionPixelSize(R.dimen.ddc))) - getResources().getDimensionPixelSize(R.dimen.dvv);
        layoutParams2.topMargin = 0;
        layoutParams2.height = dimensionPixelSize * 5;
        layoutParams2.width = -2;
        layoutParams2.gravity = 80;
        if (C3290b.e()) {
            Context context = view.getContext();
            l.f(context, "context");
            layoutParams2.leftMargin = C3226a.e(context, R.dimen.bp5);
            layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.d4n);
        } else {
            layoutParams2.leftMargin = getResources().getDimensionPixelSize(R.dimen.ddf) + (C3294f.f28108n ? C3290b.p(4).left : C3290b.p(0).left);
        }
        ViewGroup.LayoutParams layoutParams4 = this.mRecyclerView.getLayoutParams();
        this.mRecyclerView.setPadding(0, 0, 0, 0);
        layoutParams4.height = -2;
        this.mSpringBackLayout.setScrollOrientation(2);
        this.mSpringBackLayout.setEdgeFlags(8);
        this.mMasterFilterFrameLayout.setLayoutParams(layoutParams2);
        this.mSelectedIndicator.setLayoutParams(layoutParams3);
        this.mRecyclerView.setAdapter(this.mEffectItemAdapter);
        this.mLayoutManager.setOrientation(1);
        this.mLayoutManager.setReverseLayout(true);
        this.mRecyclerView.setLayoutManager(this.mLayoutManager);
        this.mRecyclerView.init(this.mComponentFilter, this.mComponentFilter.findIndexOfValue(getFilterValue()), this);
        this.mCombineSlideView.setLayoutType(AbstractC1571c.b.b);
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public void updateView4SecondScreen(View view, @Nullable Bundle bundle) {
        super.updateView4SecondScreen(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mMasterFilterFrameLayout.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        layoutParams.height = -1;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.mSelectedIndicator.getLayoutParams();
        layoutParams2.gravity = 17;
        this.mSelectedIndicator.setLayoutParams(layoutParams2);
        layoutParams.gravity = 1;
        ViewGroup.LayoutParams layoutParams3 = this.mRecyclerView.getLayoutParams();
        layoutParams3.height = -1;
        layoutParams3.width = -2;
        this.mSpringBackLayout.setScrollOrientation(2);
        this.mSpringBackLayout.setEdgeFlags(8);
        this.mRecyclerView.setAdapter(this.mEffectItemAdapter);
        this.mLayoutManager.setOrientation(1);
        this.mLayoutManager.setReverseLayout(true);
        this.mRecyclerView.setLayoutManager(this.mLayoutManager);
        this.mRecyclerView.init(this.mComponentFilter, this.mComponentFilter.findIndexOfValue(getFilterValue()), this);
    }

    private String getCurrentType(String str) {
        for (d dVar : this.mFilterDataList) {
            if (Objects.equals(dVar.f12804p, str)) {
                if (f.f(str)) {
                    return dVar.f12792a.f12785g;
                }
                return Global.getApplication().getString(dVar.f12799k);
            }
        }
        return getResources().getString(R.string.g6f);
    }
}
