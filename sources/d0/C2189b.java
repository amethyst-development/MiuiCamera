package d0;

import A.C0644w3;
import A.P;
import P5.C0996g;
import P5.C0998h;
import androidx.annotation.NonNull;
import com.android.camera.data.data.l;
import com.android.camera.data.data.t;
import com.android.camera.jacoco.JacocoForceIgnore;
import e0.q;
import f0.u0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import s0.C3290b;

/* JADX INFO: renamed from: d0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2189b extends com.android.camera.data.data.c implements com.android.camera.data.data.k, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f20599a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20600c;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(t tVar) {
        t tVar2 = tVar;
        g(tVar2.f12821a, tVar2.f12822c);
    }

    @Override // com.android.camera.data.data.l
    public final void clear(Object obj) {
        this.f20599a = false;
        this.b = true;
        this.f20600c = false;
    }

    public final void g(int i10, C0996g c0996g) {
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
        dVar.f12804p = "off";
        int i11 = O9.c.ic_vector_reference_line_off;
        dVar.f12793c = i11;
        dVar.e = i11;
        dVar.f12794f = i11;
        int i12 = O9.c.ic_vector_rl_jiugongge;
        dVar.f12795g = i12;
        int i13 = O9.f.pref_n_s_o_m;
        dVar.f12799k = i13;
        dVar.f12801m = i13;
        com.android.camera.data.data.d dVarB = P.b(arrayList, dVar);
        dVarB.f12793c = -1;
        dVarB.d = -1;
        dVarB.e = -1;
        dVarB.f12794f = -1;
        dVarB.f12797i = -1;
        dVarB.f12798j = -1;
        dVarB.f12799k = -1;
        dVarB.f12814z = 0;
        dVarB.f12804p = "jiugongge";
        dVarB.f12793c = i12;
        dVarB.e = i12;
        dVarB.f12794f = i12;
        dVarB.f12795g = i12;
        int i14 = O9.f.pref_camera_reference_capture_title_jiugongge;
        dVarB.f12799k = i14;
        dVarB.f12801m = i14;
        com.android.camera.data.data.d dVarB2 = P.b(arrayList, dVarB);
        dVarB2.f12793c = -1;
        dVarB2.d = -1;
        dVarB2.e = -1;
        dVarB2.f12794f = -1;
        dVarB2.f12797i = -1;
        dVarB2.f12798j = -1;
        dVarB2.f12799k = -1;
        dVarB2.f12814z = 0;
        dVarB2.f12804p = "golden_section";
        int i15 = O9.c.ic_vector_rl_golden_section;
        dVarB2.f12793c = i15;
        dVarB2.e = i15;
        dVarB2.f12794f = i15;
        dVarB2.f12795g = i12;
        int i16 = O9.f.pref_camera_reference_capture_title_golden_section;
        dVarB2.f12799k = i16;
        dVarB2.f12801m = i16;
        com.android.camera.data.data.d dVarB3 = P.b(arrayList, dVarB2);
        dVarB3.f12793c = -1;
        dVarB3.d = -1;
        dVarB3.e = -1;
        dVarB3.f12794f = -1;
        dVarB3.f12797i = -1;
        dVarB3.f12798j = -1;
        dVarB3.f12799k = -1;
        dVarB3.f12814z = 0;
        dVarB3.f12804p = "frame_line";
        int i17 = O9.c.ic_vector_rl_frame_line;
        dVarB3.f12793c = i17;
        dVarB3.e = i17;
        dVarB3.f12794f = i17;
        dVarB3.f12795g = i12;
        int i18 = O9.f.pref_camera_reference_capture_title_frame_line;
        dVarB3.f12799k = i18;
        dVarB3.f12801m = i18;
        if (i10 == 227 && !C0998h.c2(c0996g)) {
            arrayList.add(dVarB3);
        }
        this.mItems = Collections.unmodifiableList(arrayList);
        String strL = Z.a.f().l("pref_camera_referenceline_type_key", "off");
        strL.getClass();
        switch (strL) {
            case "golden_section":
                this.f20599a = true;
                this.b = false;
                break;
            case "jiugongge":
                this.f20599a = false;
                this.b = false;
                break;
            case "frame_line":
                this.f20600c = true;
                break;
            case "off":
                this.f20599a = false;
                this.b = true;
                this.f20600c = false;
                break;
        }
    }

    @Override // com.android.camera.data.data.c
    public final String getComponentValue(int i10) {
        return (!super.getComponentValue(i10).equals("frame_line") || (i10 == 227 && ((u0) Z.a.i().v(u0.class)).b() == 1)) ? super.getComponentValue(i10) : getDefaultValue(i10);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return this.f20599a ? "golden_section" : (!this.b || this.f20600c) ? "jiugongge" : "off";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_reference_capture_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null) {
            q qVarF = Z.a.f();
            g(qVarF.B(qVarF.f21573r), F3.f.T().P());
        }
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return i10 != 226 ? "pref_camera_referenceline_type_key" : C0644w3.i("pref_camera_referenceline_type_key_", i10);
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentLiveReferenceLine";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return (Z.a.f().T() || i10 == 254 || i10 == 182 || i10 == 228 || i10 == 204 || C3290b.Z()) ? false : true;
    }

    @Override // com.android.camera.data.data.c
    public final void setComponentValue(int i10, String str) {
        str.getClass();
        switch (str) {
            case "golden_section":
                this.f20599a = true;
                this.b = false;
                break;
            case "jiugongge":
                this.f20599a = false;
                this.b = false;
                break;
            case "off":
                this.f20599a = false;
                this.b = true;
                break;
        }
        super.setComponentValue(i10, str);
    }
}
