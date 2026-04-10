package Dj;

import A.C0542c0;
import android.os.HidlSupport;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2092a = 0;
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2093c = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != d.class) {
            return false;
        }
        d dVar = (d) obj;
        return this.f2092a == dVar.f2092a && this.b == dVar.b && this.f2093c == dVar.f2093c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.f2092a))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.b))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.f2093c))));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{.format = ");
        sb2.append(this.f2092a);
        sb2.append(", .width = ");
        sb2.append(this.b);
        sb2.append(", .height = ");
        return C0542c0.k(sb2, "}", this.f2093c);
    }
}
