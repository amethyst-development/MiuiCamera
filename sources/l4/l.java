package l4;

import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f23578a;
    public final String b;

    public l(Uri uri, String str) {
        this.f23578a = uri;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.l.a(this.f23578a, lVar.f23578a) && kotlin.jvm.internal.l.a(this.b, lVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f23578a.hashCode() * 31);
    }

    public final String toString() {
        return "MediaResult(uri=" + this.f23578a + ", path=" + this.b + ")";
    }
}
