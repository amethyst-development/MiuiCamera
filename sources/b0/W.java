package b0;

import P5.C0996g;
import P5.C0998h;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class W extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11240a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11241c;
    public boolean d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11243g;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        C0996g c0996g = tVar2.f12822c;
        boolean z4 = tVar2.f12821a == 163 && C0998h.I2(c0996g) && com.android.camera.data.data.o.Z() && (tVar2.d == 0) && C0998h.P0(c0996g);
        this.f11240a = z4;
        if (z4) {
            this.f11242f = c0996g.i0() != 0 ? c0996g.i0() : 30;
            this.b = C0998h.J2(c0996g);
            this.f11241c = C0998h.l1(c0996g);
            Log.d(this.TAG, "mZoomRatioThreshold = " + this.f11242f + ", mSdsrForceOnSupported = " + this.b + ", mSdsrMutexWithFlash = " + this.f11241c, new Object[0]);
            ArrayList arrayList = new ArrayList();
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.d = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12814z = 0;
            dVar.f12804p = "off";
            int i10 = O9.c.ic_vector_sdsr_off;
            dVar.f12793c = i10;
            dVar.e = i10;
            dVar.f12794f = i10;
            dVar.f12799k = O9.f.pref_camera_hdr_entry_off;
            dVar.f12801m = O9.f.accessibility_sdsr_tip_off;
            com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
            dVarB.d = -1;
            dVarB.f12797i = -1;
            dVarB.f12798j = -1;
            dVarB.f12814z = 0;
            dVarB.f12804p = TtmlNode.TEXT_EMPHASIS_AUTO;
            int i11 = O9.c.ic_vector_sdsr_auto;
            dVarB.f12793c = i11;
            dVarB.e = i11;
            dVarB.f12794f = i11;
            dVarB.f12799k = O9.f.pref_camera_hdr_entry_auto;
            dVarB.f12801m = O9.f.accessibility_sdsr_tip_auto;
            arrayList.add(dVarB);
            if (this.b) {
                com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
                dVar2.d = -1;
                dVar2.f12797i = -1;
                dVar2.f12798j = -1;
                dVar2.f12814z = 0;
                dVar2.f12804p = "on";
                int i12 = O9.c.ic_vector_sdsr_on;
                dVar2.f12793c = i12;
                dVar2.e = i12;
                dVar2.f12794f = i12;
                dVar2.f12799k = O9.f.pref_simple_hdr_entry_on;
                dVar2.f12801m = O9.f.accessibility_sdsr_tip_on;
                arrayList.add(dVar2);
            }
            this.mItems = Collections.unmodifiableList(arrayList);
        }
        this.d = false;
        this.f11243g = D9.a.c();
    }

    public final com.android.camera.data.data.d g(int i10) {
        if (isEmpty()) {
            return null;
        }
        String componentValue = getComponentValue(i10);
        int i11 = 0;
        while (i11 < this.mItems.size()) {
            String str = this.mItems.get(i11).f12804p;
            int i12 = i11 + 1;
            int i13 = i11 == this.mItems.size() + (-1) ? 0 : i12;
            if (str.equals(componentValue)) {
                return this.mItems.get(i13);
            }
            i11 = i12;
        }
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return TtmlNode.TEXT_EMPHASIS_AUTO;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pref_sdsr_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_sdsr_mode_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigSdsr";
    }

    public final boolean h(int i10) {
        if (this.f11240a && !this.e) {
            return "on".equals(getComponentValue(i10));
        }
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        if (!this.f11240a) {
            return false;
        }
        String componentValue = getComponentValue(i10);
        return "on".equals(componentValue) || (this.d && TtmlNode.TEXT_EMPHASIS_AUTO.equals(componentValue));
    }
}
