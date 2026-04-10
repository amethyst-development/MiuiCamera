package ke;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ie.C2772a;
import java.io.File;
import java.util.ArrayList;
import oe.g;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23324a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f23325c;

    @NonNull
    public final File d;

    @Nullable
    public File e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g.a f23326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f23327g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f23328h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f23329i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c(@NonNull String str, @Nullable String str2, int i10, @NonNull File file) {
        this.f23324a = i10;
        this.b = str;
        this.d = file;
        if (je.d.b(str2)) {
            this.f23326f = new g.a();
            this.f23328h = true;
        } else {
            this.f23326f = new g.a(str2);
            this.f23328h = false;
            this.e = new File(file, str2);
        }
    }

    public final c a() {
        c cVar = new c(this.f23324a, this.b, this.d, this.f23326f.f27257a, this.f23328h);
        cVar.f23329i = this.f23329i;
        for (C2849a c2849a : this.f23327g) {
            cVar.f23327g.add(new C2849a(c2849a.f23320a, c2849a.b, c2849a.f23321c.get()));
        }
        return cVar;
    }

    public final C2849a b(int i10) {
        return (C2849a) this.f23327g.get(i10);
    }

    @Nullable
    public final File c() {
        String str = this.f23326f.f27257a;
        if (str == null) {
            return null;
        }
        if (this.e == null) {
            this.e = new File(this.d, str);
        }
        return this.e;
    }

    public final long d() {
        if (this.f23329i) {
            return e();
        }
        Object[] array = this.f23327g.toArray();
        long j10 = 0;
        if (array != null) {
            for (Object obj : array) {
                if (obj instanceof C2849a) {
                    j10 += ((C2849a) obj).b;
                }
            }
        }
        return j10;
    }

    public final long e() {
        Object[] array = this.f23327g.toArray();
        long j10 = 0;
        if (array != null) {
            for (Object obj : array) {
                if (obj instanceof C2849a) {
                    j10 = ((C2849a) obj).f23321c.get() + j10;
                }
            }
        }
        return j10;
    }

    public final boolean f(C2772a c2772a) {
        if (!this.d.equals(c2772a.f22754r) || !this.b.equals(c2772a.f22741c)) {
            return false;
        }
        String str = c2772a.f22752p.f27257a;
        if (str != null && str.equals(this.f23326f.f27257a)) {
            return true;
        }
        if (this.f23328h && c2772a.f22751o) {
            return str == null || str.equals(this.f23326f.f27257a);
        }
        return false;
    }

    public final String toString() {
        return "id[" + this.f23324a + "] url[" + this.b + "] etag[" + this.f23325c + "] taskOnlyProvidedParentPath[" + this.f23328h + "] parent path[" + this.d + "] filename[" + this.f23326f.f27257a + "] block(s):" + this.f23327g.toString();
    }

    public c(int i10, @NonNull String str, @NonNull File file, @Nullable String str2, boolean z4) {
        this.f23324a = i10;
        this.b = str;
        this.d = file;
        if (je.d.b(str2)) {
            this.f23326f = new g.a();
        } else {
            this.f23326f = new g.a(str2);
        }
        this.f23328h = z4;
    }
}
