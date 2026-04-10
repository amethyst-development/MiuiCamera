package I4;

import A.S;
import K2.j;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3696a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3697c;
    public final boolean d;
    public final boolean e;

    public a(String frameType, boolean z4, boolean z7, boolean z10, boolean z11) {
        l.f(frameType, "frameType");
        this.f3696a = frameType;
        this.b = z4;
        this.f3697c = z7;
        this.d = z10;
        this.e = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.f3696a, aVar.f3696a) && this.b == aVar.b && this.f3697c == aVar.f3697c && this.d == aVar.d && this.e == aVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + j.e(j.e(j.e(this.f3696a.hashCode() * 31, 31, this.b), 31, this.f3697c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KeyInstantEditTrackBean(frameType=");
        sb2.append(this.f3696a);
        sb2.append(", isBlackBackground=");
        sb2.append(this.b);
        sb2.append(", isWatermarkTimeShow=");
        sb2.append(this.f3697c);
        sb2.append(", isWatermarkLocationShow=");
        sb2.append(this.d);
        sb2.append(", isFilterTrack=");
        return S.j(sb2, this.e, ")");
    }
}
