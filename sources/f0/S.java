package f0;

import P5.C0996g;
import P5.C0998h;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class S extends com.android.camera.data.data.c implements com.android.camera.data.data.q, com.android.camera.data.data.k, com.android.camera.data.data.l {
    public S(s0 s0Var) {
        super(s0Var);
        this.mItems = new ArrayList();
    }

    public static boolean i(String str) {
        return str.equals("5") || str.equals("6") || str.equals("8");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        int i10 = tVar2.f12821a;
        int i11 = tVar2.b;
        C0996g c0996g = tVar2.f12822c;
        ArrayList arrayList = new ArrayList();
        if (C0998h.e2(c0996g) && i11 != 1) {
            if (i10 == 162) {
                com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                dVar.f12793c = -1;
                dVar.d = -1;
                dVar.e = -1;
                dVar.f12794f = -1;
                dVar.f12797i = -1;
                dVar.f12798j = -1;
                dVar.f12799k = -1;
                dVar.f12814z = 0;
                dVar.f12804p = TtmlNode.TEXT_EMPHASIS_AUTO;
                c4.j jVar = c4.i.f11670a;
                dVar.f12793c = jVar.g0(TtmlNode.TEXT_EMPHASIS_AUTO);
                dVar.e = jVar.g0(TtmlNode.TEXT_EMPHASIS_AUTO);
                dVar.f12794f = jVar.g0(TtmlNode.TEXT_EMPHASIS_AUTO);
                dVar.f12795g = jVar.g0(TtmlNode.TEXT_EMPHASIS_AUTO);
                com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
                dVarB.f12793c = -1;
                dVarB.d = -1;
                dVarB.e = -1;
                dVarB.f12794f = -1;
                dVarB.f12797i = -1;
                dVarB.f12798j = -1;
                dVarB.f12799k = -1;
                dVarB.f12814z = 0;
                dVarB.f12804p = "on";
                dVarB.f12793c = jVar.g0("on");
                dVarB.e = jVar.g0("on");
                dVarB.f12794f = jVar.g0("on");
                dVarB.f12795g = jVar.g0("on");
                arrayList.add(dVarB);
            }
            this.mItems = Collections.unmodifiableList(arrayList);
        }
    }

    @Override // com.android.camera.data.data.l
    public final /* bridge */ /* synthetic */ void clear(Object obj) {
    }

    public final String g(int i10) {
        return getComponentValue(i10).equals(TtmlNode.TEXT_EMPHASIS_AUTO) ? this.mItems.get(1).f12804p : TtmlNode.TEXT_EMPHASIS_AUTO;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getDefaultValue(int i10) {
        return TtmlNode.TEXT_EMPHASIS_AUTO;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.config_name_lofic_new;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        if (!com.android.camera.data.data.h.o0()) {
            return "pref_lofic_enable_key";
        }
        return com.android.camera.data.data.c.getKey4ExternalScreen("pref_lofic_enable_key" + i10);
    }

    @Override // com.android.camera.data.data.c
    public final String getPersistValue(int i10) {
        return super.getComponentValue(i10);
    }

    @Override // com.android.camera.data.data.q
    public final int getSize() {
        if (this.mItems == null) {
            return 0;
        }
        return this.mItems.size();
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigLofic";
    }

    public final com.android.camera.data.data.d h() {
        String componentValue = getComponentValue(this.mCurrentMode);
        for (com.android.camera.data.data.d dVar : this.mItems) {
            if (componentValue.equals(dVar.f12804p)) {
                return dVar;
            }
        }
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        return !getComponentValue(i10).equals(TtmlNode.TEXT_EMPHASIS_AUTO);
    }
}
