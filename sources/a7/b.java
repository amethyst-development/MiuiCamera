package a7;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Comparable<b>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10711a;
    public final Class<?> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10712c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b() {
        this.b = null;
        this.f10711a = null;
        this.f10712c = 0;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(b bVar) {
        return this.f10711a.compareTo(bVar.f10711a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && obj.getClass() == b.class && ((b) obj).b == this.b;
    }

    public final int hashCode() {
        return this.f10712c;
    }

    public final String toString() {
        return this.f10711a;
    }

    public b(Class<?> cls) {
        this.b = cls;
        String name = cls.getName();
        this.f10711a = name;
        this.f10712c = name.hashCode();
    }
}
