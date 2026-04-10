package P5;

import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.camera2.params.MeteringRectangle;
import android.location.Location;
import android.util.Range;
import android.util.Size;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import e6.C2260d;
import e6.i;
import java.util.ArrayDeque;
import java.util.Objects;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class H {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Size f6547A;

    /* JADX INFO: renamed from: A1, reason: collision with root package name */
    public boolean f6549A1;

    /* JADX INFO: renamed from: A2, reason: collision with root package name */
    public float f6550A2;

    /* JADX INFO: renamed from: A3, reason: collision with root package name */
    public int f6551A3;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Size f6552B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public boolean f6553B0;

    /* JADX INFO: renamed from: B1, reason: collision with root package name */
    public int f6554B1;

    /* JADX INFO: renamed from: B2, reason: collision with root package name */
    public float f6555B2;

    /* JADX INFO: renamed from: B3, reason: collision with root package name */
    public int f6556B3;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Size f6557C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public boolean f6558C0;

    /* JADX INFO: renamed from: C2, reason: collision with root package name */
    public boolean f6560C2;

    /* JADX INFO: renamed from: C3, reason: collision with root package name */
    public int f6561C3;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public Size f6562D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public boolean f6563D0;

    /* JADX INFO: renamed from: D1, reason: collision with root package name */
    public int f6564D1;

    /* JADX INFO: renamed from: D2, reason: collision with root package name */
    public boolean f6565D2;

    /* JADX INFO: renamed from: D3, reason: collision with root package name */
    public boolean f6566D3;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Size f6567E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public boolean f6568E0;

    /* JADX INFO: renamed from: E1, reason: collision with root package name */
    public Size f6569E1;

    /* JADX INFO: renamed from: E2, reason: collision with root package name */
    public boolean f6570E2;

    /* JADX INFO: renamed from: E3, reason: collision with root package name */
    public w9.c f6571E3;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public Size f6572F;

    /* JADX INFO: renamed from: F1, reason: collision with root package name */
    public Range<Integer> f6574F1;

    /* JADX INFO: renamed from: F2, reason: collision with root package name */
    public int f6575F2;

    /* JADX INFO: renamed from: F3, reason: collision with root package name */
    public byte[] f6576F3;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public Size f6577G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public boolean f6578G0;

    /* JADX INFO: renamed from: G1, reason: collision with root package name */
    public C1497p f6579G1;

    /* JADX INFO: renamed from: G2, reason: collision with root package name */
    public int f6580G2;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Size f6581H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public boolean f6582H0;

    /* JADX INFO: renamed from: H2, reason: collision with root package name */
    public boolean f6584H2;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public Size f6585I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public boolean f6586I0;
    public String I1;

    /* JADX INFO: renamed from: I2, reason: collision with root package name */
    public long f6587I2;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public Size f6588J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public boolean f6589J0;

    /* JADX INFO: renamed from: J1, reason: collision with root package name */
    public boolean f6590J1;

    /* JADX INFO: renamed from: J2, reason: collision with root package name */
    public long f6591J2;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public Size f6592K;

    /* JADX INFO: renamed from: K2, reason: collision with root package name */
    public int f6595K2;
    public Size L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public boolean f6596L0;

    /* JADX INFO: renamed from: L2, reason: collision with root package name */
    public boolean f6598L2;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Size f6599M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public boolean f6600M0;

    /* JADX INFO: renamed from: M2, reason: collision with root package name */
    public float f6602M2;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public Size f6603N;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public boolean f6604N0;

    /* JADX INFO: renamed from: N2, reason: collision with root package name */
    public boolean f6606N2;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public Size f6607O;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public boolean f6608O0;

    /* JADX INFO: renamed from: O2, reason: collision with root package name */
    public boolean f6610O2;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public Size f6611P;

    /* JADX INFO: renamed from: P2, reason: collision with root package name */
    public boolean f6614P2;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Size f6615Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public boolean f6616Q0;

    /* JADX INFO: renamed from: Q2, reason: collision with root package name */
    public int f6618Q2;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public boolean f6620R0;

    /* JADX INFO: renamed from: R2, reason: collision with root package name */
    public boolean f6622R2;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public boolean f6624S0;

    /* JADX INFO: renamed from: S2, reason: collision with root package name */
    public int f6626S2;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public int f6628T0;

    /* JADX INFO: renamed from: T2, reason: collision with root package name */
    public byte f6630T2;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public boolean f6632U0;

    /* JADX INFO: renamed from: U1, reason: collision with root package name */
    public boolean f6633U1;
    public int U2;

    /* JADX INFO: renamed from: V1, reason: collision with root package name */
    public boolean f6636V1;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public boolean f6647Y0;

    /* JADX INFO: renamed from: Y1, reason: collision with root package name */
    public boolean f6648Y1;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f6649Z;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public long f6650Z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Location f6653a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f6654a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public boolean f6655a1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    public boolean f6656a2;
    public MeteringRectangle[] b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public int f6659b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public boolean f6660b2;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    public int f6661b3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MeteringRectangle[] f6662c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f6663c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public boolean f6664c1;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    public byte f6665c2;
    public MeteringRectangle[] d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public byte f6667d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public boolean f6668d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    public boolean f6669d2;
    public boolean e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public byte f6671e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public boolean f6672e1;
    public boolean e2;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    public boolean f6673e3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Range<Integer> f6674f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Point f6675f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public boolean f6676f1;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    public long f6677f2;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    public boolean f6678f3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Size f6679g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f6680g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public boolean f6681g1;
    public boolean g2;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    public boolean f6682g3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Size f6683h;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public boolean f6685h1;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    public boolean f6686h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Size f6688i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f6689i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f6690i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public byte f6691i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Size f6693j;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public boolean f6695j1;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    public boolean f6696j2;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    public boolean f6697j3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Size f6698k;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public boolean f6700k1;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    public boolean f6702k3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Size f6703l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f6704l0;
    public boolean l1;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    public i.a[] f6705l2;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    public boolean f6706l3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Size f6707m;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public boolean f6709m1;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    public boolean f6710m2;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    public boolean f6711m3;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Size f6712n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f6713n0;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public int f6714n1;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    public boolean f6716n3;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Size f6717o;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    public int f6720o2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Size f6722p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f6723p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public boolean f6724p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public boolean f6725p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    public boolean f6726p3;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Size f6727q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f6728q0;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    public boolean f6730q2;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    public boolean f6731q3;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Size f6732r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f6733r0;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public boolean f6734r1;

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    public byte f6736r3;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Size f6737s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public long f6738s0;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public int f6739s1;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    public int f6740s2;

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    public int f6741s3;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Size f6742t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f6743t0;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    public boolean f6744t2;

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    public byte f6745t3;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Size f6746u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f6747u0;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public byte[] f6748u1;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    public boolean f6749u2;

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    public byte f6750u3;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Size f6751v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f6752v0;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public boolean f6753v1;
    public int v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    public float[] f6754v3;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Size f6755w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f6756w0;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public boolean f6757w1;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    public boolean f6758w2;

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    public int f6759w3;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public C2260d f6760x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f6761x0;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public boolean f6762x1;
    public int x2;

    /* JADX INFO: renamed from: x3, reason: collision with root package name */
    public float f6763x3;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f6764y;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    public long f6767y2;

    /* JADX INFO: renamed from: y3, reason: collision with root package name */
    public byte[] f6768y3;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Size f6769z;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public boolean f6771z1;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    public int[] f6772z2;

    /* JADX INFO: renamed from: z3, reason: collision with root package name */
    public int f6773z3;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f6619R = -1;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f6623S = -1;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f6627T = -1;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f6631U = 35;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f6634V = 256;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f6638W = 256;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f6642X = 1;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f6646Y = 2;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f6658b0 = 1.0f;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f6684h0 = 0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f6694j0 = -1;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public float f6699k0 = -1.0f;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f6708m0 = 1;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f6718o0 = -1;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f6765y0 = -1;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f6770z0 = -1;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public int f6548A0 = -1;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public int f6573F0 = -1;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public R5.a f6593K0 = new R5.a(0);

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public int f6612P0 = -1;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public int f6635V0 = 0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public ArrayDeque<String> f6639W0 = null;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public ArrayDeque<String> f6643X0 = null;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public boolean f6719o1 = false;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public boolean f6729q1 = false;
    public byte t1 = -1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public int f6766y1 = 0;

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    public int f6559C1 = 0;

    /* JADX INFO: renamed from: H1, reason: collision with root package name */
    public int f6583H1 = Integer.parseInt(SessionDescription.SUPPORTED_SDP_VERSION);

    /* JADX INFO: renamed from: K1, reason: collision with root package name */
    public int f6594K1 = -1;

    /* JADX INFO: renamed from: L1, reason: collision with root package name */
    public int f6597L1 = -1;

    /* JADX INFO: renamed from: M1, reason: collision with root package name */
    public int f6601M1 = 0;

    /* JADX INFO: renamed from: N1, reason: collision with root package name */
    public int f6605N1 = -1;

    /* JADX INFO: renamed from: O1, reason: collision with root package name */
    public float f6609O1 = -1.0f;

    /* JADX INFO: renamed from: P1, reason: collision with root package name */
    public int f6613P1 = -1;

    /* JADX INFO: renamed from: Q1, reason: collision with root package name */
    public int f6617Q1 = -1;

    /* JADX INFO: renamed from: R1, reason: collision with root package name */
    public boolean f6621R1 = false;

    /* JADX INFO: renamed from: S1, reason: collision with root package name */
    public int f6625S1 = 0;

    /* JADX INFO: renamed from: T1, reason: collision with root package name */
    public int f6629T1 = -1;

    /* JADX INFO: renamed from: W1, reason: collision with root package name */
    public int f6640W1 = -2;

    /* JADX INFO: renamed from: X1, reason: collision with root package name */
    public int f6644X1 = 0;

    /* JADX INFO: renamed from: Z1, reason: collision with root package name */
    public float f6651Z1 = -1.0f;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    public boolean f6701k2 = true;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    public int f6715n2 = 0;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    public int f6735r2 = 61;

    /* JADX INFO: renamed from: V2, reason: collision with root package name */
    public int f6637V2 = 0;

    /* JADX INFO: renamed from: W2, reason: collision with root package name */
    public int f6641W2 = -1;

    /* JADX INFO: renamed from: X2, reason: collision with root package name */
    public int f6645X2 = 0;
    public int Y2 = 0;

    /* JADX INFO: renamed from: Z2, reason: collision with root package name */
    public boolean f6652Z2 = false;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    public Rect f6657a3 = new Rect();

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    public boolean f6666c3 = false;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    public boolean f6670d3 = false;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    public int f6687h3 = 0;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    public byte f6692i3 = 0;

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    public int f6721o3 = -1;

    public H() {
        boolean z4 = C3593b.f29847h;
        this.f6741s3 = C3593b.C0436b.f29857a.h();
        this.f6763x3 = 1.0f;
        this.f6773z3 = 0;
        this.f6551A3 = -1;
        this.f6556B3 = 160;
    }

    public final String a() {
        ArrayDeque<String> arrayDeque = this.f6639W0;
        if (arrayDeque == null) {
            Log.d("CameraConfigs", "getShotPath: empty", new Object[0]);
            return null;
        }
        String strPoll = arrayDeque.poll();
        StringBuilder sbI = A.N.i("getShotPath: ", strPoll, ", size:");
        sbI.append(this.f6639W0.size());
        Log.d("CameraConfigs", sbI.toString(), new Object[0]);
        return strPoll;
    }

    public final String b() {
        ArrayDeque<String> arrayDeque = this.f6643X0;
        if (arrayDeque == null) {
            Log.d("CameraConfigs", "getThumbnailShotPath: empty", new Object[0]);
            return null;
        }
        String strPoll = arrayDeque.poll();
        StringBuilder sbI = A.N.i("getThumbnailShotPath: ", strPoll, ", size:");
        sbI.append(this.f6643X0.size());
        Log.d("CameraConfigs", sbI.toString(), new Object[0]);
        return strPoll;
    }

    public final boolean c() {
        return this.f6735r2 == 63;
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public final boolean d() {
        int i10 = this.f6635V0;
        return i10 == 6 || i10 == 11 || i10 == 15 || i10 == -7 || i10 == 21;
    }

    public final void e(Size size) {
        if (Objects.equals(this.f6688i, size)) {
            return;
        }
        this.f6688i = size;
    }

    public final boolean f(float f10) {
        float fAbs = Math.abs(this.f6658b0 - f10);
        Log.d("CameraConfigs", A.S.e(fAbs, "zoom ratio diff: "), new Object[0]);
        if (fAbs <= 0.0f && this.f6675f0 == null) {
            return false;
        }
        this.f6658b0 = f10;
        return true;
    }
}
