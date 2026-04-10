package b0;

import A.B2;
import A.C0542c0;
import A.C0644w3;
import A.N2;
import P5.C0996g;
import P5.C0998h;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Size;
import android.util.SparseBooleanArray;
import androidx.annotation.NonNull;
import b0.b1;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.onetrack.util.ab;
import d6.C2215h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import k0.C2825a;
import org.apache.poi.hssf.record.BOFRecord;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: b0.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1297f0 extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseBooleanArray f11282a;
    public SparseBooleanArray b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0996g f11283c;
    public b1.a d;
    public C1301h0 e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C1299g0 f11284f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HashMap<Integer, List<Integer>> f11285g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11286h;

    public static String A(int i10, int i11) {
        return i11 == 30 ? C0542c0.k(new StringBuilder(), "", i10 >> 8) : A.O.c(new StringBuilder(), i10 >> 8, i11, ab.b);
    }

    @JacocoIgnore(ignore = false, key = "supportAiEnhancedVideo", type = 2)
    public static ArrayList B(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Integer.valueOf(b1.e(str)));
        }
        return arrayList;
    }

    @JacocoForceIgnore
    public static int g(Size size) {
        int width = size.getWidth();
        int height = size.getHeight();
        if (width < height) {
            width = size.getHeight();
            height = size.getWidth();
        }
        if (width == 1920 && height == 1080) {
            return 6;
        }
        if (width == 3840 && height == 2160) {
            return 8;
        }
        if (width == 1280 && height == 720) {
            return 5;
        }
        return (width < 640 || height != 480) ? -1 : 4;
    }

    public static boolean j(int i10, b1.a aVar, List list) {
        if (list == null || list.isEmpty()) {
            if (aVar == null) {
                return true;
            }
            return aVar.a(i10);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) it.next()).intValue() == i10) {
                if (aVar == null) {
                    return true;
                }
                return aVar.a(i10);
            }
        }
        return false;
    }

    public static boolean r(int i10) {
        C0996g c0996gO = F3.f.T().O(i10);
        List listC0 = c0996gO == null ? null : c0996gO.c0(32772, MediaRecorder.class);
        return listC0 != null && listC0.contains(new Size(1920, 1080)) && CamcorderProfile.hasProfile(i10, 6);
    }

    public static boolean s(String str, String str2, C0996g c0996g) {
        Log.d("ComponentConfigVideoQuality", A.N.g("isNeedMutexHdr: qualityStr: ", str, ", fpsStr: ", str2), new Object[0]);
        int i10 = str2.equals("") ? 30 : Integer.parseInt(str2);
        int i11 = Integer.parseInt(str) << 8;
        Log.d("ComponentConfigVideoQuality", A.O.c(A.P.g("isNeedMutexHdr: qualityStr: ", str, ", fpsStr: ", str2, ", quality: "), i11, i10, ", fps: "), new Object[0]);
        int i12 = i11 | i10;
        if (c0996g.f7418x3 == null) {
            c0996g.f7418x3 = c0996g.G0(C2215h.f21094q2);
        }
        ArrayList arrayList = c0996g.f7418x3;
        if (arrayList.isEmpty()) {
            int iD = b1.d(i12);
            int i13 = i12 ^ iD;
            if (iD <= 2048 && i13 == 30) {
                return false;
            }
        } else if (arrayList.contains(Integer.valueOf(i12))) {
            return false;
        }
        return true;
    }

    public static boolean u(int i10, int i11, C0996g c0996g) {
        ArrayList<P5.H0> arrayListZ = C0998h.Z(c0996g);
        if (arrayListZ != null && !arrayListZ.isEmpty()) {
            for (P5.H0 h02 : arrayListZ) {
                if (h02.f6774a == i10 && h02.b == i11 && h02.f6775c == 60) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        w(tVar2.f12821a, tVar2.b, tVar2.d, tVar2.f12822c);
    }

    @Override // com.android.camera.data.data.c
    public final boolean checkValueValid(int i10, String str) {
        if (isContain(str, this.mItems, true)) {
            return true;
        }
        LogC.v("ComponentConfigVideoQuality", N2.g("checkValueValid: invalid value: ", str), new Object[0]);
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final boolean disableUpdate() {
        return this.mItems == null || this.mItems.size() == 1 || supprotedItemsSize(this.mItems) <= 1;
    }

    @Override // com.android.camera.data.data.c
    public final String getComponentValue(int i10) {
        return o(i10, "", false);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        int i11 = this.f11286h;
        if (i11 == 0) {
            return "6";
        }
        int iD = b1.d(i11);
        return A(iD, i11 ^ iD);
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pref_video_quality_title;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null) {
            Log.e("ComponentConfigVideoQuality", "List is empty!", new Object[0]);
        }
        return this.mItems == null ? Collections.emptyList() : this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        if (com.android.camera.data.data.h.o0()) {
            return com.android.camera.data.data.c.getKey4ExternalScreen("pref_video_quality_key_" + i10);
        }
        if (i10 == 161) {
            return "pref_camera_fun_video_quality";
        }
        if (i10 == 164) {
            return "pref_camera_pro_video_quality";
        }
        if (i10 != 167) {
            if (i10 == 169) {
                return "pref_camera_fastmotion_quality";
            }
            if (i10 == 180) {
                return "pref_camera_pro_video_quality";
            }
            if (i10 == 214) {
                return "pref_camera_super_night_video_quality";
            }
            if (i10 != 227) {
                return com.android.camera.data.data.v.T() ? "pref_camera_super_night_video_quality" : "pref_video_quality_key";
            }
        }
        return C0644w3.i("pref_video_quality_key_", i10);
    }

    @Override // com.android.camera.data.data.c
    public final String getPersistValue(int i10) {
        return super.getComponentValue(i10);
    }

    @Override // com.android.camera.data.data.c
    public final String getPreferComponentValue(int i10) {
        return o(i10, "", false);
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigVideoQuality";
    }

    @JacocoForceIgnore
    public final void h(int i10, ArrayList arrayList, b1.a aVar) {
        C0996g c0996gO = F3.f.T().O(i10);
        if (c0996gO == null) {
            return;
        }
        i(arrayList, c0996gO.c0(32772, MediaRecorder.class), aVar, (C0998h.R1(c0996gO) && c0996gO.w() == 0) ? C0998h.Q3(c0996gO) : null, i10, c0996gO);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0159  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(ArrayList arrayList, List list, b1.a aVar, List list2, int i10, C0996g c0996g) {
        boolean z4;
        if (list.contains(new Size(1280, 720)) && CamcorderProfile.hasProfile(i10, 5) && j(1310, aVar, list2)) {
            arrayList.add(1310);
        }
        if (list.contains(new Size(1920, 1080)) && CamcorderProfile.hasProfile(i10, 6)) {
            if (list2 != null) {
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((Integer) it.next()).intValue() == 1560) {
                        arrayList.add(1560);
                        break;
                    }
                }
            }
            if (j(1566, aVar, list2)) {
                arrayList.add(1566);
            }
            if (j(1596, aVar, list2) && u(1920, 1080, c0996g)) {
                arrayList.add(1596);
            }
        }
        if (C0998h.I3(c0996g) && com.android.camera.data.data.v.P(this.mCurrentMode) && list.contains(new Size(2816, 1584)) && (!C3290b.Z() || C3290b.Y())) {
            if (j(1822, aVar, list2)) {
                arrayList.add(1822);
            }
            if (j(1852, aVar, list2)) {
                arrayList.add(1852);
            }
        }
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.e5() && list.contains(new Size(3840, 2160))) {
            if (list2 == null || list2.isEmpty()) {
                z4 = false;
                if (!CamcorderProfile.hasProfile(i10, C0996g.e()) || z4) {
                    if (list2 != null) {
                        if (C0998h.D1(2048, 24, c0996g) && j(2072, aVar, list2)) {
                            arrayList.add(2072);
                        }
                        if (j(2078, aVar, list2)) {
                            arrayList.add(2078);
                        }
                        if (j(2108, aVar, list2) && u(3840, 2160, c0996g)) {
                            arrayList.add(2108);
                        }
                        if (j(2168, aVar, list2) && C0998h.q3(c0996g)) {
                            arrayList.add(2168);
                        }
                    } else {
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            if (((Integer) it2.next()).intValue() == 2072) {
                                break;
                            }
                        }
                        if (C0998h.D1(2048, 24, c0996g)) {
                            arrayList.add(2072);
                        }
                        if (j(2078, aVar, list2)) {
                        }
                        if (j(2108, aVar, list2)) {
                            arrayList.add(2108);
                        }
                        if (j(2168, aVar, list2)) {
                            arrayList.add(2168);
                        }
                    }
                }
            } else {
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    if (b1.d(((Integer) it3.next()).intValue()) == 2048) {
                        z4 = true;
                        break;
                    }
                }
                z4 = false;
                if (!CamcorderProfile.hasProfile(i10, C0996g.e())) {
                    if (list2 != null) {
                    }
                }
            }
        }
        int iF = C0996g.f();
        boolean z10 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.e5() && list.contains(new Size(7680, 4320)) && CamcorderProfile.hasProfile(i10, iF)) {
            if (C0998h.D1(768256, 24, c0996g) && j(768280, aVar, list2)) {
                arrayList.add(768280);
            }
            if (C0998h.D1(768256, 30, c0996g) && j(768286, aVar, list2)) {
                arrayList.add(768286);
            }
        }
    }

    @Override // com.android.camera.data.data.c
    public final boolean isShowText() {
        return false;
    }

    public final String k(int i10) {
        String[] strArrSplit = getComponentValue(i10).split(ab.b);
        return strArrSplit.length == 1 ? "" : strArrSplit[1];
    }

    public final String l(int i10) {
        String componentValue = getComponentValue(i10);
        String[] strArrSplit = componentValue.split(ab.b);
        return strArrSplit.length == 1 ? componentValue : strArrSplit[0];
    }

    public final int m(String str) {
        HashMap<Integer, List<Integer>> map = this.f11285g;
        if (map != null && map.size() != 0) {
            int iE = b1.e(str);
            for (Integer num : this.f11285g.keySet()) {
                if (this.f11285g.get(num).contains(Integer.valueOf(iE))) {
                    return num.intValue();
                }
            }
        }
        return -1;
    }

    public final String n(int i10) {
        String componentValue = super.getComponentValue(i10);
        String[] strArrSplit = componentValue.split(ab.b);
        return strArrSplit.length == 1 ? componentValue : strArrSplit[0];
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String o(int i10, String str, boolean z4) {
        String strA;
        int iD;
        if (!TextUtils.isEmpty(str) && checkValueValid(i10, str)) {
            return str;
        }
        String componentValue = super.getComponentValue(i10);
        int iE = b1.e(componentValue);
        SparseBooleanArray sparseBooleanArray = this.b;
        if (sparseBooleanArray == null || sparseBooleanArray.get(iE)) {
            return p(i10, componentValue, z4);
        }
        SparseBooleanArray sparseBooleanArray2 = this.f11282a;
        String strA2 = null;
        if (sparseBooleanArray2 == null) {
            strA = null;
        } else {
            int iD2 = b1.d(iE);
            int iMax = 0;
            for (int i11 = 0; i11 < sparseBooleanArray2.size(); i11++) {
                int iKeyAt = sparseBooleanArray2.keyAt(i11);
                if (sparseBooleanArray2.get(iKeyAt) && iD2 == (iD = b1.d(iKeyAt))) {
                    int i12 = iKeyAt ^ iD;
                    iMax = iMax == 0 ? i12 : Math.max(iMax, i12);
                }
            }
            if (iMax != 0) {
                strA = A(iD2, iMax);
            }
        }
        if (strA != null) {
            return p(i10, strA, z4);
        }
        SparseBooleanArray sparseBooleanArray3 = this.f11282a;
        if (sparseBooleanArray3 != null) {
            int iD3 = b1.d(iE);
            int i13 = iE ^ iD3;
            int iMax2 = 0;
            for (int i14 = 0; i14 < sparseBooleanArray3.size(); i14++) {
                int iKeyAt2 = sparseBooleanArray3.keyAt(i14);
                if (sparseBooleanArray3.get(iKeyAt2)) {
                    int iD4 = b1.d(iKeyAt2);
                    if (i13 == (iKeyAt2 ^ iD4) && iD4 <= iD3) {
                        iMax2 = iMax2 == 0 ? iD4 : Math.max(iMax2, iD4);
                    }
                }
            }
            if (iMax2 != 0) {
                strA2 = A(iMax2, i13);
            }
        }
        return strA2 != null ? p(i10, strA2, z4) : getDefaultValue(i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String p(int i10, String str, boolean z4) {
        b1.a aVar;
        int iE = b1.e(str);
        if (!z4 && (aVar = this.d) != null) {
            int iD = b1.d(iE);
            int i11 = iE ^ iD;
            List<Integer> list = aVar.f11257a;
            if (list == null) {
                if (iD < aVar.f11258c || iD > aVar.b || i11 < aVar.e || i11 > aVar.d) {
                    return getDefaultValue(i10);
                }
            } else {
                if (list.isEmpty()) {
                    throw new RuntimeException("specifiedRange  empty!!");
                }
                if (!aVar.f11257a.contains(Integer.valueOf(iD | i11))) {
                }
            }
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04d8  */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28, types: [int] */
    /* JADX WARN: Type inference failed for: r5v37 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(b1.a aVar, ArrayList arrayList, int i10, C0996g c0996g, int i11) {
        boolean z4;
        boolean z7;
        C1297f0 c1297f0;
        boolean z10;
        int i12;
        boolean z11;
        boolean z12;
        int i13;
        int i14;
        boolean z13;
        boolean z14;
        int i15;
        CameraCharacteristics cameraCharacteristics;
        C1497p c1497p;
        Integer[] numArr;
        String str;
        String str2;
        String str3 = "8,120";
        this.f11286h = 0;
        if (com.android.camera.data.data.v.r(i11)) {
            boolean z15 = C3593b.f29847h;
            ArrayList arrayListB = B(C3593b.C0436b.f29857a.e.y());
            aVar.f11257a = arrayListB;
            this.f11286h = arrayListB.contains(1566) ? 1566 : 1310;
        }
        if (com.android.camera.data.data.j.d0(i11, c0996g)) {
            if (c0996g.f7418x3 == null) {
                c0996g.f7418x3 = c0996g.G0(C2215h.f21094q2);
            }
            ArrayList arrayList2 = c0996g.f7418x3;
            this.d = new b1.a();
            if (arrayList2.isEmpty()) {
                b1.a aVar2 = this.d;
                aVar2.b = 2048;
                aVar2.e = 30;
                aVar2.d = 30;
            } else {
                this.d.f11257a = arrayList2;
            }
            this.f11286h = 1566;
        } else {
            this.d = null;
        }
        if (com.android.camera.data.data.v.P(i11)) {
            if (c0996g.f7425y3 == null) {
                c0996g.f7425y3 = c0996g.G0(C2215h.f21100r2);
            }
            ArrayList arrayList3 = c0996g.f7425y3;
            if (arrayList3.isEmpty()) {
                if (C0998h.I3(this.f11283c)) {
                    aVar.b = 1792;
                    aVar.f11258c = BOFRecord.VERSION;
                } else {
                    aVar.f11258c = BOFRecord.VERSION;
                    aVar.b = BOFRecord.VERSION;
                }
                aVar.e = 30;
                aVar.d = 30;
            } else {
                aVar.f11257a = arrayList3;
            }
            aVar.f11259f = true;
            this.f11286h = 1566;
            z4 = true;
        } else {
            z4 = false;
        }
        boolean z16 = z4;
        if (!com.android.camera.data.data.v.I(i11) || i11 == 227 || i11 == 214 || com.android.camera.data.data.v.A()) {
            z7 = false;
        } else {
            aVar.f11258c = 1280;
            aVar.b = 1280;
            aVar.e = 30;
            aVar.d = 30;
            this.f11286h = 1310;
            if (com.android.camera.data.data.h.U() != 200) {
                if (c0996g.f7059A3 == null) {
                    c0996g.f7059A3 = c0996g.G0(C2215h.f21106s2);
                }
                ArrayList arrayList4 = c0996g.f7059A3;
                if (arrayList4.isEmpty()) {
                    aVar.b = BOFRecord.VERSION;
                    this.f11286h = 1566;
                } else {
                    aVar.f11257a = arrayList4;
                }
            }
            aVar.f11259f = true;
            z7 = true;
        }
        if (c0996g == null || !(com.android.camera.data.data.h.p0(i11, null) || com.android.camera.data.data.h.e1())) {
            c1297f0 = this;
            z10 = z7;
            i12 = i11;
            z11 = false;
            z12 = false;
        } else {
            aVar.f11258c = 1280;
            aVar.b = 1280;
            aVar.e = 30;
            aVar.d = 30;
            this.f11286h = 1310;
            String[] strArr = c0996g.f7088E0;
            z10 = z7;
            CameraCharacteristics cameraCharacteristics2 = c0996g.d;
            if (strArr == null) {
                d6.J<CameraCharacteristics.Key<Integer[]>> j10 = C2215h.f21039h;
                if (c0996g.B0(j10.b())) {
                    Integer[] numArr2 = (Integer[]) d6.K.g(cameraCharacteristics2, j10, d6.K.f20871a);
                    if (numArr2 == null || numArr2.length <= 0) {
                        cameraCharacteristics = cameraCharacteristics2;
                        z11 = false;
                        c0996g.f7088E0 = new String[0];
                    } else {
                        ArrayList arrayList5 = new ArrayList();
                        cameraCharacteristics = cameraCharacteristics2;
                        int i16 = 0;
                        while (i16 < numArr2.length) {
                            String strValueOf = String.valueOf(numArr2[i16]);
                            byte b = -1;
                            switch (strValueOf.hashCode()) {
                                case -561920624:
                                    if (strValueOf.equals("3001,24")) {
                                        b = 0;
                                    }
                                    break;
                                case 53:
                                    if (strValueOf.equals("5")) {
                                        b = 1;
                                    }
                                    break;
                                case 54:
                                    if (strValueOf.equals("6")) {
                                        b = 2;
                                    }
                                    break;
                                case 56:
                                    if (strValueOf.equals("8")) {
                                        b = 3;
                                    }
                                    break;
                                case 1567006:
                                    if (strValueOf.equals("3001")) {
                                        b = 4;
                                    }
                                    break;
                                case 1652600:
                                    if (strValueOf.equals("6,24")) {
                                        b = 5;
                                    }
                                    break;
                                case 1652720:
                                    if (strValueOf.equals("6,60")) {
                                        b = 6;
                                    }
                                    break;
                                case 1712182:
                                    if (strValueOf.equals("8,24")) {
                                        b = 7;
                                    }
                                    break;
                                case 1712302:
                                    if (strValueOf.equals("8,60")) {
                                        b = 8;
                                    }
                                    break;
                                case 53076667:
                                    if (strValueOf.equals(str3)) {
                                        b = 9;
                                    }
                                    break;
                            }
                            switch (b) {
                                case 0:
                                    numArr = numArr2;
                                    str = str3;
                                    str2 = "3001,24";
                                    break;
                                case 1:
                                    numArr = numArr2;
                                    str = str3;
                                    str2 = "5";
                                    break;
                                case 2:
                                    numArr = numArr2;
                                    str = str3;
                                    str2 = "6";
                                    break;
                                case 3:
                                    numArr = numArr2;
                                    str = str3;
                                    str2 = "8";
                                    break;
                                case 4:
                                    numArr = numArr2;
                                    str = str3;
                                    str2 = "3001";
                                    break;
                                case 5:
                                    numArr = numArr2;
                                    str = str3;
                                    str2 = "6,24";
                                    break;
                                case 6:
                                    numArr = numArr2;
                                    str = str3;
                                    str2 = "6,60";
                                    break;
                                case 7:
                                    numArr = numArr2;
                                    str = str3;
                                    str2 = "8,24";
                                    break;
                                case 8:
                                    numArr = numArr2;
                                    str = str3;
                                    str2 = "8,60";
                                    break;
                                case 9:
                                    numArr = numArr2;
                                    str = str3;
                                    str2 = str;
                                    break;
                                default:
                                    numArr = numArr2;
                                    str = str3;
                                    Log.e("CameraCapabilities", "getComponentConfigVideoQuality unknown quality: ".concat(strValueOf), new Object[0]);
                                    str2 = null;
                                    break;
                            }
                            arrayList5.add(str2);
                            i16 += 2;
                            numArr2 = numArr;
                            str3 = str;
                        }
                        z11 = false;
                        c0996g.f7088E0 = arrayList5.isEmpty() ? new String[0] : (String[]) arrayList5.toArray(new String[arrayList5.size()]);
                    }
                } else {
                    cameraCharacteristics = cameraCharacteristics2;
                    z11 = false;
                    c0996g.f7088E0 = new String[0];
                }
            } else {
                cameraCharacteristics = cameraCharacteristics2;
                z11 = false;
            }
            String[] strArr2 = c0996g.f7088E0;
            if (strArr2 == null || strArr2.length == 0) {
                c1297f0 = this;
                if (C3593b.C0436b.f29857a.e.I4()) {
                    if (c0996g.f7096F0 == null) {
                        d6.J<CameraCharacteristics.Key<Integer[]>> j11 = C2215h.d;
                        if (c0996g.B0(j11.b())) {
                            Integer[] numArr3 = (Integer[]) d6.K.g(cameraCharacteristics, j11, 47806);
                            c0996g.f7096F0 = Boolean.valueOf((numArr3 == null || numArr3.length == 0 || Arrays.asList(numArr3).contains(6)) ? true : z11);
                        } else {
                            c0996g.f7096F0 = Boolean.TRUE;
                        }
                    }
                    if (c0996g.f7096F0.booleanValue()) {
                        i12 = i11;
                        c1497p = null;
                    } else {
                        i12 = i11;
                        c1497p = null;
                        if (com.android.camera.data.data.h.p0(i12, null)) {
                        }
                    }
                    if (!com.android.camera.data.data.h.p0(i12, c1497p) || !com.android.camera.data.data.h.e1()) {
                        aVar.b = BOFRecord.VERSION;
                        c1297f0.f11286h = 1566;
                    }
                }
                aVar.f11259f = true;
                z12 = true;
            } else {
                int length = strArr2.length;
                for (?? r52 = z11; r52 < length; r52++) {
                    int i17 = Integer.parseInt(strArr2[r52]);
                    if (5 < i17) {
                        aVar.b = i17 << 8;
                    }
                }
                if (aVar.b >= 1536) {
                    c1297f0 = this;
                    c1297f0.f11286h = 1566;
                } else {
                    c1297f0 = this;
                }
                aVar.f11257a = B(strArr2);
            }
            i12 = i11;
            aVar.f11259f = true;
            z12 = true;
        }
        if (com.android.camera.data.data.o.X(i11)) {
            if (!C0998h.f2(c0996g)) {
                aVar.f11258c = 2048;
                aVar.b = 2048;
                aVar.e = 30;
                aVar.d = 30;
            }
            aVar.f11259f = true;
            c1297f0.f11286h = 2078;
            z11 = true;
        }
        if (!z10 && !z12 && !z16 && !z11 && i12 != 227 && !com.android.camera.data.data.v.T()) {
            String componentValue = ((U) Z.a.a().v(U.class)).getComponentValue(i12);
            if (TextUtils.equals("2.39x1", componentValue) || TextUtils.equals("2.39x1_new", componentValue)) {
                aVar.e = 24;
                aVar.d = 60;
                aVar.f11259f = true;
                c1297f0.f11286h = 1566;
            }
        }
        if (com.android.camera.data.data.h.A0(i11)) {
            aVar.e = 24;
            aVar.d = 60;
            aVar.f11258c = 1280;
            i13 = 2048;
            aVar.b = 2048;
            boolean zR = r(C2825a.g());
            if (!C3593b.C0436b.f29857a.N()) {
                aVar.b = zR ? BOFRecord.VERSION : 1280;
                aVar.d = 30;
            }
            aVar.f11259f = true;
            c1297f0.f11286h = zR ? 1566 : 1310;
        } else {
            i13 = 2048;
        }
        if ((com.android.camera.module.L.l() || com.android.camera.module.L.g()) && com.android.camera.data.data.h.C0()) {
            aVar.d = Math.min(60, aVar.d);
            if (C3593b.C0436b.f29857a.e.q1()) {
                i14 = BOFRecord.VERSION;
            } else {
                i14 = BOFRecord.VERSION;
                aVar.b = BOFRecord.VERSION;
            }
            z13 = true;
            aVar.f11259f = true;
        } else {
            i14 = BOFRecord.VERSION;
            z13 = true;
        }
        if (com.android.camera.data.data.v.F(c1297f0.mCurrentMode)) {
            c1297f0.f11286h = 1566;
            aVar.d = 30;
            aVar.f11259f = z13;
        }
        if (z10 || z12 || !"104".equals(com.android.camera.data.data.j.h(i11))) {
            z14 = true;
        } else {
            if (!C3290b.Y()) {
                if (!com.android.camera.data.data.v.P(i11)) {
                    i14 = i13;
                }
                aVar.b = i14;
            }
            aVar.e = 30;
            aVar.d = 30;
            z14 = true;
            aVar.f11259f = true;
            c1297f0.f11286h = 1566;
        }
        if (i12 == 180) {
            aVar.f11259f = z14;
        }
        if (com.android.camera.data.data.h.J(i11) < 1.0f) {
            aVar.f11259f = z14;
        }
        if (c1297f0.f11286h == 0) {
            if (i12 == 161) {
                C3593b.C0436b.f29857a.v();
                c1297f0.f11286h = 1566;
            } else if (i12 == 162) {
                i15 = i10;
                if (com.android.camera.data.data.v.T()) {
                    if (com.android.camera.data.data.m.i(c0996g) && arrayList.contains(1560)) {
                        c1297f0.f11286h = 1560;
                    } else if (i15 == z14) {
                        c1297f0.f11286h = 1566;
                    } else if (i15 == 0) {
                        c1297f0.f11286h = b1.e(C3593b.C0436b.f29857a.e.f());
                    }
                } else if (i15 != z14) {
                }
            } else if (i12 == 180) {
                c1297f0.f11286h = 1566;
            } else if (i12 != 214) {
                if (i12 != 227) {
                    i15 = i10;
                    if (i15 != z14) {
                        c1297f0.f11286h = 1566;
                    } else if (i15 == 0) {
                        c1297f0.f11286h = b1.e(String.valueOf(6));
                    }
                } else {
                    c1297f0.f11286h = 1560;
                }
            } else if (com.android.camera.data.data.m.i(c0996g) && arrayList.contains(1560)) {
                c1297f0.f11286h = 1560;
            } else if (i10 == z14) {
                c1297f0.f11286h = 1566;
            } else if (i10 == 0) {
                c1297f0.f11286h = b1.e(C3593b.C0436b.f29857a.e.f());
            }
            if (aVar.a(c1297f0.f11286h)) {
                return;
            }
            c1297f0.f11286h = aVar.b | aVar.d;
        }
    }

    public final boolean t(int i10, int i11) {
        return checkValueValid(this.mCurrentMode, A(i10, i11));
    }

    public final boolean v(int i10, String str) {
        if (str == null) {
            throw new RuntimeException("unknown quality");
        }
        ArrayList arrayList = new ArrayList();
        h(i10, arrayList, null);
        if (arrayList.isEmpty()) {
            return false;
        }
        int iE = b1.e(str);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((Integer) it.next()).intValue() == iE) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x018d  */
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(int i10, int i11, int i12, C0996g c0996g) {
        List listC0;
        List list;
        boolean z4;
        int i13;
        String string;
        String str;
        String str2;
        String str3;
        ArrayList arrayList;
        ArrayList arrayList2;
        Trace.beginSection("ComponentConfigVideoQuality::reInit");
        this.mCurrentMode = i10;
        this.f11283c = F3.f.T().P();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        b1.a aVar = new b1.a();
        aVar.f11259f = false;
        aVar.b = 768256;
        aVar.f11258c = 1280;
        aVar.d = 120;
        aVar.e = 24;
        if (i12 != 0) {
            aVar.b = 2048;
            aVar.d = 30;
        }
        int iX = F3.f.T().x();
        ArrayList arrayList5 = new ArrayList();
        if (i10 == 161) {
            listC0 = c0996g.c0(c0996g.b, SurfaceTexture.class);
            arrayList4.add(1310);
            C3593b.C0436b.f29857a.v();
            arrayList4.add(1566);
            list = arrayList4;
            z4 = false;
        } else {
            if (i10 != 162) {
                if (i10 != 164) {
                    if (i10 == 169) {
                        aVar.b = 2048;
                        aVar.d = 30;
                        aVar.e = 30;
                        if (i11 == 0) {
                            h(iX, arrayList5, aVar);
                        } else if (i11 == 1 && C0998h.R1(c0996g)) {
                            arrayList4 = C0998h.Q3(c0996g);
                        }
                    } else if (i10 != 180) {
                        if (i10 == 204) {
                            arrayList4.add(1566);
                        } else if (i10 == 214) {
                            if (c0996g == null) {
                                arrayList2 = null;
                            } else {
                                if (c0996g.f7075C3 == null) {
                                    c0996g.f7075C3 = c0996g.G0(C2215h.v2);
                                }
                                arrayList2 = c0996g.f7075C3;
                            }
                            if (arrayList2 == null || arrayList2.isEmpty()) {
                                aVar.b = BOFRecord.VERSION;
                                aVar.d = 30;
                            } else {
                                arrayList4.addAll(arrayList2);
                            }
                        } else if (i10 == 217) {
                            arrayList4.add(1566);
                        } else {
                            if (i10 != 220) {
                                if (i10 != 227) {
                                    switch (i10) {
                                        case MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD /* 207 */:
                                            break;
                                        case 208:
                                            arrayList4.add(2078);
                                            break;
                                        case 209:
                                        case 210:
                                        case 211:
                                            break;
                                        default:
                                            if (z()) {
                                                this.mItems.clear();
                                            }
                                            Trace.endSection();
                                            break;
                                    }
                                    return;
                                }
                                arrayList4.add(1560);
                            }
                            listC0 = c0996g.c0(c0996g.b, SurfaceTexture.class);
                            arrayList4.add(1310);
                            C3593b.C0436b.f29857a.v();
                            arrayList4.add(1566);
                            list = arrayList4;
                            z4 = false;
                        }
                    }
                }
                listC0 = c0996g == null ? null : c0996g.c0(32772, MediaRecorder.class);
                if (com.android.camera.data.data.o.X(i10) && C0998h.f2(c0996g)) {
                    if (c0996g == null) {
                        arrayList4 = null;
                    } else {
                        if (c0996g.f7067B3 == null) {
                            c0996g.f7067B3 = c0996g.G0(C2215h.f21111t2);
                        }
                        arrayList4 = c0996g.f7067B3;
                    }
                }
                if (com.android.camera.data.data.o.X(i10) && !C0998h.i3(c0996g)) {
                    Log.e("ComponentConfigVideoQuality", "current lens not support video log, but pro video log enabled. close pro video log now!", new Object[0]);
                    com.android.camera.data.data.o.z0(i10, false);
                }
                com.android.camera.data.data.v.z(this.mCurrentMode);
                C3593b c3593b = C3593b.C0436b.f29857a;
                c3593b.e.getClass();
                boolean zW = com.android.camera.data.data.v.w();
                List list2 = arrayList4;
                Log.d("ComponentConfigVideoQuality", A.O.b("reInit: isCinemasterOnlineOn = ", zW), new Object[0]);
                if (!zW) {
                    if (i11 == 0) {
                        h(iX, arrayList5, aVar);
                    }
                    list = list2;
                    z4 = false;
                } else if (C3594c.f29859c) {
                    aVar.f11258c = BOFRecord.VERSION;
                    aVar.b = BOFRecord.VERSION;
                    aVar.d = 30;
                    if (i11 == 0) {
                    }
                    list = list2;
                    z4 = false;
                } else {
                    c3593b.e.getClass();
                    c3593b.e.getClass();
                    aVar.d = 60;
                    if (i11 == 0) {
                    }
                    list = list2;
                    z4 = false;
                }
            } else if (i11 == 0) {
                if (com.android.camera.data.data.v.T()) {
                    if (c0996g == null) {
                        arrayList = null;
                    } else {
                        if (c0996g.f7075C3 == null) {
                            c0996g.f7075C3 = c0996g.G0(C2215h.v2);
                        }
                        arrayList = c0996g.f7075C3;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        aVar.b = BOFRecord.VERSION;
                        aVar.d = 30;
                    } else {
                        arrayList4.addAll(arrayList);
                    }
                } else {
                    if (C3290b.Z() && !C3290b.Y()) {
                        aVar.d = 30;
                        aVar.b = 2048;
                    }
                    h(iX, arrayList5, aVar);
                    if (C3593b.C0436b.f29857a.M1() && F3.f.T().d() != -1) {
                        if (this.f11285g == null && c0996g != null) {
                            if (c0996g.t1 == null) {
                                d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20951P;
                                Byte b = c0996g.B0(j10.b()) ? (Byte) d6.K.g(c0996g.d, j10, d6.K.f20871a) : null;
                                Log.d("CameraCapabilities", "isVideMultiSatSupported: " + b, new Object[0]);
                                c0996g.t1 = Boolean.valueOf(b != null && b.byteValue() == 1);
                            }
                            if (c0996g.t1.booleanValue()) {
                                this.f11285g = new HashMap<>();
                                int[] iArrL = F3.f.T().f2680a.L();
                                if (iArrL != null) {
                                    for (int i14 : iArrL) {
                                        if (i14 != -1) {
                                            C0996g c0996gO = F3.f.T().O(i14);
                                            if (c0996gO.f7433z3 == null) {
                                                c0996gO.f7433z3 = c0996gO.G0(C2215h.f20956Q);
                                            }
                                            ArrayList arrayList6 = c0996gO.f7433z3;
                                            if (!arrayList6.isEmpty()) {
                                                this.f11285g.put(Integer.valueOf(i14), arrayList6);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        list = arrayList4;
                        listC0 = null;
                        z4 = true;
                    }
                }
            } else if (i11 == 1 && C0998h.R1(c0996g)) {
                arrayList4 = C0998h.Q3(c0996g);
            }
            list = arrayList4;
            listC0 = null;
            z4 = false;
        }
        int i15 = 1310;
        i(arrayList3, listC0 == null ? c0996g == null ? null : c0996g.c0(32772, MediaRecorder.class) : listC0, aVar, list, i11, c0996g);
        ArrayList arrayList7 = z4 ? arrayList5 : arrayList3;
        b1.a aVar2 = new b1.a();
        Iterator it = arrayList7.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            int iD = b1.d(iIntValue);
            int i16 = iIntValue ^ iD;
            aVar2.b = Math.max(aVar2.b, iD);
            aVar2.f11258c = Math.min(aVar2.f11258c, iD);
            aVar2.d = Math.max(aVar2.d, i16);
            aVar2.e = Math.min(aVar2.e, i16);
        }
        q(aVar2, arrayList3, i11, c0996g, i10);
        if (z4) {
            q(aVar, arrayList3, i11, c0996g, i10);
        } else {
            if (aVar2.f11257a == null && !arrayList3.isEmpty()) {
                aVar2.f11257a = arrayList3;
            }
            aVar = aVar2;
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            int iIntValue2 = ((Integer) it2.next()).intValue();
            boolean zA = aVar2.a(iIntValue2);
            sparseBooleanArray.put(iIntValue2, zA);
            sparseBooleanArray2.put(iIntValue2, zA);
        }
        this.b = sparseBooleanArray2;
        if (arrayList5.isEmpty()) {
            sparseBooleanArray = sparseBooleanArray2;
        } else {
            Iterator it3 = arrayList5.iterator();
            while (it3.hasNext()) {
                int iIntValue3 = ((Integer) it3.next()).intValue();
                sparseBooleanArray.put(iIntValue3, aVar.a(iIntValue3));
            }
        }
        ArrayList arrayList8 = new ArrayList();
        int i17 = 0;
        while (i17 < sparseBooleanArray.size()) {
            int iKeyAt = sparseBooleanArray.keyAt(i17);
            boolean z7 = sparseBooleanArray.get(iKeyAt) || aVar2.f11259f;
            if (iKeyAt != i15) {
                if (iKeyAt == 1560) {
                    i13 = O9.c.ic_config_1080p_24;
                    string = Global.getApplication().getString(O9.f.pref_video_quality_entry_1080p_24fps);
                    str2 = "6,24";
                } else if (iKeyAt == 1566) {
                    i13 = O9.c.ic_config_1080p_30;
                    string = Global.getApplication().getString(O9.f.pref_video_quality_entry_1080p, new Object[]{30});
                    str2 = "6";
                } else if (iKeyAt == 1596) {
                    i13 = O9.c.ic_config_1080p_60;
                    string = Global.getApplication().getString(O9.f.pref_video_quality_entry_1080p_60fps, new Object[]{60});
                    str2 = "6,60";
                } else if (iKeyAt == 2072) {
                    i13 = O9.c.ic_config_4k_24;
                    string = Global.getApplication().getString(O9.f.pref_video_quality_entry_4kuhd_24fps);
                    str2 = "8,24";
                } else if (iKeyAt == 2078) {
                    i13 = O9.c.ic_config_4k_30;
                    string = Global.getApplication().getString(O9.f.pref_video_quality_entry_4kuhd, new Object[]{30});
                    str2 = "8";
                } else if (iKeyAt == 2108) {
                    i13 = O9.c.ic_config_4k_60;
                    string = Global.getApplication().getString(O9.f.pref_video_quality_entry_4kuhd_60fps, new Object[]{60});
                    str2 = "8,60";
                } else if (iKeyAt != 2168) {
                    if (iKeyAt == 768280) {
                        i13 = O9.c.ic_config_8k_24;
                        string = Global.getApplication().getString(O9.f.pref_video_quality_entry_8k_24fps_uhd);
                        str3 = "3001,24";
                    } else if (iKeyAt != 768286) {
                        string = null;
                        str = null;
                        i13 = -1;
                    } else {
                        i13 = O9.c.ic_config_8k_30;
                        string = Global.getApplication().getString(O9.f.pref_video_quality_entry_8kuhd);
                        str3 = "3001";
                    }
                    str = str3;
                } else {
                    i13 = O9.c.ic_config_4k_60;
                    string = Global.getApplication().getString(O9.f.pref_video_quality_entry_4kuhd, new Object[]{120});
                    str2 = "8,120";
                }
                str = str2;
            } else {
                i13 = O9.c.ic_config_720p_30;
                string = Global.getApplication().getString(O9.f.pref_video_quality_entry_720p, new Object[]{30});
                str = "5";
            }
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.d = -1;
            dVar.e = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12799k = -1;
            dVar.f12814z = 0;
            dVar.f12804p = str;
            dVar.f12793c = i13;
            dVar.f12794f = i13;
            dVar.f12795g = -1;
            dVar.f12802n = string;
            dVar.f12807s = !z7;
            arrayList8.add(dVar);
            i17++;
            i15 = 1310;
        }
        this.f11282a = sparseBooleanArray2;
        this.mItems = arrayList8;
        if (this.mItems != null && !this.mItems.isEmpty()) {
            int iD2 = b1.d(b1.e(getPreferComponentValue(i10)));
            SparseBooleanArray sparseBooleanArray3 = new SparseBooleanArray();
            for (int i18 = 0; i18 < sparseBooleanArray.size(); i18++) {
                int iKeyAt2 = sparseBooleanArray.keyAt(i18);
                sparseBooleanArray3.put(iKeyAt2, sparseBooleanArray.get(iKeyAt2));
            }
            this.e.g(sparseBooleanArray, aVar2, sparseBooleanArray3);
            this.f11284f.h(sparseBooleanArray, aVar2, iD2, sparseBooleanArray3);
        }
        Log.d("ComponentConfigVideoQuality", "reInit, mode: 0x" + Integer.toHexString(i10) + ", id: " + C0998h.i(c0996g) + ", default: " + this.f11286h + ", items: " + this.mItems, new Object[0]);
        Trace.endSection();
    }

    public final void x(int i10, String str) {
        String strL = l(i10);
        if (!TextUtils.isEmpty(str)) {
            strL = B2.g(strL, ab.b, str);
        }
        super.setComponentValue(i10, strL);
    }

    public final void y(int i10, String str) {
        String strK = k(i10);
        if (!TextUtils.isEmpty(strK)) {
            str = B2.g(str, ab.b, strK);
        }
        super.setComponentValue(i10, str);
    }

    public final boolean z() {
        return this.mItems != null && this.mItems.size() > 1;
    }
}
