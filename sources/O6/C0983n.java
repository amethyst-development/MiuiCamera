package O6;

import J6.InterfaceC0893c;
import J6.k;
import java.io.IOException;
import z6.AbstractC3742c;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: renamed from: O6.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0983n extends B<Object> implements M6.i {
    public final J6.i d;
    public final R6.k e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J6.j<?> f6102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F f6103g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final M6.u[] f6104h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f6105i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient N6.v f6106j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0983n(Class cls, R6.k kVar, J6.i iVar, F f10, M6.u[] uVarArr) {
        super((Class<?>) cls);
        this.e = kVar;
        this.f6105i = true;
        this.d = (iVar.u(String.class) || iVar.u(CharSequence.class)) ? null : iVar;
        this.f6102f = null;
        this.f6103g = f10;
        this.f6104h = uVarArr;
    }

    @Override // M6.i
    public final J6.j<?> a(J6.g gVar, InterfaceC0893c interfaceC0893c) throws J6.k {
        J6.i iVar;
        return (this.f6102f == null && (iVar = this.d) != null && this.f6104h == null) ? new C0983n(this, (J6.j<?>) gVar.o(iVar, interfaceC0893c)) : this;
    }

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        String strM;
        Object objE;
        R6.k kVar = this.e;
        Class<?> cls = this.f6034a;
        J6.j<?> jVar = this.f6102f;
        if (jVar != null) {
            objE = jVar.e(abstractC3748i, gVar);
        } else {
            if (!this.f6105i) {
                abstractC3748i.c0();
                try {
                    return kVar.o();
                } catch (Exception e) {
                    Throwable thQ = b7.i.q(e);
                    b7.i.D(thQ);
                    gVar.w(cls, thQ);
                    throw null;
                }
            }
            M6.u[] uVarArr = this.f6104h;
            if (uVarArr != null) {
                if (!abstractC3748i.U()) {
                    Object[] objArr = {b7.i.r(i0(gVar)), kVar, abstractC3748i.e()};
                    gVar.getClass();
                    throw new P6.f(gVar.f3951f, String.format("Input mismatch reading Enum %s: properties-based `@JsonCreator` (%s) expects JSON Object (JsonToken.START_OBJECT), got JsonToken.%s", objArr));
                }
                if (this.f6106j == null) {
                    this.f6106j = N6.v.b(gVar, this.f6103g, uVarArr, gVar.f3950c.k(J6.p.ACCEPT_CASE_INSENSITIVE_PROPERTIES));
                }
                abstractC3748i.Y();
                N6.v vVar = this.f6106j;
                N6.y yVarD = vVar.d(abstractC3748i, gVar, null);
                EnumC3751l enumC3751lE = abstractC3748i.e();
                while (enumC3751lE == EnumC3751l.FIELD_NAME) {
                    String strD = abstractC3748i.d();
                    abstractC3748i.Y();
                    M6.u uVarC = vVar.c(strD);
                    if (!yVarD.d(strD) || uVarC != null) {
                        if (uVarC != null) {
                            try {
                                yVarD.b(uVarC, uVarC.f(abstractC3748i, gVar));
                            } catch (Exception e2) {
                                String str = uVarC.f5171c.f4041a;
                                Throwable thQ2 = b7.i.q(e2);
                                b7.i.C(thQ2);
                                if (gVar != null && !gVar.K(J6.h.WRAP_EXCEPTIONS)) {
                                    z = false;
                                }
                                if (thQ2 instanceof IOException) {
                                    if (!z || !(thQ2 instanceof AbstractC3742c)) {
                                        throw ((IOException) thQ2);
                                    }
                                } else if (!z) {
                                    b7.i.E(thQ2);
                                }
                                int i10 = J6.k.d;
                                throw J6.k.i(thQ2, new k.a(cls, str));
                            }
                        } else {
                            abstractC3748i.c0();
                        }
                    }
                    enumC3751lE = abstractC3748i.Y();
                }
                return vVar.a(gVar, yVarD);
            }
            EnumC3751l enumC3751lE2 = abstractC3748i.e();
            z = enumC3751lE2 == EnumC3751l.START_ARRAY && gVar.K(J6.h.UNWRAP_SINGLE_VALUE_ARRAYS);
            if (z) {
                enumC3751lE2 = abstractC3748i.Y();
            }
            if (enumC3751lE2 == null || !enumC3751lE2.f30636h) {
                abstractC3748i.c0();
                strM = "";
            } else {
                strM = abstractC3748i.M();
            }
            if (z && abstractC3748i.Y() != EnumC3751l.END_ARRAY) {
                j0(gVar);
                throw null;
            }
            objE = strM;
        }
        try {
            return kVar.d.invoke(cls, objE);
        } catch (Exception e4) {
            Throwable thQ3 = b7.i.q(e4);
            b7.i.D(thQ3);
            if ((thQ3 instanceof IllegalArgumentException) && gVar.K(J6.h.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                return null;
            }
            gVar.w(cls, thQ3);
            throw null;
        }
    }

    @Override // O6.B, J6.j
    public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        return this.f6102f == null ? e(abstractC3748i, gVar) : eVar.b(abstractC3748i, gVar);
    }

    @Override // O6.B
    public final M6.x g0() {
        return this.f6103g;
    }

    @Override // J6.j
    public final boolean m() {
        return true;
    }

    @Override // J6.j
    public final a7.f n() {
        return a7.f.f10721i;
    }

    @Override // J6.j
    public final Boolean o(J6.f fVar) {
        return Boolean.FALSE;
    }

    public C0983n(Class<?> cls, R6.k kVar) {
        super(cls);
        this.e = kVar;
        this.f6105i = false;
        this.d = null;
        this.f6102f = null;
        this.f6103g = null;
        this.f6104h = null;
    }

    public C0983n(C0983n c0983n, J6.j<?> jVar) {
        super(c0983n.f6034a);
        this.d = c0983n.d;
        this.e = c0983n.e;
        this.f6105i = c0983n.f6105i;
        this.f6103g = c0983n.f6103g;
        this.f6104h = c0983n.f6104h;
        this.f6102f = jVar;
    }
}
