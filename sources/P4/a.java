package P4;

import A3.H2;
import K2.j;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6500a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6501c;
    public final Boolean d;

    public a(float f10, String str, boolean z4, Boolean bool) {
        this.f6500a = f10;
        this.b = str;
        this.f6501c = z4;
        this.d = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f6500a, aVar.f6500a) == 0 && this.b.equals(aVar.b) && this.f6501c == aVar.f6501c && l.a(this.d, aVar.d);
    }

    public final int hashCode() {
        int iE = j.e(H2.b(Float.hashCode(this.f6500a) * 31, 31, this.b), 31, this.f6501c);
        Boolean bool = this.d;
        return iE + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        return "KeyZoomBean(zoomRatio=" + this.f6500a + ", adjustedMode=" + this.b + ", useSatZoomRation=" + this.f6501c + ", isRecording=" + this.d + ")";
    }
}
