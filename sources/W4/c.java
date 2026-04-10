package W4;

import A.C0594m2;
import A.S;
import A3.H2;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9799a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9800c;
    public final boolean d;

    public c(int i10, int i11, String ev, boolean z4) {
        l.f(ev, "ev");
        this.f9799a = i10;
        this.b = i11;
        this.f9800c = ev;
        this.d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f9799a == cVar.f9799a && this.b == cVar.b && l.a(this.f9800c, cVar.f9800c) && this.d == cVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + H2.b(C0594m2.a(this.b, Integer.hashCode(this.f9799a) * 31, 31), 31, this.f9800c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProModeFinishBean(moduleIndex=");
        sb2.append(this.f9799a);
        sb2.append(", actualCameraId=");
        sb2.append(this.b);
        sb2.append(", ev=");
        sb2.append(this.f9800c);
        sb2.append(", trackUltraPixel=");
        return S.j(sb2, this.d, ")");
    }
}
