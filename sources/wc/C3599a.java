package wc;

import A3.H2;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: wc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3599a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f29907a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29908c;
    public final String d;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f29909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<String> f29910g;

    /* JADX INFO: renamed from: wc.a$a, reason: collision with other inner class name */
    public static final class C0437a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f29911a;
        public String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f29912c;
        public String d;
        public String e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public double f29913f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<String> f29914g;
    }

    public C3599a(double d, String str, String str2, String str3, String str4, double d10, List<String> list) {
        this.f29907a = d;
        this.b = str;
        this.f29908c = str2;
        this.d = str3;
        this.e = str4;
        this.f29909f = d10;
        this.f29910g = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3599a)) {
            return false;
        }
        C3599a c3599a = (C3599a) obj;
        return Double.compare(this.f29907a, c3599a.f29907a) == 0 && l.a(this.b, c3599a.b) && l.a(this.f29908c, c3599a.f29908c) && l.a(this.d, c3599a.d) && l.a(this.e, c3599a.e) && Double.compare(this.f29909f, c3599a.f29909f) == 0 && l.a(this.f29910g, c3599a.f29910g);
    }

    public final int hashCode() {
        return this.f29910g.hashCode() + ((Double.hashCode(this.f29909f) + H2.b(H2.b(H2.b(H2.b(Double.hashCode(this.f29907a) * 31, 31, this.b), 31, this.f29908c), 31, this.d), 31, this.e)) * 31);
    }

    public final String toString() {
        return "FontData(size=" + this.f29907a + ", colorRef=" + this.b + ", typeface=" + this.f29908c + ", variation=" + this.d + ", textAlign=" + this.e + ", letterSpacing=" + this.f29909f + ", shadow=" + this.f29910g + ")";
    }
}
