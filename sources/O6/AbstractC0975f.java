package O6;

import J6.InterfaceC0893c;
import J6.l;
import java.io.Closeable;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashMap;
import miuix.animation.internal.AnimTask;
import z6.AbstractC3748i;
import z6.EnumC3751l;
import z6.EnumC3755p;

/* JADX INFO: renamed from: O6.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0975f<T extends J6.l> extends B<T> implements M6.i {
    public final Boolean d;
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6072f;

    /* JADX INFO: renamed from: O6.f$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public W6.f[] f6073a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f6074c;

        public final void a(W6.f fVar) {
            int i10 = this.b;
            int i11 = this.f6074c;
            if (i10 < i11) {
                W6.f[] fVarArr = this.f6073a;
                this.b = i10 + 1;
                fVarArr[i10] = fVar;
                return;
            }
            if (this.f6073a == null) {
                this.f6074c = 10;
                this.f6073a = new W6.f[10];
            } else {
                int iMin = Math.min(AnimTask.MAX_MAIN_THREAD_TASK_SIZE, Math.max(20, i11 >> 1)) + i11;
                this.f6074c = iMin;
                this.f6073a = (W6.f[]) Arrays.copyOf(this.f6073a, iMin);
            }
            W6.f[] fVarArr2 = this.f6073a;
            int i12 = this.b;
            this.b = i12 + 1;
            fVarArr2[i12] = fVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractC0975f(Class<T> cls, Boolean bool) {
        super((Class<?>) cls);
        this.d = bool;
        this.e = true;
        this.f6072f = true;
    }

    public static J6.l q0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        W6.l lVar = gVar.f3950c.f3946l;
        Object objR = abstractC3748i.r();
        if (objR == null) {
            lVar.getClass();
            return W6.q.f9838a;
        }
        if (objR.getClass() == byte[].class) {
            byte[] bArr = (byte[]) objR;
            lVar.getClass();
            W6.d dVar = W6.d.b;
            return bArr.length == 0 ? W6.d.b : new W6.d(bArr);
        }
        if (objR instanceof b7.y) {
            lVar.getClass();
            return new W6.t((b7.y) objR);
        }
        if (objR instanceof J6.l) {
            return (J6.l) objR;
        }
        lVar.getClass();
        return new W6.t(objR);
    }

    public static W6.w r0(AbstractC3748i abstractC3748i, J6.g gVar, W6.l lVar) throws IOException {
        AbstractC3748i.b bVarV = abstractC3748i.v();
        if (bVarV == AbstractC3748i.b.f30614f) {
            BigDecimal bigDecimalP = abstractC3748i.p();
            lVar.getClass();
            if (bigDecimalP == null) {
                return W6.q.f9838a;
            }
            if (bigDecimalP.signum() == 0) {
                return W6.g.b;
            }
            try {
                bigDecimalP = bigDecimalP.stripTrailingZeros();
            } catch (ArithmeticException unused) {
            }
            return new W6.g(bigDecimalP);
        }
        if (!gVar.K(J6.h.USE_BIG_DECIMAL_FOR_FLOATS)) {
            if (bVarV == AbstractC3748i.b.d) {
                float fS = abstractC3748i.s();
                lVar.getClass();
                return new W6.i(fS);
            }
            double dQ = abstractC3748i.q();
            lVar.getClass();
            return new W6.h(dQ);
        }
        if (abstractC3748i.V()) {
            double dQ2 = abstractC3748i.q();
            lVar.getClass();
            return new W6.h(dQ2);
        }
        BigDecimal bigDecimalP2 = abstractC3748i.p();
        lVar.getClass();
        if (bigDecimalP2 == null) {
            return W6.q.f9838a;
        }
        if (bigDecimalP2.signum() == 0) {
            return W6.g.b;
        }
        try {
            bigDecimalP2 = bigDecimalP2.stripTrailingZeros();
        } catch (ArithmeticException unused2) {
        }
        return new W6.g(bigDecimalP2);
    }

    public static W6.w s0(AbstractC3748i abstractC3748i, int i10, W6.l lVar) throws IOException {
        if (i10 != 0) {
            if ((i10 & J6.h.USE_BIG_INTEGER_FOR_INTS.b) != 0) {
                BigInteger bigIntegerG = abstractC3748i.g();
                lVar.getClass();
                return bigIntegerG == null ? W6.q.f9838a : new W6.c(bigIntegerG);
            }
            long jU = abstractC3748i.u();
            lVar.getClass();
            return new W6.n(jU);
        }
        AbstractC3748i.b bVarV = abstractC3748i.v();
        if (bVarV == AbstractC3748i.b.f30612a) {
            int iT = abstractC3748i.t();
            lVar.getClass();
            return W6.l.a(iT);
        }
        if (bVarV == AbstractC3748i.b.b) {
            long jU2 = abstractC3748i.u();
            lVar.getClass();
            return new W6.n(jU2);
        }
        BigInteger bigIntegerG2 = abstractC3748i.g();
        lVar.getClass();
        return bigIntegerG2 == null ? W6.q.f9838a : new W6.c(bigIntegerG2);
    }

    public static W6.w t0(AbstractC3748i abstractC3748i, J6.g gVar, W6.l lVar) throws IOException {
        int i10 = gVar.d;
        int i11 = B.f6033c & i10;
        AbstractC3748i.b bVar = AbstractC3748i.b.b;
        AbstractC3748i.b bVarV = i11 != 0 ? (J6.h.USE_BIG_INTEGER_FOR_INTS.b & i10) != 0 ? AbstractC3748i.b.f30613c : (i10 & J6.h.USE_LONG_FOR_INTS.b) != 0 ? bVar : abstractC3748i.v() : abstractC3748i.v();
        if (bVarV == AbstractC3748i.b.f30612a) {
            int iT = abstractC3748i.t();
            lVar.getClass();
            return W6.l.a(iT);
        }
        if (bVarV == bVar) {
            long jU = abstractC3748i.u();
            lVar.getClass();
            return new W6.n(jU);
        }
        BigInteger bigIntegerG = abstractC3748i.g();
        lVar.getClass();
        return bigIntegerG == null ? W6.q.f9838a : new W6.c(bigIntegerG);
    }

    public static void u0(J6.g gVar, W6.l lVar, String str, W6.s sVar, J6.l lVar2, J6.l lVar3) throws IOException {
        if (gVar.K(J6.h.FAIL_ON_READING_DUP_TREE_KEY)) {
            throw new P6.f((Closeable) gVar.f3951f, String.format("Duplicate field '%s' for `ObjectNode`: not allowed when `DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY` enabled", str));
        }
        if (gVar.L(EnumC3755p.DUPLICATE_PROPERTIES)) {
            if (lVar2 instanceof W6.a) {
                ((W6.a) lVar2).D(lVar3);
                sVar.G(str, lVar2);
                return;
            }
            lVar.getClass();
            W6.a aVar = new W6.a(lVar);
            aVar.b.add(lVar2);
            aVar.D(lVar3);
            sVar.G(str, aVar);
        }
    }

    @Override // M6.i
    public final J6.j<?> a(J6.g gVar, InterfaceC0893c interfaceC0893c) throws J6.k {
        J6.f fVar = gVar.f3950c;
        HashMap map = fVar.f4795g.f4772a;
        if (map != null) {
        }
        L6.g gVar2 = fVar.f4795g;
        HashMap map2 = gVar2.f4772a;
        if (map2 != null) {
        }
        HashMap map3 = gVar2.f4772a;
        if (map3 != null) {
        }
        return (true == this.e && true == this.f6072f) ? this : l0(true, true);
    }

    @Override // O6.B, J6.j
    public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        return eVar.b(abstractC3748i, gVar);
    }

    public abstract J6.j<?> l0(boolean z4, boolean z7);

    @Override // J6.j
    public final boolean m() {
        return true;
    }

    public final J6.l m0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        W6.l lVar = gVar.f3950c.f3946l;
        int iF = abstractC3748i.f();
        if (iF == 2) {
            lVar.getClass();
            return new W6.s(lVar);
        }
        switch (iF) {
            case 6:
                String strC = abstractC3748i.C();
                lVar.getClass();
                return W6.l.b(strC);
            case 7:
                return t0(abstractC3748i, gVar, lVar);
            case 8:
                return r0(abstractC3748i, gVar, lVar);
            case 9:
                lVar.getClass();
                return W6.e.b;
            case 10:
                lVar.getClass();
                return W6.e.f9807c;
            case 11:
                lVar.getClass();
                return W6.q.f9838a;
            case 12:
                return q0(abstractC3748i, gVar);
            default:
                gVar.C(this.f6034a, abstractC3748i);
                throw null;
        }
    }

    @Override // J6.j
    public final a7.f n() {
        return a7.f.e;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:68:0x00ad */
    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: W6.s */
    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: W6.s */
    /* JADX DEBUG: Multi-variable search result rejected for r7v2, resolved type: W6.s */
    /* JADX DEBUG: Multi-variable search result rejected for r7v4, resolved type: W6.s */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n0(AbstractC3748i abstractC3748i, J6.g gVar, W6.l lVar, a aVar, W6.f fVar) throws IOException {
        J6.l lVarB;
        J6.l lVarG;
        int i10 = gVar.d & B.f6033c;
        do {
            if (!(fVar instanceof W6.s)) {
                W6.a aVar2 = (W6.a) fVar;
                while (true) {
                    EnumC3751l enumC3751lY = abstractC3748i.Y();
                    if (enumC3751lY == null) {
                        enumC3751lY = EnumC3751l.NOT_AVAILABLE;
                    }
                    switch (enumC3751lY.d) {
                        case 1:
                            aVar.a(fVar);
                            lVar.getClass();
                            fVar = new W6.s(lVar);
                            aVar2.b.add(fVar);
                            break;
                        case 2:
                        case 5:
                        default:
                            aVar2.D(p0(abstractC3748i, gVar));
                            break;
                        case 3:
                            aVar.a(fVar);
                            lVar.getClass();
                            fVar = new W6.a(lVar);
                            aVar2.b.add(fVar);
                            break;
                        case 4:
                            break;
                        case 6:
                            String strC = abstractC3748i.C();
                            lVar.getClass();
                            aVar2.D(W6.l.b(strC));
                            break;
                        case 7:
                            aVar2.D(s0(abstractC3748i, i10, lVar));
                            break;
                        case 8:
                            aVar2.D(r0(abstractC3748i, gVar, lVar));
                            break;
                        case 9:
                            lVar.getClass();
                            aVar2.D(W6.e.b);
                            break;
                        case 10:
                            lVar.getClass();
                            aVar2.D(W6.e.f9807c);
                            break;
                        case 11:
                            lVar.getClass();
                            aVar2.D(W6.q.f9838a);
                            break;
                    }
                }
            } else {
                W6.s sVar = (W6.s) fVar;
                String strW = abstractC3748i.W();
                while (strW != null) {
                    EnumC3751l enumC3751lY2 = abstractC3748i.Y();
                    if (enumC3751lY2 == null) {
                        enumC3751lY2 = EnumC3751l.NOT_AVAILABLE;
                    }
                    int i11 = enumC3751lY2.d;
                    if (i11 == 1) {
                        lVar.getClass();
                        W6.s sVar2 = new W6.s(lVar);
                        J6.l lVarG2 = sVar.G(strW, sVar2);
                        if (lVarG2 != null) {
                            u0(gVar, lVar, strW, sVar, lVarG2, sVar2);
                        }
                        aVar.a(fVar);
                        fVar = sVar2;
                        sVar = fVar;
                    } else if (i11 != 3) {
                        switch (i11) {
                            case 6:
                                String strC2 = abstractC3748i.C();
                                lVar.getClass();
                                lVarB = W6.l.b(strC2);
                                J6.l lVar2 = lVarB;
                                lVarG = sVar.G(strW, lVar2);
                                if (lVarG != null) {
                                    u0(gVar, lVar, strW, sVar, lVarG, lVar2);
                                }
                                break;
                            case 7:
                                lVarB = s0(abstractC3748i, i10, lVar);
                                J6.l lVar22 = lVarB;
                                lVarG = sVar.G(strW, lVar22);
                                if (lVarG != null) {
                                }
                                break;
                            case 8:
                                lVarB = r0(abstractC3748i, gVar, lVar);
                                J6.l lVar222 = lVarB;
                                lVarG = sVar.G(strW, lVar222);
                                if (lVarG != null) {
                                }
                                break;
                            case 9:
                                lVar.getClass();
                                lVarB = W6.e.b;
                                J6.l lVar2222 = lVarB;
                                lVarG = sVar.G(strW, lVar2222);
                                if (lVarG != null) {
                                }
                                break;
                            case 10:
                                lVar.getClass();
                                lVarB = W6.e.f9807c;
                                J6.l lVar22222 = lVarB;
                                lVarG = sVar.G(strW, lVar22222);
                                if (lVarG != null) {
                                }
                                break;
                            case 11:
                                L6.m mVar = L6.m.READ_NULL_PROPERTIES;
                                L6.j jVar = gVar.f3950c.f4796h;
                                jVar.getClass();
                                mVar.getClass();
                                if (!mVar.c(jVar.f4777a)) {
                                    break;
                                } else {
                                    lVar.getClass();
                                    lVarB = W6.q.f9838a;
                                    J6.l lVar222222 = lVarB;
                                    lVarG = sVar.G(strW, lVar222222);
                                    if (lVarG != null) {
                                    }
                                }
                                break;
                            default:
                                lVarB = p0(abstractC3748i, gVar);
                                J6.l lVar2222222 = lVarB;
                                lVarG = sVar.G(strW, lVar2222222);
                                if (lVarG != null) {
                                }
                                break;
                        }
                    } else {
                        lVar.getClass();
                        W6.a aVar3 = new W6.a(lVar);
                        J6.l lVarG3 = sVar.G(strW, aVar3);
                        if (lVarG3 != null) {
                            u0(gVar, lVar, strW, sVar, lVarG3, aVar3);
                        }
                        aVar.a(fVar);
                        fVar = aVar3;
                    }
                    strW = abstractC3748i.W();
                    sVar = sVar;
                }
                int i12 = aVar.b;
                if (i12 == 0) {
                    fVar = null;
                } else {
                    W6.f[] fVarArr = aVar.f6073a;
                    int i13 = i12 - 1;
                    aVar.b = i13;
                    fVar = fVarArr[i13];
                }
            }
        } while (fVar != null);
    }

    @Override // J6.j
    public Boolean o(J6.f fVar) {
        return this.d;
    }

    public final W6.s o0(AbstractC3748i abstractC3748i, J6.g gVar, W6.l lVar, a aVar) throws IOException {
        J6.l lVarM0;
        lVar.getClass();
        W6.s sVar = new W6.s(lVar);
        String strD = abstractC3748i.d();
        while (strD != null) {
            EnumC3751l enumC3751lY = abstractC3748i.Y();
            if (enumC3751lY == null) {
                enumC3751lY = EnumC3751l.NOT_AVAILABLE;
            }
            int i10 = enumC3751lY.d;
            if (i10 == 1) {
                W6.s sVar2 = new W6.s(lVar);
                n0(abstractC3748i, gVar, lVar, aVar, sVar2);
                lVarM0 = sVar2;
            } else if (i10 != 3) {
                lVarM0 = m0(abstractC3748i, gVar);
            } else {
                W6.a aVar2 = new W6.a(lVar);
                n0(abstractC3748i, gVar, lVar, aVar, aVar2);
                lVarM0 = aVar2;
            }
            J6.l lVarG = sVar.G(strD, lVarM0);
            if (lVarG != null) {
                u0(gVar, lVar, strD, sVar, lVarG, lVarM0);
            }
            strD = abstractC3748i.W();
        }
        return sVar;
    }

    public final J6.l p0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        int iF = abstractC3748i.f();
        if (iF == 2) {
            W6.l lVar = gVar.f3950c.f3946l;
            lVar.getClass();
            return new W6.s(lVar);
        }
        if (iF == 8) {
            return r0(abstractC3748i, gVar, gVar.f3950c.f3946l);
        }
        if (iF == 12) {
            return q0(abstractC3748i, gVar);
        }
        gVar.C(this.f6034a, abstractC3748i);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J6.l v0(AbstractC3748i abstractC3748i, J6.g gVar, W6.s sVar, a aVar) throws IOException {
        String strD;
        W6.f sVar2;
        J6.l lVarB;
        if (abstractC3748i.U()) {
            strD = abstractC3748i.W();
        } else {
            if (!abstractC3748i.P(EnumC3751l.FIELD_NAME)) {
                return e(abstractC3748i, gVar);
            }
            strD = abstractC3748i.d();
        }
        W6.l lVar = gVar.f3950c.f3946l;
        while (strD != null) {
            EnumC3751l enumC3751lY = abstractC3748i.Y();
            J6.l lVarT = sVar.t(strD);
            if (lVarT == null) {
                if (enumC3751lY == null) {
                    enumC3751lY = EnumC3751l.NOT_AVAILABLE;
                }
                int i10 = enumC3751lY.d;
                if (i10 == 1) {
                    lVar.getClass();
                    sVar2 = new W6.s(lVar);
                    n0(abstractC3748i, gVar, lVar, aVar, sVar2);
                } else if (i10 != 3) {
                    if (i10 == 6) {
                        String strC = abstractC3748i.C();
                        lVar.getClass();
                        lVarB = W6.l.b(strC);
                    } else if (i10 != 7) {
                        switch (i10) {
                            case 9:
                                lVar.getClass();
                                lVarB = W6.e.b;
                                break;
                            case 10:
                                lVar.getClass();
                                lVarB = W6.e.f9807c;
                                break;
                            case 11:
                                L6.m mVar = L6.m.READ_NULL_PROPERTIES;
                                L6.j jVar = gVar.f3950c.f4796h;
                                jVar.getClass();
                                mVar.getClass();
                                if (mVar.c(jVar.f4777a)) {
                                    lVar.getClass();
                                    lVarB = W6.q.f9838a;
                                }
                                break;
                            default:
                                lVarB = p0(abstractC3748i, gVar);
                                break;
                        }
                    } else {
                        lVarB = t0(abstractC3748i, gVar, lVar);
                    }
                    sVar.I(strD, lVarB);
                } else {
                    lVar.getClass();
                    sVar2 = new W6.a(lVar);
                    n0(abstractC3748i, gVar, lVar, aVar, sVar2);
                }
                lVarB = sVar2;
                sVar.I(strD, lVarB);
            } else if (lVarT instanceof W6.s) {
                if (enumC3751lY == EnumC3751l.START_OBJECT && this.f6072f) {
                    J6.l lVarV0 = v0(abstractC3748i, gVar, (W6.s) lVarT, aVar);
                    if (lVarV0 != lVarT) {
                        sVar.I(strD, lVarV0);
                    }
                }
            } else if ((lVarT instanceof W6.a) && enumC3751lY == EnumC3751l.START_ARRAY && this.e) {
                n0(abstractC3748i, gVar, lVar, aVar, (W6.a) lVarT);
            }
            strD = abstractC3748i.W();
        }
        return sVar;
    }

    public AbstractC0975f(AbstractC0975f<?> abstractC0975f, boolean z4, boolean z7) {
        super(abstractC0975f);
        this.d = abstractC0975f.d;
        this.e = z4;
        this.f6072f = z7;
    }
}
