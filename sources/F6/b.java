package F6;

import java.io.Closeable;
import java.util.HashSet;
import z6.C3747h;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Closeable f2761a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2762c;
    public HashSet<String> d;

    public b(Closeable closeable) {
        this.f2761a = closeable;
    }

    public final b a() {
        return new b(this.f2761a);
    }

    public final boolean b(String str) throws C3747h {
        String str2 = this.b;
        if (str2 == null) {
            this.b = str;
            return false;
        }
        if (str.equals(str2)) {
            return true;
        }
        String str3 = this.f2762c;
        if (str3 == null) {
            this.f2762c = str;
            return false;
        }
        if (str.equals(str3)) {
            return true;
        }
        if (this.d == null) {
            HashSet<String> hashSet = new HashSet<>(16);
            this.d = hashSet;
            hashSet.add(this.b);
            this.d.add(this.f2762c);
        }
        return !this.d.add(str);
    }
}
