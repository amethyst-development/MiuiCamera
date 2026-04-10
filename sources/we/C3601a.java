package we;

import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: we.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3601a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f29916a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f29917c;
    public String d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3601a)) {
            return false;
        }
        C3601a c3601a = (C3601a) obj;
        return l.a(this.f29916a, c3601a.f29916a) && l.a(this.b, c3601a.b) && l.a(this.f29917c, c3601a.f29917c) && l.a(this.d, c3601a.d);
    }

    public final int hashCode() {
        String str = this.f29916a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f29917c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FilmWatermarkProductBean(series=");
        sb2.append(this.f29916a);
        sb2.append(", versionNumber=");
        sb2.append(this.b);
        sb2.append(", versionNumberColor=");
        sb2.append(this.f29917c);
        sb2.append(", versionName=");
        return androidx.appcompat.widget.a.h(sb2, this.d, ')');
    }
}
