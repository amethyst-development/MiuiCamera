package Vg;

import Rg.e;
import Rg.f;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes6.dex */
public final class q implements Sg.c, Sg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f9443a;
    public final Ug.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f9444c;
    public final q[] d;
    public final Wg.a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ug.d f9445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f9447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f9448i;

    public q(e composer, Ug.b json, u uVar, q[] qVarArr) {
        kotlin.jvm.internal.l.f(composer, "composer");
        kotlin.jvm.internal.l.f(json, "json");
        this.f9443a = composer;
        this.b = json;
        this.f9444c = uVar;
        this.d = qVarArr;
        this.e = json.b;
        this.f9445f = json.f8817a;
        int iOrdinal = uVar.ordinal();
        if (qVarArr != null) {
            q qVar = qVarArr[iOrdinal];
            if (qVar == null && qVar == this) {
                return;
            }
            qVarArr[iOrdinal] = this;
        }
    }

    @Override // Sg.c
    public final Sg.a a(Rg.d descriptor) {
        q qVar;
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        Ug.b bVar = this.b;
        u uVarB = v.b(descriptor, bVar);
        e eVar = this.f9443a;
        eVar.f(uVarB.f9456a);
        eVar.b();
        String str = this.f9447h;
        if (str != null) {
            String strH = this.f9448i;
            if (strH == null) {
                strH = descriptor.h();
            }
            eVar.d();
            i(str);
            eVar.f(NameUtil.COLON);
            eVar.h();
            i(strH);
            this.f9447h = null;
            this.f9448i = null;
        }
        if (this.f9444c == uVarB) {
            return this;
        }
        q[] qVarArr = this.d;
        return (qVarArr == null || (qVar = qVarArr[uVarB.ordinal()]) == null) ? new q(eVar, bVar, uVarB, qVarArr) : qVar;
    }

    @Override // Sg.a
    public final void b(Rg.d descriptor, int i10, Pg.a serializer, Object obj) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        kotlin.jvm.internal.l.f(serializer, "serializer");
        if (obj != null || this.f9445f.f8821f) {
            kotlin.jvm.internal.l.f(descriptor, "descriptor");
            kotlin.jvm.internal.l.f(serializer, "serializer");
            q(descriptor, i10);
            if (serializer.getDescriptor().b()) {
                o(serializer, obj);
            } else if (obj == null) {
                m();
            } else {
                o(serializer, obj);
            }
        }
    }

    @Override // Sg.c
    public final void c(boolean z4) {
        if (this.f9446g) {
            i(String.valueOf(z4));
        } else {
            ((o) this.f9443a.b).c(String.valueOf(z4));
        }
    }

    @Override // Sg.a
    public final void d(Rg.d descriptor, int i10, long j10) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        q(descriptor, i10);
        l(j10);
    }

    @Override // Sg.a
    public final void e(Rg.d descriptor, int i10, String value) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        kotlin.jvm.internal.l.f(value, "value");
        q(descriptor, i10);
        i(value);
    }

    @Override // Sg.c
    public final void f(int i10) {
        if (this.f9446g) {
            i(String.valueOf(i10));
        } else {
            ((o) this.f9443a.b).d(i10);
        }
    }

    @Override // Sg.a
    public final void g(int i10, int i11, Rg.d descriptor) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        q(descriptor, i10);
        f(i11);
    }

    @Override // Sg.a
    public final void h(Rg.d descriptor, int i10, Pg.a serializer, Object obj) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        kotlin.jvm.internal.l.f(serializer, "serializer");
        q(descriptor, i10);
        o(serializer, obj);
    }

    @Override // Sg.c
    public final void i(String value) {
        byte b;
        kotlin.jvm.internal.l.f(value, "value");
        e eVar = this.f9443a;
        eVar.getClass();
        kotlin.jvm.internal.l.f(value, "value");
        o oVar = (o) eVar.b;
        oVar.a(oVar.b, value.length() + 2);
        char[] cArr = oVar.f9439a;
        int i10 = oVar.b;
        int i11 = i10 + 1;
        cArr[i10] = '\"';
        int length = value.length();
        value.getChars(0, length, cArr, i11);
        int i12 = length + i11;
        int i13 = i11;
        while (i13 < i12) {
            char c6 = cArr[i13];
            byte[] bArr = t.b;
            if (c6 < bArr.length && bArr[c6] != 0) {
                int length2 = value.length();
                for (int i14 = i13 - i11; i14 < length2; i14++) {
                    oVar.a(i13, 2);
                    char cCharAt = value.charAt(i14);
                    byte[] bArr2 = t.b;
                    if (cCharAt >= bArr2.length || (b = bArr2[cCharAt]) == 0) {
                        int i15 = i13 + 1;
                        oVar.f9439a[i13] = cCharAt;
                        i13 = i15;
                    } else {
                        if (b == 1) {
                            String str = t.f9451a[cCharAt];
                            kotlin.jvm.internal.l.c(str);
                            oVar.a(i13, str.length());
                            str.getChars(0, str.length(), oVar.f9439a, i13);
                            int length3 = str.length() + i13;
                            oVar.b = length3;
                            i13 = length3;
                        } else {
                            char[] cArr2 = oVar.f9439a;
                            cArr2[i13] = '\\';
                            cArr2[i13 + 1] = (char) b;
                            i13 += 2;
                            oVar.b = i13;
                        }
                    }
                }
                oVar.a(i13, 1);
                oVar.f9439a[i13] = '\"';
                oVar.b = i13 + 1;
                return;
            }
            i13++;
        }
        cArr[i12] = '\"';
        oVar.b = i12 + 1;
    }

    @Override // Sg.c
    public final void j(double d) {
        boolean z4 = this.f9446g;
        e eVar = this.f9443a;
        if (z4) {
            i(String.valueOf(d));
        } else {
            ((o) eVar.b).c(String.valueOf(d));
        }
        if (this.f9445f.f8826k) {
            return;
        }
        if (Double.isInfinite(d) || Double.isNaN(d)) {
            Double dValueOf = Double.valueOf(d);
            String output = ((o) eVar.b).toString();
            kotlin.jvm.internal.l.f(output, "output");
            throw new j("Unexpected special floating-point value " + dValueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) Jg.i.x(output, -1)));
        }
    }

    @Override // Sg.a
    public final boolean k(Rg.d descriptor) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        return this.f9445f.f8819a;
    }

    @Override // Sg.c
    public final void l(long j10) {
        if (this.f9446g) {
            i(String.valueOf(j10));
        } else {
            ((o) this.f9443a.b).d(j10);
        }
    }

    @Override // Sg.c
    public final void m() {
        this.f9443a.g("null");
    }

    @Override // Sg.c
    public final Wg.b n() {
        return this.e;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    @Override // Sg.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <T> void o(Pg.a serializer, T t10) {
        String strDiscriminator;
        kotlin.jvm.internal.l.f(serializer, "serializer");
        Ug.b json = this.b;
        Ug.d dVar = json.f8817a;
        if (dVar.f8824i) {
            serializer.serialize(this, t10);
            return;
        }
        boolean z4 = serializer instanceof Tg.b;
        if (!z4) {
            int iOrdinal = dVar.f8831p.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    Rg.e kind = serializer.getDescriptor().getKind();
                    if (kotlin.jvm.internal.l.a(kind, f.a.f8287a) || kotlin.jvm.internal.l.a(kind, f.d.f8290a)) {
                    }
                } else if (iOrdinal != 2) {
                    throw new We.h();
                }
            }
            strDiscriminator = null;
        } else if (dVar.f8831p != Ug.a.f8815a) {
            Rg.d descriptor = serializer.getDescriptor();
            kotlin.jvm.internal.l.f(descriptor, "<this>");
            kotlin.jvm.internal.l.f(json, "json");
            Iterator<Annotation> it = descriptor.getAnnotations().iterator();
            while (true) {
                if (!it.hasNext()) {
                    strDiscriminator = json.f8817a.f8825j;
                    break;
                }
                Annotation next = it.next();
                if (next instanceof Ug.c) {
                    strDiscriminator = ((Ug.c) next).discriminator();
                    break;
                }
            }
        } else {
            strDiscriminator = null;
        }
        if (z4) {
            t10.getClass();
            Pg.a aVarI = Ti.b.i((Tg.b) serializer, this, t10);
            if (strDiscriminator != null && (serializer instanceof Pg.c)) {
                Rg.d descriptor2 = aVarI.getDescriptor();
                kotlin.jvm.internal.l.f(descriptor2, "<this>");
                if (Tg.o.a(descriptor2).contains(strDiscriminator)) {
                    throw null;
                }
            }
            Rg.e kind2 = aVarI.getDescriptor().getKind();
            kotlin.jvm.internal.l.f(kind2, "kind");
            if (kind2 instanceof e.b) {
                throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
            }
            if (kind2 instanceof Rg.c) {
                throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
            }
            if (kind2 instanceof Rg.b) {
                throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself");
            }
            serializer = aVarI;
        }
        if (strDiscriminator != null) {
            String strH = serializer.getDescriptor().h();
            this.f9447h = strDiscriminator;
            this.f9448i = strH;
        }
        serializer.serialize(this, t10);
    }

    @Override // Sg.a
    public final void p(Rg.d descriptor) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        u uVar = this.f9444c;
        e eVar = this.f9443a;
        eVar.i();
        eVar.e();
        eVar.f(uVar.b);
    }

    public final void q(Rg.d descriptor, int i10) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        int iOrdinal = this.f9444c.ordinal();
        boolean z4 = true;
        e eVar = this.f9443a;
        if (iOrdinal == 1) {
            if (!eVar.f9430a) {
                eVar.f(',');
            }
            eVar.d();
            return;
        }
        if (iOrdinal == 2) {
            if (eVar.f9430a) {
                this.f9446g = true;
                eVar.d();
                return;
            }
            if (i10 % 2 == 0) {
                eVar.f(',');
                eVar.d();
            } else {
                eVar.f(NameUtil.COLON);
                eVar.h();
                z4 = false;
            }
            this.f9446g = z4;
            return;
        }
        if (iOrdinal == 3) {
            if (i10 == 0) {
                this.f9446g = true;
            }
            if (i10 == 1) {
                eVar.f(',');
                eVar.h();
                this.f9446g = false;
                return;
            }
            return;
        }
        if (!eVar.f9430a) {
            eVar.f(',');
        }
        eVar.d();
        Ug.b json = this.b;
        kotlin.jvm.internal.l.f(json, "json");
        m.c(descriptor, json);
        i(descriptor.f(i10));
        eVar.f(NameUtil.COLON);
        eVar.h();
    }
}
