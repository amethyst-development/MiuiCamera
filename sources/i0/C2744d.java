package i0;

import O9.f;
import Xe.m;
import com.android.camera.data.data.runing.ComponentRunningTiltValue;
import com.android.camera.data.data.runing.ComponentRunningWatermarkStyleSample;
import e0.q;
import f0.C2289B;
import f0.C2290C;
import f0.C2291D;
import f0.C2292E;
import f0.C2293F;
import f0.C2294G;
import f0.C2295H;
import f0.C2296I;
import f0.C2297J;
import f0.C2299a;
import f0.C2300b;
import f0.C2301c;
import f0.C2302d;
import f0.C2303e;
import f0.C2304f;
import f0.C2308j;
import f0.C2309k;
import f0.C2310l;
import f0.C2311m;
import f0.C2312n;
import f0.C2313o;
import f0.C2314p;
import f0.C2315q;
import f0.C2317t;
import f0.C2318u;
import f0.C2319v;
import f0.C2320w;
import f0.C2321x;
import f0.L;
import f0.M;
import f0.N;
import f0.O;
import f0.P;
import f0.Q;
import f0.S;
import f0.W;
import f0.X;
import f0.Y;
import f0.Z;
import f0.a0;
import f0.b0;
import f0.c0;
import f0.d0;
import f0.e0;
import f0.f0;
import f0.g0;
import f0.h0;
import f0.i0;
import f0.j0;
import f0.k0;
import f0.l0;
import f0.m0;
import f0.n0;
import f0.o0;
import f0.p0;
import f0.q0;
import f0.s0;
import f0.u0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.l;
import org.apache.xmlbeans.XmlOptions;
import w7.C3593b;

