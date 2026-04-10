package Vg;

import Rg.f;

/* JADX INFO: loaded from: classes6.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f9436a;
    public int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9437c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9438a = new a();
    }

    public final String a() {
        StringBuilder sb2 = new StringBuilder("$");
        int i10 = this.f9437c + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = this.f9436a[i11];
            if (obj instanceof Rg.d) {
                Rg.d dVar = (Rg.d) obj;
                if (!kotlin.jvm.internal.l.a(dVar.getKind(), f.b.f8288a)) {
                    int i12 = this.b[i11];
                    if (i12 >= 0) {
                        sb2.append(".");
                        sb2.append(dVar.f(i12));
                    }
                } else if (this.b[i11] != -1) {
                    sb2.append("[");
                    sb2.append(this.b[i11]);
                    sb2.append("]");
                }
            } else if (obj != a.f9438a) {
                sb2.append("['");
                sb2.append(obj);
                sb2.append("']");
            }
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "toString(...)");
        return string;
    }

    public final String toString() {
        return a();
    }
}
