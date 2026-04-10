package Lb;

import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4939a;
    public final Object b;

    public a(String str, Object obj) {
        this.f4939a = str;
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.f4939a, aVar.f4939a) && l.a(this.b, aVar.b);
    }

    public final int hashCode() {
        String str = this.f4939a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Object obj = this.b;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        return "KeyCommonTipsBean(featureName=" + this.f4939a + ", value=" + this.b + ")";
    }
}
