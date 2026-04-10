package b5;

import A.C0542c0;

/* JADX INFO: renamed from: b5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1351b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11350a;

    public C1351b(int i10) {
        this.f11350a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1351b) && this.f11350a == ((C1351b) obj).f11350a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f11350a);
    }

    public final String toString() {
        return C0542c0.k(new StringBuilder("ProVideoRecordSpecBean(triggerMode="), ")", this.f11350a);
    }
}
