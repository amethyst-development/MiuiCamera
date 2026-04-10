package w4;

import A.C0542c0;
import A.C0636v0;
import Eg.V;
import Ib.f;
import Ib.g;
import P5.C0996g;
import P5.C0998h;
import b0.I;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.data.data.v;
import com.android.camera.fragment.beauty.C1497p;
import f0.M;
import f0.d0;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C2855c;
import kotlin.jvm.internal.l;
import v4.C3484b;
import w7.C3593b;

/* JADX INFO: renamed from: w4.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3584c implements f<e> {
    @Override // Ib.f
    public final String a() {
        return "key_beauty";
    }

    @Override // Ib.f
    public final void b(Object obj, g params) {
        String str;
        String str2;
        String str3;
        int i10;
        d0 d0Var;
        e eVar = (e) obj;
        l.f(params, "params");
        d0 d0Var2 = (d0) Z.a.i().v(d0.class);
        if (d0Var2 == null) {
            return;
        }
        S5.b bVar = d0Var2.f21803h;
        C0996g c0996g = d0Var2.f21801g;
        boolean z4 = d0Var2.f21825y;
        int i11 = eVar.f29828a;
        boolean z7 = z4 && !((I) C0542c0.g(I.class)).g(i11);
        C1497p c1497p = eVar.b;
        if (i11 != 162 && i11 != 163) {
            if (i11 == 171) {
                if (!d0Var2.f21788V || c1497p == null) {
                    d0Var = d0Var2;
                } else {
                    int i12 = c1497p.L;
                    d0Var = d0Var2;
                    params.a(String.valueOf(i12), "attr_portrait_star_template");
                    if (i12 > 0) {
                        int i13 = c1497p.f13713E;
                        Object objV = Z.a.i().v(M.class);
                        l.c(objV);
                        String componentValue = ((M) objV).getComponentValue(i11);
                        l.e(componentValue, "getComponentValue(...)");
                        int i14 = Integer.parseInt(componentValue);
                        params.a(V.l(i13), "attr_portrait_star_makeup");
                        params.a(V.l(i14), "attr_portrait_star_filter");
                    }
                }
                if (z7) {
                    String strO = j.o(i11);
                    if (C3484b.b(strO) != null) {
                        params.a(C3484b.b(strO), "attr_makeup_name");
                    }
                    params.a(V.l(h.j(i11, "sub_makeup", strO, bVar)), "attr_makeup_num");
                    params.a(V.l(h.j(i11, "sub_filter", strO, bVar)), "attr_makup_filter_num");
                }
                if (c1497p != null) {
                    d0 d0Var3 = d0Var;
                    if (!(d0Var3.f21794b0 && j.A()) && c1497p.d()) {
                        if (!d0Var3.f21816o) {
                            String str4 = (String) C3484b.f29088a.get("pref_beautify_skin_smooth_ratio_key");
                            l.c(str4);
                            params.a(V.l(c1497p.a("pref_beautify_skin_smooth_ratio_key")), str4);
                            return;
                        }
                        C2855c c2855cP = Ae.b.p(X.b.f9957o);
                        while (c2855cP.hasNext()) {
                            String str5 = (String) c2855cP.next();
                            l.c(str5);
                            String str6 = (String) C3484b.f29088a.get(str5);
                            if (str6 != null) {
                                params.a(V.l(c1497p.a(str5)), str6);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i11 != 182 && i11 != 186 && i11 != 205) {
                return;
            }
        }
        boolean z10 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.g0()) {
            str2 = "attr_portrait_star_filter";
            if (j.N()) {
                str = "attr_portrait_star_makeup";
                params.a("null_beauty", "attr_beauty_mode");
            } else {
                str = "attr_portrait_star_makeup";
                if (c3593b.O()) {
                    if (h.d1("male")) {
                        params.a("texture", "attr_beauty_mode");
                    }
                    if (h.d1("female")) {
                        params.a("classic", "attr_beauty_mode");
                    }
                } else {
                    params.a(j.e(), "attr_beauty_mode");
                }
            }
        } else {
            str = "attr_portrait_star_makeup";
            str2 = "attr_portrait_star_filter";
        }
        C0996g c0996g2 = d0Var2.f21801g;
        if (c0996g2 == null || c0996g2.m() != 4) {
            str3 = "getComponentValue(...)";
            i10 = 0;
        } else {
            String strP = j.p(i11);
            l.c(strP);
            LinkedHashMap linkedHashMap = C3484b.f29088a;
            str3 = "getComponentValue(...)";
            String str7 = (String) linkedHashMap.get(strP);
            if (str7 != null) {
                params.a(V.l(h.u(strP)), str7);
            }
            String strU = j.u();
            l.c(strU);
            String str8 = (String) linkedHashMap.get(strU);
            i10 = 0;
            if (str8 != null) {
                params.a(V.l(0), str8);
            }
        }
        if (z7) {
            String strO2 = j.o(i11);
            if (C3484b.b(strO2) != null) {
                params.a(C3484b.b(strO2), "attr_makeup_name");
            }
            params.a(V.l(h.j(i11, "sub_makeup", strO2, bVar)), "attr_makeup_num");
            params.a(V.l(h.j(i11, "sub_filter", strO2, bVar)), "attr_makup_filter_num");
        }
        if (d0Var2.f21790Y) {
            String strB = v.b(i11);
            l.c(strB);
            String str9 = (String) C3484b.f29088a.get(strB);
            if (str9 != null) {
                params.a(str9, "attr_lighting");
            }
        }
        if (d0Var2.f21788V && c1497p != null) {
            int i15 = c1497p.L;
            params.a(String.valueOf(i15), "attr_portrait_star_template");
            if (i15 > 0) {
                int i16 = c1497p.f13713E;
                Object objV2 = Z.a.i().v(M.class);
                l.c(objV2);
                String componentValue2 = ((M) objV2).getComponentValue(i11);
                l.e(componentValue2, str3);
                int i17 = Integer.parseInt(componentValue2);
                params.a(V.l(i16), str);
                params.a(V.l(i17), str2);
            }
        }
        if (c1497p != null) {
            if (!(d0Var2.f21794b0 && j.A()) && c1497p.d()) {
                if (C0998h.R3(c0996g)) {
                    if ((bVar != null ? bVar.f8391c : null) != null) {
                        while (i10 < bVar.f8391c.size()) {
                            String strA = C0636v0.a(bVar.f8391c.get(i10).f8392a);
                            String str10 = (String) C3484b.f29088a.get(strA);
                            if (str10 != null) {
                                params.a(V.l(c1497p.a(strA)), str10);
                            }
                            i10++;
                        }
                        return;
                    }
                    return;
                }
                C0996g c0996g3 = d0Var2.f21801g;
                String[] strArr = (c0996g3 == null || !(c0996g3.k() == 3 || c0996g3.k() == 2)) ? X.b.f9955m : X.b.f9956n;
                if (j.N()) {
                    return;
                }
                C2855c c2855cP2 = Ae.b.p(strArr);
                while (c2855cP2.hasNext()) {
                    String str11 = (String) c2855cP2.next();
                    if (z7 && str11 != null) {
                        int iHashCode = str11.hashCode();
                        if (iHashCode != -1592598477) {
                            if (iHashCode != 731247797) {
                                if (iHashCode == 1440042841 && str11.equals("pref_beautify_makeup_ratio_key")) {
                                }
                            } else if (!str11.equals("pref_beautify_whiten_ratio_key")) {
                            }
                        } else if (!str11.equals("pref_beautify_solid_ratio_key")) {
                        }
                    }
                    l.c(str11);
                    String str12 = (String) C3484b.f29088a.get(str11);
                    if (str12 != null) {
                        params.a(V.l(c1497p.a(str11)), str12);
                    }
                }
            }
        }
    }

    @Override // Ib.f
    public final Class<e> c() {
        return e.class;
    }
}
