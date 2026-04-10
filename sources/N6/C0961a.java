package N6;

import java.io.Closeable;
import java.io.IOException;
import java.util.Set;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: renamed from: N6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0961a extends M6.d {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final M6.d f5618V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final M6.u[] f5619W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final R6.k f5620Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final J6.i f5621Z;

    public C0961a(M6.d dVar, J6.i iVar, M6.u[] uVarArr, R6.k kVar) {
        super(dVar);
        this.f5618V = dVar;
        this.f5621Z = iVar;
        this.f5619W = uVarArr;
        this.f5620Y = kVar;
    }

    @Override // M6.d
    public final M6.d E0(C0963c c0963c) {
        return new C0961a(this.f5618V.E0(c0963c), this.f5621Z, this.f5619W, this.f5620Y);
    }

    @Override // M6.d
    public final M6.d F0(Set<String> set, Set<String> set2) {
        return new C0961a(this.f5618V.F0(set, set2), this.f5621Z, this.f5619W, this.f5620Y);
    }

    @Override // M6.d
    public final M6.d G0() {
        return new C0961a(this.f5618V.G0(), this.f5621Z, this.f5619W, this.f5620Y);
    }

    @Override // M6.d
    public final M6.d H0(s sVar) {
        return new C0961a(this.f5618V.H0(sVar), this.f5621Z, this.f5619W, this.f5620Y);
    }

    public final Object K0(J6.g gVar, Object obj) throws IOException {
        try {
            return this.f5620Y.d.invoke(obj, null);
        } catch (Exception e) {
            this.J0(e, gVar);
            throw null;
        }
    }

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        Object objV0;
        boolean zT = abstractC3748i.T();
        J6.i iVar = this.d;
        if (!zT) {
            gVar.B(i0(gVar), abstractC3748i.e(), abstractC3748i, "Cannot deserialize a POJO (of type %s) from non-Array representation (token: %s): type/property designed to be serialized as JSON Array", iVar.f3983a.getName(), abstractC3748i.e());
            throw null;
        }
        boolean z4 = this.f5128k;
        boolean z7 = this.f5134q;
        int i10 = 0;
        M6.u[] uVarArr = this.f5619W;
        M6.x xVar = this.f5123f;
        if (z4) {
            Object objV = xVar.v(gVar);
            int length = uVarArr.length;
            while (abstractC3748i.Y() != EnumC3751l.END_ARRAY) {
                if (i10 == length) {
                    if (z7 || !gVar.K(J6.h.FAIL_ON_UNKNOWN_PROPERTIES)) {
                        while (abstractC3748i.Y() != EnumC3751l.END_ARRAY) {
                            abstractC3748i.c0();
                        }
                        return K0(gVar, objV);
                    }
                    Class<?> cls = iVar.f3983a;
                    throw new P6.f((Closeable) gVar.f3951f, String.format("Unexpected JSON values; expected at most %d properties (in JSON Array)", Integer.valueOf(length)));
                }
                M6.u uVar = uVarArr[i10];
                if (uVar != null) {
                    try {
                        objV = uVar.h(abstractC3748i, gVar, objV);
                    } catch (Exception e) {
                        M6.d.I0(gVar, e, objV, uVar.f5171c.f4041a);
                        throw null;
                    }
                } else {
                    abstractC3748i.c0();
                }
                i10++;
            }
            return K0(gVar, objV);
        }
        if (this.f5127j) {
            objV0 = v0(abstractC3748i, gVar);
        } else {
            Object objV2 = xVar.v(gVar);
            if (this.f5130m != null) {
                D0(gVar, objV2);
            }
            if (this.f5135r) {
                gVar.getClass();
            }
            int length2 = uVarArr.length;
            while (true) {
                EnumC3751l enumC3751lY = abstractC3748i.Y();
                EnumC3751l enumC3751l = EnumC3751l.END_ARRAY;
                if (enumC3751lY == enumC3751l) {
                    break;
                }
                if (i10 != length2) {
                    M6.u uVar2 = uVarArr[i10];
                    i10++;
                    if (uVar2 != null) {
                        try {
                            uVar2.h(abstractC3748i, gVar, objV2);
                        } catch (Exception e2) {
                            M6.d.I0(gVar, e2, objV2, uVar2.f5171c.f4041a);
                            throw null;
                        }
                    } else {
                        abstractC3748i.c0();
                    }
                } else {
                    if (!z7 && gVar.K(J6.h.FAIL_ON_UNKNOWN_PROPERTIES)) {
                        gVar.U(this, enumC3751l, "Unexpected JSON value(s); expected at most %d properties (in JSON Array)", Integer.valueOf(length2));
                        throw null;
                    }
                    while (abstractC3748i.Y() != EnumC3751l.END_ARRAY) {
                        abstractC3748i.c0();
                    }
                }
            }
            objV0 = objV2;
        }
        return K0(gVar, objV0);
    }

    @Override // J6.j
    public final Object f(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        return this.f5618V.f(abstractC3748i, gVar, obj);
    }

    @Override // M6.d
    public final Object m0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        J6.i iVar = this.d;
        v vVar = this.f5126i;
        y yVarD = vVar.d(abstractC3748i, gVar, this.f5140x);
        M6.u[] uVarArr = this.f5619W;
        int length = uVarArr.length;
        if (this.f5135r) {
            gVar.getClass();
        }
        int i10 = 0;
        Object objH = null;
        while (abstractC3748i.Y() != EnumC3751l.END_ARRAY) {
            M6.u uVar = i10 < length ? uVarArr[i10] : null;
            if (uVar == null) {
                abstractC3748i.c0();
            } else {
                J6.x xVar = uVar.f5171c;
                if (objH != null) {
                    try {
                        objH = uVar.h(abstractC3748i, gVar, objH);
                    } catch (Exception e) {
                        M6.d.I0(gVar, e, objH, xVar.f4041a);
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
                                objH = vVar.a(gVar, yVarD);
                                if (objH.getClass() != iVar.f3983a) {
                                    gVar.i("Cannot support implicit polymorphic deserialization for POJOs-as-Arrays style: nominal type " + b7.i.r(iVar) + ", actual type " + objH.getClass().getName());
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
        if (objH != null) {
            return objH;
        }
        try {
            return vVar.a(gVar, yVarD);
        } catch (Exception e4) {
            J0(e4, gVar);
            throw null;
        }
    }

    @Override // M6.d, J6.j
    public final Boolean o(J6.f fVar) {
        return Boolean.FALSE;
    }

    @Override // M6.d, J6.j
    public final J6.j<Object> p(b7.t tVar) {
        return this.f5618V.p(tVar);
    }

    @Override // M6.d
    public final M6.d q0() {
        return this;
    }
}
