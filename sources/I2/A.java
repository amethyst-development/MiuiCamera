package I2;

import V3.InterfaceC1092r0;
import Xb.C1116f;
import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import androidx.fragment.app.Fragment;
import com.android.camera.fragment.beauty.BeautyBodyFragment;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.android.camera.fragment.watermark.wmSettingV2.custom.WmCustomTextActivity;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import v4.C3483a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3650a;
    public final /* synthetic */ Fragment b;

    public /* synthetic */ A(Fragment fragment, int i10) {
        this.f3650a = i10;
        this.b = fragment;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        Fragment fragment = this.b;
        switch (this.f3650a) {
            case 0:
                WmSettingFragment wmSettingFragment = (WmSettingFragment) fragment;
                if (i10 != 3) {
                    int i11 = WmSettingFragment.f15131B0;
                    wmSettingFragment.getClass();
                } else {
                    com.xiaomi.cam.watermark.b bVar = wmSettingFragment.f15145p0;
                    bVar.i(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, true);
                    bVar.W(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, "custom_text");
                    bVar.S(wmSettingFragment.requireContext(), IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, bVar.f18248f.n(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE));
                    Intent intent = new Intent(wmSettingFragment.requireActivity(), (Class<?>) WmCustomTextActivity.class);
                    intent.putExtra("mixId", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                    if (C1116f.n(wmSettingFragment.requireActivity().getIntent())) {
                        C1116f.w(intent, true);
                    }
                    wmSettingFragment.requireActivity().startActivity(intent);
                    G4.a.h("customization_options1_customize", bVar.l().f28812c.a());
                }
                break;
            default:
                ((BeautyBodyFragment) fragment).getClass();
                Object tag = view.getTag();
                if (tag != null && (tag instanceof com.android.camera.data.data.w)) {
                    com.android.camera.data.data.w wVar = (com.android.camera.data.data.w) tag;
                    InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
                    if (interfaceC1092r0A != null) {
                        interfaceC1092r0A.z1(wVar.b, "6", wVar.f12825c, true);
                    }
                    C3483a.a("6", wVar.f12825c);
                    break;
                }
                break;
        }
    }
}
