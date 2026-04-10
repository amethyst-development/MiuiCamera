package b0;

import P5.C0996g;
import P5.C0998h;
import android.hardware.camera2.CameraCharacteristics;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import d6.C2215h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class L0 extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11219a;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        ArrayList arrayList = new ArrayList();
        this.f11219a = C0998h.V(tVar2.f12822c);
        if (isSupportMode(tVar2.f12821a)) {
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
            dVar.f12802n = "-1";
            String strValueOf = String.valueOf(this.f11219a);
            com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
            dVar2.f12793c = -1;
            dVar2.d = -1;
            dVar2.e = -1;
            dVar2.f12794f = -1;
            dVar2.f12797i = -1;
            dVar2.f12798j = -1;
            dVar2.f12799k = -1;
            dVar2.f12814z = 0;
            dVar2.f12804p = strValueOf;
            dVar2.f12802n = SessionDescription.SUPPORTED_SDP_VERSION;
            C0996g c0996g = tVar2.f12822c;
            if (c0996g.f7298h4 == null) {
                d6.J<CameraCharacteristics.Key<int[]>> j10 = C2215h.f20958Q1;
                if (c0996g.B0(j10.b())) {
                    int[] iArr = (int[]) d6.K.g(c0996g.d, j10, 47806);
                    if (iArr == null || iArr.length <= 0) {
                        c0996g.f7298h4 = new int[0];
                    } else {
                        c0996g.f7298h4 = iArr;
                    }
                } else {
                    c0996g.f7298h4 = new int[0];
                }
            }
            int[] iArr2 = c0996g.f7298h4;
            String strValueOf2 = (iArr2 == null || iArr2.length != 2) ? ExifInterface.GPS_MEASUREMENT_2D : String.valueOf(iArr2[1]);
            com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
            dVar3.f12793c = -1;
            dVar3.d = -1;
            dVar3.e = -1;
            dVar3.f12794f = -1;
            dVar3.f12797i = -1;
            dVar3.f12798j = -1;
            dVar3.f12799k = -1;
            dVar3.f12814z = 0;
            dVar3.f12804p = strValueOf2;
            dVar3.f12802n = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            arrayList.addAll(Arrays.asList(dVar, dVar2, dVar3));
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
        return O9.f.pref_camera_sharpness_title;
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return String.valueOf(this.f11219a);
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_sharpness_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_qc_camera_sharpness_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentManuallySharpness";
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
        setComponentValue(i10, String.valueOf(this.f11219a));
    }
}
