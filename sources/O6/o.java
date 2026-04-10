package O6;

import a7.q;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Currency;
import java.util.IllformedLocaleException;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Pattern;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o<T> extends E<T> {
    public static final /* synthetic */ int d = 0;

    public static class a extends o<Object> {
        public final int e;

        public a(Class<?> cls, int i10) {
            super(cls);
            this.e = i10;
        }

        @Override // J6.j
        public final Object j(J6.g gVar) throws J6.k {
            int i10 = this.e;
            if (i10 == 3) {
                return URI.create("");
            }
            if (i10 != 8) {
                return null;
            }
            return Locale.ROOT;
        }

        /* JADX WARN: Removed duplicated region for block: B:52:0x00bc  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00c4  */
        @Override // O6.o
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object l0(J6.g gVar, String str) throws IOException {
            int i10 = -1;
            switch (this.e) {
                case 1:
                    return new File(str);
                case 2:
                    return new URL(str);
                case 3:
                    return URI.create(str);
                case 4:
                    try {
                        return gVar.e().l(str);
                    } catch (Exception e) {
                        gVar.w(this.f6034a, b7.i.q(e));
                        throw null;
                    }
                case 5:
                    a7.q qVar = gVar.e().f10768c;
                    qVar.getClass();
                    q.a aVar = new q.a(str.trim());
                    J6.i iVarB = qVar.b(aVar);
                    if (aVar.hasMoreTokens()) {
                        throw a7.q.a(aVar, "Unexpected tokens after complete type");
                    }
                    return iVarB;
                case 6:
                    return Currency.getInstance(str);
                case 7:
                    return Pattern.compile(str);
                case 8:
                    int length = str.length();
                    int i11 = 0;
                    while (true) {
                        if (i11 < length) {
                            char cCharAt = str.charAt(i11);
                            if (cCharAt != '_' && cCharAt != '-') {
                                i11++;
                            }
                        } else {
                            i11 = -1;
                        }
                    }
                    if (i11 < 0) {
                        return new Locale(str);
                    }
                    String strSubstring = str.substring(0, i11);
                    String strSubstring2 = str.substring(i11 + 1);
                    int length2 = strSubstring2.length();
                    for (int i12 = 0; i12 < length2; i12++) {
                        char cCharAt2 = strSubstring2.charAt(i12);
                        if (cCharAt2 == '_' || cCharAt2 == '-') {
                            i10 = i12;
                            if (i10 >= 0) {
                                return new Locale(strSubstring, strSubstring2);
                            }
                            String strSubstring3 = strSubstring2.substring(0, i10);
                            int iIndexOf = strSubstring2.indexOf("_#");
                            if (iIndexOf < 0) {
                                return new Locale(strSubstring, strSubstring3, strSubstring2.substring(i10 + 1));
                            }
                            String strSubstring4 = "";
                            if (iIndexOf > 0 && iIndexOf > i10) {
                                try {
                                    strSubstring4 = strSubstring2.substring(i10 + 1, iIndexOf);
                                } catch (IllformedLocaleException unused) {
                                    return new Locale(strSubstring, strSubstring3, "");
                                }
                            }
                            String strSubstring5 = strSubstring2.substring(iIndexOf + 2);
                            int iIndexOf2 = strSubstring5.indexOf(95);
                            if (iIndexOf2 < 0) {
                                int iIndexOf3 = strSubstring5.indexOf(45);
                                return iIndexOf3 < 0 ? new Locale.Builder().setLanguage(strSubstring).setRegion(strSubstring3).setVariant(strSubstring4).setScript(strSubstring5).build() : new Locale.Builder().setLanguage(strSubstring).setRegion(strSubstring3).setVariant(strSubstring4).setExtension(strSubstring5.charAt(0), strSubstring5.substring(iIndexOf3 + 1)).build();
                            }
                            int length3 = strSubstring5.length();
                            Locale.Builder script = new Locale.Builder().setLanguage(strSubstring).setRegion(strSubstring3).setVariant(strSubstring4).setScript(strSubstring5.substring(0, iIndexOf2));
                            int i13 = iIndexOf2 + 1;
                            if (i13 < length3) {
                                script = script.setExtension(strSubstring5.charAt(i13), strSubstring5.substring(Math.min(length3, iIndexOf2 + 3)));
                            }
                            return script.build();
                        }
                    }
                    if (i10 >= 0) {
                    }
                    break;
                case 9:
                    return Charset.forName(str);
                case 10:
                    return TimeZone.getTimeZone(str);
                case 11:
                    return InetAddress.getByName(str);
                case 12:
                    if (str.startsWith("[")) {
                        int iLastIndexOf = str.lastIndexOf(93);
                        if (iLastIndexOf == -1) {
                            throw new P6.c(gVar.f3951f, "Bracketed IPv6 address must contain closing bracket", str);
                        }
                        int iIndexOf4 = str.indexOf(58, iLastIndexOf);
                        return new InetSocketAddress(str.substring(0, iLastIndexOf + 1), iIndexOf4 > -1 ? Integer.parseInt(str.substring(iIndexOf4 + 1)) : 0);
                    }
                    int iIndexOf5 = str.indexOf(58);
                    if (iIndexOf5 >= 0) {
                        int i14 = iIndexOf5 + 1;
                        if (str.indexOf(58, i14) < 0) {
                            return new InetSocketAddress(str.substring(0, iIndexOf5), Integer.parseInt(str.substring(i14)));
                        }
                    }
                    return new InetSocketAddress(str, 0);
                default:
                    I6.p.c();
                    throw null;
            }
        }

        @Override // O6.o
        public final Object o0(J6.g gVar) throws IOException {
            return j(gVar);
        }

        @Override // O6.o
        public final boolean p0() {
            return this.e != 7;
        }
    }

    public static class b extends o<Object> {
        @Override // O6.o, J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            String strM = abstractC3748i.M();
            return strM != null ? new StringBuffer(strM) : super.e(abstractC3748i, gVar);
        }

        @Override // J6.j
        public final Object j(J6.g gVar) {
            return new StringBuffer();
        }

        @Override // O6.o
        public final Object l0(J6.g gVar, String str) throws IOException {
            return new StringBuffer(str);
        }

        @Override // O6.o, O6.E, J6.j
        public final a7.f n() {
            return a7.f.f10722j;
        }
    }

    public static class c extends o<Object> {
        @Override // O6.o, J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            String strM = abstractC3748i.M();
            return strM != null ? new StringBuilder(strM) : super.e(abstractC3748i, gVar);
        }

        @Override // J6.j
        public final Object j(J6.g gVar) throws J6.k {
            return new StringBuilder();
        }

        @Override // O6.o
        public final Object l0(J6.g gVar, String str) throws IOException {
            return new StringBuilder(str);
        }

        @Override // O6.o, O6.E, J6.j
        public final a7.f n() {
            return a7.f.f10722j;
        }
    }

    public static o<?> q0(Class<?> cls) {
        int i10;
        if (cls == File.class) {
            i10 = 1;
        } else if (cls == URL.class) {
            i10 = 2;
        } else if (cls == URI.class) {
            i10 = 3;
        } else if (cls == Class.class) {
            i10 = 4;
        } else if (cls == J6.i.class) {
            i10 = 5;
        } else if (cls == Currency.class) {
            i10 = 6;
        } else if (cls == Pattern.class) {
            i10 = 7;
        } else if (cls == Locale.class) {
            i10 = 8;
        } else if (cls == Charset.class) {
            i10 = 9;
        } else if (cls == TimeZone.class) {
            i10 = 10;
        } else if (cls == InetAddress.class) {
            i10 = 11;
        } else {
            if (cls != InetSocketAddress.class) {
                if (cls == StringBuilder.class) {
                    return new c(StringBuilder.class);
                }
                if (cls == StringBuffer.class) {
                    return new b(StringBuffer.class);
                }
                return null;
            }
            i10 = 12;
        }
        return new a(cls, i10);
    }

    @Override // J6.j
    public T e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        String strM = abstractC3748i.M();
        Class<?> cls = this.f6034a;
        if (strM == null) {
            EnumC3751l enumC3751lE = abstractC3748i.e();
            if (enumC3751lE == EnumC3751l.START_OBJECT) {
                gVar.C(cls, abstractC3748i);
                throw null;
            }
            if (enumC3751lE == EnumC3751l.START_ARRAY) {
                return C(abstractC3748i, gVar);
            }
            if (enumC3751lE != EnumC3751l.VALUE_EMBEDDED_OBJECT) {
                gVar.C(cls, abstractC3748i);
                throw null;
            }
            T t10 = (T) abstractC3748i.r();
            if (t10 == null) {
                return null;
            }
            return cls.isAssignableFrom(t10.getClass()) ? t10 : (T) m0(gVar, t10);
        }
        if (strM.isEmpty()) {
            return (T) n0(gVar);
        }
        if (p0()) {
            String strTrim = strM.trim();
            if (strTrim != strM && strTrim.isEmpty()) {
                return (T) n0(gVar);
            }
            strM = strTrim;
        }
        try {
            return (T) l0(gVar, strM);
        } catch (IllegalArgumentException | MalformedURLException e) {
            String message = e.getMessage();
            P6.c cVarX = gVar.X(cls, strM, message != null ? "not a valid textual representation, problem: ".concat(message) : "not a valid textual representation");
            cVarX.initCause(e);
            throw cVarX;
        }
    }

    public abstract Object l0(J6.g gVar, String str) throws IOException;

    public Object m0(J6.g gVar, Object obj) throws IOException {
        gVar.T(this, "Don't know how to convert embedded Object of type %s into %s", obj.getClass().getName(), this.f6034a.getName());
        throw null;
    }

    @Override // O6.E, J6.j
    public a7.f n() {
        return a7.f.f10725m;
    }

    public final Object n0(J6.g gVar) throws IOException {
        L6.b bVarM = gVar.m(n(), this.f6034a, L6.d.f4769f);
        if (bVarM == L6.b.f4764a) {
            gVar.T(this, "Cannot coerce empty String (\"\") to %s (but could if enabling coercion using `CoercionConfig`)", B());
            throw null;
        }
        if (bVarM == L6.b.f4765c) {
            return null;
        }
        return bVarM == L6.b.d ? j(gVar) : o0(gVar);
    }

    public Object o0(J6.g gVar) throws IOException {
        return null;
    }

    public boolean p0() {
        return true;
    }
}
