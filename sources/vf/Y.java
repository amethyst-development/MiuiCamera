package vf;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<ClassLoader> f29507a;
    public final int b;

    public Y(ClassLoader classLoader) {
        this.f29507a = new WeakReference<>(classLoader);
        this.b = System.identityHashCode(classLoader);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Y) && this.f29507a.get() == ((Y) obj).f29507a.get();
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        String string;
        ClassLoader classLoader = this.f29507a.get();
        return (classLoader == null || (string = classLoader.toString()) == null) ? "<null>" : string;
    }
}
