package Tf;

import Zf.d;

/* JADX INFO: loaded from: classes6.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8675a;

    public static final class a {
        public static t a(Zf.d dVar) {
            if (dVar instanceof d.b) {
                d.b bVar = (d.b) dVar;
                String name = bVar.f10610a;
                kotlin.jvm.internal.l.f(name, "name");
                String desc = bVar.b;
                kotlin.jvm.internal.l.f(desc, "desc");
                return new t(name.concat(desc));
            }
            if (!(dVar instanceof d.a)) {
                throw new We.h();
            }
            d.a aVar = (d.a) dVar;
            String name2 = aVar.f10609a;
            kotlin.jvm.internal.l.f(name2, "name");
            String desc2 = aVar.b;
            kotlin.jvm.internal.l.f(desc2, "desc");
            return new t(name2 + '#' + desc2);
        }
    }

    public t(String str) {
        this.f8675a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && kotlin.jvm.internal.l.a(this.f8675a, ((t) obj).f8675a);
    }

    public final int hashCode() {
        return this.f8675a.hashCode();
    }

    public final String toString() {
        return androidx.appcompat.widget.a.h(new StringBuilder("MemberSignature(signature="), this.f8675a, ')');
    }
}
