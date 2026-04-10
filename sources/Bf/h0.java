package Bf;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1226a;
    public final boolean b;

    public h0(String str, boolean z4) {
        this.f1226a = str;
        this.b = z4;
    }

    public Integer a(h0 visibility) {
        kotlin.jvm.internal.l.f(visibility, "visibility");
        Ye.c cVar = g0.f1216a;
        if (this == visibility) {
            return 0;
        }
        Ye.c cVar2 = g0.f1216a;
        Integer num = (Integer) cVar2.get(this);
        Integer num2 = (Integer) cVar2.get(visibility);
        if (num == null || num2 == null || num.equals(num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    public String b() {
        return this.f1226a;
    }

    public h0 c() {
        return this;
    }

    public final String toString() {
        return b();
    }
}
