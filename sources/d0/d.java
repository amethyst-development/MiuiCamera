package d0;

import A.P;
import androidx.annotation.NonNull;
import com.android.camera.data.data.t;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoForceIgnore;
import e0.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class d extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f20602a;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(t tVar) {
        g();
    }

    public final void g() {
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
        String str = com.android.camera.data.data.c.VALUE_OFF;
        dVar.f12804p = com.android.camera.data.data.c.VALUE_OFF;
        int i10 = O9.f.pref_n_s_o_m;
        dVar.f12799k = i10;
        dVar.f12801m = i10;
        dVar.f12805q = true;
        com.android.camera.data.data.d dVarB = P.b(arrayList, dVar);
        dVarB.f12793c = -1;
        dVarB.d = -1;
        dVarB.e = -1;
        dVarB.f12794f = -1;
        dVarB.f12797i = -1;
        dVarB.f12798j = -1;
        dVarB.f12799k = -1;
        dVarB.f12814z = 0;
        dVarB.f12804p = com.android.camera.data.data.c.VALUE_ON;
        int i11 = O9.f.pref_n_s_o_l;
        dVarB.f12799k = i11;
        dVarB.f12801m = i11;
        dVarB.f12805q = true;
        arrayList.add(dVarB);
        this.mItems = Collections.unmodifiableList(arrayList);
        this.f20602a = v.f0();
        q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        if (this.f20602a) {
            str = com.android.camera.data.data.c.VALUE_ON;
        }
        setComponentValue(iB, str);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return this.f20602a ? com.android.camera.data.data.c.VALUE_ON : com.android.camera.data.data.c.VALUE_OFF;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.timer_burst;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null) {
            g();
        }
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_camera_timerburst_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentLiveTimerBurst";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.a7() && !C3290b.Z()) {
            return i10 != 163 ? i10 == 167 : c3593b.e.Y5();
        }
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final void setComponentValue(int i10, String str) {
        this.f20602a = str.equals(com.android.camera.data.data.c.VALUE_ON);
        super.setComponentValue(i10, str);
    }
}
