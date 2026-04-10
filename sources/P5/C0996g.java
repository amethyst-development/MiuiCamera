package P5;

import A.B2;
import A.C0561g;
import A.C0565g3;
import A.C0627t1;
import A.C0644w3;
import A3.C0737w0;
import A3.H2;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.HighSpeedVideoConfiguration;
import android.hardware.camera2.params.ReprocessFormatsMap;
import android.hardware.camera2.params.StreamConfiguration;
import android.hardware.camera2.params.StreamConfigurationDuration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogP;
import com.android.camera.log.LogUtil;
import com.android.camera2.compat.MiCameraCompat;
import com.google.android.exoplayer2.PlaybackException;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import d6.C2215h;
import e6.C2260d;
import hc.C2698a;
import j6.C2796a;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import w7.C3593b;
import w7.C3594c;
import w9.C3596a;

/* JADX INFO: renamed from: P5.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0996g {

    /* JADX INFO: renamed from: S6, reason: collision with root package name */
    public static final a f7052S6;

    /* JADX INFO: renamed from: T6, reason: collision with root package name */
    public static int f7053T6;

    /* JADX INFO: renamed from: U6, reason: collision with root package name */
    public static Integer f7054U6;

    /* JADX INFO: renamed from: B6, reason: collision with root package name */
    public float[][] f7070B6;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public Integer f7072C0;

    /* JADX INFO: renamed from: F5, reason: collision with root package name */
    public int[] f7101F5;

    /* JADX INFO: renamed from: K2, reason: collision with root package name */
    public ArrayList f7137K2;

    /* JADX INFO: renamed from: L2, reason: collision with root package name */
    public ArrayList f7143L2;

    /* JADX INFO: renamed from: M2, reason: collision with root package name */
    public Integer[] f7151M2;

    /* JADX INFO: renamed from: O5, reason: collision with root package name */
    public Integer[] f7167O5;

    /* JADX INFO: renamed from: P1, reason: collision with root package name */
    public Integer f7171P1;

    /* JADX INFO: renamed from: Q1, reason: collision with root package name */
    public Integer f7179Q1;

    /* JADX INFO: renamed from: R1, reason: collision with root package name */
    public Boolean f7187R1;

    /* JADX INFO: renamed from: S1, reason: collision with root package name */
    public Boolean f7195S1;

    /* JADX INFO: renamed from: T1, reason: collision with root package name */
    public Boolean f7202T1;

    /* JADX INFO: renamed from: U1, reason: collision with root package name */
    public Boolean f7209U1;

    /* JADX INFO: renamed from: V1, reason: collision with root package name */
    public Boolean f7214V1;

    /* JADX INFO: renamed from: V4, reason: collision with root package name */
    public Integer f7217V4;

    /* JADX INFO: renamed from: W1, reason: collision with root package name */
    public Boolean f7221W1;

    /* JADX INFO: renamed from: W3, reason: collision with root package name */
    public Boolean f7223W3;

    /* JADX INFO: renamed from: W4, reason: collision with root package name */
    public Float f7224W4;

    /* JADX INFO: renamed from: X1, reason: collision with root package name */
    public Integer f7228X1;

    /* JADX INFO: renamed from: X5, reason: collision with root package name */
    public e6.q[] f7232X5;

    /* JADX INFO: renamed from: Y1, reason: collision with root package name */
    public Boolean f7235Y1;
    public Boolean Y4;

    /* JADX INFO: renamed from: Y5, reason: collision with root package name */
    public e6.r[] f7237Y5;

    /* JADX INFO: renamed from: Z1, reason: collision with root package name */
    public Boolean f7240Z1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    public Boolean f7248a2;
    public int b;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public Boolean f7255b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SparseArray<StreamConfigurationMap> f7259c;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public Integer f7261c1;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    public ArrayList f7262c2;
    public final CameraCharacteristics d;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    public Integer f7268d2;
    public final int e;
    public Byte e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet<String> f7278f;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    public Boolean f7281f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashSet<String> f7286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap<String, List<Size>> f7293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f7301i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f7309j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f7317k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Integer f7325l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Integer f7332m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public ArrayList f7333m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Integer f7339n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Integer f7346o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Integer f7354p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Integer f7362q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Integer f7370r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Integer f7378s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Integer f7386t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Integer f7393u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Integer f7401v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public e6.y f7408w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7245a = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Integer f7415x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Float f7421y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Float f7429z = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Boolean f7055A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Rect f7063B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public float[] f7071C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public float[] f7079D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public byte[] f7087E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public byte[] f7095F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public Range<Integer> f7103G = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Range<Integer> f7111H = null;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public Integer f7119I = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public Integer f7126J = null;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public Integer f7134K = null;
    public Boolean L = null;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Boolean f7148M = null;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public Boolean f7155N = null;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public Boolean f7162O = null;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public Boolean f7169P = null;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Boolean f7177Q = null;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public Boolean f7185R = null;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public Boolean f7193S = null;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Boolean f7200T = null;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Integer f7207U = null;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Boolean f7212V = null;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Boolean f7219W = null;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public Boolean f7226X = null;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public Boolean f7233Y = null;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public Boolean f7238Z = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Float f7246a0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Float f7253b0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Integer f7260c0 = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Range<Integer>[] f7266d0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Range<Integer> f7273e0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Range<Integer> f7279f0 = null;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public ArrayList f7287g0 = null;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public ArrayList f7294h0 = null;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public ArrayList f7302i0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public Range<Float> f7310j0 = null;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public byte[] f7318k0 = null;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public Size[] f7326l0 = null;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public Boolean f7340n0 = null;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public Boolean f7347o0 = null;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public Boolean f7355p0 = null;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int[] f7363q0 = null;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public SizeF f7371r0 = null;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int[] f7379s0 = null;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int[] f7387t0 = null;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int[] f7394u0 = null;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public Range<Integer> f7402v0 = null;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public Integer f7409w0 = null;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public Float f7416x0 = null;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public Rational f7422y0 = null;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public Range<Long> f7430z0 = null;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public HashMap<Boolean, Float> f7056A0 = null;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public HashMap<Boolean, Float> f7064B0 = null;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public Boolean f7080D0 = null;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public String[] f7088E0 = null;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public Boolean f7096F0 = null;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public Boolean f7104G0 = null;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public Boolean f7112H0 = null;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public Boolean f7120I0 = null;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public Boolean f7127J0 = null;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public Boolean f7135K0 = null;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public Boolean f7141L0 = null;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public Boolean f7149M0 = null;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public Boolean f7156N0 = null;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public Boolean f7163O0 = null;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public Boolean f7170P0 = null;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public Boolean f7178Q0 = null;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public Boolean f7186R0 = null;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public Boolean f7194S0 = null;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public Boolean f7201T0 = null;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public Boolean f7208U0 = null;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public Boolean f7213V0 = null;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public Boolean f7220W0 = null;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public Boolean f7227X0 = null;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public Boolean f7234Y0 = null;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public Integer f7239Z0 = null;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public Boolean f7247a1 = null;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public Integer f7254b1 = null;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public final HashMap<Integer, List<Size>> f7267d1 = new HashMap<>();

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public Boolean f7274e1 = null;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public Boolean f7280f1 = null;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public Boolean f7288g1 = null;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public Boolean f7295h1 = null;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public Boolean f7303i1 = null;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public Boolean f7311j1 = null;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public Boolean f7319k1 = null;
    public Long l1 = null;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public Boolean f7334m1 = null;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public Long f7341n1 = null;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public Integer f7348o1 = null;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public Integer f7356p1 = null;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public Boolean f7364q1 = null;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public Boolean f7372r1 = null;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public Boolean f7380s1 = null;
    public Boolean t1 = null;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public Range<Float> f7395u1 = null;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public Range<Float> f7403v1 = null;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public Boolean f7410w1 = null;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public Boolean f7417x1 = null;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public Boolean f7423y1 = null;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public Boolean f7431z1 = null;

    /* JADX INFO: renamed from: A1, reason: collision with root package name */
    public Boolean f7057A1 = null;

    /* JADX INFO: renamed from: B1, reason: collision with root package name */
    public Boolean f7065B1 = null;

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    public Boolean f7073C1 = null;

    /* JADX INFO: renamed from: D1, reason: collision with root package name */
    public Boolean f7081D1 = null;

    /* JADX INFO: renamed from: E1, reason: collision with root package name */
    public Boolean f7089E1 = null;

    /* JADX INFO: renamed from: F1, reason: collision with root package name */
    public Boolean f7097F1 = null;

    /* JADX INFO: renamed from: G1, reason: collision with root package name */
    public HashMap<Integer, Boolean> f7105G1 = null;

    /* JADX INFO: renamed from: H1, reason: collision with root package name */
    public Boolean f7113H1 = null;
    public Boolean I1 = null;

    /* JADX INFO: renamed from: J1, reason: collision with root package name */
    public Boolean f7128J1 = null;

    /* JADX INFO: renamed from: K1, reason: collision with root package name */
    public Boolean f7136K1 = null;

    /* JADX INFO: renamed from: L1, reason: collision with root package name */
    public Boolean f7142L1 = null;

    /* JADX INFO: renamed from: M1, reason: collision with root package name */
    public Boolean f7150M1 = null;

    /* JADX INFO: renamed from: N1, reason: collision with root package name */
    public Float f7157N1 = null;

    /* JADX INFO: renamed from: O1, reason: collision with root package name */
    public Boolean f7164O1 = null;
    public final HashMap<Integer, Size> g2 = new HashMap<>();

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    public Size f7296h2 = null;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public Boolean f7304i2 = null;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    public Boolean f7312j2 = null;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    public Boolean f7320k2 = null;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    public Integer f7327l2 = null;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    public Integer f7335m2 = null;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    public Range<Float> f7342n2 = null;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    public Boolean f7349o2 = null;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public Integer f7357p2 = null;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    public Boolean f7365q2 = null;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    public Integer f7373r2 = null;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    public Boolean f7381s2 = null;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    public Boolean f7388t2 = null;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    public Boolean f7396u2 = null;
    public Boolean v2 = null;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    public Boolean f7411w2 = null;
    public Boolean x2 = null;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    public Byte f7424y2 = null;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    public Byte f7432z2 = null;

    /* JADX INFO: renamed from: A2, reason: collision with root package name */
    public Boolean f7058A2 = null;

    /* JADX INFO: renamed from: B2, reason: collision with root package name */
    public Boolean f7066B2 = null;

    /* JADX INFO: renamed from: C2, reason: collision with root package name */
    public Boolean f7074C2 = null;

    /* JADX INFO: renamed from: D2, reason: collision with root package name */
    public int[] f7082D2 = null;

    /* JADX INFO: renamed from: E2, reason: collision with root package name */
    public e6.o[] f7090E2 = null;

    /* JADX INFO: renamed from: F2, reason: collision with root package name */
    public Boolean f7098F2 = null;

    /* JADX INFO: renamed from: G2, reason: collision with root package name */
    public List<Size> f7106G2 = null;

    /* JADX INFO: renamed from: H2, reason: collision with root package name */
    public Boolean f7114H2 = null;

    /* JADX INFO: renamed from: I2, reason: collision with root package name */
    public Boolean f7121I2 = null;

    /* JADX INFO: renamed from: J2, reason: collision with root package name */
    public Boolean f7129J2 = null;

    /* JADX INFO: renamed from: N2, reason: collision with root package name */
    public Integer f7158N2 = null;

    /* JADX INFO: renamed from: O2, reason: collision with root package name */
    public Boolean f7165O2 = null;

    /* JADX INFO: renamed from: P2, reason: collision with root package name */
    public Boolean f7172P2 = null;

    /* JADX INFO: renamed from: Q2, reason: collision with root package name */
    public Boolean f7180Q2 = null;

    /* JADX INFO: renamed from: R2, reason: collision with root package name */
    public Boolean f7188R2 = null;

    /* JADX INFO: renamed from: S2, reason: collision with root package name */
    public Boolean f7196S2 = null;

    /* JADX INFO: renamed from: T2, reason: collision with root package name */
    public Boolean f7203T2 = null;
    public Boolean U2 = null;

    /* JADX INFO: renamed from: V2, reason: collision with root package name */
    public Boolean f7215V2 = null;

    /* JADX INFO: renamed from: W2, reason: collision with root package name */
    public Boolean f7222W2 = null;

    /* JADX INFO: renamed from: X2, reason: collision with root package name */
    public Boolean f7229X2 = null;
    public Boolean Y2 = null;

    /* JADX INFO: renamed from: Z2, reason: collision with root package name */
    public Integer f7241Z2 = null;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    public Integer f7249a3 = null;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    public Integer f7256b3 = null;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    public Boolean f7263c3 = null;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    public Float f7269d3 = null;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    public Integer f7275e3 = null;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    public Boolean f7282f3 = null;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    public Boolean f7289g3 = null;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    public Integer f7297h3 = null;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    public Integer f7305i3 = null;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    public Integer f7313j3 = null;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    public Integer f7321k3 = null;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    public Integer f7328l3 = null;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    public e6.p[] f7336m3 = null;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    public Integer[] f7343n3 = null;

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    public Integer[] f7350o3 = null;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    public boolean f7358p3 = false;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    public float[] f7366q3 = null;

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    public Float f7374r3 = null;

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    public Boolean f7382s3 = null;

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    public Boolean f7389t3 = null;

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    public HighSpeedVideoConfiguration[] f7397u3 = null;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    public Integer f7404v3 = null;

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    public Boolean f7412w3 = null;

    /* JADX INFO: renamed from: x3, reason: collision with root package name */
    public ArrayList f7418x3 = null;

    /* JADX INFO: renamed from: y3, reason: collision with root package name */
    public ArrayList f7425y3 = null;

    /* JADX INFO: renamed from: z3, reason: collision with root package name */
    public ArrayList f7433z3 = null;

    /* JADX INFO: renamed from: A3, reason: collision with root package name */
    public ArrayList f7059A3 = null;

    /* JADX INFO: renamed from: B3, reason: collision with root package name */
    public ArrayList f7067B3 = null;

    /* JADX INFO: renamed from: C3, reason: collision with root package name */
    public ArrayList f7075C3 = null;

    /* JADX INFO: renamed from: D3, reason: collision with root package name */
    public ArrayList f7083D3 = null;

    /* JADX INFO: renamed from: E3, reason: collision with root package name */
    public int[] f7091E3 = null;

    /* JADX INFO: renamed from: F3, reason: collision with root package name */
    public Boolean f7099F3 = null;

    /* JADX INFO: renamed from: G3, reason: collision with root package name */
    public Boolean f7107G3 = null;

    /* JADX INFO: renamed from: H3, reason: collision with root package name */
    public Boolean f7115H3 = null;

    /* JADX INFO: renamed from: I3, reason: collision with root package name */
    public Boolean f7122I3 = null;

    /* JADX INFO: renamed from: J3, reason: collision with root package name */
    public Boolean f7130J3 = null;
    public Boolean K3 = null;

    /* JADX INFO: renamed from: L3, reason: collision with root package name */
    public Boolean f7144L3 = null;

    /* JADX INFO: renamed from: M3, reason: collision with root package name */
    public Integer f7152M3 = null;

    /* JADX INFO: renamed from: N3, reason: collision with root package name */
    public Boolean f7159N3 = null;

    /* JADX INFO: renamed from: O3, reason: collision with root package name */
    public C2260d f7166O3 = null;

    /* JADX INFO: renamed from: P3, reason: collision with root package name */
    public int[] f7173P3 = null;

    /* JADX INFO: renamed from: Q3, reason: collision with root package name */
    public Boolean f7181Q3 = null;

    /* JADX INFO: renamed from: R3, reason: collision with root package name */
    public Boolean f7189R3 = null;

    /* JADX INFO: renamed from: S3, reason: collision with root package name */
    public Boolean f7197S3 = null;

    /* JADX INFO: renamed from: T3, reason: collision with root package name */
    public Boolean f7204T3 = null;

    /* JADX INFO: renamed from: U3, reason: collision with root package name */
    public Boolean f7210U3 = null;

    /* JADX INFO: renamed from: V3, reason: collision with root package name */
    public Boolean f7216V3 = null;

    /* JADX INFO: renamed from: X3, reason: collision with root package name */
    public Boolean f7230X3 = null;

    /* JADX INFO: renamed from: Y3, reason: collision with root package name */
    public Boolean f7236Y3 = null;

    /* JADX INFO: renamed from: Z3, reason: collision with root package name */
    public Boolean f7242Z3 = null;

    /* JADX INFO: renamed from: a4, reason: collision with root package name */
    public Boolean f7250a4 = null;
    public float[] b4 = null;

    /* JADX INFO: renamed from: c4, reason: collision with root package name */
    public Byte f7264c4 = null;

    /* JADX INFO: renamed from: d4, reason: collision with root package name */
    public Integer f7270d4 = null;
    public Boolean e4 = null;

    /* JADX INFO: renamed from: f4, reason: collision with root package name */
    public Boolean f7283f4 = null;

    /* JADX INFO: renamed from: g4, reason: collision with root package name */
    public Boolean f7290g4 = null;

    /* JADX INFO: renamed from: h4, reason: collision with root package name */
    public int[] f7298h4 = null;

    /* JADX INFO: renamed from: i4, reason: collision with root package name */
    public Integer f7306i4 = null;

    /* JADX INFO: renamed from: j4, reason: collision with root package name */
    public Boolean f7314j4 = null;

    /* JADX INFO: renamed from: k4, reason: collision with root package name */
    public Boolean f7322k4 = null;

    /* JADX INFO: renamed from: l4, reason: collision with root package name */
    public Boolean f7329l4 = null;
    public Boolean m4 = null;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    public Boolean f7344n4 = null;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    public Boolean f7351o4 = null;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    public Byte f7359p4 = null;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    public Boolean f7367q4 = null;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    public Boolean f7375r4 = null;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    public int[] f7383s4 = null;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    public Integer[] f7390t4 = null;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    public Boolean f7398u4 = null;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    public Boolean f7405v4 = null;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    public Integer[] f7413w4 = null;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    public Boolean f7419x4 = null;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    public Boolean f7426y4 = null;
    public Boolean z4 = null;

    /* JADX INFO: renamed from: A4, reason: collision with root package name */
    public Boolean f7060A4 = null;

    /* JADX INFO: renamed from: B4, reason: collision with root package name */
    public Boolean f7068B4 = null;

    /* JADX INFO: renamed from: C4, reason: collision with root package name */
    public Boolean f7076C4 = null;

    /* JADX INFO: renamed from: D4, reason: collision with root package name */
    public Boolean f7084D4 = null;

    /* JADX INFO: renamed from: E4, reason: collision with root package name */
    public Boolean f7092E4 = null;

    /* JADX INFO: renamed from: F4, reason: collision with root package name */
    public Boolean f7100F4 = null;

    /* JADX INFO: renamed from: G4, reason: collision with root package name */
    public Boolean f7108G4 = null;

    /* JADX INFO: renamed from: H4, reason: collision with root package name */
    public Boolean f7116H4 = null;

    /* JADX INFO: renamed from: I4, reason: collision with root package name */
    public Boolean f7123I4 = null;

    /* JADX INFO: renamed from: J4, reason: collision with root package name */
    public Boolean f7131J4 = null;

    /* JADX INFO: renamed from: K4, reason: collision with root package name */
    public Boolean f7138K4 = null;

    /* JADX INFO: renamed from: L4, reason: collision with root package name */
    public Boolean f7145L4 = null;
    public Boolean M4 = null;
    public Boolean N4 = null;
    public Boolean O4 = null;

    /* JADX INFO: renamed from: P4, reason: collision with root package name */
    public Boolean f7174P4 = null;

    /* JADX INFO: renamed from: Q4, reason: collision with root package name */
    public Boolean f7182Q4 = null;

    /* JADX INFO: renamed from: R4, reason: collision with root package name */
    public Boolean f7190R4 = null;

    /* JADX INFO: renamed from: S4, reason: collision with root package name */
    public Boolean f7198S4 = null;

    /* JADX INFO: renamed from: T4, reason: collision with root package name */
    public Integer f7205T4 = null;

    /* JADX INFO: renamed from: U4, reason: collision with root package name */
    public Map<String, Boolean> f7211U4 = null;

    /* JADX INFO: renamed from: X4, reason: collision with root package name */
    public Float f7231X4 = null;

    /* JADX INFO: renamed from: Z4, reason: collision with root package name */
    public Float f7243Z4 = null;

    /* JADX INFO: renamed from: a5, reason: collision with root package name */
    public Integer f7251a5 = null;

    /* JADX INFO: renamed from: b5, reason: collision with root package name */
    public Boolean f7257b5 = null;

    /* JADX INFO: renamed from: c5, reason: collision with root package name */
    public Boolean f7265c5 = null;

    /* JADX INFO: renamed from: d5, reason: collision with root package name */
    public Boolean f7271d5 = null;

    /* JADX INFO: renamed from: e5, reason: collision with root package name */
    public Boolean f7276e5 = null;

    /* JADX INFO: renamed from: f5, reason: collision with root package name */
    public Boolean f7284f5 = null;

    /* JADX INFO: renamed from: g5, reason: collision with root package name */
    public Boolean f7291g5 = null;

    /* JADX INFO: renamed from: h5, reason: collision with root package name */
    public Boolean f7299h5 = null;

    /* JADX INFO: renamed from: i5, reason: collision with root package name */
    public Boolean f7307i5 = null;

    /* JADX INFO: renamed from: j5, reason: collision with root package name */
    public Boolean f7315j5 = null;

    /* JADX INFO: renamed from: k5, reason: collision with root package name */
    public Boolean f7323k5 = null;

    /* JADX INFO: renamed from: l5, reason: collision with root package name */
    public Boolean f7330l5 = null;

    /* JADX INFO: renamed from: m5, reason: collision with root package name */
    public Boolean f7337m5 = null;
    public Boolean n5 = null;

    /* JADX INFO: renamed from: o5, reason: collision with root package name */
    public Boolean f7352o5 = null;

    /* JADX INFO: renamed from: p5, reason: collision with root package name */
    public Boolean f7360p5 = null;

    /* JADX INFO: renamed from: q5, reason: collision with root package name */
    public Integer f7368q5 = null;

    /* JADX INFO: renamed from: r5, reason: collision with root package name */
    public Integer f7376r5 = null;

    /* JADX INFO: renamed from: s5, reason: collision with root package name */
    public Boolean f7384s5 = null;

    /* JADX INFO: renamed from: t5, reason: collision with root package name */
    public Boolean f7391t5 = null;

    /* JADX INFO: renamed from: u5, reason: collision with root package name */
    public Boolean f7399u5 = null;

    /* JADX INFO: renamed from: v5, reason: collision with root package name */
    public Boolean f7406v5 = null;
    public Boolean w5 = null;

    /* JADX INFO: renamed from: x5, reason: collision with root package name */
    public Boolean f7420x5 = null;

    /* JADX INFO: renamed from: y5, reason: collision with root package name */
    public Integer f7427y5 = null;

    /* JADX INFO: renamed from: z5, reason: collision with root package name */
    public Boolean f7434z5 = null;

    /* JADX INFO: renamed from: A5, reason: collision with root package name */
    public Boolean f7061A5 = null;

    /* JADX INFO: renamed from: B5, reason: collision with root package name */
    public C3596a f7069B5 = null;

    /* JADX INFO: renamed from: C5, reason: collision with root package name */
    public Float f7077C5 = null;

    /* JADX INFO: renamed from: D5, reason: collision with root package name */
    public Boolean f7085D5 = null;

    /* JADX INFO: renamed from: E5, reason: collision with root package name */
    public float[] f7093E5 = null;

    /* JADX INFO: renamed from: G5, reason: collision with root package name */
    public Boolean f7109G5 = null;

    /* JADX INFO: renamed from: H5, reason: collision with root package name */
    public Boolean f7117H5 = null;

    /* JADX INFO: renamed from: I5, reason: collision with root package name */
    public Float f7124I5 = null;

    /* JADX INFO: renamed from: J5, reason: collision with root package name */
    public Float f7132J5 = null;

    /* JADX INFO: renamed from: K5, reason: collision with root package name */
    public Boolean f7139K5 = null;

    /* JADX INFO: renamed from: L5, reason: collision with root package name */
    public Float f7146L5 = null;

    /* JADX INFO: renamed from: M5, reason: collision with root package name */
    public Boolean f7153M5 = null;

    /* JADX INFO: renamed from: N5, reason: collision with root package name */
    public Boolean f7160N5 = null;

    /* JADX INFO: renamed from: P5, reason: collision with root package name */
    public Boolean f7175P5 = null;

    /* JADX INFO: renamed from: Q5, reason: collision with root package name */
    public Boolean f7183Q5 = null;

    /* JADX INFO: renamed from: R5, reason: collision with root package name */
    public Set<String> f7191R5 = null;

    /* JADX INFO: renamed from: S5, reason: collision with root package name */
    public float[] f7199S5 = null;

    /* JADX INFO: renamed from: T5, reason: collision with root package name */
    public float[] f7206T5 = null;
    public Float U5 = null;

    /* JADX INFO: renamed from: V5, reason: collision with root package name */
    public StreamConfiguration[] f7218V5 = null;

    /* JADX INFO: renamed from: W5, reason: collision with root package name */
    public StreamConfigurationMap f7225W5 = null;

    /* JADX INFO: renamed from: Z5, reason: collision with root package name */
    public Integer[] f7244Z5 = null;

    /* JADX INFO: renamed from: a6, reason: collision with root package name */
    public Boolean f7252a6 = null;

    /* JADX INFO: renamed from: b6, reason: collision with root package name */
    public String f7258b6 = null;
    public HashMap<Integer, Float> c6 = null;

    /* JADX INFO: renamed from: d6, reason: collision with root package name */
    public byte[] f7272d6 = null;

    /* JADX INFO: renamed from: e6, reason: collision with root package name */
    public HashMap<Integer, b0.X0> f7277e6 = null;

    /* JADX INFO: renamed from: f6, reason: collision with root package name */
    public byte[] f7285f6 = null;

    /* JADX INFO: renamed from: g6, reason: collision with root package name */
    public HashMap<Float, Integer> f7292g6 = null;

    /* JADX INFO: renamed from: h6, reason: collision with root package name */
    public Integer f7300h6 = null;

    /* JADX INFO: renamed from: i6, reason: collision with root package name */
    public final HashMap<Integer, int[]> f7308i6 = new HashMap<>();

    /* JADX INFO: renamed from: j6, reason: collision with root package name */
    public final HashMap<Integer, int[]> f7316j6 = new HashMap<>();

    /* JADX INFO: renamed from: k6, reason: collision with root package name */
    public final HashMap<Integer, int[]> f7324k6 = new HashMap<>();

    /* JADX INFO: renamed from: l6, reason: collision with root package name */
    public Range<Integer> f7331l6 = null;

    /* JADX INFO: renamed from: m6, reason: collision with root package name */
    public int[] f7338m6 = null;

    /* JADX INFO: renamed from: n6, reason: collision with root package name */
    public int[] f7345n6 = null;

    /* JADX INFO: renamed from: o6, reason: collision with root package name */
    public final HashMap<Integer, int[]> f7353o6 = new HashMap<>();

    /* JADX INFO: renamed from: p6, reason: collision with root package name */
    public final HashMap<Boolean, int[]> f7361p6 = new HashMap<>();

    /* JADX INFO: renamed from: q6, reason: collision with root package name */
    public final HashMap<Integer, float[]> f7369q6 = new HashMap<>();

    /* JADX INFO: renamed from: r6, reason: collision with root package name */
    public ArrayList f7377r6 = null;

    /* JADX INFO: renamed from: s6, reason: collision with root package name */
    public Boolean f7385s6 = null;

    /* JADX INFO: renamed from: t6, reason: collision with root package name */
    public HashMap<Integer, Float> f7392t6 = null;

    /* JADX INFO: renamed from: u6, reason: collision with root package name */
    public Boolean f7400u6 = null;

    /* JADX INFO: renamed from: v6, reason: collision with root package name */
    public ArrayList f7407v6 = null;

    /* JADX INFO: renamed from: w6, reason: collision with root package name */
    public Integer f7414w6 = null;
    public Integer[] x6 = null;

    /* JADX INFO: renamed from: y6, reason: collision with root package name */
    public int[] f7428y6 = null;

    /* JADX INFO: renamed from: z6, reason: collision with root package name */
    public Size f7435z6 = null;

    /* JADX INFO: renamed from: A6, reason: collision with root package name */
    public Boolean f7062A6 = null;

    /* JADX INFO: renamed from: C6, reason: collision with root package name */
    public Integer f7078C6 = null;

    /* JADX INFO: renamed from: D6, reason: collision with root package name */
    public Integer[] f7086D6 = null;

    /* JADX INFO: renamed from: E6, reason: collision with root package name */
    public e6.y f7094E6 = null;

    /* JADX INFO: renamed from: F6, reason: collision with root package name */
    public ArrayList f7102F6 = null;

    /* JADX INFO: renamed from: G6, reason: collision with root package name */
    public float[] f7110G6 = null;

    /* JADX INFO: renamed from: H6, reason: collision with root package name */
    public Boolean f7118H6 = null;

    /* JADX INFO: renamed from: I6, reason: collision with root package name */
    public Boolean f7125I6 = null;

    /* JADX INFO: renamed from: J6, reason: collision with root package name */
    public byte[] f7133J6 = null;

    /* JADX INFO: renamed from: K6, reason: collision with root package name */
    public Boolean f7140K6 = null;

    /* JADX INFO: renamed from: L6, reason: collision with root package name */
    public Float[] f7147L6 = null;

    /* JADX INFO: renamed from: M6, reason: collision with root package name */
    public Integer[] f7154M6 = null;

    /* JADX INFO: renamed from: N6, reason: collision with root package name */
    public Float[] f7161N6 = null;

    /* JADX INFO: renamed from: O6, reason: collision with root package name */
    public Float f7168O6 = null;

    /* JADX INFO: renamed from: P6, reason: collision with root package name */
    public Boolean f7176P6 = null;

    /* JADX INFO: renamed from: Q6, reason: collision with root package name */
    public Boolean f7184Q6 = null;

    /* JADX INFO: renamed from: R6, reason: collision with root package name */
    public volatile Boolean f7192R6 = null;

    /* JADX INFO: renamed from: P5.g$a */
    public class a extends ArrayList<d6.J<CameraCharacteristics.Key<StreamConfiguration[]>>> {
    }

    static {
        a aVar = new a(3);
        aVar.add(C2215h.f21141z);
        aVar.add(C2215h.f21125w);
        aVar.add(C2215h.f20899E);
        aVar.add(C2215h.f21109t);
        f7052S6 = aVar;
        f7053T6 = -1;
        f7054U6 = null;
    }

    public C0996g(CameraCharacteristics cameraCharacteristics, int i10) {
        if (cameraCharacteristics == null) {
            throw new IllegalArgumentException("Null CameraCharacteristics");
        }
        this.d = cameraCharacteristics;
        this.e = i10;
        Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.f7072C0 = num;
        if (num.intValue() == 2) {
            this.f7278f = new HashSet<>();
            this.f7286g = new HashSet<>();
            this.f7301i = false;
        } else {
            this.f7278f = new HashSet<>();
            if (Ec.a.o()) {
                CameraCharacteristics.Key<HighSpeedVideoConfiguration[]> key = C2698a.f22412a;
                ArrayList allVendorKeys = cameraCharacteristics.getNativeCopy().getAllVendorKeys(CaptureRequest.Key.class);
                if (allVendorKeys != null) {
                    Iterator it = allVendorKeys.iterator();
                    while (it.hasNext()) {
                        this.f7278f.add(((CaptureRequest.Key) it.next()).getName());
                    }
                }
            } else {
                List<CaptureRequest.Key<?>> availableCaptureRequestKeys = cameraCharacteristics.getAvailableCaptureRequestKeys();
                if (availableCaptureRequestKeys != null) {
                    Iterator<CaptureRequest.Key<?>> it2 = availableCaptureRequestKeys.iterator();
                    while (it2.hasNext()) {
                        this.f7278f.add(it2.next().getName());
                    }
                }
            }
            this.f7286g = new HashSet<>();
            List<CaptureRequest.Key<?>> availableSessionKeys = cameraCharacteristics.getAvailableSessionKeys();
            if (availableSessionKeys != null) {
                Iterator<CaptureRequest.Key<?>> it3 = availableSessionKeys.iterator();
                while (it3.hasNext()) {
                    this.f7286g.add(it3.next().getName());
                }
            }
            this.f7301i = this.f7278f.isEmpty();
        }
        this.f7293h = new HashMap<>();
    }

    public static boolean C0(int i10) {
        return i10 == 33011 || i10 == 36868 || i10 == 33013 || i10 == 36871 || i10 == 36876 || i10 == 36878 || i10 == 36873;
    }

    public static Size E0(String str, Size[] sizeArr) {
        str.getClass();
        switch (str) {
            case "18.75x9":
            case "21.35x9":
            case "15x9":
            case "18x9":
            case "19x9":
            case "20x9":
            case "21x9":
            case "16x10":
            case "full_3x2":
            case "19.5x9":
            case "20.5x9":
                return sizeArr[2];
            case "4x3":
                return sizeArr[0];
            case "9x8":
                return sizeArr[3];
            case "16x9":
                return sizeArr[1];
            default:
                return null;
        }
    }

    public static ArrayList b(Size[] sizeArr) {
        ArrayList arrayList = new ArrayList();
        if (sizeArr != null) {
            for (Size size : sizeArr) {
                arrayList.add(new Size(size.getWidth(), size.getHeight()));
            }
        }
        return arrayList;
    }

    public static Size[] c(int[] iArr) {
        Size[] sizeArr = null;
        if (iArr != null && iArr.length != 0) {
            int length = iArr.length;
            if (length % 2 != 0) {
                Log.d("CameraCapabilities", "length must be odd", new Object[0]);
                return null;
            }
            sizeArr = new Size[length / 2];
            for (int i10 = 0; i10 < length - 1; i10 += 2) {
                sizeArr[i10 / 2] = new Size(iArr[i10], iArr[i10 + 1]);
            }
        }
        return sizeArr;
    }

    public static int e() {
        boolean z4 = C3593b.f29847h;
        return !C3593b.C0436b.f29857a.e.e5() ? -1 : 8;
    }

    public static int f() {
        if (f7054U6 == null) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.e5()) {
                f7054U6 = -1;
            } else if (C2796a.b()) {
                f7054U6 = 13;
            } else {
                f7054U6 = Integer.valueOf(PlaybackException.ERROR_CODE_PARSING_CONTAINER_MALFORMED);
            }
        }
        return f7054U6.intValue();
    }

    public final Float A() {
        if (this.f7429z == null) {
            d6.J<CameraCharacteristics.Key<Float>> j10 = C2215h.f21114u;
            if (B0(j10.b())) {
                Float f10 = (Float) d6.K.g(this.d, j10, d6.K.f20871a);
                this.f7429z = f10;
                if (f10 != null && q() == 20) {
                    float fFloatValue = this.f7429z.floatValue();
                    boolean z4 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.e.getClass();
                    this.f7429z = Float.valueOf(fFloatValue + 0.0f);
                }
            }
        }
        return this.f7429z;
    }

    public final boolean A0() {
        Boolean boolValueOf;
        if (this.f7195S1 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20895D0;
            boolean z4 = false;
            if (B0(j10.b())) {
                Byte b = (Byte) d6.K.g(this.d, j10, 57005);
                boolValueOf = Boolean.valueOf((b == null || (b.byteValue() & 1) == 0) ? false : true);
            } else {
                boolValueOf = null;
            }
            if (boolValueOf != null && boolValueOf.booleanValue()) {
                z4 = true;
            }
            this.f7195S1 = Boolean.valueOf(z4);
        }
        return this.f7195S1.booleanValue();
    }

    public final int B() {
        if (this.f7317k == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20992X1;
            Integer num = B0(j10.b()) ? (Integer) d6.K.g(this.d, j10, d6.K.f20871a) : null;
            this.f7317k = Integer.valueOf(num == null ? 0 : num.intValue());
            Log.d("CameraCapabilities", "MiviSuperNight: mSuperNightMask: " + Integer.toHexString(this.f7317k.intValue()), new Object[0]);
        }
        return this.f7317k.intValue();
    }

    public final boolean B0(String str) {
        HashSet<String> hashSet = this.f7278f;
        return hashSet != null && hashSet.contains(str);
    }

    public final int C() {
        if (f7053T6 == -1 || this.f7245a) {
            Log.d("CameraCapabilities", "getOperatingMode mOperatingMode = " + this.b, new Object[0]);
            return this.b;
        }
        Log.d("CameraCapabilities", "getOperatingMode sOperatingMode = " + f7053T6, new Object[0]);
        return f7053T6;
    }

    public final int[] D(int i10) {
        d6.J<CameraCharacteristics.Key<int[]>> j10;
        int[] iArr = null;
        if (i10 != 35 && i10 != 32) {
            Log.w("CameraCapabilities", C0644w3.i("getOptimalMasterBokeh1XSizes: unsupported format: ", i10), new Object[0]);
            return null;
        }
        HashMap<Integer, int[]> map = this.f7316j6;
        if (map.containsKey(Integer.valueOf(i10))) {
            return map.get(Integer.valueOf(i10));
        }
        if (i10 == 32) {
            j10 = C2215h.f20938M1;
        } else if (i10 != 35) {
            Log.w("CameraCapabilities", C0644w3.i("getOptimalMasterBokeh1XSizes: unsupported format: ", i10), new Object[0]);
            j10 = null;
        } else {
            j10 = C2215h.f20916H1;
        }
        if (j10 != null && B0(j10.b())) {
            iArr = (int[]) d6.K.g(this.d, j10, 47806);
        }
        map.put(Integer.valueOf(i10), iArr);
        return iArr;
    }

    public final boolean D0(int i10) {
        if (!B0(C2215h.f21033f4.b())) {
            Log.w("CameraCapabilities", "isCurrentDeviceSupportHdr10 AVAILABLE_CONFIGURATIONS is not defined", new Object[0]);
            return false;
        }
        Integer[] numArrJ = j();
        for (int i11 = 0; i11 < numArrJ.length; i11 += 3) {
            if (numArrJ[i11].intValue() == i10) {
                return true;
            }
        }
        return false;
    }

    public final int[] E(int i10) {
        d6.J<CameraCharacteristics.Key<int[]>> j10;
        int[] iArr = null;
        if (i10 != 35 && i10 != 32) {
            Log.w("CameraCapabilities", C0644w3.i("getOptimalMasterBokehSizes: unsupported format: ", i10), new Object[0]);
            return null;
        }
        HashMap<Integer, int[]> map = this.f7308i6;
        if (map.containsKey(Integer.valueOf(i10))) {
            return map.get(Integer.valueOf(i10));
        }
        if (i10 == 32) {
            j10 = C2215h.f20930K1;
        } else if (i10 != 35) {
            Log.w("CameraCapabilities", C0644w3.i("getOptimalMasterBokehSizes: unsupported format: ", i10), new Object[0]);
            j10 = null;
        } else {
            j10 = C2215h.f21138y1;
        }
        if (j10 != null && B0(j10.b())) {
            iArr = (int[]) d6.K.g(this.d, j10, 47806);
        }
        map.put(Integer.valueOf(i10), iArr);
        return iArr;
    }

    public final Set<String> F() {
        if (this.f7191R5 == null) {
            Set<String> physicalCameraIds = this.d.getPhysicalCameraIds();
            if (physicalCameraIds == null) {
                physicalCameraIds = new HashSet<>();
            }
            this.f7191R5 = physicalCameraIds;
        }
        return this.f7191R5;
    }

    public final boolean F0() {
        if (this.f7196S2 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21052j0;
            if (B0(j10.b())) {
                Integer num = (Integer) d6.K.g(this.d, j10, 57005);
                this.f7196S2 = Boolean.valueOf((num == null || num.intValue() == 0) ? false : true);
            } else {
                this.f7196S2 = Boolean.FALSE;
            }
        }
        return this.f7196S2.booleanValue();
    }

    public final HashMap<Integer, Float> G() {
        if (this.c6 == null) {
            HashMap<Integer, Float> map = new HashMap<>();
            byte[] bArrH = H();
            if (bArrH.length == 0) {
                Log.d("CameraCapabilities", "portraitBokehZoomValue is null", new Object[0]);
            } else {
                int length = bArrH.length / 16;
                float[] fArr = new float[length];
                int[] iArr = new int[bArrH.length / 16];
                int i10 = 0;
                int i11 = 0;
                while (i10 < bArrH.length) {
                    iArr[i11] = bArrH[i10];
                    i10 += 16;
                    i11++;
                }
                int i12 = 0;
                int i13 = 4;
                while (i13 < bArrH.length) {
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(bArrH.length).order(ByteOrder.LITTLE_ENDIAN);
                    byteBufferOrder.put(bArrH, i13, 4);
                    byteBufferOrder.rewind();
                    fArr[i12] = byteBufferOrder.getFloat();
                    i13 += 16;
                    i12++;
                }
                for (int i14 = 0; i14 < length; i14++) {
                    map.put(Integer.valueOf(iArr[i14]), Float.valueOf(fArr[i14]));
                }
            }
            this.c6 = map;
        }
        return this.c6;
    }

    public final ArrayList G0(d6.J j10) {
        ArrayList arrayList = new ArrayList();
        String strB = j10.b();
        if (!B0(strB)) {
            Log.w("CameraCapabilities", androidx.concurrent.futures.a.g(strB, " is not defined"), new Object[0]);
            return arrayList;
        }
        Integer[] numArr = (Integer[]) d6.K.g(this.d, j10, 47806);
        if (numArr == null || numArr.length < 1) {
            Log.w("CameraCapabilities", androidx.concurrent.futures.a.g(strB, ": is null or length < 1"), new Object[0]);
            return arrayList;
        }
        if (numArr.length % 2 != 0) {
            Log.w("CameraCapabilities", androidx.concurrent.futures.a.g(strB, " support.length % 2 != 0"), new Object[0]);
            return arrayList;
        }
        StringBuilder sbI = H2.i(strB, ": ");
        sbI.append(Arrays.toString(numArr));
        Log.d("CameraCapabilities", sbI.toString(), new Object[0]);
        for (int i10 = 0; i10 < numArr.length; i10 += 2) {
            arrayList.add(Integer.valueOf(b0.b1.g(numArr[i10].intValue(), numArr[i10 + 1].intValue())));
        }
        return arrayList;
    }

    public final byte[] H() {
        byte[] bArr;
        if (this.f7285f6 == null) {
            d6.J<CameraCharacteristics.Key<byte[]>> j10 = C2215h.f21122v1;
            if (B0(j10.b())) {
                bArr = (byte[]) d6.K.g(this.d, j10, 57005);
            } else {
                Log.d("CameraCapabilities", "getPortraitMultiZoomRatioMap：PORTRAIT_BOKEH_ZOOM_RATIO_MAP is not define.", new Object[0]);
                bArr = null;
            }
            if (bArr == null) {
                bArr = new byte[0];
            }
            this.f7285f6 = bArr;
        }
        return this.f7285f6;
    }

    public final HashMap<Float, Integer> I() {
        if (this.f7292g6 == null) {
            HashMap<Float, Integer> map = new HashMap<>();
            byte[] bArrH = H();
            if (bArrH.length == 0) {
                Log.d("CameraCapabilities", "getPortraitMultiZoomRatioMap: portraitBokehZoomValue is null", new Object[0]);
            } else {
                int length = bArrH.length / 16;
                try {
                    ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArrH).order(ByteOrder.nativeOrder());
                    Log.d("CameraCapabilities", "getPortraitMultiZoomRatioMap: size = " + length, new Object[0]);
                    for (int i10 = 0; i10 < length; i10++) {
                        int i11 = byteBufferOrder.getInt();
                        float f10 = byteBufferOrder.getFloat();
                        int i12 = byteBufferOrder.getInt();
                        byteBufferOrder.getFloat();
                        if (i11 >= 6) {
                            map.put(Float.valueOf(f10), Integer.valueOf(i12));
                        }
                    }
                } catch (Exception e) {
                    Log.d("CameraCapabilities", A.S.h(e, new StringBuilder("getPortraitMultiZoomRatioMap: ")), new Object[0]);
                    map.clear();
                }
            }
            this.f7292g6 = map;
        }
        return this.f7292g6;
    }

    public final Integer J() {
        if (this.f7414w6 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.e;
            Integer num = B0(j10.b()) ? (Integer) d6.K.g(this.d, j10, d6.K.f20871a) : null;
            this.f7414w6 = Integer.valueOf(num != null ? num.intValue() : 0);
        }
        return this.f7414w6;
    }

    public final int[] K() {
        if (this.f7345n6 == null) {
            d6.J<CameraCharacteristics.Key<int[]>> j10 = C2215h.f20906F1;
            if (B0(j10.b())) {
                this.f7345n6 = (int[]) d6.K.g(this.d, j10, 47806);
            }
        }
        return this.f7345n6;
    }

    public final int L() {
        Integer num;
        if (this.f7348o1 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21017c2;
            if (B0(j10.b())) {
                num = (Integer) d6.K.g(this.d, j10, d6.K.f20871a);
            } else {
                Log.d("CameraCapabilities", "QuickShotDelayTimeFactor tag not defined", new Object[0]);
                num = null;
            }
            this.f7348o1 = Integer.valueOf(num == null ? 100 : num.intValue());
        }
        return this.f7348o1.intValue();
    }

    public final long M() {
        Long l8;
        if (this.f7341n1 == null) {
            d6.J<CameraCharacteristics.Key<Long>> j10 = C2215h.f21012b2;
            if (B0(j10.b())) {
                l8 = (Long) d6.K.g(this.d, j10, d6.K.f20871a);
            } else {
                Log.d("CameraCapabilities", "QuickShotDelayTime tag not defined", new Object[0]);
                l8 = null;
            }
            this.f7341n1 = Long.valueOf(l8 == null ? 0L : l8.longValue());
        }
        return this.f7341n1.longValue();
    }

    public final e6.q[] N() {
        e6.q[] qVarArr;
        if (this.f7232X5 == null) {
            d6.J<CameraCharacteristics.Key<int[]>> j10 = C2215h.f21035g0;
            if (B0(j10.b())) {
                int[] iArr = (int[]) d6.K.g(this.d, j10, d6.K.f20871a);
                if (iArr == null || iArr.length < 4) {
                    Locale locale = Locale.ENGLISH;
                    Log.d("SlowMotionVideoConfiguration", C0644w3.i("Expected size should be at least 4, but got: ", iArr == null ? 0 : iArr.length), new Object[0]);
                    qVarArr = null;
                } else {
                    int length = iArr.length / 4;
                    qVarArr = new e6.q[length];
                    for (int i10 = 0; i10 < length; i10++) {
                        int i11 = i10 * 4;
                        qVarArr[i10] = new e6.q(iArr[i11], iArr[i11 + 1], iArr[i11 + 2], iArr[i11 + 3]);
                    }
                }
                Log.d("CameraCapabilities", "Slow motion video recording configs: " + Arrays.deepToString(qVarArr) + ", id: " + this.e, new Object[0]);
                this.f7232X5 = qVarArr;
            }
        }
        return this.f7232X5;
    }

    @JacocoIgnore(ignore = false, key = "isSupportSmvrV2Config", type = 2)
    public final e6.r[] O() {
        e6.r[] rVarArr;
        if (this.f7237Y5 == null) {
            d6.J<CameraCharacteristics.Key<int[]>> j10 = C2215h.f21040h0;
            if (B0(j10.b())) {
                int[] iArr = (int[]) d6.K.g(this.d, j10, d6.K.f20871a);
                if (iArr == null || iArr.length < 5) {
                    Locale locale = Locale.ENGLISH;
                    Log.d("SmvrV2Config", C0644w3.i("Expected size should be at least 5, but got: ", iArr == null ? 0 : iArr.length), new Object[0]);
                    rVarArr = null;
                } else {
                    int length = iArr.length / 5;
                    rVarArr = new e6.r[length];
                    for (int i10 = 0; i10 < length; i10++) {
                        int i11 = i10 * 5;
                        rVarArr[i10] = new e6.r(iArr[i11], iArr[i11 + 1], iArr[i11 + 2], iArr[i11 + 3], iArr[i11 + 4]);
                    }
                }
                Log.d("CameraCapabilities", "Slow motion video recording configs v2: " + Arrays.deepToString(rVarArr) + ", id: " + this.e, new Object[0]);
                this.f7237Y5 = rVarArr;
            }
        }
        return this.f7237Y5;
    }

    public final StreamConfigurationMap P() {
        if (this.f7225W5 == null) {
            this.f7225W5 = (StreamConfigurationMap) this.d.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        }
        return this.f7225W5;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:38|(1:45)(1:44)|46|(1:48)(2:50|(5:64|65|110|66|(3:68|69|107)(6:72|(1:79)(1:78)|(1:81)(3:82|(1:90)(1:89)|(1:103)(3:92|(1:99)|(2:101|103)(1:102)))|104|105|107))(1:63))|49|65|110|66|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x02a5, code lost:
    
        android.util.Log.w("CameraConstructCompat", "Failed to construct config map. ", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0219, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Removed duplicated region for block: B:68:0x020e A[Catch: IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x0219, TryCatch #0 {IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x0219, blocks: (B:66:0x0208, B:68:0x020e, B:72:0x021c, B:75:0x0225, B:81:0x0230, B:104:0x02a0, B:86:0x0256, B:96:0x0269, B:102:0x0273, B:103:0x0287), top: B:110:0x0208 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x021c A[Catch: IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x0219, TryCatch #0 {IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x0219, blocks: (B:66:0x0208, B:68:0x020e, B:72:0x021c, B:75:0x0225, B:81:0x0230, B:104:0x02a0, B:86:0x0256, B:96:0x0269, B:102:0x0273, B:103:0x0287), top: B:110:0x0208 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final StreamConfigurationMap Q(int i10) {
        int i11;
        Class[] clsArr;
        boolean z4;
        StreamConfigurationMap streamConfigurationMap;
        Constructor declaredConstructor;
        Object objNewInstance;
        C0996g c0996g = this;
        if (c0996g.f7259c == null) {
            c0996g.f7259c = new SparseArray<>(5);
        }
        if (c0996g.f7259c.get(i10) == null) {
            ArrayList arrayList = new ArrayList();
            d6.J<CameraCharacteristics.Key<StreamConfiguration[]>> j10 = C2215h.f21125w;
            boolean zB0 = c0996g.B0(j10.b());
            d6.J<CameraCharacteristics.Key<StreamConfiguration[]>> j11 = C2215h.f20899E;
            boolean zB02 = c0996g.B0(j11.b());
            d6.J<CameraCharacteristics.Key<StreamConfiguration[]>> j12 = C2215h.f21141z;
            boolean zB03 = c0996g.B0(j12.b());
            if (zB02 && C0(i10)) {
                c0996g.a(arrayList, j11);
            } else if (z0() && zB03 && (i10 == 32775 || i10 == 36865 || !zB0 || C0(i10))) {
                if (i10 != 36867) {
                    c0996g.a(arrayList, j12);
                }
                if (zB0) {
                    c0996g.a(arrayList, j10);
                } else {
                    c0996g.a(arrayList, C2215h.f21109t);
                }
            } else {
                if (zB0) {
                    c0996g.a(arrayList, j10);
                }
                if (arrayList.size() == 0) {
                    c0996g.a(arrayList, MiCameraCompat.instance().getDefaultSteamConfigurationsTag());
                }
            }
            if (arrayList.size() == 0) {
                c0996g.f7259c.put(i10, P());
                i11 = i10;
            } else {
                StreamConfiguration[] streamConfigurationArr = (StreamConfiguration[]) arrayList.toArray(new StreamConfiguration[0]);
                CameraCharacteristics.Key<StreamConfigurationDuration[]> key = C2698a.b;
                CameraCharacteristics cameraCharacteristics = c0996g.d;
                StreamConfigurationDuration[] streamConfigurationDurationArr = (StreamConfigurationDuration[]) cameraCharacteristics.get(key);
                StreamConfigurationDuration[] streamConfigurationDurationArr2 = (StreamConfigurationDuration[]) cameraCharacteristics.get(C2698a.f22413c);
                StreamConfiguration[] streamConfigurationArr2 = (StreamConfiguration[]) cameraCharacteristics.get(C2698a.d);
                StreamConfigurationDuration[] streamConfigurationDurationArr3 = (StreamConfigurationDuration[]) cameraCharacteristics.get(C2698a.e);
                StreamConfigurationDuration[] streamConfigurationDurationArr4 = (StreamConfigurationDuration[]) cameraCharacteristics.get(C2698a.f22414f);
                StreamConfiguration[] streamConfigurationArr3 = (StreamConfiguration[]) cameraCharacteristics.get(C2698a.f22415g);
                StreamConfigurationDuration[] streamConfigurationDurationArr5 = (StreamConfigurationDuration[]) cameraCharacteristics.get(C2698a.f22416h);
                StreamConfigurationDuration[] streamConfigurationDurationArr6 = (StreamConfigurationDuration[]) cameraCharacteristics.get(C2698a.f22417i);
                StreamConfiguration[] streamConfigurationArr4 = (StreamConfiguration[]) cameraCharacteristics.get(C2698a.f22418j);
                StreamConfigurationDuration[] streamConfigurationDurationArr7 = (StreamConfigurationDuration[]) cameraCharacteristics.get(C2698a.f22419k);
                StreamConfigurationDuration[] streamConfigurationDurationArr8 = (StreamConfigurationDuration[]) cameraCharacteristics.get(C2698a.f22420l);
                HighSpeedVideoConfiguration[] highSpeedVideoConfigurationArr = (HighSpeedVideoConfiguration[]) cameraCharacteristics.get(C2698a.f22412a);
                ReprocessFormatsMap reprocessFormatsMap = (ReprocessFormatsMap) cameraCharacteristics.get(C2698a.f22421m);
                int i12 = Build.VERSION.SDK_INT;
                boolean z7 = true;
                if (i12 > 35 || (i12 == 35 && Build.VERSION.PREVIEW_SDK_INT > 0)) {
                    clsArr = new Class[]{StreamConfiguration[].class, StreamConfigurationDuration[].class, StreamConfigurationDuration[].class, StreamConfiguration[].class, StreamConfigurationDuration[].class, StreamConfigurationDuration[].class, StreamConfiguration[].class, StreamConfigurationDuration[].class, StreamConfigurationDuration[].class, StreamConfiguration[].class, StreamConfigurationDuration[].class, StreamConfigurationDuration[].class, StreamConfiguration[].class, StreamConfigurationDuration[].class, StreamConfigurationDuration[].class, StreamConfiguration[].class, StreamConfigurationDuration[].class, StreamConfigurationDuration[].class, HighSpeedVideoConfiguration[].class, ReprocessFormatsMap.class, Boolean.TYPE};
                } else if (i12 == 35 || ((i12 == 34 && Build.VERSION.PREVIEW_SDK_INT > 0) || i12 == 34 || (i12 == 33 && Build.VERSION.PREVIEW_SDK_INT > 0))) {
                    z4 = false;
                    clsArr = new Class[]{StreamConfiguration[].class, StreamConfigurationDuration[].class, StreamConfigurationDuration[].class, StreamConfiguration[].class, StreamConfigurationDuration[].class, StreamConfigurationDuration[].class, StreamConfiguration[].class, StreamConfigurationDuration[].class, StreamConfigurationDuration[].class, StreamConfiguration[].class, StreamConfigurationDuration[].class, StreamConfigurationDuration[].class, StreamConfiguration[].class, StreamConfigurationDuration[].class, StreamConfigurationDuration[].class, HighSpeedVideoConfiguration[].class, ReprocessFormatsMap.class, Boolean.TYPE};
                    declaredConstructor = StreamConfigurationMap.class.getDeclaredConstructor(clsArr);
                    if (declaredConstructor != null) {
                        android.util.Log.w("CameraConstructCompat", "Failed to construct config map: null ctor");
                        c0996g = this;
                        streamConfigurationMap = null;
                        i11 = i10;
                        c0996g.f7259c.put(i11, streamConfigurationMap);
                    } else {
                        declaredConstructor.setAccessible(true);
                        if ((i12 > 35 || (i12 == 35 && Build.VERSION.PREVIEW_SDK_INT > 0)) ? true : z4) {
                            objNewInstance = declaredConstructor.newInstance(streamConfigurationArr, streamConfigurationDurationArr, streamConfigurationDurationArr2, streamConfigurationArr2, streamConfigurationDurationArr3, streamConfigurationDurationArr4, streamConfigurationArr3, streamConfigurationDurationArr5, streamConfigurationDurationArr6, streamConfigurationArr4, streamConfigurationDurationArr7, streamConfigurationDurationArr8, null, null, null, null, null, null, highSpeedVideoConfigurationArr, reprocessFormatsMap, Boolean.TRUE);
                        } else {
                            if (!((i12 == 35 || (i12 == 34 && Build.VERSION.PREVIEW_SDK_INT > 0)) ? true : z4)) {
                                if (i12 != 34 && (i12 != 33 || Build.VERSION.PREVIEW_SDK_INT <= 0)) {
                                    z7 = z4;
                                }
                                objNewInstance = z7 ? declaredConstructor.newInstance(streamConfigurationArr, streamConfigurationDurationArr, streamConfigurationDurationArr2, streamConfigurationArr2, streamConfigurationDurationArr3, streamConfigurationDurationArr4, streamConfigurationArr3, streamConfigurationDurationArr5, streamConfigurationDurationArr6, streamConfigurationArr4, streamConfigurationDurationArr7, streamConfigurationDurationArr8, null, null, null, highSpeedVideoConfigurationArr, reprocessFormatsMap, Boolean.TRUE) : declaredConstructor.newInstance(streamConfigurationArr, streamConfigurationDurationArr, streamConfigurationDurationArr2, streamConfigurationArr2, streamConfigurationDurationArr3, streamConfigurationDurationArr4, streamConfigurationArr3, streamConfigurationDurationArr5, streamConfigurationDurationArr6, streamConfigurationArr4, streamConfigurationDurationArr7, streamConfigurationDurationArr8, highSpeedVideoConfigurationArr, reprocessFormatsMap, Boolean.TRUE);
                            }
                        }
                        streamConfigurationMap = (StreamConfigurationMap) objNewInstance;
                        c0996g = this;
                        i11 = i10;
                        c0996g.f7259c.put(i11, streamConfigurationMap);
                    }
                } else {
                    clsArr = new Class[]{StreamConfiguration[].class, StreamConfigurationDuration[].class, StreamConfigurationDuration[].class, StreamConfiguration[].class, StreamConfigurationDuration[].class, StreamConfigurationDuration[].class, StreamConfiguration[].class, StreamConfigurationDuration[].class, StreamConfigurationDuration[].class, StreamConfiguration[].class, StreamConfigurationDuration[].class, StreamConfigurationDuration[].class, HighSpeedVideoConfiguration[].class, ReprocessFormatsMap.class, Boolean.TYPE};
                }
                z4 = false;
                declaredConstructor = StreamConfigurationMap.class.getDeclaredConstructor(clsArr);
                if (declaredConstructor != null) {
                }
            }
        } else {
            i11 = i10;
        }
        return c0996g.f7259c.get(i11);
    }

    public final int R() {
        if (this.f7415x == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20960Q3;
            if (B0(j10.b())) {
                Integer num = (Integer) d6.K.g(this.d, j10, d6.K.f20871a);
                this.f7415x = Integer.valueOf(num != null ? num.intValue() : 0);
            } else {
                this.f7415x = 0;
            }
        }
        return this.f7415x.intValue();
    }

    public final int S() {
        if (this.f7325l == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20964R2;
            Integer num = B0(j10.b()) ? (Integer) d6.K.g(this.d, j10, d6.K.f20871a) : null;
            this.f7325l = Integer.valueOf(num != null ? num.intValue() : 0);
            Log.d("CameraCapabilities", "mNightFallbackMask: " + Integer.toHexString(this.f7325l.intValue()), new Object[0]);
        }
        return this.f7325l.intValue();
    }

    public final int[] T() {
        Boolean bool = this.f7355p0;
        if (bool != null && !bool.booleanValue()) {
            return new int[0];
        }
        if (this.f7355p0 == null) {
            Boolean boolValueOf = Boolean.valueOf(B0(C2215h.f20894D.b()));
            this.f7355p0 = boolValueOf;
            if (!boolValueOf.booleanValue()) {
                return new int[0];
            }
        }
        if (this.f7363q0 == null) {
            this.f7363q0 = (int[]) d6.K.g(this.d, C2215h.f20894D, 57005);
        }
        int[] iArr = this.f7363q0;
        return (iArr == null || iArr.length <= 0) ? new int[0] : iArr;
    }

    public final int U() {
        if (this.f7309j == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21007a2;
            Integer num = B0(j10.b()) ? (Integer) d6.K.g(this.d, j10, d6.K.f20871a) : null;
            this.f7309j = Integer.valueOf(num == null ? 0 : num.intValue());
        }
        return this.f7309j.intValue();
    }

    public final int V() {
        if (this.f7339n == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21049i3;
            if (B0(j10.b())) {
                Integer num = (Integer) d6.K.g(this.d, j10, 57005);
                this.f7339n = Integer.valueOf(num != null ? num.intValue() : 0);
            } else {
                this.f7339n = 0;
            }
        }
        return this.f7339n.intValue();
    }

    public final int W() {
        if (this.f7401v == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21072m3;
            if (B0(j10.b())) {
                Integer num = (Integer) d6.K.g(this.d, j10, 57005);
                this.f7401v = Integer.valueOf(num != null ? num.intValue() : 0);
            } else {
                this.f7401v = 0;
            }
        }
        return this.f7401v.intValue();
    }

    public final int X() {
        if (this.f7357p2 == null) {
            d6.J<CameraCharacteristics.Key<int[]>> j10 = C2215h.f21055j3;
            if (B0(j10.b())) {
                int[] iArr = (int[]) d6.K.g(this.d, j10, d6.K.f20871a);
                this.f7357p2 = Integer.valueOf(iArr != null ? iArr[38] : 0);
            } else {
                this.f7357p2 = 0;
            }
        }
        return this.f7357p2.intValue();
    }

    public final int[] Y() {
        if (this.f7387t0 == null) {
            this.f7387t0 = (int[]) this.d.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        }
        return this.f7387t0;
    }

    public final Range<Integer>[] Z(Size size) {
        List<I0> listV;
        e6.r[] rVarArrO;
        e6.q[] qVarArrN;
        Range<Integer>[] highSpeedVideoFpsRangesFor = P().getHighSpeedVideoFpsRangesFor(size);
        ArrayList arrayList = new ArrayList();
        if (C3594c.f29863i) {
            if (B0(C2215h.f21035g0.b()) && (qVarArrN = N()) != null) {
                for (e6.q qVar : qVarArrN) {
                    if (size != null && size.getWidth() == qVar.f21640a && size.getHeight() == qVar.b) {
                        int i10 = qVar.f21641c;
                        arrayList.add(new Range(Integer.valueOf(i10), Integer.valueOf(i10)));
                    }
                }
            }
            if (B0(C2215h.f21040h0.b()) && (rVarArrO = O()) != null) {
                for (e6.r rVar : rVarArrO) {
                    if (size != null && size.getWidth() == rVar.f21642a && size.getHeight() == rVar.b) {
                        arrayList.add(new Range(Integer.valueOf(rVar.f21643c), Integer.valueOf(rVar.d)));
                    }
                }
            }
        } else {
            if (!s0() || (listV = v()) == null || listV.isEmpty()) {
                return highSpeedVideoFpsRangesFor;
            }
            for (I0 i02 : listV) {
                if (size != null && size.equals(i02.f6776a)) {
                    arrayList.add(i02.b);
                }
            }
        }
        if (highSpeedVideoFpsRangesFor != null) {
            Collections.addAll(arrayList, highSpeedVideoFpsRangesFor);
        }
        return (Range[]) arrayList.toArray(new Range[arrayList.size()]);
    }

    public final void a(ArrayList arrayList, d6.J j10) {
        if (j10 == null) {
            Log.w("CameraCapabilities", "addStreamConfigurationToList: but the key is null!", new Object[0]);
            return;
        }
        StreamConfiguration[] streamConfigurationArr = (StreamConfiguration[]) d6.K.g(this.d, j10, 47806);
        if (streamConfigurationArr == null) {
            Log.w("CameraCapabilities", "addStreamConfigurationToList: " + j10.b() + "'s configurations is null!", new Object[0]);
            return;
        }
        arrayList.addAll(Arrays.asList(streamConfigurationArr));
        Log.d("CameraCapabilities", "addStreamConfigurationToList: " + j10.b() + ": size = " + streamConfigurationArr.length, new Object[0]);
    }

    public final Size[] a0() {
        e6.r[] rVarArrO;
        e6.q[] qVarArrN;
        if (this.f7326l0 == null) {
            Size[] highSpeedVideoSizes = P().getHighSpeedVideoSizes();
            ArrayList arrayList = new ArrayList();
            if (C3594c.f29863i) {
                if (B0(C2215h.f21035g0.b()) && (qVarArrN = N()) != null) {
                    for (e6.q qVar : qVarArrN) {
                        Size size = new Size(qVar.f21640a, qVar.b);
                        if (!arrayList.contains(size)) {
                            arrayList.add(size);
                        }
                    }
                }
                if (B0(C2215h.f21040h0.b()) && (rVarArrO = O()) != null) {
                    for (e6.r rVar : rVarArrO) {
                        Size size2 = new Size(rVar.f21642a, rVar.b);
                        if (!arrayList.contains(size2)) {
                            arrayList.add(size2);
                        }
                    }
                }
                if (highSpeedVideoSizes != null) {
                    for (Size size3 : highSpeedVideoSizes) {
                        if (!arrayList.contains(size3)) {
                            arrayList.add(size3);
                        }
                    }
                }
                this.f7326l0 = (Size[]) arrayList.toArray(new Size[0]);
            } else {
                List<I0> listV = v();
                if (!s0() || listV == null || listV.isEmpty()) {
                    this.f7326l0 = highSpeedVideoSizes;
                } else {
                    Iterator<I0> it = listV.iterator();
                    while (it.hasNext()) {
                        Size size4 = it.next().f6776a;
                        if (!arrayList.contains(size4)) {
                            arrayList.add(size4);
                        }
                    }
                    if (highSpeedVideoSizes != null) {
                        for (Size size5 : highSpeedVideoSizes) {
                            if (!arrayList.contains(size5)) {
                                arrayList.add(size5);
                            }
                        }
                    }
                    this.f7326l0 = (Size[]) arrayList.toArray(new Size[0]);
                }
            }
        }
        return this.f7326l0;
    }

    public final List<Size> b0(int i10, int i11) {
        String strF = A.S.f(i11, "_", i10);
        HashMap<String, List<Size>> map = this.f7293h;
        if (map.containsKey(strF)) {
            return map.get(strF);
        }
        StreamConfigurationMap streamConfigurationMapQ = Q(i11);
        if (streamConfigurationMapQ == null) {
            map.put(strF, new ArrayList(0));
            return map.get(strF);
        }
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.o6()) {
            ArrayList arrayListB = b(streamConfigurationMapQ.getOutputSizes(i10));
            map.put(strF, arrayListB);
            return arrayListB;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(b(streamConfigurationMapQ.getHighResolutionOutputSizes(i10)));
        arrayList.addAll(b(streamConfigurationMapQ.getOutputSizes(i10)));
        map.put(strF, arrayList);
        return arrayList;
    }

    @SuppressLint({"ClassSimpleName"})
    public final List c0(int i10, Class cls) {
        String str = i10 + "_" + cls;
        HashMap<String, List<Size>> map = this.f7293h;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        StreamConfigurationMap streamConfigurationMapQ = Q(i10);
        if (streamConfigurationMapQ == null) {
            StringBuilder sbI = A.N.i("get supported output sizes, return empty list for key: ", str, ", camera id: ");
            sbI.append(this.e);
            Log.w("CameraCapabilities", sbI.toString(), new Object[0]);
            map.put(str, new ArrayList(0));
            return map.get(str);
        }
        LogC.v("CameraCapabilities", "get output sizes class:".concat(cls.getSimpleName()), new Object[0]);
        Size[] outputSizes = streamConfigurationMapQ.getOutputSizes(cls);
        if (android.util.Log.isLoggable("OUTPUT_SIZE", 2) && LogUtil.isDebugOsBuild()) {
            Log.d("CameraCapabilities", "==================support output size list:=======================", new Object[0]);
            Log.d("CameraCapabilities", Arrays.toString(outputSizes), new Object[0]);
        }
        ArrayList arrayListB = b(outputSizes);
        map.put(str, arrayListB);
        return arrayListB;
    }

    public final int d() {
        if (this.f7332m == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20918H3;
            Integer num = B0(j10.b()) ? (Integer) d6.K.g(this.d, j10, 57005) : null;
            this.f7332m = Integer.valueOf(num == null ? 0 : num.intValue());
        }
        return this.f7332m.intValue();
    }

    public final List<Size> d0(int i10) {
        HashMap<Integer, List<Size>> map = this.f7267d1;
        if (map.containsKey(Integer.valueOf(i10))) {
            return map.get(Integer.valueOf(i10));
        }
        ArrayList arrayList = new ArrayList();
        for (d6.J<CameraCharacteristics.Key<StreamConfiguration[]>> j10 : f7052S6) {
            if (B0(j10.b())) {
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.r1() || !j10.b().equals(C2215h.f21109t.b())) {
                    StreamConfiguration[] streamConfigurationArr = (StreamConfiguration[]) d6.K.g(this.d, j10, d6.K.f20871a);
                    if (streamConfigurationArr != null) {
                        for (StreamConfiguration streamConfiguration : streamConfigurationArr) {
                            if (streamConfiguration.getFormat() == i10 && streamConfiguration.isOutput()) {
                                arrayList.add(streamConfiguration.getSize());
                            }
                        }
                    }
                } else {
                    Log.d("CameraCapabilities", "skip SCALER_AVAILABLE_STREAM_CONFIGURATIONS", new Object[0]);
                }
            }
        }
        Locale locale = Locale.ENGLISH;
        LogP.i("CameraCapabilities", "format " + i10 + "  OutputStreamSizes.size() = " + arrayList.size());
        map.put(Integer.valueOf(i10), arrayList);
        return arrayList;
    }

    public final int e0() {
        if (this.f7346o == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21083o3;
            if (B0(j10.b())) {
                Integer num = (Integer) d6.K.g(this.d, j10, 57005);
                this.f7346o = Integer.valueOf(num != null ? num.intValue() : 0);
            } else {
                this.f7346o = 0;
            }
        }
        return this.f7346o.intValue();
    }

    public final Integer[] f0() {
        if (this.f7151M2 == null) {
            d6.J<CameraCharacteristics.Key<Integer[]>> j10 = C2215h.f21016c1;
            if (B0(j10.b())) {
                Integer[] numArr = (Integer[]) d6.K.g(this.d, j10, 47806);
                if (numArr == null || numArr.length <= 1 || numArr[0].intValue() != 2) {
                    this.f7151M2 = new Integer[0];
                } else {
                    Log.w("CameraCapabilities", "isV2CustomSizes version = " + numArr[1], new Object[0]);
                    this.f7151M2 = numArr;
                }
            } else {
                Log.w("CameraCapabilities", "isV2CustomSizes SPECIAL_VIDEOSIZE is not defined", new Object[0]);
                this.f7151M2 = new Integer[0];
            }
        }
        return this.f7151M2;
    }

    public final int g(boolean z4) {
        if (this.e2 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20932L0;
            if (B0(j10.b())) {
                this.e2 = (Byte) d6.K.g(this.d, j10, 47806);
            }
        }
        Byte b = this.e2;
        if (b != null) {
            return (z4 ? b.byteValue() : b.byteValue()) & 15;
        }
        return 0;
    }

    public final int g0() {
        if (this.f7251a5 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20913G3;
            if (B0(j10.b())) {
                Integer num = (Integer) d6.K.g(this.d, j10, d6.K.f20871a);
                this.f7251a5 = Integer.valueOf(num != null ? num.intValue() : 0);
            } else {
                this.f7251a5 = 0;
            }
        }
        return this.f7251a5.intValue();
    }

    public final int h() {
        if (this.f7327l2 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21074n0;
            if (B0(j10.b())) {
                Integer num = (Integer) d6.K.g(this.d, j10, d6.K.f20871a);
                Log.d("CameraCapabilities", A.W.e("getAiShutterSupport support is ", num), new Object[0]);
                this.f7327l2 = Integer.valueOf(num != null ? num.intValue() : 0);
            } else {
                Log.d("CameraCapabilities", "getAiShutterSupport not defined", new Object[0]);
                this.f7327l2 = 0;
            }
        }
        return this.f7327l2.intValue();
    }

    public final List<Size> h0() {
        int[] iArr;
        if (this.f7106G2 == null) {
            d6.J<CameraCharacteristics.Key<int[]>> j10 = C2215h.f20986W0;
            if (!B0(j10.b()) || (iArr = (int[]) d6.K.g(this.d, j10, 47806)) == null) {
                this.f7106G2 = Collections.emptyList();
            } else {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < iArr.length; i10 += 2) {
                    arrayList.add(new Size(iArr[i10], iArr[i10 + 1]));
                }
                this.f7106G2 = arrayList;
            }
        }
        return this.f7106G2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i() {
        if (this.f7328l3 == null) {
            if (n0()) {
                d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21022d2;
                if (B0(j10.b())) {
                    Integer num = (Integer) d6.K.g(this.d, j10, 47806);
                    this.f7328l3 = Integer.valueOf(num != null ? num.intValue() : 0);
                } else {
                    this.f7328l3 = 0;
                }
            }
        }
        return this.f7328l3.intValue();
    }

    public final int i0() {
        if (this.f7427y5 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20979U3;
            if (B0(j10.b())) {
                Integer num = (Integer) d6.K.g(this.d, j10, d6.K.f20871a);
                if (num != null) {
                    Integer numValueOf = Integer.valueOf((num.intValue() >> 8) & 255);
                    this.f7427y5 = numValueOf;
                    return numValueOf.intValue();
                }
            }
            this.f7427y5 = 30;
        }
        return this.f7427y5.intValue();
    }

    public final Integer[] j() {
        if (this.x6 == null) {
            if (B0(C2215h.f21033f4.b())) {
                Integer[] numArr = (Integer[]) d6.K.g(this.d, C2215h.f21033f4, 47806);
                if (numArr == null || numArr.length == 0) {
                    this.x6 = new Integer[0];
                } else {
                    this.x6 = numArr;
                }
            } else {
                this.x6 = new Integer[0];
            }
        }
        return this.x6;
    }

    public final boolean j0(int i10) {
        if (this.f7105G1 == null) {
            this.f7105G1 = new HashMap<>();
        }
        Boolean bool = this.f7105G1.get(Integer.valueOf(i10));
        if (bool == null) {
            bool = Boolean.FALSE;
            Integer[] numArrT = t();
            if (numArrT.length > 0 && numArrT.length % 2 == 0) {
                int i11 = 0;
                while (true) {
                    if (i11 >= numArrT.length) {
                        break;
                    }
                    if (numArrT[i11].intValue() == i10) {
                        bool = Boolean.TRUE;
                        break;
                    }
                    i11 += 2;
                }
            }
            this.f7105G1.put(Integer.valueOf(i10), bool);
        }
        return bool.booleanValue();
    }

    public final int k() {
        if (this.f7393u == null) {
            int iN = n();
            if (iN >= 5) {
                this.f7393u = Integer.valueOf(iN >> 5);
            } else {
                this.f7393u = 1;
            }
        }
        return this.f7393u.intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k0() {
        if (this.f7121I2 == null) {
            d6.J<CameraCharacteristics.Key<Size[]>> j10 = C2215h.f21006a1;
            if (B0(j10.b())) {
                d6.J<CameraCharacteristics.Key<Size[]>> j11 = C2215h.f21011b1;
                if (B0(j11.b())) {
                    CameraCharacteristics cameraCharacteristics = this.d;
                    Size[] sizeArr = (Size[]) d6.K.g(cameraCharacteristics, j10, 57005);
                    Size[] sizeArr2 = (Size[]) d6.K.g(cameraCharacteristics, j11, 57005);
                    this.f7121I2 = Boolean.valueOf(sizeArr != null && sizeArr.length > 0 && sizeArr2 != null && sizeArr2.length > 0);
                } else {
                    this.f7121I2 = Boolean.FALSE;
                }
            }
        }
        return this.f7121I2.booleanValue();
    }

    public final byte l() {
        if (this.f7424y2 == null) {
            this.f7424y2 = (byte) 0;
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20882A2;
            if (B0(j10.b())) {
                Byte b = (Byte) d6.K.g(this.d, j10, 57005);
                this.f7424y2 = Byte.valueOf(b != null ? b.byteValue() : (byte) 0);
            }
        }
        return this.f7424y2.byteValue();
    }

    public final boolean l0() {
        if (this.f7129J2 == null) {
            if (B0(C2215h.f21031f2.b())) {
                e6.g[] gVarArrA = e6.g.a(this.d);
                this.f7129J2 = Boolean.valueOf(gVarArrA != null && gVarArrA.length > 0);
            } else {
                this.f7129J2 = Boolean.FALSE;
            }
        }
        return this.f7129J2.booleanValue();
    }

    public final int m() {
        if (this.f7386t == null) {
            int iN = n();
            if (iN >= 5) {
                this.f7386t = Integer.valueOf(iN & 31);
            } else {
                this.f7386t = Integer.valueOf(iN);
            }
            if (this.f7386t.intValue() < 0) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                this.f7386t = 2;
            }
        }
        return this.f7386t.intValue();
    }

    public final boolean m0(String str) {
        HashSet<String> hashSet = this.f7286g;
        return hashSet != null && hashSet.contains(str);
    }

    public final int n() {
        if (this.f7261c1 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20976U;
            Byte b = B0(j10.b()) ? (Byte) d6.K.g(this.d, j10, d6.K.f20871a) : null;
            this.f7261c1 = Integer.valueOf(b != null ? b.byteValue() : (byte) -1);
        }
        return this.f7261c1.intValue();
    }

    public final boolean n0() {
        if (this.f7411w2 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21041h1;
            if (B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(this.d, j10, 47806);
                this.f7411w2 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                this.f7411w2 = Boolean.FALSE;
            }
        }
        return this.f7411w2.booleanValue();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r12v10, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r12v8, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r12v9, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    public final C3596a o() {
        int i10;
        C3596a c3596a = this.f7069B5;
        if (c3596a != null) {
            return c3596a;
        }
        d6.J<CameraCharacteristics.Key<byte[]>> j10 = C2215h.f21062k4;
        int i11 = 0;
        if (!B0(j10.b())) {
            LogC.v("CameraCapabilities", "getBokehCapsInfo: PORTRAIT_BOKEH_CAPS_INFO do not support", new Object[0]);
            return null;
        }
        if (this.f7133J6 == null) {
            byte[] bArr = (byte[]) d6.K.g(this.d, j10, 57005);
            if (bArr == null) {
                bArr = new byte[0];
            }
            this.f7133J6 = bArr;
        }
        byte[] bArr2 = this.f7133J6;
        if (bArr2 == null || bArr2.length == 0) {
            LogC.v("CameraCapabilities", "getBokehCapsInfo: portraitBokehCapsInfo is null", new Object[0]);
            return null;
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr2).order(ByteOrder.nativeOrder());
        int i12 = byteBufferOrder.getInt();
        int i13 = byteBufferOrder.getInt();
        int i14 = byteBufferOrder.getInt();
        int i15 = byteBufferOrder.getInt();
        int i16 = byteBufferOrder.getInt();
        int i17 = byteBufferOrder.getInt();
        LogC.v("CameraCapabilities", C0644w3.i("getBokehCapsInfo: mask = ", i12), new Object[0]);
        LogC.v("CameraCapabilities", "getBokehCapsInfo: version = " + i13, new Object[0]);
        LogC.v("CameraCapabilities", "getBokehCapsInfo: length = " + i14, new Object[0]);
        LogC.v("CameraCapabilities", "getBokehCapsInfo: crc32 = " + i15, new Object[0]);
        LogC.v("CameraCapabilities", "getBokehCapsInfo: numMax = " + i16, new Object[0]);
        LogC.v("CameraCapabilities", "getBokehCapsInfo: num = " + i17, new Object[0]);
        float f10 = byteBufferOrder.getFloat();
        LogC.v("CameraCapabilities", A.S.e(f10, "getBokehCapsInfo: defaultZoom = "), new Object[0]);
        C3596a c3596a2 = new C3596a();
        c3596a2.f29880m = 92;
        c3596a2.f29881n = 126;
        c3596a2.f29871a = i12;
        c3596a2.b = i13;
        c3596a2.f29872c = i14;
        c3596a2.d = i15;
        c3596a2.e = i16;
        c3596a2.f29873f = i17;
        c3596a2.f29874g = f10;
        c3596a2.f29875h = new ArrayList<>();
        ArrayList<w9.b> arrayList = new ArrayList<>();
        int iPosition = byteBufferOrder.position();
        ArrayList arrayList2 = new ArrayList();
        for (int i18 = 0; i18 < i17; i18++) {
            w9.b bVar = new w9.b();
            float f11 = byteBufferOrder.getFloat();
            if (f11 != 0.0f) {
                bVar.f29886a = f11;
                arrayList2.add(Float.valueOf(f11));
            }
            arrayList.add(bVar);
        }
        LogC.v("CameraCapabilities", "getBokehCapsInfo: zoomStart = " + Arrays.toString(arrayList2.stream().toArray()), new Object[0]);
        c3596a2.f29875h = arrayList;
        int i19 = i16 * 4;
        byteBufferOrder.position(iPosition + i19);
        int iPosition2 = byteBufferOrder.position();
        ArrayList arrayList3 = new ArrayList();
        for (int i20 = 0; i20 < i17; i20++) {
            float f12 = byteBufferOrder.getFloat();
            LogC.v("CameraCapabilities", "getBokehCapsInfo: i = " + i20 + "  setZoomFocalEnd\u3000= " + f12, new Object[0]);
            if (f12 != 0.0f) {
                c3596a2.f29875h.get(i20).b = f12;
                arrayList3.add(Float.valueOf(f12));
            }
        }
        LogC.v("CameraCapabilities", "getBokehCapsInfo: zoomEnd = " + Arrays.toString(arrayList3.stream().toArray()), new Object[0]);
        byteBufferOrder.position(iPosition2 + i19);
        int iPosition3 = byteBufferOrder.position();
        ArrayList arrayList4 = new ArrayList();
        for (int i21 = 0; i21 < i17; i21++) {
            float f13 = byteBufferOrder.getFloat();
            LogC.v("CameraCapabilities", "getBokehCapsInfo: i = " + i21 + "  setEquivalentFocalLength135\u3000= " + f13, new Object[0]);
            if (f13 != 0.0f) {
                c3596a2.f29875h.get(i21).f29887c = f13;
                arrayList4.add(Float.valueOf(f13));
            }
        }
        LogC.v("CameraCapabilities", "getBokehCapsInfo: equivalentFocalLengthList = " + Arrays.toString(arrayList4.stream().toArray()), new Object[0]);
        byteBufferOrder.position(iPosition3 + i19);
        int iPosition4 = byteBufferOrder.position();
        for (int i22 = 0; i22 < i17; i22++) {
            int i23 = byteBufferOrder.getInt();
            LogC.v("CameraCapabilities", B2.e(i22, i23, "getBokehCapsInfo: i = ", "  zoomFocalGroup\u3000= "), new Object[0]);
            if (i23 != 0) {
                c3596a2.f29875h.get(i22).d = i23;
            }
        }
        byteBufferOrder.position(iPosition4 + i19);
        int iPosition5 = byteBufferOrder.position();
        for (int i24 = 0; i24 < i17; i24++) {
            int i25 = byteBufferOrder.getInt();
            LogC.v("CameraCapabilities", B2.e(i24, i25, "getBokehCapsInfo: i = ", "  isSupportZoom\u3000= "), new Object[0]);
            if (i25 != 0) {
                c3596a2.f29875h.get(i24).e = i25;
            }
        }
        byteBufferOrder.position(iPosition5 + i19);
        byteBufferOrder.position();
        int i26 = byteBufferOrder.getInt();
        LogC.v("CameraCapabilities", C0644w3.i("getBokehCapsInfo: madridModeListMax = ", i26), new Object[0]);
        int iPosition6 = byteBufferOrder.position();
        int i27 = 0;
        while (i27 < i17) {
            ArrayList<Integer> arrayList5 = new ArrayList<>();
            for (int i28 = i11; i28 < i26; i28++) {
                int i29 = byteBufferOrder.getInt();
                if (i29 != -1 && !arrayList5.contains(Integer.valueOf(i29))) {
                    arrayList5.add(Integer.valueOf(i29));
                }
            }
            c3596a2.f29875h.get(i27).f29888f = arrayList5;
            StringBuilder sbG = Mf.f.g(i27, "getBokehCapsInfo: i = ", "  setMadridModeList\u3000temp = ");
            sbG.append(Arrays.toString(arrayList5.toArray()));
            LogC.v("CameraCapabilities", sbG.toString(), new Object[0]);
            i27++;
            i11 = 0;
        }
        int i30 = i16 * i26 * 4;
        byteBufferOrder.position(iPosition6 + i30);
        int iPosition7 = byteBufferOrder.position();
        for (int i31 = 0; i31 < i17; i31++) {
            int i32 = byteBufferOrder.getInt();
            LogC.v("CameraCapabilities", B2.e(i31, i32, "getBokehCapsInfo: i = ", "  setDefaultMadridMode\u3000= "), new Object[0]);
            if (i32 != 0) {
                c3596a2.f29875h.get(i31).f29889g = i32;
            }
        }
        byteBufferOrder.position(iPosition7 + i19);
        byteBufferOrder.position();
        int i33 = byteBufferOrder.getInt();
        LogC.v("CameraCapabilities", C0644w3.i("getBokehCapsInfo: apertureListMax = ", i33), new Object[0]);
        int iPosition8 = byteBufferOrder.position();
        for (int i34 = 0; i34 < i17; i34++) {
            ArrayList<Float> arrayList6 = new ArrayList<>();
            for (int i35 = 0; i35 < i33; i35++) {
                float f14 = byteBufferOrder.getFloat();
                if (f14 == 1000.0f) {
                    c3596a2.f29875h.get(i34).f29893k = true;
                } else if (f14 != 0.0f) {
                    arrayList6.add(Float.valueOf(f14));
                }
            }
            StringBuilder sbG2 = Mf.f.g(i34, "getBokehCapsInfo: i = ", "  setApertures\u3000= ");
            sbG2.append(Arrays.toString(arrayList6.toArray()));
            LogC.v("CameraCapabilities", sbG2.toString(), new Object[0]);
            c3596a2.f29875h.get(i34).f29890h = arrayList6;
        }
        byteBufferOrder.position((i33 * i16 * 4) + iPosition8);
        int iPosition9 = byteBufferOrder.position();
        int i36 = 0;
        while (i36 < i17) {
            ArrayList<Integer> arrayList7 = c3596a2.f29875h.get(i36).f29888f;
            StringBuilder sbG3 = Mf.f.g(i36, "getBokehCapsInfo: i = ", "  apertureDefault\u3000madridModeList = ");
            sbG3.append(Arrays.toString(arrayList7.toArray()));
            LogC.v("CameraCapabilities", sbG3.toString(), new Object[0]);
            int size = arrayList7.size();
            HashMap<Integer, Float> map = new HashMap<>();
            int i37 = 0;
            while (i37 < i26) {
                int i38 = i26;
                float f15 = byteBufferOrder.getFloat();
                int i39 = i16;
                int i40 = i17;
                int i41 = i13;
                LogC.v("CameraCapabilities", "j = " + i37 + " ; " + f15, new Object[0]);
                if (f15 > 0.0f && i37 < size) {
                    map.put(arrayList7.get(i37), Float.valueOf(f15));
                }
                i37++;
                i26 = i38;
                i16 = i39;
                i17 = i40;
                i13 = i41;
            }
            int i42 = i26;
            StringBuilder sbG4 = Mf.f.g(i36, "getBokehCapsInfo: i = ", " ；");
            sbG4.append(Arrays.toString(map.keySet().toArray(new Integer[0])));
            LogC.v("CameraCapabilities", sbG4.toString(), new Object[0]);
            LogC.v("CameraCapabilities", "getBokehCapsInfo: i = " + i36 + " ；" + Arrays.toString(map.values().toArray(new Float[0])), new Object[0]);
            c3596a2.f29875h.get(i36).f29891i = map;
            i36++;
            i26 = i42;
            i16 = i16;
            i17 = i17;
            i13 = i13;
        }
        int i43 = i16;
        int i44 = i17;
        byteBufferOrder.position(iPosition9 + i30);
        int iPosition10 = byteBufferOrder.position();
        int i45 = i13 >= 2 ? 7 : 4;
        for (int i46 = 0; i46 < i44; i46++) {
            HashMap map2 = new HashMap();
            for (int i47 = 0; i47 < i45; i47++) {
                int i48 = byteBufferOrder.getInt();
                int i49 = byteBufferOrder.getInt();
                if (i48 != 0 && i49 != 0) {
                    map2.put(Integer.valueOf(i47), new Size(i48, i49));
                }
            }
            StringBuilder sbG5 = Mf.f.g(i46, "getBokehCapsInfo: previewSize = ", " ；");
            sbG5.append(Arrays.toString(map2.values().toArray(new Size[0])));
            LogC.v("CameraCapabilities", sbG5.toString(), new Object[0]);
            c3596a2.f29875h.get(i46).f29892j = map2;
        }
        byteBufferOrder.position((i43 * i45 * 8) + iPosition10);
        int iPosition11 = byteBufferOrder.position();
        HashMap map3 = new HashMap();
        for (int i50 = 0; i50 < i44; i50++) {
            int i51 = byteBufferOrder.getInt();
            int i52 = byteBufferOrder.getInt();
            if (i51 != 0 && i52 != 0) {
                map3.put(Integer.valueOf(i50), i51 + CloudFilterItem.FILTER_TYPE_ALL + i52);
            }
            c3596a2.f29875h.get(i50).getClass();
            StringBuilder sb2 = new StringBuilder("getBokehCapsInfo: depthOutSize = ");
            sb2.append(i50);
            sb2.append(" ；");
            sb2.append(i51);
            LogC.v("CameraCapabilities", A.M.g(sb2, CloudFilterItem.FILTER_TYPE_ALL, i52), new Object[0]);
        }
        LogC.v("CameraCapabilities", "getBokehCapsInfo: depthOutSize = " + Arrays.toString(map3.values().toArray(new String[0])), new Object[0]);
        byteBufferOrder.position((i43 * 8) + iPosition11);
        int iPosition12 = byteBufferOrder.position();
        int i53 = 0;
        for (int i54 = 0; i54 < 3; i54++) {
            if (i54 == 0) {
                i53 = byteBufferOrder.getInt();
                LogC.v("CameraCapabilities", C0644w3.i("getBokehCapsInfo: algoVendorID = ", i53), new Object[0]);
            }
        }
        c3596a2.f29876i = i53;
        byteBufferOrder.position(iPosition12 + 12);
        int iPosition13 = byteBufferOrder.position();
        int i55 = byteBufferOrder.getInt();
        int i56 = byteBufferOrder.getInt();
        c3596a2.f29877j = new Range<>(Integer.valueOf(i55), Integer.valueOf(i56));
        LogC.v("CameraCapabilities", B2.e(i55, i56, "getBokehCapsInfo: lowFps = ", " upFps = "), new Object[0]);
        byteBufferOrder.position(iPosition13 + 8);
        int iPosition14 = byteBufferOrder.position();
        int i57 = byteBufferOrder.getInt();
        c3596a2.f29878k = i57;
        LogC.v("CameraCapabilities", C0644w3.i("getBokehCapsInfo: hdrSupportMask = ", i57), new Object[0]);
        int i58 = byteBufferOrder.getInt();
        c3596a2.f29879l = i58;
        LogC.v("CameraCapabilities", C0644w3.i("getBokehCapsInfo: beautySupportMask = ", i58), new Object[0]);
        LogC.v("CameraCapabilities", B2.e(byteBufferOrder.getInt(), byteBufferOrder.getInt(), "getBokehCapsInfo: reserve1SupportMask = ", ";"), new Object[0]);
        byteBufferOrder.position(iPosition14 + 16);
        int i59 = byteBufferOrder.getInt();
        int i60 = byteBufferOrder.getInt();
        int iPosition15 = byteBufferOrder.position();
        c3596a2.f29880m = i59;
        c3596a2.f29881n = i60;
        LogC.v("CameraCapabilities", B2.e(i59, i60, "getBokehCapsInfo: sizeofBokehConfigStreamInfoList = ", ", sizeofBokehConfigRequestInfoList = "), new Object[0]);
        byteBufferOrder.position((i43 * 12) + 8 + iPosition15);
        int i61 = byteBufferOrder.getInt();
        c3596a2.f29882o = i61;
        LogC.v("CameraCapabilities", C0644w3.i("getBokehCapsInfo: halCompressBufferSupported = ", i61), new Object[0]);
        int i62 = byteBufferOrder.getInt();
        c3596a2.f29883p = i62;
        LogC.v("CameraCapabilities", C0644w3.i("getBokehCapsInfo: setAIApertureSupported = ", i62), new Object[0]);
        if (byteBufferOrder.remaining() >= 4) {
            i10 = 1;
            c3596a2.f29884q = byteBufferOrder.getInt() == 1;
        } else {
            i10 = 1;
        }
        if (byteBufferOrder.remaining() >= 4) {
            c3596a2.f29885r = byteBufferOrder.getInt() == i10 ? i10 : 0;
        }
        LogC.v("CameraCapabilities", "getBokehCapsInfo: info = " + c3596a2, new Object[0]);
        this.f7069B5 = c3596a2;
        return c3596a2;
    }

    public final boolean o0() {
        if (this.f7125I6 == null) {
            d6.J<CameraCharacteristics.Key<byte[]>> j10 = C2215h.f21062k4;
            boolean z4 = false;
            if (B0(j10.b())) {
                byte[] bArr = (byte[]) d6.K.g(this.d, j10, 57005);
                if (bArr != null && bArr.length != 0) {
                    z4 = true;
                }
                this.f7125I6 = Boolean.valueOf(z4);
            } else {
                Log.d("CameraCapabilities", "isSupportBokehCapsInfo：PORTRAIT_BOKEH_CAPS_INFO is not support", new Object[0]);
                this.f7125I6 = Boolean.FALSE;
            }
        }
        return this.f7125I6.booleanValue();
    }

    public final int[] p() {
        if (this.f7338m6 == null) {
            d6.J<CameraCharacteristics.Key<int[]>> j10 = C2215h.f20901E1;
            if (B0(j10.b())) {
                this.f7338m6 = (int[]) d6.K.g(this.d, j10, 47806);
            }
        }
        return this.f7338m6;
    }

    public final boolean p0() {
        if (this.f7140K6 == null) {
            this.f7140K6 = Boolean.TRUE;
            C3596a c3596aO = o();
            int i10 = 0;
            if (((Integer) Optional.ofNullable(c3596aO).map(new C0627t1(6)).map(new A3.U(3)).orElse(0)).intValue() != 0) {
                while (true) {
                    if (i10 < c3596aO.f29875h.size()) {
                        if (c3596aO.f29875h.get(i10).e != 1) {
                            this.f7140K6 = Boolean.FALSE;
                            break;
                        }
                        i10++;
                    } else {
                        break;
                    }
                }
            } else {
                this.f7140K6 = Boolean.FALSE;
            }
        }
        return this.f7140K6.booleanValue();
    }

    public final int q() {
        if (this.f7171P1 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21137y0;
            Integer num = B0(j10.b()) ? (Integer) d6.K.g(this.d, j10, d6.K.f20871a) : null;
            this.f7171P1 = Integer.valueOf(num == null ? -1 : num.intValue());
        }
        return this.f7171P1.intValue();
    }

    public final boolean q0() {
        if (this.f7139K5 == null) {
            d6.J<CameraCharacteristics.Key<byte[]>> j10 = C2215h.m4;
            if (B0(j10.b())) {
                byte[] bArr = (byte[]) d6.K.g(this.d, j10, 57005);
                boolean z4 = false;
                if (bArr != null && (bArr[0] & 1) == 1) {
                    z4 = true;
                }
                this.f7139K5 = Boolean.valueOf(z4);
            } else {
                this.f7139K5 = Boolean.FALSE;
            }
        }
        return this.f7139K5.booleanValue();
    }

    public final Float[] r() {
        if (this.f7161N6 == null) {
            d6.J<CameraCharacteristics.Key<Float[]>> j10 = C2215h.f21003Z3;
            Float[] fArr = B0(j10.b()) ? (Float[]) d6.K.g(this.d, j10, 47806) : null;
            if (fArr == null) {
                fArr = new Float[0];
            }
            this.f7161N6 = fArr;
        }
        return this.f7161N6;
    }

    public final boolean r0() {
        if (this.f7276e5 == null) {
            if (C3594c.f29863i) {
                DynamicRangeProfiles dynamicRangeProfilesA = C0986b.a(this.d.get(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES));
                if (dynamicRangeProfilesA == null) {
                    this.f7276e5 = Boolean.FALSE;
                } else {
                    this.f7276e5 = Boolean.valueOf(dynamicRangeProfilesA.getSupportedProfiles().contains(8L));
                }
            } else {
                this.f7276e5 = Boolean.valueOf(B0(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES.getName()));
            }
        }
        return this.f7276e5.booleanValue();
    }

    public final Byte s() {
        if (this.f7432z2 == null) {
            if (o0()) {
                List list = (List) Optional.ofNullable(o()).map(new C0737w0(8)).filter(new C0565g3(5)).map(new C0561g(8)).map(new A3.C0(4)).filter(new C0990d(0)).orElse(null);
                this.f7432z2 = Byte.valueOf(list != null ? list.stream().anyMatch(new M0.c(1)) : false ? (byte) 4 : (byte) 0);
            } else {
                d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20887B2;
                if (B0(j10.b())) {
                    Byte b = (Byte) d6.K.g(this.d, j10, 57005);
                    if (b != null && b.byteValue() > 0) {
                        bByteValue = b.byteValue();
                    }
                    this.f7432z2 = Byte.valueOf(bByteValue);
                } else {
                    this.f7432z2 = (byte) 0;
                }
            }
        }
        return this.f7432z2;
    }

    public final boolean s0() {
        return B0(C2215h.f21085p.b()) && B0(C2215h.f20985W.b());
    }

    public final Integer[] t() {
        if (this.f7154M6 == null) {
            d6.J<CameraCharacteristics.Key<Integer[]>> j10 = C2215h.f21029f0;
            Integer[] numArr = B0(j10.b()) ? (Integer[]) d6.K.g(this.d, j10, 57005) : null;
            if (numArr == null) {
                numArr = new Integer[0];
            }
            this.f7154M6 = numArr;
        }
        return this.f7154M6;
    }

    public final boolean t0() {
        if (this.f7340n0 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f20889C;
            Boolean bool = B0(j10.b()) ? (Boolean) d6.K.g(this.d, j10, 57005) : null;
            this.f7340n0 = Boolean.valueOf(bool != null && bool.booleanValue());
        }
        return this.f7340n0.booleanValue();
    }

    public final Rational u() {
        if (this.f7422y0 == null) {
            this.f7422y0 = (Rational) this.d.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP);
        }
        return this.f7422y0;
    }

    public final boolean u0() {
        if (this.f7263c3 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21127w1;
            boolean z4 = false;
            if (B0(j10.b())) {
                Integer num = (Integer) d6.K.g(this.d, j10, 47806);
                if (num != null && num.intValue() > 0) {
                    z4 = true;
                }
                this.f7263c3 = Boolean.valueOf(z4);
            } else {
                Log.d("CameraCapabilities", "isSupportPortraitMultiZoom ：tag not found", new Object[0]);
                this.f7263c3 = Boolean.FALSE;
            }
        }
        return this.f7263c3.booleanValue();
    }

    public final List<I0> v() {
        ArrayList arrayList;
        if (this.f7333m0 == null) {
            this.f7333m0 = new ArrayList();
            if (s0()) {
                d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20985W;
                int i10 = d6.K.f20871a;
                CameraCharacteristics cameraCharacteristics = this.d;
                Integer num = (Integer) d6.K.g(cameraCharacteristics, j10, i10);
                if (num != null && num.intValue() > 0) {
                    int[] iArr = (int[]) d6.K.g(cameraCharacteristics, C2215h.f21085p, i10);
                    if (iArr != null) {
                        int iIntValue = num.intValue();
                        if (iArr.length == 0) {
                            throw new IllegalArgumentException("empty buffer");
                        }
                        if (iArr.length < iIntValue * 5) {
                            throw new IllegalArgumentException("invalid buffer length " + iArr.length);
                        }
                        arrayList = new ArrayList(iIntValue);
                        int i11 = 0;
                        for (int i12 = 0; i12 < iIntValue; i12++) {
                            int i13 = iArr[i11];
                            int i14 = iArr[i11 + 1];
                            int i15 = iArr[i11 + 2];
                            int i16 = i11 + 4;
                            int i17 = iArr[i11 + 3];
                            i11 += 5;
                            arrayList.add(new I0(i13, i14, i15, i17, iArr[i16]));
                        }
                    } else {
                        arrayList = new ArrayList();
                    }
                    this.f7333m0 = arrayList;
                }
            }
        }
        return this.f7333m0;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean v0() {
        if (this.f7128J1 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21044h4;
            if (B0(j10.b())) {
                Integer num = (Integer) d6.K.g(this.d, j10, 57005);
                if (num != null) {
                    boolean z4 = (num.intValue() & 1) != 0;
                    this.f7128J1 = Boolean.valueOf(z4);
                }
            } else {
                this.f7128J1 = Boolean.FALSE;
            }
        }
        return this.f7128J1.booleanValue();
    }

    public final int w() {
        if (this.f7378s == null) {
            Integer num = (Integer) this.d.get(CameraCharacteristics.LENS_FACING);
            if (num == null) {
                return 1;
            }
            this.f7378s = num;
        }
        return this.f7378s.intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w0() {
        if (this.f7360p5 == null) {
            d6.J<CameraCharacteristics.Key<int[]>> j10 = C2215h.f20955P3;
            if (B0(j10.b())) {
                boolean z4 = d6.K.g(this.d, j10, d6.K.f20871a) != null;
                this.f7360p5 = Boolean.valueOf(z4);
            }
        }
        return this.f7360p5.booleanValue();
    }

    public final Range<Integer> x() {
        int[] iArr;
        if (this.f7103G == null) {
            CameraCharacteristics.Key key = CameraCharacteristics.SENSOR_INFO_SENSITIVITY_RANGE;
            CameraCharacteristics cameraCharacteristics = this.d;
            Range<Integer> range = (Range) cameraCharacteristics.get(key);
            this.f7103G = range;
            if (range == null) {
                this.f7103G = new Range<>(0, 0);
            }
            d6.J<CameraCharacteristics.Key<int[]>> j10 = C2215h.f20937M0;
            if (B0(j10.b()) && (iArr = (int[]) d6.K.g(cameraCharacteristics, j10, d6.K.f20871a)) != null && iArr.length == 2) {
                this.f7103G = new Range<>(Integer.valueOf(Math.min(iArr[0], ((Integer) this.f7103G.getLower()).intValue())), Integer.valueOf(Math.max(iArr[1], ((Integer) this.f7103G.getUpper()).intValue())));
            }
        }
        return this.f7103G;
    }

    public final boolean x0() {
        if (this.f7149M0 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21057k;
            if (B0(j10.b())) {
                Integer num = (Integer) d6.K.g(this.d, j10, d6.K.f20871a);
                this.f7149M0 = Boolean.valueOf(num != null && num.intValue() > 0);
            } else {
                this.f7149M0 = Boolean.FALSE;
            }
        }
        return this.f7149M0.booleanValue();
    }

    public final float y() {
        if (this.f7421y == null) {
            d6.J<CameraCharacteristics.Key<Float>> j10 = C2215h.U2;
            boolean zB0 = B0(j10.b());
            CameraCharacteristics cameraCharacteristics = this.d;
            Float f10 = zB0 ? (Float) d6.K.g(cameraCharacteristics, j10, d6.K.f20871a) : null;
            if (f10 == null) {
                f10 = (Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
            }
            this.f7421y = Float.valueOf(f10 != null ? f10.floatValue() : 1.0f);
        }
        return this.f7421y.floatValue();
    }

    public final boolean y0() {
        if (this.f7178Q0 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.b;
            if (B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(this.d, j10, d6.K.f20871a);
                this.f7178Q0 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                this.f7178Q0 = Boolean.FALSE;
            }
        }
        return this.f7178Q0.booleanValue();
    }

    public final float z(float f10) {
        Float fA = A();
        return fA != null ? fA.floatValue() : f10;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z0() {
        if (this.f7162O == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f21004a;
            if (B0(j10.b())) {
                Byte b = (Byte) d6.K.g(this.d, j10, d6.K.f20871a);
                if (b != null) {
                    boolean z4 = b.byteValue() == 1;
                    this.f7162O = Boolean.valueOf(z4);
                }
            } else {
                this.f7162O = Boolean.FALSE;
            }
        }
        return this.f7162O.booleanValue();
    }
}
