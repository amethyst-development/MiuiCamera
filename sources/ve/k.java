package ve;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import pf.C3160d;
import rf.C3244b;
import rf.C3246d;
import rf.C3247e;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends C3508a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Bitmap f29414m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f29415n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f29416o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f29417p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f29418q;

    public k(Bitmap bitmap, int i10, int i11) {
        super(0);
        this.f29414m = bitmap;
        this.f29415n = i10;
        this.f29416o = i11;
        this.f29417p = bitmap.getWidth() / 2;
        this.f29418q = bitmap.getHeight() / 2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r14v5, resolved type: B */
    /* JADX DEBUG: Multi-variable search result rejected for r7v6, resolved type: A */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014d A[LOOP:2: B:21:0x0083->B:41:0x014d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015b A[EDGE_INSN: B:52:0x015b->B:42:0x015b BREAK  A[LOOP:2: B:21:0x0083->B:41:0x014d], SYNTHETIC] */
    @Override // ve.C3508a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Pe.a aVar, String requestLayerGroup) {
        C3160d c3160d;
        int i10;
        int i11;
        int i12;
        We.j jVar;
        We.j jVar2;
        int i13;
        int i14;
        kotlin.jvm.internal.l.f(requestLayerGroup, "requestLayerGroup");
        if (!h(requestLayerGroup)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i15 = (int) jCurrentTimeMillis;
        int i16 = (int) (jCurrentTimeMillis >> 32);
        int i17 = ~i15;
        C3160d c3160d2 = new C3160d();
        c3160d2.f27483c = i15;
        c3160d2.d = i16;
        int i18 = 0;
        c3160d2.e = 0;
        c3160d2.f27484f = 0;
        c3160d2.f27485g = i17;
        c3160d2.f27486h = (i15 << 10) ^ (i16 >>> 4);
        if ((i16 | i15 | i17) == 0) {
            throw new IllegalArgumentException("Initial state must have at least one non-zero element.");
        }
        for (int i19 = 0; i19 < 64; i19++) {
            c3160d2.b();
        }
        Rect rect = new Rect();
        RectF rectF = new RectF();
        Paint paint = new Paint();
        C3246d c3246dV = C3247e.v(0, this.f29380h);
        int i20 = this.f29415n;
        C3244b c3244bU = C3247e.u(c3246dV, i20);
        int i21 = c3244bU.f27963a;
        int i22 = c3244bU.b;
        int i23 = c3244bU.f27964c;
        if ((i23 <= 0 || i21 > i22) && (i23 >= 0 || i22 > i21)) {
            return;
        }
        while (true) {
            C3244b c3244bU2 = C3247e.u(C3247e.v(i18, this.f29379g), i20);
            int i24 = c3244bU2.f27963a;
            int i25 = c3244bU2.b;
            int i26 = c3244bU2.f27964c;
            if ((i26 <= 0 || i24 > i25) && (i26 >= 0 || i25 > i24)) {
                c3160d = c3160d2;
                i10 = i23;
                i11 = i20;
                i12 = i22;
            } else {
                while (true) {
                    int iD = c3160d2.d(5);
                    if (iD != 0) {
                        int i27 = this.f29418q;
                        i10 = i23;
                        int i28 = this.f29417p;
                        if (iD == 1) {
                            jVar2 = new We.j(Integer.valueOf(i28), Integer.valueOf(i27));
                        } else if (iD == 2) {
                            jVar2 = new We.j(0, Integer.valueOf(i27));
                        } else if (iD != 3) {
                            jVar2 = iD != 4 ? new We.j(0, 0) : new We.j(Integer.valueOf(i28 / 2), Integer.valueOf(i27 / 2));
                        } else {
                            jVar = new We.j(Integer.valueOf(i28), 0);
                        }
                        int iIntValue = ((Number) jVar2.f9910a).intValue();
                        int iIntValue2 = ((Number) jVar2.b).intValue();
                        int i29 = this.f29416o;
                        i13 = i22;
                        rect.set(iIntValue, iIntValue2, iIntValue + i20, iIntValue2 + i29);
                        int iSave = ((Canvas) aVar.f7934a).save();
                        float f10 = i24;
                        float f11 = i20;
                        c3160d = c3160d2;
                        i11 = i20;
                        float f12 = i21;
                        float f13 = i29;
                        i14 = i21;
                        aVar.k(c3160d2.d(330), (f11 / 2.0f) + f10, (f13 / 2.0f) + f12);
                        rectF.set(f10, f12, f11 + f10, f13 + f12);
                        aVar.e(this.f29414m, rect, rectF, paint);
                        aVar.j(iSave);
                        if (i24 != i25) {
                            break;
                        }
                        i24 += i26;
                        i23 = i10;
                        i22 = i13;
                        i20 = i11;
                        c3160d2 = c3160d;
                        i21 = i14;
                        i18 = 0;
                    } else {
                        i10 = i23;
                        int i30 = i18;
                        jVar = new We.j(Integer.valueOf(i30), Integer.valueOf(i30));
                    }
                    jVar2 = jVar;
                    int iIntValue3 = ((Number) jVar2.f9910a).intValue();
                    int iIntValue22 = ((Number) jVar2.b).intValue();
                    int i292 = this.f29416o;
                    i13 = i22;
                    rect.set(iIntValue3, iIntValue22, iIntValue3 + i20, iIntValue22 + i292);
                    int iSave2 = ((Canvas) aVar.f7934a).save();
                    float f102 = i24;
                    float f112 = i20;
                    c3160d = c3160d2;
                    i11 = i20;
                    float f122 = i21;
                    float f132 = i292;
                    i14 = i21;
                    aVar.k(c3160d2.d(330), (f112 / 2.0f) + f102, (f132 / 2.0f) + f122);
                    rectF.set(f102, f122, f112 + f102, f132 + f122);
                    aVar.e(this.f29414m, rect, rectF, paint);
                    aVar.j(iSave2);
                    if (i24 != i25) {
                    }
                }
                i12 = i13;
                i21 = i14;
            }
            if (i21 == i12) {
                return;
            }
            i21 += i10;
            i22 = i12;
            i23 = i10;
            i20 = i11;
            c3160d2 = c3160d;
            i18 = 0;
        }
    }
}
