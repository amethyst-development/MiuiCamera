package S4;

import com.android.camera.fragment.beauty.C1497p;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8387a;
    public final C1497p b;

    public a(int i10, C1497p c1497p) {
        this.f8387a = i10;
        this.b = c1497p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f8387a == aVar.f8387a && l.a(this.b, aVar.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f8387a) * 31;
        C1497p c1497p = this.b;
        return iHashCode + (c1497p == null ? 0 : c1497p.hashCode());
    }

    public final String toString() {
        return "MIdPhotoTrackBean(filterId=" + this.f8387a + ", beautyValues=" + this.b + ")";
    }
}
