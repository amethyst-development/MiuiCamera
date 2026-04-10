package Bb;

import A.S;
import Bb.b;
import K2.j;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class d<T, U extends b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f1093a;
    public final U b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1094c;
    public final boolean d;
    public final boolean e;

    public d(T t10, U saveInfo, boolean z4, boolean z7, boolean z10) {
        l.f(saveInfo, "saveInfo");
        this.f1093a = t10;
        this.b = saveInfo;
        this.f1094c = z4;
        this.d = z7;
        this.e = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return l.a(this.f1093a, dVar.f1093a) && l.a(this.b, dVar.b) && this.f1094c == dVar.f1094c && this.d == dVar.d && this.e == dVar.e;
    }

    public final int hashCode() {
        T t10 = this.f1093a;
        return Boolean.hashCode(this.e) + j.e(j.e((this.b.hashCode() + ((t10 == null ? 0 : t10.hashCode()) * 31)) * 31, 31, this.f1094c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SaveData(data=");
        sb2.append(this.f1093a);
        sb2.append(", saveInfo=");
        sb2.append(this.b);
        sb2.append(", isProcessed=");
        sb2.append(this.f1094c);
        sb2.append(", isFinal=");
        sb2.append(this.d);
        sb2.append(", needUpdateExif=");
        return S.j(sb2, this.e, ")");
    }
}
