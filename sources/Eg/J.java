package Eg;

import A.C0535a3;
import A.M2;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Jg.C0899f;
import af.InterfaceC1188e;
import ag.C1196c;
import ag.C1199f;
import android.text.TextUtils;
import android.util.Log;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import java.io.Closeable;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import rg.AbstractC3250C;
import rg.AbstractC3275w;
import tg.C3390f;
import xcrash.XCrash;

/* JADX INFO: loaded from: classes6.dex */
public class J {
    public static void a(String str, String str2, String str3) throws Throwable {
        RandomAccessFile randomAccessFile;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str3 == null) {
            return;
        }
        String str4 = str2 + str3 + "\n\n";
        xcrash.d.f30113i.getClass();
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                try {
                    randomAccessFile = new RandomAccessFile(str, "rws");
                } catch (Exception unused) {
                    return;
                }
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            long j10 = 0;
            if (randomAccessFile.length() > 0) {
                MappedByteBuffer map = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile.length());
                long length = randomAccessFile.length();
                while (length > 0 && map.get(((int) length) - 1) == 0) {
                    length--;
                }
                j10 = length;
            }
            randomAccessFile.seek(j10);
            randomAccessFile.write(str4.getBytes("UTF-8"));
            randomAccessFile.close();
        } catch (Exception e2) {
            e = e2;
            randomAccessFile2 = randomAccessFile;
            ((Ae.b) XCrash.d).getClass();
            Log.e("xcrash", "FileManager appendText failed", e);
            if (randomAccessFile2 == null) {
            } else {
                randomAccessFile2.close();
            }
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }

    public static final void b(Closeable closeable, Throwable th2) {
        if (closeable != null) {
            if (th2 == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th3) {
                M2.c(th2, th3);
            }
        }
    }

    public static final String c(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final InterfaceC0755h d(InterfaceC0758k interfaceC0758k) {
        kotlin.jvm.internal.l.f(interfaceC0758k, "<this>");
        InterfaceC0758k interfaceC0758kD = interfaceC0758k.d();
        if (interfaceC0758kD == null || (interfaceC0758k instanceof Bf.E)) {
            return null;
        }
        if (!(interfaceC0758kD.d() instanceof Bf.E)) {
            return d(interfaceC0758kD);
        }
        if (interfaceC0758kD instanceof InterfaceC0755h) {
            return (InterfaceC0755h) interfaceC0758kD;
        }
        return null;
    }

    public static final boolean f(AbstractC3250C abstractC3250C) {
        kotlin.jvm.internal.l.f(abstractC3250C, "<this>");
        rg.q0 q0VarG0 = abstractC3250C.G0();
        return (q0VarG0 instanceof C3390f) || ((q0VarG0 instanceof AbstractC3275w) && (((AbstractC3275w) q0VarG0).K0() instanceof C3390f));
    }

    public static final InterfaceC0752e g(Ef.I i10, C1196c fqName) {
        InterfaceC0755h interfaceC0755hE;
        kg.i iVarB;
        Jf.b bVar = Jf.b.f4081a;
        kotlin.jvm.internal.l.f(i10, "<this>");
        kotlin.jvm.internal.l.f(fqName, "fqName");
        if (fqName.d()) {
            return null;
        }
        C1196c c1196cE = fqName.e();
        kotlin.jvm.internal.l.e(c1196cE, "fqName.parent()");
        kg.i iVarL = i10.x(c1196cE).l();
        C1199f c1199fF = fqName.f();
        kotlin.jvm.internal.l.e(c1199fF, "fqName.shortName()");
        InterfaceC0755h interfaceC0755hE2 = ((kg.a) iVarL).e(c1199fF, bVar);
        InterfaceC0752e interfaceC0752e = interfaceC0755hE2 instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0755hE2 : null;
        if (interfaceC0752e != null) {
            return interfaceC0752e;
        }
        C1196c c1196cE2 = fqName.e();
        kotlin.jvm.internal.l.e(c1196cE2, "fqName.parent()");
        InterfaceC0752e interfaceC0752eG = g(i10, c1196cE2);
        if (interfaceC0752eG == null || (iVarB = interfaceC0752eG.B()) == null) {
            interfaceC0755hE = null;
        } else {
            C1199f c1199fF2 = fqName.f();
            kotlin.jvm.internal.l.e(c1199fF2, "fqName.shortName()");
            interfaceC0755hE = iVarB.e(c1199fF2, bVar);
        }
        if (interfaceC0755hE instanceof InterfaceC0752e) {
            return (InterfaceC0752e) interfaceC0755hE;
        }
        return null;
    }

    public static String h(String input) {
        kotlin.jvm.internal.l.f(input, "input");
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        int length = input.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = input.charAt(i10);
            byte directionality = Character.getDirectionality(cCharAt);
            if (directionality == 1 || directionality == 2) {
                sb3.insert(0, cCharAt);
            } else {
                if (sb3.length() > 0) {
                    sb2.append((CharSequence) sb3);
                    sb3 = new StringBuilder();
                }
                sb2.append(cCharAt);
            }
        }
        if (sb3.length() > 0) {
            sb2.append((CharSequence) sb3);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "sb.toString()");
        return string;
    }

    public static final String i(InterfaceC1188e interfaceC1188e) {
        Object objA;
        if (interfaceC1188e instanceof C0899f) {
            return ((C0899f) interfaceC1188e).toString();
        }
        try {
            objA = interfaceC1188e + '@' + c(interfaceC1188e);
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        if (We.k.a(objA) != null) {
            objA = interfaceC1188e.getClass().getName() + '@' + c(interfaceC1188e);
        }
        return (String) objA;
    }

    public static final Object j(long j10, lf.p pVar, AbstractC1446c abstractC1446c) throws Throwable {
        Object c0856u;
        Object objV;
        if (j10 <= 0) {
            throw new H0("Timed out immediately", null);
        }
        I0 i02 = new I0(j10, abstractC1446c);
        C0535a3.w(i02, true, new C0826b0(Q.c(i02.d.getContext()).j(i02.e, i02, i02.f2443c)));
        try {
            kotlin.jvm.internal.H.d(2, pVar);
            c0856u = pVar.mo1invoke(i02, i02);
        } catch (Throwable th2) {
            c0856u = new C0856u(th2, false);
        }
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        if (c0856u == enumC1371a || (objV = i02.V(c0856u)) == v0.b) {
            return enumC1371a;
        }
        if (objV instanceof C0856u) {
            Throwable th3 = ((C0856u) objV).f2480a;
            if (!(th3 instanceof H0) || ((H0) th3).f2431a != i02) {
                throw th3;
            }
            if (c0856u instanceof C0856u) {
                throw ((C0856u) c0856u).f2480a;
            }
        } else {
            c0856u = v0.b(objV);
        }
        return c0856u;
    }

    public ArrayList e() {
        throw null;
    }
}
