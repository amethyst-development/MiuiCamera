package P0;

import A.C0561g;
import A.C0589l2;
import S0.i;
import W0.C1110b;
import W0.x;
import W0.y;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.cloudfilter.constant.CameraType;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import com.xiaomi.onetrack.util.ab;
import e0.q;
import java.util.List;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static CloudFilterItem a(final int i10) {
        q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        int iZ = Z.a.f().z();
        int value = com.android.camera.data.data.h.o0() ? CameraType.CAMERA_FRONT_ID.getValue() : iZ;
        List<FilterData<CloudFilterItem>> list = i.b().get(Integer.valueOf(iB));
        if (list == null) {
            StringBuilder sbB = C0589l2.b(iB, iZ, "filterData list is null mode : ", " cameraId : ", " finalCameraId : ");
            sbB.append(value);
            Log.i("FilterManager", sbB.toString(), new Object[0]);
            return null;
        }
        List list2 = (List) ((List) ((List) list.stream().collect(Collectors.toList())).stream().map(new C0561g(7)).collect(Collectors.toList())).stream().filter(new Predicate() { // from class: P0.e
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((CloudFilterItem) obj).getFilterId() == i10;
            }
        }).collect(Collectors.toList());
        if (!list2.isEmpty()) {
            return (CloudFilterItem) list2.stream().findFirst().get();
        }
        StringBuilder sbB2 = C0589l2.b(iB, iZ, "cloudFilterItem is null mode : ", " cameraId : ", " finalCameraId : ");
        sbB2.append(value);
        Log.i("FilterManager", sbB2.toString(), new Object[0]);
        return null;
    }

    public static String[] b(String str) {
        String[] strArr = new String[8];
        Matcher matcher = Pattern.compile("=(.([^;]+))").matcher(str);
        int i10 = 0;
        while (matcher.find()) {
            strArr[i10] = matcher.group(1);
            i10++;
        }
        return strArr;
    }

    @JacocoIgnore(ignore = false, key = "supportPictureCloudFilter", type = 0)
    public static C1110b c(int i10, int i11) {
        C1110b c1110b;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.C1();
        CloudFilterItem cloudFilterItemA = a(i10);
        if (cloudFilterItemA != null) {
            String[] strArrB = b(cloudFilterItemA.getExtra());
            c1110b = new C1110b(String.valueOf(cloudFilterItemA.getFilterId()), Integer.parseInt(strArrB[0]), i11, e(strArrB[7].split(ab.b)), 0);
        } else {
            c1110b = null;
        }
        if (c1110b != null) {
            return c1110b;
        }
        int i12 = d.f6467j;
        int i13 = i10 & 65535;
        if (i13 <= -1 || i13 >= y.values().length) {
            y yVar = y.e4;
            EffectController.q().getClass();
            return x.b(yVar, EffectController.C(), EffectController.q().g(), i11);
        }
        y yVar2 = y.values()[i13];
        EffectController.q().getClass();
        return x.b(yVar2, EffectController.C(), EffectController.q().g(), i11);
    }

    @JacocoIgnore(ignore = false, key = "supportPictureCloudFilter", type = 0)
    public static Fe.c d(int i10, int i11, int i12, boolean z4) {
        CloudFilterItem cloudFilterItemA;
        int i13;
        Fe.c cVar = new Fe.c();
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean zO6 = c3593b.e.O6();
        c3593b.C1();
        if (i10 != d.f6479w) {
            cloudFilterItemA = a(i10);
            if (cloudFilterItemA != null) {
                String[] strArrB = b(cloudFilterItemA.getExtra());
                cVar.f2926c = String.valueOf(cloudFilterItemA.getFilterId());
                cVar.f2927f = i12;
                cVar.e = Integer.parseInt(strArrB[0]);
                cVar.d = Boolean.parseBoolean(strArrB[1]);
                cVar.f2928g = Boolean.parseBoolean(strArrB[2]);
                cVar.f2930i = Boolean.parseBoolean(strArrB[3]) && zO6;
                cVar.f2934m = Boolean.parseBoolean(strArrB[4]);
                cVar.f2935n = Boolean.parseBoolean(strArrB[5]);
                cVar.f2936o = Boolean.parseBoolean(strArrB[6]);
                cVar.f2931j = e(strArrB[7].split(ab.b));
                cVar.f2932k = true;
            }
        } else {
            cloudFilterItemA = null;
        }
        if (cloudFilterItemA == null && (i13 = 65535 & i10) > -1 && i13 < y.values().length) {
            C1110b c1110bB = x.b(y.values()[i13], z4, i11, i12);
            cVar.f2926c = c1110bB.f9473j;
            cVar.f2927f = i12;
            cVar.e = c1110bB.f9472i;
            EffectController.q().getClass();
            cVar.d = EffectController.z(i10);
            EffectController.q().getClass();
            cVar.f2928g = EffectController.A(i10);
            EffectController.q().getClass();
            cVar.f2930i = EffectController.B(i10) && zO6;
            EffectController.q().getClass();
            if (i13 == 169) {
                c3593b.e.getClass();
            }
            cVar.f2934m = false;
            EffectController.q().getClass();
            if (i13 == 171) {
                c3593b.e.getClass();
            }
            cVar.f2935n = false;
            cVar.f2936o = false;
            cVar.f2931j = c1110bB.f9475l;
            cVar.f2932k = false;
        }
        return cVar;
    }

    public static float[] e(String[] strArr) {
        float[] fArr = new float[strArr.length];
        for (int i10 = 0; i10 < strArr.length; i10++) {
            fArr[i10] = Float.parseFloat(strArr[i10]);
        }
        return fArr;
    }

    public static boolean f(String str) {
        return (str == null || !str.matches("\\d+") || a(Integer.parseInt(str)) == null) ? false : true;
    }
}
