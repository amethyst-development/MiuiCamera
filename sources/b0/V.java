package b0;

import P5.C0996g;
import P5.C0998h;
import android.content.Context;
import android.content.res.Resources;
import android.util.SparseBooleanArray;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.xiaomi.camera.basic.Global;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class V extends com.android.camera.data.data.c implements com.android.camera.data.data.k, com.android.camera.data.data.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseBooleanArray f11235a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11236c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f11238g;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        int iE0;
        int iE02;
        com.android.camera.data.data.t tVar2 = tVar;
        C0996g c0996g = tVar2.f12822c;
        ArrayList arrayList = new ArrayList();
        this.b = false;
        if (isSupportMode(tVar2.f12821a)) {
            if (C0998h.C2(c0996g)) {
                com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                dVar.f12793c = -1;
                dVar.d = -1;
                dVar.e = -1;
                dVar.f12794f = -1;
                dVar.f12797i = -1;
                dVar.f12798j = -1;
                dVar.f12799k = -1;
                dVar.f12814z = 0;
                dVar.f12804p = "JPEG";
                c4.j jVar = c4.i.f11670a;
                dVar.f12793c = jVar.D("JPEG");
                dVar.f12794f = jVar.D("JPEG");
                dVar.f12795g = jVar.D("JPEG");
                Context context = Global.getContext();
                int i10 = O9.f.pref_camera_picture_format_jpeg;
                dVar.f12802n = context.getString(i10);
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
                dVarB.f12804p = "RAW";
                dVarB.f12793c = jVar.D("RAW");
                dVarB.f12794f = jVar.D("RAW");
                dVarB.f12795g = jVar.D("RAW");
                Context context2 = Global.getContext();
                int i11 = O9.f.pref_camera_picture_format_raw;
                dVarB.f12802n = context2.getString(i11);
                dVarB.f12801m = i11;
                arrayList.add(dVarB);
            }
            if (C0998h.W2(c0996g)) {
                int i12 = 1;
                this.b = true;
                this.f11236c = (c0996g == null || (c0996g.e0() & 1) == 0) ? false : true;
                if (c0996g == null || (iE0 = (c0996g.e0() >> 4) & 15) <= 0) {
                    iE0 = 1;
                }
                this.d = iE0;
                if (c0996g != null && (iE02 = (c0996g.e0() >> 8) & 15) > 0) {
                    i12 = iE02;
                }
                this.f11237f = i12;
                com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
                dVar2.f12793c = -1;
                dVar2.d = -1;
                dVar2.e = -1;
                dVar2.f12794f = -1;
                dVar2.f12797i = -1;
                dVar2.f12798j = -1;
                dVar2.f12799k = -1;
                dVar2.f12814z = 0;
                dVar2.f12804p = "Ultra RAW";
                c4.j jVar2 = c4.i.f11670a;
                dVar2.f12793c = jVar2.D("Ultra RAW");
                dVar2.f12794f = jVar2.D("Ultra RAW");
                dVar2.f12795g = jVar2.D("Ultra RAW");
                Context context3 = Global.getContext();
                int i13 = O9.f.pref_camera_picture_format_ultra_raw;
                dVar2.f12802n = context3.getString(i13);
                dVar2.f12801m = i13;
                arrayList.add(dVar2);
            }
        }
        this.mItems = Collections.unmodifiableList(arrayList);
    }

    @JacocoIgnore(ignore = false, key = "!isSupportEtAndIsoForUltraRaw", type = 2)
    public final boolean g(int i10) {
        return !this.f11236c && l(i10);
    }

    @Override // com.android.camera.data.data.c
    public final String getComponentValue(int i10) {
        SparseBooleanArray sparseBooleanArray = this.f11235a;
        if (sparseBooleanArray == null ? false : sparseBooleanArray.get(i10)) {
            return "JPEG";
        }
        try {
            return super.getComponentValue(i10);
        } catch (ClassCastException unused) {
            boolean zG = this.mParentDataItem.g("pref_camera_raw_key", false);
            this.setComponentValue(i10, zG ? "RAW" : "JPEG");
            return zG ? "RAW" : "JPEG";
        }
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    @JacocoForceIgnore
    public final String getDefaultValue(int i10) {
        return "JPEG";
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
        return "pref_camera_raw_key";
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
        return "ComponentConfigRaw";
    }

    public final int h() {
        int i10 = this.e;
        return i10 > 1 ? i10 : com.android.camera.data.data.j.X() ? this.f11237f : this.d;
    }

    @NonNull
    public final String i(int i10) {
        String str = null;
        if (isEmpty()) {
            return null;
        }
        String componentValue = getComponentValue(i10);
        if (this.mItems.size() < 2) {
            return componentValue;
        }
        int i11 = 0;
        while (i11 < this.mItems.size()) {
            String str2 = this.mItems.get(i11).f12804p;
            int i12 = i11 + 1;
            int i13 = i11 == this.mItems.size() + (-1) ? 0 : i12;
            if (str2.equals(componentValue)) {
                str = this.mItems.get(i13).f12804p;
            }
            i11 = i12;
        }
        return str;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isShowText() {
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 167;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        if (i10 != 167) {
            return false;
        }
        String componentValue = getComponentValue(i10);
        return "RAW".equals(componentValue) || "Ultra RAW".equals(componentValue);
    }

    @JacocoForceIgnore
    public final String j(int i10) {
        String componentValue = getComponentValue(i10);
        Resources resources = Global.getContext().getResources();
        int i11 = "JPEG".equals(componentValue) ? O9.f.pref_camera_picture_format_jpeg : "RAW".equals(componentValue) ? O9.f.pref_camera_picture_format_raw : "Ultra RAW".equals(componentValue) ? O9.f.pref_camera_picture_format_ultra_raw : -1;
        return i11 != -1 ? resources.getString(O9.f.accessibility_desc_picture_format, resources.getString(i11)) : "";
    }

    public final boolean k(int i10) {
        if (i10 != 167) {
            return false;
        }
        return getComponentValue(i10).equals("RAW");
    }

    public final boolean l(int i10) {
        if (i10 != 167) {
            return false;
        }
        return getComponentValue(i10).equals("Ultra RAW");
    }

    public final void m(int i10, boolean z4) {
        if (this.f11235a == null) {
            this.f11235a = new SparseBooleanArray();
        }
        this.f11235a.put(i10, z4);
    }

    @Override // com.android.camera.data.data.c
    public final void setComponentValue(int i10, String str) {
        m(i10, false);
        super.setComponentValue(i10, str);
    }
}
