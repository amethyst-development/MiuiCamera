package b0;

import A.N2;
import android.app.Application;
import android.util.SparseBooleanArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b0.b1;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.onetrack.util.ab;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: b0.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1299g0 extends com.android.camera.data.data.c implements com.android.camera.data.data.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1297f0 f11287a;

    static {
        new ArrayList();
    }

    @Nullable
    public static String g(@Nullable String str) {
        str.getClass();
        switch (str) {
            case "":
                return Global.getApplication().getString(O9.f.video_quality_fps_30);
            case "24":
                return Global.getApplication().getString(O9.f.video_quality_fps_24);
            case "60":
                return Global.getApplication().getString(O9.f.video_quality_fps_60);
            case "120":
                return Global.getApplication().getString(O9.f.video_quality_fps_120);
            default:
                return null;
        }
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
        return this.f11287a.disableUpdate();
    }

    @Override // com.android.camera.data.data.c
    public final String getComponentValue(int i10) {
        return this.f11287a.k(i10);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    @JacocoForceIgnore
    public final String getDefaultValue(int i10) {
        return "";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_video_fps_title_abbr;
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
        return "pref_video_sub_fps_key";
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
        return "ComponentConfigVideoSubFPS";
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(SparseBooleanArray sparseBooleanArray, b1.a aVar, int i10, SparseBooleanArray sparseBooleanArray2) {
        boolean z4;
        String str;
        int iU;
        int iU2;
        String string;
        String string2;
        String string3;
        int iU3;
        ArrayList arrayList = new ArrayList();
        SparseBooleanArray sparseBooleanArray3 = new SparseBooleanArray();
        boolean z7 = false;
        for (int i11 = 0; i11 < sparseBooleanArray.size(); i11++) {
            int iKeyAt = sparseBooleanArray.keyAt(i11);
            boolean z10 = sparseBooleanArray.get(iKeyAt);
            int iD = b1.d(iKeyAt);
            int i12 = iD ^ iKeyAt;
            if (iD != i10) {
                z10 = false;
            }
            if (z10 && !aVar.a(iKeyAt)) {
                z10 = false;
            }
            if (iD == i10 && !sparseBooleanArray3.get(i12, false)) {
                sparseBooleanArray3.put(i12, z10);
            }
        }
        int i13 = 0;
        while (i13 < sparseBooleanArray3.size()) {
            int iKeyAt2 = sparseBooleanArray3.keyAt(i13);
            boolean z11 = (sparseBooleanArray3.get(iKeyAt2) || aVar.f11259f) ? true : z7;
            if (!z11 || !sparseBooleanArray2.get(i10 | iKeyAt2, z7)) {
                z4 = aVar.f11259f ? true : z7;
            }
            String str2 = Global.getContext().getResources().getString(O9.f.config_name_video_quality) + ab.b;
            if (iKeyAt2 != 24) {
                str = "";
                if (iKeyAt2 == 30) {
                    c4.j jVar = c4.i.f11670a;
                    iU = jVar.U("", true);
                    iU2 = jVar.U("", false);
                    Application application = Global.getApplication();
                    int i14 = O9.f.pref_video_quality_sub_30fps_new;
                    string = application.getString(i14);
                    StringBuilder sbG = androidx.constraintlayout.core.a.g(str2);
                    sbG.append(Global.getApplication().getString(i14));
                    string2 = sbG.toString();
                } else if (iKeyAt2 != 60) {
                    if (iKeyAt2 != 120) {
                        string3 = null;
                        string2 = "";
                        iU = -1;
                        str = null;
                        iU3 = -1;
                    } else {
                        c4.j jVar2 = c4.i.f11670a;
                        str = "120";
                        iU = jVar2.U("120", true);
                        iU3 = jVar2.U("120", z7);
                        Application application2 = Global.getApplication();
                        int i15 = O9.f.pref_video_quality_sub_120fps_new;
                        string3 = application2.getString(i15);
                        StringBuilder sbG2 = androidx.constraintlayout.core.a.g(str2);
                        sbG2.append(Global.getApplication().getString(i15));
                        string2 = sbG2.toString();
                    }
                    com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = str;
                    dVar.f12793c = iU;
                    dVar.f12794f = iU;
                    dVar.f12795g = iU3;
                    dVar.f12802n = string3;
                    dVar.f12810v = string2;
                    dVar.f12807s = !z11;
                    dVar.f12808t = !z4;
                    dVar.f12799k = -1;
                    arrayList.add(dVar);
                    i13++;
                    z7 = false;
                } else {
                    c4.j jVar3 = c4.i.f11670a;
                    str = "60";
                    iU = jVar3.U("60", true);
                    iU2 = jVar3.U("60", false);
                    Application application3 = Global.getApplication();
                    int i16 = O9.f.pref_video_quality_sub_60fps_new;
                    string = application3.getString(i16);
                    StringBuilder sbG3 = androidx.constraintlayout.core.a.g(str2);
                    sbG3.append(Global.getApplication().getString(i16));
                    string2 = sbG3.toString();
                }
            } else {
                c4.j jVar4 = c4.i.f11670a;
                str = "24";
                iU = jVar4.U("24", true);
                iU2 = jVar4.U("24", false);
                Application application4 = Global.getApplication();
                int i17 = O9.f.pref_video_quality_sub_24fps_new;
                string = application4.getString(i17);
                StringBuilder sbG4 = androidx.constraintlayout.core.a.g(str2);
                sbG4.append(Global.getApplication().getString(i17));
                string2 = sbG4.toString();
            }
            string3 = string;
            iU3 = iU2;
            com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
            dVar2.d = -1;
            dVar2.e = -1;
            dVar2.f12797i = -1;
            dVar2.f12798j = -1;
            dVar2.f12814z = 0;
            dVar2.f12804p = str;
            dVar2.f12793c = iU;
            dVar2.f12794f = iU;
            dVar2.f12795g = iU3;
            dVar2.f12802n = string3;
            dVar2.f12810v = string2;
            dVar2.f12807s = !z11;
            dVar2.f12808t = !z4;
            dVar2.f12799k = -1;
            arrayList.add(dVar2);
            i13++;
            z7 = false;
        }
        this.mItems = arrayList;
    }

    public final String i(int i10) {
        String str = null;
        if (isEmpty()) {
            return null;
        }
        String strK = this.f11287a.k(i10);
        if (this.mItems.size() < 2) {
            return strK;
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
            if (str2.equals(strK)) {
                str = ((com.android.camera.data.data.d) arrayList.get(i13)).f12804p;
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
    public final void setComponentValue(int i10, String str) {
        this.f11287a.x(i10, str);
    }
}