/* JADX INFO: renamed from: i0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2744d extends Wg.b {
    @Override // Wg.b
    public final List k(Object obj) {
        s0 s0Var = (s0) obj;
        return m.A(new d0(s0Var), new g0(s0Var));
    }

    @Override // Wg.b
    public final Object l(Class tClass, Object obj) {
        Object j0Var;
        Object obj2;
        s0 dataItem = (s0) obj;
        l.f(dataItem, "dataItem");
        l.f(tClass, "tClass");
        if (tClass.equals(b0.class)) {
            j0Var = new b0(dataItem);
        } else if (tClass.equals(C2321x.class)) {
            j0Var = new C2321x(dataItem);
        } else if (tClass.equals(n0.class)) {
            n0 n0Var = new n0(dataItem);
            n0Var.b = false;
            j0Var = n0Var;
        } else if (tClass.equals(C2319v.class)) {
            C2319v c2319v = new C2319v(dataItem);
            c2319v.f21977a = false;
            c2319v.b = false;
            j0Var = c2319v;
        } else if (tClass.equals(C2303e.class)) {
            j0Var = new C2303e(dataItem);
        } else if (tClass.equals(h0.class)) {
            j0Var = new h0(dataItem);
        } else if (tClass.equals(o0.class)) {
            j0Var = new o0(dataItem);
        } else if (tClass.equals(g0.class)) {
            j0Var = new g0(dataItem);
        } else if (tClass.equals(i0.class)) {
            j0Var = new i0(dataItem);
        } else {
            if (tClass.equals(C2294G.class)) {
                C2294G c2294g = new C2294G(dataItem);
                c2294g.f21763a = new ArrayList<>();
                c2294g.b = String.valueOf(1);
                ArrayList<com.android.camera.data.data.d> arrayList = new ArrayList<>();
                String strValueOf = String.valueOf(1);
                com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                dVar.f12793c = -1;
                dVar.d = -1;
                dVar.e = -1;
                dVar.f12794f = -1;
                dVar.f12797i = -1;
                dVar.f12798j = -1;
                dVar.f12814z = 0;
                dVar.f12804p = strValueOf;
                dVar.f12799k = f.pref_camera_fastmotion_speed;
                arrayList.add(dVar);
                String strValueOf2 = String.valueOf(2);
                com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
                dVar2.f12793c = -1;
                dVar2.d = -1;
                dVar2.e = -1;
                dVar2.f12794f = -1;
                dVar2.f12797i = -1;
                dVar2.f12798j = -1;
                dVar2.f12814z = 0;
                dVar2.f12804p = strValueOf2;
                dVar2.f12799k = f.pref_camera_fastmotion_duration;
                arrayList.add(dVar2);
                c2294g.f21763a = arrayList;
                obj2 = c2294g;
            } else if (tClass.equals(C2295H.class)) {
                j0Var = new C2295H(dataItem);
            } else if (tClass.equals(C2297J.class)) {
                j0Var = new C2297J(dataItem);
            } else if (tClass.equals(L.class)) {
                j0Var = new L(dataItem);
            } else if (tClass.equals(N.class)) {
                j0Var = new N(dataItem);
            } else if (tClass.equals(M.class)) {
                j0Var = new M(dataItem);
            } else if (tClass.equals(C2312n.class)) {
                j0Var = new C2312n(dataItem);
            } else if (tClass.equals(W.class)) {
                j0Var = new W(dataItem);
            } else if (tClass.equals(C2317t.class)) {
                j0Var = new C2317t(dataItem);
            } else if (tClass.equals(q0.class)) {
                j0Var = new q0(dataItem);
            } else if (tClass.equals(C2308j.class)) {
                j0Var = new C2308j(dataItem);
            } else if (tClass.equals(p0.class)) {
                p0 p0Var = new p0(dataItem);
                p0Var.d = new HashMap<>();
                p0Var.f21909c = dataItem;
                j0Var = p0Var;
            } else if (tClass.equals(C2301c.class)) {
                j0Var = new C2301c(dataItem);
            } else if (tClass.equals(C2302d.class)) {
                j0Var = new C2302d(dataItem);
            } else if (tClass.equals(C2310l.class)) {
                j0Var = new C2310l(dataItem);
            } else if (tClass.equals(Y.class)) {
                j0Var = new Y(dataItem);
            } else if (tClass.equals(C2292E.class)) {
                C2292E c2292e = new C2292E(dataItem);
                c2292e.f21756c = XmlOptions.GENERATE_JAVA_14;
                j0Var = c2292e;
            } else if (tClass.equals(C2304f.class)) {
                j0Var = new C2304f(dataItem);
            } else if (tClass.equals(C2320w.class)) {
                j0Var = new C2320w(dataItem);
            } else if (tClass.equals(l0.class)) {
                j0Var = new l0(dataItem);
            } else if (tClass.equals(m0.class)) {
                j0Var = new m0(dataItem);
            } else if (tClass.equals(S.class)) {
                j0Var = new S(dataItem);
            } else if (tClass.equals(C2290C.class)) {
                j0Var = new C2290C(dataItem);
            } else if (tClass.equals(C2313o.class)) {
                j0Var = new C2313o(dataItem);
            } else if (tClass.equals(C2314p.class)) {
                j0Var = new C2314p(dataItem);
            } else if (tClass.equals(C2315q.class)) {
                j0Var = new C2315q(dataItem);
            } else if (tClass.equals(k0.class)) {
                j0Var = new k0(dataItem);
            } else if (tClass.equals(C2318u.class)) {
                C2318u c2318u = new C2318u(dataItem);
                c2318u.e = new float[]{1.0f, 2.0f};
                obj2 = c2318u;
            } else if (tClass.equals(X.class)) {
                j0Var = new X(dataItem);
            } else if (tClass.equals(Z.class)) {
                j0Var = new Z(dataItem);
            } else if (tClass.equals(a0.class)) {
                j0Var = new a0(dataItem);
            } else if (tClass.equals(c0.class)) {
                j0Var = new c0(dataItem);
            } else if (tClass.equals(C2289B.class)) {
                j0Var = new C2289B(dataItem);
            } else if (tClass.equals(C2291D.class)) {
                j0Var = new C2291D(dataItem);
            } else if (tClass.equals(C2296I.class)) {
                C2296I c2296i = new C2296I(dataItem);
                c2296i.f21765a = new ArrayList<>();
                ArrayList<com.android.camera.data.data.d> arrayList2 = new ArrayList<>();
                String strValueOf3 = String.valueOf(3);
                com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
                dVar3.f12793c = -1;
                dVar3.d = -1;
                dVar3.e = -1;
                dVar3.f12794f = -1;
                dVar3.f12797i = -1;
                dVar3.f12798j = -1;
                dVar3.f12814z = 0;
                dVar3.f12804p = strValueOf3;
                dVar3.f12799k = f.fastmotion_pro_adjust_name;
                arrayList2.add(dVar3);
                c2296i.f21765a = arrayList2;
                j0Var = c2296i;
            } else if (tClass.equals(O.class)) {
                j0Var = new O(dataItem);
            } else if (tClass.equals(C2302d.class)) {
                j0Var = new C2302d(dataItem);
            } else if (tClass.equals(f0.class)) {
                j0Var = new f0(dataItem);
            } else if (tClass.equals(C2293F.class)) {
                C2293F c2293f = new C2293F(dataItem);
                c2293f.f21761a = 0;
                c2293f.b = 0;
                c2293f.f21762c = true;
                j0Var = c2293f;
            } else if (tClass.equals(ComponentRunningTiltValue.class)) {
                j0Var = new ComponentRunningTiltValue(dataItem);
            } else if (tClass.equals(Q.class)) {
                j0Var = new Q(dataItem);
            } else if (tClass.equals(C2300b.class)) {
                q qVarF = Z.a.f();
                int iB = qVarF.B(qVarF.f21573r);
                C2300b c2300b = new C2300b(dataItem);
                c2300b.f21779a = String.valueOf(0);
                c2300b.b = "ai_trigger";
                c2300b.f21780c = "super_moon_reset";
                c2300b.d = new ArrayList<>();
                c2300b.e = true;
                c2300b.f21781f = null;
                c2300b.f21782g = null;
                c2300b.f21785j = "";
                ArrayList<com.android.camera.data.data.d> arrayList3 = new ArrayList<>();
                if (iB != 188) {
                    String strValueOf4 = String.valueOf(0);
                    com.android.camera.data.data.d dVar4 = new com.android.camera.data.data.d();
                    dVar4.f12793c = -1;
                    dVar4.d = -1;
                    dVar4.e = -1;
                    dVar4.f12794f = -1;
                    dVar4.f12797i = -1;
                    dVar4.f12798j = -1;
                    dVar4.f12814z = 0;
                    dVar4.f12804p = strValueOf4;
                    dVar4.f12799k = f.watermark_tab_general;
                    arrayList3.add(dVar4);
                    String strValueOf5 = String.valueOf(1);
                    com.android.camera.data.data.d dVar5 = new com.android.camera.data.data.d();
                    dVar5.f12793c = -1;
                    dVar5.d = -1;
                    dVar5.e = -1;
                    dVar5.f12794f = -1;
                    dVar5.f12797i = -1;
                    dVar5.f12798j = -1;
                    dVar5.f12814z = 0;
                    dVar5.f12804p = strValueOf5;
                    dVar5.f12799k = f.watermark_tab_spots;
                    arrayList3.add(dVar5);
                    String strValueOf6 = String.valueOf(2);
                    com.android.camera.data.data.d dVar6 = new com.android.camera.data.data.d();
                    dVar6.f12793c = -1;
                    dVar6.d = -1;
                    dVar6.e = -1;
                    dVar6.f12794f = -1;
                    dVar6.f12797i = -1;
                    dVar6.f12798j = -1;
                    dVar6.f12814z = 0;
                    dVar6.f12804p = strValueOf6;
                    dVar6.f12799k = f.watermark_tab_festival;
                    arrayList3.add(dVar6);
                    String strValueOf7 = String.valueOf(3);
                    com.android.camera.data.data.d dVar7 = new com.android.camera.data.data.d();
                    dVar7.f12793c = -1;
                    dVar7.d = -1;
                    dVar7.e = -1;
                    dVar7.f12794f = -1;
                    dVar7.f12797i = -1;
                    dVar7.f12798j = -1;
                    dVar7.f12814z = 0;
                    dVar7.f12804p = strValueOf7;
                    dVar7.f12799k = f.watermark_tab_scene;
                    arrayList3.add(dVar7);
                    if (ec.d.a() == 1) {
                        String strValueOf8 = String.valueOf(4);
                        com.android.camera.data.data.d dVar8 = new com.android.camera.data.data.d();
                        dVar8.f12793c = -1;
                        dVar8.d = -1;
                        dVar8.e = -1;
                        dVar8.f12794f = -1;
                        dVar8.f12797i = -1;
                        dVar8.f12798j = -1;
                        dVar8.f12814z = 0;
                        dVar8.f12804p = strValueOf8;
                        dVar8.f12799k = f.watermark_tab_city;
                        arrayList3.add(dVar8);
                    }
                } else {
                    boolean z4 = C3593b.f29847h;
                    int iN0 = C3593b.C0436b.f29857a.e.N0();
                    if (iN0 == 3 || iN0 == 2) {
                        String strValueOf9 = String.valueOf(11);
                        com.android.camera.data.data.d dVar9 = new com.android.camera.data.data.d();
                        dVar9.f12793c = -1;
                        dVar9.d = -1;
                        dVar9.e = -1;
                        dVar9.f12794f = -1;
                        dVar9.f12797i = -1;
                        dVar9.f12798j = -1;
                        dVar9.f12814z = 0;
                        dVar9.f12804p = strValueOf9;
                        dVar9.f12799k = f.watermark_tab_super_moon_silhouette;
                        arrayList3.add(dVar9);
                    }
                    if (iN0 == 3 || iN0 == 1) {
                        String strValueOf10 = String.valueOf(12);
                        com.android.camera.data.data.d dVar10 = new com.android.camera.data.data.d();
                        dVar10.f12793c = -1;
                        dVar10.d = -1;
                        dVar10.e = -1;
                        dVar10.f12794f = -1;
                        dVar10.f12797i = -1;
                        dVar10.f12798j = -1;
                        dVar10.f12814z = 0;
                        dVar10.f12804p = strValueOf10;
                        dVar10.f12799k = f.watermark_tab_super_moon_text;
                        arrayList3.add(dVar10);
                    }
                }
                c2300b.d = arrayList3;
                c2300b.f21783h = iB;
                c2300b.k(false);
                j0Var = c2300b;
            } else if (tClass.equals(C2311m.class)) {
                j0Var = new C2311m(dataItem);
            } else if (tClass.equals(P.class)) {
                j0Var = new P(dataItem);
            } else if (tClass.equals(C2309k.class)) {
                j0Var = new C2309k(dataItem);
            } else if (tClass.equals(u0.class)) {
                j0Var = new u0();
            } else if (tClass.equals(C2299a.class)) {
                j0Var = new C2299a(dataItem);
            } else if (tClass.equals(e0.class)) {
                e0 e0Var = new e0(dataItem);
                e0Var.f21830g = 2.0f;
                j0Var = e0Var;
            } else {
                j0Var = tClass.equals(j0.class) ? new j0(dataItem) : tClass.equals(ComponentRunningWatermarkStyleSample.class) ? new ComponentRunningWatermarkStyleSample(dataItem) : null;
            }
            j0Var = obj2;
        }
        return tClass.cast(j0Var);
    }

    @Override // Wg.b
    public final <T> String u(Class<T> tClass) {
        l.f(tClass, "tClass");
        if (!tClass.equals(C2300b.class)) {
            return null;
        }
        q qVarF = Z.a.f();
        return qVarF.B(qVarF.f21573r) == 188 ? "AiWater0" : "AiWater1";
    }

    @Override // Wg.b
    public final List x(Integer num) {
        return m.A(b0.class, C2321x.class, d0.class, n0.class, C2319v.class, C2303e.class, h0.class, o0.class, g0.class, i0.class, C2294G.class, C2295H.class, C2297J.class, L.class, C2312n.class, W.class, C2317t.class, e0.class, q0.class, C2308j.class, p0.class, C2302d.class, C2310l.class, Y.class, C2292E.class, C2304f.class, C2320w.class, l0.class, m0.class, S.class, C2290C.class, C2313o.class, C2314p.class, C2315q.class, C2318u.class, X.class, k0.class, C2311m.class, P.class, N.class, j0.class);
    }
}
