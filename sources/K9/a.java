package K9;

import A3.H2;
import java.util.ArrayList;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4259a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4260c;
    public final String d;
    public final ArrayList<b> e;

    public a(String groupConfig, String groupResUrl, String groupImgUrl, String groupTitleId, ArrayList<b> arrayList) {
        l.f(groupConfig, "groupConfig");
        l.f(groupResUrl, "groupResUrl");
        l.f(groupImgUrl, "groupImgUrl");
        l.f(groupTitleId, "groupTitleId");
        this.f4259a = groupConfig;
        this.b = groupResUrl;
        this.f4260c = groupImgUrl;
        this.d = groupTitleId;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.f4259a, aVar.f4259a) && l.a(this.b, aVar.b) && l.a(this.f4260c, aVar.f4260c) && l.a(this.d, aVar.d) && l.a(this.e, aVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + H2.b(H2.b(H2.b(this.f4259a.hashCode() * 31, 31, this.b), 31, this.f4260c), 31, this.d);
    }

    public final String toString() {
        return "CloudWatermarkGroup(groupConfig=" + this.f4259a + ", groupResUrl=" + this.b + ", groupImgUrl=" + this.f4260c + ", groupTitleId=" + this.d + ", watermarkList=" + this.e + ")";
    }
}
