package com.android.camera.fragment.beauty;

import android.widget.AdapterView;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoIgnore;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RemodelingParamsFragment extends MakeupParamsFragment {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final List<com.android.camera.data.data.w> f13661y = Arrays.asList(new com.android.camera.data.data.w(R.drawable.ic_vector_beauty_back, R.string.ftg, "pref_beautify_color_skin_ratio_key"), new com.android.camera.data.data.w(SessionDescription.SUPPORTED_SDP_VERSION, R.string.f3d, R.color.beauty_skincolor_origin), new com.android.camera.data.data.w(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, R.string.f3t, R.color.f3t), new com.android.camera.data.data.w(ExifInterface.GPS_MEASUREMENT_2D, R.string.f3z, R.color.f3z), new com.android.camera.data.data.w(ExifInterface.GPS_MEASUREMENT_3D, R.string.f3w, R.color.f3w), new com.android.camera.data.data.w("4", R.string.f40, R.color.f40), new com.android.camera.data.data.w("5", R.string.f3y, R.color.f3y), new com.android.camera.data.data.w("6", R.string.f3x, R.color.f3x), new com.android.camera.data.data.w("7", R.string.f3u, R.color.f3u), new com.android.camera.data.data.w("8", R.string.f3v, R.color.f3v));

    @Override // com.android.camera.fragment.beauty.BaseBeautyMakeupFragment
    @JacocoIgnore(ignore = false, key = "isSupportExtraBeautyPanel", type = 2)
    public final List<com.android.camera.data.data.w> Eg(String str) {
        str.getClass();
        if (str.equals("pref_beautify_color_skin_ratio_key")) {
            return f13661y;
        }
        return null;
    }

    @Override // com.android.camera.fragment.beauty.MakeupParamsFragment, com.android.camera.fragment.beauty.BaseBeautyMakeupFragment
    public final AdapterView.OnItemClickListener Fh() {
        return new E(this, 0);
    }

    @Override // com.android.camera.fragment.beauty.MakeupParamsFragment, com.android.camera.fragment.beauty.BaseBeautyMakeupFragment
    public final String ah() {
        return "4";
    }

    @Override // com.android.camera.fragment.beauty.MakeupParamsFragment, com.android.camera.fragment.beauty.BaseBeautyMakeupFragment
    public final void onResetClick() {
        super.onResetClick();
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_beauty_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c("attr_click_beauty_face_reset", "attr_feature_name");
        iVar.d();
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyMakeupFragment
    @JacocoIgnore(ignore = false, key = "isSupportExtraBeautyPanel", type = 2)
    public final void ri(String str) {
        if (!str.equals("pref_beautify_color_skin_ratio_key")) {
            return;
        }
        String strU = com.android.camera.data.data.j.u();
        if (SessionDescription.SUPPORTED_SDP_VERSION.equals(strU)) {
            strU = SessionDescription.SUPPORTED_SDP_VERSION;
        }
        int i10 = 1;
        while (true) {
            List<com.android.camera.data.data.w> list = f13661y;
            if (i10 >= list.size()) {
                return;
            }
            if (strU.equals(list.get(i10).f12826f)) {
                mi(i10);
                return;
            }
            i10++;
        }
    }

    @Override // com.android.camera.fragment.beauty.MakeupParamsFragment, com.android.camera.fragment.beauty.BaseBeautyMakeupFragment
    @JacocoIgnore(ignore = false, key = "isSupportSkinColor", type = 2)
    public final void yh() {
        List<com.android.camera.data.data.w> list = this.f13550c;
        this.f13555j = (list == null || list.isEmpty() || !"pref_beautify_skin_smooth_ratio_key".equals(this.f13550c.get(0).f12825c)) ? -1 : 3;
        this.f13556k = 1;
    }
}
