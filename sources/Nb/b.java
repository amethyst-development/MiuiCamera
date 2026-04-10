package Nb;

import A.C0542c0;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5746a;
    public final int b;

    public b(int i10, int i11) {
        this.f5746a = i10;
        this.b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f5746a == bVar.f5746a && this.b == bVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f5746a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KeyMultiLinkBeanForStartRec(cameraNum=");
        sb2.append(this.f5746a);
        sb2.append(", monitorNum=");
        return C0542c0.k(sb2, ")", this.b);
    }
}
