package w4;

import A.C0594m2;
import A.M;
import com.android.camera.fragment.beauty.C1497p;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: w4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3582a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1497p f29825a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f29826c;

    public C3582a(C1497p c1497p, int i10, long j10) {
        this.f29825a = c1497p;
        this.b = i10;
        this.f29826c = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3582a)) {
            return false;
        }
        C3582a c3582a = (C3582a) obj;
        return l.a(this.f29825a, c3582a.f29825a) && this.b == c3582a.b && this.f29826c == c3582a.f29826c;
    }

    public final int hashCode() {
        C1497p c1497p = this.f29825a;
        return Long.hashCode(this.f29826c) + C0594m2.a(this.b, (c1497p == null ? 0 : c1497p.hashCode()) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KeyBeautyBean(beautyValues=");
        sb2.append(this.f29825a);
        sb2.append(", takenNum=");
        sb2.append(this.b);
        sb2.append(", time=");
        return M.e(this.f29826c, ")", sb2);
    }
}
