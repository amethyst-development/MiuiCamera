package com.android.camera.features.mode.capture;

import A3.C0680f;
import A3.H2;
import A3.U;
import S3.g;
import V3.InterfaceC1078k;
import V3.InterfaceC1080l;
import V3.InterfaceC1086o;
import V3.InterfaceC1098u0;
import V3.e1;
import V3.j1;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Range;
import android.util.SparseArray;
import b0.C1336z0;
import b0.W0;
import com.android.camera.fragment.beauty.F;
import com.android.camera2.compat.theme.custom.mm.beauty.ComponentRunningBeautyLevelMM;
import com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import f0.P;
import f0.X;
import f0.d0;
import f0.k0;
import f0.q0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import y7.C3698a;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends BaseUserWorkspace<s> {
    public static int a(s sVar, int i10, String str, String str2) {
        boolean z4;
        int iIntValue;
        String str3;
        List<com.android.camera.data.data.c> componentDataList = sVar.getComponentDataList(i10);
        if (componentDataList.isEmpty() || X.g() == null) {
            return 1;
        }
        S5.b bVar = ((d0) Z.a.i().v(d0.class)).f21803h;
        z4 = i10 == 162;
        str2.getClass();
        switch (str2) {
            case "DEFAULT":
                if (z4) {
                    return a(sVar, i10, null, com.android.camera.data.data.c.VALUE_OFF);
                }
                if (com.android.camera.data.data.j.N() || !com.android.camera.data.data.j.F(i10, true)) {
                    Optional<InterfaceC1078k> optionalImpl = InterfaceC1078k.impl();
                    Optional optionalD = g.a.f8386a.d(InterfaceC1080l.class);
                    if (optionalImpl.isPresent() && com.android.camera.data.data.j.N()) {
                        optionalImpl.get().d0();
                    } else if (optionalD.isPresent() && !com.android.camera.data.data.j.F(i10, true)) {
                        ((InterfaceC1080l) optionalD.get()).d0();
                    } else {
                        com.android.camera.data.data.j.n0(false);
                        com.android.camera.data.data.j.C0(true);
                        com.android.camera.data.data.j.A0(i10, true);
                    }
                }
                break;
                break;
            case "ON":
                if (com.android.camera.data.data.j.N() || !com.android.camera.data.data.j.F(i10, !z4)) {
                    Optional<InterfaceC1078k> optionalImpl2 = InterfaceC1078k.impl();
                    Optional optionalD2 = g.a.f8386a.d(InterfaceC1080l.class);
                    if (optionalImpl2.isPresent() && com.android.camera.data.data.j.N()) {
                        optionalImpl2.get().d0();
                    } else if (optionalD2.isPresent() && !com.android.camera.data.data.j.F(i10, !z4)) {
                        ((InterfaceC1080l) optionalD2.get()).d0();
                    } else {
                        com.android.camera.data.data.j.n0(false);
                        com.android.camera.data.data.j.C0(true);
                        com.android.camera.data.data.j.A0(i10, true);
                    }
                    break;
                }
                break;
            case "OFF":
                if (com.android.camera.data.data.j.N() && !com.android.camera.data.data.j.F(i10, !z4)) {
                    return 0;
                }
                Optional<InterfaceC1078k> optionalImpl3 = InterfaceC1078k.impl();
                Optional optionalD3 = g.a.f8386a.d(InterfaceC1080l.class);
                if (optionalImpl3.isPresent() && !com.android.camera.data.data.j.N()) {
                    optionalImpl3.get().d0();
                    return 0;
                }
                if (optionalD3.isPresent() && com.android.camera.data.data.j.F(i10, !z4)) {
                    ((InterfaceC1080l) optionalD3.get()).d0();
                    return 0;
                }
                com.android.camera.data.data.j.n0(true);
                com.android.camera.data.data.j.A0(i10, false);
                if (z4) {
                    com.android.camera.data.data.j.D0(!com.android.camera.data.data.j.N());
                    V3.B.impl().ifPresent(new Uc.b(5));
                } else {
                    com.android.camera.data.data.j.C0(false);
                    F.b(false);
                    InterfaceC1086o.impl().ifPresent(new Y1.d(3));
                }
                return 0;
        }
        W0 w0A = Z.a.a();
        w0A.f();
        Iterator<com.android.camera.data.data.c> it = componentDataList.iterator();
        int i11 = 1;
        while (it.hasNext()) {
            String key = it.next().getKey(i10);
            List<String> listCreateBeautyData = ComponentRunningBeautyLevelMM.createBeautyData(key);
            Range range = new Range(Integer.valueOf(Integer.parseInt(listCreateBeautyData.get(0))), Integer.valueOf(Integer.parseInt((String) H2.g(1, listCreateBeautyData))));
            int iV = com.android.camera.data.data.h.v(key, bVar);
            int iQ = com.android.camera.data.data.h.q(key, bVar);
            if (TextUtils.isEmpty(str2)) {
                Pair<Integer, String> componentValueJudgeSelect = ComponentRunningBeautyLevelMM.getComponentValueJudgeSelect(iV, range, iQ, i10, str);
                iIntValue = ((Integer) componentValueJudgeSelect.first).intValue();
                str3 = (String) componentValueJudgeSelect.second;
            } else {
                Pair<Integer, String> componentValueJudgeSelect2 = ComponentRunningBeautyLevelMM.getComponentValueJudgeSelect(iV, range, iQ, i10, str2);
                iIntValue = ((Integer) componentValueJudgeSelect2.first).intValue();
                str3 = (String) componentValueJudgeSelect2.second;
            }
            if (TextUtils.isEmpty(str3) || iIntValue == 1) {
                i11 = iIntValue;
            } else {
                w0A.o(Integer.valueOf(str3).intValue(), com.android.camera.data.data.h.v1(key));
                i11 = 0;
            }
        }
        Optional<InterfaceC1078k> optionalImpl4 = InterfaceC1078k.impl();
        Optional optionalD4 = g.a.f8386a.d(InterfaceC1080l.class);
        if (com.android.camera.data.data.c.VALUE_SELECT_DEFAULT.equals(str2)) {
            if (optionalImpl4.isPresent()) {
                optionalImpl4.get().l5();
            } else if (optionalD4.isPresent()) {
                ((InterfaceC1080l) optionalD4.get()).Gg(com.android.camera.data.data.h.q(componentDataList.get(0).getKey(i10), bVar));
            }
        }
        w0A.b();
        if (z4) {
            com.android.camera.data.data.j.D0(!com.android.camera.data.data.j.N());
            V3.B.impl().ifPresent(new j(0));
        } else {
            if (optionalImpl4.isPresent()) {
                optionalImpl4.get().j0();
            }
            F.b(false);
            InterfaceC1086o.impl().ifPresent(new Qc.c(10));
        }
        return i11;
    }

    public static int b(d0.d dVar, int i10, String str) {
        if (!dVar.isSupportMode(i10)) {
            return 1;
        }
        str.getClass();
        if (str.equals(com.android.camera.data.data.c.VALUE_ON)) {
            if (com.android.camera.data.data.v.f0()) {
                return 0;
            }
        } else if (str.equals(com.android.camera.data.data.c.VALUE_OFF) && !com.android.camera.data.data.v.f0()) {
            return 0;
        }
        V3.B.impl().ifPresent(new n(str, 0));
        j1.impl().ifPresent(new V1.p(4));
        return 0;
    }

    public static int c(d0.e eVar, int i10, String str, String str2) {
        if (!((d0.d) Z.a.g().v(d0.d.class)).isSupportMode(i10)) {
            return 1;
        }
        if (!com.android.camera.data.data.v.f0()) {
            V3.B.impl().ifPresent(new C0680f(25));
        }
        Pair<Integer, String> componentValueJudgeSelect = !TextUtils.isEmpty(str2) ? eVar.getComponentValueJudgeSelect(i10, str2) : eVar.getComponentValueJudgeSelect(i10, str);
        int iIntValue = ((Integer) componentValueJudgeSelect.first).intValue();
        com.android.camera.data.data.s.i(Integer.valueOf((String) componentValueJudgeSelect.second).intValue());
        e1.impl().ifPresent(new Uc.b(6));
        j1.impl().ifPresent(new Y1.d(4));
        return iIntValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int d(q0 q0Var, int i10, String str, String str2) {
        int iJ;
        int iIntValue;
        SparseArray<C3698a> sparseArray;
        boolean z4 = false;
        float[] fArrN = com.android.camera.data.data.h.N(i10, false);
        boolean zY = com.android.camera.data.data.v.Y();
        String str3 = null;
        if (i10 != 171) {
            if (i10 == 188) {
                fArrN = null;
            } else if (i10 == 191 || (i10 == 225 ? !((sparseArray = ((P) Z.a.i().v(P.class)).f21771a) == null || sparseArray.size() <= 1) : i10 == 227)) {
                return 1;
            }
        } else if (!q0Var.f21923o && ((k0) Z.a.i().v(k0.class)).isEmpty() && !zY) {
            return 1;
        }
        Range<Float> range = Z3.a.h() ? (Range) a4.c.impl().map(new U(8)).orElse(L5.b.d) : null;
        if (i10 == 164 || i10 == 167) {
            if (range == null) {
                C1336z0 c1336z0 = (C1336z0) Z.a.a().v(C1336z0.class);
                List<com.android.camera.data.data.d> items = c1336z0.getItems();
                C1336z0.c cVar = c1336z0.b;
                Objects.requireNonNull(cVar);
                Iterator<C1336z0.a> it = cVar.a().values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        C1336z0.a next = it.next();
                        if (next != null && next.d != null) {
                            break;
                        }
                    } else {
                        HashMap map = new HashMap();
                        for (com.android.camera.data.data.d dVar : items) {
                            String str4 = dVar.f12804p;
                            str4.getClass();
                            switch (str4) {
                                case "tele":
                                    iJ = F3.f.T().j();
                                    break;
                                case "wide":
                                    iJ = F3.f.T().x();
                                    break;
                                case "ultra":
                                    iJ = F3.f.T().A();
                                    break;
                                case "Standalone":
                                    iJ = F3.f.T().s();
                                    break;
                                default:
                                    iJ = -1;
                                    break;
                            }
                            if (iJ != -1) {
                                map.put(dVar.f12804p, M5.g.n(iJ, i10));
                            }
                        }
                        C1336z0.c cVar2 = c1336z0.b;
                        Objects.requireNonNull(cVar2);
                        HashMap<String, C1336z0.a> mapA = cVar2.a();
                        for (String str5 : map.keySet()) {
                            C1336z0.a aVar = mapA.get(str5);
                            if (aVar != null) {
                                aVar.d = (Range) map.get(str5);
                            }
                        }
                    }
                }
                float fJ = com.android.camera.data.data.h.J(i10);
                String componentValue = c1336z0.getComponentValue(i10);
                C1336z0.b bVarG = !TextUtils.isEmpty(str2) ? c1336z0.g(fArrN, i10, str2, fJ) : c1336z0.g(fArrN, i10, str, fJ);
                if (bVarG.f11333c != 1) {
                    float f10 = bVarG.b;
                    String str6 = bVarG.f11332a;
                    com.android.camera.data.data.v.s0(f10, i10);
                    if (str6 == null || componentValue.equals(str6)) {
                        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
                        if (interfaceC1098u0A != null) {
                            interfaceC1098u0A.I1(f10, 18);
                        }
                    } else {
                        C1336z0 c1336z02 = (C1336z0) Z.a.a().v(C1336z0.class);
                        c1336z02.setComponentValue(i10, str6);
                        InterfaceC1098u0.impl().ifPresent(new N0.f(c1336z02, i10, 2));
                    }
                }
                return bVarG.f11333c;
            }
            iIntValue = 1;
        } else {
            if (i10 != 171) {
                if (i10 == 180) {
                }
            } else if (q0Var.f21923o) {
                iIntValue = 1;
                z4 = true;
            } else if (!zY) {
                k0 k0Var = (k0) Z.a.i().v(k0.class);
                if (!k0Var.isEmpty()) {
                    if (TextUtils.isEmpty(str2)) {
                        Pair<Integer, String> componentValueJudgeSelect = k0Var.getComponentValueJudgeSelect(i10, str);
                        iIntValue = ((Integer) componentValueJudgeSelect.first).intValue();
                        str3 = (String) componentValueJudgeSelect.second;
                    } else {
                        Pair<Integer, String> componentValueJudgeSelect2 = k0Var.getComponentValueJudgeSelect(i10, str2);
                        iIntValue = ((Integer) componentValueJudgeSelect2.first).intValue();
                        str3 = (String) componentValueJudgeSelect2.second;
                    }
                }
                z4 = true;
            }
            iIntValue = 1;
        }
        if (!z4) {
            if (range == null) {
                range = q0Var.e;
            }
            if (TextUtils.isEmpty(str2)) {
                Pair<Integer, String> pairH = q0Var.h(range, fArrN, i10, str);
                iIntValue = ((Integer) pairH.first).intValue();
                str3 = (String) pairH.second;
            } else {
                Pair<Integer, String> pairH2 = q0Var.h(range, fArrN, i10, str2);
                iIntValue = ((Integer) pairH2.first).intValue();
                str3 = (String) pairH2.second;
            }
        }
        if (!TextUtils.isEmpty(str3) && iIntValue != 1) {
            final float fFloatValue = Float.valueOf(str3).floatValue();
            InterfaceC1098u0 interfaceC1098u0A2 = InterfaceC1098u0.a();
            if (interfaceC1098u0A2 != null) {
                interfaceC1098u0A2.I1(fFloatValue, 18);
            } else {
                a4.c.impl().ifPresent(new Consumer() { // from class: com.android.camera.features.mode.capture.o
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        ((a4.c) obj).c0(fFloatValue, 18);
                    }
                });
            }
        }
        if (iIntValue != 1 && zY) {
            com.android.camera.data.data.v.t0(i10, true);
        }
        return iIntValue;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final /* bridge */ /* synthetic */ BaseWorkspaceItem createOfficialItem(int i10, Context context, int i11) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final /* bridge */ /* synthetic */ BaseWorkspaceItem createOfficialItemFormParameters(int i10, String str, Context context, int i11, String[] strArr) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final String[] getDefaultSpecifiedParameters(int i10) {
        return new String[0];
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final String[] getEnforceParameters(int i10) {
        return new String[0];
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final String getFolderName() {
        return "Function";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final Class<s> getItemClass() {
        return s.class;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final String getOfficialStatName(Context context, String str, long j10) {
        return "";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final int getVersion() {
        return 3;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final void loadAllOfficialItem(Context context, int i10) {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final void onDataChanged(int i10) {
    }
}
