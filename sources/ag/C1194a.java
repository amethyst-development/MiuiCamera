package ag;

import Cg.m;
import kotlin.jvm.internal.l;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: renamed from: ag.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1194a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1196c f10859a;
    public final C1199f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1196c f10860c;

    static {
        C1196c.j(C1201h.f10873f);
    }

    public C1194a(C1196c packageName, C1199f c1199f) {
        l.f(packageName, "packageName");
        this.f10859a = packageName;
        this.b = c1199f;
        this.f10860c = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1194a)) {
            return false;
        }
        C1194a c1194a = (C1194a) obj;
        return l.a(this.f10859a, c1194a.f10859a) && l.a(null, null) && this.b.equals(c1194a.b) && l.a(this.f10860c, c1194a.f10860c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f10859a.hashCode() * 961)) * 31;
        C1196c c1196c = this.f10860c;
        return iHashCode + (c1196c == null ? 0 : c1196c.hashCode());
    }

    public final String toString() {
        String str = m.M(this.f10859a.b(), NameUtil.PERIOD, '/') + "/" + this.b;
        l.e(str, "StringBuilder().apply(builderAction).toString()");
        return str;
    }
}
