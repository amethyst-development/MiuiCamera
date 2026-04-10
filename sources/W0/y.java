package W0;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.jacoco.JacocoIgnore;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.mlkit.common.MlKitException;
import org.apache.poi.hssf.record.UnknownRecord;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'd' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public static final y f9510A0;

    /* JADX INFO: renamed from: A1, reason: collision with root package name */
    public static final y f9511A1;

    /* JADX INFO: renamed from: A2, reason: collision with root package name */
    public static final y f9512A2;

    /* JADX INFO: renamed from: A3, reason: collision with root package name */
    public static final y f9513A3;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final y f9514B0;

    /* JADX INFO: renamed from: B1, reason: collision with root package name */
    public static final y f9515B1;

    /* JADX INFO: renamed from: B2, reason: collision with root package name */
    public static final y f9516B2;

    /* JADX INFO: renamed from: B3, reason: collision with root package name */
    public static final y f9517B3;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final y f9518C0;

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    public static final y f9519C1;

    /* JADX INFO: renamed from: C2, reason: collision with root package name */
    public static final y f9520C2;

    /* JADX INFO: renamed from: C3, reason: collision with root package name */
    public static final y f9521C3;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final y f9522D0;

    /* JADX INFO: renamed from: D1, reason: collision with root package name */
    public static final y f9523D1;

    /* JADX INFO: renamed from: D2, reason: collision with root package name */
    public static final y f9524D2;

    /* JADX INFO: renamed from: D3, reason: collision with root package name */
    public static final y f9525D3;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public static final y f9526E0;

    /* JADX INFO: renamed from: E1, reason: collision with root package name */
    public static final y f9527E1;

    /* JADX INFO: renamed from: E2, reason: collision with root package name */
    public static final y f9528E2;

    /* JADX INFO: renamed from: E3, reason: collision with root package name */
    public static final y f9529E3;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public static final y f9530F0;

    /* JADX INFO: renamed from: F1, reason: collision with root package name */
    public static final y f9531F1;

    /* JADX INFO: renamed from: F2, reason: collision with root package name */
    public static final y f9532F2;

    /* JADX INFO: renamed from: F3, reason: collision with root package name */
    public static final y f9533F3;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public static final y f9534G0;

    /* JADX INFO: renamed from: G1, reason: collision with root package name */
    public static final y f9535G1;

    /* JADX INFO: renamed from: G2, reason: collision with root package name */
    public static final y f9536G2;

    /* JADX INFO: renamed from: G3, reason: collision with root package name */
    public static final y f9537G3;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public static final y f9538H0;

    /* JADX INFO: renamed from: H1, reason: collision with root package name */
    public static final y f9539H1;

    /* JADX INFO: renamed from: H2, reason: collision with root package name */
    public static final y f9540H2;

    /* JADX INFO: renamed from: H3, reason: collision with root package name */
    public static final y f9541H3;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public static final y f9542I0;
    public static final y I1;

    /* JADX INFO: renamed from: I2, reason: collision with root package name */
    public static final y f9543I2;

    /* JADX INFO: renamed from: I3, reason: collision with root package name */
    public static final y f9544I3;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public static final y f9545J0;

    /* JADX INFO: renamed from: J1, reason: collision with root package name */
    public static final y f9546J1;

    /* JADX INFO: renamed from: J2, reason: collision with root package name */
    public static final y f9547J2;

    /* JADX INFO: renamed from: J3, reason: collision with root package name */
    public static final y f9548J3;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public static final y f9549K0;

    /* JADX INFO: renamed from: K1, reason: collision with root package name */
    public static final y f9550K1;

    /* JADX INFO: renamed from: K2, reason: collision with root package name */
    public static final y f9551K2;
    public static final y K3;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public static final y f9552L0;

    /* JADX INFO: renamed from: L1, reason: collision with root package name */
    public static final y f9553L1;

    /* JADX INFO: renamed from: L2, reason: collision with root package name */
    public static final y f9554L2;

    /* JADX INFO: renamed from: L3, reason: collision with root package name */
    public static final y f9555L3;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public static final y f9556M0;

    /* JADX INFO: renamed from: M1, reason: collision with root package name */
    public static final y f9557M1;

    /* JADX INFO: renamed from: M2, reason: collision with root package name */
    public static final y f9558M2;

    /* JADX INFO: renamed from: M3, reason: collision with root package name */
    public static final y f9559M3;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public static final y f9560N0;

    /* JADX INFO: renamed from: N1, reason: collision with root package name */
    public static final y f9561N1;

    /* JADX INFO: renamed from: N2, reason: collision with root package name */
    public static final y f9562N2;

    /* JADX INFO: renamed from: N3, reason: collision with root package name */
    public static final y f9563N3;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public static final y f9564O0;

    /* JADX INFO: renamed from: O1, reason: collision with root package name */
    public static final y f9565O1;

    /* JADX INFO: renamed from: O2, reason: collision with root package name */
    public static final y f9566O2;

    /* JADX INFO: renamed from: O3, reason: collision with root package name */
    public static final y f9567O3;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public static final y f9568P0;

    /* JADX INFO: renamed from: P1, reason: collision with root package name */
    public static final y f9569P1;

    /* JADX INFO: renamed from: P2, reason: collision with root package name */
    public static final y f9570P2;

    /* JADX INFO: renamed from: P3, reason: collision with root package name */
    public static final y f9571P3;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public static final y f9572Q0;

    /* JADX INFO: renamed from: Q1, reason: collision with root package name */
    public static final y f9573Q1;

    /* JADX INFO: renamed from: Q2, reason: collision with root package name */
    public static final y f9574Q2;

    /* JADX INFO: renamed from: Q3, reason: collision with root package name */
    public static final y f9575Q3;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public static final y f9576R0;

    /* JADX INFO: renamed from: R1, reason: collision with root package name */
    public static final y f9577R1;

    /* JADX INFO: renamed from: R2, reason: collision with root package name */
    public static final y f9578R2;

    /* JADX INFO: renamed from: R3, reason: collision with root package name */
    public static final y f9579R3;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public static final y f9580S0;

    /* JADX INFO: renamed from: S1, reason: collision with root package name */
    public static final y f9581S1;

    /* JADX INFO: renamed from: S2, reason: collision with root package name */
    public static final y f9582S2;

    /* JADX INFO: renamed from: S3, reason: collision with root package name */
    public static final y f9583S3;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public static final y f9584T0;

    /* JADX INFO: renamed from: T1, reason: collision with root package name */
    public static final y f9585T1;

    /* JADX INFO: renamed from: T2, reason: collision with root package name */
    public static final y f9586T2;

    /* JADX INFO: renamed from: T3, reason: collision with root package name */
    public static final y f9587T3;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public static final y f9588U0;

    /* JADX INFO: renamed from: U1, reason: collision with root package name */
    public static final y f9589U1;
    public static final y U2;

    /* JADX INFO: renamed from: U3, reason: collision with root package name */
    public static final y f9590U3;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final y f9591V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public static final y f9592V0;

    /* JADX INFO: renamed from: V1, reason: collision with root package name */
    public static final y f9593V1;

    /* JADX INFO: renamed from: V2, reason: collision with root package name */
    public static final y f9594V2;

    /* JADX INFO: renamed from: V3, reason: collision with root package name */
    public static final y f9595V3;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final y f9596W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public static final y f9597W0;

    /* JADX INFO: renamed from: W1, reason: collision with root package name */
    public static final y f9598W1;

    /* JADX INFO: renamed from: W2, reason: collision with root package name */
    public static final y f9599W2;

    /* JADX INFO: renamed from: W3, reason: collision with root package name */
    public static final y f9600W3;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public static final y f9601X0;

    /* JADX INFO: renamed from: X1, reason: collision with root package name */
    public static final y f9602X1;

    /* JADX INFO: renamed from: X2, reason: collision with root package name */
    public static final y f9603X2;

    /* JADX INFO: renamed from: X3, reason: collision with root package name */
    public static final y f9604X3;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final y f9605Y;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public static final y f9606Y0;

    /* JADX INFO: renamed from: Y1, reason: collision with root package name */
    public static final y f9607Y1;
    public static final y Y2;

    /* JADX INFO: renamed from: Y3, reason: collision with root package name */
    public static final y f9608Y3;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final y f9609Z;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public static final y f9610Z0;

    /* JADX INFO: renamed from: Z1, reason: collision with root package name */
    public static final y f9611Z1;

    /* JADX INFO: renamed from: Z2, reason: collision with root package name */
    public static final y f9612Z2;

    /* JADX INFO: renamed from: Z3, reason: collision with root package name */
    public static final y f9613Z3;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final y f9614a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public static final y f9615a1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    public static final y f9616a2;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    public static final y f9617a3;

    /* JADX INFO: renamed from: a4, reason: collision with root package name */
    public static final y f9618a4;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final y f9619b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public static final y f9620b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public static final y f9621b2;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    public static final y f9622b3;
    public static final y b4;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final y f9623c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public static final y f9624c1;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    public static final y f9625c2;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    public static final y f9626c3;

    /* JADX INFO: renamed from: c4, reason: collision with root package name */
    public static final y f9627c4;
    public static final y d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final y f9628d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static final y f9629d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    public static final y f9630d2;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    public static final y f9631d3;

    /* JADX INFO: renamed from: d4, reason: collision with root package name */
    public static final y f9632d4;
    public static final y e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final y f9633e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public static final y f9634e1;
    public static final y e2;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    public static final y f9635e3;
    public static final y e4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final y f9636f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final y f9637f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public static final y f9638f1;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    public static final y f9639f2;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    public static final y f9640f3;

    /* JADX INFO: renamed from: f4, reason: collision with root package name */
    public static final y f9641f4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final y f9642g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final y f9643g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public static final y f9644g1;
    public static final y g2;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    public static final y f9645g3;

    /* JADX INFO: renamed from: g4, reason: collision with root package name */
    public static final y f9646g4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final y f9647h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final y f9648h0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public static final y f9649h1;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    public static final y f9650h2;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    public static final y f9651h3;

    /* JADX INFO: renamed from: h4, reason: collision with root package name */
    public static final y f9652h4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final y f9653i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final y f9654i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final y f9655i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public static final y f9656i2;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    public static final y f9657i3;

    /* JADX INFO: renamed from: i4, reason: collision with root package name */
    public static final y f9658i4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final y f9659j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final y f9660j0;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public static final y f9661j1;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    public static final y f9662j2;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    public static final y f9663j3;

    /* JADX INFO: renamed from: j4, reason: collision with root package name */
    public static final y f9664j4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final y f9665k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final y f9666k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public static final y f9667k1;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    public static final y f9668k2;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    public static final y f9669k3;

    /* JADX INFO: renamed from: k4, reason: collision with root package name */
    public static final y f9670k4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final y f9671l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final y f9672l0;
    public static final y l1;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    public static final y f9673l2;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    public static final y f9674l3;

    /* JADX INFO: renamed from: l4, reason: collision with root package name */
    public static final y f9675l4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final y f9676m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final y f9677m0;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public static final y f9678m1;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    public static final y f9679m2;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    public static final y f9680m3;
    public static final y m4;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final y f9681n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final y f9682n0;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public static final y f9683n1;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    public static final y f9684n2;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    public static final y f9685n3;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    public static final y f9686n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final y f9687o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final y f9688o0;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public static final y f9689o1;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    public static final y f9690o2;

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    public static final y f9691o3;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    public static final y f9692o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final y f9693p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final y f9694p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final y f9695p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public static final y f9696p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    public static final y f9697p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    public static final y f9698p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final y f9699q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final y f9700q0;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public static final y f9701q1;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    public static final y f9702q2;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    public static final y f9703q3;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    public static final y f9704q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final y f9705r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    @Deprecated
    public static final y f9706r0;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public static final y f9707r1;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    public static final y f9708r2;

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    public static final y f9709r3;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    public static final y f9710r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final y f9711s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final y f9712s0;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public static final y f9713s1;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    public static final y f9714s2;

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    public static final y f9715s3;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    public static final y f9716s4;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final y f9717t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final y f9718t0;
    public static final y t1;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    public static final y f9719t2;

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    public static final y f9720t3;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    public static final y f9721t4;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final y f9722u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final y f9723u0;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public static final y f9724u1;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    public static final y f9725u2;

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    public static final y f9726u3;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    public static final y f9727u4;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final y f9728v0;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public static final y f9729v1;
    public static final y v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    public static final y f9730v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    public static final y f9731v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final y f9732w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final y f9733w0;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public static final y f9734w1;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    public static final y f9735w2;

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    public static final y f9736w3;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    public static final /* synthetic */ y[] f9737w4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final y f9738x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final y f9739x0;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public static final y f9740x1;
    public static final y x2;

    /* JADX INFO: renamed from: x3, reason: collision with root package name */
    public static final y f9741x3;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final y f9742y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final y f9743y0;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public static final y f9744y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    public static final y f9745y2;

    /* JADX INFO: renamed from: y3, reason: collision with root package name */
    public static final y f9746y3;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final y f9747z0;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public static final y f9748z1;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    public static final y f9749z2;

    /* JADX INFO: renamed from: z3, reason: collision with root package name */
    public static final y f9750z3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f9751a;
    public final float[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f9752c;

    static {
        c cVar = c.f9480a;
        float[] fArr = R0.a.f8128a;
        d = new y("A_DOC", 0, cVar, fArr, "lut_aiscene_doc", "lut_aiscene_doc_india", "lut_aiscene_doc_lite", "lut_aiscene_common");
        e = new y("A_FLOWER", 1, cVar, fArr, "lut_aiscene_flower", "lut_aiscene_flower_india", "lut_aiscene_flower_lite", "lut_aiscene_common");
        f9636f = new y("A_FOOD", 2, cVar, fArr, "lut_aiscene_food", "lut_aiscene_food_india", "lut_aiscene_food_lite", "lut_aiscene_common");
        f9642g = new y("A_PPT", 3, cVar, fArr, "lut_aiscene_ppt", "lut_aiscene_ppt_india", "lut_aiscene_ppt_lite", "lut_aiscene_common");
        f9647h = new y("A_SKY", 4, cVar, fArr, "lut_aiscene_sky", "lut_aiscene_sky_india", "lut_aiscene_sky_lite", "lut_aiscene_common");
        f9653i = new y("A_SUNRISE_SUNSET", 5, cVar, fArr, "lut_aiscene_sunrise_sunset", "lut_aiscene_sunrise_sunset_india", "lut_aiscene_sunrise_sunset_lite", "lut_aiscene_sunrise_sunset_lite_ii");
        f9659j = new y("A_CAT", 6, cVar, fArr, "lut_aiscene_cat", "lut_aiscene_cat_india", "lut_aiscene_cat_lite", "lut_aiscene_common");
        f9665k = new y("A_DOG", 7, cVar, fArr, "lut_aiscene_dog", "lut_aiscene_dog_india", "lut_aiscene_dog_lite", "lut_aiscene_common");
        f9671l = new y("A_GREEN_PLANTS", 8, cVar, fArr, "lut_aiscene_green_plants", "lut_aiscene_green_plants_india", "lut_aiscene_green_plants_lite", "lut_aiscene_common");
        f9676m = new y("A_NIGHT", 9, cVar, fArr, "lut_aiscene_night", "lut_aiscene_night_india", "lut_aiscene_night_lite", "lut_aiscene_night_lite_ii");
        f9681n = new y("A_SNOW", 10, cVar, fArr, "lut_aiscene_snow", "lut_aiscene_snow_india", "lut_aiscene_snow_lite", "lut_aiscene_common");
        f9687o = new y("A_SEA", 11, cVar, fArr, "lut_aiscene_sea", "lut_aiscene_sea_india", "lut_aiscene_sea_lite", "lut_aiscene_common");
        f9693p = new y("A_AUTUMN", 12, cVar, fArr, "lut_aiscene_autumn", "lut_aiscene_autumn_india", "lut_aiscene_autumn_lite", "lut_aiscene_common");
        f9699q = new y("A_CANDLELIGHT", 13, cVar, fArr, "lut_aiscene_candlelight", "lut_aiscene_candlelight_india", "lut_aiscene_candlelight_lite", "lut_aiscene_common");
        f9705r = new y("A_CAR", 14, cVar, fArr, "lut_aiscene_car", "lut_aiscene_car_india", "lut_aiscene_car_lite", "lut_aiscene_common");
        f9711s = new y("A_GRASS", 15, cVar, fArr, "lut_aiscene_grass", "lut_aiscene_grass_india", "lut_aiscene_grass_lite", "lut_aiscene_common");
        f9717t = new y("A_MAPLE_LEAVES", 16, cVar, fArr, "lut_aiscene_maple_leaves", "lut_aiscene_maple_leaves_india", "lut_aiscene_maple_leaves_lite", "lut_aiscene_common");
        f9722u = new y("A_SUCCULENT", 17, cVar, fArr, "lut_aiscene_succulent", "lut_aiscene_succulent_india", "lut_aiscene_succulent_lite", "lut_aiscene_common");
        f9732w = new y("A_BUILDING", 18, cVar, fArr, "lut_aiscene_building", "lut_aiscene_building_india", "lut_aiscene_building_lite", "lut_aiscene_common");
        f9738x = new y("A_CITY", 19, cVar, fArr, "lut_aiscene_city", "lut_aiscene_city_india", "lut_aiscene_city_lite", "lut_aiscene_common");
        f9742y = new y("A_CLOUD", 20, cVar, fArr, "lut_aiscene_cloud", "lut_aiscene_cloud_india", "lut_aiscene_cloud_lite", "lut_aiscene_common");
        f9591V = new y("A_OVERCAST", 21, cVar, fArr, "lut_aiscene_overcast", "lut_aiscene_overcast_india", "lut_aiscene_overcast_lite", "lut_aiscene_common");
        f9596W = new y("A_BACKLIGHT", 22, cVar, fArr, "lut_aiscene_backlight", "lut_aiscene_backlight_india", "lut_aiscene_human_lite", "lut_aiscene_common");
        f9605Y = new y("A_SILHOUETTE", 23, cVar, fArr, "lut_aiscene_silhouette", "lut_aiscene_silhouette_india", "lut_aiscene_silhouette", "lut_aiscene_common");
        f9609Z = new y("A_HUMAN", 24, cVar, fArr, "lut_aiscene_human", "lut_aiscene_human_india", "lut_aiscene_human_lite", "lut_aiscene_common");
        f9614a0 = new y("A_JEWELRY", 25, cVar, fArr, "lut_aiscene_jewelry", "lut_aiscene_jewelry_india", "lut_aiscene_jewelry_lite", "lut_aiscene_common");
        f9619b0 = new y("A_BUDDHA", 26, cVar, fArr, "lut_aiscene_buddha", "lut_aiscene_buddha_india", "lut_aiscene_buddha_lite", "lut_aiscene_common");
        f9623c0 = new y("A_COW", 27, cVar, fArr, "lut_aiscene_cow", "lut_aiscene_cow_india", "lut_aiscene_cow_lite", "lut_aiscene_common");
        f9628d0 = new y("A_CURRY", 28, cVar, fArr, "lut_aiscene_curry", "lut_aiscene_curry_india", "lut_aiscene_curry_lite", "lut_aiscene_common");
        f9633e0 = new y("A_MOTORBIKE", 29, cVar, fArr, "lut_aiscene_motorbike", "lut_aiscene_motorbike_india", "lut_aiscene_motorbike_lite", "lut_aiscene_common");
        f9637f0 = new y("A_TEMPLE", 30, cVar, fArr, "lut_aiscene_temple", "lut_aiscene_temple_india", "lut_aiscene_temple_lite", "lut_aiscene_common");
        f9643g0 = new y("A_BEACH", 31, cVar, fArr, "lut_aiscene_beach", "lut_aiscene_beach_india", "lut_aiscene_beach_lite", "lut_aiscene_common");
        f9648h0 = new y("A_DIVING", 32, cVar, fArr, "lut_aiscene_diving", "lut_aiscene_diving_india", "lut_aiscene_diving_lite", "lut_aiscene_common");
        f9654i0 = new y("A_COMMON", 33, cVar, fArr, "lut_aiscene_common", "lut_aiscene_common", "lut_aiscene_common", "lut_aiscene_common");
        c cVar2 = c.e;
        f9660j0 = new y("L_NATURE", 34, cVar2, fArr, "lut_lighting_nature");
        f9666k0 = new y("L_STAGE", 35, cVar2, fArr, "lut_lighting_stage");
        f9672l0 = new y("L_MOVIE", 36, cVar2, fArr, "lut_lighting_movie");
        f9677m0 = new y("L_RAINBOW", 37, cVar2, fArr, "lut_lighting_rainbow");
        f9682n0 = new y("L_SHUTTER", 38, cVar2, fArr, "lut_lighting_shutter");
        f9688o0 = new y("L_DOT", 39, cVar2, fArr, "lut_lighting_dot");
        f9694p0 = new y("L_LEAF", 40, cVar2, fArr, "lut_lighting_leaf");
        f9700q0 = new y("L_HOLI", 41, cVar2, fArr, "lut_lighting_holi");
        f9706r0 = new y("L_2_NEON", 42, cVar2, fArr, "lut_lighting_2_neon");
        f9712s0 = new y("L_2_PHANTOM", 43, cVar2, fArr, "lut_lighting_2_phantom");
        f9718t0 = new y("L_2_NOSTALGIA", 44, cVar2, fArr, "lut_lighting_2_nostalgia");
        f9723u0 = new y("L_2_RAINBOW", 45, cVar2, fArr, "lut_lighting_2_rainbow");
        f9728v0 = new y("L_2_LANSHAN", 46, cVar2, fArr, "lut_lighting_2_lanshan");
        f9733w0 = new y("L_2_DAZZLING", 47, cVar2, fArr, "lut_lighting_2_dazzling");
        f9739x0 = new y("L_2_GORGEOUS", 48, cVar2, fArr, "lut_lighting_2_gorgeous");
        f9743y0 = new y("L_2_BRIGHT_RED", 49, cVar2, fArr, "lut_lighting_2_bright_red");
        f9747z0 = new y("L_2_DREAMLAND", 50, cVar2, fArr, "lut_lighting_2_dreamland");
        c cVar3 = c.b;
        f9510A0 = new y("L_BRIGHT", 51, cVar3, fArr, "lut_normal_bright");
        f9514B0 = new y("L_NATURAL", 52, cVar3, fArr, "lut_normal_natural");
        f9518C0 = new y("L_DARK", 53, cVar3, fArr, "lut_normal_dark");
        f9522D0 = new y("L_DARK_HIGH", 54, cVar3, fArr, "lut_normal_dark_high");
        f9526E0 = new y("L_BROWN", 55, cVar3, fArr, "lut_normal_brown");
        f9530F0 = new y("L_BLUE", 56, cVar3, fArr, "lut_normal_blue");
        f9534G0 = new y("N_FLOWER_DREAM", 57, cVar3, fArr, "lut_normal_flower_dream");
        f9538H0 = new y("N_WARM_BLUE", 58, cVar3, fArr, "lut_normal_warm_blue");
        f9542I0 = new y("N_FOREST_GREEN", 59, cVar3, fArr, "lut_normal_forest_green");
        f9545J0 = new y("N_NEGATIVE_FILM", 60, cVar3, fArr, "lut_normal_negative_film");
        f9549K0 = new y("N_DISTINCT", 61, cVar3, fArr, "lut_normal_distinct");
        f9552L0 = new y("N_ORIGINAL", 62, cVar3, fArr, "lut_normal_original");
        f9556M0 = new y("N_HOLIDAY", 63, cVar3, fArr, "lut_normal_holiday");
        f9560N0 = new y("N_OXYGEN", 64, cVar3, fArr, "lut_normal_oxygen");
        f9564O0 = new y("N_MINT", 65, cVar3, fArr, "lut_normal_mint");
        f9568P0 = new y("N_COLD_WHITE", 66, cVar3, fArr, "lut_normal_cold_white");
        f9572Q0 = new y("N_SHALLOTS", 67, cVar3, fArr, "lut_normal_shallots");
        f9576R0 = new y("N_PINK_ORANGE", 68, cVar3, fArr, "lut_normal_pink_orange");
        f9580S0 = new y("N_LIVELY", 69, cVar3, fArr, "lut_normal_lively");
        f9584T0 = new y("N_DELICACY", 70, cVar3, fArr, "lut_normal_delicacy");
        f9588U0 = new y("N_FILM", 71, cVar3, fArr, "lut_normal_film");
        f9592V0 = new y("N_JAPANESE", 72, cVar3, fArr, "lut_normal_japanese");
        f9597W0 = new y("N_NATURE", 73, cVar3, fArr, "lut_normal_nature");
        f9601X0 = new y("N_PINK", 74, cVar3, fArr, "lut_normal_pink");
        f9606Y0 = new y("N_LILT", 75, cVar3, fArr, "lut_normal_lilt");
        f9610Z0 = new y("N_BLACKGOLD", 76, cVar3, fArr, "lut_normal_blackgold");
        f9615a1 = new y("N_WHITEANDBLACK", 77, cVar3, fArr, "lut_normal_whiteandblack");
        f9620b1 = new y("N_CLASSIC", 78, cVar3, fArr, "lut_normal_classic");
        f9624c1 = new y("N_600_F", 79, cVar3, new float[]{0.4f, 0.27f, 0.4f, 0.3f, 0.5f, 0.4f}, "lut_normal_600_f");
        f9629d1 = new y("N_BF_70", 80, cVar3, new float[]{0.4f, 0.27f, 0.4f, 0.3f, 0.3f, 0.4f}, "lut_normal_bf_70");
        f9634e1 = new y("N_R_600", 81, cVar3, fArr, "lut_normal_r_600");
        f9638f1 = new y("N_P_100F", 82, cVar3, fArr, "lut_normal_p_100f");
        f9644g1 = new y("N_F_50", 83, cVar3, fArr, "lut_normal_f_50");
        f9649h1 = new y("N_KC_64", 84, cVar3, fArr, "lut_normal_c_64");
        f9655i1 = new y("N_V_250", 85, cVar3, fArr, "lut_normal_v_5207");
        f9661j1 = new y("N_H_400", 86, cVar3, fArr, "lut_normal_h_400");
        f9667k1 = new y("N_KP_160", 87, cVar3, fArr, "lut_normal_p_160nc");
        l1 = new y("N_FC_400", 88, cVar3, fArr, "lut_normal_p_400h");
        f9678m1 = new y("N_C_50D", 89, cVar3, fArr, "lut_normal_c_50d");
        f9683n1 = new y("N_KG_200", 90, cVar3, fArr, "lut_normal_g_200");
        f9689o1 = new y("N_NEUTRAL", 91, cVar3, fArr, "lut_normal_neutral");
        f9695p1 = new y("N_SOFT", 92, cVar3, fArr, "lut_normal_soft");
        f9701q1 = new y("N_WHITENING", 93, cVar3, fArr, "lut_normal_whitening");
        f9707r1 = new y("N_BRIGHT_SHINING", 94, cVar3, fArr, "lut_normal_brightshining");
        f9713s1 = new y("N_FRESHNESS", 95, cVar3, fArr, "lut_normal_freshness");
        t1 = new y("N_CLEARNESS", 96, cVar3, fArr, "lut_normal_clearness");
        f9724u1 = new y("L_LOG_709", 97, cVar3, fArr, "lut_log_709");
        c cVar4 = c.f9484h;
        f9729v1 = new y("N_TONE_MINUS", 98, cVar4, fArr, "lut_n_tone_minus");
        f9734w1 = new y("N_TONE_PLUS", 99, cVar4, fArr, "lut_n_tone_plus");
        c cVar5 = c.f9485i;
        f9740x1 = new y("N_VIBRANCE_MINUS", 100, cVar5, fArr, "lut_n_vibrance_minus");
        f9744y1 = new y("N_VIBRANCE_PLUS", 101, cVar5, fArr, "lut_n_vibrance_plus");
        f9748z1 = new y("N_DOLBY", 102, cVar3, fArr, "lut_normal_dolby");
        f9511A1 = new y("N_DOLBY_BRIGHTNESS", 103, cVar3, fArr, "lut_normal_dolby_brightness");
        c cVar6 = c.d;
        f9515B1 = new y("M_NUDE_MAKEUP", 104, cVar6, fArr, "lut_makeup_nude");
        f9519C1 = new y("M_SWEET_MAKEUP", 105, cVar6, fArr, "lut_makeup_sweet");
        f9523D1 = new y("M_COOL_MAKEUP", 106, cVar6, fArr, "lut_makeup_cool");
        f9527E1 = new y("M_NEUTRAL_MAKEUP", 107, cVar6, fArr, "lut_makeup_neutral");
        f9531F1 = new y("M_HARDLINE_MAKEUP", 108, cVar6, fArr, "lut_makeup_hardline");
        f9535G1 = new y("M_SOFT_MAKEUP", 109, cVar6, fArr, "lut_makeup_soft");
        c cVar7 = c.f9482f;
        f9539H1 = new y("V_SUMMER_DAY", 110, cVar7, fArr, "lut_video_summer_day");
        I1 = new y("V_FANTASY", 111, cVar7, fArr, "lut_video_fantasy");
        f9546J1 = new y("V_MEET", 112, cVar7, fArr, "lut_video_meet");
        f9550K1 = new y("V_WIND_SING", 113, cVar7, fArr, "lut_video_wind_sing");
        f9553L1 = new y("V_LOST", 114, cVar7, fArr, "lut_video_lost");
        f9557M1 = new y("V_CENTRAL", 115, cVar7, fArr, "lut_video_central");
        f9561N1 = new y("V_NORTHERN_EUROPE", 116, cVar7, fArr, "lut_video_northern_europe");
        f9565O1 = new y("V_ROME", 117, cVar7, fArr, "lut_video_rome");
        f9569P1 = new y("V_BLACKGOLD", 118, cVar7, fArr, "lut_video_blackgold");
        f9573Q1 = new y("V_ORANGE", 119, cVar7, fArr, "lut_video_orange");
        f9577R1 = new y("V_CYBERPINK", 120, cVar7, fArr, "lut_video_cyberpink");
        f9581S1 = new y("V_BLACKICE", 121, cVar7, fArr, "lut_video_blackice");
        c cVar8 = c.f9481c;
        f9585T1 = new y("BI_600_F", 122, cVar8, new float[]{0.4f, 0.27f, 0.4f, 0.3f, 0.5f, 0.4f}, "lut_normal_600_f");
        f9589U1 = new y("BI_BF_70", 123, cVar8, new float[]{0.4f, 0.27f, 0.4f, 0.3f, 0.3f, 0.4f}, "lut_normal_bf_70");
        f9593V1 = new y("BI_R_600", 124, cVar8, fArr, "lut_normal_r_600");
        f9598W1 = new y("BI_P_100F", 125, cVar8, fArr, "lut_normal_p_100f");
        f9602X1 = new y("BI_F_50", 126, cVar8, fArr, "lut_normal_f_50");
        f9607Y1 = new y("L_BI_BRIGHT", 127, cVar8, fArr, "lut_normal_bright");
        f9611Z1 = new y("L_BI_NATURAL", 128, cVar8, fArr, "lut_normal_natural");
        f9616a2 = new y("L_BI_DARK", 129, cVar8, fArr, "lut_normal_dark");
        f9621b2 = new y("L_BI_DARK_HIGH", 130, cVar8, fArr, "lut_normal_dark_high");
        f9625c2 = new y("L_BI_BROWN", 131, cVar8, fArr, "lut_normal_brown");
        f9630d2 = new y("L_BI_BLUE", 132, cVar8, fArr, "lut_normal_blue");
        e2 = new y("BI_KC_64", 133, cVar8, fArr, "lut_normal_c_64");
        f9639f2 = new y("BI_V_250", 134, cVar8, fArr, "lut_normal_v_5207");
        g2 = new y("BI_H_400", 135, cVar8, fArr, "lut_normal_h_400");
        f9650h2 = new y("BI_KP_160", 136, cVar8, fArr, "lut_normal_p_160nc");
        f9656i2 = new y("BI_FC_400", 137, cVar8, fArr, "lut_normal_p_400h");
        f9662j2 = new y("BI_C_50D", 138, cVar8, fArr, "lut_normal_c_50d");
        f9668k2 = new y("BI_KG_200", 139, cVar8, fArr, "lut_normal_g_200");
        f9673l2 = new y("BI_SUNNY", 140, cVar8, fArr, "lut_beauty_india_sunny");
        f9679m2 = new y("BI_PINK", 141, cVar8, fArr, "lut_beauty_india_pink");
        f9684n2 = new y("BI_STRONG", 142, cVar8, fArr, "lut_beauty_india_strong");
        f9690o2 = new y("BI_M_DUSK", 143, cVar8, fArr, "lut_beauty_india_dusk");
        f9696p2 = new y("BI_M_TEA", 144, cVar8, fArr, "lut_beauty_india_tea");
        c cVar9 = c.f9483g;
        f9702q2 = new y("C_COMMON", 145, cVar9, fArr, "lut_cvstyle_common");
        f9708r2 = new y("C_FOOD", 146, cVar9, fArr, "lut_cvstyle_food");
        f9714s2 = new y("C_HUMAN", 147, cVar9, fArr, "lut_cvstyle_human");
        f9719t2 = new y("C_NIGHT", 148, cVar9, fArr, "lut_cvstyle_night");
        f9725u2 = new y("C_PLANTS", 149, cVar9, fArr, "lut_cvstyle_plants");
        v2 = new y("C_SUNRISE_SUNSET", 150, cVar9, fArr, "lut_cvstyle_sunrise_sunset");
        f9735w2 = new y("C_COMMON_L18", 151, cVar9, fArr, "lut_cvstyle_zizhan_common");
        x2 = new y("C_FOOD_L18", 152, cVar9, fArr, "lut_cvstyle_zizhan_food");
        f9745y2 = new y("C_HUMAN_L18", 153, cVar9, fArr, "lut_cvstyle_zizhan_human");
        f9749z2 = new y("C_NIGHT_L18", 154, cVar9, fArr, "lut_cvstyle_zizhan_night");
        f9512A2 = new y("C_PLANTS_L18", 155, cVar9, fArr, "lut_cvstyle_zizhan_plants");
        f9516B2 = new y("C_SUNRISE_SUNSET_L18", 156, cVar9, fArr, "lut_cvstyle_zizhan_sunrise_sunset");
        f9520C2 = new y("C_COMMON_M3", 157, cVar9, fArr, "lut_cvstyle_fuxi_common");
        f9524D2 = new y("C_FOOD_M3", 158, cVar9, fArr, "lut_cvstyle_fuxi_food");
        f9528E2 = new y("C_HUMAN_M3", 159, cVar9, fArr, "lut_cvstyle_fuxi_human");
        f9532F2 = new y("C_NIGHT_M3", 160, cVar9, fArr, "lut_cvstyle_fuxi_night");
        f9536G2 = new y("C_PLANTS_M3", 161, cVar9, fArr, "lut_cvstyle_fuxi_plants");
        f9540H2 = new y("C_SUNRISE_SUNSET_M3", 162, cVar9, fArr, "lut_cvstyle_fuxi_sunrise_sunset");
        c cVar10 = c.f9486j;
        f9543I2 = new y("P_HIGH_CONTRAST", 163, cVar10, fArr, "lut_portrait_style_high_contrast");
        f9547J2 = new y("P_HIGH_TEXTURE", 164, cVar10, fArr, "lut_portrait_style_high_texture");
        f9551K2 = new y("P_BLACK_WHITE", 165, cVar10, fArr, "lut_portrait_style_black_white");
        c cVar11 = c.f9487k;
        f9554L2 = new y("STAR_ORIGINAL", 166, cVar11, fArr, "lut_portrait_star_original");
        f9558M2 = new y("STAR_FILM", 167, cVar11, fArr, "lut_portrait_star_film");
        f9562N2 = new y("STAR_CLEAR", 168, cVar11, fArr, "lut_portrait_star_clear");
        f9566O2 = new y("STAR_SOFT", 169, cVar11, fArr, "lut_portrait_star_soft");
        f9570P2 = new y("STAR_MOVIE", 170, cVar11, fArr, "lut_portrait_star_movie");
        f9574Q2 = new y("STAR_DREAM", 171, cVar11, fArr, "lut_portrait_star_dream");
        f9578R2 = new y("STAR_LIGHT", 172, cVar11, fArr, "lut_portrait_star_light");
        f9582S2 = new y("STAR_PRINCESSES", 173, cVar11, fArr, "lut_portrait_star_princesses");
        f9586T2 = new y("STAR_QUEEN", 174, cVar11, fArr, "lut_portrait_star_queen");
        U2 = new y("STAR_COMIC", 175, cVar11, fArr, "lut_portrait_star_comic");
        f9594V2 = new y("STAR_LIGHTING", 176, cVar11, fArr, "lut_portrait_star_lighting");
        f9599W2 = new y("VIDEO_FR500", 177, cVar7, fArr, "");
        f9603X2 = new y("VIDEO_FE250", 178, cVar7, fArr, "");
        Y2 = new y("VIDEO_LITERATURE_ART", 179, cVar7, fArr, "");
        f9612Z2 = new y("VIDEO_AZURE_NIGHT", 180, cVar7, fArr, "");
        f9617a3 = new y("VIDEO_ORANGE_HONEY", 181, cVar7, fArr, "");
        f9622b3 = new y("VIDEO_FILM", 182, cVar7, fArr, "");
        f9626c3 = new y("VIDEO_ROMANCE", 183, cVar7, fArr, "");
        f9631d3 = new y("VIDEO_ANCIENT_CLASSICAL", 184, cVar7, fArr, "");
        f9635e3 = new y("VIDEO_BBP", 185, cVar7, fArr, "");
        f9640f3 = new y("VIDEO_MYSTERIOUS", 186, cVar7, fArr, "");
        f9645g3 = new y("VIDEO_GREEN_ORANGE", 187, cVar7, fArr, "");
        f9651h3 = new y("VIDEO_LATIN", 188, cVar7, fArr, "");
        f9657i3 = new y("VIDEO_STRANGE", 189, cVar7, fArr, "");
        f9663j3 = new y("VIDEO_SUMMER_DAY", 190, cVar7, fArr, "lut_normal_summer");
        f9669k3 = new y("VIDEO_NEUTRAL", 191, cVar7, fArr, "lut_normal_neutral");
        f9674l3 = new y("VIDEO_SOFT", 192, cVar7, fArr, "lut_normal_soft");
        f9680m3 = new y("VIDEO_WHITENING", 193, cVar7, fArr, "lut_normal_whitening");
        f9685n3 = new y("VIDEO_BRIGHT", 194, cVar7, fArr, "lut_normal_brightshining");
        f9691o3 = new y("VIDEO_FRESHNESS", 195, cVar7, fArr, "lut_normal_freshness");
        f9697p3 = new y("VIDEO_DISTINCT", 196, cVar7, fArr, "lut_normal_clearness");
        f9703q3 = new y("VIDEO_KC_64", 197, cVar7, fArr, "lut_normal_c_64");
        f9709r3 = new y("VIDEO_V_250", 198, cVar7, fArr, "lut_normal_v_5207");
        f9715s3 = new y("VIDEO_H_400", 199, cVar7, fArr, "lut_normal_h_400");
        f9720t3 = new y("VIDEO_COLD_WHITE", 200, cVar7, fArr, "lut_normal_cold_white");
        f9726u3 = new y("VIDEO_ORIGINAL", 201, cVar7, fArr, "lut_normal_original");
        f9730v3 = new y("VIDEO_CLASSICAL", 202, cVar7, fArr, "lut_normal_classic");
        f9736w3 = new y("VIDEO_L_BRIGHT", 203, cVar7, fArr, "lut_normal_bright");
        f9741x3 = new y("VIDEO_L_NATURAL", 204, cVar7, fArr, "lut_normal_natural");
        f9746y3 = new y("VIDEO_L_DARK", MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, cVar7, fArr, "lut_normal_dark");
        f9750z3 = new y("VIDEO_L_DARK_HIGH", 206, cVar7, fArr, "lut_normal_dark_high");
        f9513A3 = new y("VIDEO_L_BROWN", MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD, cVar7, fArr, "lut_normal_brown");
        f9517B3 = new y("VIDEO_L_BLUE", 208, cVar7, fArr, "lut_normal_blue");
        f9521C3 = new y("VIDEO_WONDERFUL", 209, cVar7, fArr, "");
        f9525D3 = new y("VIDEO_MEET_ACCIDENTALLY", 210, cVar7, fArr, "");
        f9529E3 = new y("VIDEO_WIND_CHANT", 211, cVar7, fArr, "");
        f9533F3 = new y("VIDEO_BLACK_GOLD", 212, cVar7, fArr, "");
        f9537G3 = new y("VIDEO_LOST", 213, cVar7, fArr, "");
        f9541H3 = new y("VIDEO_MIDDLE_RING", 214, cVar7, fArr, "");
        f9544I3 = new y("VIDEO_NORDIC", 215, cVar7, fArr, "");
        f9548J3 = new y("VIDEO_CYBERPUNK", 216, cVar7, fArr, "");
        K3 = new y("VIDEO_BLACK_ICE", 217, cVar7, fArr, "");
        f9555L3 = new y("VIDEO_ROMAN", 218, cVar7, fArr, "");
        f9559M3 = new y("SOFT_LIGHT_RING_1_1", 219, cVar3, fArr, "lut_soft_light_ring_1_1");
        f9563N3 = new y("SOFT_LIGHT_RING_4_3", 220, cVar3, fArr, "lut_soft_light_ring_4_3");
        f9567O3 = new y("SOFT_LIGHT_RING_16_9", 221, cVar3, fArr, "lut_soft_light_ring_16_9");
        f9571P3 = new y("SOFT_LIGHT_RING_FULL", 222, cVar3, fArr, "lut_soft_light_ring_full");
        c cVar12 = c.f9488l;
        f9575Q3 = new y("LUT_EFFECT_RH", 223, cVar12, fArr, "lut_effect_rh");
        f9579R3 = new y("LUT_EFFECT_RL", 224, cVar12, fArr, "lut_effect_rl");
        f9583S3 = new y("LUT_EFFECT_TC", 225, cVar12, fArr, "lut_effect_tc");
        f9587T3 = new y("LUT_EFFECT_TBW", 226, cVar12, fArr, "lut_effect_tbw");
        f9590U3 = new y("LUT_EFFECT_FBLD", 227, cVar12, fArr, "lut_effect_fbld");
        f9595V3 = new y("LUT_EFFECT_LTG", 228, cVar12, fArr, "lut_effect_ltg");
        f9600W3 = new y("LUT_EFFECT_DB", 229, cVar12, fArr, "lut_effect_db");
        f9604X3 = new y("LUT_CC", 230, cVar3, new float[]{1.4f, 1.0f, 0.2f, 1.0f, 0.4f, 0.4f}, "lut_cc");
        f9608Y3 = new y("LUT_NC", 231, cVar3, new float[]{1.4f, 1.0f, 0.2f, 1.0f, 0.4f, 0.4f}, "lut_nc");
        f9613Z3 = new y("STAR_BROWN", 232, cVar11, fArr, "lut_portrait_star_brown");
        f9618a4 = new y("STAR_GRACE", UnknownRecord.BITMAP_00E9, cVar11, fArr, "lut_portrait_star_grace");
        b4 = new y("STAR_PINK", 234, cVar11, fArr, "lut_portrait_star_pink");
        f9627c4 = new y("STAR_WARM", 235, cVar11, fArr, "lut_portrait_star_warm");
        f9632d4 = new y("STAR_COOL", 236, cVar11, fArr, "lut_portrait_star_cool");
        e4 = new y("N_DEBUG", 237, cVar3, fArr, "lut_debug_blank_lut");
        f9641f4 = new y("C_COMMON_O8", 238, cVar9, fArr, "lut_cvstyle_bixi_common");
        f9646g4 = new y("C_FOOD_O8", UnknownRecord.PHONETICPR_00EF, cVar9, fArr, "lut_cvstyle_bixi_food");
        f9652h4 = new y("C_HUMAN_O8", PsExtractor.VIDEO_STREAM_MASK, cVar9, fArr, "lut_cvstyle_bixi_human");
        f9658i4 = new y("C_NIGHT_O8", 241, cVar9, fArr, "lut_cvstyle_bixi_night");
        f9664j4 = new y("C_PLANTS_O8", 242, cVar9, fArr, "lut_cvstyle_bixi_plants");
        f9670k4 = new y("C_SUNRISE_SUNSET_O8", 243, cVar9, fArr, "lut_cvstyle_bixi_sunrise_sunset");
        f9675l4 = new y("N_HIGH_DYNAMIC_COLOR_REPRODUCTION_FLOWER", IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, cVar3, fArr, "lut_high_dynamic_color_reproduction_flower");
        m4 = new y("L_LOG_FILM_1", 245, cVar3, fArr, "lut_log_film_1");
        f9686n4 = new y("L_LOG_FILM_2", 246, cVar3, fArr, "lut_log_film_2");
        f9692o4 = new y("L_LOG_FILM_3", 247, cVar3, fArr, "lut_log_film_3");
        f9698p4 = new y("LC_CHR", 248, cVar3, fArr, "lut_l_chr");
        f9704q4 = new y("LC_CLS", 249, cVar3, fArr, "lut_l_cls");
        f9710r4 = new y("LC_CNT", ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, cVar3, fArr, "lut_l_cnt");
        f9716s4 = new y("LC_ETN", 251, cVar3, fArr, "lut_l_etn");
        f9721t4 = new y("LC_BRS", 252, cVar3, fArr, "lut_l_brs");
        f9727u4 = new y("LC_TEL", FragmentTopAlert.FRAGMENT_INFO, cVar3, fArr, "lut_l_tel");
        f9731v4 = new y("LC_IA", 254, cVar3, fArr, "lut_l_ia");
        f9737w4 = a();
    }

    public y(String str, int i10, c cVar, float[] fArr, String... strArr) {
        this.f9751a = cVar;
        this.b = fArr;
        this.f9752c = strArr;
    }

    public static /* synthetic */ y[] a() {
        return new y[]{d, e, f9636f, f9642g, f9647h, f9653i, f9659j, f9665k, f9671l, f9676m, f9681n, f9687o, f9693p, f9699q, f9705r, f9711s, f9717t, f9722u, f9732w, f9738x, f9742y, f9591V, f9596W, f9605Y, f9609Z, f9614a0, f9619b0, f9623c0, f9628d0, f9633e0, f9637f0, f9643g0, f9648h0, f9654i0, f9660j0, f9666k0, f9672l0, f9677m0, f9682n0, f9688o0, f9694p0, f9700q0, f9706r0, f9712s0, f9718t0, f9723u0, f9728v0, f9733w0, f9739x0, f9743y0, f9747z0, f9510A0, f9514B0, f9518C0, f9522D0, f9526E0, f9530F0, f9534G0, f9538H0, f9542I0, f9545J0, f9549K0, f9552L0, f9556M0, f9560N0, f9564O0, f9568P0, f9572Q0, f9576R0, f9580S0, f9584T0, f9588U0, f9592V0, f9597W0, f9601X0, f9606Y0, f9610Z0, f9615a1, f9620b1, f9624c1, f9629d1, f9634e1, f9638f1, f9644g1, f9649h1, f9655i1, f9661j1, f9667k1, l1, f9678m1, f9683n1, f9689o1, f9695p1, f9701q1, f9707r1, f9713s1, t1, f9724u1, f9729v1, f9734w1, f9740x1, f9744y1, f9748z1, f9511A1, f9515B1, f9519C1, f9523D1, f9527E1, f9531F1, f9535G1, f9539H1, I1, f9546J1, f9550K1, f9553L1, f9557M1, f9561N1, f9565O1, f9569P1, f9573Q1, f9577R1, f9581S1, f9585T1, f9589U1, f9593V1, f9598W1, f9602X1, f9607Y1, f9611Z1, f9616a2, f9621b2, f9625c2, f9630d2, e2, f9639f2, g2, f9650h2, f9656i2, f9662j2, f9668k2, f9673l2, f9679m2, f9684n2, f9690o2, f9696p2, f9702q2, f9708r2, f9714s2, f9719t2, f9725u2, v2, f9735w2, x2, f9745y2, f9749z2, f9512A2, f9516B2, f9520C2, f9524D2, f9528E2, f9532F2, f9536G2, f9540H2, f9543I2, f9547J2, f9551K2, f9554L2, f9558M2, f9562N2, f9566O2, f9570P2, f9574Q2, f9578R2, f9582S2, f9586T2, U2, f9594V2, f9599W2, f9603X2, Y2, f9612Z2, f9617a3, f9622b3, f9626c3, f9631d3, f9635e3, f9640f3, f9645g3, f9651h3, f9657i3, f9663j3, f9669k3, f9674l3, f9680m3, f9685n3, f9691o3, f9697p3, f9703q3, f9709r3, f9715s3, f9720t3, f9726u3, f9730v3, f9736w3, f9741x3, f9746y3, f9750z3, f9513A3, f9517B3, f9521C3, f9525D3, f9529E3, f9533F3, f9537G3, f9541H3, f9544I3, f9548J3, K3, f9555L3, f9559M3, f9563N3, f9567O3, f9571P3, f9575Q3, f9579R3, f9583S3, f9587T3, f9590U3, f9595V3, f9600W3, f9604X3, f9608Y3, f9613Z3, f9618a4, b4, f9627c4, f9632d4, e4, f9641f4, f9646g4, f9652h4, f9658i4, f9664j4, f9670k4, f9675l4, m4, f9686n4, f9692o4, f9698p4, f9704q4, f9710r4, f9716s4, f9721t4, f9727u4, f9731v4};
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) f9737w4.clone();
    }

    @JacocoIgnore(ignore = false, key = "isSupportRenderEngineV2", type = 0)
    public final boolean b(int i10) {
        String[] strArr;
        String str;
        String str2;
        if (this.f9751a == c.f9480a && (strArr = this.f9752c) != null) {
            return i10 == 1 ? (strArr.length < 3 || (str2 = strArr[2]) == null || str2.length() == 0) ? false : true : i10 == 2 && strArr.length >= 4 && (str = strArr[3]) != null && str.length() != 0;
        }
        return false;
    }
}
