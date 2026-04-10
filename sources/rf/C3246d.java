package rf;

/* JADX INFO: renamed from: rf.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3246d extends C3244b implements InterfaceC3243a<Integer> {
    public static final C3246d d = new C3246d(1, 0, 1);

    @Override // rf.C3244b
    public final boolean equals(Object obj) {
        if (obj instanceof C3246d) {
            if (!isEmpty() || !((C3246d) obj).isEmpty()) {
                C3246d c3246d = (C3246d) obj;
                if (this.f27963a == c3246d.f27963a) {
                    if (this.b == c3246d.b) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // rf.InterfaceC3243a
    public final Comparable getEndInclusive() {
        return Integer.valueOf(this.b);
    }

    @Override // rf.InterfaceC3243a
    public final Comparable getStart() {
        return Integer.valueOf(this.f27963a);
    }

    @Override // rf.C3244b
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return this.b + (this.f27963a * 31);
    }

    @Override // rf.C3244b
    public final boolean isEmpty() {
        return this.f27963a > this.b;
    }

    @Override // rf.C3244b
    public final String toString() {
        return this.f27963a + ".." + this.b;
    }
}
