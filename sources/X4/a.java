package X4;

import A.C0542c0;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10041a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10042c;

    public a(String str, String str2, int i10) {
        this.f10041a = str;
        this.b = str2;
        this.f10042c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.f10041a, aVar.f10041a) && l.a(this.b, aVar.b) && this.f10042c == aVar.f10042c;
    }

    public final int hashCode() {
        String str = this.f10041a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return Integer.hashCode(this.f10042c) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MMovieTrackBean(focusType=");
        sb2.append(this.f10041a);
        sb2.append(", algoStatus=");
        sb2.append(this.b);
        sb2.append(", mode=");
        return C0542c0.k(sb2, ")", this.f10042c);
    }
}
