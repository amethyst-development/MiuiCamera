package com.android.camera.fragment.beauty;

import V3.InterfaceC1092r0;
import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.log.LogU;
import java.util.List;
import v4.C3483a;

/* JADX INFO: loaded from: classes2.dex */
public class BeautyBodyFragment extends BaseBeautyMakeupFragment {
    @Override // com.android.camera.fragment.beauty.BaseBeautyMakeupFragment
    public final AdapterView.OnItemClickListener Fh() {
        return new I2.A(this, 1);
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyMakeupFragment
    public final String ah() {
        return "6";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM.onBeautyChangeListener
    public final void closeExtraNoneBeauty() {
        Yf(true);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "BeautyBodyFragment";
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
            interfaceC1092r0A.z1(wVar.b, "6", wVar.f12825c, false);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSingleCheckAdapterMM.onFunctionClickListener
    public final void onFunctionClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        Zh(i10);
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyMakeupFragment
    public final void onResetClick() {
        LogU.i(this.TAG, "onResetClick");
        InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
        if (interfaceC1092r0A != null) {
            interfaceC1092r0A.xe(true);
        }
        vi();
        List<com.android.camera.data.data.w> list = this.f13550c;
        if (list != null && !list.isEmpty()) {
            wi(getResources().getString(R.string.f3r));
        }
        InterfaceC1092r0.a().h2(2);
        C3483a.a("6", "RESET");
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM.onBeautyChangeListener
    public final void setAccessibleWhenStateIdle() {
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyMakeupFragment
    public final void yh() {
        this.f13555j = 1;
        this.f13556k = -1;
    }
}
