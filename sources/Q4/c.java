package Q4;

import A.C0594m2;
import A.S;
import K2.j;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7994a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7995c;
    public final boolean d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f7996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f7997g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f7998h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f7999i;

    public c(int i10, int i11, boolean z4, boolean z7, int i12, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f7994a = i10;
        this.b = i11;
        this.f7995c = z4;
        this.d = z7;
        this.e = i12;
        this.f7996f = z10;
        this.f7997g = z11;
        this.f7998h = z12;
        this.f7999i = z13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f7994a == cVar.f7994a && this.b == cVar.b && this.f7995c == cVar.f7995c && this.d == cVar.d && this.e == cVar.e && this.f7996f == cVar.f7996f && this.f7997g == cVar.f7997g && this.f7998h == cVar.f7998h && this.f7999i == cVar.f7999i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f7999i) + j.e(j.e(j.e(C0594m2.a(this.e, j.e(j.e(C0594m2.a(this.b, Integer.hashCode(this.f7994a) * 31, 31), 31, this.f7995c), 31, this.d), 31), 31, this.f7996f), 31, this.f7997g), 31, this.f7998h);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MCaptureMoreTrackBean(status=");
        sb2.append(this.f7994a);
        sb2.append(", triggerMode=");
        sb2.append(this.b);
        sb2.append(", isBurst=");
        sb2.append(this.f7995c);
        sb2.append(", isHeicPreferred=");
        sb2.append(this.d);
        sb2.append(", format=");
        sb2.append(this.e);
        sb2.append(", supportNearRangeMode=");
        sb2.append(this.f7996f);
        sb2.append(", isNearRangeMode=");
        sb2.append(this.f7997g);
        sb2.append(", supportTeleFallbackSwitch=");
        sb2.append(this.f7998h);
        sb2.append(", isTeleFallback=");
        return S.j(sb2, this.f7999i, ")");
    }
}
