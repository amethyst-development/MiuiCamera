package f0;

import P5.C0996g;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import f0.w0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: f0.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2313o extends com.android.camera.data.data.c implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0996g f21905a;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        w0.a aVar2 = aVar;
        if (isSupportMode(aVar2.f12821a)) {
            this.f21905a = aVar2.f12822c;
            this.mItems = initItems();
        }
    }

    @Override // com.android.camera.data.data.c
    public final boolean checkValueValid(int i10, String str) {
        List<com.android.camera.data.data.d> items = getItems();
        if (items != null) {
            Iterator<com.android.camera.data.data.d> it = items.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(str, it.next().f12804p)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    @JacocoForceIgnore
    public final String getDefaultValue(int i10) {
        return SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null) {
            this.mItems = initItems();
        }
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getKey(int i10) {
        return "pref_cinematic_dolly_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningCinematicDolly";
    }

    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> initItems() {
        ArrayList arrayList = new ArrayList();
        if (this.f21905a == null) {
            return new ArrayList();
        }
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
        dVar.f12793c = O9.c.ic_effect_off;
        dVar.f12794f = O9.c.ic_vector_cv_lens;
        int i10 = O9.f.lighting_pattern_null;
        dVar.f12799k = i10;
        dVar.f12801m = i10;
        com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
        dVarB.f12793c = -1;
        dVarB.d = -1;
        dVarB.e = -1;
        dVarB.f12794f = -1;
        dVarB.f12797i = -1;
        dVarB.f12798j = -1;
        dVarB.f12799k = -1;
        dVarB.f12814z = 0;
        dVarB.f12804p = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        dVarB.f12793c = O9.e.cinematic_intell_dolly;
        dVarB.f12794f = O9.c.cinematic_intell_dolly;
        int i11 = O9.f.cinematic_panel_rv_intell_dolly;
        dVarB.f12799k = i11;
        dVarB.f12801m = i11;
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
        dVarB2.f12793c = O9.e.cinematic_dolly_zoom;
        dVarB2.f12794f = O9.c.cinematic_dolly_zoom;
        int i12 = O9.f.cinematic_panel_rv_dolly_zoom;
        dVarB2.f12799k = i12;
        dVarB2.f12801m = i12;
        arrayList.add(dVarB2);
        this.mItems = Collections.unmodifiableList(arrayList);
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 227;
    }
}
