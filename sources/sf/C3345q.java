package sf;

import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import vf.C3521M;

/* JADX INFO: renamed from: sf.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3345q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3345q f28340c = new C3345q(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC3346r f28341a;
    public final C3521M b;

    /* JADX INFO: renamed from: sf.q$a */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28342a;

        static {
            int[] iArr = new int[EnumC3346r.values().length];
            try {
                EnumC3346r enumC3346r = EnumC3346r.f28343a;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EnumC3346r enumC3346r2 = EnumC3346r.f28343a;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                EnumC3346r enumC3346r3 = EnumC3346r.f28343a;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f28342a = iArr;
        }
    }

    public C3345q(EnumC3346r enumC3346r, C3521M c3521m) {
        String str;
        this.f28341a = enumC3346r;
        this.b = c3521m;
        if ((enumC3346r == null) == (c3521m == null)) {
            return;
        }
        if (enumC3346r == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + enumC3346r + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3345q)) {
            return false;
        }
        C3345q c3345q = (C3345q) obj;
        return this.f28341a == c3345q.f28341a && kotlin.jvm.internal.l.a(this.b, c3345q.b);
    }

    public final int hashCode() {
        EnumC3346r enumC3346r = this.f28341a;
        int iHashCode = (enumC3346r == null ? 0 : enumC3346r.hashCode()) * 31;
        C3521M c3521m = this.b;
        return iHashCode + (c3521m != null ? c3521m.hashCode() : 0);
    }

    public final String toString() {
        EnumC3346r enumC3346r = this.f28341a;
        int i10 = enumC3346r == null ? -1 : a.f28342a[enumC3346r.ordinal()];
        if (i10 == -1) {
            return CloudFilterItem.FILTER_TYPE_ALL;
        }
        C3521M c3521m = this.b;
        if (i10 == 1) {
            return String.valueOf(c3521m);
        }
        if (i10 == 2) {
            return "in " + c3521m;
        }
        if (i10 != 3) {
            throw new We.h();
        }
        return "out " + c3521m;
    }
}
