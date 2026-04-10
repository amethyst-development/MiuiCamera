package Vg;

import A.C0542c0;
import Rg.e;
import Vg.i;
import Vg.n;
import java.util.ArrayList;
import java.util.Arrays;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes6.dex */
public final class p implements Sg.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ug.b f9440a;
    public final u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f9441c;
    public int d;
    public final Ug.d e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f9442f;

    public p(Ug.b json, u uVar, r rVar, Rg.d descriptor) {
        kotlin.jvm.internal.l.f(json, "json");
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        this.f9440a = json;
        this.b = uVar;
        this.f9441c = rVar;
        Wg.a aVar = json.b;
        this.d = -1;
        Ug.d dVar = json.f8817a;
        this.e = dVar;
        this.f9442f = dVar.f8821f ? null : new i(descriptor);
    }

    /* JADX DEBUG: Class process forced to load method for inline: Vg.r.m(Vg.r, java.lang.String, int, java.lang.String, int):void */
    @Override // Sg.b
    public final p a(Rg.d descriptor) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        Ug.b bVar = this.f9440a;
        u uVarB = v.b(descriptor, bVar);
        r rVar = this.f9441c;
        n nVar = rVar.b;
        int i10 = nVar.f9437c + 1;
        nVar.f9437c = i10;
        Object[] objArr = nVar.f9436a;
        if (i10 == objArr.length) {
            int i11 = i10 * 2;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i11);
            kotlin.jvm.internal.l.e(objArrCopyOf, "copyOf(...)");
            nVar.f9436a = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf(nVar.b, i11);
            kotlin.jvm.internal.l.e(iArrCopyOf, "copyOf(...)");
            nVar.b = iArrCopyOf;
        }
        nVar.f9436a[i10] = descriptor;
        rVar.f(uVarB.f9456a);
        if (rVar.q() != 4) {
            int iOrdinal = uVarB.ordinal();
            return (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) ? new p(bVar, uVarB, rVar, descriptor) : (this.b == uVarB && bVar.f8817a.f8821f) ? this : new p(bVar, uVarB, rVar, descriptor);
        }
        r.m(rVar, "Unexpected leading comma", 0, null, 6);
        throw null;
    }

    @Override // Sg.b
    public final long b() {
        return this.f9441c.g();
    }

    @Override // Sg.b
    public final double c() {
        r rVar = this.f9441c;
        String strI = rVar.i();
        try {
            double d = Double.parseDouble(strI);
            if (this.f9440a.f8817a.f8826k || !(Double.isInfinite(d) || Double.isNaN(d))) {
                return d;
            }
            r.m(rVar, "Unexpected special floating-point value " + Double.valueOf(d) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            r.m(rVar, C0542c0.h('\'', "Failed to parse type 'double' for input '", strI), 0, null, 6);
            throw null;
        }
    }

    @Override // Sg.b
    public final String d() {
        Ug.d dVar = this.e;
        r rVar = this.f9441c;
        return dVar.f8820c ? rVar.j() : rVar.h();
    }

    @Override // Sg.b
    public final int e() {
        r rVar = this.f9441c;
        long jG = rVar.g();
        int i10 = (int) jG;
        if (jG == i10) {
            return i10;
        }
        r.m(rVar, "Failed to parse int for input '" + jG + '\'', 0, null, 6);
        throw null;
    }

    @Override // Sg.b
    public final <T> T f(Pg.a deserializer) {
        kotlin.jvm.internal.l.f(deserializer, "deserializer");
        try {
            if ((deserializer instanceof Tg.b) && !this.f9440a.f8817a.f8824i) {
                throw null;
            }
            return (T) deserializer.deserialize(this);
        } catch (Pg.b e) {
            String message = e.getMessage();
            kotlin.jvm.internal.l.c(message);
            if (Cg.p.Q(message, "at path", false)) {
                throw e;
            }
            throw new Pg.b(e.f7948a, e.getMessage() + " at path: " + this.f9441c.b.a(), e);
        }
    }

    @Override // Sg.b
    public final boolean g() {
        boolean z4;
        boolean z7;
        r rVar = this.f9441c;
        int iS = rVar.s();
        String str = rVar.e;
        if (iS == str.length()) {
            r.m(rVar, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(iS) == '\"') {
            iS++;
            z4 = true;
        } else {
            z4 = false;
        }
        int iR = rVar.r(iS);
        if (iR >= str.length() || iR == -1) {
            r.m(rVar, "EOF", 0, null, 6);
            throw null;
        }
        int i10 = iR + 1;
        int iCharAt = str.charAt(iR) | ' ';
        if (iCharAt == 102) {
            rVar.c(i10, "alse");
            z7 = false;
        } else {
            if (iCharAt != 116) {
                r.m(rVar, "Expected valid boolean literal prefix, but had '" + rVar.i() + '\'', 0, null, 6);
                throw null;
            }
            rVar.c(i10, "rue");
            z7 = true;
        }
        if (z4) {
            if (rVar.f9449a == str.length()) {
                r.m(rVar, "EOF", 0, null, 6);
                throw null;
            }
            if (str.charAt(rVar.f9449a) != '\"') {
                r.m(rVar, "Expected closing quotation mark", 0, null, 6);
                throw null;
            }
            rVar.f9449a++;
        }
        return z7;
    }

    @Override // Sg.b
    public final boolean h() {
        i iVar = this.f9442f;
        return ((iVar != null ? iVar.b : false) || this.f9441c.u(true)) ? false : true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v18, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r3v19, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r3v21, resolved type: java.lang.Object[] */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x013b, code lost:
    
        if (r11 == null) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x013d, code lost:
    
        r0 = r11.f9433a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0141, code lost:
    
        if (r9 >= 64) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0143, code lost:
    
        r0.f8690c |= 1 << r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x014c, code lost:
    
        r1 = (r9 >>> 6) - 1;
        r0 = r0.d;
        r0[r1] = (1 << (r9 & 63)) | r0[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x015d, code lost:
    
        r11 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(Rg.d descriptor) throws Throwable {
        boolean zT;
        boolean z4;
        boolean z7;
        String strH;
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        u uVar = this.b;
        int iOrdinal = uVar.ordinal();
        r rVar = this.f9441c;
        boolean z10 = true;
        int i10 = 0;
        zT = false;
        boolean zT2 = false;
        Throwable th2 = null;
        char c6 = NameUtil.COLON;
        Ug.b bVar = this.f9440a;
        int i11 = -1;
        n nVar = rVar.b;
        if (iOrdinal == 0) {
            boolean zT3 = rVar.t();
            while (true) {
                boolean zB = rVar.b();
                i iVar = this.f9442f;
                if (zB) {
                    Ug.d dVar = this.e;
                    boolean z11 = dVar.f8820c;
                    String strJ = z11 ? rVar.j() : rVar.d();
                    rVar.f(c6);
                    int iB = m.b(descriptor, bVar, strJ);
                    if (iB == -3) {
                        zT = false;
                        z4 = true;
                    } else {
                        if (!dVar.f8823h) {
                            break;
                        }
                        boolean zI = descriptor.i(iB);
                        Rg.d dVarD = descriptor.d(iB);
                        if (!zI || dVarD.b() || !rVar.u(z10)) {
                            if (!kotlin.jvm.internal.l.a(dVarD.getKind(), e.b.f8286a) || (dVarD.b() && rVar.u(false))) {
                                break;
                            }
                            byte bQ = rVar.q();
                            if (z11) {
                                if (bQ == 1 || bQ == 0) {
                                    strH = rVar.i();
                                    rVar.f9450c = strH;
                                }
                                strH = null;
                            } else {
                                if (bQ == 1) {
                                    strH = rVar.h();
                                    rVar.f9450c = strH;
                                }
                                strH = null;
                            }
                            if (strH == null) {
                                break;
                            }
                            int iB2 = m.b(dVarD, bVar, strH);
                            boolean z12 = !bVar.f8817a.f8821f && dVarD.b();
                            if (iB2 != -3 || (!zI && !z12)) {
                                break;
                            }
                            rVar.h();
                        }
                        zT = rVar.t();
                        z4 = false;
                    }
                    if (!z4) {
                        zT3 = zT;
                        z10 = true;
                    } else {
                        if (!dVar.b) {
                            rVar.l(Cg.p.Z(6, rVar.p().subSequence(0, rVar.f9449a).toString(), strJ), C0542c0.h('\'', "Encountered an unknown key '", strJ), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                            throw null;
                        }
                        ArrayList arrayList = new ArrayList();
                        byte bQ2 = rVar.q();
                        if (bQ2 == 8 || bQ2 == 6) {
                            while (true) {
                                byte bQ3 = rVar.q();
                                z7 = true;
                                if (bQ3 != 1) {
                                    if (bQ3 == 8 || bQ3 == 6) {
                                        arrayList.add(Byte.valueOf(bQ3));
                                    } else {
                                        String str = rVar.e;
                                        if (bQ3 == 9) {
                                            if (((Number) Xe.u.c0(arrayList)).byteValue() != 8) {
                                                throw Jg.i.a(str, rVar.f9449a, "found ] instead of } at path: " + nVar);
                                            }
                                            Xe.q.K(arrayList);
                                        } else if (bQ3 == 7) {
                                            if (((Number) Xe.u.c0(arrayList)).byteValue() != 6) {
                                                throw Jg.i.a(str, rVar.f9449a, "found } instead of ] at path: " + nVar);
                                            }
                                            Xe.q.K(arrayList);
                                        } else if (bQ3 == 10) {
                                            r.m(rVar, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6);
                                            throw null;
                                        }
                                    }
                                    rVar.e();
                                    if (arrayList.size() == 0) {
                                        break;
                                    }
                                } else if (z11) {
                                    rVar.i();
                                } else {
                                    rVar.d();
                                }
                            }
                        } else {
                            rVar.i();
                            z7 = true;
                        }
                        zT3 = rVar.t();
                        z10 = z7;
                    }
                    th2 = null;
                    c6 = NameUtil.COLON;
                } else {
                    if (zT3 && !bVar.f8817a.f8829n) {
                        Jg.i.r(rVar);
                        throw th2;
                    }
                    if (iVar != null) {
                        Tg.f fVar = iVar.f9433a;
                        Rg.d dVar2 = fVar.f8689a;
                        int iE = dVar2.e();
                        while (true) {
                            long j10 = fVar.f8690c;
                            long j11 = -1;
                            i.a aVar = fVar.b;
                            if (j10 != -1) {
                                int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j10);
                                fVar.f8690c |= 1 << iNumberOfTrailingZeros;
                                if (((Boolean) aVar.mo1invoke(dVar2, Integer.valueOf(iNumberOfTrailingZeros))).booleanValue()) {
                                    i11 = iNumberOfTrailingZeros;
                                    break;
                                }
                            } else if (iE > 64) {
                                long[] jArr = fVar.d;
                                int length = jArr.length;
                                loop3: while (i10 < length) {
                                    int i12 = i10 + 1;
                                    int i13 = i12 * 64;
                                    long j12 = jArr[i10];
                                    while (j12 != j11) {
                                        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j12);
                                        j12 |= 1 << iNumberOfTrailingZeros2;
                                        int i14 = iNumberOfTrailingZeros2 + i13;
                                        if (((Boolean) aVar.mo1invoke(dVar2, Integer.valueOf(i14))).booleanValue()) {
                                            jArr[i10] = j12;
                                            i11 = i14;
                                            break loop3;
                                        }
                                        j11 = -1;
                                    }
                                    jArr[i10] = j12;
                                    i10 = i12;
                                    j11 = -1;
                                }
                            }
                        }
                    } else {
                        i11 = -1;
                    }
                }
            }
        } else if (iOrdinal != 2) {
            boolean zT4 = rVar.t();
            if (rVar.b()) {
                int i15 = this.d;
                if (i15 != -1 && !zT4) {
                    r.m(rVar, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                i11 = i15 + 1;
                this.d = i11;
            } else if (zT4 && !bVar.f8817a.f8829n) {
                Jg.i.q(rVar, "array");
                throw null;
            }
        } else {
            int i16 = this.d;
            Object[] objArr = i16 % 2 != 0;
            if (objArr != true) {
                rVar.f(NameUtil.COLON);
            } else if (i16 != -1) {
                zT2 = rVar.t();
            }
            if (rVar.b()) {
                if (objArr != false) {
                    if (this.d == -1) {
                        int i17 = rVar.f9449a;
                        if (zT2) {
                            r.m(rVar, "Unexpected leading comma", i17, null, 4);
                            throw null;
                        }
                    } else {
                        int i18 = rVar.f9449a;
                        if (!zT2) {
                            r.m(rVar, "Expected comma after the key-value pair", i18, null, 4);
                            throw null;
                        }
                    }
                }
                i11 = this.d + 1;
                this.d = i11;
            } else if (zT2 && !bVar.f8817a.f8829n) {
                Jg.i.r(rVar);
                throw null;
            }
        }
        if (uVar != u.e) {
            nVar.b[nVar.f9437c] = i11;
        }
        return i11;
    }

    public final int j(Rg.d descriptor, int i10) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        return e();
    }

    public final long k(Rg.d descriptor, int i10) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        return b();
    }

    public final Object l(Rg.d descriptor, int i10, Pg.a deserializer, Object obj) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        kotlin.jvm.internal.l.f(deserializer, "deserializer");
        if (deserializer.getDescriptor().b() || h()) {
            return f(deserializer);
        }
        return null;
    }

    public final <T> T m(Rg.d descriptor, int i10, Pg.a deserializer, T t10) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        kotlin.jvm.internal.l.f(deserializer, "deserializer");
        boolean z4 = this.b == u.e && (i10 & 1) == 0;
        n nVar = this.f9441c.b;
        if (z4) {
            int[] iArr = nVar.b;
            int i11 = nVar.f9437c;
            if (iArr[i11] == -2) {
                nVar.f9436a[i11] = n.a.f9438a;
            }
        }
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        kotlin.jvm.internal.l.f(deserializer, "deserializer");
        T t11 = (T) f(deserializer);
        if (z4) {
            int[] iArr2 = nVar.b;
            int i12 = nVar.f9437c;
            if (iArr2[i12] != -2) {
                int i13 = i12 + 1;
                nVar.f9437c = i13;
                Object[] objArr = nVar.f9436a;
                if (i13 == objArr.length) {
                    int i14 = i13 * 2;
                    Object[] objArrCopyOf = Arrays.copyOf(objArr, i14);
                    kotlin.jvm.internal.l.e(objArrCopyOf, "copyOf(...)");
                    nVar.f9436a = objArrCopyOf;
                    int[] iArrCopyOf = Arrays.copyOf(nVar.b, i14);
                    kotlin.jvm.internal.l.e(iArrCopyOf, "copyOf(...)");
                    nVar.b = iArrCopyOf;
                }
            }
            Object[] objArr2 = nVar.f9436a;
            int i15 = nVar.f9437c;
            objArr2[i15] = t11;
            nVar.b[i15] = -2;
        }
        return t11;
    }

    public final String n(Rg.d descriptor, int i10) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        return d();
    }

    public final void o(Rg.d descriptor) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        Ug.b bVar = this.f9440a;
        if (bVar.f8817a.b && descriptor.e() == 0) {
            while (i(descriptor) != -1) {
            }
        }
        r rVar = this.f9441c;
        if (rVar.t() && !bVar.f8817a.f8829n) {
            Jg.i.q(rVar, "");
            throw null;
        }
        rVar.f(this.b.b);
        n nVar = rVar.b;
        int i10 = nVar.f9437c;
        int[] iArr = nVar.b;
        if (iArr[i10] == -2) {
            iArr[i10] = -1;
            nVar.f9437c = i10 - 1;
        }
        int i11 = nVar.f9437c;
        if (i11 != -1) {
            nVar.f9437c = i11 - 1;
        }
    }
}
