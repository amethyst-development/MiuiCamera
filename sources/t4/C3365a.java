package t4;

import A.C0542c0;
import A.C0594m2;
import K2.j;

/* JADX INFO: renamed from: t4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3365a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28519a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28520c;
    public final boolean d;
    public final int e;

    public C3365a(boolean z4, int i10, int i11, int i12, float f10) {
        this.f28519a = i10;
        this.b = f10;
        this.f28520c = i11;
        this.d = z4;
        this.e = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3365a)) {
            return false;
        }
        C3365a c3365a = (C3365a) obj;
        return this.f28519a == c3365a.f28519a && Float.compare(this.b, c3365a.b) == 0 && this.f28520c == c3365a.f28520c && this.d == c3365a.d && this.e == c3365a.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + j.e(C0594m2.a(this.f28520c, (Float.hashCode(this.b) + (Integer.hashCode(this.f28519a) * 31)) * 31, 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TimerBurstTrackBean(totalCount=");
        sb2.append(this.f28519a);
        sb2.append(", intervalTimer=");
        sb2.append(this.b);
        sb2.append(", takenCount=");
        sb2.append(this.f28520c);
        sb2.append(", autohibernation=");
        sb2.append(this.d);
        sb2.append(", enterAutoHibernationCount=");
        return C0542c0.k(sb2, ")", this.e);
    }
}
