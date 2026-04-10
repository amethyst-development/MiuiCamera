package b0;

import P5.C0996g;
import P5.C0998h;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import d6.C2215h;
import java.util.ArrayList;
import java.util.List;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: renamed from: b0.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1291c0 extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11261a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0996g f11262c;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        int iG;
        com.android.camera.data.data.t tVar2 = tVar;
        C0996g c0996g = tVar2.f12822c;
        this.f11262c = c0996g;
        boolean z4 = true;
        this.f11261a = tVar2.d == 0 && isSupportMode(tVar2.f12821a) && C0998h.V2(c0996g) && c0996g.w() == 1 && (!C3290b.Z() || C3290b.Y());
        int i10 = tVar2.f12821a;
        C0996g c0996g2 = tVar2.f12822c;
        if (!com.android.camera.data.data.h.A0(i10) && ((i10 != 162 && i10 != 180) || (!com.android.camera.data.data.v.P(i10) && !com.android.camera.data.data.h.e1() && !com.android.camera.data.data.v.g0() && !com.android.camera.data.data.h.p0(i10, null) && !com.android.camera.data.data.v.r(i10) && !com.android.camera.data.data.j.d0(i10, c0996g2) && ((iG = com.android.camera.data.data.j.g(i10)) <= 0 || !h(iG))))) {
            z4 = false;
        }
        this.b = z4;
        if (this.mItems == null) {
            this.mItems = new ArrayList();
        } else {
            this.mItems.clear();
        }
        if (this.f11261a) {
            List<com.android.camera.data.data.d> list = this.mItems;
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.d = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12814z = 0;
            dVar.f12804p = com.android.camera.data.data.c.VALUE_OFF;
            int i11 = O9.c.ic_vector_config_track_focus;
            dVar.f12793c = i11;
            dVar.e = i11;
            dVar.f12794f = i11;
            dVar.f12795g = i11;
            int i12 = O9.f.pref_camera_track_focus_preferred_title;
            dVar.f12799k = i12;
            list.add(dVar);
            List<com.android.camera.data.data.d> list2 = this.mItems;
            com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
            dVar2.d = -1;
            dVar2.f12797i = -1;
            dVar2.f12798j = -1;
            dVar2.f12814z = 0;
            dVar2.f12804p = com.android.camera.data.data.c.VALUE_ON;
            dVar2.f12793c = i11;
            dVar2.e = i11;
            dVar2.f12794f = i11;
            dVar2.f12795g = i11;
            dVar2.f12799k = i12;
            list2.add(dVar2);
        }
    }

    public final boolean g() {
        if (this.f11261a) {
            return this.b;
        }
        return true;
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return com.android.camera.data.data.c.VALUE_OFF;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_track_focus_preferred_title;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getKey(int i10) {
        return i10 != 162 ? i10 != 167 ? i10 != 180 ? "pref_camera_track_focus_key_capture" : "pref_camera_track_focus_key_pro_video" : "pref_camera_track_focus_key_pro_photo" : "pref_camera_track_focus_key_video";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigTrackFocus";
    }

    @JacocoIgnore(ignore = false, key = "isTrackAFQualityDefined", type = 2)
    public final boolean h(int i10) {
        ArrayList arrayList;
        C0996g c0996g = this.f11262c;
        if (c0996g == null || !c0996g.B0(C2215h.f21050i4.b())) {
            Log.w("ComponentConfigTrackFocus", "isCurrentQualitySupportTrackFocus QUALITY_SUPPORTED is not defined", new Object[0]);
            return false;
        }
        C0996g c0996g2 = this.f11262c;
        if (c0996g2 == null) {
            arrayList = null;
        } else {
            if (c0996g2.f7083D3 == null) {
                c0996g2.f7083D3 = c0996g2.G0(C2215h.f21050i4);
            }
            arrayList = c0996g2.f7083D3;
        }
        return (arrayList.isEmpty() || arrayList.contains(Integer.valueOf(i10))) ? false : true;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        if (i10 == 162 || i10 == 163) {
            return true;
        }
        if (i10 != 167 && i10 != 180) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.M0();
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final boolean isSwitchOn(int i10) {
        return com.android.camera.data.data.c.VALUE_ON.equals(getComponentValue(i10));
    }
}
