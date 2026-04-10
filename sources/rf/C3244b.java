package rf;

import java.util.Iterator;
import mf.InterfaceC2980a;

/* JADX INFO: renamed from: rf.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C3244b implements Iterable<Integer>, InterfaceC2980a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27963a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27964c;

    public C3244b(int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i12 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f27963a = i10;
        this.b = Ae.b.k(i10, i11, i12);
        this.f27964c = i12;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C3244b) {
            if (!isEmpty() || !((C3244b) obj).isEmpty()) {
                C3244b c3244b = (C3244b) obj;
                if (this.f27963a != c3244b.f27963a || this.b != c3244b.b || this.f27964c != c3244b.f27964c) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return this.f27964c + (((this.f27963a * 31) + this.b) * 31);
    }

    public boolean isEmpty() {
        int i10 = this.f27964c;
        int i11 = this.b;
        int i12 = this.f27963a;
        if (i10 > 0) {
            if (i12 <= i11) {
                return false;
            }
        } else if (i12 >= i11) {
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Return type fixed from 'java.util.Iterator' to match base method */
    @Override // java.lang.Iterable
    public final Iterator<Integer> iterator() {
        return new C3245c(this.f27963a, this.b, this.f27964c);
    }

    public String toString() {
        StringBuilder sb2;
        int i10 = this.b;
        int i11 = this.f27963a;
        int i12 = this.f27964c;
        if (i12 > 0) {
            sb2 = new StringBuilder();
            sb2.append(i11);
            sb2.append("..");
            sb2.append(i10);
            sb2.append(" step ");
        } else {
            sb2 = new StringBuilder();
            sb2.append(i11);
            sb2.append(" downTo ");
            sb2.append(i10);
            sb2.append(" step ");
            i12 = -i12;
        }
        sb2.append(i12);
        return sb2.toString();
    }
}
