package b7;

/* JADX INFO: loaded from: classes2.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11419a;
    public final Class<?> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J6.i f11420c;
    public final boolean d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public E() {
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != E.class) {
            return false;
        }
        E e = (E) obj;
        if (e.d != this.d) {
            return false;
        }
        Class<?> cls = this.b;
        return cls != null ? e.b == cls : this.f11420c.equals(e.f11420c);
    }

    public final int hashCode() {
        return this.f11419a;
    }

    public final String toString() {
        boolean z4 = this.d;
        Class<?> cls = this.b;
        if (cls != null) {
            return "{class: " + cls.getName() + ", typed? " + z4 + "}";
        }
        return "{type: " + this.f11420c + ", typed? " + z4 + "}";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public E(Class<?> cls, boolean z4) {
        this.b = cls;
        this.f11420c = null;
        this.d = z4;
        this.f11419a = z4 ? cls.getName().hashCode() + 1 : cls.getName().hashCode();
    }

    public E(J6.i iVar, boolean z4) {
        int i10;
        this.f11420c = iVar;
        this.b = null;
        this.d = z4;
        if (z4) {
            i10 = iVar.b - 2;
        } else {
            i10 = iVar.b - 1;
        }
        this.f11419a = i10;
    }
}
