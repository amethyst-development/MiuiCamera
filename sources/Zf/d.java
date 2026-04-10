package Zf;

import kotlin.jvm.internal.l;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d {

    public static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10609a;
        public final String b;

        public a(String name, String desc) {
            l.f(name, "name");
            l.f(desc, "desc");
            this.f10609a = name;
            this.b = desc;
        }

        @Override // Zf.d
        public final String a() {
            return this.f10609a + NameUtil.COLON + this.b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.a(this.f10609a, aVar.f10609a) && l.a(this.b, aVar.b);
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f10609a.hashCode() * 31);
        }
    }

    public static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10610a;
        public final String b;

        public b(String name, String desc) {
            l.f(name, "name");
            l.f(desc, "desc");
            this.f10610a = name;
            this.b = desc;
        }

        @Override // Zf.d
        public final String a() {
            return this.f10610a + this.b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return l.a(this.f10610a, bVar.f10610a) && l.a(this.b, bVar.b);
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f10610a.hashCode() * 31);
        }
    }

    public abstract String a();

    public final String toString() {
        return a();
    }
}
