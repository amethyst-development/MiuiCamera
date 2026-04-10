package f0;

import androidx.exifinterface.media.ExifInterface;
import b0.C1330w0;
import b0.K0;
import b0.L0;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Z extends com.android.camera.data.data.c {
    public static com.android.camera.data.data.d g(int i10, int i11, String str) {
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

    @Override // com.android.camera.data.data.c
    public String getDefaultValue(int i10) {
        return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
    }

    @Override // com.android.camera.data.data.c
    public int getDisplayTitleString() {
        return O9.f.manual_picture_style;
    }

    @Override // com.android.camera.data.data.c
    public List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null) {
            this.mItems = initItems();
        }
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public String getKey(int i10) {
        return "pref_picture_style";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningPictureStyle";
    }

    public boolean h() {
        if (ExifInterface.GPS_MEASUREMENT_3D.equals(((K0) Z.a.a().v(K0.class)).getComponentValue(160))) {
            C1330w0 c1330w0 = (C1330w0) Z.a.a().v(C1330w0.class);
            if (c1330w0.getDefaultValue(160).equals(c1330w0.getComponentValue(160))) {
                L0 l02 = (L0) Z.a.a().v(L0.class);
                if (String.valueOf(l02.f11219a).equals(l02.getComponentValue(160))) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<com.android.camera.data.data.d> initItems() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(g(O9.c.ic_manual_picturestyle_saturation_cv, O9.f.pref_camera_saturation_title, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE));
        arrayList.add(g(O9.c.ic_manual_picturestyle_contrast_cv, O9.f.pref_camera_contrast_title, ExifInterface.GPS_MEASUREMENT_2D));
        arrayList.add(g(O9.c.ic_manual_picturestyle_sharpness_cv, O9.f.pref_camera_sharpness_title, ExifInterface.GPS_MEASUREMENT_3D));
        this.mItems = Collections.unmodifiableList(arrayList);
        return this.mItems;
    }
}
