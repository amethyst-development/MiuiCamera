package T;

import A.C0594m2;
import A.C0644w3;
import K2.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8488a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8489c;
    public final int d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8490f;

    /* JADX INFO: renamed from: T.a$a, reason: collision with other inner class name */
    public static final class C0102a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f8491a = true;
        public boolean b = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f8492c = true;
        public int d = 0;
        public int e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f8493f = 0;

        public final a a() {
            return new a(this.d, this.e, this.f8493f, this.f8491a, this.b, this.f8492c);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0102a)) {
                return false;
            }
            C0102a c0102a = (C0102a) obj;
            return this.f8491a == c0102a.f8491a && this.b == c0102a.b && this.f8492c == c0102a.f8492c && this.d == c0102a.d && this.e == c0102a.e && this.f8493f == c0102a.f8493f;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f8493f) + C0594m2.a(this.e, C0594m2.a(this.d, j.e(j.e(Boolean.hashCode(this.f8491a) * 31, 31, this.b), 31, this.f8492c), 31), 31);
        }

        public final String toString() {
            boolean z4 = this.f8491a;
            boolean z7 = this.b;
            boolean z10 = this.f8492c;
            int i10 = this.d;
            int i11 = this.e;
            int i12 = this.f8493f;
            StringBuilder sb2 = new StringBuilder("Builder(needHideSelfWhenPause=");
            sb2.append(z4);
            sb2.append(", needHideSelfWhenShutter=");
            sb2.append(z7);
            sb2.append(", needRegisterBackEvent=");
            sb2.append(z10);
            sb2.append(", animationType=");
            sb2.append(i10);
            sb2.append(", hideTopBarType=");
            return C0644w3.k(sb2, i11, ", hideBottomBarType=", i12, ")");
        }
    }

    public a(int i10, int i11, int i12, boolean z4, boolean z7, boolean z10) {
        this.f8488a = z4;
        this.b = z7;
        this.f8489c = z10;
        this.d = i10;
        this.e = i11;
        this.f8490f = i12;
    }
}
