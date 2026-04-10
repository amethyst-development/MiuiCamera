package Q4;

import A.C0594m2;
import K2.j;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7992a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7993c;
    public final boolean d;

    public b(String str, int i10, boolean z4, boolean z7) {
        this.f7992a = str;
        this.b = z4;
        this.f7993c = i10;
        this.d = z7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return l.a(this.f7992a, bVar.f7992a) && this.b == bVar.b && this.f7993c == bVar.f7993c && this.d == bVar.d;
    }

    public final int hashCode() {
        String str = this.f7992a;
        return Boolean.hashCode(this.d) + C0594m2.a(this.f7993c, j.e((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31);
    }

    public final String toString() {
        return "MCaptureBeanForCaptureMode(currentFocusFrame=" + this.f7992a + ", isSupportSmartComposition=" + this.b + ", currentTipValue=" + this.f7993c + ", isSupportAutoSuperMoon=" + this.d + ")";
    }
}
