package com.android.camera.fragment.beauty;

import V3.InterfaceC1092r0;
import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.LogU;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MakeupParamsFragment extends BaseBeautyMakeupFragment {
    @Override // com.android.camera.fragment.beauty.BaseBeautyMakeupFragment
    @JacocoForceIgnore
    public AdapterView.OnItemClickListener Fh() {
        return null;
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyMakeupFragment
    public String ah() {
        return ExifInterface.GPS_MEASUREMENT_3D;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM.onBeautyChangeListener
    public final void closeExtraNoneBeauty() {
        Yf(true);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "MakeupParamsFragment";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM.onBeautyChangeListener
    public final int getOnClickIndex() {
        return 0;
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyMakeupFragment, com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM.onBeautyChangeListener
    public final void onBeautyItemChange(int i10) {
        if (i10 < 0 || i10 >= this.f13550c.size()) {
            return;
        }
        com.android.camera.data.data.w wVar = this.f13550c.get(i10);
        InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
        if (interfaceC1092r0A != null) {
            interfaceC1092r0A.z1(wVar.b, ah(), wVar.f12825c, false);
        }
        super.onBeautyItemChange(i10);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSingleCheckAdapterMM.onFunctionClickListener
    public final void onFunctionClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        Zh(i10);
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyMakeupFragment
    public void onResetClick() {
        LogU.i(this.TAG, "onResetClick");
        com.android.camera.data.data.j.w0(SessionDescription.SUPPORTED_SDP_VERSION);
        super.onResetClick();
        InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
        if (interfaceC1092r0A != null) {
            interfaceC1092r0A.xe(true);
        }
        vi();
        List<com.android.camera.data.data.w> list = this.f13550c;
        if (list == null || list.isEmpty()) {
            return;
        }
        wi(getResources().getString(R.string.f3r));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM.onBeautyChangeListener
    public final void setAccessibleWhenStateIdle() {
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyMakeupFragment
    public void yh() {
        this.f13555j = 1;
        this.f13556k = -1;
    }
}
