package b0;

import A.C0644w3;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class T extends com.android.camera.data.data.c implements com.android.camera.data.data.k {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        int i10 = tVar.f12821a;
        ArrayList arrayList = new ArrayList();
        if (i10 != 167) {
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
            arrayList.add(dVar);
        } else {
            com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
            dVar2.f12793c = -1;
            dVar2.d = -1;
            dVar2.e = -1;
            dVar2.f12794f = -1;
            dVar2.f12797i = -1;
            dVar2.f12798j = -1;
            dVar2.f12799k = -1;
            dVar2.f12814z = 0;
            dVar2.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
            com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar2);
            dVarB.f12793c = -1;
            dVarB.d = -1;
            dVarB.e = -1;
            dVarB.f12794f = -1;
            dVarB.f12797i = -1;
            dVarB.f12798j = -1;
            dVarB.f12799k = -1;
            dVarB.f12814z = 0;
            dVarB.f12804p = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            arrayList.add(dVarB);
        }
        this.mItems = Collections.unmodifiableList(arrayList);
    }

    public final boolean g() {
        return SessionDescription.SUPPORTED_SDP_VERSION.equals(getComponentValue(167));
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
        return O9.f.pref_camera_picture_format_title;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return C0644w3.i("pref_camera_pro_panel_key_", i10);
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigProPanel";
    }
}
