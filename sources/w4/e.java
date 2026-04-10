package w4;

import com.android.camera.fragment.beauty.C1497p;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29828a;
    public final C1497p b;

    public e(int i10, C1497p c1497p) {
        this.f29828a = i10;
        this.b = c1497p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f29828a == eVar.f29828a && l.a(this.b, eVar.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f29828a) * 31;
        C1497p c1497p = this.b;
        return iHashCode + (c1497p == null ? 0 : c1497p.hashCode());
    }

    public final String toString() {
        return "KeyBeautyForFrontBean(mode=" + this.f29828a + ", beautyValues=" + this.b + ")";
    }
}
