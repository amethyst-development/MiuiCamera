package i0;

import Xe.m;
import android.graphics.RectF;
import b0.A0;
import b0.B0;
import b0.C1283A;
import b0.C1284B;
import b0.C1285C;
import b0.C1287a0;
import b0.C1289b0;
import b0.C1290c;
import b0.C1291c0;
import b0.C1292d;
import b0.C1293d0;
import b0.C1294e;
import b0.C1295e0;
import b0.C1296f;
import b0.C1297f0;
import b0.C1298g;
import b0.C1299g0;
import b0.C1300h;
import b0.C1301h0;
import b0.C1302i;
import b0.C1304j;
import b0.C1305j0;
import b0.C1306k;
import b0.C1307k0;
import b0.C1309l0;
import b0.C1311m0;
import b0.C1313n0;
import b0.C1317p0;
import b0.C1320r0;
import b0.C1324t0;
import b0.C1327v;
import b0.C1329w;
import b0.C1330w0;
import b0.C1331x;
import b0.C1333y;
import b0.C1334y0;
import b0.C1335z;
import b0.C1336z0;
import b0.D;
import b0.D0;
import b0.E;
import b0.E0;
import b0.F;
import b0.F0;
import b0.G;
import b0.H;
import b0.H0;
import b0.I;
import b0.J;
import b0.J0;
import b0.K;
import b0.K0;
import b0.L;
import b0.L0;
import b0.M;
import b0.N;
import b0.N0;
import b0.O;
import b0.P;
import b0.P0;
import b0.Q;
import b0.R0;
import b0.S;
import b0.T;
import b0.T0;
import b0.U;
import b0.U0;
import b0.V;
import b0.V0;
import b0.W;
import b0.W0;
import b0.X;
import b0.Y;
import b0.Z;
import c0.C1409a;
import c0.C1410b;
import c0.C1411c;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: i0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2741a extends Wg.b {
    @Override // Wg.b
    public final List k(Object obj) {
        V0 v02 = (V0) obj;
        W0 w02 = v02.f11239a;
        D d = new D(w02);
        F f10 = new F(w02);
        M m4 = new M(w02);
        N n5 = new N(w02);
        C1300h c1300h = new C1300h(w02);
        P p10 = new P(w02);
        C1294e c1294e = new C1294e(w02);
        Y y10 = new Y(w02);
        y10.e = new HashMap();
        HashMap<String, Y.a> map = new HashMap<>();
        y10.f11249f = map;
        map.put("slow_motion_120", new Y.a(120));
        map.put("slow_motion_240", new Y.a(PsExtractor.VIDEO_STREAM_MASK));
        map.put("slow_motion_480_direct", new Y.a(480));
        map.put("slow_motion_960_direct", new Y.a(960));
        map.put("slow_motion_480", new Y.a(480));
        map.put("slow_motion_960", new Y.a(960));
        map.put("slow_motion_1920", new Y.a(1920));
        map.put("slow_motion_3840", new Y.a(3840));
        U u10 = new U(w02);
        C1290c c1290c = new C1290c(w02);
        V v2 = new V(w02);
        v2.d = 1;
        v2.e = 0;
        v2.f11237f = 1;
        v2.f11238g = null;
        Z z4 = new Z(w02);
        K k10 = new K(w02);
        C1297f0 c1297f0 = new C1297f0(w02);
        c1297f0.f11286h = 1566;
        C1301h0 c1301h0 = new C1301h0(w02);
        c1301h0.mIsDisplayStringFromResourceId = false;
        c1301h0.f11288a = c1297f0;
        c1297f0.e = c1301h0;
        C1299g0 c1299g0 = new C1299g0(w02);
        c1299g0.mIsDisplayStringFromResourceId = false;
        c1299g0.f11287a = c1297f0;
        c1297f0.f11284f = c1299g0;
        U0 u02 = new U0(w02);
        u02.f11234a = false;
        A0 a02 = new A0(w02);
        a02.e = false;
        F0 f02 = new F0(w02);
        f02.e = false;
        B0 b02 = new B0(w02);
        C1336z0 c1336z0 = new C1336z0(w02);
        c1336z0.b = null;
        E e = new E(w02);
        int i10 = v02.b;
        e.f11200a = i10;
        C1304j c1304j = new C1304j(w02);
        c1304j.f11295a = i10;
        G g2 = new G(w02);
        C1330w0 c1330w0 = new C1330w0(w02);
        K0 k02 = new K0(w02);
        L0 l02 = new L0(w02);
        C1409a c1409a = new C1409a(w02);
        C1410b c1410b = new C1410b(w02);
        c1410b.d = false;
        c1410b.e = false;
        C1411c c1411c = new C1411c(w02);
        c1411c.e = false;
        c1411c.f11608f = false;
        C1284B c1284b = new C1284B(w02);
        J j10 = new J(w02);
        C1306k c1306k = new C1306k(w02);
        C1292d c1292d = new C1292d(w02);
        c1292d.e = 5.0d;
        c1292d.f11265f = 100.0d;
        c1292d.f11266g = 60.0d;
        c1292d.f11267h = 0;
        C1298g c1298g = new C1298g(w02);
        C1289b0 c1289b0 = new C1289b0(w02);
        c1289b0.f11255a = 2;
        c1289b0.b = -1;
        C1309l0 c1309l0 = new C1309l0(w02);
        C1291c0 c1291c0 = new C1291c0(w02);
        C1329w c1329w = new C1329w(w02);
        c1329w.f11324c = false;
        C1302i c1302i = new C1302i(w02);
        c1302i.f11289a = -1;
        C1287a0 c1287a0 = new C1287a0(w02);
        C1311m0 c1311m0 = new C1311m0(w02);
        D0 d02 = new D0(w02);
        d02.f11199o = false;
        X x2 = new X(w02);
        Q q10 = new Q(w02);
        S s9 = new S(w02);
        C1305j0 c1305j0 = new C1305j0(w02);
        c1305j0.f11296a = new RectF();
        c1305j0.b = false;
        O o10 = new O(w02);
        o10.f11223c = com.android.camera.data.data.c.VALUE_OFF;
        E0 e02 = new E0(w02);
        e02.f11202a = false;
        C1331x c1331x = new C1331x(w02);
        W w5 = new W(w02);
        L l8 = new L(w02);
        l8.f11217a = false;
        return m.A(d, f10, m4, n5, c1300h, p10, c1294e, y10, u10, c1290c, v2, z4, k10, c1297f0, u02, a02, f02, b02, c1336z0, e, c1304j, g2, c1330w0, k02, l02, c1409a, c1410b, c1411c, c1284b, j10, c1306k, c1292d, c1298g, c1289b0, c1309l0, c1291c0, c1329w, c1302i, c1287a0, c1311m0, d02, x2, q10, s9, c1305j0, o10, e02, c1331x, w5, l8, new T(w02), new C1285C(w02), new C1307k0(w02), new C1283A(w02), new C1327v(w02), new C1333y(w02));
    }

    @Override // Wg.b
    public final Object l(Class tClass, Object obj) {
        Object i10;
        V0 constructorDataItem = (V0) obj;
        l.f(constructorDataItem, "constructorDataItem");
        l.f(tClass, "tClass");
        boolean zEquals = tClass.equals(C1295e0.class);
        W0 w02 = constructorDataItem.f11239a;
        if (zEquals) {
            i10 = new C1295e0(w02);
        } else if (tClass.equals(R0.class)) {
            i10 = new R0(w02);
        } else if (tClass.equals(C1313n0.class)) {
            i10 = new C1313n0(w02);
        } else if (tClass.equals(C1320r0.class)) {
            i10 = new C1320r0(w02);
        } else if (tClass.equals(C1317p0.class)) {
            i10 = new C1317p0(w02);
        } else if (tClass.equals(P0.class)) {
            i10 = new P0(w02);
        } else if (tClass.equals(C1335z.class)) {
            i10 = new C1335z(w02);
        } else if (tClass.equals(T0.class)) {
            i10 = new T0(w02);
        } else if (tClass.equals(C1324t0.class)) {
            C1324t0 c1324t0 = new C1324t0(w02);
            c1324t0.b = P0.d.f6466Y;
            i10 = c1324t0;
        } else if (tClass.equals(N0.class)) {
            N0 n02 = new N0(w02);
            n02.b = P0.d.f6466Y;
            i10 = n02;
        } else if (tClass.equals(J0.class)) {
            J0 j02 = new J0(w02);
            j02.b = P0.d.f6466Y;
            i10 = j02;
        } else if (tClass.equals(H0.class)) {
            H0 h02 = new H0(w02);
            h02.b = P0.d.f6466Y;
            i10 = h02;
        } else if (tClass.equals(C1334y0.class)) {
            C1334y0 c1334y0 = new C1334y0(w02);
            c1334y0.b = P0.d.f6466Y;
            i10 = c1334y0;
        } else if (tClass.equals(C1296f.class)) {
            i10 = new C1296f(w02);
        } else if (tClass.equals(T.class)) {
            i10 = new T(w02);
        } else if (tClass.equals(H.class)) {
            i10 = new H(w02);
        } else if (tClass.equals(C1293d0.class)) {
            C1293d0 c1293d0 = new C1293d0(w02);
            c1293d0.f11271a = null;
            c1293d0.b = null;
            c1293d0.f11272c = null;
            i10 = c1293d0;
        } else {
            i10 = tClass.equals(I.class) ? new I(w02) : tClass.equals(C1327v.class) ? new C1327v(w02) : tClass.equals(C1333y.class) ? new C1333y(w02) : null;
        }
        return tClass.cast(i10);
    }

    @Override // Wg.b
    public final List x(Integer num) {
        return m.A(C1295e0.class, C1293d0.class, D.class, F.class, M.class, C1290c.class, J.class, C1306k.class, V.class, U.class, Z.class, Y.class, K.class, C1297f0.class, C1291c0.class, C1292d.class, D0.class, C1336z0.class, C1311m0.class, U0.class, A0.class, F0.class, B0.class, E.class, C1304j.class, G.class, C1330w0.class, K0.class, L0.class, C1409a.class, C1410b.class, C1411c.class, C1300h.class, P.class, C1294e.class, C1329w.class, C1302i.class, C1287a0.class, O.class, C1309l0.class, E0.class, C1331x.class, W.class, C1335z.class, Q.class, L.class, C1289b0.class, T.class, C1285C.class, C1305j0.class, C1307k0.class, C1327v.class, C1333y.class);
    }
}
