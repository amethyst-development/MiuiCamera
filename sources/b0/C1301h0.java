package b0;

import A.N2;
import android.app.Application;
import android.util.SparseBooleanArray;
import androidx.annotation.NonNull;
import b0.b1;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.onetrack.util.ab;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: b0.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1301h0 extends com.android.camera.data.data.c implements com.android.camera.data.data.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1297f0 f11288a;

    static {
        new ArrayList();
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final boolean checkValueValid(int i10, String str) {
        if (isContain(str, this.mItems, true)) {
            return true;
        }
        Log.d(this.TAG, N2.g("checkValueValid: invalid value: ", str), new Object[0]);
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final boolean disableUpdate() {
        return this.f11288a.disableUpdate();
    }

    public final void g(SparseBooleanArray sparseBooleanArray, b1.a aVar, SparseBooleanArray sparseBooleanArray2) {
        String str;
        int iB;
        int iB2;
        String string;
        String string2;
        String string3;
        int i10;
        String str2;
        ArrayList arrayList = new ArrayList();
        SparseBooleanArray sparseBooleanArray3 = new SparseBooleanArray();
        SparseBooleanArray sparseBooleanArray4 = new SparseBooleanArray();
        for (int i11 = 0; i11 < sparseBooleanArray.size(); i11++) {
            int iKeyAt = sparseBooleanArray.keyAt(i11);
            boolean z4 = sparseBooleanArray.get(iKeyAt);
            boolean z7 = sparseBooleanArray2.get(iKeyAt);
            int iD = b1.d(iKeyAt);
            if (!sparseBooleanArray3.get(iD, false)) {
                sparseBooleanArray3.put(iD, z4);
            }
            if (!sparseBooleanArray4.get(iD, false)) {
                sparseBooleanArray4.put(iD, z7);
            }
        }
        for (int i12 = 0; i12 < sparseBooleanArray3.size(); i12++) {
            int iKeyAt2 = sparseBooleanArray3.keyAt(i12);
            boolean z10 = sparseBooleanArray3.get(iKeyAt2) || aVar.f11259f;
            boolean z11 = (z10 && sparseBooleanArray4.get(iKeyAt2, false)) || aVar.f11259f;
            String str3 = Global.getApplication().getString(O9.f.config_name_quality) + ab.b;
            if (iKeyAt2 == 1280) {
                c4.j jVar = c4.i.f11670a;
                str = "5";
                iB = jVar.B("5", true);
                iB2 = jVar.B("5", false);
                Application application = Global.getApplication();
                int i13 = O9.f.pref_video_quality_sub_720p_new;
                string = application.getString(i13);
                StringBuilder sbG = androidx.constraintlayout.core.a.g(str3);
                sbG.append(Global.getApplication().getString(i13));
                string2 = sbG.toString();
            } else if (iKeyAt2 == 1536) {
                c4.j jVar2 = c4.i.f11670a;
                str = "6";
                iB = jVar2.B("6", true);
                iB2 = jVar2.B("6", false);
                Application application2 = Global.getApplication();
                int i14 = O9.f.pref_video_quality_sub_1080p_new;
                string = application2.getString(i14);
                StringBuilder sbG2 = androidx.constraintlayout.core.a.g(str3);
                sbG2.append(Global.getApplication().getString(i14));
                string2 = sbG2.toString();
            } else if (iKeyAt2 == 1792) {
                c4.j jVar3 = c4.i.f11670a;
                str = "7";
                iB = jVar3.B("7", true);
                iB2 = jVar3.B("7", false);
                Application application3 = Global.getApplication();
                int i15 = O9.f.pref_video_quality_sub_28k_new;
                string = application3.getString(i15);
                StringBuilder sbG3 = androidx.constraintlayout.core.a.g(str3);
                sbG3.append(Global.getApplication().getString(i15));
                string2 = sbG3.toString();
            } else if (iKeyAt2 == 2048) {
                c4.j jVar4 = c4.i.f11670a;
                str = "8";
                iB = jVar4.B("8", true);
                iB2 = jVar4.B("8", false);
                Application application4 = Global.getApplication();
                int i16 = O9.f.pref_video_quality_sub_4k_new;
                string = application4.getString(i16);
                StringBuilder sbG4 = androidx.constraintlayout.core.a.g(str3);
                sbG4.append(Global.getApplication().getString(i16));
                string2 = sbG4.toString();
            } else if (iKeyAt2 != 768256) {
                str2 = null;
                string2 = "";
                string3 = null;
                i10 = -1;
                iB = -1;
                com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                dVar.d = -1;
                dVar.e = -1;
                dVar.f12797i = -1;
                dVar.f12798j = -1;
                dVar.f12814z = 0;
                dVar.f12804p = str2;
                dVar.f12793c = iB;
                dVar.f12794f = iB;
                dVar.f12795g = i10;
                dVar.f12802n = string3;
                dVar.f12810v = string2;
                dVar.f12799k = -1;
                dVar.f12807s = !z10;
                dVar.f12808t = !z11;
                arrayList.add(dVar);
            } else {
                c4.j jVar5 = c4.i.f11670a;
                str = "3001";
                iB = jVar5.B("3001", true);
                iB2 = jVar5.B("3001", false);
                Application application5 = Global.getApplication();
                int i17 = O9.f.pref_video_quality_sub_8k_new;
                string3 = application5.getString(i17);
                StringBuilder sbG5 = androidx.constraintlayout.core.a.g(str3);
                sbG5.append(Global.getApplication().getString(i17));
                string2 = sbG5.toString();
                i10 = iB2;
                str2 = str;
                com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
                dVar2.d = -1;
                dVar2.e = -1;
                dVar2.f12797i = -1;
                dVar2.f12798j = -1;
                dVar2.f12814z = 0;
                dVar2.f12804p = str2;
                dVar2.f12793c = iB;
                dVar2.f12794f = iB;
                dVar2.f12795g = i10;
                dVar2.f12802n = string3;
                dVar2.f12810v = string2;
                dVar2.f12799k = -1;
                dVar2.f12807s = !z10;
                dVar2.f12808t = !z11;
                arrayList.add(dVar2);
            }
            string3 = string;
            i10 = iB2;
            str2 = str;
            com.android.camera.data.data.d dVar22 = new com.android.camera.data.data.d();
            dVar22.d = -1;
            dVar22.e = -1;
            dVar22.f12797i = -1;
            dVar22.f12798j = -1;
            dVar22.f12814z = 0;
            dVar22.f12804p = str2;
            dVar22.f12793c = iB;
            dVar22.f12794f = iB;
            dVar22.f12795g = i10;
            dVar22.f12802n = string3;
            dVar22.f12810v = string2;
            dVar22.f12799k = -1;
            dVar22.f12807s = !z10;
            dVar22.f12808t = !z11;
            arrayList.add(dVar22);
        }
        this.mItems = arrayList;
    }

    @Override // com.android.camera.data.data.c
    public final String getComponentValue(int i10) {
        return this.f11288a.l(i10);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    @JacocoForceIgnore
    public final String getDefaultValue(int i10) {
        return "6";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_video_quality_title_abbr;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null) {
            Log.e(this.TAG, "List is empty!", new Object[0]);
        }
        return this.mItems == null ? Collections.emptyList() : this.mItems;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getKey(int i10) {
        return "pref_video_sub_quality_key";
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
        return "ComponentConfigVideoSubQuality";
    }

    public final String h(int i10) {
        String str = "6";
        if (isEmpty()) {
            return "6";
        }
        String strL = this.f11288a.l(i10);
        if (this.mItems.size() < 2) {
            return strL;
        }
        ArrayList arrayList = new ArrayList();
        for (com.android.camera.data.data.d dVar : this.mItems) {
            if (!dVar.f12808t) {
                arrayList.add(dVar);
            }
        }
        int i11 = 0;
        while (i11 < arrayList.size()) {
            String str2 = ((com.android.camera.data.data.d) arrayList.get(i11)).f12804p;
            int i12 = i11 + 1;
            int i13 = i11 == arrayList.size() + (-1) ? 0 : i12;
            if (str2.equals(strL)) {
                str = ((com.android.camera.data.data.d) arrayList.get(i13)).f12804p;
            }
            i11 = i12;
        }
        return str;
    }

    public final String i(int i10) {
        String strL = this.f11288a.l(i10);
        strL.getClass();
        switch (strL) {
            case "5":
                return Global.getApplication().getString(O9.f.video_quality_resolution_720p);
            case "6":
                return Global.getApplication().getString(O9.f.video_quality_resolution_1080p);
            case "7":
                return Global.getApplication().getString(O9.f.pref_video_quality_sub_28k_new);
            case "8":
                return Global.getApplication().getString(O9.f.video_quality_resolution_4k);
            case "3001":
                return Global.getApplication().getString(O9.f.video_quality_resolution_8k);
            default:
                return null;
        }
    }

    @Override // com.android.camera.data.data.c
    public final boolean isShowText() {
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final void setComponentValue(int i10, String str) {
        this.f11288a.y(i10, str);
    }
}
