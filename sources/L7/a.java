package L7;

import android.util.LruCache;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f4800a = new b(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: L7.a$a, reason: collision with other inner class name */
    public static final class C0067a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4801a;
        public final String b;

        public C0067a(String module, String item) {
            l.f(module, "module");
            l.f(item, "item");
            this.f4801a = module;
            this.b = item;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0067a)) {
                return false;
            }
            C0067a c0067a = (C0067a) obj;
            return l.a(this.f4801a, c0067a.f4801a) && l.a(this.b, c0067a.b);
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f4801a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Key(module=");
            sb2.append(this.f4801a);
            sb2.append(", item=");
            return androidx.appcompat.widget.a.h(sb2, this.b, ')');
        }
    }

    public static final class b extends LruCache<C0067a, String> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // android.util.LruCache
        public final int sizeOf(C0067a c0067a, String str) {
            C0067a key = c0067a;
            String value = str;
            l.f(key, "key");
            l.f(value, "value");
            return (value.length() * 2) + 40;
        }
    }
}
