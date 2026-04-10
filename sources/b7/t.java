package b7;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f11448a = new b();

    public static class a extends t implements Serializable {
        public final t b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final t f11449c;

        public a(t tVar, t tVar2) {
            this.b = tVar;
            this.f11449c = tVar2;
        }

        @Override // b7.t
        public final String a(String str) {
            return this.b.a(this.f11449c.a(str));
        }

        public final String toString() {
            return "[ChainedTransformer(" + this.b + ", " + this.f11449c + ")]";
        }
    }

    public static final class b extends t implements Serializable {
        @Override // b7.t
        public final String a(String str) {
            return str;
        }
    }

    public abstract String a(String str);
}
