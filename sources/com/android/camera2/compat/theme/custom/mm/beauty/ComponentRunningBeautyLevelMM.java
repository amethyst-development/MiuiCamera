package com.android.camera2.compat.theme.custom.mm.beauty;

import P5.C0996g;
import android.util.Pair;
import android.util.Range;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.data.data.d;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ComponentRunningBeautyLevelMM extends c {
    public static final int DATA_MAX = 100;
    public static final int DATA_MIN = 0;
    public static final int TWO_WAY_DATA_MAX = 100;
    public static final int TWO_WAY_DATA_MIN = -100;

    public <D extends T9.a> ComponentRunningBeautyLevelMM(D d) {
        super(d);
    }

    public static List<String> createBeautyData(String str) {
        boolean z4;
        ArrayList arrayList = new ArrayList();
        str.getClass();
        switch (str) {
            case "pref_beautify_lips_ratio_key":
            case "pref_beautify_cheekbone":
            case "pref_beautify_chin_ratio_key":
            case "pref_beautify_temple":
            case "pref_beautify_jaw":
            case "pref_beautify_nose_tip":
            case "pref_beautify_hairline_ratio_key":
                z4 = true;
                break;
            default:
                z4 = false;
                break;
        }
        int i10 = z4 ? -100 : 0;
        for (int i11 = 0; i11 <= 100 - i10; i11++) {
            arrayList.add(String.valueOf(i10 + i11));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x014c A[PHI: r7
      0x014c: PHI (r7v18 java.lang.String) = (r7v15 java.lang.String), (r7v17 java.lang.String), (r7v21 java.lang.String) binds: [B:87:0x0158, B:89:0x0166, B:83:0x0148] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Pair<Integer, String> getComponentValueJudgeSelect(int i10, Range<Integer> range, int i11, int i12, String str) {
        String strValueOf;
        int i13 = 3;
        str.getClass();
        switch (str) {
            case "DEFAULT":
                strValueOf = String.valueOf(i11);
                break;
            case "ON":
                if (i10 == 0) {
                    i10 = i11 == 0 ? 40 : i11;
                }
                strValueOf = String.valueOf(i10);
                break;
            case "UP":
                strValueOf = String.valueOf(i10 + 20);
                break;
            case "MAX":
                strValueOf = String.valueOf(range.getUpper());
                break;
            case "MIN":
                strValueOf = String.valueOf(range.getLower());
                break;
            case "OFF":
                strValueOf = SessionDescription.SUPPORTED_SDP_VERSION;
                break;
            case "DOWN":
                strValueOf = String.valueOf(i10 - 20);
                break;
            default:
                if (str.startsWith(c.VALUE_SELECT_ADD)) {
                    String[] strArrSplit = str.split("_");
                    strValueOf = String.valueOf(Integer.parseInt(strArrSplit.length == 2 ? strArrSplit[1] : "5") + i10);
                    break;
                } else {
                    if (!str.startsWith(c.VALUE_SELECT_SUB)) {
                        boolean zStartsWith = str.startsWith(c.VALUE_SELECT_MULTIPLY);
                        String str2 = ExifInterface.GPS_MEASUREMENT_3D;
                        if (zStartsWith) {
                            String[] strArrSplit2 = str.split("_");
                            if (strArrSplit2.length == 2) {
                                str2 = strArrSplit2[1];
                            }
                            strValueOf = String.valueOf(i10 == 0 ? Integer.parseInt(str2) * 10 : i10 < 0 ? i10 / Integer.parseInt(str2) : i10 * Integer.parseInt(str2));
                        } else if (!str.startsWith(c.VALUE_SELECT_DIVIDE)) {
                            strValueOf = str;
                        } else {
                            String[] strArrSplit3 = str.split("_");
                            if (strArrSplit3.length == 2) {
                                str2 = strArrSplit3[1];
                            }
                            strValueOf = String.valueOf(i10 == 0 ? Integer.parseInt(str2) * (-10) : i10 < 0 ? i10 * Integer.parseInt(str2) : i10 / Integer.parseInt(str2));
                        }
                    } else {
                        String[] strArrSplit4 = str.split("_");
                        strValueOf = String.valueOf(i10 - Integer.parseInt(strArrSplit4.length == 2 ? strArrSplit4[1] : "5"));
                    }
                    break;
                }
                break;
        }
        int i14 = Integer.parseInt(strValueOf);
        if (i14 > ((Integer) range.getUpper()).intValue()) {
            strValueOf = String.valueOf(range.getUpper());
            i13 = !str.equals(c.VALUE_SELECT_MAX) ? 2 : 0;
        } else if (i14 < ((Integer) range.getLower()).intValue()) {
            strValueOf = String.valueOf(range.getLower());
            if (str.equals(c.VALUE_SELECT_MIN)) {
            }
        }
        return new Pair<>(Integer.valueOf(i13), strValueOf);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public String getDefaultValue(int i10) {
        return "";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public int getDisplayTitleString() {
        return R.string.g6c;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public List<d> getItems() {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public String getKey(int i10) {
        return "pref_f_number";
    }

    @Override // com.android.camera.data.data.c
    public String getTag() {
        return "ComponentRunningBeautyLevelMM";
    }

    public void reInit(C0996g c0996g) {
    }
}
