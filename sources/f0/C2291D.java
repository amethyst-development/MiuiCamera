package f0;

import A.C0644w3;
import P5.C0998h;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.ArrayList;
import java.util.List;
import w7.C3593b;

/* JADX INFO: renamed from: f0.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2291D extends com.android.camera.data.data.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f21751a;
    public final boolean b;

    public C2291D(s0 s0Var) {
        super(s0Var);
        this.f21751a = "off";
        this.mItems = new ArrayList();
        this.b = C0998h.I3(F3.f.T().P());
        List<com.android.camera.data.data.d> list = this.mItems;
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
        int i10 = O9.c.ic_config_super_eis_off_mm;
        dVar.f12793c = i10;
        dVar.e = i10;
        dVar.f12794f = i10;
        dVar.f12795g = O9.c.ic_config_super_eis_off_top_mm;
        dVar.f12799k = O9.f.pref_camera_eis_entry_off;
        list.add(dVar);
        List<com.android.camera.data.data.d> list2 = this.mItems;
        com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
        dVar2.f12793c = -1;
        dVar2.d = -1;
        dVar2.e = -1;
        dVar2.f12794f = -1;
        dVar2.f12797i = -1;
        dVar2.f12798j = -1;
        dVar2.f12799k = -1;
        dVar2.f12814z = 0;
        dVar2.f12804p = "normal";
        int i11 = O9.c.ic_config_super_eis_on_mm;
        dVar2.f12793c = i11;
        dVar2.e = i11;
        dVar2.f12794f = i11;
        dVar2.f12795g = O9.c.ic_config_super_eis_on_top_mm;
        dVar2.f12799k = O9.f.pref_camera_eis_entry_normal;
        list2.add(dVar2);
        List<com.android.camera.data.data.d> list3 = this.mItems;
        com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
        dVar3.f12793c = -1;
        dVar3.d = -1;
        dVar3.e = -1;
        dVar3.f12794f = -1;
        dVar3.f12797i = -1;
        dVar3.f12798j = -1;
        dVar3.f12799k = -1;
        dVar3.f12814z = 0;
        dVar3.f12804p = "pro";
        int i12 = O9.c.ic_config_super_eis_pro_on_mm;
        dVar3.f12793c = i12;
        dVar3.e = i12;
        dVar3.f12794f = i12;
        dVar3.f12795g = O9.c.ic_config_super_eis_pro_on_top_mm;
        dVar3.f12799k = O9.f.pref_camera_eis_entry_pro;
        list3.add(dVar3);
    }

    @NonNull
    public final String g(int i10) {
        String str = null;
        if (isEmpty()) {
            return null;
        }
        String componentValue = super.getComponentValue(i10);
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
    @NonNull
    public final String getDefaultValue(int i10) {
        return "off";
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_eis_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        if (i10 == 169) {
            StringBuilder sb2 = new StringBuilder("pref_eis_pro");
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.h1();
            sb2.append(i10);
            return sb2.toString();
        }
        if (i10 != 172) {
            return C0644w3.i("pref_eis_pro", i10);
        }
        StringBuilder sb3 = new StringBuilder("pref_eis_pro");
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.b1(Z.a.f().z());
        sb3.append(i10);
        return sb3.toString();
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningEisPro";
    }

    @JacocoForceIgnore
    public final int h(int i10) {
        String componentValue = super.getComponentValue(i10);
        if ("off".equals(componentValue)) {
            return O9.c.ic_config_super_eis_off_mm;
        }
        if ("normal".equals(componentValue)) {
            return O9.c.ic_config_super_eis_on_mm;
        }
        if ("pro".equals(componentValue)) {
            return O9.c.ic_config_super_eis_pro_on_mm;
        }
        return -1;
    }

    @JacocoForceIgnore
    public final int i(int i10) {
        String componentValue = super.getComponentValue(i10);
        if ("off".equals(componentValue)) {
            return O9.f.accessibility_super_eis_off;
        }
        if ("normal".equals(componentValue)) {
            return O9.f.accessibility_super_eis_on;
        }
        if ("pro".equals(componentValue)) {
            return O9.f.accessibility_super_eis_pr_on;
        }
        return -1;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isEmpty() {
        return this.mItems == null || this.mItems.isEmpty();
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        return !super.getComponentValue(i10).equals("off");
    }

    public final boolean j(int i10) {
        return "pro".equals(super.getComponentValue(i10));
    }

    public final boolean k(int i10) {
        if (i10 != 162) {
            return false;
        }
        return this.b;
    }
}
