package com.android.camera2.compat.theme.custom.cv;

import A.C0624s3;
import A.P;
import A.b4;
import M.i;
import Mf.f;
import S3.g;
import T.a;
import T.b;
import V3.B;
import V3.InterfaceC1098u0;
import X3.d;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import b0.C1330w0;
import b0.K0;
import b0.L0;
import cc.C1439d;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.log.LogU;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.J;
import com.android.camera.ui.K;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.manually.adapter.PictureStyleTextAdapter;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import f0.Z;
import i2.InterfaceC2753i;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiConsumer;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentManualPictureStyleLegacy extends BaseViewPagerFragment implements InterfaceC2753i, View.OnClickListener, d {
    public static final int FRAGMENT_INFO = 16777214;
    public static final int STATE_HIDE = -1;
    public static final int STATE_SHOW = 1;
    protected c mComponentData;
    protected c mComponentRunningPictureStyle;
    protected String mCurrentValue;
    protected FrameLayout mItemsView;
    protected LinearLayoutManagerWrapper mLayoutManager;
    protected HashMap<String, c> mMap;
    protected RecyclerView mRecyclerView;
    protected LottieAnimationView mResetAnimation;
    protected ImageView mResetButton;
    protected View mRootView;
    protected K mSeekbarDecoration;
    protected View mSlideView;
    protected J mSlidingAdapter;
    protected PictureStyleTextAdapter mStyleAdapter;
    protected int mCurrentState = -1;
    protected int mCurrentIndex = 1;
    protected int mCurrentZoomIndex = 0;
    protected String mCurrentPictureStyleType = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
    protected List<com.android.camera.data.data.d> mTotalList = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onResetClick$0(String str, c cVar) {
        cVar.reset(this.mCurrentMode);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public void configFragmentData(b bVar) {
        super.configFragmentData(bVar);
        bVar.a(4, new int[0]);
        bVar.a(6, new int[0]);
        bVar.a(2, new int[0]);
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.BasePanelFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public T.a constructConfigItem() {
        a.C0102a c0102a = new a.C0102a();
        c0102a.f8491a = true;
        c0102a.b = false;
        c0102a.f8492c = true;
        c0102a.d = 10;
        return c0102a.a();
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public int getBottomMenuInfo() {
        return 227;
    }

    public HashMap<String, c> getChildComponentDataPairMap() {
        HashMap<String, c> map = new HashMap<>();
        map.put(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, (c) Z.a.a().v(K0.class));
        map.put(ExifInterface.GPS_MEASUREMENT_2D, (c) Z.a.a().v(C1330w0.class));
        map.put(ExifInterface.GPS_MEASUREMENT_3D, (c) Z.a.a().v(L0.class));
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

    @Override // com.android.camera.fragment.BasePanelFragment, V3.InterfaceC1074i
    public int getHeight() {
        return C3290b.w() + getResources().getDimensionPixelSize(R.dimen.dhr);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public int getLayoutResourceId() {
        return MiThemeCompat.getImpl().getOperationManual().getPictureStyleLayout();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public String getLogTag() {
        return "FragmentManualPictureStyleLegacy";
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public View getSeekbarView() {
        return this.mSlideView;
    }

    public boolean getShowDisplayString() {
        return true;
    }

    public void initData() {
        int currentIndex = getCurrentIndex();
        this.mCurrentIndex = currentIndex;
        PictureStyleTextAdapter pictureStyleTextAdapter = this.mStyleAdapter;
        if (pictureStyleTextAdapter != null) {
            pictureStyleTextAdapter.setSelectedPosition(currentIndex);
        }
        updateSlide();
    }

    public void initRecyclerView() {
        if (C3290b.U()) {
            this.mStyleAdapter.setVertical(true);
            this.mCurrentIndex = getCurrentIndex();
            this.mLayoutManager.setOrientation(1);
            this.mSeekbarDecoration.c(AbstractC1571c.b.b);
        } else {
            this.mStyleAdapter.setVertical(false);
            this.mCurrentIndex = getCurrentIndex();
            this.mLayoutManager.setOrientation(0);
            this.mSeekbarDecoration.c(AbstractC1571c.b.f16843a);
        }
        this.mRecyclerView.setLayoutManager(this.mLayoutManager);
        this.mRecyclerView.setAdapter(this.mStyleAdapter);
        updateSlide();
        reCheckManualParameterReset();
    }

    public void initResetButton(View view) {
        ImageView imageView = (ImageView) view.findViewById(R.id.manual_picture_style_reset);
        this.mResetButton = imageView;
        imageView.setTag(SessionDescription.SUPPORTED_SDP_VERSION);
        this.mResetButton.setOnClickListener(this);
        i.j(0.98f, this.mResetButton);
    }

    public void initStyleAdapter() {
        this.mTotalList.clear();
        this.mTotalList.addAll(this.mComponentRunningPictureStyle.getItems());
        this.mStyleAdapter = MiThemeCompat.getImpl().getOperationManual().getPictureStyleTextAdapter(getContext(), this.mCurrentMode, this.mTotalList, this.mMap, this, getShowDisplayString());
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(getContext(), "picture_style_list");
        this.mLayoutManager = linearLayoutManagerWrapper;
        linearLayoutManagerWrapper.setScrollEnabled(false);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        this.mRootView = view;
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.manual_picture_style_root_layout);
        this.mMap = getChildComponentDataPairMap();
        initResetButton(view);
        K seekbarDecoration = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarDecoration(getContext());
        this.mSeekbarDecoration = seekbarDecoration;
        this.mSlideView = seekbarDecoration.g();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(R.dimen.dhr));
        layoutParams.gravity = 80;
        viewGroup.addView(this.mSlideView, layoutParams);
        this.mItemsView = (FrameLayout) view.findViewById(R.id.manual_picture_style_items);
        this.mComponentRunningPictureStyle = getComponentRunningPictureStyle();
        c cVarRefreshPictureStyleView = refreshPictureStyleView();
        this.mComponentData = cVarRefreshPictureStyleView;
        J beautyLevelSeekbarAdapter = MiThemeCompat.getImpl().getOperationSeekbar().getBeautyLevelSeekbarAdapter(getContext(), cVarRefreshPictureStyleView.getValueDisplayStringNotFromResource(this.mCurrentMode), this);
        this.mSlidingAdapter = beautyLevelSeekbarAdapter;
        this.mSeekbarDecoration.a(beautyLevelSeekbarAdapter, getDegree());
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.manual_picture_style_recyclerview);
        this.mRecyclerView = recyclerView;
        recyclerView.setFocusable(false);
        this.mRecyclerView.setItemAnimator(null);
        initStyleAdapter();
        updateResetView();
        showSlideMaskView(true);
    }

    public void intSlideLayout() {
        this.mComponentData.getKey(this.mCurrentMode);
        List<com.android.camera.data.data.d> items = this.mComponentData.getItems();
        ArrayList arrayList = new ArrayList();
        Iterator<com.android.camera.data.data.d> it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().f12802n);
        }
        String valueDisplayStringNotFromResource = this.mComponentData.getValueDisplayStringNotFromResource(this.mCurrentMode);
        J j10 = this.mSlidingAdapter;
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
        c cVar = this.mComponentData;
        int i11 = this.mCurrentMode;
        j10.initDataList(dVar, arrayList, cVar.getValueDisplayStringNotFromResource(i11, cVar.getDefaultValue(i11)));
        this.mSeekbarDecoration.d(Math.round(this.mSlidingAdapter.mapValueToPosition(valueDisplayStringNotFromResource)), false);
        String string = getContext().getString(this.mComponentData.getDisplayTitleString());
        this.mCurrentValue = string;
        this.mSeekbarDecoration.setContentDescription(string);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    public void notifyLayoutChange() {
        super.notifyLayoutChange();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.c()) {
            return;
        }
        this.mRootView.setVisibility(4);
        showSlideMaskView(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (Z3.a.b()) {
            return;
        }
        if (view.getTag() instanceof String) {
            onResetClick();
        } else {
            onItemClick((com.android.camera.data.data.d) view.getTag());
        }
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    @Override // X3.d
    public /* bridge */ /* synthetic */ void onCustomWheelScroll(int i10, boolean z4) {
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        showSlideMaskView(false);
        super.onDestroyView();
    }

    @Override // com.android.camera.fragment.BaseFragment
    /* JADX INFO: renamed from: onExclusionCallback */
    public void lambda$exclusiveRequest$1(boolean z4) {
        super.lambda$exclusiveRequest$1(z4);
        if (z4) {
            return;
        }
        reCheckManualParameterReset();
    }

    public void onItemClick(com.android.camera.data.data.d dVar) {
        int iIndexOf = this.mTotalList.indexOf(dVar);
        if (TextUtils.equals(dVar.f12804p, this.mCurrentPictureStyleType)) {
            return;
        }
        this.mCurrentIndex = iIndexOf;
        String str = this.TAG;
        StringBuilder sbG = f.g(iIndexOf, "onItemSelected: index = ", ", value = ");
        sbG.append(dVar.f12804p);
        LogU.i(str, sbG.toString());
        this.mComponentRunningPictureStyle.setComponentValue(this.mCurrentMode, dVar.f12804p);
        this.mStyleAdapter.setSelectedPosition(this.mCurrentIndex);
        this.mStyleAdapter.notifyDataSetChanged();
        updateSlide();
    }

    @Override // i2.InterfaceC2753i
    public void onManuallyDataChanged(String str, int i10) {
        String str2;
        List<com.android.camera.data.data.d> items = this.mComponentData.getItems();
        int i11 = 0;
        while (true) {
            if (i11 >= items.size()) {
                str2 = str;
                break;
            } else {
                if (str.equals(items.get(i11).f12802n)) {
                    str2 = items.get(i11).f12804p;
                    break;
                }
                i11++;
            }
        }
        this.mCurrentValue = str2;
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A == null) {
            return;
        }
        String str3 = this.TAG;
        StringBuilder sbG = P.g("onManuallyDataChanged: zoomValue=", str2, ", oldValue= ", str, ",action=");
        sbG.append(i10);
        LogU.i(str3, sbG.toString());
        this.mComponentData.setComponentValue(this.mCurrentMode, str2);
        this.mStyleAdapter.notifyItemChanged(this.mCurrentIndex);
        interfaceC1098u0A.I7();
        updateResetView();
    }

    @Override // com.android.camera.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.mCurrentState = -1;
    }

    public void onResetClick() {
        LogU.i(this.TAG, "onResetClick");
        G4.a.c(167, "reset_picturestyle_click", "none");
        b4.c(getContext(), R.string.gl6, false);
        this.mMap.forEach(new BiConsumer() { // from class: com.android.camera2.compat.theme.custom.cv.a
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.f17259a.lambda$onResetClick$0((String) obj, (c) obj2);
            }
        });
        updateSlide();
        updateResetView();
        this.mStyleAdapter.notifyDataSetChanged();
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A == null) {
            return;
        }
        interfaceC1098u0A.I7();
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
    public void onViewCreatedAndVisibleToUser(boolean z4) {
        super.onViewCreatedAndVisibleToUser(z4);
        if (this.mCurrentState == 1) {
            PictureStyleTextAdapter pictureStyleTextAdapter = this.mStyleAdapter;
            if (pictureStyleTextAdapter != null) {
                pictureStyleTextAdapter.notifyDataSetChanged();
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
    public void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        K k10 = this.mSeekbarDecoration;
        if (k10 != null) {
            k10.e(i10);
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

    public c refreshPictureStyleView() {
        String componentValue = this.mComponentRunningPictureStyle.getComponentValue(this.mCurrentMode);
        this.mCurrentPictureStyleType = componentValue;
        PictureStyleTextAdapter pictureStyleTextAdapter = this.mStyleAdapter;
        if (pictureStyleTextAdapter != null) {
            pictureStyleTextAdapter.notifyDataSetChanged();
        }
        return this.mMap.get(componentValue);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public void register(S3.f fVar) {
        super.register(fVar);
        ((g) fVar).a(d.class, this);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(d.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        this.mRootView.setVisibility(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mRootView.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.height = getHeight();
        layoutParams.bottomMargin = C3290b.z() - getResources().getDimensionPixelSize(R.dimen.bya);
        layoutParams.gravity = 8388691;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.mSlideView.getLayoutParams();
        layoutParams2.height = getResources().getDimensionPixelSize(R.dimen.byb) * 2;
        layoutParams2.width = -1;
        layoutParams2.gravity = 80;
        layoutParams2.setMarginStart(0);
        this.mSlideView.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.mItemsView.getLayoutParams();
        layoutParams3.gravity = 8388659;
        layoutParams3.height = getResources().getDimensionPixelSize(R.dimen.bp_);
        layoutParams3.width = -1;
        layoutParams3.setMarginStart(0);
        this.mItemsView.setLayoutParams(layoutParams3);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.mResetButton.getLayoutParams();
        layoutParams4.gravity = 8388627;
        layoutParams4.width = -2;
        layoutParams4.height = -2;
        layoutParams4.setMarginStart(getResources().getDimensionPixelSize(R.dimen.d7s));
        this.mResetButton.setLayoutParams(layoutParams4);
        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.mRecyclerView.getLayoutParams();
        layoutParams5.gravity = 8388659;
        layoutParams5.height = -1;
        layoutParams5.width = -2;
        layoutParams5.setMarginStart(getResources().getDimensionPixelSize(R.dimen.dk1) + getResources().getDimensionPixelSize(R.dimen.d7s));
        this.mRecyclerView.setLayoutParams(layoutParams5);
        initRecyclerView();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        this.mRootView.setVisibility(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mRootView.getLayoutParams();
        layoutParams.width = C3290b.l();
        layoutParams.height = getHeight();
        layoutParams.gravity = 48;
        layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.c20) + getResources().getDimensionPixelSize(R.dimen.be6) + C3290b.E();
        this.mRootView.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.mSlideView.getLayoutParams();
        layoutParams2.height = getResources().getDimensionPixelSize(R.dimen.byb) * 2;
        layoutParams2.width = -1;
        layoutParams2.gravity = 48;
        layoutParams2.setMarginStart(0);
        layoutParams2.topMargin = getResources().getDimensionPixelSize(R.dimen.bp_);
        this.mSlideView.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.mItemsView.getLayoutParams();
        layoutParams3.gravity = 8388659;
        layoutParams3.height = getResources().getDimensionPixelSize(R.dimen.bp_);
        layoutParams3.width = -1;
        layoutParams3.setMarginStart(getResources().getDimensionPixelSize(R.dimen.c1z));
        this.mItemsView.setLayoutParams(layoutParams3);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.mResetButton.getLayoutParams();
        layoutParams4.gravity = 8388627;
        layoutParams4.width = -2;
        layoutParams4.height = -2;
        layoutParams4.setMarginStart(getResources().getDimensionPixelSize(R.dimen.d7s));
        this.mResetButton.setLayoutParams(layoutParams4);
        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.mRecyclerView.getLayoutParams();
        layoutParams5.gravity = 8388659;
        layoutParams5.width = -2;
        layoutParams5.height = -1;
        layoutParams5.setMarginStart(getResources().getDimensionPixelSize(R.dimen.dk1) + getResources().getDimensionPixelSize(R.dimen.d7s));
        this.mRecyclerView.setLayoutParams(layoutParams5);
        initRecyclerView();
    }

    public void updateResetView() {
        boolean zH = ((Z) this.mComponentRunningPictureStyle).h();
        this.mResetButton.setAlpha(zH ? 1.0f : 0.5f);
        this.mResetButton.setEnabled(zH);
    }

    public void updateSlide() {
        this.mComponentData = refreshPictureStyleView();
        intSlideLayout();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateView4Flip(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Flip(view, bundle, z4);
        ((FrameLayout.LayoutParams) view.getLayoutParams()).bottomMargin = (C3290b.z() - (z4 ? 0 : C3290b.w())) - getResources().getDimensionPixelSize(R.dimen.dhw);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateView4Normal(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.bottomMargin = (C3290b.z() - C3290b.w()) - getResources().getDimensionPixelSize(R.dimen.dhw);
        layoutParams.width = C3290b.l();
        layoutParams.height = getHeight();
        layoutParams.gravity = 81;
        view.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.mResetButton.getLayoutParams();
        layoutParams2.gravity = 8388627;
        layoutParams2.setMarginStart(getResources().getDimensionPixelSize(R.dimen.d7s));
        this.mResetButton.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.mRecyclerView.getLayoutParams();
        layoutParams3.gravity = 8388659;
        layoutParams3.setMarginStart(getResources().getDimensionPixelSize(R.dimen.dk1) + getResources().getDimensionPixelSize(R.dimen.d7s));
        this.mRecyclerView.setLayoutParams(layoutParams3);
        initRecyclerView();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @SuppressLint({"RtlHardcoded"})
    public void updateView4Pad(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mRootView.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.gravity = 83;
        this.mRootView.setVisibility(0);
        if (C3294f.f28108n) {
            layoutParams.height = C3290b.p(1).height();
            layoutParams.bottomMargin = (C3290b.p(1).height() / 2) - (getResources().getDimensionPixelSize(R.dimen.d4q) * 2);
        } else {
            layoutParams.bottomMargin = (C3290b.p(1).width() / 2) - (getResources().getDimensionPixelSize(R.dimen.d4q) * 2);
            layoutParams.height = C3290b.p(1).width();
        }
        this.mRootView.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.mSlideView.getLayoutParams();
        layoutParams2.height = (C3290b.p(4).height() / 2) - getResources().getDimensionPixelSize(R.dimen.d5_);
        layoutParams2.width = getResources().getDimensionPixelSize(R.dimen.d4s);
        layoutParams2.gravity = 19;
        layoutParams2.leftMargin = getResources().getDimensionPixelSize(R.dimen.d4r);
        this.mSlideView.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.mItemsView.getLayoutParams();
        layoutParams3.gravity = 19;
        layoutParams3.height = -2;
        layoutParams3.width = -1;
        layoutParams3.leftMargin = (C3294f.f28108n ? C3290b.p(4) : C3290b.p(0)).left;
        this.mItemsView.setLayoutParams(layoutParams3);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.mResetButton.getLayoutParams();
        layoutParams4.gravity = 83;
        layoutParams4.width = -2;
        layoutParams4.height = -2;
        layoutParams4.leftMargin = getResources().getDimensionPixelSize(R.dimen.d4p);
        this.mResetButton.setLayoutParams(layoutParams4);
        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.mRecyclerView.getLayoutParams();
        layoutParams5.gravity = 83;
        layoutParams5.height = -1;
        layoutParams5.width = -2;
        layoutParams5.leftMargin = getResources().getDimensionPixelSize(R.dimen.d4p);
        layoutParams5.bottomMargin = getResources().getDimensionPixelSize(R.dimen.dk1);
        this.mRecyclerView.setLayoutParams(layoutParams5);
        initRecyclerView();
    }

    public void updateViewBackgroundColor() {
    }
}
