package yc;

import A.C0594m2;
import A.W;
import A3.H2;
import Cg.m;
import Cg.p;
import android.graphics.Color;
import java.util.ArrayList;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: yc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3719a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f30385a;
    public final ArrayList<C0452a> b = new ArrayList<>();

    /* JADX INFO: renamed from: yc.a$a, reason: collision with other inner class name */
    public static final class C0452a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f30386a;
        public final String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f30387c;
        public boolean d;
        public final String e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f30388f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final ArrayList<String> f30389g;

        public C0452a(String str, String str2, String str3, boolean z4, String str4, String str5, ArrayList<String> arrayList) {
            this.f30386a = str;
            this.b = str2;
            this.f30387c = str3;
            this.d = z4;
            this.e = str4;
            this.f30388f = str5;
            this.f30389g = arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0452a)) {
                return false;
            }
            C0452a c0452a = (C0452a) obj;
            return l.a(this.f30386a, c0452a.f30386a) && l.a(this.b, c0452a.b) && l.a(this.f30387c, c0452a.f30387c) && this.d == c0452a.d && l.a(this.e, c0452a.e) && l.a(this.f30388f, c0452a.f30388f) && l.a(this.f30389g, c0452a.f30389g);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v3, types: [int] */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r2v7 */
        public final int hashCode() {
            int iB = H2.b(H2.b(this.f30386a.hashCode() * 31, 31, this.b), 31, this.f30387c);
            boolean z4 = this.d;
            ?? r22 = z4;
            if (z4) {
                r22 = 1;
            }
            return this.f30389g.hashCode() + H2.b(H2.b((iB + r22) * 31, 31, this.e), 31, this.f30388f);
        }

        public final String toString() {
            return "Background(name=" + this.f30386a + ", desc=" + this.b + ", iconStr=" + this.f30387c + ", isWCGOn=" + this.d + ", valueStr=" + this.e + ", valueMiviStr=" + this.f30388f + ", foreground=" + this.f30389g + ")";
        }
    }

    /* JADX INFO: renamed from: yc.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f30390a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f30391c;
        public final String d;

        /* JADX INFO: renamed from: yc.a$b$a, reason: collision with other inner class name */
        public static final class C0453a {
            public static b a(String str) {
                String str2 = null;
                String str3 = null;
                int color = 0;
                int color2 = 0;
                for (String str4 : p.g0(str, new char[]{';'})) {
                    if (m.P(str4, "@color=", false)) {
                        color = Color.parseColor((String) p.h0(str4, new String[]{"="}, 0, 6).get(1));
                        color2 = Color.parseColor((String) p.h0(str4, new String[]{"="}, 0, 6).get(1));
                    } else if (m.P(str4, "@img=", false)) {
                        str2 = (String) p.h0(str4, new String[]{"="}, 0, 6).get(1);
                    } else if (m.P(str4, "@algo=", false)) {
                        str3 = (String) p.h0(str4, new String[]{"="}, 0, 6).get(1);
                    }
                }
                return new b(color, color2, str2, str3);
            }
        }

        public b(int i10, int i11, String str, String str2) {
            this.f30390a = i10;
            this.b = i11;
            this.f30391c = str;
            this.d = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f30390a == bVar.f30390a && this.b == bVar.b && l.a(this.f30391c, bVar.f30391c) && l.a(this.d, bVar.d);
        }

        public final int hashCode() {
            int iA = C0594m2.a(this.b, Integer.hashCode(this.f30390a) * 31, 31);
            String str = this.f30391c;
            int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.d;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Item(bgColor=");
            sb2.append(this.f30390a);
            sb2.append(", bgColorMivi=");
            sb2.append(this.b);
            sb2.append(", bgImg=");
            sb2.append(this.f30391c);
            sb2.append(", algoName=");
            return W.h(sb2, this.d, ")");
        }
    }
}
