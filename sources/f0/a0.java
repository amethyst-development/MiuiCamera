package f0;

import androidx.exifinterface.media.ExifInterface;
import b0.C1317p0;
import b0.C1320r0;
import b0.P0;
import b0.R0;
import b0.T0;
import com.android.camera.data.data.compat.ComponentThemeCompat;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends Z {
    public static com.android.camera.data.data.d i(int i10, int i11, String str) {
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = str;
        dVar.f12793c = i10;
        dVar.f12794f = i10;
        dVar.f12799k = i11;
        return dVar;
    }

    @Override // f0.Z, com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
    }

    @Override // f0.Z, com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.manual_picture_style_desc_custom;
    }

    @Override // f0.Z, com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null) {
            this.mItems = initItems();
        }
        return this.mItems;
    }

    @Override // f0.Z, com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_picture_style_new";
    }

    @Override // f0.Z
    public final boolean h() {
        return (SessionDescription.SUPPORTED_SDP_VERSION.equals(((R0) Z.a.a().v(R0.class)).getComponentValue(160)) && SessionDescription.SUPPORTED_SDP_VERSION.equals(((C1320r0) Z.a.a().v(C1320r0.class)).getComponentValue(160)) && SessionDescription.SUPPORTED_SDP_VERSION.equals(((C1317p0) Z.a.a().v(C1317p0.class)).getComponentValue(160)) && SessionDescription.SUPPORTED_SDP_VERSION.equals(((P0) Z.a.a().v(P0.class)).getComponentValue(160)) && SessionDescription.SUPPORTED_SDP_VERSION.equals(((T0) Z.a.a().v(T0.class)).getComponentValue(160))) ? false : true;
    }

    @Override // f0.Z
    public final List<com.android.camera.data.data.d> initItems() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(i(ComponentThemeCompat.getImpl().getComponentThemePro().getPictureStyleRes(O9.c.ic_manual_picturestyle_tone), O9.f.pref_camera_contrast_title, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE));
        arrayList.add(i(ComponentThemeCompat.getImpl().getComponentThemePro().getPictureStyleRes(O9.c.ic_manual_picturestyle_color_temperature), O9.f.tv_picturestyle_custom_color_temperature, ExifInterface.GPS_MEASUREMENT_3D));
        arrayList.add(i(ComponentThemeCompat.getImpl().getComponentThemePro().getPictureStyleRes(O9.c.ic_manual_picturestyle_color_tone), O9.f.tv_picturestyle_custom_color_tune, "4"));
        if (Z.a.i().f21935E) {
            arrayList.add(i(ComponentThemeCompat.getImpl().getComponentThemePro().getPictureStyleRes(O9.c.ic_manual_picturestyle_vibrance), O9.f.tv_picturestyle_custom_vibrance, "6"));
        }
        arrayList.add(i(ComponentThemeCompat.getImpl().getComponentThemePro().getPictureStyleRes(O9.c.ic_manual_picturestyle_texture), O9.f.pref_camera_sharpness_title, "5"));
        this.mItems = Collections.unmodifiableList(arrayList);
        return this.mItems;
    }
}
