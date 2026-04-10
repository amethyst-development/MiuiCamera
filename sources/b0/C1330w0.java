package b0;

import P5.C0996g;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.IntFunction;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: b0.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1330w0 extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.android.camera.data.data.d[] f11325a;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        ArrayList arrayList = new ArrayList();
        C0996g c0996g = tVar2.f12822c;
        if (isSupportMode(tVar2.f12821a)) {
            com.android.camera.data.data.d[] dVarArr = this.f11325a;
            if (dVarArr == null) {
                final List listAsList = C3594c.f29863i ? (List) IntStream.range(0, 7).mapToObj(new C1326u0(0)).collect(Collectors.toList()) : Arrays.asList(SessionDescription.SUPPORTED_SDP_VERSION, ExifInterface.GPS_MEASUREMENT_2D, "4", "5", "6", "7", "8");
                final String[] strArr = {"-3", "-2", "-1", SessionDescription.SUPPORTED_SDP_VERSION, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, ExifInterface.GPS_MEASUREMENT_2D, ExifInterface.GPS_MEASUREMENT_3D};
                dVarArr = (com.android.camera.data.data.d[]) ((List) IntStream.range(0, 7).mapToObj(new IntFunction() { // from class: b0.v0
                    @Override // java.util.function.IntFunction
                    public final Object apply(int i10) {
                        String str = (String) listAsList.get(i10);
                        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                        dVar.f12793c = -1;
                        dVar.d = -1;
                        dVar.e = -1;
                        dVar.f12794f = -1;
                        dVar.f12797i = -1;
                        dVar.f12798j = -1;
                        dVar.f12799k = -1;
                        dVar.f12814z = 0;
                        dVar.f12804p = str;
                        dVar.f12802n = strArr[i10];
                        return dVar;
                    }
                }).collect(Collectors.toList())).toArray(new com.android.camera.data.data.d[listAsList.size()]);
                this.f11325a = dVarArr;
            }
            arrayList.addAll(Arrays.asList(dVarArr));
        }
        this.mItems = Collections.unmodifiableList(arrayList);
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final boolean checkValueValid(int i10, String str) {
        return isContain(str, this.mItems, false);
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getContentDescriptionString() {
        return O9.f.pref_camera_contrast_title;
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return C3594c.f29863i ? ExifInterface.GPS_MEASUREMENT_3D : "5";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_contrast_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_qc_camera_contrast_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentManuallyContrast";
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
        setComponentValue(i10, getDefaultValue(i10));
    }
}
