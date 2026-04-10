package bg;

import bg.AbstractC1383h;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: bg.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1381f {
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<a, AbstractC1383h.e<?, ?>> f11513a;

    /* JADX INFO: renamed from: bg.f$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC1391p f11514a;
        public final int b;

        public a(int i10, InterfaceC1391p interfaceC1391p) {
            this.f11514a = interfaceC1391p;
            this.b = i10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f11514a == aVar.f11514a && this.b == aVar.b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f11514a) * 65535) + this.b;
        }
    }

    static {
        new C1381f(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C1381f() {
        this.f11513a = new HashMap();
    }

    public final void a(AbstractC1383h.e<?, ?> eVar) {
        this.f11513a.put(new a(eVar.d.f11521a, eVar.f11523a), eVar);
    }

    public C1381f(int i10) {
        this.f11513a = Collections.emptyMap();
    }
}
