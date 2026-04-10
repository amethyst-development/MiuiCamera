package b0;

import P5.C0998h;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.core.math.MathUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.xiaomi.camera.basic.Global;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class E0 extends com.android.camera.data.data.c implements com.android.camera.data.data.r<Integer, Integer>, com.android.camera.data.data.k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f11201c = String.valueOf(-1);
    public static final String d = String.valueOf(1000);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11202a;
    public boolean b;

    @Override // com.android.camera.data.data.r
    public final boolean a() {
        return !this.b && this.f11202a;
    }

    @Override // com.android.camera.data.data.r
    public final String b(int i10) {
        return this.b ? Global.getContext().getString(O9.f.pref_camera_focusmode_entry_fixed_abbr) : a() ? Global.getContext().getString(O9.f.pref_manually_extra_focusmode_text_show_auto_abbr) : Global.getContext().getString(O9.f.pref_manually_extra_focusmode_text_show_manually_abbr);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        this.b = !C0998h.w0(r2.f12822c);
        int i10 = tVar.f12821a;
        if (com.android.camera.data.data.r.d(i10)) {
            g(i10, getComponentValue(i10));
        } else {
            this.f11202a = false;
        }
    }

    @Override // com.android.camera.data.data.c
    public final boolean checkValueValid(int i10, String str) {
        boolean z4 = this.b;
        String str2 = f11201c;
        if (!z4 || str2.equals(str)) {
            return this.b || !str2.equals(str);
        }
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final boolean disableUpdate() {
        return this.b || com.android.camera.data.data.v.A();
    }

    @Override // com.android.camera.data.data.r
    public final String e(int i10) {
        return getDefaultValue(this.mCurrentMode);
    }

    public final void g(int i10, String str) {
        this.f11202a = getDefaultValue(i10).equals(str);
    }

    @Override // com.android.camera.data.data.c
    public final String getComponentNextValue(int i10, boolean z4) {
        Integer numValueOf = Integer.valueOf(getComponentValue(i10));
        if (numValueOf.intValue() == -1) {
            return f11201c;
        }
        int iIntValue = numValueOf.intValue();
        return String.valueOf(Integer.valueOf(MathUtils.clamp(z4 ? iIntValue - 10 : iIntValue + 10, 0, 1000)));
    }

    @Override // com.android.camera.data.data.c
    public final int getContentDescriptionString() {
        return O9.f.parameter_focus_title;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return this.b ? f11201c : d;
    }

    @Override // com.android.camera.data.data.c
    @StringRes
    @JacocoForceIgnore
    public final int getDefaultValueDisplayString(int i10) {
        return this.b ? O9.f.pref_camera_focusmode_entry_fixed_abbr : O9.f.pref_manually_extra_focusmode_text_show_auto_abbr;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_qc_focus_position_title_abbr;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null) {
            ArrayList arrayList = new ArrayList();
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.f12793c = -1;
            dVar.d = -1;
            dVar.e = -1;
            dVar.f12794f = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12814z = 0;
            dVar.f12804p = d;
            dVar.f12799k = O9.f.pref_manually_extra_focusmode_text_show_auto_abbr;
            com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
            dVarB.f12793c = -1;
            dVarB.d = -1;
            dVarB.e = -1;
            dVarB.f12794f = -1;
            dVarB.f12797i = -1;
            dVarB.f12798j = -1;
            dVarB.f12814z = 0;
            dVarB.f12804p = "manual";
            dVarB.f12799k = O9.f.pref_manually_extra_focusmode_text_show_manually_abbr;
            com.android.camera.data.data.d dVarB2 = A.P.b(arrayList, dVarB);
            dVarB2.f12793c = -1;
            dVarB2.d = -1;
            dVarB2.e = -1;
            dVarB2.f12794f = -1;
            dVarB2.f12797i = -1;
            dVarB2.f12798j = -1;
            dVarB2.f12814z = 0;
            dVarB2.f12804p = f11201c;
            dVarB2.f12799k = O9.f.pref_manually_extra_focusmode_text_show_fixed_abbr;
            arrayList.add(dVarB2);
            this.mItems = Collections.unmodifiableList(arrayList);
        }
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return i10 != 164 ? i10 != 169 ? i10 != 180 ? (i10 == 225 || i10 == 229) ? "pref_street_focus_position_key" : "pref_focus_position_key" : "pref_pro_video_focus_position_key" : "pref_fastmotion_pro_focus_position_key" : "pref_cinemaster_pro_focus_position_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentManuallyFocus";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.android.camera.data.data.c
    @StringRes
    public final int getValueDisplayString(int i10) {
        return getValueDisplayString(i10, getComponentValue(i10));
    }

    @Override // com.android.camera.data.data.c
    public final boolean isModified(int i10) {
        return !this.b && super.isModified(i10);
    }

    @Override // com.android.camera.data.data.c
    public final void reset(int i10) {
        super.reset(i10);
        g(i10, getComponentValue(i10));
    }

    @Override // com.android.camera.data.data.c
    public final void resetComponentValue(int i10) {
        setComponentValue(i10, getDefaultValue(i10));
    }

    @Override // com.android.camera.data.data.c
    @StringRes
    public final int getValueDisplayString(int i10, String str) {
        if (str.equals(d)) {
            return O9.f.pref_manually_extra_focusmode_text_show_auto_abbr;
        }
        if (str.equals(f11201c)) {
            return O9.f.pref_manually_extra_focusmode_text_show_fixed_abbr;
        }
        return O9.f.pref_manually_extra_focusmode_text_show_manually_abbr;
    }
}
