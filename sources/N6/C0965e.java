package N6;

import J6.AbstractC0891a;
import J6.AbstractC0892b;
import O6.F;
import java.lang.annotation.Annotation;
import java.lang.reflect.Member;
import java.util.HashMap;

/* JADX INFO: renamed from: N6.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0965e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f5634j = {"default", "from-String", "from-int", "from-long", "from-big-integer", "from-double", "from-big-decimal", "from-boolean", "delegate", "property-based", "array-delegate"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0892b f5635a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5636c;
    public final R6.o[] d = new R6.o[11];
    public int e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5637f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public M6.u[] f5638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public M6.u[] f5639h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public M6.u[] f5640i;

    public C0965e(AbstractC0892b abstractC0892b, L6.n<?> nVar) {
        this.f5635a = abstractC0892b;
        nVar.getClass();
        this.b = nVar.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS);
        this.f5636c = nVar.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS);
    }

    public final J6.i a(J6.g gVar, R6.o oVar, M6.u[] uVarArr) throws J6.k {
        if (!this.f5637f || oVar == null) {
            return null;
        }
        int i10 = 0;
        if (uVarArr != null) {
            int length = uVarArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                if (uVarArr[i11] == null) {
                    i10 = i11;
                    break;
                }
                i11++;
            }
        }
        L6.n<?> nVar = gVar.f3950c;
        J6.i iVarT = oVar.t(i10);
        AbstractC0891a abstractC0891aD = nVar.d();
        if (abstractC0891aD == null) {
            return iVarT;
        }
        R6.n nVarR = oVar.r(i10);
        Object objJ = abstractC0891aD.j(nVarR);
        return objJ != null ? iVarT.L(gVar.l(objJ)) : abstractC0891aD.q0(nVar, nVarR, iVarT);
    }

    public final void b(R6.o oVar, boolean z4, M6.u[] uVarArr, int i10) {
        if (oVar.t(i10).w()) {
            if (e(oVar, 10, z4)) {
                this.f5639h = uVarArr;
            }
        } else if (e(oVar, 8, z4)) {
            this.f5638g = uVarArr;
        }
    }

    public final void c(R6.o oVar, boolean z4, M6.u[] uVarArr) {
        Integer num;
        if (e(oVar, 9, z4)) {
            if (uVarArr.length > 1) {
                HashMap map = new HashMap();
                int length = uVarArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    String str = uVarArr[i10].f5171c.f4041a;
                    if ((!str.isEmpty() || uVarArr[i10].m() == null) && (num = (Integer) map.put(str, Integer.valueOf(i10))) != null) {
                        throw new IllegalArgumentException(String.format("Duplicate creator property \"%s\" (index %s vs %d) for type %s ", str, num, Integer.valueOf(i10), b7.i.z(this.f5635a.f3941a.f3983a)));
                    }
                }
            }
            this.f5640i = uVarArr;
        }
    }

    public final F d(J6.g gVar) throws J6.k {
        J6.f fVar = gVar.f3950c;
        R6.o[] oVarArr = this.d;
        J6.i iVarA = a(gVar, oVarArr[8], this.f5638g);
        J6.i iVarA2 = a(gVar, oVarArr[10], this.f5639h);
        F f10 = new F(this.f5635a.f3941a);
        R6.o oVar = oVarArr[0];
        R6.o oVar2 = oVarArr[8];
        M6.u[] uVarArr = this.f5638g;
        R6.o oVar3 = oVarArr[9];
        M6.u[] uVarArr2 = this.f5640i;
        f10.f6041c = oVar;
        f10.f6043g = oVar2;
        f10.f6042f = iVarA;
        f10.f6044h = uVarArr;
        f10.d = oVar3;
        f10.e = uVarArr2;
        R6.o oVar4 = oVarArr[10];
        M6.u[] uVarArr3 = this.f5639h;
        f10.f6046j = oVar4;
        f10.f6045i = iVarA2;
        f10.f6047k = uVarArr3;
        f10.f6048l = oVarArr[1];
        f10.f6049m = oVarArr[2];
        f10.f6050n = oVarArr[3];
        f10.f6051o = oVarArr[4];
        f10.f6052p = oVarArr[5];
        f10.f6053q = oVarArr[6];
        f10.f6054r = oVarArr[7];
        return f10;
    }

    public final boolean e(R6.o oVar, int i10, boolean z4) {
        boolean z7;
        int i11 = 1 << i10;
        this.f5637f = true;
        R6.o[] oVarArr = this.d;
        R6.o oVar2 = oVarArr[i10];
        if (oVar2 != null) {
            boolean z10 = false;
            if ((this.e & i11) == 0) {
                z7 = !z4;
            } else {
                if (!z4) {
                    return false;
                }
                z7 = true;
            }
            if (z7 && oVar2.getClass() == oVar.getClass()) {
                Class<?> clsU = oVar2.u(0);
                Class<?> clsU2 = oVar.u(0);
                String[] strArr = f5634j;
                if (clsU == clsU2) {
                    Class<?> clsH = oVar.h();
                    Annotation[] annotationArr = b7.i.f11433a;
                    if (Enum.class.isAssignableFrom(clsH) && "valueOf".equals(oVar.d())) {
                        return false;
                    }
                    if (Enum.class.isAssignableFrom(oVar2.h()) && "valueOf".equals(oVar2.d())) {
                        z10 = true;
                    }
                    if (!z10) {
                        throw new IllegalArgumentException(String.format("Conflicting %s creators: already had %s creator %s, encountered another: %s", strArr[i10], z4 ? "explicitly marked" : "implicitly discovered", oVar2, oVar));
                    }
                } else {
                    if (clsU2.isAssignableFrom(clsU)) {
                        return false;
                    }
                    if (!clsU.isAssignableFrom(clsU2)) {
                        if (clsU.isPrimitive() == clsU2.isPrimitive()) {
                            throw new IllegalArgumentException(String.format("Conflicting %s creators: already had %s creator %s, encountered another: %s", strArr[i10], z4 ? "explicitly marked" : "implicitly discovered", oVar2, oVar));
                        }
                        if (clsU.isPrimitive()) {
                            return false;
                        }
                    }
                }
            }
        }
        if (z4) {
            this.e |= i11;
        }
        if (oVar != null && this.b) {
            b7.i.e((Member) oVar.b(), this.f5636c);
        }
        oVarArr[i10] = oVar;
        return true;
    }
}
