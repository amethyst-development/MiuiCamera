package b0;

import androidx.exifinterface.media.ExifInterface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class K0 extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.android.camera.data.data.d[] f11216a;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        ArrayList arrayList = new ArrayList();
        if (tVar2.f12822c != null && isSupportMode(tVar2.f12821a)) {
            com.android.camera.data.data.d[] dVarArr = this.f11216a;
            if (dVarArr == null) {
                com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                dVar.f12793c = -1;
                dVar.d = -1;
                dVar.e = -1;
                dVar.f12794f = -1;
                dVar.f12797i = -1;
                dVar.f12798j = -1;
                dVar.f12799k = -1;
                dVar.f12814z = 0;
                dVar.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
                dVar.f12802n = "-3";
                com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
                dVar2.f12793c = -1;
                dVar2.d = -1;
                dVar2.e = -1;
                dVar2.f12794f = -1;
                dVar2.f12797i = -1;
                dVar2.f12798j = -1;
                dVar2.f12799k = -1;
                dVar2.f12814z = 0;
                dVar2.f12804p = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                dVar2.f12802n = "-2";
                com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
                dVar3.f12793c = -1;
                dVar3.d = -1;
                dVar3.e = -1;
                dVar3.f12794f = -1;
                dVar3.f12797i = -1;
                dVar3.f12798j = -1;
                dVar3.f12799k = -1;
                dVar3.f12814z = 0;
                dVar3.f12804p = ExifInterface.GPS_MEASUREMENT_2D;
                dVar3.f12802n = "-1";
                com.android.camera.data.data.d dVar4 = new com.android.camera.data.data.d();
                dVar4.f12793c = -1;
                dVar4.d = -1;
                dVar4.e = -1;
                dVar4.f12794f = -1;
                dVar4.f12797i = -1;
                dVar4.f12798j = -1;
                dVar4.f12799k = -1;
                dVar4.f12814z = 0;
                dVar4.f12804p = ExifInterface.GPS_MEASUREMENT_3D;
                dVar4.f12802n = SessionDescription.SUPPORTED_SDP_VERSION;
                com.android.camera.data.data.d dVar5 = new com.android.camera.data.data.d();
                dVar5.f12793c = -1;
                dVar5.d = -1;
                dVar5.e = -1;
                dVar5.f12794f = -1;
                dVar5.f12797i = -1;
                dVar5.f12798j = -1;
                dVar5.f12799k = -1;
                dVar5.f12814z = 0;
                dVar5.f12804p = "4";
                dVar5.f12802n = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                com.android.camera.data.data.d dVar6 = new com.android.camera.data.data.d();
                dVar6.f12793c = -1;
                dVar6.d = -1;
                dVar6.e = -1;
                dVar6.f12794f = -1;
                dVar6.f12797i = -1;
                dVar6.f12798j = -1;
                dVar6.f12799k = -1;
                dVar6.f12814z = 0;
                dVar6.f12804p = "5";
                dVar6.f12802n = ExifInterface.GPS_MEASUREMENT_2D;
                com.android.camera.data.data.d dVar7 = new com.android.camera.data.data.d();
                dVar7.f12793c = -1;
                dVar7.d = -1;
                dVar7.e = -1;
                dVar7.f12794f = -1;
                dVar7.f12797i = -1;
                dVar7.f12798j = -1;
                dVar7.f12799k = -1;
                dVar7.f12814z = 0;
                dVar7.f12804p = "6";
                dVar7.f12802n = ExifInterface.GPS_MEASUREMENT_3D;
                dVarArr = new com.android.camera.data.data.d[]{dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7};
                this.f11216a = dVarArr;
            }
            arrayList.addAll(Arrays.asList(dVarArr));
        }
        this.mItems = Collections.unmodifiableList(arrayList);
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getContentDescriptionString() {
        return O9.f.pref_camera_saturation_title;
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return ExifInterface.GPS_MEASUREMENT_3D;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_saturation_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_qc_camera_saturation_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentManuallySaturation";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        if (i10 != 167) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.I6();
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final void resetComponentValue(int i10) {
        super.resetComponentValue(i10);
        setComponentValue(i10, ExifInterface.GPS_MEASUREMENT_3D);
    }
}
