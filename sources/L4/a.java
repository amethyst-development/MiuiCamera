package L4;

import A.W;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4756a;
    public final String b;

    public a(String fps, String quality) {
        l.f(fps, "fps");
        l.f(quality, "quality");
        this.f4756a = fps;
        this.b = quality;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.f4756a, aVar.f4756a) && l.a(this.b, aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f4756a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KeySlowMotionTrackBean(fps=");
        sb2.append(this.f4756a);
        sb2.append(", quality=");
        return W.h(sb2, this.b, ")");
    }
}
