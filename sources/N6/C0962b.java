package N6;

import java.io.IOException;
import java.util.Set;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: renamed from: N6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0962b extends M6.d {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final M6.d f5622V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final M6.u[] f5623W;

    public C0962b(M6.d dVar, M6.u[] uVarArr) {
        super(dVar);
        this.f5622V = dVar;
        this.f5623W = uVarArr;
    }

    @Override // M6.d
    public final M6.d E0(C0963c c0963c) {
        return new C0962b(this.f5622V.E0(c0963c), this.f5623W);
    }

    @Override // M6.d
    public final M6.d F0(Set<String> set, Set<String> set2) {
        return new C0962b(this.f5622V.F0(set, set2), this.f5623W);
    }

    @Override // M6.d
    public final M6.d G0() {
        return new C0962b(this.f5622V.G0(), this.f5623W);
    }

    @Override // M6.d
    public final M6.d H0(s sVar) {
        return new C0962b(this.f5622V.H0(sVar), this.f5623W);
    }

    public final void K0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        gVar.B(i0(gVar), abstractC3748i.e(), abstractC3748i, "Cannot deserialize a POJO (of type %s) from non-Array representation (token: %s): type/property designed to be serialized as JSON Array", b7.i.r(this.d), abstractC3748i.e());
        throw null;
    }

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        if (!abstractC3748i.T()) {
            K0(abstractC3748i, gVar);
            throw null;
        }
        boolean z4 = this.f5128k;
        boolean z7 = this.f5134q;
        int i10 = 0;
        M6.u[] uVarArr = this.f5623W;
        M6.x xVar = this.f5123f;
        if (!z4) {
            if (this.f5127j) {
                return v0(abstractC3748i, gVar);
            }
            Object objV = xVar.v(gVar);
            abstractC3748i.b0(objV);
            if (this.f5130m != null) {
                D0(gVar, objV);
            }
            if (this.f5135r) {
                gVar.getClass();
            }
            int length = uVarArr.length;
            while (true) {
                EnumC3751l enumC3751lY = abstractC3748i.Y();
                EnumC3751l enumC3751l = EnumC3751l.END_ARRAY;
                if (enumC3751lY == enumC3751l) {
                    break;
                }
                if (i10 != length) {
                    M6.u uVar = uVarArr[i10];
                    i10++;
                    if (uVar != null) {
                        try {
                            uVar.g(abstractC3748i, gVar, objV);
                        } catch (Exception e) {
                            M6.d.I0(gVar, e, objV, uVar.f5171c.f4041a);
                            throw null;
                        }
                    } else {
                        abstractC3748i.c0();
                    }
                } else {
                    if (!z7) {
                        gVar.U(this, enumC3751l, "Unexpected JSON values; expected at most %d properties (in JSON Array)", Integer.valueOf(length));
                        throw null;
                    }
                    do {
                        abstractC3748i.c0();
                    } while (abstractC3748i.Y() != EnumC3751l.END_ARRAY);
                }
            }
            return objV;
        }
        Object objV2 = xVar.v(gVar);
        abstractC3748i.b0(objV2);
        int length2 = uVarArr.length;
        while (true) {
            EnumC3751l enumC3751lY2 = abstractC3748i.Y();
            EnumC3751l enumC3751l2 = EnumC3751l.END_ARRAY;
            if (enumC3751lY2 == enumC3751l2) {
                return objV2;
            }
            if (i10 == length2) {
                if (!z7 && gVar.K(J6.h.FAIL_ON_UNKNOWN_PROPERTIES)) {
                    gVar.U(this, enumC3751l2, "Unexpected JSON values; expected at most %d properties (in JSON Array)", Integer.valueOf(length2));
                    throw null;
                }
                do {
                    abstractC3748i.c0();
                } while (abstractC3748i.Y() != EnumC3751l.END_ARRAY);
                return objV2;
            }
            M6.u uVar2 = uVarArr[i10];
            if (uVar2 != null) {
                try {
                    uVar2.g(abstractC3748i, gVar, objV2);
                } catch (Exception e2) {
                    M6.d.I0(gVar, e2, objV2, uVar2.f5171c.f4041a);
                    throw null;
                }
            } else {
                abstractC3748i.c0();
            }
            i10++;
        }
    }

    @Override // J6.j
    public final Object f(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        abstractC3748i.b0(obj);
        if (!abstractC3748i.T()) {
            K0(abstractC3748i, gVar);
            throw null;
        }
        if (this.f5130m != null) {
            D0(gVar, obj);
        }
        M6.u[] uVarArr = this.f5623W;
        int length = uVarArr.length;
        int i10 = 0;
        while (true) {
            EnumC3751l enumC3751lY = abstractC3748i.Y();
            EnumC3751l enumC3751l = EnumC3751l.END_ARRAY;
            if (enumC3751lY == enumC3751l) {
                return obj;
            }
            if (i10 == length) {
                if (!this.f5134q && gVar.K(J6.h.FAIL_ON_UNKNOWN_PROPERTIES)) {
                    gVar.U(this, enumC3751l, "Unexpected JSON values; expected at most %d properties (in JSON Array)", Integer.valueOf(length));
                    throw null;
                }
                do {
                    abstractC3748i.c0();
                } while (abstractC3748i.Y() != EnumC3751l.END_ARRAY);
                return obj;
            }
            M6.u uVar = uVarArr[i10];
            if (uVar != null) {
                try {
                    uVar.g(abstractC3748i, gVar, obj);
                } catch (Exception e) {
                    M6.d.I0(gVar, e, obj, uVar.f5171c.f4041a);
                    throw null;
                }
            } else {
                abstractC3748i.c0();
            }
            i10++;
        }
    }

    @Override // M6.d
    public final Object m0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        J6.i iVar = this.d;
        v vVar = this.f5126i;
        y yVarD = vVar.d(abstractC3748i, gVar, this.f5140x);
        M6.u[] uVarArr = this.f5623W;
        int length = uVarArr.length;
        if (this.f5135r) {
            gVar.getClass();
        }
        int i10 = 0;
        Object objA = null;
        while (abstractC3748i.Y() != EnumC3751l.END_ARRAY) {
            M6.u uVar = i10 < length ? uVarArr[i10] : null;
            if (uVar == null) {
                abstractC3748i.c0();
            } else {
                J6.x xVar = uVar.f5171c;
                if (objA != null) {
                    try {
                        uVar.g(abstractC3748i, gVar, objA);
                    } catch (Exception e) {
                        M6.d.I0(gVar, e, objA, xVar.f4041a);
                        throw null;
                    }
                } else {
                    String str = xVar.f4041a;
                    M6.u uVarC = vVar.c(str);
                    if (!yVarD.d(str) || uVarC != null) {
                        if (uVarC == null) {
                            yVarD.c(uVar, uVar.f(abstractC3748i, gVar));
                        } else if (yVarD.b(uVarC, uVarC.f(abstractC3748i, gVar))) {
                            try {
                                objA = vVar.a(gVar, yVarD);
                                abstractC3748i.b0(objA);
                                if (objA.getClass() != iVar.f3983a) {
                                    gVar.i("Cannot support implicit polymorphic deserialization for POJOs-as-Arrays style: nominal type " + b7.i.r(iVar) + ", actual type " + b7.i.m(objA));
                                    throw null;
                                }
                            } catch (Exception e2) {
                                M6.d.I0(gVar, e2, iVar.f3983a, str);
                                throw null;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            i10++;
        }
        if (objA != null) {
            return objA;
        }
        try {
            return vVar.a(gVar, yVarD);
        } catch (Exception e4) {
            J0(e4, gVar);
            throw null;
        }
    }

    @Override // M6.d, J6.j
    public final J6.j<Object> p(b7.t tVar) {
        return this.f5622V.p(tVar);
    }

    @Override // M6.d
    public final M6.d q0() {
        return this;
    }
}
