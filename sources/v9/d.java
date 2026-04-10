package v9;

import A.N2;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public static final d b = new d(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29190a;

    public d(int i10, int i11, int i12, int i13) {
        String strConcat;
        boolean z4;
        boolean z7 = true;
        if (i10 < 0 || i10 > 255) {
            strConcat = " type";
            z4 = true;
        } else {
            z4 = false;
            strConcat = "";
        }
        if (i11 < 0 || i11 > 255) {
            strConcat = strConcat.concat(" algo");
            z4 = true;
        }
        if (i12 < 0 || i12 > 255) {
            strConcat = androidx.concurrent.futures.a.g(strConcat, " mcnt");
            z4 = true;
        }
        if (i13 < 0 || i13 > 255) {
            strConcat = androidx.concurrent.futures.a.g(strConcat, " scnt");
        } else {
            z7 = z4;
        }
        if (z7) {
            throw new IllegalArgumentException(N2.g("Fusion parameter outside of expected range:", strConcat));
        }
        this.f29190a = ((i10 & 255) << 24) | ((i11 & 255) << 16) | ((i12 & 255) << 8) | (i13 & 255);
    }

    public final int a() {
        return (this.f29190a >> 16) & 255;
    }

    public final int b() {
        return (this.f29190a >> 8) & 255;
    }

    public final int c() {
        return this.f29190a & 255;
    }

    public final int d() {
        return (this.f29190a >> 24) & 255;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d) && ((d) obj).f29190a == this.f29190a;
    }

    public final int hashCode() {
        return this.f29190a;
    }

    @NonNull
    public final String toString() {
        return "FusionType(type: " + d() + ", algo: " + a() + ", mcnt: " + b() + ", scnt: " + c() + ")";
    }
}
