package com.android.camera2.compat.theme.custom.cv;

import A.C0624s3;
import A.b4;
import Mf.f;
import V3.B;
import V3.InterfaceC1098u0;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import androidx.exifinterface.media.ExifInterface;
import b0.C1330w0;
import b0.K0;
import b0.L0;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.data.data.d;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.fragment.DefaultItemAnimator;
import com.android.camera.fragment.beauty.CenterLayoutManager;
import com.android.camera.log.LogU;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.EdgeSpringBackLayout;
import com.android.camera.ui.ZoomViewMM;
import com.android.camera2.compat.theme.custom.mm.beauty.ExtraSliderBeautyLevelAdapterMM;
import com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM;
import com.android.camera2.compat.theme.custom.mm.manually.adapter.PictureStyleAdapterMM;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import f0.Z;
import i2.InterfaceC2753i;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class BaseFragmentPortraitStyleCustom extends BaseViewPagerFragment implements MakeupSelectViewMM.onBeautyChangeListener, InterfaceC2753i, View.OnClickListener {
    public static final int FRAGMENT_INFO = 16777214;
    protected static final int HIDE_TIP = 1;
    public static final int STATE_HIDE = -1;
    public static final int STATE_SHOW = 1;
    protected LinearLayout mColorAdjustLayout;
    protected c mComponentData;
    protected c mComponentRunningPictureStyle;
    protected String mCurrentValue;
    protected PictureStyleAdapterMM.ItemPadding mItemPadding;
    protected CenterLayoutManager mLayoutManager;
    protected MakeupSelectViewMM mRecyclerView;
    protected View mRootView;
    protected ViewGroup mSlideLayout;
    protected ZoomViewMM mSlideView;
    protected ExtraSliderBeautyLevelAdapterMM mSlidingAdapter;
    protected EdgeSpringBackLayout mSpringBackLayout;
    protected PictureStyleAdapterMM mStyleAdapter;
    protected int mCurrentState = -1;
    protected int mCurrentIndex = 1;
    protected int mCurrentZoomIndex = 0;
    protected String mCurrentPictureStyleType = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
    protected List<d> mTotalList = new ArrayList();
    protected List<d> mPadTotalList = new ArrayList();
    protected List<d> mNormalTotalList = new ArrayList();
    protected List<d> mSubList = new ArrayList();
    protected int mInitDegree = 0;
    protected Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.android.camera2.compat.theme.custom.cv.BaseFragmentPortraitStyleCustom.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            BaseFragmentPortraitStyleCustom.this.resetSlideTip();
        }
    };

    private void initRecyclerView() {
        PictureStyleAdapterMM.ItemPadding itemPadding;
        this.mTotalList.clear();
        if (C3290b.U()) {
            this.mTotalList.addAll(this.mPadTotalList);
            this.mStyleAdapter.setData(this.mTotalList);
            int currentIndex = getCurrentIndex();
            this.mCurrentIndex = currentIndex;
            this.mStyleAdapter.setSelectedPosition(currentIndex);
            this.mLayoutManager.setOrientation(1);
            itemPadding = new PictureStyleAdapterMM.ItemPadding(getContext());
            this.mStyleAdapter.setVertical(true);
            this.mSlideView.setLayoutType(AbstractC1571c.b.b);
        } else {
            this.mTotalList.addAll(this.mNormalTotalList);
            this.mStyleAdapter.setData(this.mTotalList);
            int currentIndex2 = getCurrentIndex();
            this.mCurrentIndex = currentIndex2;
            this.mStyleAdapter.setSelectedPosition(currentIndex2);
            this.mLayoutManager.setOrientation(0);
            itemPadding = new PictureStyleAdapterMM.ItemPadding(getContext());
            this.mStyleAdapter.setVertical(false);
            this.mSlideView.setLayoutType(AbstractC1571c.b.f16843a);
        }
        PictureStyleAdapterMM.ItemPadding itemPadding2 = this.mItemPadding;
        if (itemPadding2 != null) {
            this.mRecyclerView.removeItemDecoration(itemPadding2);
        }
        this.mItemPadding = itemPadding;
        this.mRecyclerView.addItemDecoration(itemPadding);
        this.mStyleAdapter.setRotation(getDegree());
        this.mRecyclerView.setLayoutManager(this.mLayoutManager);
        this.mRecyclerView.init(this.mCurrentIndex, C3290b.l(), this);
        this.mRecyclerView.setAdapter(this.mStyleAdapter);
        updateSlide();
        reCheckManualParameterReset();
    }

    private void intSlideLayout() {
        this.mColorAdjustLayout.setVisibility(8);
        this.mSlideLayout.setVisibility(0);
        this.mComponentData.getKey(this.mCurrentMode);
        List<d> items = this.mComponentData.getItems();
        ArrayList arrayList = new ArrayList();
        Iterator<d> it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().f12802n);
        }
        ExtraSliderBeautyLevelAdapterMM extraSliderBeautyLevelAdapterMM = this.mSlidingAdapter;
        int i10 = arrayList.size() < 4 ? 1 : 0;
        s5.d dVar = new s5.d();
        dVar.f28267a = null;
        dVar.b = 0;
        dVar.f28268c = null;
        dVar.d = i10;
        dVar.f28269f = null;
        dVar.e = 0;
        if (i10 == 2) {
            dVar.e = 2;
        } else if (i10 == 1) {
            dVar.e = 4;
        }
        extraSliderBeautyLevelAdapterMM.initDataList(dVar, arrayList, this.mComponentData.getDefaultValue(this.mCurrentMode));
        this.mSlideView.j(Math.round(this.mSlidingAdapter.mapValueToPosition(this.mComponentData.getComponentValue(this.mCurrentMode))));
        String string = getContext().getString(this.mComponentData.getDisplayTitleString());
        this.mCurrentValue = string;
        this.mSlideView.setContentDescription(string);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private void onItemClick(d dVar) {
        if (TextUtils.equals(dVar.f12804p, SessionDescription.SUPPORTED_SDP_VERSION)) {
            onResetClick();
            return;
        }
        int iIndexOf = this.mTotalList.indexOf(dVar);
        if (TextUtils.equals(dVar.f12804p, this.mCurrentPictureStyleType)) {
            return;
        }
        this.mRecyclerView.setOnclickStatus(true);
        this.mCurrentIndex = iIndexOf;
        String str = this.TAG;
        StringBuilder sbG = f.g(iIndexOf, "onItemSelected: index = ", ", value = ");
        sbG.append(dVar.f12804p);
        LogU.i(str, sbG.toString());
        this.mComponentRunningPictureStyle.setComponentValue(this.mCurrentMode, dVar.f12804p);
        this.mStyleAdapter.setSelectedPosition(this.mCurrentIndex);
        this.mStyleAdapter.notifyDataSetChanged();
        updateSlide();
        this.mLayoutManager.a(this.mRecyclerView, this.mCurrentIndex);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private void onResetClick() {
        LogU.i(this.TAG, "onResetClick");
        G4.a.c(167, "reset_picturestyle_click", "none");
        b4.c(getContext(), R.string.gl6, false);
        ((K0) Z.a.a().v(K0.class)).reset(this.mCurrentMode);
        ((C1330w0) Z.a.a().v(C1330w0.class)).reset(this.mCurrentMode);
        ((L0) Z.a.a().v(L0.class)).reset(this.mCurrentMode);
        this.mCurrentPictureStyleType = SessionDescription.SUPPORTED_SDP_VERSION;
        updateSlide();
        resetSlideTip();
        this.mStyleAdapter.notifyDataSetChanged();
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A == null) {
            return;
        }
        interfaceC1098u0A.I7();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM.onBeautyChangeListener
    public void closeExtraNoneBeauty() {
    }

    public HashMap<String, Pair<c, c>> getChildComponentDataPairMap() {
        HashMap<String, Pair<c, c>> map = new HashMap<>();
        map.put(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, new Pair<>((c) Z.a.a().v(K0.class), null));
        map.put(ExifInterface.GPS_MEASUREMENT_2D, new Pair<>((c) Z.a.a().v(C1330w0.class), null));
        map.put(ExifInterface.GPS_MEASUREMENT_3D, new Pair<>((c) Z.a.a().v(L0.class), null));
        return map;
    }

    public c getComponentRunningPictureStyle() {
        return (c) Z.a.i().v(Z.class);
    }

    public int getCurrentIndex() {
        String componentValue = this.mComponentRunningPictureStyle.getComponentValue(this.mCurrentMode);
        for (int i10 = 0; i10 < this.mTotalList.size(); i10++) {
            if (this.mTotalList.get(i10).f12804p.equals(componentValue)) {
                return i10;
            }
        }
        return 1;
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public int getB() {
        return 16777214;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public int getLayoutResourceId() {
        return C3290b.U() ? R.layout.ecv : R.layout.ect;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public String getLogTag() {
        return "BaseFragmentPortraitStyleCustom";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM.onBeautyChangeListener
    public int getOnClickIndex() {
        return 0;
    }

    public void initData() {
        int currentIndex = getCurrentIndex();
        this.mCurrentIndex = currentIndex;
        PictureStyleAdapterMM pictureStyleAdapterMM = this.mStyleAdapter;
        if (pictureStyleAdapterMM != null) {
            pictureStyleAdapterMM.setSelectedPosition(currentIndex);
        }
        updateSlide();
    }

    public void initStyleAdapter() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.mComponentRunningPictureStyle.getItems());
        if (arrayList.size() > 0) {
            this.mSubList.add((d) arrayList.get(0));
        }
        this.mNormalTotalList.addAll(arrayList);
        List<d> list = this.mNormalTotalList;
        d dVar = new d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "null";
        list.add(dVar);
        List<d> list2 = this.mPadTotalList;
        d dVar2 = new d();
        dVar2.f12793c = -1;
        dVar2.d = -1;
        dVar2.e = -1;
        dVar2.f12794f = -1;
        dVar2.f12797i = -1;
        dVar2.f12798j = -1;
        dVar2.f12799k = -1;
        dVar2.f12814z = 0;
        dVar2.f12804p = "null";
        list2.add(dVar2);
        Collections.reverse(arrayList);
        this.mPadTotalList.addAll(arrayList);
        this.mTotalList.addAll(this.mNormalTotalList);
        PictureStyleAdapterMM pictureStyleAdapterMM = new PictureStyleAdapterMM(getContext(), this.mTotalList, this.mSubList, this.mCurrentMode, this.mComponentRunningPictureStyle, getChildComponentDataPairMap(), this);
        this.mStyleAdapter = pictureStyleAdapterMM;
        pictureStyleAdapterMM.setRotation(getDegree());
        this.mInitDegree = getDegree();
        CenterLayoutManager centerLayoutManager = new CenterLayoutManager(getContext());
        this.mLayoutManager = centerLayoutManager;
        centerLayoutManager.f13633a = true;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        this.mRootView = view;
        this.mSlideLayout = (ViewGroup) view.findViewById(R.id.manual_picture_style_slide_layout);
        resetSlideTip();
        this.mSlideView = (ZoomViewMM) this.mSlideLayout.findViewById(R.id.manual_picture_style_single_slidebar);
        this.mSpringBackLayout = (EdgeSpringBackLayout) view.findViewById(R.id.picture_style_list_layout_mm);
        this.mComponentRunningPictureStyle = getComponentRunningPictureStyle();
        c cVarRefreshPictureStyleView = refreshPictureStyleView();
        this.mComponentData = cVarRefreshPictureStyleView;
        ExtraSliderBeautyLevelAdapterMM extraSliderBeautyLevelAdapterMM = new ExtraSliderBeautyLevelAdapterMM(getContext(), cVarRefreshPictureStyleView.getComponentValue(this.mCurrentMode), this);
        this.mSlidingAdapter = extraSliderBeautyLevelAdapterMM;
        this.mSlideView.i(extraSliderBeautyLevelAdapterMM, getDegree());
        this.mColorAdjustLayout = (LinearLayout) view.findViewById(R.id.manual_picture_style_color_layout);
        MakeupSelectViewMM makeupSelectViewMM = (MakeupSelectViewMM) view.findViewById(R.id.picture_style_list_mm);
        this.mRecyclerView = makeupSelectViewMM;
        makeupSelectViewMM.setFocusable(false);
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setChangeDuration(150L);
        defaultItemAnimator.setMoveDuration(150L);
        defaultItemAnimator.setAddDuration(150L);
        this.mRecyclerView.setItemAnimator(defaultItemAnimator);
        initStyleAdapter();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    public void notifyLayoutChange() {
        super.notifyLayoutChange();
        this.mRootView.setVisibility(4);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM.onBeautyChangeListener
    public void onBeautyItemChange(int i10) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (Z3.a.b()) {
            return;
        }
        onItemClick((d) view.getTag());
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    @Override // i2.InterfaceC2753i
    public void onManuallyDataChanged(String str, int i10) {
        this.mCurrentValue = str;
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A == null) {
            return;
        }
        LogU.i(this.TAG, "onManuallyDataChanged: zoomValue=" + str + ", action=" + i10);
        showBeautyTip(this.mComponentData.getItems().get(this.mCurrentZoomIndex).f12802n);
        this.mComponentData.setComponentValue(this.mCurrentMode, str);
        MakeupSelectViewMM makeupSelectViewMM = this.mRecyclerView;
        if (makeupSelectViewMM != null && this.mStyleAdapter != null && makeupSelectViewMM.findViewHolderForAdapterPosition(this.mCurrentIndex) != null) {
            PictureStyleAdapterMM pictureStyleAdapterMM = this.mStyleAdapter;
            int i11 = this.mCurrentIndex;
            pictureStyleAdapterMM.notifyProcess(i11, this.mRecyclerView.findViewHolderForAdapterPosition(i11).itemView);
        }
        interfaceC1098u0A.I7();
    }

    @Override // com.android.camera.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.mCurrentState = -1;
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.mCurrentState == 1) {
            return;
        }
        this.mCurrentState = 1;
        initData();
        reCheckManualParameterReset();
        updateViewBackgroundColor();
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public void onViewCreatedAndJumpOut() {
        super.onViewCreatedAndJumpOut();
        setClickEnable(false);
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    @SuppressLint({"NotifyDataSetChanged"})
    public void onViewCreatedAndVisibleToUser(boolean z4) {
        super.onViewCreatedAndVisibleToUser(z4);
        if (this.mCurrentState == 1) {
            PictureStyleAdapterMM pictureStyleAdapterMM = this.mStyleAdapter;
            if (pictureStyleAdapterMM != null) {
                pictureStyleAdapterMM.notifyDataSetChanged();
                return;
            }
            return;
        }
        this.mCurrentState = 1;
        initData();
        reCheckManualParameterReset();
        updateViewBackgroundColor();
        setClickEnable(true);
    }

    @Override // i2.InterfaceC2753i
    public void onZoomItemSlideOn(int i10, boolean z4, int i11) {
        if (isAdded()) {
            this.mCurrentZoomIndex = i10;
            C0624s3.a().i(0.5f, 8);
            C1439d.f().b();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (this.mCurrentState == -1 || (i11 & 256) == 256) {
            return;
        }
        onBackEvent(4);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @SuppressLint({"NotifyDataSetChanged"})
    public void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        PictureStyleAdapterMM pictureStyleAdapterMM = this.mStyleAdapter;
        if (pictureStyleAdapterMM != null) {
            pictureStyleAdapterMM.setRotation(i10);
            this.mStyleAdapter.notifyDataSetChanged();
        }
        ZoomViewMM zoomViewMM = this.mSlideView;
        if (zoomViewMM != null) {
            zoomViewMM.setRotate(i10);
        }
    }

    public void reCheckManualParameterReset() {
        B bA;
        if (C3290b.U() || (bA = B.a()) == null) {
            return;
        }
        bA.a6();
        bA.Ah(true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c refreshPictureStyleView() {
        byte b;
        String componentValue = this.mComponentRunningPictureStyle.getComponentValue(this.mCurrentMode);
        this.mCurrentPictureStyleType = componentValue;
        switch (componentValue.hashCode()) {
            case 49:
                b = !componentValue.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? (byte) -1 : (byte) 1;
                break;
            case 50:
                if (componentValue.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                    b = 2;
                    break;
                }
                break;
            case 51:
                if (componentValue.equals(ExifInterface.GPS_MEASUREMENT_3D)) {
                    b = 3;
                    break;
                }
                break;
        }
        return b != 2 ? b != 3 ? (c) Z.a.a().v(K0.class) : (c) Z.a.a().v(L0.class) : (c) Z.a.a().v(C1330w0.class);
    }

    public void resetSlideTip() {
        this.mHandler.removeMessages(1);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM.onBeautyChangeListener
    public void setAccessibleWhenStateIdle() {
    }

    public void showBeautyTip(String str) {
        this.mHandler.removeMessages(1);
        this.mHandler.sendEmptyMessageDelayed(1, 1000L);
    }

    public void updateSlide() {
        this.mComponentData = refreshPictureStyleView();
        intSlideLayout();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @SuppressLint({"RtlHardcoded"})
    public void updateView(View view, @Nullable Bundle bundle) {
        this.mRootView.setVisibility(0);
        View viewFindViewById = view.findViewById(R.id.manual_picture_style_root_layout);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewFindViewById.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.mColorAdjustLayout.getLayoutParams();
        ViewGroup.LayoutParams layoutParams3 = this.mRecyclerView.getLayoutParams();
        if (C3290b.U()) {
            this.mSpringBackLayout.setScrollOrientation(2);
            this.mSpringBackLayout.setEdgeFlags(10);
            layoutParams.gravity = 83;
            layoutParams3.height = -2;
            layoutParams3.width = getResources().getDimensionPixelSize(R.dimen.cc1);
            layoutParams2.height = layoutParams3.height;
            this.mColorAdjustLayout.setOrientation(1);
            this.mColorAdjustLayout.setGravity(19);
        } else if (C3290b.P()) {
            this.mSpringBackLayout.setScrollOrientation(1);
            this.mSpringBackLayout.setEdgeFlags(0);
            this.mColorAdjustLayout.setOrientation(0);
            this.mColorAdjustLayout.setGravity(81);
        } else {
            this.mSpringBackLayout.setScrollOrientation(1);
            this.mSpringBackLayout.setEdgeFlags(0);
            this.mColorAdjustLayout.setOrientation(0);
            this.mColorAdjustLayout.setGravity(81);
            layoutParams.leftMargin = 0;
            layoutParams.bottomMargin = getContext().getResources().getDimensionPixelSize(R.dimen.bco);
            layoutParams.width = C3290b.l();
            layoutParams.gravity = 81;
            layoutParams.height = getResources().getDimensionPixelSize(R.dimen.d84);
        }
        viewFindViewById.setLayoutParams(layoutParams);
        this.mRecyclerView.setLayoutParams(layoutParams3);
        this.mColorAdjustLayout.setLayoutParams(layoutParams2);
        initRecyclerView();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public void updateViewBackgroundColor() {
        this.mStyleAdapter.setRotation(getDegree());
        this.mStyleAdapter.notifyDataSetChanged();
    }
}
