package f0;

import androidx.exifinterface.media.ExifInterface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends com.android.camera.data.data.c {
    @JacocoIgnore(ignore = false, key = "needShowKaleidoscope", type = 0)
    public final String g() {
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        return (iB == 183 || iB == 190) ? Z.a.g().f20606i : getComponentValue(160);
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.kaleidoscope_fragment_tab_name;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        ArrayList arrayList = new ArrayList();
        e0.q qVarF = Z.a.f();
        if (qVarF.B(qVarF.f21573r) == 190) {
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.d = -1;
            dVar.e = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12814z = 0;
            dVar.f12804p = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            int i10 = O9.c.ic_live_kale_1;
            dVar.f12793c = i10;
            dVar.f12794f = i10;
            dVar.f12799k = O9.f.live_filter_effect_multi_edge;
            com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
            dVarB.d = -1;
            dVarB.e = -1;
            dVarB.f12797i = -1;
            dVarB.f12798j = -1;
            dVarB.f12814z = 0;
            dVarB.f12804p = ExifInterface.GPS_MEASUREMENT_2D;
            int i11 = O9.c.ic_live_kale_2;
            dVarB.f12793c = i11;
            dVarB.f12794f = i11;
            dVarB.f12799k = O9.f.live_filter_effect_four_sided;
            com.android.camera.data.data.d dVarB2 = A.P.b(arrayList, dVarB);
            dVarB2.d = -1;
            dVarB2.e = -1;
            dVarB2.f12797i = -1;
            dVarB2.f12798j = -1;
            dVarB2.f12814z = 0;
            dVarB2.f12804p = ExifInterface.GPS_MEASUREMENT_3D;
            int i12 = O9.c.ic_live_kale_3;
            dVarB2.f12793c = i12;
            dVarB2.f12794f = i12;
            dVarB2.f12799k = O9.f.live_filter_effect_square;
            com.android.camera.data.data.d dVarB3 = A.P.b(arrayList, dVarB2);
            dVarB3.d = -1;
            dVarB3.e = -1;
            dVarB3.f12797i = -1;
            dVarB3.f12798j = -1;
            dVarB3.f12814z = 0;
            dVarB3.f12804p = "4";
            int i13 = O9.c.ic_live_kale_4;
            dVarB3.f12793c = i13;
            dVarB3.f12794f = i13;
            dVarB3.f12799k = O9.f.live_filter_effect_level;
            com.android.camera.data.data.d dVarB4 = A.P.b(arrayList, dVarB3);
            dVarB4.d = -1;
            dVarB4.e = -1;
            dVarB4.f12797i = -1;
            dVarB4.f12798j = -1;
            dVarB4.f12814z = 0;
            dVarB4.f12804p = "5";
            int i14 = O9.c.ic_live_kale_5;
            dVarB4.f12793c = i14;
            dVarB4.f12794f = i14;
            dVarB4.f12799k = O9.f.live_filter_effect_vertical;
            com.android.camera.data.data.d dVarB5 = A.P.b(arrayList, dVarB4);
            dVarB5.d = -1;
            dVarB5.e = -1;
            dVarB5.f12797i = -1;
            dVarB5.f12798j = -1;
            dVarB5.f12814z = 0;
            dVarB5.f12804p = "6";
            int i15 = O9.c.ic_live_kale_6;
            dVarB5.f12793c = i15;
            dVarB5.f12794f = i15;
            dVarB5.f12799k = O9.f.live_filter_effect_space;
            arrayList.add(dVarB5);
        } else {
            com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
            dVar2.d = -1;
            dVar2.e = -1;
            dVar2.f12797i = -1;
            dVar2.f12798j = -1;
            dVar2.f12814z = 0;
            dVar2.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
            int i16 = O9.c.ic_live_kale_off_new;
            dVar2.f12793c = i16;
            dVar2.f12794f = i16;
            dVar2.f12799k = O9.f.pref_camera_pro_video_log_lut_invalid;
            com.android.camera.data.data.d dVarB6 = A.P.b(arrayList, dVar2);
            dVarB6.d = -1;
            dVarB6.e = -1;
            dVarB6.f12797i = -1;
            dVarB6.f12798j = -1;
            dVarB6.f12814z = 0;
            dVarB6.f12804p = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            int i17 = O9.c.ic_live_kale_1;
            dVarB6.f12793c = i17;
            dVarB6.f12794f = i17;
            dVarB6.f12799k = O9.f.live_filter_effect_multi_edge;
            com.android.camera.data.data.d dVarB7 = A.P.b(arrayList, dVarB6);
            dVarB7.d = -1;
            dVarB7.e = -1;
            dVarB7.f12797i = -1;
            dVarB7.f12798j = -1;
            dVarB7.f12814z = 0;
            dVarB7.f12804p = ExifInterface.GPS_MEASUREMENT_2D;
            int i18 = O9.c.ic_live_kale_2;
            dVarB7.f12793c = i18;
            dVarB7.f12794f = i18;
            dVarB7.f12799k = O9.f.live_filter_effect_four_sided;
            com.android.camera.data.data.d dVarB8 = A.P.b(arrayList, dVarB7);
            dVarB8.d = -1;
            dVarB8.e = -1;
            dVarB8.f12797i = -1;
            dVarB8.f12798j = -1;
            dVarB8.f12814z = 0;
            dVarB8.f12804p = ExifInterface.GPS_MEASUREMENT_3D;
            int i19 = O9.c.ic_live_kale_3;
            dVarB8.f12793c = i19;
            dVarB8.f12794f = i19;
            dVarB8.f12799k = O9.f.live_filter_effect_square;
            com.android.camera.data.data.d dVarB9 = A.P.b(arrayList, dVarB8);
            dVarB9.d = -1;
            dVarB9.e = -1;
            dVarB9.f12797i = -1;
            dVarB9.f12798j = -1;
            dVarB9.f12814z = 0;
            dVarB9.f12804p = "4";
            int i20 = O9.c.ic_live_kale_4;
            dVarB9.f12793c = i20;
            dVarB9.f12794f = i20;
            dVarB9.f12799k = O9.f.live_filter_effect_level;
            com.android.camera.data.data.d dVarB10 = A.P.b(arrayList, dVarB9);
            dVarB10.d = -1;
            dVarB10.e = -1;
            dVarB10.f12797i = -1;
            dVarB10.f12798j = -1;
            dVarB10.f12814z = 0;
            dVarB10.f12804p = "5";
            int i21 = O9.c.ic_live_kale_5;
            dVarB10.f12793c = i21;
            dVarB10.f12794f = i21;
            dVarB10.f12799k = O9.f.live_filter_effect_vertical;
            com.android.camera.data.data.d dVarB11 = A.P.b(arrayList, dVarB10);
            dVarB11.d = -1;
            dVarB11.e = -1;
            dVarB11.f12797i = -1;
            dVarB11.f12798j = -1;
            dVarB11.f12814z = 0;
            dVarB11.f12804p = "6";
            int i22 = O9.c.ic_live_kale_6;
            dVarB11.f12793c = i22;
            dVarB11.f12794f = i22;
            dVarB11.f12799k = O9.f.live_filter_effect_space;
            arrayList.add(dVarB11);
        }
        this.mItems = Collections.unmodifiableList(arrayList);
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_kaleidoscope";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningKaleidoscope";
    }

    @JacocoIgnore(ignore = false, key = "needShowKaleidoscope", type = 0)
    public final void h(String str) {
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        if (iB == 183 || iB == 190) {
            Z.a.g().f20606i = str;
        } else {
            setComponentValue(160, str);
        }
    }
}
