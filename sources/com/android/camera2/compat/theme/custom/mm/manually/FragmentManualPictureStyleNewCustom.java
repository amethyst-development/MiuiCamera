package com.android.camera2.compat.theme.custom.mm.manually;

import A.C0624s3;
import A.b4;
import V3.InterfaceC1098u0;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import b0.C1317p0;
import b0.C1320r0;
import b0.P0;
import b0.R0;
import b0.T0;
import cc.C1439d;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.log.LogU;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.J;
import com.android.camera2.compat.theme.custom.cv.FragmentManualPictureStyleLegacy;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import f0.a0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentManualPictureStyleNewCustom extends FragmentManualPictureStyleLegacy implements View.OnClickListener {
    public static final int FRAGMENT_INFO = 196;
    private static final String TAG = "FragmentManualPictureStyleNewCustom";
    private int mTempLeftColorPrimary;
    private int mTempLeftColorSecondary;
    private int mTempRightColorPrimary;
    private int mTempRightColorSecondary;
    private int mTuneLeftColorPrimary;
    private int mTuneLeftColorSecondary;
    private int mTuneRightColorPrimary;
    private int mTuneRightColorSecondary;
    private int mWhiteColor;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onResetClick$0(String str, com.android.camera.data.data.c cVar) {
        cVar.reset(this.mCurrentMode);
    }

    private void notifyItemChanged(int i10, int i11) {
        if (i10 > -1) {
            this.mStyleAdapter.notifyItemChanged(i10, Boolean.FALSE);
        }
        if (i11 > -1) {
            this.mStyleAdapter.notifyItemChanged(i11, Boolean.TRUE);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public boolean autoSwitchLayoutParams() {
        return true;
    }

    @Override // com.android.camera2.compat.theme.custom.cv.FragmentManualPictureStyleLegacy
    public HashMap<String, com.android.camera.data.data.c> getChildComponentDataPairMap() {
        HashMap<String, com.android.camera.data.data.c> map = new HashMap<>();
        map.put(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, (com.android.camera.data.data.c) Z.a.a().v(R0.class));
        map.put(ExifInterface.GPS_MEASUREMENT_3D, (com.android.camera.data.data.c) Z.a.a().v(C1317p0.class));
        map.put("4", (com.android.camera.data.data.c) Z.a.a().v(C1320r0.class));
        map.put("5", (com.android.camera.data.data.c) Z.a.a().v(P0.class));
        map.put("6", (com.android.camera.data.data.c) Z.a.a().v(T0.class));
        return map;
    }

    @Override // com.android.camera2.compat.theme.custom.cv.FragmentManualPictureStyleLegacy
    public com.android.camera.data.data.c getComponentRunningPictureStyle() {
        return (com.android.camera.data.data.c) Z.a.i().v(a0.class);
    }

    @Override // com.android.camera2.compat.theme.custom.cv.FragmentManualPictureStyleLegacy, com.android.camera.fragment.BaseViewPagerFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public int getB() {
        return 196;
    }

    @Override // com.android.camera2.compat.theme.custom.cv.FragmentManualPictureStyleLegacy
    public boolean getShowDisplayString() {
        return false;
    }

    @Override // com.android.camera2.compat.theme.custom.cv.FragmentManualPictureStyleLegacy, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        this.mTempLeftColorPrimary = getResources().getColor(R.color.common_color_2C41FF);
        this.mTempLeftColorSecondary = getResources().getColor(R.color.common_color_A1ABFF);
        this.mTempRightColorPrimary = getResources().getColor(R.color.common_color_FFEF9A);
        this.mTempRightColorSecondary = getResources().getColor(R.color.common_color_FFD700);
        this.mTuneLeftColorPrimary = getResources().getColor(R.color.common_color_00FFFF);
        this.mTuneLeftColorSecondary = getResources().getColor(R.color.common_color_A1FFFF);
        this.mTuneRightColorPrimary = getResources().getColor(R.color.common_color_FFB4D8);
        this.mTuneRightColorSecondary = getResources().getColor(R.color.common_color_FF4FA3);
        this.mWhiteColor = getResources().getColor(R.color.white);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    @Override // com.android.camera2.compat.theme.custom.cv.FragmentManualPictureStyleLegacy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void intSlideLayout() {
        byte b;
        String str = this.mCurrentPictureStyleType;
        switch (str.hashCode()) {
            case 49:
                b = str.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? (byte) 3 : (byte) -1;
                break;
            case 51:
                if (str.equals(ExifInterface.GPS_MEASUREMENT_3D)) {
                    b = 4;
                    break;
                }
                break;
            case 52:
                if (str.equals("4")) {
                    b = 5;
                    break;
                }
                break;
            case 53:
                if (str.equals("5")) {
                    b = 1;
                    break;
                }
                break;
            case 54:
                if (str.equals("6")) {
                    b = 2;
                    break;
                }
                break;
        }
        AbstractC1571c.a.b bVar = b != 4 ? b != 5 ? null : new AbstractC1571c.a.b(this.mTuneLeftColorPrimary, this.mTuneLeftColorSecondary, this.mTuneRightColorPrimary, this.mTuneRightColorSecondary, this.mWhiteColor) : new AbstractC1571c.a.b(this.mTempLeftColorPrimary, this.mTempLeftColorSecondary, this.mTempRightColorPrimary, this.mTempRightColorSecondary, this.mWhiteColor);
        this.mComponentData.getKey(this.mCurrentMode);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 101; i10++) {
            arrayList.add(String.valueOf((-50) + i10));
        }
        String componentValue = this.mComponentData.getComponentValue(this.mCurrentMode);
        J j10 = this.mSlidingAdapter;
        s5.d dVar = new s5.d();
        dVar.f28267a = null;
        dVar.b = 0;
        dVar.f28268c = null;
        dVar.d = 2;
        dVar.f28269f = bVar;
        dVar.e = 5;
        j10.initDataList(dVar, arrayList, this.mComponentData.getDefaultValue(this.mCurrentMode));
        this.mSeekbarDecoration.d(Math.round(this.mSlidingAdapter.mapValueToPosition(componentValue)), false);
        String string = getContext().getString(this.mComponentData.getDisplayTitleString());
        this.mCurrentValue = string;
        this.mSeekbarDecoration.setContentDescription(string);
    }

    @Override // com.android.camera2.compat.theme.custom.cv.FragmentManualPictureStyleLegacy, V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    @Override // com.android.camera2.compat.theme.custom.cv.FragmentManualPictureStyleLegacy, X3.d
    public void onCustomWheelScroll(int i10, boolean z4) {
        com.android.camera.data.data.c cVar = this.mComponentData;
        if (cVar != null) {
            cVar.getItems();
            if (this.mComponentData.isEmpty()) {
                return;
            }
            String componentNextValue = this.mComponentData.getComponentNextValue(this.mCurrentMode, z4);
            this.mSlidingAdapter.onCustomWheelScroll(z4);
            this.mSeekbarDecoration.d(Math.round(this.mSlidingAdapter.mapValueToPosition(componentNextValue)), false);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.cv.FragmentManualPictureStyleLegacy
    public void onItemClick(com.android.camera.data.data.d dVar) {
        int iIndexOf = 0;
        if (TextUtils.equals(dVar.f12804p, this.mCurrentPictureStyleType)) {
            return;
        }
        String str = dVar.f12804p;
        str.getClass();
        switch (str) {
            case "1":
                G4.a.c(167, "attr_tone", "none");
                iIndexOf = this.mTotalList.indexOf(dVar);
                break;
            case "3":
                G4.a.c(167, "attr_color_warm", "none");
                iIndexOf = this.mTotalList.indexOf(dVar);
                break;
            case "4":
                G4.a.c(167, "attr_color_cm", "none");
                iIndexOf = this.mTotalList.indexOf(dVar);
                break;
            case "5":
                G4.a.c(167, "attr_detail_texture", "none");
                iIndexOf = this.mTotalList.indexOf(dVar);
                break;
            case "6":
                G4.a.c(167, "attr_detail_vibrance", "none");
                iIndexOf = this.mTotalList.indexOf(dVar);
                break;
        }
        this.mStyleAdapter.setSelectedPosition(iIndexOf);
        int i10 = this.mCurrentIndex;
        this.mCurrentIndex = iIndexOf;
        StringBuilder sbG = Mf.f.g(iIndexOf, "onItemSelected: index = ", ", value = ");
        sbG.append(dVar.f12804p);
        LogU.i(TAG, sbG.toString());
        this.mComponentRunningPictureStyle.setComponentValue(this.mCurrentMode, dVar.f12804p);
        notifyItemChanged(i10, this.mCurrentIndex);
        updateSlide();
    }

    @Override // com.android.camera2.compat.theme.custom.cv.FragmentManualPictureStyleLegacy, i2.InterfaceC2753i
    public void onManuallyDataChanged(String str, int i10) {
        this.mCurrentValue = str;
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A == null) {
            return;
        }
        this.mComponentData.setComponentValue(this.mCurrentMode, str);
        this.mStyleAdapter.notifyItemChanged(this.mCurrentIndex);
        interfaceC1098u0A.r0();
        updateResetView();
    }

    @Override // com.android.camera2.compat.theme.custom.cv.FragmentManualPictureStyleLegacy
    public void onResetClick() {
        LogU.i(TAG, "onResetClick");
        G4.a.c(167, "reset_picturestyle_new_click", "none");
        b4.c(getContext(), R.string.gl5, false);
        this.mMap.forEach(new BiConsumer() { // from class: com.android.camera2.compat.theme.custom.mm.manually.q
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.f17309a.lambda$onResetClick$0((String) obj, (com.android.camera.data.data.c) obj2);
            }
        });
        updateSlide();
        LottieAnimationView lottieAnimationView = this.mResetAnimation;
        if (lottieAnimationView != null) {
            lottieAnimationView.playAnimation();
        } else {
            updateResetView();
        }
        this.mStyleAdapter.notifyDataSetChanged();
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A == null) {
            return;
        }
        interfaceC1098u0A.r0();
    }

    @Override // com.android.camera2.compat.theme.custom.cv.FragmentManualPictureStyleLegacy, i2.InterfaceC2753i
    public void onZoomItemSlideOn(int i10, boolean z4, int i11) {
        if (isAdded()) {
            C0624s3.a().i(0.5f, 8);
            if (i11 == 0 || 2 == i11) {
                C1439d.f().b();
            }
        }
    }

    @Override // com.android.camera2.compat.theme.custom.cv.FragmentManualPictureStyleLegacy
    public void updateResetView() {
        boolean zH = ((a0) this.mComponentRunningPictureStyle).h();
        this.mResetButton.setAlpha(zH ? 1.0f : 0.5f);
        this.mResetButton.setEnabled(zH);
    }
}
