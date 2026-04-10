package ve;

import android.graphics.Paint;

/* JADX INFO: loaded from: classes6.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29427a;
    public final Paint b;

    public p(String text, Paint paint) {
        kotlin.jvm.internal.l.f(text, "text");
        this.f29427a = text;
        this.b = paint;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.l.a(this.f29427a, pVar.f29427a) && kotlin.jvm.internal.l.a(this.b, pVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f29427a.hashCode() * 31);
    }

    public final String toString() {
        return "TextNote(text=" + this.f29427a + ", paint=" + this.b + ')';
    }
}
