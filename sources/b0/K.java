package b0;

import P5.C0996g;
import P5.C0998h;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.data.data.compat.ComponentThemeCompat;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class K extends com.android.camera.data.data.c implements com.android.camera.data.data.k, com.android.camera.data.data.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0996g f11215a;

    public K(W0 w02) {
        super(w02);
        this.mItems = new ArrayList();
        List<com.android.camera.data.data.d> list = this.mItems;
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        dVar.f12793c = g()[0];
        dVar.f12794f = g()[1];
        dVar.f12799k = O9.f.pref_camera_autoexposure_entry_centerweighted;
        list.add(dVar);
    }

    public static int[] g() {
        c4.j jVar = c4.i.f11670a;
        return new int[]{jVar.c0(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE), jVar.c0(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)};
    }

    public static int[] i() {
        c4.j jVar = c4.i.f11670a;
        return new int[]{jVar.c0(SessionDescription.SUPPORTED_SDP_VERSION), jVar.c0(SessionDescription.SUPPORTED_SDP_VERSION)};
    }

    public static int[] j() {
        c4.j jVar = c4.i.f11670a;
        return new int[]{jVar.c0(ExifInterface.GPS_MEASUREMENT_2D), jVar.c0(ExifInterface.GPS_MEASUREMENT_2D)};
    }

    @JacocoForceIgnore
    public static int l(String str) {
        if (SessionDescription.SUPPORTED_SDP_VERSION.equals(str)) {
            return ComponentThemeCompat.getImpl().getComponentThemePro().getWorkSpaceMeterRes(O9.c.ic_workspace_meter_frame_average);
        }
        if (!IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(str) && ExifInterface.GPS_MEASUREMENT_2D.equals(str)) {
            return ComponentThemeCompat.getImpl().getComponentThemePro().getWorkSpaceMeterRes(O9.c.ic_workspace_meter_spot_metering);
        }
        return ComponentThemeCompat.getImpl().getComponentThemePro().getWorkSpaceMeterRes(O9.c.ic_workspace_meter_center_weighted);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        C0996g c0996g = tVar2.f12822c;
        this.f11215a = c0996g;
        if (!isSupportMode(tVar2.f12821a) || !C0998h.N0(c0996g)) {
            this.mItems = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        dVar.f12793c = g()[0];
        dVar.e = g()[0];
        dVar.f12794f = g()[1];
        dVar.f12795g = g()[0];
        dVar.f12799k = O9.f.pref_camera_autoexposure_entry_centerweighted;
        com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
        dVarB.f12793c = -1;
        dVarB.d = -1;
        dVarB.e = -1;
        dVarB.f12794f = -1;
        dVarB.f12797i = -1;
        dVarB.f12798j = -1;
        dVarB.f12799k = -1;
        dVarB.f12814z = 0;
        dVarB.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
        dVarB.f12793c = i()[0];
        dVarB.e = i()[0];
        dVarB.f12794f = i()[1];
        dVarB.f12795g = i()[0];
        dVarB.f12799k = O9.f.pref_camera_autoexposure_entry_frameaverage;
        com.android.camera.data.data.d dVarB2 = A.P.b(arrayList, dVarB);
        dVarB2.f12793c = -1;
        dVarB2.d = -1;
        dVarB2.e = -1;
        dVarB2.f12794f = -1;
        dVarB2.f12797i = -1;
        dVarB2.f12798j = -1;
        dVarB2.f12799k = -1;
        dVarB2.f12814z = 0;
        dVarB2.f12804p = ExifInterface.GPS_MEASUREMENT_2D;
        dVarB2.f12793c = j()[0];
        dVarB2.e = j()[0];
        dVarB2.f12794f = j()[1];
        dVarB2.f12795g = j()[0];
        dVarB2.f12799k = O9.f.pref_camera_autoexposure_entry_spotmetering;
        arrayList.add(dVarB2);
        this.mItems = Collections.unmodifiableList(arrayList);
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getComponentValue(int i10) {
        return (isEmpty() || !C0998h.N0(this.f11215a)) ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : super.getComponentValue(i10);
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_autoexposure_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return i10 != 164 ? i10 != 169 ? i10 != 180 ? "pref_camera_autoexposure_key" : "pref_pro_video_autoexposure_key" : "pref_fastmotion_pro_autoexposure_key" : "pref_cinemaster_autoexposure_key";
    }

    @Override // com.android.camera.data.data.q
    public final int getSize() {
        if (this.mItems == null) {
            return 0;
        }
        return this.mItems.size();
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigMeter";
    }

    @NonNull
    public final String h(int i10) {
        String str = null;
        if (isEmpty()) {
            return null;
        }
        String componentValue = getComponentValue(i10);
        if (this.mItems.size() < 2) {
            return componentValue;
        }
        int i11 = 0;
        while (i11 < this.mItems.size()) {
            String str2 = this.mItems.get(i11).f12804p;
            int i12 = i11 + 1;
            int i13 = i11 == this.mItems.size() + (-1) ? 0 : i12;
            if (str2.equals(componentValue)) {
                str = this.mItems.get(i13).f12804p;
            }
            i11 = i12;
        }
        return str;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 164 || i10 == 167 || i10 == 169 || i10 == 180 || i10 == 225;
    }

    @JacocoForceIgnore
    public final int k(int i10) {
        String componentValue = getComponentValue(i10);
        if (SessionDescription.SUPPORTED_SDP_VERSION.equals(componentValue)) {
            return O9.f.pref_camera_autoexposure_entry_frameaverage;
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(componentValue)) {
            return O9.f.pref_camera_autoexposure_entry_centerweighted;
        }
        if (ExifInterface.GPS_MEASUREMENT_2D.equals(componentValue)) {
            return O9.f.pref_camera_autoexposure_entry_spotmetering;
        }
        return -1;
    }
}
