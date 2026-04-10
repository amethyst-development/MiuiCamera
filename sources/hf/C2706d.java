package hf;

import java.io.File;
import java.util.List;

/* JADX INFO: renamed from: hf.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2706d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f22489a;
    public final Object b;

    public C2706d(File file, List<? extends File> list) {
        this.f22489a = file;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2706d)) {
            return false;
        }
        C2706d c2706d = (C2706d) obj;
        return this.f22489a.equals(c2706d.f22489a) && this.b.equals(c2706d.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f22489a.hashCode() * 31);
    }

    public final String toString() {
        return "FilePathComponents(root=" + this.f22489a + ", segments=" + this.b + ')';
    }
}
