package j0;

import A3.r;
import P5.C0996g;
import P5.C0998h;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import b0.W0;
import com.android.camera.data.data.t;
import com.android.camera.log.LogC;
import com.android.camera.log.Prefix;
import com.android.camera.module.L;
import com.android.camera.module.P;
import com.android.camera2.compat.theme.custom.mm.top.C1607f;
import d0.j;
import d6.C2215h;
import d6.J;
import d6.K;
import e0.i;
import e0.q;
import e6.x;
import f0.r0;
import f0.s0;
import f0.w0;
import g0.C2619b;
import i0.C2741a;
import i0.C2742b;
import i0.C2743c;
import i0.C2744d;
import i0.e;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import w7.C3593b;

/* JADX INFO: renamed from: j0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2784a {
    public static C2743c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C2744d f22912c;
    public static C2742b d;
    public static C2741a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static e f22913f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0314a f22914a;

    /* JADX INFO: renamed from: j0.a$a, reason: collision with other inner class name */
    public static final class C0314a implements W9.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SparseArray<W0> f22915a;
        public q b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public s0 f22916c;
        public j d;
        public C2619b e;

        public final W0 a() {
            q qVar = this.b;
            return c(qVar.z(), qVar.f21573r);
        }

        public final W0 b(int i10) {
            return c(i10, this.b.f21573r);
        }

        public final W0 c(int i10, int i11) {
            int i12 = i11 == 0 ? i10 : i10 + 100;
            SparseArray<W0> sparseArray = this.f22915a;
            W0 w02 = sparseArray.get(i12);
            if (w02 != null) {
                return w02;
            }
            C2741a c2741a = C2784a.e;
            W0 w03 = new W0();
            w03.f11244h = i10;
            w03.f11245i = i11;
            w03.x(c2741a);
            sparseArray.put(i12, w03);
            return w03;
        }

        public final void d(int i10, int i11, C0996g c0996g, int i12, int i13, boolean z4) {
            boolean zBooleanValue;
            String str;
            int i14 = 2;
            final t tVar = new t(i10, i11, c0996g, i12, i13, z4);
            s0 s0Var = this.f22916c;
            s0Var.getClass();
            s0Var.w().x(Integer.valueOf(i10)).forEach(new r0(0, s0Var, new w0.a(i10, i11, c0996g, i12, i13, z4), tVar));
            String str2 = Prefix.CAMERA_LOGTAG_PREFIX;
            if (Log.isLoggable(str2, 2)) {
                LogC.v("DataItemRunning", "reInitComponent " + s0Var.f8516f.toString(), new Object[0]);
            }
            s0Var.f21934D = ((i10 == 167 || L.m(i10)) && (i11 != 1)) ? C0998h.H1(c0996g) : false;
            s0Var.f21935E = (i10 == 167 && (i11 != 1)) ? C0998h.I1(c0996g) : false;
            boolean z7 = i11 != 1;
            CameraCharacteristics cameraCharacteristics = c0996g.d;
            if ((i10 == 167 || L.m(i10)) && z7) {
                if (c0996g.f7220W0 == null) {
                    J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20989W3;
                    if (c0996g.B0(j10.b())) {
                        Integer num = (Integer) K.g(cameraCharacteristics, j10, K.f20871a);
                        c0996g.f7220W0 = Boolean.valueOf((num == null || (num.intValue() & 1) == 0) ? false : true);
                    } else {
                        c0996g.f7220W0 = Boolean.FALSE;
                    }
                }
                zBooleanValue = c0996g.f7220W0.booleanValue();
            } else {
                zBooleanValue = false;
            }
            s0Var.f21936F = zBooleanValue;
            s0Var.f21933C = C0998h.j3(c0996g);
            if (c0996g.f7299h5 == null) {
                c0996g.f7299h5 = Boolean.valueOf((c0996g.d() & 4) != 0);
            }
            s0Var.f21954u = c0996g.f7299h5.booleanValue();
            s0Var.f21937G = false;
            s0Var.f21938H = false;
            W0 w0A = a();
            w0A.w().x(Integer.valueOf(i10)).forEach(new r(i14, w0A, tVar));
            if (Log.isLoggable(str2, 2)) {
                LogC.v("DataItemConfig", "reInitComponent " + w0A.f8516f.toString(), new Object[0]);
            }
            q qVar = this.b;
            qVar.getClass();
            qVar.f21578w = z4;
            qVar.w().x(Integer.valueOf(i10)).forEach(new C1607f(1, qVar, tVar));
            if (Log.isLoggable(str2, 2)) {
                LogC.v("DataItemGlobal", "reInitComponent " + qVar.f8516f.toString(), new Object[0]);
            }
            int i15 = qVar.f21573r;
            i iVar = qVar.f21564i;
            iVar.getClass();
            iVar.f21549a = (C0998h.T2(c0996g) && C0998h.w0(c0996g) && C0998h.B0(c0996g) && i15 == 0) ? iVar.isSupportMode(i10) : false;
            boolean z10 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.y0() && qVar.f21576u == null) {
                x xVar = new x();
                xVar.b = new ArrayList();
                byte[] bArr = (byte[]) K.g(cameraCharacteristics, C2215h.f21066l3, 47806);
                if (bArr == null) {
                    com.android.camera.log.Log.w("UiRelatedMeta", "UiRelatedMeta: init with null tag", new Object[0]);
                } else {
                    ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
                    int i16 = byteBufferOrder.getInt();
                    xVar.f21650a = i16;
                    String[] strArr = new String[i16];
                    for (int i17 = 0; i17 < xVar.f21650a; i17++) {
                        byte[] bArr2 = new byte[128];
                        byteBufferOrder.get(bArr2);
                        int i18 = 0;
                        while (true) {
                            if (i18 >= 128) {
                                i18 = 0;
                                break;
                            } else if (bArr2[i18] != 0) {
                                i18++;
                            }
                        }
                        try {
                            str = new String(bArr2, 0, i18, "UTF-8");
                        } catch (UnsupportedEncodingException e) {
                            com.android.camera.log.Log.w("UiRelatedMeta", "toStr: " + e.getLocalizedMessage(), new Object[0]);
                            str = "";
                        }
                        strArr[i17] = str;
                    }
                    for (int i19 = 0; i19 < i16; i19++) {
                        final String str3 = strArr[i19];
                        xVar.b.add(Pair.create(new J(new Supplier() { // from class: e6.u
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                return new CaptureRequest.Key(str3, byte[].class);
                            }
                        }, new Supplier() { // from class: e6.v
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                return str3;
                            }
                        }), new J(new Supplier() { // from class: e6.w
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                return new CaptureResult.Key(str3, byte[].class);
                            }
                        }, new Supplier() { // from class: e6.v
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                return str3;
                            }
                        })));
                    }
                    com.android.camera.log.Log.d("UiRelatedMeta", "UiRelatedMeta: parse tags: " + Arrays.toString(strArr), new Object[0]);
                }
                qVar.f21576u = xVar;
            }
            if (this.d == null) {
                this.d = new j(C2784a.b);
            }
            this.d.f8516f.b.forEach(new BiConsumer() { // from class: d0.i
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    if (obj2 instanceof com.android.camera.data.data.k) {
                        ((com.android.camera.data.data.k) obj2).c(tVar);
                    }
                }
            });
            if (this.e == null) {
                this.e = new C2619b(C2784a.f22913f);
            }
            C2619b c2619b = this.e;
            c2619b.w().x(Integer.valueOf(tVar.f12821a)).forEach(new P(i14, c2619b, tVar));
            if (Log.isLoggable(Prefix.CAMERA_LOGTAG_PREFIX, 2)) {
                LogC.v("DataItemWorkspace", "reInitComponent " + c2619b.f8516f.toString(), new Object[0]);
            }
        }
    }

    public C2784a() {
        C0314a c0314a = new C0314a();
        s0 s0Var = new s0(f22912c);
        s0Var.f21941h = false;
        s0Var.f21953t = false;
        s0Var.f21954u = false;
        s0Var.f21931A = 0;
        s0Var.f21932B = false;
        c0314a.f22916c = s0Var;
        c0314a.b = new q(d);
        c0314a.f22915a = new SparseArray<>(4);
        this.f22914a = c0314a;
    }
}
