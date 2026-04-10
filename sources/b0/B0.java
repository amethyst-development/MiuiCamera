package b0;

import A.C0644w3;
import A3.H2;
import P5.C0996g;
import P5.C0998h;
import android.icu.text.DecimalFormat;
import android.icu.text.DecimalFormatSymbols;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Range;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.firebase.crashlytics.internal.common.IdManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.apache.xmlbeans.impl.common.NameUtil;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public class B0 extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11177a;
    public Range<Integer> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f11178c;
    public String d;
    public com.android.camera.data.data.d[] e;

    public static boolean k(int i10) {
        boolean z4 = C3593b.f29847h;
        boolean z7 = C3593b.C0436b.f29857a.p1() && (i10 == 171 || i10 == 173 || i10 == 175);
        if (com.android.camera.module.L.m(i10) || i10 == 163 || i10 == 162 || i10 == 228 || i10 == 227 || z7) {
            return true;
        }
        com.android.camera.data.data.o.O(i10);
        com.android.camera.data.data.o.R(i10);
        return false;
    }

    public static boolean l(int i10) {
        return i10 == 164 || i10 == 167 || i10 == 169 || i10 == 180 || i10 == 225 || i10 == 227 || i10 == 229;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final boolean checkValueValid(int i10, String str) {
        if (!TextUtils.isEmpty(str)) {
            for (com.android.camera.data.data.d dVar : g()) {
                if (dVar.f12804p.equals(str)) {
                    return true;
                }
            }
        }
        Log.d("ComponentManuallyEV", "checkValueValid: invalid value!", new Object[0]);
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final boolean disableUpdate() {
        return this.f11177a;
    }

    public final com.android.camera.data.data.d[] g() {
        com.android.camera.data.data.d[] dVarArr = this.e;
        if (dVarArr != null) {
            return dVarArr;
        }
        this.mIsDisplayStringFromResourceId = false;
        this.mIsKeepValueWhenDisabled = true;
        ArrayList arrayList = new ArrayList();
        C0996g c0996g = this.mCapabilities;
        Range<Integer> rangeP = C0998h.p(c0996g);
        if (rangeP == null) {
            Log.w("ComponentManuallyEV", "getEvItems failed because of exposure range is null", new Object[0]);
            return new com.android.camera.data.data.d[0];
        }
        int iIntValue = ((Integer) rangeP.getLower()).intValue();
        int iIntValue2 = ((Integer) rangeP.getUpper()).intValue();
        float fQ = C0998h.q(c0996g);
        float f10 = iIntValue * fQ;
        float f11 = iIntValue2 * fQ;
        DecimalFormat decimalFormat = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.ENGLISH);
        decimalFormatSymbols.setDecimalSeparator(NameUtil.PERIOD);
        decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
        float f12 = fQ * 2.0f;
        while (f10 < 0.001f + f11) {
            String str = decimalFormat.format(f10);
            if (str.equals("-0.0") || str.equals(IdManager.DEFAULT_VERSION_NAME)) {
                str = SessionDescription.SUPPORTED_SDP_VERSION;
            }
            String strConcat = f10 > 0.01f ? "+".concat(str) : str;
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.f12793c = -1;
            dVar.d = -1;
            dVar.e = -1;
            dVar.f12794f = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12799k = -1;
            dVar.f12814z = 0;
            dVar.f12804p = str;
            dVar.f12802n = strConcat;
            arrayList.add(dVar);
            f10 += f12;
        }
        com.android.camera.data.data.d[] dVarArr2 = (com.android.camera.data.data.d[]) arrayList.toArray(new com.android.camera.data.data.d[arrayList.size()]);
        this.e = dVarArr2;
        return dVarArr2;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getComponentValue(int i10) {
        String componentValue = this.d;
        if (componentValue == null) {
            componentValue = super.getComponentValue(i10);
        }
        if (isEmpty()) {
            return componentValue;
        }
        com.android.camera.data.data.d dVar = this.mItems.get(this.mItems.size() - 1);
        if (dVar == null) {
            Log.e("ComponentManuallyEV", "getComponentValue: NPE", new Object[0]);
            return componentValue;
        }
        String str = dVar.f12804p;
        if (Float.parseFloat(componentValue) <= Float.parseFloat(str)) {
            return componentValue;
        }
        setComponentValue(i10, str);
        return str;
    }

    @Override // com.android.camera.data.data.c
    public final Pair<Integer, String> getComponentValueJudgeSelect(int i10, String str) {
        List<com.android.camera.data.data.d> listH;
        String str2;
        String str3;
        String componentNextValue;
        boolean z4;
        int i11;
        String str4;
        listH = this.mItems;
        if (listH == null || listH.isEmpty()) {
            listH = h(this.mCapabilities);
        }
        str2 = ((com.android.camera.data.data.d) H2.g(1, listH)).f12804p;
        str3 = listH.get(0).f12804p;
        str.getClass();
        switch (str) {
            case "DEFAULT":
                componentNextValue = SessionDescription.SUPPORTED_SDP_VERSION;
                z4 = true;
                break;
            case "UP":
                componentNextValue = getComponentNextValue(listH, super.getComponentValue(i10), i10, true);
                z4 = true;
                break;
            case "MAX":
                z4 = true;
                componentNextValue = str2;
                break;
            case "MIN":
                z4 = true;
                componentNextValue = str3;
                break;
            case "DOWN":
                componentNextValue = getComponentNextValue(listH, super.getComponentValue(i10), i10, false);
                z4 = true;
                break;
            default:
                String componentValue = super.getComponentValue(i10);
                if (!str.startsWith(com.android.camera.data.data.c.VALUE_SELECT_ADD)) {
                    if (str.startsWith(com.android.camera.data.data.c.VALUE_SELECT_SUB)) {
                        String[] strArrSplit = str.split("_");
                        componentNextValue = String.valueOf(Float.parseFloat(componentValue) - Float.parseFloat(strArrSplit.length == 2 ? strArrSplit[1] : "0.3f"));
                    } else if (str.startsWith(com.android.camera.data.data.c.VALUE_SELECT_MULTIPLY)) {
                        String[] strArrSplit2 = str.split("_");
                        str4 = strArrSplit2.length == 2 ? strArrSplit2[1] : "3f";
                        float f10 = Float.parseFloat(componentValue);
                        componentNextValue = f10 == 0.0f ? String.valueOf(Float.parseFloat(str4) * 0.3f) : f10 < 0.0f ? String.valueOf(f10 / Float.parseFloat(str4)) : String.valueOf(Float.parseFloat(str4) * f10);
                    } else if (str.startsWith(com.android.camera.data.data.c.VALUE_SELECT_DIVIDE)) {
                        String[] strArrSplit3 = str.split("_");
                        str4 = strArrSplit3.length == 2 ? strArrSplit3[1] : "3f";
                        float f11 = Float.parseFloat(componentValue);
                        componentNextValue = f11 == 0.0f ? String.valueOf(Float.parseFloat(str4) * (-0.3f)) : Float.parseFloat(componentValue) < 0.0f ? String.valueOf(Float.parseFloat(str4) * f11) : String.valueOf(f11 / Float.parseFloat(str4));
                    } else {
                        componentNextValue = str;
                    }
                    z4 = false;
                    break;
                } else {
                    String[] strArrSplit4 = str.split("_");
                    componentNextValue = String.valueOf(Float.parseFloat(strArrSplit4.length == 2 ? strArrSplit4[1] : "0.3f") + Float.parseFloat(componentValue));
                }
                z4 = true;
                break;
        }
        float f12 = Float.parseFloat(componentNextValue);
        DecimalFormat decimalFormat = new DecimalFormat("0.00");
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.ENGLISH);
        decimalFormatSymbols.setDecimalSeparator(NameUtil.PERIOD);
        decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
        String str5 = decimalFormat.format(f12);
        float f13 = Float.parseFloat(str2);
        float f14 = Float.parseFloat(str3);
        if (f12 >= f13) {
            i11 = !str.equals(com.android.camera.data.data.c.VALUE_SELECT_MAX) ? 2 : 0;
        } else if (f12 <= f14) {
            i11 = str.equals(com.android.camera.data.data.c.VALUE_SELECT_MIN) ? 0 : 3;
            str2 = str3;
        } else {
            float f15 = Float.parseFloat(str5);
            String str6 = null;
            if (z4) {
                int i12 = 0;
                while (true) {
                    if (i12 < listH.size()) {
                        if (Float.parseFloat(listH.get(i12).f12804p) >= f15) {
                            str6 = listH.get(i12).f12804p;
                        } else {
                            i12++;
                        }
                    }
                }
            } else {
                for (int size = listH.size() - 1; size >= 0; size--) {
                    if (Float.parseFloat(listH.get(size).f12804p) <= f15) {
                        str2 = listH.get(size).f12804p;
                    }
                }
            }
            str2 = str6;
        }
        return new Pair<>(Integer.valueOf(i11), str2);
    }

    @Override // com.android.camera.data.data.c
    public final int getContentDescriptionString() {
        return O9.f.parameter_exposure_title;
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_manually_exposure_value_abbr;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        if (i10 == 164) {
            return "pref_qc_camera_cinemaster_pro_exposure_value_key";
        }
        if (i10 == 167) {
            return "pref_qc_camera_pro_exposure_value_key";
        }
        if (i10 == 169) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.h1();
            return "pref_qc_camera_fastmotion_pro_exposure_value_key";
        }
        if (i10 == 172) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.b1(Z.a.f().z());
        } else {
            if (i10 == 180) {
                return "pref_qc_camera_pro_video_exposure_value_key";
            }
            if (i10 == 225) {
                return "pref_qc_camera_street_exposure_value_key";
            }
            if (i10 == 227) {
                return "pref_qc_camera_cinematic_exposure_value_key";
            }
            if (i10 == 229) {
                return "pref_qc_camera_street_exposure_value_key";
            }
        }
        return C0644w3.i("pref_qc_camera_manual_exposure_value_key_", i10);
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentManuallyEV";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getValueDisplayString(int i10) {
        String componentValue = getComponentValue(i10);
        for (com.android.camera.data.data.d dVar : g()) {
            if (dVar.f12804p.equals(componentValue)) {
                return dVar.f12799k;
            }
        }
        throw new IllegalArgumentException("invalid value");
    }

    public final ArrayList h(C0996g c0996g) {
        ArrayList arrayList = new ArrayList();
        com.android.camera.data.data.d[] dVarArrG = g();
        arrayList.add(dVarArrG[0]);
        Range<Integer> rangeP = C0998h.p(c0996g);
        this.b = rangeP;
        if (rangeP != null) {
            int iIntValue = ((Integer) rangeP.getLower()).intValue();
            int iIntValue2 = ((Integer) this.b.getUpper()).intValue();
            float fQ = C0998h.q(c0996g);
            this.f11178c = fQ;
            float f10 = iIntValue * fQ * 2.0f;
            float f11 = iIntValue2 * fQ * 2.0f;
            for (int i10 = 1; i10 < dVarArrG.length; i10++) {
                com.android.camera.data.data.d dVar = dVarArrG[i10];
                float f12 = Float.parseFloat(dVar.f12804p);
                if (f10 <= f12 && f12 <= f11) {
                    arrayList.add(dVar);
                }
            }
        }
        return arrayList;
    }

    public ArrayList i(int i10, int i11, C0996g c0996g) {
        this.mCurrentMode = i10;
        this.mCapabilities = c0996g;
        this.d = (C3290b.Z() || i11 == 1) ? SessionDescription.SUPPORTED_SDP_VERSION : null;
        ArrayList arrayList = new ArrayList();
        if (isSupportMode(i10)) {
            arrayList = h(this.mCapabilities);
        }
        this.mItems = Collections.unmodifiableList(arrayList);
        return arrayList;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return l(i10) || k(i10);
    }

    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;)V */
    @Override // com.android.camera.data.data.p
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void c(com.android.camera.data.data.t tVar) {
        i(tVar.f12821a, tVar.b, tVar.f12822c);
    }

    @Override // com.android.camera.data.data.c
    public final boolean onAgentOperation(int i10, String str) {
        str.getClass();
        if (str.equals(com.android.camera.data.data.c.VALUE_SELECT_UP)) {
            setComponentValue(i10, getComponentNextValue(i10, true));
            return true;
        }
        if (!str.equals(com.android.camera.data.data.c.VALUE_SELECT_DOWN)) {
            return false;
        }
        setComponentValue(i10, getComponentNextValue(i10, false));
        return true;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final void resetComponentValue(int i10) {
        super.resetComponentValue(i10);
        setComponentValue(i10, SessionDescription.SUPPORTED_SDP_VERSION);
    }
}
