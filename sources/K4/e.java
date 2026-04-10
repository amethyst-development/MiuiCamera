package K4;

import A3.H2;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4230a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC2906a<Object> f4231c;

    public e(String preferenceKey, String trackAttrKey, InterfaceC2906a<? extends Object> interfaceC2906a) {
        kotlin.jvm.internal.l.f(preferenceKey, "preferenceKey");
        kotlin.jvm.internal.l.f(trackAttrKey, "trackAttrKey");
        this.f4230a = preferenceKey;
        this.b = trackAttrKey;
        this.f4231c = interfaceC2906a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.l.a(this.f4230a, eVar.f4230a) && kotlin.jvm.internal.l.a(this.b, eVar.b) && kotlin.jvm.internal.l.a(this.f4231c, eVar.f4231c);
    }

    public final int hashCode() {
        return this.f4231c.hashCode() + H2.b(this.f4230a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "KeySettingsTrackBean(preferenceKey=" + this.f4230a + ", trackAttrKey=" + this.b + ", trackAttrValue=" + this.f4231c + ")";
    }
}
