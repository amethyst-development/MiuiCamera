package rg;

import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g0 implements f0 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return a() == f0Var.a() && b() == f0Var.b() && getType().equals(f0Var.getType());
    }

    public final int hashCode() {
        int iA = t.i.a(b());
        if (o0.n(getType())) {
            return (iA * 31) + 19;
        }
        return (iA * 31) + (a() ? 17 : getType().hashCode());
    }

    public final String toString() {
        if (a()) {
            return CloudFilterItem.FILTER_TYPE_ALL;
        }
        if (b() == 1) {
            return getType().toString();
        }
        return A.W.m(b()) + " " + getType();
    }
}
