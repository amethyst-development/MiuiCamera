package f0;

import A.C0644w3;
import P5.C0996g;
import android.util.SparseBooleanArray;
import b0.AbstractC1286a;
import com.android.camera.data.data.compat.ComponentThemeCompat;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.cloudfilter.constant.CameraType;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import f0.w0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public class L extends AbstractC1286a implements w0 {
    public C0996g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f21768c;
    public SparseBooleanArray d;

    public L(s0 s0Var) {
        super(s0Var);
        this.mItems = new ArrayList();
        this.f21768c = new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int h(int i10) {
        boolean z4 = Z.a.f().K() || com.android.camera.data.data.h.o0();
        if (i10 != 167) {
            if (i10 != 169) {
                if (i10 != 171) {
                    if (i10 != 175) {
                        if (i10 != 180) {
                            if (i10 == 183 || i10 == 190) {
                                if (!Z.a.f().K()) {
                                    return 19;
                                }
                                boolean z7 = C3593b.f29847h;
                                return C3593b.C0436b.f29857a.e.U0() == 5 ? 20 : 19;
                            }
                            if (i10 != 205) {
                                if (i10 != 228) {
                                    switch (i10) {
                                        case 161:
                                            return 3;
                                        case 162:
                                        case 164:
                                            break;
                                        case 163:
                                            break;
                                        default:
                                            return 10;
                                    }
                                }
                                if (!z4) {
                                    return 10;
                                }
                            }
                        }
                    }
                } else if (!z4) {
                    boolean z10 = C3593b.f29847h;
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    int[] iArrT0 = c3593b.e.T0();
                    if (Arrays.stream(iArrT0).anyMatch(new W0.i(3)) || c3593b.e.U0() == 5) {
                        return 15;
                    }
                    if (Arrays.stream(iArrT0).anyMatch(new W0.j(2))) {
                        return 10;
                    }
                }
            }
            return 7;
        }
        if (!Z.a.f().K()) {
            return 10;
        }
        return 2;
    }

    public static final ArrayList i(int i10) {
        return (ArrayList) T3.a.impl().map(new N0.e(i10, 2)).orElse(null);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    @JacocoForceIgnore
    public final void c(w0.a aVar) {
        this.b = aVar.f12822c;
    }

    @Override // com.android.camera.data.data.c
    public final String getComponentValue(int i10) {
        return j(i10) ? String.valueOf(P0.d.f6479w) : super.getComponentValue(i10);
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return (i10 == 162 || i10 == 164 || i10 == 169 || i10 == 180) ? String.valueOf(0) : String.valueOf(P0.d.f6479w);
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_coloreffect_title;
    }

    @Override // com.android.camera.data.data.c
    public String getKey(int i10) {
        return C0644w3.i("pref_camera_shader_coloreffect_key_", i10);
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningFilter";
    }

    @Override // b0.Y0
    public final void initItems(int i10) {
        int iH = h(i10);
        this.f11252a = iH;
        k(i(iH), this.f11252a, i10);
    }

    public final boolean j(int i10) {
        if (this.d == null) {
            this.d = new SparseBooleanArray();
        }
        return this.d.get(i10);
    }

    public final void k(ArrayList arrayList, int i10, int i11) {
        Log.d("ComponentRunningFilter", C0644w3.i("mapToItems FilterCateGory: ", i10), new Object[0]);
        this.f11252a = i10;
        this.mItems = ComponentThemeCompat.getImpl().getComponentThemeFilter().mapToItems(arrayList, i11, this.b);
    }

    @JacocoForceIgnore
    public final void l(int i10, boolean z4) {
        Log.d("ComponentRunningFilter", "setClosed: mode = " + i10 + ", close = " + z4, new Object[0]);
        if (this.d == null) {
            this.d = new SparseBooleanArray();
        }
        this.d.put(i10, z4);
    }

    @Override // b0.Y0
    public final void mapToCloudItems(int i10, Map<Integer, List<FilterData<CloudFilterItem>>> map) {
        final int i11 = Integer.parseInt("7");
        final int iZ = Z.a.f().z();
        if (com.android.camera.data.data.h.o0()) {
            iZ = CameraType.CAMERA_FRONT_ID.getValue();
        }
        List<FilterData<CloudFilterItem>> list = map.get(Integer.valueOf(i10));
        if (list == null) {
            int iH = h(i10);
            this.f11252a = iH;
            k(i(iH), iH, i10);
        } else {
            List<FilterData<CloudFilterItem>> list2 = (List) list.stream().filter(new Predicate() { // from class: f0.K
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    FilterData filterData = (FilterData) obj;
                    return filterData.getData().getCategoryType() == i11 && filterData.getData().getCameraId() == iZ;
                }
            }).collect(Collectors.toList());
            this.mItems = new ArrayList(list2.size());
            int iH2 = h(i10);
            this.f11252a = iH2;
            this.mItems = ComponentThemeCompat.getImpl().getComponentThemeFilter().mapToCloudItems(list2, i(iH2), i10, this.b);
        }
    }
}
