package e6;

import A.C0542c0;
import androidx.annotation.NonNull;
import com.xiaomi.onetrack.util.ab;

/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21644a;
    public a[] b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f21645a;
        public int b;

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(this.f21645a);
            sb2.append(ab.b);
            return C0542c0.k(sb2, "]", this.b);
        }
    }

    public final int a() {
        int i10 = this.f21644a;
        a[] aVarArr = this.b;
        if (i10 == 6) {
            if (aVarArr == null) {
                return 0;
            }
            for (a aVar : aVarArr) {
                if (aVar.f21645a == 6) {
                    return aVar.b;
                }
            }
            return 0;
        }
        if (aVarArr == null) {
            return 0;
        }
        for (a aVar2 : aVarArr) {
            if (aVar2.f21645a == 7) {
                return aVar2.b;
            }
        }
        return 0;
    }

    @NonNull
    public final String toString() {
        a[] aVarArr = this.b;
        if (aVarArr == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder("{");
        for (a aVar : aVarArr) {
            sb2.append(aVar.toString());
        }
        sb2.append("}");
        return sb2.toString();
    }
}
