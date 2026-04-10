package com.android.camera2.compat.theme.custom.mm.manually;

import A.C0624s3;
import A.b4;
import V3.InterfaceC1098u0;
import android.text.TextUtils;
import android.view.View;
import androidx.core.util.Pair;
import b0.C1324t0;
import b0.C1334y0;
import b0.H0;
import b0.J0;
import b0.N0;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.fragment.beauty.CenterLayoutManager;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.custom.cv.BaseFragmentPortraitStyleCustom;
import com.android.camera2.compat.theme.custom.mm.beauty.ExtraSliderBeautyLevelAdapterMM;
import com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM;
import com.android.camera2.compat.theme.custom.mm.manually.adapter.PictureStyleAdapterMM;
import com.android.camera2.compat.theme.custom.mm.manually.adapter.PortraitStyleAdapterMM;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import f0.c0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentManualPortraitStyleCustom extends BaseFragmentPortraitStyleCustom implements View.OnClickListener {
    public static final int FRAGMENT_INFO = 206;
    private static final String TAG = "FragmentManualPortraitStyleCustom";
    protected String mCurrentPortraitStyleType = "7";

    private void intSlideLayout() {
        int i10;
        int i11;
        this.mSlideView.setEnabled(true);
        this.mSlideLayout.setVisibility(0);
        this.mColorAdjustLayout.setVisibility(8);
        String key = this.mComponentData.getKey(this.mCurrentMode);
        boolean z4 = (key.contains("pref_street_style_dark_key") || key.contains("pref_street_style_noise_key")) ? false : true;
        ArrayList arrayList = new ArrayList();
        if (z4) {
            i10 = -50;
            i11 = 50;
        } else {
            i10 = 0;
            i11 = 100;
        }
        int i12 = (i11 - i10) / 100;
        for (int i13 = 0; i13 < 101; i13++) {
            arrayList.add(String.valueOf((i13 * i12) + i10));
        }
        String componentValue = this.mComponentData.getComponentValue(this.mCurrentMode);
        ExtraSliderBeautyLevelAdapterMM extraSliderBeautyLevelAdapterMM = this.mSlidingAdapter;
        int i14 = arrayList.size() < 4 ? 1 : 0;
        s5.d dVar = new s5.d();
        dVar.f28267a = null;
        dVar.b = 0;
        dVar.f28268c = null;
        dVar.d = i14;
        dVar.f28269f = null;
        dVar.e = 0;
        if (i14 == 2) {
            dVar.e = 2;
        } else if (i14 == 1) {
            dVar.e = 4;
        }
        extraSliderBeautyLevelAdapterMM.initDataList(dVar, arrayList, this.mComponentData.getDefaultValue(this.mCurrentMode));
        this.mSlideView.j(Math.round(this.mSlidingAdapter.mapValueToPosition(componentValue)));
        String string = getContext().getString(this.mComponentData.getDisplayTitleString());
        this.mCurrentValue = string;
        this.mSlideView.setContentDescription(string);
    }

    private void onItemClick(com.android.camera.data.data.d dVar) {
        int iIndexOf = 0;
        if (TextUtils.equals(dVar.f12804p, SessionDescription.SUPPORTED_SDP_VERSION)) {
            onResetClick();
            return;
        }
        if (TextUtils.equals(dVar.f12804p, this.mCurrentPortraitStyleType)) {
            return;
        }
        String str = dVar.f12804p;
        str.getClass();
        switch (str) {
            case "7":
            case "8":
            case "9":
            case "10":
            case "11":
                iIndexOf = this.mTotalList.indexOf(dVar);
                break;
        }
        this.mStyleAdapter.setSelectedPosition(iIndexOf);
        this.mRecyclerView.setOnclickStatus(true);
        this.mCurrentIndex = iIndexOf;
        StringBuilder sbG = Mf.f.g(iIndexOf, "onItemSelected: index = ", ", value = ");
        sbG.append(dVar.f12804p);
        LogU.i(TAG, sbG.toString());
        this.mComponentRunningPictureStyle.setComponentValue(this.mCurrentMode, dVar.f12804p);
        this.mStyleAdapter.notifyDataSetChanged();
        updateSlide();
        this.mLayoutManager.a(this.mRecyclerView, this.mCurrentIndex);
    }

    private void onResetClick() {
        LogU.i(TAG, "onResetClick");
        b4.c(getContext(), R.string.gl7, false);
        ((C1324t0) Z.a.a().v(C1324t0.class)).reset(this.mCurrentMode);
        ((N0) Z.a.a().v(N0.class)).reset(this.mCurrentMode);
        ((J0) Z.a.a().v(J0.class)).reset(this.mCurrentMode);
        ((H0) Z.a.a().v(H0.class)).reset(this.mCurrentMode);
        ((C1334y0) Z.a.a().v(C1334y0.class)).reset(this.mCurrentMode);
        this.mCurrentPortraitStyleType = SessionDescription.SUPPORTED_SDP_VERSION;
        updateSlide();
        resetSlideTip();
        this.mStyleAdapter.notifyDataSetChanged();
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A == null) {
            return;
        }
        interfaceC1098u0A.b6();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public boolean autoSwitchLayoutParams() {
        return true;
    }

    @Override // com.android.camera2.compat.theme.custom.cv.BaseFragmentPortraitStyleCustom
    public HashMap<String, Pair<com.android.camera.data.data.c, com.android.camera.data.data.c>> getChildComponentDataPairMap() {
        HashMap<String, Pair<com.android.camera.data.data.c, com.android.camera.data.data.c>> map = new HashMap<>();
        map.put("7", new Pair<>((com.android.camera.data.data.c) Z.a.a().v(C1324t0.class), null));
        map.put("8", new Pair<>((com.android.camera.data.data.c) Z.a.a().v(N0.class), null));
        map.put("9", new Pair<>((com.android.camera.data.data.c) Z.a.a().v(J0.class), null));
        map.put("10", new Pair<>((com.android.camera.data.data.c) Z.a.a().v(H0.class), null));
        map.put("11", new Pair<>((com.android.camera.data.data.c) Z.a.a().v(C1334y0.class), null));
        return map;
    }

    @Override // com.android.camera2.compat.theme.custom.cv.BaseFragmentPortraitStyleCustom
    public com.android.camera.data.data.c getComponentRunningPictureStyle() {
        return (com.android.camera.data.data.c) Z.a.i().v(c0.class);
    }

    @Override // com.android.camera2.compat.theme.custom.cv.BaseFragmentPortraitStyleCustom
    public void initStyleAdapter() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.mComponentRunningPictureStyle.getItems());
        if (arrayList.size() > 1) {
            this.mSubList.clear();
            this.mSubList.add((com.android.camera.data.data.d) arrayList.get(0));
            this.mSubList.add((com.android.camera.data.data.d) arrayList.get(1));
            arrayList.remove(0);
        }
        this.mNormalTotalList.clear();
        this.mNormalTotalList.addAll(arrayList);
        List<com.android.camera.data.data.d> list = this.mNormalTotalList;
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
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
        this.mPadTotalList.clear();
        List<com.android.camera.data.data.d> list2 = this.mPadTotalList;
        com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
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
        PortraitStyleAdapterMM portraitStyleAdapterMM = new PortraitStyleAdapterMM(getContext(), this.mTotalList, this.mSubList, this.mCurrentMode, this.mComponentRunningPictureStyle, getChildComponentDataPairMap(), this);
        this.mStyleAdapter = portraitStyleAdapterMM;
        portraitStyleAdapterMM.setRotation(getDegree());
        this.mInitDegree = getDegree();
        this.mRecyclerView.setAdapter(this.mStyleAdapter);
        CenterLayoutManager centerLayoutManager = new CenterLayoutManager(getContext());
        this.mLayoutManager = centerLayoutManager;
        centerLayoutManager.f13633a = true;
    }

    public boolean onBackClick() {
        return false;
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.Y
    public boolean onBackEvent(int i10) {
        if (i10 == 3) {
            return false;
        }
        return (i10 == 2 || i10 == 1) && onBackClick();
    }

    @Override // com.android.camera2.compat.theme.custom.cv.BaseFragmentPortraitStyleCustom, com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM.onBeautyChangeListener
    public void onBeautyItemChange(int i10) {
        int i11 = i10 + 1;
        if (this.mCurrentIndex == i11) {
            return;
        }
        this.mCurrentIndex = i11;
        this.mStyleAdapter.setSelectedPosition(i11);
        com.android.camera.data.data.d dVar = this.mTotalList.get(i11);
        StringBuilder sbG = Mf.f.g(i11, "onBeautyItemChange: index = ", ", value = ");
        sbG.append(dVar.f12804p);
        LogU.i(TAG, sbG.toString());
        this.mComponentRunningPictureStyle.setComponentValue(this.mCurrentMode, dVar.f12804p);
        updateSlide();
        this.mStyleAdapter.notifyDataSetChanged();
    }

    @Override // com.android.camera2.compat.theme.custom.cv.BaseFragmentPortraitStyleCustom, android.view.View.OnClickListener
    public void onClick(View view) {
        if (Z3.a.b()) {
            return;
        }
        com.android.camera.data.data.d dVar = (com.android.camera.data.data.d) view.getTag();
        onItemClick(dVar);
        if (dVar.f12804p == "-1") {
            onBackClick();
        }
    }

    @Override // com.android.camera2.compat.theme.custom.cv.BaseFragmentPortraitStyleCustom, V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    @Override // com.android.camera2.compat.theme.custom.cv.BaseFragmentPortraitStyleCustom, i2.InterfaceC2753i
    public void onManuallyDataChanged(String str, int i10) {
        this.mCurrentValue = str;
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A == null) {
            return;
        }
        showBeautyTip(str);
        this.mComponentData.setComponentValue(this.mCurrentMode, str);
        MakeupSelectViewMM makeupSelectViewMM = this.mRecyclerView;
        if (makeupSelectViewMM != null && this.mStyleAdapter != null && makeupSelectViewMM.findViewHolderForAdapterPosition(this.mCurrentIndex) != null) {
            PictureStyleAdapterMM pictureStyleAdapterMM = this.mStyleAdapter;
            int i11 = this.mCurrentIndex;
            pictureStyleAdapterMM.notifyProcess(i11, this.mRecyclerView.findViewHolderForAdapterPosition(i11).itemView);
        }
        interfaceC1098u0A.b6();
    }

    @Override // com.android.camera2.compat.theme.custom.cv.BaseFragmentPortraitStyleCustom, i2.InterfaceC2753i
    public void onZoomItemSlideOn(int i10, boolean z4, int i11) {
        if (isAdded()) {
            C0624s3.a().i(0.5f, 8);
            if (i11 == 0 || 2 == i11) {
                C1439d.f().b();
            }
        }
    }

    @Override // com.android.camera2.compat.theme.custom.cv.BaseFragmentPortraitStyleCustom, com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        PictureStyleAdapterMM pictureStyleAdapterMM = this.mStyleAdapter;
        if (pictureStyleAdapterMM != null) {
            pictureStyleAdapterMM.setRotation(i10);
            this.mStyleAdapter.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    @Override // com.android.camera2.compat.theme.custom.cv.BaseFragmentPortraitStyleCustom
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.android.camera.data.data.c refreshPictureStyleView() {
        byte b;
        String componentValue = this.mComponentRunningPictureStyle.getComponentValue(this.mCurrentMode);
        this.mCurrentPortraitStyleType = componentValue;
        PictureStyleAdapterMM pictureStyleAdapterMM = this.mStyleAdapter;
        if (pictureStyleAdapterMM != null) {
            pictureStyleAdapterMM.setRotation(getDegree());
            this.mStyleAdapter.notifyDataSetChanged();
        }
        int iHashCode = componentValue.hashCode();
        if (iHashCode != 1567) {
            if (iHashCode != 1568) {
                switch (iHashCode) {
                    case 55:
                        b = !componentValue.equals("7") ? (byte) -1 : (byte) 1;
                        break;
                    case 56:
                        if (componentValue.equals("8")) {
                            b = 2;
                            break;
                        }
                        break;
                    case 57:
                        if (componentValue.equals("9")) {
                            b = 3;
                            break;
                        }
                        break;
                }
            } else if (componentValue.equals("11")) {
                b = 5;
            }
        } else if (componentValue.equals("10")) {
            b = 4;
        }
        return b != 2 ? b != 3 ? b != 4 ? b != 5 ? (com.android.camera.data.data.c) Z.a.a().v(C1324t0.class) : (com.android.camera.data.data.c) Z.a.a().v(C1334y0.class) : (com.android.camera.data.data.c) Z.a.a().v(H0.class) : (com.android.camera.data.data.c) Z.a.a().v(J0.class) : (com.android.camera.data.data.c) Z.a.a().v(N0.class);
    }

    @Override // com.android.camera2.compat.theme.custom.cv.BaseFragmentPortraitStyleCustom
    public void resetSlideTip() {
        this.mHandler.removeMessages(1);
    }

    @Override // com.android.camera2.compat.theme.custom.cv.BaseFragmentPortraitStyleCustom
    public void showBeautyTip(String str) {
        this.mHandler.removeMessages(1);
        this.mHandler.sendEmptyMessageDelayed(1, 1000L);
    }

    @Override // com.android.camera2.compat.theme.custom.cv.BaseFragmentPortraitStyleCustom
    public void updateSlide() {
        this.mComponentData = refreshPictureStyleView();
        intSlideLayout();
    }
}
