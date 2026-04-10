package F4;

import com.xiaomi.fenshen.FenShenCam;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FenShenCam.Mode f2740a;
    public final FenShenCam.Message b;

    public a(FenShenCam.Mode mode, FenShenCam.Message message) {
        l.f(mode, "mode");
        l.f(message, "message");
        this.f2740a = mode;
        this.b = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f2740a == aVar.f2740a && this.b == aVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f2740a.hashCode() * 31);
    }

    public final String toString() {
        return "KeyCloneTrackBean(mode=" + this.f2740a + ", message=" + this.b + ")";
    }
}
