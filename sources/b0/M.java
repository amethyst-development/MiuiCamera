package b0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class M extends com.android.camera.data.data.c implements com.android.camera.data.data.k {
    public M(W0 w02) {
        super(w02);
        this.mItems = new ArrayList();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        g(tVar.f12821a);
    }

    public final void g(int i10) {
        if (!isSupportMode(i10)) {
            this.mItems = Collections.unmodifiableList(Collections.emptyList());
            return;
        }
        ArrayList arrayList = new ArrayList();
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "off";
        int i11 = O9.c.ic_new_config_motion_detection_off;
        dVar.f12793c = i11;
        dVar.e = i11;
        dVar.f12794f = i11;
        dVar.f12795g = i11;
        dVar.f12799k = O9.f.pref_camera_hdr_entry_off;
        com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
        dVarB.d = -1;
        dVarB.f12797i = -1;
        dVarB.f12798j = -1;
        dVarB.f12814z = 0;
        dVarB.f12804p = "on";
        int i12 = O9.c.ic_new_config_motion_detection_on;
        dVarB.f12793c = i12;
        dVarB.e = i12;
        dVarB.f12794f = i12;
        dVarB.f12795g = i12;
        dVarB.f12799k = O9.f.pref_simple_hdr_entry_on;
        arrayList.add(dVarB);
        this.mItems = Collections.unmodifiableList(arrayList);
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return "off";
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_motioon_detection;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null || this.mItems.isEmpty()) {
            e0.q qVarF = Z.a.f();
            g(qVarF.B(qVarF.f21573r));
        }
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_camera_motion_detection";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigMotionDetection";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 172;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        if (i10 == 172) {
            return getComponentValue(i10).equals("on");
        }
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final void toSwitch(int i10, boolean z4) {
        if (i10 == 172) {
            setComponentValue(i10, z4 ? "on" : "off");
        }
    }
}
