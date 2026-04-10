package Wh;

import Wh.a;
import java.io.PrintWriter;
import java.util.Calendar;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends Wh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f9936a;

    public class a extends ThreadLocal<c> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final c initialValue() {
            return new c();
        }
    }

    /* JADX INFO: renamed from: Wh.b$b, reason: collision with other inner class name */
    public static class C0135b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public StringBuilder f9937a;
        public Calendar b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f9938c;
        public long d;
        public long e;
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0135b f9939a;
        public final StringBuilder b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final PrintWriter f9940c;

        public c() {
            C0135b c0135b = new C0135b();
            c0135b.f9937a = new StringBuilder();
            c0135b.b = Calendar.getInstance();
            this.f9939a = c0135b;
            StringBuilder sb2 = new StringBuilder();
            this.b = sb2;
            this.f9940c = new PrintWriter(new a.C0134a(sb2));
        }
    }

    public final String b(String str, String str2, long j10, Th.a aVar, String str3, Throwable th2) {
        c cVar = this.f9936a.get();
        StringBuilder sb2 = cVar.b;
        sb2.setLength(0);
        C0135b c0135b = cVar.f9939a;
        long j11 = c0135b.f9938c;
        StringBuilder sb3 = c0135b.f9937a;
        if (j10 != j11) {
            long j12 = c0135b.d;
            if (j12 == 0 || j10 < j12 || j10 >= j12 + 60000) {
                sb3.setLength(0);
                Calendar calendar = c0135b.b;
                calendar.setTimeInMillis(j10);
                sb3.append(calendar.get(1));
                sb3.append(NameUtil.HYPHEN);
                Wh.a.a(sb3, calendar.get(2) + 1, 2);
                sb3.append(NameUtil.HYPHEN);
                Wh.a.a(sb3, calendar.get(5), 2);
                sb3.append(' ');
                Wh.a.a(sb3, calendar.get(11), 2);
                sb3.append(NameUtil.COLON);
                Wh.a.a(sb3, calendar.get(12), 2);
                sb3.append(NameUtil.COLON);
                Wh.a.a(sb3, calendar.get(13), 2);
                sb3.append(',');
                Wh.a.a(sb3, calendar.get(14), 3);
                c0135b.d = (j10 / 60000) * 60000;
                c0135b.e = (j10 / 1000) * 1000;
            } else {
                long j13 = c0135b.e;
                if (j10 < j13 || j10 >= 1000 + j13) {
                    int i10 = (int) (j10 - j12);
                    int i11 = i10 / 1000;
                    int i12 = i11 * 1000;
                    sb3.setLength(sb3.length() - 6);
                    Wh.a.a(sb3, i11, 2);
                    sb3.append(',');
                    Wh.a.a(sb3, i10 - i12, 3);
                    c0135b.e = c0135b.d + ((long) i12);
                } else {
                    sb3.setLength(sb3.length() - 3);
                    Wh.a.a(sb3, (int) (j10 - j13), 3);
                }
            }
            c0135b.f9938c = j10;
        }
        sb2.append((CharSequence) sb3);
        sb2.append(" - ");
        sb2.append('[');
        sb2.append(aVar.name());
        sb2.append("::");
        sb2.append(str);
        sb2.append(']');
        sb2.append(" - ");
        sb2.append(str2);
        sb2.append(": ");
        sb2.append(str3);
        sb2.append('\n');
        if (th2 != null) {
            th2.printStackTrace(cVar.f9940c);
        }
        if (sb2.length() > 8192) {
            sb2.setLength(8192);
            sb2.trimToSize();
        }
        return sb2.toString();
    }
}
