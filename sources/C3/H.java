package C3;

import A.B2;
import A.C0630u;
import A3.C0665b0;
import A3.C0745z;
import Ca.a;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import V3.InterfaceC1087o0;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.params.Face;
import android.util.Log;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.LogC;
import com.android.camera.module.BaseModule;
import com.google.common.primitives.UnsignedBytes;
import d5.C2198b;
import java.util.ArrayList;
import java.util.Arrays;
import x3.C3619e;

/* JADX INFO: loaded from: classes2.dex */
public final class H extends B3.j<BaseModule> {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final boolean f1326z = Log.isLoggable("FaceMultipleASD", 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AbstractC0984a.e f1329i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f1330j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Face[] f1331k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C3619e f1332l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Integer f1333m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public B3.c<Rect> f1334n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public B3.c<Integer> f1335o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public B3.c<Rect> f1336p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public B3.c<Rect> f1337q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public B3.c<Rect> f1338r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public B3.k<Rect> f1339s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public P5.J[] f1340t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Integer f1341u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public C0996g f1342v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1343w;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final P5.J[] f1327g = new P5.J[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f1328h = new Rect();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1344x = -1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1345y = -1;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1346a;
        public boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1347c;
    }

    public H(AbstractC0984a.e eVar, a aVar) {
        this.f1329i = eVar;
        this.f1330j = aVar;
    }

    @Override // B3.d
    public final void a() {
        if (this.f1331k == null) {
            return;
        }
        if (f1326z) {
            com.android.camera.log.Log.v("FaceMultipleASD", "dumpFacesInfo: ====== start ====== ");
            for (Face face : this.f1331k) {
                com.android.camera.log.Log.v("FaceMultipleASD", face.toString());
            }
            com.android.camera.log.Log.v("FaceMultipleASD", "dumpFacesInfo: ====== end ====== ");
        }
        if (this.f1331k.length > 0 && ((Boolean) ((G) this.f1329i).c().map(new C0665b0(4)).orElse(Boolean.FALSE)).booleanValue()) {
            LogC.v("FaceMultipleASD", "need trim faces.", new Object[0]);
            LogC.v("FaceMultipleASD", B2.e(this.f1344x, this.f1345y, "getFocusedFace: focused face id: now focused - ", ", last focused - "), new Object[0]);
            Face[] faceArr = this.f1331k;
            Face face2 = faceArr[0];
            if (this.f1344x != -1) {
                int length = faceArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        break;
                    }
                    Face face3 = faceArr[i10];
                    if (face3.getId() == this.f1344x) {
                        face2 = face3;
                        break;
                    } else {
                        if (face3.getId() == this.f1345y) {
                            face2 = face3;
                        }
                        i10++;
                    }
                }
                this.f1345y = face2.getId();
            }
            this.f1331k = new Face[]{face2};
        }
        Face[] faceArr2 = (Face[]) Arrays.stream(this.f1331k).filter(new He.c(2)).toArray(new P5.I());
        int length2 = faceArr2.length;
        P5.J[] jArr = new P5.J[length2];
        for (int i11 = 0; i11 < faceArr2.length; i11++) {
            P5.J j10 = new P5.J();
            C2198b c2198b = new C2198b();
            c2198b.f20666a = C2198b.f20665c;
            c2198b.b = 0;
            j10.b = c2198b;
            jArr[i11] = j10;
            Face face4 = faceArr2[i11];
            j10.f6777a = face4.getBounds();
            face4.getScore();
            face4.getId();
        }
        this.f1340t = jArr;
        a aVar = this.f1330j;
        if (length2 > 0 && aVar.f1347c) {
            jArr[0].f6778c = new ArrayList();
            ArrayList arrayList = this.f1340t[0].f6778c;
            Rect rect = this.f1336p.f1065a;
            arrayList.add(rect != null ? rect : C2198b.f20665c);
            ArrayList arrayList2 = this.f1340t[0].f6778c;
            Rect rect2 = this.f1337q.f1065a;
            arrayList2.add(rect2 != null ? rect2 : C2198b.f20665c);
            ArrayList arrayList3 = this.f1340t[0].f6778c;
            Rect rect3 = this.f1338r.f1065a;
            arrayList3.add(rect3 != null ? rect3 : C2198b.f20665c);
        }
        if (this.f1340t.length <= 0 || !aVar.b) {
            Ca.a aVar2 = a.C0015a.f1707a;
            if (aVar2.f1706a == 0) {
                return;
            }
            aVar2.f1706a = 0;
            return;
        }
        LogC.v("FaceMultipleASD", "eye rect" + this.f1334n.f1065a + ", pos:" + this.f1335o.f1065a, new Object[0]);
        C2198b c2198b2 = this.f1340t[0].b;
        Rect rect4 = this.f1334n.f1065a;
        c2198b2.f20666a = rect4 != null ? rect4 : C2198b.f20665c;
        Integer num = this.f1335o.f1065a;
        c2198b2.b = num != null ? num.intValue() : 0;
        Rect rect5 = this.f1334n.f1065a;
        if (rect5 == null || C2198b.f20665c.equals(rect5)) {
            Ca.a aVar3 = a.C0015a.f1707a;
            if (aVar3.f1706a == 1) {
                return;
            }
            aVar3.f1706a = 1;
            return;
        }
        Ca.a aVar4 = a.C0015a.f1707a;
        if (aVar4.f1706a == 2) {
            return;
        }
        aVar4.f1706a = 2;
    }

    @Override // B3.d
    public final void b() {
        AbstractC0984a.e eVar = this.f1329i;
        G g2 = (G) eVar;
        if (((Boolean) g2.c().map(new C0630u(6)).orElse(Boolean.FALSE)).booleanValue() || this.f1331k == null) {
            return;
        }
        P5.J[] jArr = this.f1340t;
        g2.getClass();
        InterfaceC1087o0.impl().ifPresent(new C0745z(jArr, 1));
        Integer num = this.f1333m;
        Rect rect = this.f1328h;
        P5.J[] jArr2 = this.f1327g;
        if (num != null && num.intValue() == 1) {
            eVar.a(jArr2, null, rect);
            return;
        }
        if (C0998h.V3(this.f1342v) && (this.f1341u.intValue() != 0 || this.f1343w)) {
            eVar.a(jArr2, null, rect);
            return;
        }
        eVar.a(this.f1340t, this.f1332l, this.f1339s.f1071a);
        LogC.v("FaceMultipleASD", "camera faces size:" + this.f1340t.length, new Object[0]);
    }

    @Override // B3.d
    public final boolean c() {
        return this.f1329i.b();
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "FaceMultipleASD";
    }

    @Override // B3.d
    public final boolean g() {
        this.f1342v = this.b;
        return true;
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.d
    public final boolean l() {
        return true;
    }

    @Override // B3.j
    public final void p() {
        CaptureRequest.Key<T> key = CaptureRequest.SCALER_CROP_REGION;
        B3.k<Rect> kVar = new B3.k<>();
        kVar.b = key;
        if (this.f1070f == null) {
            this.f1070f = new ArrayList();
        }
        this.f1070f.add(kVar);
        this.f1339s = kVar;
    }

    @Override // B3.j
    public final void q() {
        n(CaptureResult.STATISTICS_FACES);
        n(d5.l.f20679h.a());
        n(d6.I.f20743P1.a());
        n(d5.l.e.a());
        n(d5.l.f20680i.a());
        n(d6.I.f20749R1.a());
        a aVar = this.f1330j;
        if (aVar.f1346a) {
            n(d6.I.f20716G.a());
            n(d6.I.f20719H.a());
            n(d6.I.f20722I.a());
            n(d6.I.f20724J.a());
        }
        if (aVar.b) {
            this.f1334n = m(d5.l.f20676c.a());
            this.f1335o = m(d5.l.d.a());
        }
        if (aVar.f1347c) {
            this.f1336p = m(d6.I.f20787d2.a());
            this.f1337q = m(d6.I.e2.a());
            this.f1338r = m(d6.I.f20793f2.a());
        }
    }

    @Override // B3.j
    public final void s() {
        this.f1331k = (Face[]) r(0, null);
        this.f1333m = (Integer) r(1, 0);
        int[] iArr = (int[]) r(2, null);
        this.f1332l = iArr != null ? new C3619e(iArr) : null;
        this.f1341u = (Integer) r(3, 0);
        this.f1343w = ((Byte) r(4, Byte.valueOf(UnsignedBytes.MAX_POWER_OF_TWO))).byteValue() > 0;
        this.f1344x = ((Integer) r(5, -1)).intValue();
    }
}
