package O7;

import A3.H2;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6159a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6160c;
    public final boolean d;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f6161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f6162g;

    public a(String packageName, String channel, boolean z4, boolean z7, String oaid, String gaid, String str, int i10) {
        oaid = (i10 & 16) != 0 ? "" : oaid;
        gaid = (i10 & 32) != 0 ? "" : gaid;
        l.f(packageName, "packageName");
        l.f(channel, "channel");
        l.f(oaid, "oaid");
        l.f(gaid, "gaid");
        this.f6159a = packageName;
        this.b = channel;
        this.f6160c = z4;
        this.d = z7;
        this.e = oaid;
        this.f6161f = gaid;
        this.f6162g = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.f6159a, aVar.f6159a) && l.a(this.b, aVar.b) && this.f6160c == aVar.f6160c && this.d == aVar.d && l.a(this.e, aVar.e) && l.a(this.f6161f, aVar.f6161f) && l.a(this.f6162g, aVar.f6162g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final int hashCode() {
        int iB = H2.b(this.f6159a.hashCode() * 31, 31, this.b);
        boolean z4 = this.f6160c;
        ?? r32 = z4;
        if (z4) {
            r32 = 1;
        }
        int i10 = (iB + r32) * 31;
        boolean z7 = this.d;
        int iB2 = H2.b(H2.b((i10 + (z7 ? 1 : z7)) * 31, 31, this.e), 31, this.f6161f);
        String str = this.f6162g;
        return iB2 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("HttpRequestBean(packageName=");
        sb2.append(this.f6159a);
        sb2.append(", channel=");
        sb2.append(this.b);
        sb2.append(", debug=");
        sb2.append(this.f6160c);
        sb2.append(", forceRequest=");
        sb2.append(this.d);
        sb2.append(", oaid=");
        sb2.append(this.e);
        sb2.append(", gaid=");
        sb2.append(this.f6161f);
        sb2.append(", androidId=");
        return androidx.appcompat.widget.a.h(sb2, this.f6162g, ')');
    }
}
